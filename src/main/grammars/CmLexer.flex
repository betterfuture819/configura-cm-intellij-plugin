package com.configura.cm.lang;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import static com.configura.cm.lang.CmTypes.*;

%%

%class _CmLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType

%{
    private int braceDepth = 0;
%}

// Character classes
DIGIT = [0-9]
HEX_DIGIT = [0-9a-fA-F]
OCT_DIGIT = [0-7]
LETTER = [a-zA-Z_]
IDENTIFIER = {LETTER}({LETTER}|{DIGIT})*
CAPITALIZED_IDENTIFIER = [A-Z]({LETTER}|{DIGIT})*
LOWERCASE_IDENTIFIER = [a-z]({LETTER}|{DIGIT})*

// Whitespace and comments
WHITE_SPACE = [\ \t\f]+
LINE_COMMENT = "//"[^\r\n]*
DOC_COMMENT = "/**"([^*]|\*+[^*/])*\*+"/"

// String and character literals
ESCAPE_SEQUENCE = \\([\\\'\"0abfnrtv]|x{HEX_DIGIT}{1,4}|u{HEX_DIGIT}{4})
STRING_LITERAL = \"([^\"\\\r\n]|{ESCAPE_SEQUENCE})*\"
CHAR_LITERAL = '([^'\\\r\n]|{ESCAPE_SEQUENCE})'

// Number literals
INTEGER_LITERAL = {DIGIT}+|0[xX]{HEX_DIGIT}+|0[oO]{OCT_DIGIT}+|0[bB][01]+
FLOAT_LITERAL = {DIGIT}+\.{DIGIT}+([eE][+-]?{DIGIT}+)?|{DIGIT}+[eE][+-]?{DIGIT}+

// Hex color literal (CM-specific: #RRGGBB or #RRGGBBAA)
HEX_COLOR_LITERAL = "#"{HEX_DIGIT}{6,8}

// Symbol literal
SYMBOL_LITERAL = "#"{IDENTIFIER}

// Newline
NEWLINE = \r\n|\r|\n

%state BLOCK_COMMENT
%state STRING_STATE
%state CHAR_STATE

%%

<YYINITIAL> {
    {WHITE_SPACE}              { return WHITE_SPACE_TOKEN; }
    {NEWLINE}                  { return WHITE_SPACE_TOKEN; }

    // Comments
    {DOC_COMMENT}              { return DOC_COMMENT_TOKEN; }
    {LINE_COMMENT}             { return LINE_COMMENT_TOKEN; }
    "/*"                       { yybegin(BLOCK_COMMENT); return BLOCK_COMMENT_TOKEN; }

    // Directives
    "#if"                      { return DIRECTIVE_IF; }
    "#else"                    { return DIRECTIVE_ELSE; }
    "#disable"                 { return DIRECTIVE_DISABLE; }

    // Hex color literal (must come before symbol literal)
    "#"{HEX_DIGIT}{6,8}       { return HEX_COLOR_LITERAL_TOKEN; }

    // Symbol literal
    "#"{IDENTIFIER}            { return SYMBOL_LITERAL_TOKEN; }

    // String literal
    {STRING_LITERAL}           { return STRING_LITERAL_TOKEN; }

    // Character literal
    {CHAR_LITERAL}             { return CHAR_LITERAL_TOKEN; }

    // Number literals
    {FLOAT_LITERAL}            { return FLOAT_LITERAL_TOKEN; }
    {INTEGER_LITERAL}          { return INTEGER_LITERAL_TOKEN; }

    // Access modifiers
    "public"                   { return KEYWORD_PUBLIC; }
    "package"                  { return KEYWORD_PACKAGE; }
    "private"                  { return KEYWORD_PRIVATE; }

    // Definition keywords
    "class"                    { return KEYWORD_CLASS; }
    "enum"                     { return KEYWORD_ENUM; }
    "value"                    { return KEYWORD_VALUE; }
    "alias"                    { return KEYWORD_ALIAS; }
    "const"                    { return KEYWORD_CONST; }
    "function"                 { return KEYWORD_FUNCTION; }
    "global"                   { return KEYWORD_GLOBAL; }
    "constructor"              { return KEYWORD_CONSTRUCTOR; }
    "finalizer"                { return KEYWORD_FINALIZER; }
    "subroutine"               { return KEYWORD_SUBROUTINE; }
    "method"                   { return KEYWORD_METHOD; }

    // Type keywords
    "abstract"                 { return KEYWORD_ABSTRACT; }
    "final"                    { return KEYWORD_FINAL; }
    "extend"                   { return KEYWORD_EXTEND; }
    "narrow"                   { return KEYWORD_NARROW; }
    "widen"                    { return KEYWORD_WIDEN; }
    "extends"                  { return KEYWORD_EXTENDS; }

    // Control flow
    "if"                       { return KEYWORD_IF; }
    "else"                     { return KEYWORD_ELSE; }
    "switch"                   { return KEYWORD_SWITCH; }
    "case"                     { return KEYWORD_CASE; }
    "default"                  { return KEYWORD_DEFAULT; }
    "while"                    { return KEYWORD_WHILE; }
    "do"                       { return KEYWORD_DO; }
    "for"                      { return KEYWORD_FOR; }
    "break"                    { return KEYWORD_BREAK; }
    "continue"                 { return KEYWORD_CONTINUE; }
    "return"                   { return KEYWORD_RETURN; }
    "result"                   { return KEYWORD_RESULT; }
    "goto"                     { return KEYWORD_GOTO; }
    "throw"                    { return KEYWORD_THROW; }
    "try"                      { return KEYWORD_TRY; }
    "catch"                    { return KEYWORD_CATCH; }
    "finally"                  { return KEYWORD_FINALLY; }

    // Expression keywords
    "new"                      { return KEYWORD_NEW; }
    "unsafe"                   { return KEYWORD_UNSAFE; }
    "as"                       { return KEYWORD_AS; }
    "and"                      { return KEYWORD_AND; }
    "any"                      { return KEYWORD_ANY; }
    "all"                      { return KEYWORD_ALL; }

    // Directives and imports
    "import"                   { return KEYWORD_IMPORT; }
    "use"                      { return KEYWORD_USE; }
    "deny"                     { return KEYWORD_DENY; }
    "init"                     { return KEYWORD_INIT; }
    "export"                   { return KEYWORD_EXPORT; }
    "safe"                     { return KEYWORD_SAFE; }

    // Special keywords
    "this"                     { return KEYWORD_THIS; }
    "super"                    { return KEYWORD_SUPER; }
    "null"                     { return KEYWORD_NULL; }
    "true"                     { return KEYWORD_TRUE; }
    "false"                    { return KEYWORD_FALSE; }

    // Class/enum/field/function properties
    "align"                    { return KEYWORD_ALIGN; }
    "bitset"                   { return KEYWORD_BITSET; }
    "box"                      { return KEYWORD_BOX; }
    "cast"                     { return KEYWORD_CAST; }
    "copy"                     { return KEYWORD_COPY; }
    "deprecated"               { return KEYWORD_DEPRECATED; }
    "domain"                   { return KEYWORD_DOMAIN; }
    "encrypted"                { return KEYWORD_ENCRYPTED; }
    "field"                    { return KEYWORD_FIELD; }
    "free"                     { return KEYWORD_FREE; }
    "ignore"                   { return KEYWORD_IGNORE; }
    "inherit"                  { return KEYWORD_INHERIT; }
    "inline"                   { return KEYWORD_INLINE; }
    "intrinsic"                { return KEYWORD_INTRINSIC; }
    "keep"                     { return KEYWORD_KEEP; }
    "lazy"                     { return KEYWORD_LAZY; }
    "modify"                   { return KEYWORD_MODIFY; }
    "nonfglue"                 { return KEYWORD_NONFGLUE; }
    "noreturn"                 { return KEYWORD_NORETURN; }
    "notice"                   { return KEYWORD_NOTICE; }
    "of"                       { return KEYWORD_OF; }
    "once"                     { return KEYWORD_ONCE; }
    "optimize"                 { return KEYWORD_OPTIMIZE; }
    "pure"                     { return KEYWORD_PURE; }
    "readable"                 { return KEYWORD_READABLE; }
    "reference"                { return KEYWORD_REFERENCE; }
    "register"                 { return KEYWORD_REGISTER; }
    "replace"                  { return KEYWORD_REPLACE; }
    "replacing"                { return KEYWORD_REPLACING; }
    "referred"                 { return KEYWORD_REFERRED; }
    "require"                  { return KEYWORD_REQUIRE; }
    "rigid"                    { return KEYWORD_RIGID; }
    "shallow"                  { return KEYWORD_SHALLOW; }
    "stdcall"                  { return KEYWORD_STDCALL; }
    "stream"                   { return KEYWORD_STREAM; }
    "thiscall"                 { return KEYWORD_THISCALL; }
    "uncopyable"               { return KEYWORD_UNCOPYABLE; }
    "unstreamable"             { return KEYWORD_UNSTREAMABLE; }
    "using"                    { return KEYWORD_USING; }
    "var"                      { return KEYWORD_VAR; }

    // Built-in types
    "angle"                    { return BUILTIN_TYPE; }
    "angleF"                   { return BUILTIN_TYPE; }
    "bool"                     { return BUILTIN_TYPE; }
    "byte"                     { return BUILTIN_TYPE; }
    "cchar"                    { return BUILTIN_TYPE; }
    "cstr"                     { return BUILTIN_TYPE; }
    "char"                     { return BUILTIN_TYPE; }
    "color"                    { return BUILTIN_TYPE; }
    "double"                   { return BUILTIN_TYPE; }
    "float"                    { return BUILTIN_TYPE; }
    "int"                      { return BUILTIN_TYPE; }
    "int8"                     { return BUILTIN_TYPE; }
    "int16"                    { return BUILTIN_TYPE; }
    "int64"                    { return BUILTIN_TYPE; }
    "nat"                      { return BUILTIN_TYPE; }
    "nat64"                    { return BUILTIN_TYPE; }
    "Object"                   { return BUILTIN_TYPE; }
    "point"                    { return BUILTIN_TYPE; }
    "point2D"                  { return BUILTIN_TYPE; }
    "pointI"                   { return BUILTIN_TYPE; }
    "sizeI"                    { return BUILTIN_TYPE; }
    "SrcRef"                   { return BUILTIN_TYPE; }
    "str"                      { return BUILTIN_TYPE; }
    "str8"                     { return BUILTIN_TYPE; }
    "symbol"                   { return BUILTIN_TYPE; }
    "void"                     { return BUILTIN_TYPE; }
    "word"                     { return BUILTIN_TYPE; }
    "word64"                   { return BUILTIN_TYPE; }

    // Special statement keywords
    "bug"                      { return KEYWORD_BUG; }
    "call"                     { return KEYWORD_CALL; }
    "debugBreak"               { return KEYWORD_DEBUG_BREAK; }
    "debugOutput"              { return KEYWORD_DEBUG_OUTPUT; }
    "devassert"                { return KEYWORD_DEVASSERT; }
    "every"                    { return KEYWORD_EVERY; }
    "fix"                      { return KEYWORD_FIX; }
    "in"                       { return KEYWORD_IN; }
    "ptime"                    { return KEYWORD_PTIME; }
    "recursion"                { return KEYWORD_RECURSION; }
    "release"                  { return KEYWORD_RELEASE; }
    "set"                      { return KEYWORD_SET; }
    "TODO"                     { return KEYWORD_TODO; }
    "trace"                    { return KEYWORD_TRACE; }
    "trackMemoryLeaks"         { return KEYWORD_TRACK_MEMORY; }
    "visible"                  { return KEYWORD_VISIBLE; }
    "warning"                  { return KEYWORD_WARNING; }
    "protect"                  { return KEYWORD_PROTECT; }

    // Capitalized identifiers (types)
    {CAPITALIZED_IDENTIFIER}   { return TYPE_IDENTIFIER; }

    // Regular identifiers
    {LOWERCASE_IDENTIFIER}({LETTER}|{DIGIT})*  { return IDENTIFIER_TOKEN; }

    // Operators
    "="                        { return OPERATOR_EQ; }
    "+"                        { return OPERATOR_PLUS; }
    "-"                        { return OPERATOR_MINUS; }
    "*"                        { return OPERATOR_STAR; }
    "/"                        { return OPERATOR_SLASH; }
    "%"                        { return OPERATOR_PERCENT; }
    "=="                       { return OPERATOR_EQEQ; }
    "!="                       { return OPERATOR_NEQ; }
    "<"                        { return OPERATOR_LT; }
    ">"                        { return OPERATOR_GT; }
    "<="                       { return OPERATOR_LTE; }
    ">="                       { return OPERATOR_GTE; }
    "&&"                       { return OPERATOR_AND; }
    "||"                       { return OPERATOR_OR; }
    "!"                        { return OPERATOR_NOT; }
    "~"                        { return OPERATOR_TILDE; }
    "&"                        { return OPERATOR_BIT_AND; }
    "|"                        { return OPERATOR_BIT_OR; }
    "^"                        { return OPERATOR_BIT_XOR; }
    "<<"                       { return OPERATOR_SHL; }
    ">>"                       { return OPERATOR_SHR; }
    "+="                       { return OPERATOR_PLUS_EQ; }
    "-="                       { return OPERATOR_MINUS_EQ; }
    "*="                       { return OPERATOR_STAR_EQ; }
    "/="                       { return OPERATOR_SLASH_EQ; }
    "%="                       { return OPERATOR_PERCENT_EQ; }
    "&="                       { return OPERATOR_AND_EQ; }
    "|="                       { return OPERATOR_OR_EQ; }
    "^="                       { return OPERATOR_XOR_EQ; }
    "<<="                      { return OPERATOR_SHL_EQ; }
    ">>="                      { return OPERATOR_SHR_EQ; }
    "->"                       { return OPERATOR_ARROW; }
    "?"                        { return OPERATOR_QUESTION; }
    ":"                        { return OPERATOR_COLON; }
    "++"                       { return OPERATOR_INC; }
    "--"                       { return OPERATOR_DEC; }
    "..."                      { return OPERATOR_ELLIPSIS; }

    // Delimiters
    "{"                        { return LBRACE; }
    "}"                        { return RBRACE; }
    "("                        { return LPAREN; }
    ")"                        { return RPAREN; }
    "["                        { return LBRACKET; }
    "]"                        { return RBRACKET; }
    ";"                        { return SEMICOLON; }
    ","                        { return COMMA; }
    "."                        { return DOT; }

    // Catch-all
    [^]                        { return BAD_CHARACTER; }
}

<BLOCK_COMMENT> {
    "*/"                       { yybegin(YYINITIAL); return BLOCK_COMMENT_TOKEN; }
    [^]                        { return BLOCK_COMMENT_TOKEN; }
}
