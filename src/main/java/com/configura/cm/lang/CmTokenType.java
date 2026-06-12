package com.configura.cm.lang;

import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

/**
 * Custom element type for CM language tokens.
 */
public class CmTokenType extends IElementType {

    public CmTokenType(@NotNull @NonNls String debugName) {
        super(debugName, CmLanguage.INSTANCE);
    }

    @Override
    public String toString() {
        return "CmToken." + super.toString();
    }
}
