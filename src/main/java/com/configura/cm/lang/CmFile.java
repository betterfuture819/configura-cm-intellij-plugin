package com.configura.cm.lang;

import com.intellij.extapi.psi.PsiFileBase;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.psi.FileViewProvider;
import org.jetbrains.annotations.NotNull;

/**
 * PSI file implementation for Configura CM language files (.cm).
 */
public class CmFile extends PsiFileBase {

    public CmFile(@NotNull FileViewProvider viewProvider) {
        super(viewProvider, CmLanguage.INSTANCE);
    }

    @Override
    public @NotNull FileType getFileType() {
        return CmFileType.INSTANCE;
    }

    @Override
    public String toString() {
        return "Configura CM File";
    }
}
