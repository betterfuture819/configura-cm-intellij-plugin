package com.configura.cm.lang;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.tree.IFileElementType;
import com.intellij.psi.tree.TokenSet;

/**
 * Token types for the CM language lexer.
 */
public interface CmTypes {

    // Whitespace
    IElementType WHITE_SPACE_TOKEN = new CmTokenType("WHITE_SPACE");

    // Comments
    IElementType LINE_COMMENT_TOKEN = new CmTokenType("LINE_COMMENT");
    IElementType BLOCK_COMMENT_TOKEN = new CmTokenType("BLOCK_COMMENT");
    IElementType DOC_COMMENT_TOKEN = new CmTokenType("DOC_COMMENT");

    // Literals
    IElementType STRING_LITERAL_TOKEN = new CmTokenType("STRING_LITERAL");
    IElementType CHAR_LITERAL_TOKEN = new CmTokenType("CHAR_LITERAL");
    IElementType INTEGER_LITERAL_TOKEN = new CmTokenType("INTEGER_LITERAL");
    IElementType FLOAT_LITERAL_TOKEN = new CmTokenType("FLOAT_LITERAL");
    IElementType HEX_COLOR_LITERAL_TOKEN = new CmTokenType("HEX_COLOR_LITERAL");
    IElementType SYMBOL_LITERAL_TOKEN = new CmTokenType("SYMBOL_LITERAL");

    // Identifiers
    IElementType IDENTIFIER_TOKEN = new CmTokenType("IDENTIFIER");
    IElementType TYPE_IDENTIFIER = new CmTokenType("TYPE_IDENTIFIER");

    // Directives
    IElementType DIRECTIVE_IF = new CmTokenType("DIRECTIVE_IF");
    IElementType DIRECTIVE_ELSE = new CmTokenType("DIRECTIVE_ELSE");
    IElementType DIRECTIVE_DISABLE = new CmTokenType("DIRECTIVE_DISABLE");

    // Access modifiers
    IElementType KEYWORD_PUBLIC = new CmTokenType("KEYWORD_PUBLIC");
    IElementType KEYWORD_PACKAGE = new CmTokenType("KEYWORD_PACKAGE");
    IElementType KEYWORD_PRIVATE = new CmTokenType("KEYWORD_PRIVATE");

    // Definition keywords
    IElementType KEYWORD_CLASS = new CmTokenType("KEYWORD_CLASS");
    IElementType KEYWORD_ENUM = new CmTokenType("KEYWORD_ENUM");
    IElementType KEYWORD_VALUE = new CmTokenType("KEYWORD_VALUE");
    IElementType KEYWORD_ALIAS = new CmTokenType("KEYWORD_ALIAS");
    IElementType KEYWORD_CONST = new CmTokenType("KEYWORD_CONST");
    IElementType KEYWORD_FUNCTION = new CmTokenType("KEYWORD_FUNCTION");
    IElementType KEYWORD_GLOBAL = new CmTokenType("KEYWORD_GLOBAL");
    IElementType KEYWORD_CONSTRUCTOR = new CmTokenType("KEYWORD_CONSTRUCTOR");
    IElementType KEYWORD_FINALIZER = new CmTokenType("KEYWORD_FINALIZER");
    IElementType KEYWORD_SUBROUTINE = new CmTokenType("KEYWORD_SUBROUTINE");
    IElementType KEYWORD_METHOD = new CmTokenType("KEYWORD_METHOD");

    // Type keywords
    IElementType KEYWORD_ABSTRACT = new CmTokenType("KEYWORD_ABSTRACT");
    IElementType KEYWORD_FINAL = new CmTokenType("KEYWORD_FINAL");
    IElementType KEYWORD_EXTEND = new CmTokenType("KEYWORD_EXTEND");
    IElementType KEYWORD_NARROW = new CmTokenType("KEYWORD_NARROW");
    IElementType KEYWORD_WIDEN = new CmTokenType("KEYWORD_WIDEN");
    IElementType KEYWORD_EXTENDS = new CmTokenType("KEYWORD_EXTENDS");

    // Control flow
    IElementType KEYWORD_IF = new CmTokenType("KEYWORD_IF");
    IElementType KEYWORD_ELSE = new CmTokenType("KEYWORD_ELSE");
    IElementType KEYWORD_SWITCH = new CmTokenType("KEYWORD_SWITCH");
    IElementType KEYWORD_CASE = new CmTokenType("KEYWORD_CASE");
    IElementType KEYWORD_DEFAULT = new CmTokenType("KEYWORD_DEFAULT");
    IElementType KEYWORD_WHILE = new CmTokenType("KEYWORD_WHILE");
    IElementType KEYWORD_DO = new CmTokenType("KEYWORD_DO");
    IElementType KEYWORD_FOR = new CmTokenType("KEYWORD_FOR");
    IElementType KEYWORD_BREAK = new CmTokenType("KEYWORD_BREAK");
    IElementType KEYWORD_CONTINUE = new CmTokenType("KEYWORD_CONTINUE");
    IElementType KEYWORD_RETURN = new CmTokenType("KEYWORD_RETURN");
    IElementType KEYWORD_RESULT = new CmTokenType("KEYWORD_RESULT");
    IElementType KEYWORD_GOTO = new CmTokenType("KEYWORD_GOTO");
    IElementType KEYWORD_THROW = new CmTokenType("KEYWORD_THROW");
    IElementType KEYWORD_TRY = new CmTokenType("KEYWORD_TRY");
    IElementType KEYWORD_CATCH = new CmTokenType("KEYWORD_CATCH");
    IElementType KEYWORD_FINALLY = new CmTokenType("KEYWORD_FINALLY");

    // Expression keywords
    IElementType KEYWORD_NEW = new CmTokenType("KEYWORD_NEW");
    IElementType KEYWORD_UNSAFE = new CmTokenType("KEYWORD_UNSAFE");
    IElementType KEYWORD_AS = new CmTokenType("KEYWORD_AS");
    IElementType KEYWORD_AND = new CmTokenType("KEYWORD_AND");
    IElementType KEYWORD_ANY = new CmTokenType("KEYWORD_ANY");
    IElementType KEYWORD_ALL = new CmTokenType("KEYWORD_ALL");

    // Directives and imports
    IElementType KEYWORD_IMPORT = new CmTokenType("KEYWORD_IMPORT");
    IElementType KEYWORD_USE = new CmTokenType("KEYWORD_USE");
    IElementType KEYWORD_DENY = new CmTokenType("KEYWORD_DENY");
    IElementType KEYWORD_INIT = new CmTokenType("KEYWORD_INIT");
    IElementType KEYWORD_EXPORT = new CmTokenType("KEYWORD_EXPORT");
    IElementType KEYWORD_SAFE = new CmTokenType("KEYWORD_SAFE");

    // Special values
    IElementType KEYWORD_THIS = new CmTokenType("KEYWORD_THIS");
    IElementType KEYWORD_SUPER = new CmTokenType("KEYWORD_SUPER");
    IElementType KEYWORD_NULL = new CmTokenType("KEYWORD_NULL");
    IElementType KEYWORD_TRUE = new CmTokenType("KEYWORD_TRUE");
    IElementType KEYWORD_FALSE = new CmTokenType("KEYWORD_FALSE");

    // Property keywords
    IElementType KEYWORD_ALIGN = new CmTokenType("KEYWORD_ALIGN");
    IElementType KEYWORD_BITSET = new CmTokenType("KEYWORD_BITSET");
    IElementType KEYWORD_BOX = new CmTokenType("KEYWORD_BOX");
    IElementType KEYWORD_CAST = new CmTokenType("KEYWORD_CAST");
    IElementType KEYWORD_COPY = new CmTokenType("KEYWORD_COPY");
    IElementType KEYWORD_DEPRECATED = new CmTokenType("KEYWORD_DEPRECATED");
    IElementType KEYWORD_DOMAIN = new CmTokenType("KEYWORD_DOMAIN");
    IElementType KEYWORD_ENCRYPTED = new CmTokenType("KEYWORD_ENCRYPTED");
    IElementType KEYWORD_FIELD = new CmTokenType("KEYWORD_FIELD");
    IElementType KEYWORD_FREE = new CmTokenType("KEYWORD_FREE");
    IElementType KEYWORD_IGNORE = new CmTokenType("KEYWORD_IGNORE");
    IElementType KEYWORD_INHERIT = new CmTokenType("KEYWORD_INHERIT");
    IElementType KEYWORD_INLINE = new CmTokenType("KEYWORD_INLINE");
    IElementType KEYWORD_INTRINSIC = new CmTokenType("KEYWORD_INTRINSIC");
    IElementType KEYWORD_KEEP = new CmTokenType("KEYWORD_KEEP");
    IElementType KEYWORD_LAZY = new CmTokenType("KEYWORD_LAZY");
    IElementType KEYWORD_MODIFY = new CmTokenType("KEYWORD_MODIFY");
    IElementType KEYWORD_NONFGLUE = new CmTokenType("KEYWORD_NONFGLUE");
    IElementType KEYWORD_NORETURN = new CmTokenType("KEYWORD_NORETURN");
    IElementType KEYWORD_NOTICE = new CmTokenType("KEYWORD_NOTICE");
    IElementType KEYWORD_OF = new CmTokenType("KEYWORD_OF");
    IElementType KEYWORD_ONCE = new CmTokenType("KEYWORD_ONCE");
    IElementType KEYWORD_OPTIMIZE = new CmTokenType("KEYWORD_OPTIMIZE");
    IElementType KEYWORD_PURE = new CmTokenType("KEYWORD_PURE");
    IElementType KEYWORD_READABLE = new CmTokenType("KEYWORD_READABLE");
    IElementType KEYWORD_REFERENCE = new CmTokenType("KEYWORD_REFERENCE");
    IElementType KEYWORD_REGISTER = new CmTokenType("KEYWORD_REGISTER");
    IElementType KEYWORD_REPLACE = new CmTokenType("KEYWORD_REPLACE");
    IElementType KEYWORD_REPLACING = new CmTokenType("KEYWORD_REPLACING");
    IElementType KEYWORD_REFERRED = new CmTokenType("KEYWORD_REFERRED");
    IElementType KEYWORD_REQUIRE = new CmTokenType("KEYWORD_REQUIRE");
    IElementType KEYWORD_RIGID = new CmTokenType("KEYWORD_RIGID");
    IElementType KEYWORD_SHALLOW = new CmTokenType("KEYWORD_SHALLOW");
    IElementType KEYWORD_STDCALL = new CmTokenType("KEYWORD_STDCALL");
    IElementType KEYWORD_STREAM = new CmTokenType("KEYWORD_STREAM");
    IElementType KEYWORD_THISCALL = new CmTokenType("KEYWORD_THISCALL");
    IElementType KEYWORD_UNCOPYABLE = new CmTokenType("KEYWORD_UNCOPYABLE");
    IElementType KEYWORD_UNSTREAMABLE = new CmTokenType("KEYWORD_UNSTREAMABLE");
    IElementType KEYWORD_USING = new CmTokenType("KEYWORD_USING");
    IElementType KEYWORD_VAR = new CmTokenType("KEYWORD_VAR");

    // Special statement keywords
    IElementType KEYWORD_BUG = new CmTokenType("KEYWORD_BUG");
    IElementType KEYWORD_CALL = new CmTokenType("KEYWORD_CALL");
    IElementType KEYWORD_DEBUG_BREAK = new CmTokenType("KEYWORD_DEBUG_BREAK");
    IElementType KEYWORD_DEBUG_OUTPUT = new CmTokenType("KEYWORD_DEBUG_OUTPUT");
    IElementType KEYWORD_DEVASSERT = new CmTokenType("KEYWORD_DEVASSERT");
    IElementType KEYWORD_EVERY = new CmTokenType("KEYWORD_EVERY");
    IElementType KEYWORD_FIX = new CmTokenType("KEYWORD_FIX");
    IElementType KEYWORD_IN = new CmTokenType("KEYWORD_IN");
    IElementType KEYWORD_PTIME = new CmTokenType("KEYWORD_PTIME");
    IElementType KEYWORD_RECURSION = new CmTokenType("KEYWORD_RECURSION");
    IElementType KEYWORD_RELEASE = new CmTokenType("KEYWORD_RELEASE");
    IElementType KEYWORD_SET = new CmTokenType("KEYWORD_SET");
    IElementType KEYWORD_TODO = new CmTokenType("KEYWORD_TODO");
    IElementType KEYWORD_TRACE = new CmTokenType("KEYWORD_TRACE");
    IElementType KEYWORD_TRACK_MEMORY = new CmTokenType("KEYWORD_TRACK_MEMORY");
    IElementType KEYWORD_VISIBLE = new CmTokenType("KEYWORD_VISIBLE");
    IElementType KEYWORD_WARNING = new CmTokenType("KEYWORD_WARNING");
    IElementType KEYWORD_PROTECT = new CmTokenType("KEYWORD_PROTECT");

    // Built-in types
    IElementType BUILTIN_TYPE = new CmTokenType("BUILTIN_TYPE");

    // Operators
    IElementType OPERATOR_EQ = new CmTokenType("OPERATOR_EQ");
    IElementType OPERATOR_PLUS = new CmTokenType("OPERATOR_PLUS");
    IElementType OPERATOR_MINUS = new CmTokenType("OPERATOR_MINUS");
    IElementType OPERATOR_STAR = new CmTokenType("OPERATOR_STAR");
    IElementType OPERATOR_SLASH = new CmTokenType("OPERATOR_SLASH");
    IElementType OPERATOR_PERCENT = new CmTokenType("OPERATOR_PERCENT");
    IElementType OPERATOR_EQEQ = new CmTokenType("OPERATOR_EQEQ");
    IElementType OPERATOR_NEQ = new CmTokenType("OPERATOR_NEQ");
    IElementType OPERATOR_LT = new CmTokenType("OPERATOR_LT");
    IElementType OPERATOR_GT = new CmTokenType("OPERATOR_GT");
    IElementType OPERATOR_LTE = new CmTokenType("OPERATOR_LTE");
    IElementType OPERATOR_GTE = new CmTokenType("OPERATOR_GTE");
    IElementType OPERATOR_AND = new CmTokenType("OPERATOR_AND");
    IElementType OPERATOR_OR = new CmTokenType("OPERATOR_OR");
    IElementType OPERATOR_NOT = new CmTokenType("OPERATOR_NOT");
    IElementType OPERATOR_TILDE = new CmTokenType("OPERATOR_TILDE");
    IElementType OPERATOR_BIT_AND = new CmTokenType("OPERATOR_BIT_AND");
    IElementType OPERATOR_BIT_OR = new CmTokenType("OPERATOR_BIT_OR");
    IElementType OPERATOR_BIT_XOR = new CmTokenType("OPERATOR_BIT_XOR");
    IElementType OPERATOR_SHL = new CmTokenType("OPERATOR_SHL");
    IElementType OPERATOR_SHR = new CmTokenType("OPERATOR_SHR");
    IElementType OPERATOR_PLUS_EQ = new CmTokenType("OPERATOR_PLUS_EQ");
    IElementType OPERATOR_MINUS_EQ = new CmTokenType("OPERATOR_MINUS_EQ");
    IElementType OPERATOR_STAR_EQ = new CmTokenType("OPERATOR_STAR_EQ");
    IElementType OPERATOR_SLASH_EQ = new CmTokenType("OPERATOR_SLASH_EQ");
    IElementType OPERATOR_PERCENT_EQ = new CmTokenType("OPERATOR_PERCENT_EQ");
    IElementType OPERATOR_AND_EQ = new CmTokenType("OPERATOR_AND_EQ");
    IElementType OPERATOR_OR_EQ = new CmTokenType("OPERATOR_OR_EQ");
    IElementType OPERATOR_XOR_EQ = new CmTokenType("OPERATOR_XOR_EQ");
    IElementType OPERATOR_SHL_EQ = new CmTokenType("OPERATOR_SHL_EQ");
    IElementType OPERATOR_SHR_EQ = new CmTokenType("OPERATOR_SHR_EQ");
    IElementType OPERATOR_ARROW = new CmTokenType("OPERATOR_ARROW");
    IElementType OPERATOR_QUESTION = new CmTokenType("OPERATOR_QUESTION");
    IElementType OPERATOR_COLON = new CmTokenType("OPERATOR_COLON");
    IElementType OPERATOR_INC = new CmTokenType("OPERATOR_INC");
    IElementType OPERATOR_DEC = new CmTokenType("OPERATOR_DEC");
    IElementType OPERATOR_ELLIPSIS = new CmTokenType("OPERATOR_ELLIPSIS");

    // Delimiters
    IElementType LBRACE = new CmTokenType("LBRACE");
    IElementType RBRACE = new CmTokenType("RBRACE");
    IElementType LPAREN = new CmTokenType("LPAREN");
    IElementType RPAREN = new CmTokenType("RPAREN");
    IElementType LBRACKET = new CmTokenType("LBRACKET");
    IElementType RBRACKET = new CmTokenType("RBRACKET");
    IElementType SEMICOLON = new CmTokenType("SEMICOLON");
    IElementType COMMA = new CmTokenType("COMMA");
    IElementType DOT = new CmTokenType("DOT");

    // Bad character
    IElementType BAD_CHARACTER = new CmTokenType("BAD_CHARACTER");

    // Token sets for syntax highlighting grouping
    TokenSet COMMENTS = TokenSet.create(LINE_COMMENT_TOKEN, BLOCK_COMMENT_TOKEN, DOC_COMMENT_TOKEN);

    TokenSet STRINGS = TokenSet.create(STRING_LITERAL_TOKEN, CHAR_LITERAL_TOKEN);

    TokenSet NUMBERS = TokenSet.create(INTEGER_LITERAL_TOKEN, FLOAT_LITERAL_TOKEN);

    TokenSet KEYWORDS = TokenSet.create(
            KEYWORD_PUBLIC, KEYWORD_PACKAGE, KEYWORD_PRIVATE,
            KEYWORD_CLASS, KEYWORD_ENUM, KEYWORD_VALUE, KEYWORD_ALIAS, KEYWORD_CONST,
            KEYWORD_FUNCTION, KEYWORD_GLOBAL, KEYWORD_CONSTRUCTOR, KEYWORD_FINALIZER,
            KEYWORD_SUBROUTINE, KEYWORD_METHOD,
            KEYWORD_ABSTRACT, KEYWORD_FINAL, KEYWORD_EXTEND, KEYWORD_NARROW,
            KEYWORD_WIDEN, KEYWORD_EXTENDS,
            KEYWORD_IF, KEYWORD_ELSE, KEYWORD_SWITCH, KEYWORD_CASE, KEYWORD_DEFAULT,
            KEYWORD_WHILE, KEYWORD_DO, KEYWORD_FOR, KEYWORD_BREAK, KEYWORD_CONTINUE,
            KEYWORD_RETURN, KEYWORD_RESULT, KEYWORD_GOTO,
            KEYWORD_THROW, KEYWORD_TRY, KEYWORD_CATCH, KEYWORD_FINALLY,
            KEYWORD_NEW, KEYWORD_UNSAFE, KEYWORD_AS, KEYWORD_AND, KEYWORD_ANY, KEYWORD_ALL,
            KEYWORD_IMPORT, KEYWORD_USE, KEYWORD_DENY, KEYWORD_INIT, KEYWORD_EXPORT, KEYWORD_SAFE,
            KEYWORD_THIS, KEYWORD_SUPER, KEYWORD_NULL, KEYWORD_TRUE, KEYWORD_FALSE,
            KEYWORD_BUG, KEYWORD_CALL, KEYWORD_DEBUG_BREAK, KEYWORD_DEBUG_OUTPUT,
            KEYWORD_DEVASSERT, KEYWORD_EVERY, KEYWORD_FIX, KEYWORD_IN,
            KEYWORD_PTIME, KEYWORD_RECURSION, KEYWORD_RELEASE, KEYWORD_SET,
            KEYWORD_TODO, KEYWORD_TRACE, KEYWORD_TRACK_MEMORY,
            KEYWORD_VISIBLE, KEYWORD_WARNING, KEYWORD_PROTECT
    );

    TokenSet PROPERTY_KEYWORDS = TokenSet.create(
            KEYWORD_ALIGN, KEYWORD_BITSET, KEYWORD_BOX, KEYWORD_CAST, KEYWORD_COPY,
            KEYWORD_DEPRECATED, KEYWORD_DOMAIN, KEYWORD_ENCRYPTED, KEYWORD_FIELD,
            KEYWORD_FREE, KEYWORD_IGNORE, KEYWORD_INHERIT, KEYWORD_INLINE,
            KEYWORD_INTRINSIC, KEYWORD_KEEP, KEYWORD_LAZY, KEYWORD_MODIFY,
            KEYWORD_NONFGLUE, KEYWORD_NORETURN, KEYWORD_NOTICE, KEYWORD_OF,
            KEYWORD_ONCE, KEYWORD_OPTIMIZE, KEYWORD_PURE, KEYWORD_READABLE,
            KEYWORD_REFERENCE, KEYWORD_REGISTER, KEYWORD_REPLACE, KEYWORD_REPLACING,
            KEYWORD_REFERRED, KEYWORD_REQUIRE, KEYWORD_RIGID, KEYWORD_SHALLOW,
            KEYWORD_STDCALL, KEYWORD_STREAM, KEYWORD_THISCALL,
            KEYWORD_UNCOPYABLE, KEYWORD_UNSTREAMABLE, KEYWORD_USING, KEYWORD_VAR
    );

    TokenSet BUILTIN_TYPES = TokenSet.create(BUILTIN_TYPE);

    TokenSet OPERATORS = TokenSet.create(
            OPERATOR_EQ, OPERATOR_PLUS, OPERATOR_MINUS, OPERATOR_STAR, OPERATOR_SLASH,
            OPERATOR_PERCENT, OPERATOR_EQEQ, OPERATOR_NEQ, OPERATOR_LT, OPERATOR_GT,
            OPERATOR_LTE, OPERATOR_GTE, OPERATOR_AND, OPERATOR_OR, OPERATOR_NOT,
            OPERATOR_TILDE, OPERATOR_BIT_AND, OPERATOR_BIT_OR, OPERATOR_BIT_XOR,
            OPERATOR_SHL, OPERATOR_SHR, OPERATOR_PLUS_EQ, OPERATOR_MINUS_EQ,
            OPERATOR_STAR_EQ, OPERATOR_SLASH_EQ, OPERATOR_PERCENT_EQ,
            OPERATOR_AND_EQ, OPERATOR_OR_EQ, OPERATOR_XOR_EQ,
            OPERATOR_SHL_EQ, OPERATOR_SHR_EQ, OPERATOR_ARROW,
            OPERATOR_QUESTION, OPERATOR_COLON, OPERATOR_INC, OPERATOR_DEC,
            OPERATOR_ELLIPSIS
    );

    TokenSet BRACES = TokenSet.create(LBRACE, RBRACE);
    TokenSet PARENTHESES = TokenSet.create(LPAREN, RPAREN);
    TokenSet BRACKETS = TokenSet.create(LBRACKET, RBRACKET);

    // File element type for PSI tree
    IFileElementType CM_FILE = new IFileElementType("CM_FILE", CmLanguage.INSTANCE);
}
