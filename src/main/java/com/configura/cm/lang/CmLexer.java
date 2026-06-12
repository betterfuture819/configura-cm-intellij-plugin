package com.configura.cm.lang;

import com.intellij.lexer.FlexAdapter;

/**
 * Lexer adapter that wraps the JFlex-generated _CmLexer.
 * This is the bridge between IntelliJ's lexer API and our JFlex grammar.
 */
public class CmLexer extends FlexAdapter {

    public CmLexer() {
        super(new _CmLexer(null));
    }
}
