package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Compile and Run Current File
 * Keybinding: Ctrl+Alt+Y
 * Compiles the current CM file and then runs it.
 */
public class CmCompileAndRunAction extends CmCompilerAction {

    public CmCompileAndRunAction() {
        super("Compile and Run CM File");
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
            compiler.compileAndRun(filePath);
        }
    }
}
