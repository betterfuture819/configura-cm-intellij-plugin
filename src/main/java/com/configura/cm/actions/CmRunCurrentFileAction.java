package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Run Code in Current File
 * Keybinding: Ctrl+Alt+P
 */
public class CmRunCurrentFileAction extends CmCompilerAction {

    public CmRunCurrentFileAction() {
        super("Run CM File");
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
            compiler.runFile(filePath);
        }
    }
}
