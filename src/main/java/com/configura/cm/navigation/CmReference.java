package com.configura.cm.navigation;

import com.intellij.openapi.util.TextRange;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementResolveResult;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiManager;
import com.intellij.psi.PsiPolyVariantReferenceBase;
import com.intellij.psi.ResolveResult;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.util.indexing.FileBasedIndex;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * A poly-variant PsiReference for CM identifiers that resolves to symbol
 * definitions found via the CmSymbolIndex.
 *
 * Poly-variant: when the same name has several definitions the platform
 * shows a chooser popup instead of silently picking one.
 * Same-file definitions are ranked before definitions from other files.
 */
public class CmReference extends PsiPolyVariantReferenceBase<PsiElement> {

    public CmReference(@NotNull PsiElement element, @NotNull TextRange rangeInElement) {
        super(element, rangeInElement, true);
    }

    @Override
    public ResolveResult @NotNull [] multiResolve(boolean incompleteCode) {
        List<PsiElement> targets = findTargets();
        if (targets.isEmpty()) return ResolveResult.EMPTY_ARRAY;

        ResolveResult[] results = new ResolveResult[targets.size()];
        for (int i = 0; i < targets.size(); i++) {
            results[i] = new PsiElementResolveResult(targets.get(i));
        }
        return results;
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
     * Same-file targets are listed first.
     */
    private @NotNull List<PsiElement> findTargets() {
        String name = getElement().getText();
        if (name == null || name.isEmpty()) return List.of();

        var project = getElement().getProject();
        List<PsiElement> sameFile = new ArrayList<>();
        List<PsiElement> otherFiles = new ArrayList<>();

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
        if (Character.isLowerCase(name.charAt(0))) {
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
                                if (target != null && !isSameElement(target)) {
                                    if (isCurrentFile) {
                                        sameFile.add(target);
                                    } else {
                                        otherFiles.add(target);
                                    }
                                }
                            }
                        }
                        return true;
                    },
                    GlobalSearchScope.allScope(project));
        }

        // Same-file definitions first
        List<PsiElement> results = new ArrayList<>(sameFile.size() + otherFiles.size());
        results.addAll(sameFile);
        results.addAll(otherFiles);
        return results;
    }

    /**
     * Checks if the target element is the same as this reference's element
     * (to avoid resolving a definition to itself).
     */
    private boolean isSameElement(@NotNull PsiElement target) {
        PsiElement self = getElement();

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
