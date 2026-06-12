package com.configura.cm.highlight;

import com.configura.cm.lang.CmLexer;
import com.configura.cm.lang.CmTypes;
import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.HighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;

import static com.intellij.openapi.editor.colors.TextAttributesKey.createTextAttributesKey;

/**
 * Syntax highlighter for CM language.
 * Maps token types to text attribute keys for coloring.
 */
public class CmSyntaxHighlighter extends SyntaxHighlighterBase {

    // Text attribute keys
    public static final TextAttributesKey LINE_COMMENT =
            createTextAttributesKey("CM_LINE_COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT);
    public static final TextAttributesKey BLOCK_COMMENT =
            createTextAttributesKey("CM_BLOCK_COMMENT", DefaultLanguageHighlighterColors.BLOCK_COMMENT);
    public static final TextAttributesKey DOC_COMMENT =
            createTextAttributesKey("CM_DOC_COMMENT", DefaultLanguageHighlighterColors.DOC_COMMENT);

    public static final TextAttributesKey KEYWORD =
            createTextAttributesKey("CM_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD);
    public static final TextAttributesKey PROPERTY_KEYWORD =
            createTextAttributesKey("CM_PROPERTY_KEYWORD", DefaultLanguageHighlighterColors.METADATA);

    public static final TextAttributesKey STRING =
            createTextAttributesKey("CM_STRING", DefaultLanguageHighlighterColors.STRING);

    public static final TextAttributesKey NUMBER =
            createTextAttributesKey("CM_NUMBER", DefaultLanguageHighlighterColors.NUMBER);

    public static final TextAttributesKey BUILTIN_TYPE =
            createTextAttributesKey("CM_BUILTIN_TYPE", DefaultLanguageHighlighterColors.CLASS_NAME);

    public static final TextAttributesKey TYPE_IDENTIFIER =
            createTextAttributesKey("CM_TYPE_IDENTIFIER", DefaultLanguageHighlighterColors.CLASS_REFERENCE);

    public static final TextAttributesKey OPERATOR =
            createTextAttributesKey("CM_OPERATOR", DefaultLanguageHighlighterColors.OPERATION_SIGN);

    public static final TextAttributesKey BRACES =
            createTextAttributesKey("CM_BRACES", DefaultLanguageHighlighterColors.BRACES);
    public static final TextAttributesKey PARENTHESES =
            createTextAttributesKey("CM_PARENTHESES", DefaultLanguageHighlighterColors.PARENTHESES);
    public static final TextAttributesKey BRACKETS =
            createTextAttributesKey("CM_BRACKETS", DefaultLanguageHighlighterColors.BRACKETS);

    public static final TextAttributesKey SEMICOLON =
            createTextAttributesKey("CM_SEMICOLON", DefaultLanguageHighlighterColors.SEMICOLON);
    public static final TextAttributesKey COMMA =
            createTextAttributesKey("CM_COMMA", DefaultLanguageHighlighterColors.COMMA);
    public static final TextAttributesKey DOT =
            createTextAttributesKey("CM_DOT", DefaultLanguageHighlighterColors.DOT);

    public static final TextAttributesKey IDENTIFIER =
            createTextAttributesKey("CM_IDENTIFIER", DefaultLanguageHighlighterColors.IDENTIFIER);

    public static final TextAttributesKey DIRECTIVE =
            createTextAttributesKey("CM_DIRECTIVE", DefaultLanguageHighlighterColors.METADATA);

    public static final TextAttributesKey HEX_COLOR =
            createTextAttributesKey("CM_HEX_COLOR", DefaultLanguageHighlighterColors.NUMBER);

    public static final TextAttributesKey SYMBOL =
            createTextAttributesKey("CM_SYMBOL", DefaultLanguageHighlighterColors.STRING);

    public static final TextAttributesKey BAD_CHARACTER =
            createTextAttributesKey("CM_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER);

    // Attribute key arrays for reuse
    private static final TextAttributesKey[] LINE_COMMENT_KEYS = {LINE_COMMENT};
    private static final TextAttributesKey[] BLOCK_COMMENT_KEYS = {BLOCK_COMMENT};
    private static final TextAttributesKey[] DOC_COMMENT_KEYS = {DOC_COMMENT};
    private static final TextAttributesKey[] KEYWORD_KEYS = {KEYWORD};
    private static final TextAttributesKey[] PROPERTY_KEYWORD_KEYS = {PROPERTY_KEYWORD};
    private static final TextAttributesKey[] STRING_KEYS = {STRING};
    private static final TextAttributesKey[] NUMBER_KEYS = {NUMBER};
    private static final TextAttributesKey[] BUILTIN_TYPE_KEYS = {BUILTIN_TYPE};
    private static final TextAttributesKey[] TYPE_IDENTIFIER_KEYS = {TYPE_IDENTIFIER};
    private static final TextAttributesKey[] OPERATOR_KEYS = {OPERATOR};
    private static final TextAttributesKey[] BRACES_KEYS = {BRACES};
    private static final TextAttributesKey[] PARENTHESES_KEYS = {PARENTHESES};
    private static final TextAttributesKey[] BRACKETS_KEYS = {BRACKETS};
    private static final TextAttributesKey[] SEMICOLON_KEYS = {SEMICOLON};
    private static final TextAttributesKey[] COMMA_KEYS = {COMMA};
    private static final TextAttributesKey[] DOT_KEYS = {DOT};
    private static final TextAttributesKey[] IDENTIFIER_KEYS = {IDENTIFIER};
    private static final TextAttributesKey[] DIRECTIVE_KEYS = {DIRECTIVE};
    private static final TextAttributesKey[] HEX_COLOR_KEYS = {HEX_COLOR};
    private static final TextAttributesKey[] SYMBOL_KEYS = {SYMBOL};
    private static final TextAttributesKey[] BAD_CHARACTER_KEYS = {BAD_CHARACTER};
    private static final TextAttributesKey[] EMPTY_KEYS = {};

    @Override
    public @NotNull Lexer getHighlightingLexer() {
        return new CmLexer();
    }

    @Override
    public TextAttributesKey @NotNull [] getTokenHighlights(IElementType tokenType) {
        if (tokenType.equals(CmTypes.LINE_COMMENT_TOKEN)) return LINE_COMMENT_KEYS;
        if (tokenType.equals(CmTypes.BLOCK_COMMENT_TOKEN)) return BLOCK_COMMENT_KEYS;
        if (tokenType.equals(CmTypes.DOC_COMMENT_TOKEN)) return DOC_COMMENT_KEYS;

        if (CmTypes.KEYWORDS.contains(tokenType)) return KEYWORD_KEYS;
        if (CmTypes.PROPERTY_KEYWORDS.contains(tokenType)) return PROPERTY_KEYWORD_KEYS;

        if (tokenType.equals(CmTypes.STRING_LITERAL_TOKEN)) return STRING_KEYS;
        if (tokenType.equals(CmTypes.CHAR_LITERAL_TOKEN)) return STRING_KEYS;

        if (CmTypes.NUMBERS.contains(tokenType)) return NUMBER_KEYS;

        if (tokenType.equals(CmTypes.BUILTIN_TYPE)) return BUILTIN_TYPE_KEYS;
        if (tokenType.equals(CmTypes.TYPE_IDENTIFIER)) return TYPE_IDENTIFIER_KEYS;

        if (CmTypes.OPERATORS.contains(tokenType)) return OPERATOR_KEYS;

        if (CmTypes.BRACES.contains(tokenType)) return BRACES_KEYS;
        if (CmTypes.PARENTHESES.contains(tokenType)) return PARENTHESES_KEYS;
        if (CmTypes.BRACKETS.contains(tokenType)) return BRACKETS_KEYS;

        if (tokenType.equals(CmTypes.SEMICOLON)) return SEMICOLON_KEYS;
        if (tokenType.equals(CmTypes.COMMA)) return COMMA_KEYS;
        if (tokenType.equals(CmTypes.DOT)) return DOT_KEYS;

        if (tokenType.equals(CmTypes.IDENTIFIER_TOKEN)) return IDENTIFIER_KEYS;

        if (tokenType.equals(CmTypes.DIRECTIVE_IF) ||
                tokenType.equals(CmTypes.DIRECTIVE_ELSE) ||
                tokenType.equals(CmTypes.DIRECTIVE_DISABLE)) return DIRECTIVE_KEYS;

        if (tokenType.equals(CmTypes.HEX_COLOR_LITERAL_TOKEN)) return HEX_COLOR_KEYS;
        if (tokenType.equals(CmTypes.SYMBOL_LITERAL_TOKEN)) return SYMBOL_KEYS;

        if (tokenType.equals(CmTypes.BAD_CHARACTER)) return BAD_CHARACTER_KEYS;

        return EMPTY_KEYS;
    }
}
