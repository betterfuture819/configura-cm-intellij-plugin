package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.configura.cm.lang.CmFileType;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

/**
 * Base class for CM compiler actions.
 * Provides common functionality for actions that interact with the CM compiler.
 */
public abstract class CmCompilerAction extends AnAction {

    protected CmCompilerAction(@NotNull String text) {
        super(text);
    }

    protected CmCompilerAction(@NotNull String text, @NotNull String description, @NotNull javax.swing.Icon icon) {
        super(text, description, icon);
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        e.getPresentation().setEnabledAndVisible(project != null);
    }

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        if (project == null) return;

        CmCompilerService compiler = CmCompilerService.getInstance(project);
        executeAction(e, project, compiler);
    }

    protected abstract void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler);

    /**
     * Gets the file path of the currently active editor file.
     * Returns null if no file is open or the file is not a .cm file.
     */
    protected @org.jetbrains.annotations.Nullable String getCurrentFilePath(@NotNull AnActionEvent e) {
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        if (file == null) return null;
        return file.getPath();
    }

    /**
     * Checks if the current file is a CM file.
     */
    protected boolean isCmFile(@NotNull AnActionEvent e) {
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        return file != null && (file.getFileType() instanceof CmFileType ||
                "cm".equals(file.getExtension()));
    }
}
