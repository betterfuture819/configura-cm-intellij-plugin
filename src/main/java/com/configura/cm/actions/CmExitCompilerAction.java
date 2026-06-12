package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Stop Compiler Process
 * Keybinding: Alt+C Alt+E
 */
public class CmExitCompilerAction extends CmCompilerAction {

    public CmExitCompilerAction() {
        super("Stop CM Compiler");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        compiler.exitCompiler();
    }
}
