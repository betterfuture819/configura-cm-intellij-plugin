package com.configura.cm.navigation;

import com.intellij.icons.AllIcons;
import javax.swing.*;

/**
 * Enumeration of navigable symbol kinds in the CM language.
 */
public enum CmSymbolKind {
    CLASS("Class", AllIcons.Nodes.Class, true),
    ENUM("Enum", AllIcons.Nodes.Enum, true),
    FUNCTION("Function", AllIcons.Nodes.Function, false),
    METHOD("Method", AllIcons.Nodes.Method, false),
    SUBROUTINE("Subroutine", AllIcons.Nodes.Method, false),
    GLOBAL("Global", AllIcons.Nodes.Variable, false),
    CONST("Constant", AllIcons.Nodes.Field, false),
    ALIAS("Alias", AllIcons.Nodes.AnonymousClass, true),
    CONSTRUCTOR("Constructor", AllIcons.Nodes.Method, false),
    FINALIZER("Finalizer", AllIcons.Nodes.Method, false),
    VALUE("Value", AllIcons.Nodes.Field, false),
    FIELD("Field", AllIcons.Nodes.Field, false),
    GLOBAL_OBJECT("Global Object", AllIcons.Nodes.Variable, false);

    private final String displayName;
    private final Icon icon;
    private final boolean crossFile;

    CmSymbolKind(String displayName, Icon icon, boolean crossFile) {
        this.displayName = displayName;
        this.icon = icon;
        this.crossFile = crossFile;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Icon getIcon() {
        return icon;
    }

    /** Whether this symbol kind should be resolved across files (true) or only in the current file (false). */
    public boolean isCrossFile() {
        return crossFile;
    }
}
