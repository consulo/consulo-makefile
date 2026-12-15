package com.jetbrains.lang.makefile;

import consulo.annotation.access.RequiredReadAction;
import consulo.util.concurrent.coroutine.Coroutine;
import consulo.navigation.NavigationResult;
import consulo.navigation.NavigationRequest;
import consulo.navigation.NavigateOptions;
import consulo.navigation.Navigatable;
import com.jetbrains.lang.makefile.psi.MakefileTarget;
import consulo.fileEditor.structureView.StructureViewTreeElement;
import consulo.fileEditor.structureView.tree.TreeElement;
import consulo.language.psi.PsiElement;
import consulo.navigation.ItemPresentation;
import consulo.navigation.NavigationItem;

import java.util.Objects;

public class MakefileStructureViewElement implements StructureViewTreeElement {
    private final PsiElement myElement;

    public MakefileStructureViewElement(PsiElement element) {
        myElement = element;
    }

    @Override
    public ItemPresentation getPresentation() {
        if (myElement instanceof MakefileTarget target) {
            return new MakefileTargetStructureViewPresentation(target);
        }
        return Objects.requireNonNull(((NavigationItem) myElement).getPresentation());
    }

    @Override
    public TreeElement[] getChildren() {
        if (myElement instanceof MakefileFile file) {
            return file.getTargets().stream().map(MakefileStructureViewElement::new).toArray(TreeElement[]::new);
        }
        else {
            return TreeElement.EMPTY_ARRAY;
        }
    }

    @Override
    public Coroutine<NavigationRequest, NavigationResult> navigateAsync() {
        return myElement instanceof NavigationItem navItem ? navItem.navigateAsync() : Navigatable.noNavigation();
    }

    @Override
    @RequiredReadAction
    public NavigateOptions calcNavigateOptions() {
        return myElement instanceof NavigationItem navItem ? navItem.calcNavigateOptions() : NavigateOptions.NONE;
    }

    @Override
    public PsiElement getValue() {
        return myElement;
    }
}
