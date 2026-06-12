package com.configura.cm.settings;

import com.intellij.openapi.fileChooser.FileChooserDescriptorFactory;
import com.intellij.openapi.ui.TextFieldWithBrowseButton;
import com.intellij.util.ui.FormBuilder;

import javax.swing.*;

/**
 * Settings panel UI for CM plugin configuration.
 */
public class CmSettingsPanel {

    private final JPanel mainPanel;
    private final TextFieldWithBrowseButton cmHomeField;
    private final TextFieldWithBrowseButton cmRootField;
    private final TextFieldWithBrowseButton cmWriteField;
    private final JTextField compilerStartCommandField;
    private final JTextField compilerCleanCommandField;
    private final JCheckBox autoLoadOnSaveCheckBox;

    public CmSettingsPanel() {
        cmHomeField = new TextFieldWithBrowseButton();
        cmHomeField.addBrowseFolderListener(
                "Select CM_HOME", "Path to CM home directory",
                null, FileChooserDescriptorFactory.createSingleFolderDescriptor());

        cmRootField = new TextFieldWithBrowseButton();
        cmRootField.addBrowseFolderListener(
                "Select CM_ROOT", "Path to CM root directory",
                null, FileChooserDescriptorFactory.createSingleFolderDescriptor());

        cmWriteField = new TextFieldWithBrowseButton();
        cmWriteField.addBrowseFolderListener(
                "Select CM_WRITE", "Path to CM write directory",
                null, FileChooserDescriptorFactory.createSingleFolderDescriptor());

        compilerStartCommandField = new JTextField();
        compilerCleanCommandField = new JTextField();
        autoLoadOnSaveCheckBox = new JCheckBox("Auto-load packages on save");

        mainPanel = FormBuilder.createFormBuilder()
                .addLabeledComponent("CM_HOME:", cmHomeField, 1, false)
                .addTooltip("Leave empty to use $CM_HOME environment variable or default to CM_ROOT/base")
                .addLabeledComponent("CM_ROOT:", cmRootField, 1, false)
                .addTooltip("Leave empty to use $CM_ROOT environment variable or default to C:\\CetDev\\main")
                .addLabeledComponent("CM_WRITE:", cmWriteField, 1, false)
                .addTooltip("Leave empty to use $CM_WRITE environment variable or default to CM_ROOT/write")
                .addSeparator()
                .addLabeledComponent("Compiler start command:", compilerStartCommandField, 1, false)
                .addTooltip("Custom start command. Default: %CM_HOME%/bin/vscode-start-cm.cmd")
                .addLabeledComponent("Compiler clean command:", compilerCleanCommandField, 1, false)
                .addTooltip("Custom clean command. Default: %CM_HOME%/bin/vscode-clean-cm.cmd")
                .addSeparator()
                .addComponent(autoLoadOnSaveCheckBox)
                .addComponentFillVertically(new JPanel(), 0)
                .getPanel();
    }

    public JPanel getPanel() {
        return mainPanel;
    }

    public String getCmHome() { return cmHomeField.getText().trim(); }
    public String getCmRoot() { return cmRootField.getText().trim(); }
    public String getCmWrite() { return cmWriteField.getText().trim(); }
    public String getCompilerStartCommand() { return compilerStartCommandField.getText().trim(); }
    public String getCompilerCleanCommand() { return compilerCleanCommandField.getText().trim(); }
    public boolean getAutoLoadOnSave() { return autoLoadOnSaveCheckBox.isSelected(); }

    public void setCmHome(String value) { cmHomeField.setText(value); }
    public void setCmRoot(String value) { cmRootField.setText(value); }
    public void setCmWrite(String value) { cmWriteField.setText(value); }
    public void setCompilerStartCommand(String value) { compilerStartCommandField.setText(value); }
    public void setCompilerCleanCommand(String value) { compilerCleanCommandField.setText(value); }
    public void setAutoLoadOnSave(boolean value) { autoLoadOnSaveCheckBox.setSelected(value); }
}
