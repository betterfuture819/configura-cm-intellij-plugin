package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Start Compiler Process
 * Keybinding: Alt+C Alt+O
 */
public class CmStartCompilerAction extends CmCompilerAction {

    public CmStartCompilerAction() {
        super("Start CM Compiler");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        compiler.startCompiler();
    }
}
