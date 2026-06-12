package com.configura.cm.navigation;

import com.intellij.navigation.ChooseByNameContributorEx;
import com.intellij.navigation.ItemPresentation;
import com.intellij.navigation.NavigationItem;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiElement;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.util.Processor;
import com.intellij.util.indexing.FindSymbolParameters;
import com.intellij.util.indexing.IdFilter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.Set;

/**
 * Contributes CM symbols to the "Navigate to Symbol" dialog (Ctrl+Alt+Shift+N).
 * Allows users to search and jump to any class, function, method, etc. defined in .cm files.
 */
public class CmGotoSymbolContributor implements ChooseByNameContributorEx {

    @Override
    public void processNames(@NotNull Processor<? super String> processor,
                              @NotNull GlobalSearchScope scope,
                              @Nullable IdFilter filter) {
        Project project = scope.getProject();
        if (project == null) return;

        Set<String> names = CmSymbolIndex.getAllSymbolNames(project);
        for (String name : names) {
            if (!processor.process(name)) {
                return;
            }
        }
    }

    @Override
    public void processElementsWithName(@NotNull String name,
                                         @NotNull Processor<? super NavigationItem> processor,
                                         @NotNull FindSymbolParameters parameters) {
        Project project = parameters.getProject();

        CmSymbolIndex.processDefinitionsWithFile(project, name, (file, info) -> {
            PsiElement element = CmNavigationUtil.resolveToElement(project, file, info.getOffset());
            if (element != null) {
                CmNavigationItem navItem = new CmNavigationItem(element, file, info);
                if (!processor.process(navItem)) {
                    return;
                }
            }
        });
    }

    /**
     * Wraps a PsiElement as a NavigationItem with custom presentation
     * showing symbol kind and file location.
     */
    private static class CmNavigationItem implements NavigationItem {

        private final PsiElement element;
        private final VirtualFile file;
        private final CmSymbolInfo info;

        CmNavigationItem(@NotNull PsiElement element,
                          @NotNull VirtualFile file,
                          @NotNull CmSymbolInfo info) {
            this.element = element;
            this.file = file;
            this.info = info;
        }

        @Override
        public @Nullable String getName() {
            return info.getName();
        }

        @Override
        public @NotNull ItemPresentation getPresentation() {
            return new ItemPresentation() {
                @Override
                public @Nullable String getPresentableText() {
                    return info.getName() + " (" + info.getKind().getDisplayName() + ")";
                }

                @Override
                public @Nullable String getLocationString() {
                    return file.getName();
                }

                @Override
                public @Nullable Icon getIcon(boolean unused) {
                    return info.getKind().getIcon();
                }
            };
        }

        @Override
        public void navigate(boolean requestFocus) {
            if (element instanceof NavigationItem navItem) {
                navItem.navigate(requestFocus);
            }
        }

        @Override
        public boolean canNavigate() {
            return element instanceof NavigationItem navItem && navItem.canNavigate();
        }

        @Override
        public boolean canNavigateToSource() {
            return element instanceof NavigationItem navItem && navItem.canNavigateToSource();
        }
    }
}
