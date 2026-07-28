package com.configura.cm.compiler;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.project.DumbAware;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.util.Disposer;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/**
 * Tool window displaying CM compiler output with syntax highlighting.
 * Acts as the compiler terminal/interactor within IDEA.
 * Highlights errors (red), warnings (yellow/orange), info (green), etc.
 */
public class CmCompilerToolWindow implements ToolWindowFactory, DumbAware {

    // Static map to track instances per project (replaces projectService pattern)
    private static final Map<Project, CmCompilerToolWindow> INSTANCES = new ConcurrentHashMap<>();

    private JTextPane outputPane;
    private StyledDocument styledDoc;
    private JTextField inputField;
    private JPanel mainPanel;

    // Style names
    private static final String STYLE_NORMAL = "normal";
    private static final String STYLE_ERROR = "error";
    private static final String STYLE_WARNING = "warning";
    private static final String STYLE_INFO = "info";
    private static final String STYLE_DEBUG = "debug";
    private static final String STYLE_COMMAND = "command";
    private static final String STYLE_TIMESTAMP = "timestamp";
    private static final String STYLE_PATH = "path";

    // Patterns for line-level classification
    private static final Pattern ERROR_PATTERN = Pattern.compile(
            "(?i).*\\b(error|ERROR|exception|Exception|EXCEPTION|failure|FAILURE|fatal|FATAL|Caused by)\\b.*");
    private static final Pattern WARNING_PATTERN = Pattern.compile(
            "(?i).*\\b(warn|WARN|warning|WARNING|deprecated|DEPRECATED)\\b.*");
    private static final Pattern INFO_PATTERN = Pattern.compile(
            "(?i).*\\b(info|INFO|\\[INFO\\])\\b.*");
    private static final Pattern DEBUG_PATTERN = Pattern.compile(
            "(?i).*\\b(debug|DEBUG|trace|TRACE|\\[DEBUG\\])\\b.*");
    private static final Pattern COMMAND_PATTERN = Pattern.compile("^> .*");
    private static final Pattern STACKTRACE_PATTERN = Pattern.compile(
            "^\\s+(at\\s+[\\w.$]+\\(|\\.\\.\\.\\s+\\d+ more|Caused by:).*");
    private static final Pattern TIMESTAMP_PATTERN = Pattern.compile(
            "^\\[?\\d{4}-\\d{2}-\\d{2}[T ]\\d{2}:\\d{2}:\\d{2}.*?]?\\s");
    private static final Pattern SUCCESS_PATTERN = Pattern.compile(
            "(?i).*\\b(success|SUCCESS|done|DONE|completed|COMPLETED|OK)\\b.*");

    // Buffer for incomplete lines
    private StringBuilder lineBuffer = new StringBuilder();

    @Override
    public void createToolWindowContent(@NotNull Project project, @NotNull ToolWindow toolWindow) {
        CmCompilerToolWindow instance = new CmCompilerToolWindow();
        INSTANCES.put(project, instance);
        instance.initUI(project);

        // Avoid leaking the Project: remove the instance when the tool window is disposed
        Disposer.register(toolWindow.getDisposable(), () -> INSTANCES.remove(project, instance));

        ContentFactory contentFactory = ContentFactory.getInstance();
        Content content = contentFactory.createContent(instance.mainPanel, "Compiler Output", false);
        toolWindow.getContentManager().addContent(content);
    }

    private void initUI(@NotNull Project project) {
        mainPanel = new JPanel(new BorderLayout());

        // Output area - JTextPane with styled document
        outputPane = new JTextPane();
        outputPane.setEditable(false);
        outputPane.setFont(new Font("Consolas", Font.PLAIN, 12));
        outputPane.setBackground(new Color(30, 30, 30));
        outputPane.setCaretColor(new Color(204, 204, 204));

        styledDoc = outputPane.getStyledDocument();
        initStyles();

        JScrollPane scrollPane = new JScrollPane(outputPane);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Input field
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(BorderFactory.createEmptyBorder(2, 4, 2, 4));

        JLabel promptLabel = new JLabel("> ");
        promptLabel.setFont(new Font("Consolas", Font.BOLD, 12));
        inputPanel.add(promptLabel, BorderLayout.WEST);

        inputField = new JTextField();
        inputField.setFont(new Font("Consolas", Font.PLAIN, 12));
        inputField.addActionListener(e -> {
            String command = inputField.getText().trim();
            if (!command.isEmpty()) {
                CmCompilerService compiler = CmCompilerService.getInstance(project);
                compiler.sendCommand(command);
                inputField.setText("");
            }
        });
        inputPanel.add(inputField, BorderLayout.CENTER);

        mainPanel.add(inputPanel, BorderLayout.SOUTH);
    }

    private void initStyles() {
        Style defaultStyle = StyleContext.getDefaultStyleContext()
                .getStyle(StyleContext.DEFAULT_STYLE);

        // Normal text - light gray
        Style normal = styledDoc.addStyle(STYLE_NORMAL, defaultStyle);
        StyleConstants.setForeground(normal, new Color(204, 204, 204));
        StyleConstants.setFontFamily(normal, "Consolas");
        StyleConstants.setFontSize(normal, 12);

        // Error - red, bold
        Style error = styledDoc.addStyle(STYLE_ERROR, normal);
        StyleConstants.setForeground(error, new Color(255, 107, 107));
        StyleConstants.setBold(error, true);

        // Warning - yellow/orange, bold
        Style warning = styledDoc.addStyle(STYLE_WARNING, normal);
        StyleConstants.setForeground(warning, new Color(255, 198, 0));
        StyleConstants.setBold(warning, true);

        // Info - green
        Style info = styledDoc.addStyle(STYLE_INFO, normal);
        StyleConstants.setForeground(info, new Color(106, 176, 76));

        // Debug - dim gray
        Style debug = styledDoc.addStyle(STYLE_DEBUG, normal);
        StyleConstants.setForeground(debug, new Color(128, 128, 128));

        // Command echo - cyan
        Style command = styledDoc.addStyle(STYLE_COMMAND, normal);
        StyleConstants.setForeground(command, new Color(104, 151, 187));
        StyleConstants.setBold(command, true);

        // Timestamp - dim
        Style timestamp = styledDoc.addStyle(STYLE_TIMESTAMP, normal);
        StyleConstants.setForeground(timestamp, new Color(128, 128, 128));

        // Path/URL - light blue, italic
        Style path = styledDoc.addStyle(STYLE_PATH, normal);
        StyleConstants.setForeground(path, new Color(104, 151, 187));
        StyleConstants.setItalic(path, true);
    }

    public static @Nullable CmCompilerToolWindow getInstance(@NotNull Project project) {
        return INSTANCES.get(project);
    }

    /**
     * Appends text to the compiler output area with syntax highlighting.
     * Text is buffered and processed line-by-line for accurate classification.
     */
    public void appendText(@NotNull String text) {
        ApplicationManager.getApplication().invokeLater(() -> {
            if (outputPane == null || styledDoc == null) return;

            lineBuffer.append(text);
            String buffered = lineBuffer.toString();

            // Process complete lines
            int lastNewline = buffered.lastIndexOf('\n');
            if (lastNewline >= 0) {
                String completeLines = buffered.substring(0, lastNewline + 1);
                lineBuffer = new StringBuilder(buffered.substring(lastNewline + 1));
                processStyledText(completeLines);
            } else {
                // No complete line yet, keep buffering
                lineBuffer = new StringBuilder(buffered);
            }
        });
    }

    /**
     * Processes text and applies appropriate styles based on content patterns.
     */
    private void processStyledText(@NotNull String text) {
        String[] lines = text.split("\n", -1);
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            if (line.isEmpty() && i == lines.length - 1) continue; // skip trailing empty from split

            String lineWithNewline = line + (i < lines.length - 1 ? "\n" : "");
            String styleName = classifyLine(line);

            // Apply inline highlighting for certain patterns within the line
            applyStyledLine(lineWithNewline, styleName);
        }
    }

    /**
     * Classifies a line and returns the style name to use.
     */
    private String classifyLine(@NotNull String line) {
        if (line.isEmpty()) return STYLE_NORMAL;

        // Command echo (> ...)
        if (COMMAND_PATTERN.matcher(line).matches()) return STYLE_COMMAND;

        // Stack trace lines
        if (STACKTRACE_PATTERN.matcher(line).matches()) return STYLE_ERROR;

        // Error/Fatal
        if (ERROR_PATTERN.matcher(line).matches()) return STYLE_ERROR;

        // Warning
        if (WARNING_PATTERN.matcher(line).matches()) return STYLE_WARNING;

        // Success (before info check since SUCCESS could overlap)
        if (SUCCESS_PATTERN.matcher(line).matches()) return STYLE_INFO;

        // Info
        if (INFO_PATTERN.matcher(line).matches()) return STYLE_INFO;

        // Debug/Trace
        if (DEBUG_PATTERN.matcher(line).matches()) return STYLE_DEBUG;

        return STYLE_NORMAL;
    }

    /**
     * Applies styling to a line, with inline keyword highlighting for ERROR/WARN tags.
     */
    private void applyStyledLine(@NotNull String line, @NotNull String baseStyle) {
        Style base = styledDoc.getStyle(baseStyle);
        try {
            if (baseStyle.equals(STYLE_NORMAL) || baseStyle.equals(STYLE_COMMAND)) {
                // For normal and command lines, apply as-is
                styledDoc.insertString(styledDoc.getLength(), line, base);
            } else {
                // For highlighted lines, apply the base style but also highlight keywords inline
                applyInlineHighlight(line, baseStyle, base);
            }
            // Auto-scroll to bottom
            outputPane.setCaretPosition(styledDoc.getLength());
        } catch (BadLocationException e) {
            // Fallback: insert without style
            try {
                styledDoc.insertString(styledDoc.getLength(), line, null);
            } catch (BadLocationException ignored) {
            }
        }
    }

    /**
     * Applies inline keyword highlighting within a styled line.
     * Keywords like ERROR, WARN get their own colors on top of the line style.
     */
    private void applyInlineHighlight(@NotNull String line, @NotNull String baseStyleName,
                                       @NotNull Style baseStyle) throws BadLocationException {
        Style keywordStyle;
        if (baseStyleName.equals(STYLE_ERROR)) {
            keywordStyle = styledDoc.getStyle(STYLE_ERROR);
        } else if (baseStyleName.equals(STYLE_WARNING)) {
            keywordStyle = styledDoc.getStyle(STYLE_WARNING);
        } else if (baseStyleName.equals(STYLE_INFO)) {
            keywordStyle = styledDoc.getStyle(STYLE_INFO);
        } else {
            keywordStyle = styledDoc.getStyle(STYLE_DEBUG);
        }

        // For error lines, highlight specific error keywords in bright red
        if (baseStyleName.equals(STYLE_ERROR)) {
            applyKeywordHighlights(line, new String[]{
                    "ERROR", "error", "Exception", "exception", "FAILURE", "failure",
                    "FATAL", "fatal", "Caused by"
            }, keywordStyle, baseStyle);
        }
        // For warning lines, highlight warning keywords in bright yellow
        else if (baseStyleName.equals(STYLE_WARNING)) {
            applyKeywordHighlights(line, new String[]{
                    "WARN", "warn", "WARNING", "warning", "DEPRECATED", "deprecated"
            }, keywordStyle, baseStyle);
        }
        // For info lines, highlight [INFO] tag
        else if (baseStyleName.equals(STYLE_INFO)) {
            applyKeywordHighlights(line, new String[]{
                    "INFO", "[INFO]", "SUCCESS", "DONE", "OK", "completed"
            }, keywordStyle, baseStyle);
        } else {
            styledDoc.insertString(styledDoc.getLength(), line, baseStyle);
        }
    }

    /**
     * Highlights specific keywords within a line using the given keyword style.
     */
    private void applyKeywordHighlights(@NotNull String line, @NotNull String[] keywords,
                                         @NotNull Style keywordStyle, @NotNull Style baseStyle)
            throws BadLocationException {
        int pos = 0;
        while (pos < line.length()) {
            int earliestStart = -1;
            String matchedKeyword = null;

            // Find the earliest keyword occurrence from current position
            for (String kw : keywords) {
                int idx = line.indexOf(kw, pos);
                if (idx >= 0 && (earliestStart < 0 || idx < earliestStart)) {
                    earliestStart = idx;
                    matchedKeyword = kw;
                }
            }

            if (earliestStart < 0) {
                // No more keywords, insert the rest
                styledDoc.insertString(styledDoc.getLength(), line.substring(pos), baseStyle);
                break;
            }

            // Insert text before keyword
            if (earliestStart > pos) {
                styledDoc.insertString(styledDoc.getLength(),
                        line.substring(pos, earliestStart), baseStyle);
            }

            // Insert keyword with highlight style
            assert matchedKeyword != null;
            styledDoc.insertString(styledDoc.getLength(), matchedKeyword, keywordStyle);

            pos = earliestStart + matchedKeyword.length();
        }
    }

    /**
     * Clears the compiler output.
     */
    public void clearOutput() {
        ApplicationManager.getApplication().invokeLater(() -> {
            if (styledDoc != null) {
                try {
                    styledDoc.remove(0, styledDoc.getLength());
                } catch (BadLocationException ignored) {
                }
            }
            lineBuffer = new StringBuilder();
        });
    }
}
