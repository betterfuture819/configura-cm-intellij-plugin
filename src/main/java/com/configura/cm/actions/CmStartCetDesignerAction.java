package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Start CET Designer
 * Keybinding: Alt+C Alt+D
 */
public class CmStartCetDesignerAction extends CmCompilerAction {

    public CmStartCetDesignerAction() {
        super("Start CET Designer");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        compiler.startCetDesigner();
    }
}
