package com.configura.cm.highlight;

import com.configura.cm.lang.CmIcons;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighter;
import com.intellij.openapi.options.colors.AttributesDescriptor;
import com.intellij.openapi.options.colors.ColorDescriptor;
import com.intellij.openapi.options.colors.ColorSettingsPage;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.Map;

/**
 * Color settings page for CM language.
 * Allows users to customize syntax highlighting colors in IDEA settings.
 */
public class CmColorSettingsPage implements ColorSettingsPage {

    private static final AttributesDescriptor[] DESCRIPTORS = new AttributesDescriptor[]{
            new AttributesDescriptor("Comments//Line comment", CmSyntaxHighlighter.LINE_COMMENT),
            new AttributesDescriptor("Comments//Block comment", CmSyntaxHighlighter.BLOCK_COMMENT),
            new AttributesDescriptor("Comments//Documentation comment", CmSyntaxHighlighter.DOC_COMMENT),
            new AttributesDescriptor("Keywords//Keyword", CmSyntaxHighlighter.KEYWORD),
            new AttributesDescriptor("Keywords//Property keyword", CmSyntaxHighlighter.PROPERTY_KEYWORD),
            new AttributesDescriptor("Strings//String literal", CmSyntaxHighlighter.STRING),
            new AttributesDescriptor("Literals//Number", CmSyntaxHighlighter.NUMBER),
            new AttributesDescriptor("Literals//Hex color", CmSyntaxHighlighter.HEX_COLOR),
            new AttributesDescriptor("Literals//Symbol", CmSyntaxHighlighter.SYMBOL),
            new AttributesDescriptor("Types//Built-in type", CmSyntaxHighlighter.BUILTIN_TYPE),
            new AttributesDescriptor("Types//Type identifier", CmSyntaxHighlighter.TYPE_IDENTIFIER),
            new AttributesDescriptor("Identifiers//Default", CmSyntaxHighlighter.IDENTIFIER),
            new AttributesDescriptor("Operators//Operator", CmSyntaxHighlighter.OPERATOR),
            new AttributesDescriptor("Braces and Operators//Braces", CmSyntaxHighlighter.BRACES),
            new AttributesDescriptor("Braces and Operators//Parentheses", CmSyntaxHighlighter.PARENTHESES),
            new AttributesDescriptor("Braces and Operators//Brackets", CmSyntaxHighlighter.BRACKETS),
            new AttributesDescriptor("Punctuation//Semicolon", CmSyntaxHighlighter.SEMICOLON),
            new AttributesDescriptor("Punctuation//Comma", CmSyntaxHighlighter.COMMA),
            new AttributesDescriptor("Punctuation//Dot", CmSyntaxHighlighter.DOT),
            new AttributesDescriptor("Directives//Preprocessor directive", CmSyntaxHighlighter.DIRECTIVE),
    };

    @Override
    public @Nullable Icon getIcon() {
        return CmIcons.FILE;
    }

    @Override
    public @NotNull SyntaxHighlighter getHighlighter() {
        return new CmSyntaxHighlighter();
    }

    @Override
    public @NonNls @NotNull String getDemoText() {
        return """
                // This is a line comment
                /* This is a block comment */
                /** Documentation comment */
                
                package myapp.ui;
                
                import cm.io;
                use cm: math, str;
                
                #if DEBUG
                #disable warning
                
                /** A sample class demonstrating CM features */
                public class SampleApp extends BaseApp
                {
                    // Fields
                    private int count = 0;
                    private str name = "Hello, CM!";
                    private color bgColor = #FF5733FF;
                    public readable float speed = 3.14;
                
                    // Constructor
                    constructor()
                    {
                        super();
                        this.count = 10;
                    }
                
                    // Method with various statements
                    public void processItems(int[] items)
                    {
                        var result = new MyResult();
                
                        if (items == null)
                            throw new NullPointerException("items is null");
                
                        for (item in items)
                        {
                            switch (item)
                            {
                                case 0:
                                    continue;
                                case 1:
                                    break;
                                default:
                                    result.add(item * 2);
                            }
                        }
                
                        while (count > 0)
                        {
                            count--;
                            trace("Count: " + count.toString());
                        }
                
                        try
                        {
                            result.finalize();
                        }
                        catch (Exception e)
                        {
                            debugOutput("Error: " + e.message);
                        }
                        finally
                        {
                            result.cleanup();
                        }
                    }
                }
                
                // Enum definition
                enum Direction using
                {
                    north, south, east, west
                }
                
                // Value type
                value Point2D
                {
                    float x;
                    float y;
                }
                
                // Alias
                alias StringList = List<str>;
                
                // Global constant
                global PI = 3.14159265;
                
                // Function
                function int factorial(int n)
                {
                    if (n <= 1)
                        return 1;
                    return n * factorial(n - 1);
                }
                """;
    }

    @Override
    public @Nullable Map<String, TextAttributesKey> getAdditionalHighlightingTagToDescriptorMap() {
        return null;
    }

    @Override
    public AttributesDescriptor @NotNull [] getAttributeDescriptors() {
        return DESCRIPTORS;
    }

    @Override
    public ColorDescriptor @NotNull [] getColorDescriptors() {
        return ColorDescriptor.EMPTY_ARRAY;
    }

    @Override
    public @NotNull String getDisplayName() {
        return "Configura CM";
    }
}
