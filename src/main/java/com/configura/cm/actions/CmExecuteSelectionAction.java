package com.configura.cm.actions;

import com.configura.cm.compiler.CmCompilerService;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Action: Execute Selected Code in REPL
 * Keybinding: Alt+C Alt+E (when editor has selection)
 */
public class CmExecuteSelectionAction extends CmCompilerAction {

    public CmExecuteSelectionAction() {
        super("Execute Selected CM Code");
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        super.update(e);
        if (e.getProject() != null) {
            Editor editor = e.getData(CommonDataKeys.EDITOR);
            e.getPresentation().setEnabledAndVisible(
                    editor != null && editor.getSelectionModel().hasSelection());
        }
    }

    @Override
    protected void executeAction(@NotNull AnActionEvent e, @NotNull Project project, @NotNull CmCompilerService compiler) {
        Editor editor = e.getData(CommonDataKeys.EDITOR);
        if (editor != null && editor.getSelectionModel().hasSelection()) {
            String selectedText = editor.getSelectionModel().getSelectedText();
            if (selectedText != null && !selectedText.isEmpty()) {
                compiler.executeSelection(selectedText);
            }
        }
    }
}
