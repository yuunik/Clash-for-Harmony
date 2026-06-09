package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.PathParser;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.AndroidComposeView$focusOwner$1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.startup.StartupException;

/* JADX INFO: loaded from: classes.dex */
public final class FocusOwnerImpl implements FocusOwner {
    public final PathParser focusInvalidationManager;
    public LayoutDirection layoutDirection;
    public final FocusTargetModifierNode rootFocusNode = new FocusTargetModifierNode();
    public final FocusOwnerImpl$modifier$1 modifier = new ModifierNodeElement() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node create() {
            return this.this$0.rootFocusNode;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.this$0.rootFocusNode.hashCode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node update(Modifier.Node node) {
            return (FocusTargetModifierNode) node;
        }
    };

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public FocusOwnerImpl(AndroidComposeView$focusOwner$1 androidComposeView$focusOwner$1) {
        this.focusInvalidationManager = new PathParser(androidComposeView$focusOwner$1);
    }

    public final void clearFocus(boolean z, boolean z2) {
        FocusStateImpl focusStateImpl;
        FocusTargetModifierNode focusTargetModifierNode = this.rootFocusNode;
        FocusStateImpl focusStateImpl2 = focusTargetModifierNode.focusStateImpl;
        if (FocusModifierKt.clearFocus(focusTargetModifierNode, z, z2)) {
            int iOrdinal = focusStateImpl2.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                focusStateImpl = FocusStateImpl.Active;
            } else {
                if (iOrdinal != 3) {
                    throw new StartupException();
                }
                focusStateImpl = FocusStateImpl.Inactive;
            }
            focusTargetModifierNode.focusStateImpl = focusStateImpl;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x01cf A[PHI: r3
  0x01cf: PHI (r3v27 java.lang.Boolean) = (r3v19 java.lang.Boolean), (r3v25 java.lang.Boolean), (r3v28 java.lang.Boolean) binds: [B:177:0x01c9, B:141:0x015f, B:126:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: moveFocus-3ESFkO8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m195moveFocus3ESFkO8(int r17) {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.m195moveFocus3ESFkO8(int):boolean");
    }
}
