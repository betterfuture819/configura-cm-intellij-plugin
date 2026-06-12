package com.configura.cm.navigation;

import com.intellij.codeInsight.navigation.actions.GotoDeclarationHandler;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiElement;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Handles Ctrl+Click (Go to Declaration) for CM language identifiers.
 * When the user Ctrl+Clicks on an identifier or type identifier in a .cm file,
 * this handler searches the symbol index for matching definitions and navigates to them.
 */
public class CmGotoDeclarationHandler implements GotoDeclarationHandler {

    @Override
    public PsiElement @Nullable [] getGotoDeclarationTargets(@Nullable PsiElement sourceElement,
                                                               int offset,
                                                               Editor editor) {
        if (!CmNavigationUtil.isCmElement(sourceElement)) {
            return null;
        }

        if (!CmNavigationUtil.isIdentifier(sourceElement)) {
            return null;
        }

        String identifierText = sourceElement.getText();
        if (identifierText == null || identifierText.isEmpty()) {
            return null;
        }

        Project project = sourceElement.getProject();

        // Get current file for scope filtering (methods/variables = same file only)
        VirtualFile currentFile = null;
        if (sourceElement.getContainingFile() != null) {
            currentFile = sourceElement.getContainingFile().getVirtualFile();
        }

        // Search for the exact name
        List<PsiElement> targets = CmSymbolIndex.findDefinitionElements(project, identifierText, currentFile);

        // If lowercase, also try capitalized form (CM convention: variable → Class)
        if (targets.isEmpty() && !identifierText.isEmpty()
                && Character.isLowerCase(identifierText.charAt(0))) {
            String capitalized = Character.toUpperCase(identifierText.charAt(0))
                    + identifierText.substring(1);
            targets = CmSymbolIndex.findDefinitionElements(project, capitalized, currentFile);
        }

        if (targets.isEmpty()) {
            return null;
        }

        // Filter out the element itself (if user clicked on the definition)
        targets.removeIf(target ->
                target.getTextOffset() == sourceElement.getTextOffset() &&
                target.getContainingFile() != null &&
                sourceElement.getContainingFile() != null &&
                target.getContainingFile().getVirtualFile().equals(
                        sourceElement.getContainingFile().getVirtualFile()));

        if (targets.isEmpty()) {
            return null;
        }

        return targets.toArray(PsiElement.EMPTY_ARRAY);
    }
}
