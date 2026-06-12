package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Load All Open Packages
 * Keybinding: Ctrl+Alt+Y
 */
public class CmLoadOpenPackagesAction extends CmCompilerAction {

    public CmLoadOpenPackagesAction() {
        super("Load All Open CM Packages");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        String filePath = getCurrentFilePath(e);
        if (filePath != null) {
            compiler.loadAll(filePath);
        }
    }
}
