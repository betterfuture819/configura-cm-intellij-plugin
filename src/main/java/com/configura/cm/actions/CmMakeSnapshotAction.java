package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Create Snapshot of Current State
 */
public class CmMakeSnapshotAction extends CmCompilerAction {

    public CmMakeSnapshotAction() {
        super("Create CM Snapshot");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        compiler.makeSnapshot();
    }
}
