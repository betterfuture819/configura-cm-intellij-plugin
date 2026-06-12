package com.configura.cm.settings;

import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.options.ConfigurationException;
import com.intellij.openapi.util.NlsContexts;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

/**
 * Settings configurable for CM plugin.
 * Provides a UI in IDEA Settings for configuring CM environment paths.
 */
public class CmSettingsConfigurable implements Configurable {

    private CmSettingsPanel settingsPanel;

    @Override
    public @NlsContexts.ConfigurableName String getDisplayName() {
        return "Configura CM";
    }

    @Override
    public @Nullable JComponent createComponent() {
        settingsPanel = new CmSettingsPanel();
        return settingsPanel.getPanel();
    }

    @Override
    public boolean isModified() {
        if (settingsPanel == null) return false;
        CmSettings settings = CmSettings.getInstance();
        return !settingsPanel.getCmHome().equals(settings.cmHome) ||
                !settingsPanel.getCmRoot().equals(settings.cmRoot) ||
                !settingsPanel.getCmWrite().equals(settings.cmWrite) ||
                !settingsPanel.getCompilerStartCommand().equals(settings.compilerStartCommand) ||
                !settingsPanel.getCompilerCleanCommand().equals(settings.compilerCleanCommand) ||
                settingsPanel.getAutoLoadOnSave() != settings.autoLoadOnSave;
    }

    @Override
    public void apply() throws ConfigurationException {
        if (settingsPanel == null) return;
        CmSettings settings = CmSettings.getInstance();
        settings.cmHome = settingsPanel.getCmHome();
        settings.cmRoot = settingsPanel.getCmRoot();
        settings.cmWrite = settingsPanel.getCmWrite();
        settings.compilerStartCommand = settingsPanel.getCompilerStartCommand();
        settings.compilerCleanCommand = settingsPanel.getCompilerCleanCommand();
        settings.autoLoadOnSave = settingsPanel.getAutoLoadOnSave();
    }

    @Override
    public void reset() {
        if (settingsPanel == null) return;
        CmSettings settings = CmSettings.getInstance();
        settingsPanel.setCmHome(settings.cmHome);
        settingsPanel.setCmRoot(settings.cmRoot);
        settingsPanel.setCmWrite(settings.cmWrite);
        settingsPanel.setCompilerStartCommand(settings.compilerStartCommand);
        settingsPanel.setCompilerCleanCommand(settings.compilerCleanCommand);
        settingsPanel.setAutoLoadOnSave(settings.autoLoadOnSave);
    }

    @Override
    public void disposeUIResources() {
        settingsPanel = null;
    }
}
