package com.configura.cm.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowManager;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Show Compiler Tool Window
 * Keybinding: Alt+C Alt+S
 */
public class CmShowCompilerInteractorAction extends AnAction {

    public CmShowCompilerInteractorAction() {
        super("Show CM Compiler");
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        e.getPresentation().setEnabledAndVisible(e.getProject() != null);
    }

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        if (project == null) return;

        ToolWindow toolWindow = ToolWindowManager.getInstance(project).getToolWindow("CM Compiler");
        if (toolWindow != null) {
            toolWindow.show();
        }
    }
}
