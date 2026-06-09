package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class FocusRequesterModifierNodeImpl extends Modifier.Node implements FocusRequesterModifierNode {
    public FocusRequester focusRequester;

    public FocusRequesterModifierNodeImpl(FocusRequester focusRequester) {
        this.focusRequester = focusRequester;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.focusRequester.focusRequesterNodes.add(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.focusRequester.focusRequesterNodes.remove(this);
    }
}
