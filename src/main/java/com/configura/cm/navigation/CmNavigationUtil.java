package com.configura.cm.navigation;

import com.configura.cm.lang.CmFile;
import com.configura.cm.lang.CmTypes;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiManager;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

/**
 * Utility methods for CM symbol navigation.
 */
public final class CmNavigationUtil {

    private CmNavigationUtil() {}

    /**
     * Resolves a VirtualFile + offset to a PsiElement.
     */
    public static @Nullable PsiElement resolveToElement(@NotNull Project project,
                                                         @NotNull VirtualFile file,
                                                         int offset) {
        PsiFile psiFile = PsiManager.getInstance(project).findFile(file);
        if (psiFile != null) {
            return psiFile.findElementAt(offset);
        }
        return null;
    }

    /**
     * Checks if a PsiElement belongs to a CM file.
     */
    public static boolean isCmElement(@Nullable PsiElement element) {
        if (element == null) return false;
        PsiFile file = element.getContainingFile();
        return file instanceof CmFile;
    }

    /**
     * Checks if a PsiElement is an identifier token (IDENTIFIER_TOKEN or TYPE_IDENTIFIER).
     */
    public static boolean isIdentifier(@Nullable PsiElement element) {
        if (element == null || element.getNode() == null) return false;
        IElementType type = element.getNode().getElementType();
        return type == CmTypes.IDENTIFIER_TOKEN || type == CmTypes.TYPE_IDENTIFIER;
    }

    /**
     * Returns an appropriate icon for a symbol kind.
     */
    public static @NotNull Icon getIconForKind(@NotNull CmSymbolKind kind) {
        return kind.getIcon();
    }
}
