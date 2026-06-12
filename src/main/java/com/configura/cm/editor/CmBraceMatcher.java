package com.configura.cm.editor;

import com.configura.cm.lang.CmTypes;
import com.intellij.lang.BracePair;
import com.intellij.lang.PairedBraceMatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Bracket matching for CM language.
 * Matches {}, [], () pairs.
 */
public class CmBraceMatcher implements PairedBraceMatcher {

    private static final BracePair[] PAIRS = new BracePair[]{
            new BracePair(CmTypes.LBRACE, CmTypes.RBRACE, true),
            new BracePair(CmTypes.LPAREN, CmTypes.RPAREN, false),
            new BracePair(CmTypes.LBRACKET, CmTypes.RBRACKET, false),
    };

    @Override
    public BracePair @NotNull [] getPairs() {
        return PAIRS;
    }

    @Override
    public boolean isPairedBracesAllowedBeforeType(@NotNull com.intellij.psi.tree.IElementType lbraceType, @Nullable com.intellij.psi.tree.IElementType contextType) {
        return true;
    }

    @Override
    public int getCodeConstructStart(com.intellij.psi.PsiFile file, int openingBraceOffset) {
        return openingBraceOffset;
    }
}
