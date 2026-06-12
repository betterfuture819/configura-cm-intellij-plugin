package com.configura.cm.lang;

import com.intellij.lang.ASTNode;
import com.intellij.lang.ParserDefinition;
import com.intellij.lang.PsiParser;
import com.intellij.lexer.Lexer;
import com.intellij.openapi.project.Project;
import com.intellij.psi.FileViewProvider;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.tree.IFileElementType;
import com.intellij.psi.tree.TokenSet;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import org.jetbrains.annotations.NotNull;

/**
 * Minimal parser definition for Configura CM language.
 * Creates a flat PSI tree where the file node contains all tokens as direct children.
 * This provides the PSI infrastructure needed for navigation features without
 * implementing a full grammar parser.
 */
public class CmParserDefinition implements ParserDefinition {

    @Override
    public @NotNull Lexer createLexer(Project project) {
        return new CmLexer();
    }

    @Override
    public @NotNull PsiParser createParser(Project project) {
        return new CmParser();
    }

    @Override
    public @NotNull IFileElementType getFileNodeType() {
        return CmTypes.CM_FILE;
    }

    @Override
    public @NotNull PsiFile createFile(@NotNull FileViewProvider viewProvider) {
        return new CmFile(viewProvider);
    }

    @Override
    public @NotNull PsiElement createElement(ASTNode node) {
        return new ASTWrapperPsiElement(node);
    }

    @Override
    public @NotNull TokenSet getWhitespaceTokens() {
        return TokenSet.create(CmTypes.WHITE_SPACE_TOKEN);
    }

    @Override
    public @NotNull TokenSet getCommentTokens() {
        return CmTypes.COMMENTS;
    }

    @Override
    public @NotNull TokenSet getStringLiteralElements() {
        return CmTypes.STRINGS;
    }

    /**
     * Minimal parser that wraps all tokens in a single FILE node.
     * Does not perform any structural parsing - just advances through all tokens.
     */
    private static class CmParser implements PsiParser {

        @Override
        public @NotNull ASTNode parse(@NotNull com.intellij.psi.tree.IElementType root,
                                       @NotNull com.intellij.lang.PsiBuilder builder) {
            com.intellij.lang.PsiBuilder.Marker rootMarker = builder.mark();
            while (!builder.eof()) {
                builder.advanceLexer();
            }
            rootMarker.done(root);
            return builder.getTreeBuilt();
        }
    }
}
