package com.configura.cm.navigation;

import com.configura.cm.lang.CmLexer;
import com.configura.cm.lang.CmTypes;
import com.configura.cm.lang.CmFileType;
import com.intellij.lexer.Lexer;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiManager;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.psi.tree.IElementType;
import com.intellij.util.indexing.*;
import com.intellij.util.io.DataExternalizer;
import com.intellij.util.io.EnumeratorStringDescriptor;
import com.intellij.util.io.KeyDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * FileBasedIndex that scans .cm files for symbol definitions using token-level scanning.
 * Indexes class, enum, function, method, subroutine, global, const, alias,
 * constructor, finalizer, field, value, mhLazyGlobal objects, and type-based
 * function/method definitions.
 *
 * Value type is List<CmSymbolInfo> to support multiple definitions with the
 * same name in a single file (e.g., method 'calculate' in different classes).
 */
public class CmSymbolIndex extends FileBasedIndexExtension<String, List<CmSymbolInfo>> {

    public static final ID<String, List<CmSymbolInfo>> INDEX_ID =
            ID.create("com.configura.cm.navigation.CmSymbolIndex");

    @Override
    public @NotNull ID<String, List<CmSymbolInfo>> getName() {
        return INDEX_ID;
    }

    /** A lightweight record of one lexer token. */
    private record Token(IElementType type, String text, int start) {}

    @Override
    public @NotNull DataIndexer<String, List<CmSymbolInfo>, FileContent> getIndexer() {
        return inputData -> {
            Map<String, List<CmSymbolInfo>> result = new HashMap<>();

            try {
                CharSequence text = inputData.getContentAsText();

                // ── Pre-tokenize the entire file into a list ─────────────
                List<Token> tokens = new ArrayList<>();
                Lexer lexer = new CmLexer();
                lexer.start(text);
                while (lexer.getTokenType() != null) {
                    tokens.add(new Token(lexer.getTokenType(),
                                         lexer.getTokenText(),
                                         lexer.getTokenStart()));
                    lexer.advance();
                }

                // ── Scan tokens for definitions ──────────────────────────
                for (int i = 0; i < tokens.size(); i++) {
                    Token tok = tokens.get(i);

                    // 1) Standard keyword-based definitions:
                    //    class Foo, method bar, global baz, ...
                    CmSymbolKind kind = getDefinitionKind(tok.type);
                    if (kind != null) {
                        if (kind == CmSymbolKind.CONSTRUCTOR || kind == CmSymbolKind.FINALIZER) {
                            addSymbol(result, tok.text,
                                    new CmSymbolInfo(tok.text, kind, tok.start));
                        } else {
                            int nameIdx = skipWhitespace(tokens, i + 1);
                            if (nameIdx < tokens.size()) {
                                Token nameTok = tokens.get(nameIdx);
                                if (nameTok.type == CmTypes.IDENTIFIER_TOKEN ||
                                    nameTok.type == CmTypes.TYPE_IDENTIFIER) {
                                    addSymbol(result, nameTok.text,
                                            new CmSymbolInfo(nameTok.text, kind, nameTok.start));
                                }
                            }
                        }
                    }

                    // 2) mhLazyGlobal declarations:
                    //    public mhLazyGlobal MhBehavior myVar = ...
                    if (tok.type == CmTypes.IDENTIFIER_TOKEN &&
                        "mhLazyGlobal".equals(tok.text)) {
                        int typeIdx = skipWhitespace(tokens, i + 1);
                        if (typeIdx < tokens.size() &&
                            tokens.get(typeIdx).type == CmTypes.TYPE_IDENTIFIER) {
                            int nameIdx = skipWhitespace(tokens, typeIdx + 1);
                            if (nameIdx < tokens.size() &&
                                tokens.get(nameIdx).type == CmTypes.IDENTIFIER_TOKEN) {
                                Token nameTok = tokens.get(nameIdx);
                                addSymbol(result, nameTok.text,
                                        new CmSymbolInfo(nameTok.text, CmSymbolKind.GLOBAL_OBJECT,
                                                nameTok.start));
                            }
                        }
                    }

                    // 3) Type-based function/method definitions:
                    //    extend public double effectiveLeftExtensionLength() {
                    //    public MhBehavior customGfxBehaviors() {
                    //    MhBehavior[] customGfxBehaviors() {   (array return type)
                    //    double calculate() {
                    //    Pattern: [TYPE_IDENTIFIER | BUILTIN_TYPE] [ '[' ']' ] IDENTIFIER_TOKEN (
                    if (tok.type == CmTypes.IDENTIFIER_TOKEN) {
                        int nextIdx = skipWhitespace(tokens, i + 1);
                        if (nextIdx < tokens.size() &&
                            tokens.get(nextIdx).type == CmTypes.LPAREN) {
                            // Next non-WS is '(' → looks like a function
                            int prevIdx = skipWhitespaceBackward(tokens, i - 1);
                            if (prevIdx >= 0) {
                                IElementType prevType = tokens.get(prevIdx).type;
                                // Array return type: walk back over "[]" to the element type
                                if (prevType == CmTypes.RBRACKET) {
                                    int lbIdx = skipWhitespaceBackward(tokens, prevIdx - 1);
                                    if (lbIdx >= 0 && tokens.get(lbIdx).type == CmTypes.LBRACKET) {
                                        int typeIdx = skipWhitespaceBackward(tokens, lbIdx - 1);
                                        if (typeIdx >= 0) {
                                            prevType = tokens.get(typeIdx).type;
                                        }
                                    }
                                }
                                if (prevType == CmTypes.TYPE_IDENTIFIER ||
                                    prevType == CmTypes.BUILTIN_TYPE) {
                                    addSymbol(result, tok.text,
                                            new CmSymbolInfo(tok.text, CmSymbolKind.FUNCTION,
                                                    tok.start));
                                }
                            }
                        }
                    }
                }

            } catch (Exception e) {
                // Prevent indexing errors from crashing the IDE
            }
            return result;
        };
    }

    // ── Token list navigation helpers ────────────────────────────────────

    /** Returns the index of the next non-whitespace token starting from {@code from}. */
    private static int skipWhitespace(@NotNull List<Token> tokens, int from) {
        int idx = from;
        while (idx < tokens.size() && tokens.get(idx).type == CmTypes.WHITE_SPACE_TOKEN) {
            idx++;
        }
        return idx;
    }

    /** Returns the index of the previous non-whitespace token starting from {@code from}. */
    private static int skipWhitespaceBackward(@NotNull List<Token> tokens, int from) {
        int idx = from;
        while (idx >= 0 && tokens.get(idx).type == CmTypes.WHITE_SPACE_TOKEN) {
            idx--;
        }
        return idx;
    }

    private static void addSymbol(@NotNull Map<String, List<CmSymbolInfo>> map,
                                    @NotNull String name,
                                    @NotNull CmSymbolInfo info) {
        map.computeIfAbsent(name, k -> new ArrayList<>()).add(info);
    }

    /**
     * Maps a definition keyword token type to its CmSymbolKind.
     * Returns null if the token is not a definition keyword.
     */
    private static CmSymbolKind getDefinitionKind(IElementType type) {
        if (type == CmTypes.KEYWORD_CLASS) return CmSymbolKind.CLASS;
        if (type == CmTypes.KEYWORD_ENUM) return CmSymbolKind.ENUM;
        if (type == CmTypes.KEYWORD_FUNCTION) return CmSymbolKind.FUNCTION;
        if (type == CmTypes.KEYWORD_METHOD) return CmSymbolKind.METHOD;
        if (type == CmTypes.KEYWORD_SUBROUTINE) return CmSymbolKind.SUBROUTINE;
        if (type == CmTypes.KEYWORD_GLOBAL) return CmSymbolKind.GLOBAL;
        if (type == CmTypes.KEYWORD_CONST) return CmSymbolKind.CONST;
        if (type == CmTypes.KEYWORD_ALIAS) return CmSymbolKind.ALIAS;
        if (type == CmTypes.KEYWORD_CONSTRUCTOR) return CmSymbolKind.CONSTRUCTOR;
        if (type == CmTypes.KEYWORD_FINALIZER) return CmSymbolKind.FINALIZER;
        if (type == CmTypes.KEYWORD_VALUE) return CmSymbolKind.VALUE;
        if (type == CmTypes.KEYWORD_FIELD) return CmSymbolKind.FIELD;
        return null;
    }

    @Override
    public @NotNull KeyDescriptor<String> getKeyDescriptor() {
        return EnumeratorStringDescriptor.INSTANCE;
    }

    @Override
    public @NotNull DataExternalizer<List<CmSymbolInfo>> getValueExternalizer() {
        return CmSymbolInfo.CmSymbolInfoListExternalizer.INSTANCE;
    }

    @Override
    public int getVersion() {
        return 5; // Added array return type detection (Type[] name())
    }

    @Override
    public FileBasedIndex.@NotNull InputFilter getInputFilter() {
        return new DefaultFileTypeSpecificInputFilter(CmFileType.INSTANCE);
    }

    @Override
    public boolean dependsOnFileContent() {
        return true;
    }

    // ---- Static query methods ----

    /**
     * Finds all PsiElements corresponding to definitions of the given symbol name.
     * For non-cross-file symbol kinds (method, function, variable, etc.),
     * only returns results from the current file.
     * Cross-file kinds (class, enum, alias) search all project files.
     */
    public static @NotNull List<PsiElement> findDefinitionElements(@NotNull Project project,
                                                                     @NotNull String symbolName,
                                                                     @Nullable VirtualFile currentFile) {
        List<PsiElement> elements = new ArrayList<>();
        FileBasedIndex index = FileBasedIndex.getInstance();

        index.processValues(INDEX_ID, symbolName, null, (file, infoList) -> {
            // If not the current file, only include cross-file symbol kinds
            boolean isCurrentFile = currentFile != null && file.equals(currentFile);

            PsiFile psiFile = PsiManager.getInstance(project).findFile(file);
            if (psiFile != null) {
                for (CmSymbolInfo info : infoList) {
                    // Skip non-cross-file symbols from other files
                    if (!isCurrentFile && !info.getKind().isCrossFile()) {
                        continue;
                    }
                    PsiElement element = psiFile.findElementAt(info.getOffset());
                    if (element != null) {
                        elements.add(element);
                    }
                }
            }
            return true;
        }, GlobalSearchScope.allScope(project));

        return elements;
    }

    /**
     * Overload without current file — searches all files (legacy behavior).
     */
    public static @NotNull List<PsiElement> findDefinitionElements(@NotNull Project project,
                                                                     @NotNull String symbolName) {
        return findDefinitionElements(project, symbolName, null);
    }

    /**
     * Gets all symbol names indexed in the project.
     */
    public static @NotNull Set<String> getAllSymbolNames(@NotNull Project project) {
        Set<String> names = new HashSet<>();
        FileBasedIndex.getInstance().processAllKeys(INDEX_ID, name -> {
            names.add(name);
            return true;
        }, GlobalSearchScope.allScope(project), null);
        return names;
    }

    /**
     * Finds all definitions with their file info for navigation items.
     */
    public static void processDefinitionsWithFile(@NotNull Project project,
                                                    @NotNull String symbolName,
                                                    @NotNull DefinitionProcessor processor) {
        FileBasedIndex.getInstance().processValues(INDEX_ID, symbolName, null, (file, infoList) -> {
            for (CmSymbolInfo info : infoList) {
                processor.process(file, info);
            }
            return true;
        }, GlobalSearchScope.allScope(project));
    }

    @FunctionalInterface
    public interface DefinitionProcessor {
        void process(@NotNull VirtualFile file, @NotNull CmSymbolInfo info);
    }
}
