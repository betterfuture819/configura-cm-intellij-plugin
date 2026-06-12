package com.configura.cm.editor;

import com.configura.cm.lang.CmFileType;
import com.configura.cm.lang.CmLanguage;
import com.intellij.lang.ASTNode;
import com.intellij.lang.folding.FoldingBuilderEx;
import com.intellij.lang.folding.FoldingDescriptor;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.FoldingGroup;
import com.intellij.openapi.project.DumbAware;
import com.intellij.openapi.util.TextRange;
import com.intellij.psi.PsiElement;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static com.configura.cm.lang.CmTypes.*;

/**
 * Code folding support for CM language.
 * Folds block comments, braces, etc.
 */
public class CmFoldingBuilder extends FoldingBuilderEx implements DumbAware {

    @Override
    public FoldingDescriptor @NotNull [] buildFoldRegions(@NotNull PsiElement root, @NotNull Document document, boolean quick) {
        List<FoldingDescriptor> descriptors = new ArrayList<>();
        collectFoldRegions(root.getNode(), document, descriptors);
        return descriptors.toArray(FoldingDescriptor.EMPTY_ARRAY);
    }

    private void collectFoldRegions(@NotNull ASTNode node, @NotNull Document document, @NotNull List<FoldingDescriptor> descriptors) {
        IElementType type = node.getElementType();

        if (type == BLOCK_COMMENT_TOKEN || type == DOC_COMMENT_TOKEN) {
            TextRange range = node.getTextRange();
            if (range.getLength() > 4) {
                descriptors.add(new FoldingDescriptor(node, range));
            }
        }

        // Recurse into children
        ASTNode child = node.getFirstChildNode();
        while (child != null) {
            collectFoldRegions(child, document, descriptors);
            child = child.getTreeNext();
        }
    }

    @Override
    public @Nullable String getPlaceholderText(@NotNull ASTNode node) {
        IElementType type = node.getElementType();
        if (type == BLOCK_COMMENT_TOKEN) return "/* ... */";
        if (type == DOC_COMMENT_TOKEN) return "/** ... */";
        return "...";
    }

    @Override
    public boolean isCollapsedByDefault(@NotNull ASTNode node) {
        return false;
    }
}
