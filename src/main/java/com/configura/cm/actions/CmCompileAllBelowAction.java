package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Compile All Packages Below
 */
public class CmCompileAllBelowAction extends CmCompilerAction {

    public CmCompileAllBelowAction() {
        super("Compile All CM Packages Below");
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        String filePath = getCurrentFilePath(e);
        if (filePath != null) {
            compiler.compileAllBelow(filePath);
        }
    }
}
