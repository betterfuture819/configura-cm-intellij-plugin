package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Resume From Error (sends quit();)
 * Keybinding: Alt+C Alt+Q
 */
public class CmCompilationSendQuitAction extends CmCompilerAction {

    public CmCompilationSendQuitAction() {
        super("Resume From Error");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        compiler.sendQuit();
    }
}
