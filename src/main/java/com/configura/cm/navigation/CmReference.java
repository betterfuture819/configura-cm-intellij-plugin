package com.configura.cm.navigation;

import com.intellij.openapi.util.TextRange;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiManager;
import com.intellij.psi.PsiReferenceBase;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.util.indexing.FileBasedIndex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * A PsiReference for CM identifiers that resolves to symbol definitions
 * found via the CmSymbolIndex.
 *
 * This is the core of Ctrl+Click navigation — IntelliJ uses PsiReference
 * to determine what an identifier points to.
 */
public class CmReference extends PsiReferenceBase<PsiElement> {

    public CmReference(@NotNull PsiElement element, @NotNull TextRange rangeInElement) {
        super(element, rangeInElement, true);
    }

    @Override
    public @Nullable PsiElement resolve() {
        String name = getElement().getText();
        if (name == null || name.isEmpty()) return null;

        List<PsiElement> targets = findTargets();
        if (targets.isEmpty()) return null;

        // If there's exactly one target, return it
        // If there are multiple, return the first one (platform will show popup for multiResolve)
        return targets.get(0);
    }

    @Override
    public Object @NotNull [] getVariants() {
        // No auto-completion variants for now
        return EMPTY_ARRAY;
    }

    /**
     * Finds all definition targets for this reference's identifier.
     * For lowercase identifiers, also searches with the first letter capitalized
     * (CM convention: lowercase variable name → Capitalized class name).
     * Methods/variables only resolve within the current file; classes/enums resolve cross-file.
     */
    private @NotNull List<PsiElement> findTargets() {
        String name = getElement().getText();
        if (name == null || name.isEmpty()) return List.of();

        var project = getElement().getProject();
        List<PsiElement> results = new ArrayList<>();

        // Current file for scope filtering
        VirtualFile currentFile = null;
        if (getElement().getContainingFile() != null) {
            currentFile = getElement().getContainingFile().getVirtualFile();
        }
        final VirtualFile currentFileFinal = currentFile;

        // Build the list of names to search for
        List<String> searchNames = new ArrayList<>();
        searchNames.add(name);
        // If lowercase, also try capitalized form
        if (!name.isEmpty() && Character.isLowerCase(name.charAt(0))) {
            searchNames.add(Character.toUpperCase(name.charAt(0)) + name.substring(1));
        }

        for (String searchName : searchNames) {
            FileBasedIndex.getInstance().processValues(
                    CmSymbolIndex.INDEX_ID, searchName, null,
                    (file, infoList) -> {
                        boolean isCurrentFile = currentFileFinal != null
                                && file.equals(currentFileFinal);

                        PsiFile psiFile = PsiManager.getInstance(project).findFile(file);
                        if (psiFile != null) {
                            for (CmSymbolInfo info : infoList) {
                                // Skip non-cross-file symbols from other files
                                if (!isCurrentFile && !info.getKind().isCrossFile()) {
                                    continue;
                                }
                                PsiElement target = psiFile.findElementAt(info.getOffset());
                                if (target != null) {
                                    if (!isSameElement(target)) {
                                        results.add(target);
                                    }
                                }
                            }
                        }
                        return true;
                    },
                    GlobalSearchScope.allScope(project));
        }

        return results;
    }

    /**
     * Checks if the target element is the same as this reference's element
     * (to avoid resolving a definition to itself).
     */
    private boolean isSameElement(@NotNull PsiElement target) {
        PsiElement self = getElement();
        if (self == null) return false;

        // Same file and same offset = same element
        if (self.getContainingFile() != null && target.getContainingFile() != null) {
            var selfFile = self.getContainingFile().getVirtualFile();
            var targetFile = target.getContainingFile().getVirtualFile();
            if (selfFile != null && targetFile != null && selfFile.equals(targetFile)) {
                return self.getTextOffset() == target.getTextOffset();
            }
        }
        return false;
    }
}
