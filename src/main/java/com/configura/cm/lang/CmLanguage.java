package com.configura.cm.lang;

import com.intellij.lang.Language;

/**
 * CM language definition for IntelliJ IDEA.
 */
public class CmLanguage extends Language {

    public static final CmLanguage INSTANCE = new CmLanguage();

    private CmLanguage() {
        super("Configura CM");
    }

    @Override
    public boolean isCaseSensitive() {
        return true;
    }
}
