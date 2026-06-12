package com.configura.cm.lang;

import com.intellij.openapi.fileTypes.LanguageFileType;
import com.intellij.openapi.util.NlsContexts;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

/**
 * File type for CM language files (.cm extension).
 */
public class CmFileType extends LanguageFileType {

    public static final CmFileType INSTANCE = new CmFileType();

    private CmFileType() {
        super(CmLanguage.INSTANCE);
    }

    @Override
    public @NonNls @NotNull String getName() {
        return "Configura CM";
    }

    @Override
    public @NlsContexts.Label @NotNull String getDescription() {
        return "Configura CM language file";
    }

    @Override
    public @NotNull String getDefaultExtension() {
        return "cm";
    }

    @Override
    public Icon getIcon() {
        return CmIcons.FILE;
    }
}
