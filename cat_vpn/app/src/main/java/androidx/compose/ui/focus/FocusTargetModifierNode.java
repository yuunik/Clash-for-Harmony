package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.PathParser;
import androidx.compose.ui.modifier.ModifierLocalNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverNode;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class FocusTargetModifierNode extends Modifier.Node implements ObserverNode, ModifierLocalNode {
    public FocusStateImpl focusStateImpl = FocusStateImpl.Inactive;

    public final class FocusTargetModifierElement extends ModifierNodeElement {
        public static final FocusTargetModifierElement INSTANCE = new FocusTargetModifierElement();

        private FocusTargetModifierElement() {
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node create() {
            return new FocusTargetModifierNode();
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return 1739042953;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node update(Modifier.Node node) {
            return (FocusTargetModifierNode) node;
        }
    }

    public final FocusPropertiesImpl fetchFocusProperties$ui_release() {
        NodeChain nodeChain;
        FocusPropertiesImpl focusPropertiesImpl = new FocusPropertiesImpl();
        Modifier.Node node = this.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Node node2 = node.parent;
        LayoutNode layoutNodeRequireLayoutNode = Sui.requireLayoutNode(this);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & 3072) != 0) {
                while (node2 != null) {
                    int i = node2.kindSet;
                    if ((i & 3072) != 0) {
                        if ((i & 1024) != 0) {
                            return focusPropertiesImpl;
                        }
                        if (!(node2 instanceof FocusPropertiesModifierNode)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((FocusPropertiesModifierNode) node2).modifyFocusProperties(focusPropertiesImpl);
                    }
                    node2 = node2.parent;
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
        }
        return focusPropertiesImpl;
    }

    public final void invalidateFocus$ui_release() {
        FocusStateImpl focusStateImpl = this.focusStateImpl;
        if (focusStateImpl == FocusStateImpl.Active || focusStateImpl == FocusStateImpl.Captured) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Sui.observeReads(this, new NodeCoordinator.AnonymousClass1(ref$ObjectRef, 11, this));
            Object obj = ref$ObjectRef.element;
            if (obj == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("focusProperties");
                throw null;
            }
            if (((FocusProperties) obj).getCanFocus()) {
                return;
            }
            ((FocusOwnerImpl) Sui.requireOwner(this).getFocusOwner()).clearFocus(true, true);
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        FocusStateImpl focusStateImpl = this.focusStateImpl;
        if (focusStateImpl == FocusStateImpl.Active || focusStateImpl == FocusStateImpl.Captured) {
            ((FocusOwnerImpl) Sui.requireOwner(this).getFocusOwner()).clearFocus(true, true);
            return;
        }
        FocusStateImpl focusStateImpl2 = FocusStateImpl.ActiveParent;
        FocusStateImpl focusStateImpl3 = FocusStateImpl.Inactive;
        if (focusStateImpl == focusStateImpl2) {
            scheduleInvalidationForFocusEvents$ui_release();
            this.focusStateImpl = focusStateImpl3;
        } else if (focusStateImpl == focusStateImpl3) {
            scheduleInvalidationForFocusEvents$ui_release();
        }
    }

    public final void scheduleInvalidationForFocusEvents$ui_release() {
        NodeChain nodeChain;
        Modifier.Node node = this.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Node node2 = node.parent;
        LayoutNode layoutNodeRequireLayoutNode = Sui.requireLayoutNode(this);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & 5120) != 0) {
                while (node2 != null) {
                    int i = node2.kindSet;
                    if ((i & 5120) != 0) {
                        if ((i & 1024) != 0) {
                            continue;
                        } else {
                            if (!(node2 instanceof FocusEventModifierNode)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            PathParser pathParser = ((FocusOwnerImpl) Sui.requireOwner(this).getFocusOwner()).focusInvalidationManager;
                            pathParser.scheduleInvalidation((Set) pathParser.ctrlPoint, (FocusEventModifierNode) node2);
                        }
                    }
                    node2 = node2.parent;
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
        }
    }
}
