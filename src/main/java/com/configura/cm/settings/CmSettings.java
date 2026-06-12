package com.configura.cm.settings;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import com.intellij.util.xmlb.XmlSerializerUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Persistent settings for the CM plugin.
 * Stores CM_HOME, CM_ROOT, and other environment configuration.
 */
@State(
        name = "CmPluginSettings",
        storages = @Storage("cmPluginSettings.xml")
)
public class CmSettings implements PersistentStateComponent<CmSettings> {

    public String cmHome = "";
    public String cmRoot = "";
    public String cmWrite = "";
    public String cmProfile = "";
    public String compilerStartCommand = "";
    public String compilerCleanCommand = "";
    public boolean autoLoadOnSave = false;
    public int compileTimeoutSeconds = 60;

    public static CmSettings getInstance() {
        return ApplicationManager.getApplication().getService(CmSettings.class);
    }

    @Override
    public @Nullable CmSettings getState() {
        return this;
    }

    @Override
    public void loadState(@NotNull CmSettings state) {
        XmlSerializerUtil.copyBean(state, this);
    }

    /**
     * Resolves CM_HOME environment path.
     * Priority: Settings > Environment Variable > Default (CM_ROOT/base)
     */
    public @NotNull String getResolvedCmHome() {
        if (!cmHome.isEmpty()) return cmHome;
        String envHome = System.getenv("CM_HOME");
        if (envHome != null && !envHome.isEmpty()) return envHome;
        String root = getResolvedCmRoot();
        return root.isEmpty() ? "" : root + "/base";
    }

    /**
     * Resolves CM_ROOT environment path.
     * Priority: Settings > Environment Variable > Default (C:\CetDev\main)
     */
    public @NotNull String getResolvedCmRoot() {
        if (!cmRoot.isEmpty()) return cmRoot;
        String envRoot = System.getenv("CM_ROOT");
        if (envRoot != null && !envRoot.isEmpty()) return envRoot;
        return "C:\\CetDev\\main";
    }

    /**
     * Resolves CM_WRITE environment path.
     */
    public @NotNull String getResolvedCmWrite() {
        if (!cmWrite.isEmpty()) return cmWrite;
        String envWrite = System.getenv("CM_WRITE");
        if (envWrite != null && !envWrite.isEmpty()) return envWrite;
        return getResolvedCmRoot() + "/write";
    }

    /**
     * Gets the start command for the CM compiler.
     */
    public @NotNull String getStartCommand() {
        if (!compilerStartCommand.isEmpty()) return compilerStartCommand;
        String home = getResolvedCmHome();
        return home.isEmpty() ? "" : home + "\\bin\\vscode-start-cm.cmd";
    }

    /**
     * Gets the clean command for the CM compiler.
     */
    public @NotNull String getCleanCommand() {
        if (!compilerCleanCommand.isEmpty()) return compilerCleanCommand;
        String home = getResolvedCmHome();
        return home.isEmpty() ? "" : home + "\\bin\\vscode-clean-cm.cmd";
    }
}
