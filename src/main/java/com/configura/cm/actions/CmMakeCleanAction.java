package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Stop and Clean Compiler
 * Keybinding: Alt+C Alt+M
 */
public class CmMakeCleanAction extends CmCompilerAction {

    public CmMakeCleanAction() {
        super("Stop and Clean CM Compiler");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        compiler.stopAndClean();
    }
}
