package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Toggle PLN Tracing
 * Keybinding: Alt+C Alt+T
 */
public class CmTogglePlnTracingAction extends CmCompilerAction {

    public CmTogglePlnTracingAction() {
        super("Toggle PLN Tracing");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        compiler.togglePlnTracing();
    }
}
