package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Load Current Package
 * Keybinding: Ctrl+Alt+U
 */
public class CmLoadCurrentPackageAction extends CmCompilerAction {

    public CmLoadCurrentPackageAction() {
        super("Load Current CM Package");
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        super.update(e);
        if (e.getProject() != null) {
            e.getPresentation().setEnabledAndVisible(isCmFile(e));
        }
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        String filePath = getCurrentFilePath(e);
        if (filePath != null) {
            compiler.loadCurrentPackage(filePath);
        }
    }
}
