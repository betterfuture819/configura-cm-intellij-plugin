package com.configura.cm.navigation;

import com.configura.cm.lang.CmFile;
import com.configura.cm.lang.CmTypes;
import com.intellij.openapi.util.TextRange;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.psi.*;
import com.intellij.util.ProcessingContext;
import org.jetbrains.annotations.NotNull;

/**
 * Registers PsiReference providers on CM identifiers.
 * This is what enables Ctrl+Click highlighting and navigation in IntelliJ.
 *
 * Without PsiReference, IntelliJ doesn't know that an identifier "points to"
 * something, so Ctrl+Click doesn't show the underline or navigate.
 */
public class CmReferenceContributor extends PsiReferenceContributor {

    @Override
    public void registerReferenceProviders(@NotNull PsiReferenceRegistrar registrar) {
        // Register on all leaf PSI elements in CM files
        registrar.registerReferenceProvider(
                PlatformPatterns.psiElement().inFile(
                        PlatformPatterns.psiFile().withLanguage(
                                com.configura.cm.lang.CmLanguage.INSTANCE)),
                new PsiReferenceProvider() {
                    @Override
                    public PsiReference @NotNull [] getReferencesByElement(
                            @NotNull PsiElement element,
                            @NotNull ProcessingContext context) {

                        // Only provide references for identifier tokens
                        if (element.getNode() == null) return PsiReference.EMPTY_ARRAY;
                        var elementType = element.getNode().getElementType();

                        if (elementType != CmTypes.IDENTIFIER_TOKEN &&
                            elementType != CmTypes.TYPE_IDENTIFIER) {
                            return PsiReference.EMPTY_ARRAY;
                        }

                        String text = element.getText();
                        if (text == null || text.isEmpty()) return PsiReference.EMPTY_ARRAY;

                        // Skip modifier identifiers — they're not references
                        if ("mhLazyGlobal".equals(text)) return PsiReference.EMPTY_ARRAY;

                        // Check if this identifier is at a definition site
                        // (preceded by a definition keyword) — skip self-references
                        if (isAtDefinitionSite(element)) {
                            return PsiReference.EMPTY_ARRAY;
                        }

                        // Create a reference that resolves via the symbol index
                        TextRange range = new TextRange(0, text.length());
                        return new PsiReference[]{new CmReference(element, range)};
                    }
                });
    }

    /**
     * Checks if the given identifier element is at a definition site
     * (i.e., the previous non-whitespace sibling is a definition keyword).
     * We skip providing references on the definition itself to avoid
     * self-referencing loops.
     */
    private static boolean isAtDefinitionSite(@NotNull PsiElement element) {
        PsiElement prev = element.getPrevSibling();
        // Skip whitespace
        while (prev != null && prev.getNode() != null &&
               prev.getNode().getElementType() == CmTypes.WHITE_SPACE_TOKEN) {
            prev = prev.getPrevSibling();
        }
        if (prev == null || prev.getNode() == null) return false;

        var prevType = prev.getNode().getElementType();
        return prevType == CmTypes.KEYWORD_CLASS ||
               prevType == CmTypes.KEYWORD_ENUM ||
               prevType == CmTypes.KEYWORD_FUNCTION ||
               prevType == CmTypes.KEYWORD_METHOD ||
               prevType == CmTypes.KEYWORD_SUBROUTINE ||
               prevType == CmTypes.KEYWORD_GLOBAL ||
               prevType == CmTypes.KEYWORD_CONST ||
               prevType == CmTypes.KEYWORD_ALIAS ||
               prevType == CmTypes.KEYWORD_VALUE ||
               prevType == CmTypes.KEYWORD_FIELD;
    }
}
