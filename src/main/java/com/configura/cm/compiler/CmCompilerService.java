package com.configura.cm.compiler;

import com.configura.cm.settings.CmSettings;
import com.intellij.execution.configurations.GeneralCommandLine;
import com.intellij.execution.process.OSProcessHandler;
import com.intellij.execution.process.ProcessAdapter;
import com.intellij.execution.process.ProcessEvent;
import com.intellij.execution.process.ProcessOutputType;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.util.Key;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * Service managing the CM compiler process.
 * Handles starting, stopping, and communicating with the CM compiler subprocess.
 */
public class CmCompilerService {

    private final Project project;
    private @Nullable OSProcessHandler processHandler;
    private @Nullable OutputStream processInput;
    private boolean isRunning = false;

    public CmCompilerService(@NotNull Project project) {
        this.project = project;
    }

    public static CmCompilerService getInstance(@NotNull Project project) {
        return project.getService(CmCompilerService.class);
    }

    /**
     * Starts the CM compiler process.
     */
    public boolean startCompiler() {
        if (isRunning) {
            return true;
        }

        CmSettings settings = CmSettings.getInstance();
        String startCmd = settings.getStartCommand();

        if (startCmd.isEmpty()) {
            appendToToolWindow("[ERROR] CM compiler start command is not configured.\n");
            appendToToolWindow("[INFO] Set CM_HOME environment variable or configure it in Settings > Configura CM.\n");
            return false;
        }

        try {
            GeneralCommandLine commandLine = new GeneralCommandLine("cmd.exe", "/c", startCmd);
            commandLine.setCharset(StandardCharsets.UTF_8);

            String cmRoot = settings.getResolvedCmRoot();
            if (!cmRoot.isEmpty()) {
                commandLine.withEnvironment("CM_ROOT", cmRoot);
            }
            String cmHome = settings.getResolvedCmHome();
            if (!cmHome.isEmpty()) {
                commandLine.withEnvironment("CM_HOME", cmHome);
            }
            String cmWrite = settings.getResolvedCmWrite();
            if (!cmWrite.isEmpty()) {
                commandLine.withEnvironment("CM_WRITE", cmWrite);
            }

            processHandler = new OSProcessHandler(commandLine);
            processInput = processHandler.getProcessInput();

            processHandler.addProcessListener(new ProcessAdapter() {
                @Override
                public void onTextAvailable(@NotNull ProcessEvent event, @NotNull Key outputType) {
                    String text = event.getText();
                    if (outputType == ProcessOutputType.STDOUT || outputType == ProcessOutputType.STDERR) {
                        appendToToolWindow(text);
                    }
                }

                @Override
                public void processTerminated(@NotNull ProcessEvent event) {
                    isRunning = false;
                    appendToToolWindow("\n[INFO] CM compiler process terminated (exit code: " + event.getExitCode() + ")\n");
                }

                @Override
                public void startNotified(@NotNull ProcessEvent event) {
                    isRunning = true;
                    appendToToolWindow("[INFO] CM compiler started.\n");
                }
            });

            processHandler.startNotify();
            showToolWindow();
            return true;

        } catch (Exception e) {
            appendToToolWindow("[ERROR] Failed to start CM compiler: " + e.getMessage() + "\n");
            return false;
        }
    }

    /**
     * Sends a command to the compiler process.
     * Commands are terminated with \x01 as per the CM compiler protocol.
     */
    public void sendCommand(@NotNull String command) {
        if (!isRunning || processInput == null) {
            appendToToolWindow("[WARN] Compiler is not running. Starting compiler first...\n");
            if (!startCompiler()) return;
        }

        try {
            byte[] cmdBytes = (command + "\u0001\n").getBytes(StandardCharsets.UTF_8);
            processInput.write(cmdBytes);
            processInput.flush();
            appendToToolWindow("> " + command + "\n");
        } catch (Exception e) {
            appendToToolWindow("[ERROR] Failed to send command: " + e.getMessage() + "\n");
        }
    }

    /**
     * Loads the specified file in the compiler.
     */
    public void loadFile(@NotNull String filePath) {
        sendCommand("load(\"" + escapePath(filePath) + "\");");
    }

    /**
     * Runs the specified file in the compiler.
     */
    public void runFile(@NotNull String filePath) {
        sendCommand("run(\"" + escapePath(filePath) + "\");");
    }

    /**
     * Compiles the specified file.
     */
    public void compileFile(@NotNull String filePath) {
        sendCommand("compile(\"" + escapePath(filePath) + "\", code=false);");
    }

    /**
     * Loads all packages below the specified path.
     */
    public void loadAll(@NotNull String filePath) {
        sendCommand("loadAll(\"" + escapePath(filePath) + "\");");
    }

    /**
     * Compiles all packages.
     */
    public void compileAll() {
        sendCommand("compile(code=false);");
    }

    /**
     * Compiles all packages below the given path.
     */
    public void compileAllBelow(@NotNull String path) {
        sendCommand("cm.runtime.util.compileAllBelow(url=cm.io.Url(\"" + escapePath(path) + "\"));");
    }

    /**
     * Sends quit() to resume from error state.
     */
    public void sendQuit() {
        sendCommand("quit();");
    }

    /**
     * Exits the compiler process.
     */
    public void exitCompiler() {
        if (isRunning) {
            sendCommand("exit(0);");
        }
    }

    /**
     * Stops and cleans the compiler.
     */
    public void stopAndClean() {
        if (isRunning) {
            exitCompiler();
        }
        CmSettings settings = CmSettings.getInstance();
        String cleanCmd = settings.getCleanCommand();
        if (!cleanCmd.isEmpty()) {
            try {
                GeneralCommandLine commandLine = new GeneralCommandLine("cmd.exe", "/c", cleanCmd);
                commandLine.setCharset(StandardCharsets.UTF_8);
                OSProcessHandler cleanHandler = new OSProcessHandler(commandLine);
                cleanHandler.addProcessListener(new ProcessAdapter() {
                    @Override
                    public void onTextAvailable(@NotNull ProcessEvent event, @NotNull Key outputType) {
                        appendToToolWindow(event.getText());
                    }

                    @Override
                    public void processTerminated(@NotNull ProcessEvent event) {
                        appendToToolWindow("[INFO] Clean completed.\n");
                    }
                });
                cleanHandler.startNotify();
            } catch (Exception e) {
                appendToToolWindow("[ERROR] Failed to run clean: " + e.getMessage() + "\n");
            }
        }
    }

    /**
     * Makes a snapshot of the current compiler state.
     */
    public void makeSnapshot() {
        sendCommand("cm.runtime.makeSnapshot();");
    }

    /**
     * Toggles PLN tracing.
     */
    public void togglePlnTracing() {
        sendCommand("cm.runtime.togglePlnTracing();");
    }

    /**
     * Runs CET Designer.
     */
    public void startCetDesigner() {
        sendCommand("run(#\"cet.runtime\", \"designer.cm\");");
    }

    /**
     * Executes selected code in REPL mode.
     */
    public void executeSelection(@NotNull String code) {
        sendCommand(code);
    }

    /**
     * Executes code on the current line.
     */
    public void executeLine(@NotNull String fileName, int offset, @NotNull String code) {
        sendCommand("\u0002" + fileName + "\u0002" + offset + "\u0002" + code);
    }

    /**
     * Compiles and then runs the specified file.
     */
    public void compileAndRun(@NotNull String filePath) {
        String escaped = escapePath(filePath);
        sendCommand("compile(\"" + escaped + "\", code=false);");
        sendCommand("run(\"" + escaped + "\");");
    }

    /**
     * Loads the current package.
     */
    public void loadCurrentPackage(@NotNull String filePath) {
        loadFile(filePath);
    }

    /**
     * Checks if the compiler is running.
     */
    public boolean isRunning() {
        return isRunning && processHandler != null && !processHandler.isProcessTerminated();
    }

    private void appendToToolWindow(@NotNull String text) {
        CmCompilerToolWindow instance = CmCompilerToolWindow.getInstance(project);
        if (instance != null) {
            instance.appendText(text);
        }
    }

    private void showToolWindow() {
        ToolWindow toolWindow = ToolWindowManager.getInstance(project).getToolWindow("CM Compiler");
        if (toolWindow != null) {
            toolWindow.show();
        }
    }

    private @NotNull String escapePath(@NotNull String path) {
        return path.replace("\\", "/");
    }
}
