package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.modifier.ModifierLocalNode;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class NodeChain {
    public MutableVector buffer;
    public Differ cachedDiffer;
    public MutableVector current;
    public Modifier.Node head;
    public final InnerNodeCoordinator innerCoordinator;
    public final LayoutNode layoutNode;
    public NodeCoordinator outerCoordinator;
    public final NodeChainKt$SentinelHead$1 tail;

    public final class Differ {
        public MutableVector after;
        public int aggregateChildKindSet;
        public MutableVector before;
        public Modifier.Node node;

        public Differ(Modifier.Node node, int i, MutableVector mutableVector, MutableVector mutableVector2) {
            this.node = node;
            this.aggregateChildKindSet = i;
            this.before = mutableVector;
            this.after = mutableVector2;
        }

        public final void insert(int i) {
            Modifier.Node node = this.node;
            Modifier.Element element = (Modifier.Element) this.after.content[i];
            NodeChain.this.getClass();
            Modifier.Node nodeCreateAndInsertNodeAsParent = NodeChain.createAndInsertNodeAsParent(element, node);
            this.node = nodeCreateAndInsertNodeAsParent;
            if (!(!nodeCreateAndInsertNodeAsParent.isAttached)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            nodeCreateAndInsertNodeAsParent.insertedNodeAwaitingAttachForInvalidation = true;
            int i2 = this.aggregateChildKindSet | nodeCreateAndInsertNodeAsParent.kindSet;
            this.aggregateChildKindSet = i2;
            nodeCreateAndInsertNodeAsParent.aggregateChildKindSet = i2;
        }
    }

    public NodeChain(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
        InnerNodeCoordinator innerNodeCoordinator = new InnerNodeCoordinator(layoutNode);
        this.innerCoordinator = innerNodeCoordinator;
        this.outerCoordinator = innerNodeCoordinator;
        NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = innerNodeCoordinator.tail;
        this.tail = nodeChainKt$SentinelHead$1;
        this.head = nodeChainKt$SentinelHead$1;
    }

    public static Modifier.Node createAndInsertNodeAsParent(Modifier.Element element, Modifier.Node node) {
        Modifier.Node backwardsCompatNode;
        if (element instanceof ModifierNodeElement) {
            backwardsCompatNode = ((ModifierNodeElement) element).create();
            int i = backwardsCompatNode instanceof LayoutModifierNode ? 3 : 1;
            if (backwardsCompatNode instanceof DrawModifierNode) {
                i |= 4;
            }
            if (backwardsCompatNode instanceof SemanticsModifierNode) {
                i |= 8;
            }
            if (backwardsCompatNode instanceof PointerInputModifierNode) {
                i |= 16;
            }
            if (backwardsCompatNode instanceof ModifierLocalNode) {
                i |= 32;
            }
            if (backwardsCompatNode instanceof ParentDataModifierNode) {
                i |= 64;
            }
            if (backwardsCompatNode instanceof LayoutAwareModifierNode) {
                i |= 128;
            }
            if (backwardsCompatNode instanceof GlobalPositionAwareModifierNode) {
                i |= 256;
            }
            if (backwardsCompatNode instanceof IntermediateLayoutModifierNode) {
                i |= 512;
            }
            if (backwardsCompatNode instanceof FocusTargetModifierNode) {
                i |= 1024;
            }
            if (backwardsCompatNode instanceof FocusPropertiesModifierNode) {
                i |= 2048;
            }
            if (backwardsCompatNode instanceof FocusEventModifierNode) {
                i |= 4096;
            }
            if (backwardsCompatNode instanceof KeyInputModifierNode) {
                i |= 8192;
            }
            if (backwardsCompatNode instanceof RotaryInputModifierNode) {
                i |= 16384;
            }
            backwardsCompatNode.kindSet = i;
        } else {
            backwardsCompatNode = new BackwardsCompatNode(element);
        }
        if (!(!backwardsCompatNode.isAttached)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        backwardsCompatNode.insertedNodeAwaitingAttachForInvalidation = true;
        Modifier.Node node2 = node.parent;
        if (node2 != null) {
            node2.child = backwardsCompatNode;
            backwardsCompatNode.parent = node2;
        }
        node.parent = backwardsCompatNode;
        backwardsCompatNode.child = node;
        return backwardsCompatNode;
    }

    public static Modifier.Node detachAndRemoveNode(Modifier.Node node) {
        if (node.isAttached) {
            Sui.autoInvalidateNode(node, 2);
            node.detach$ui_release();
        }
        Modifier.Node node2 = node.child;
        Modifier.Node node3 = node.parent;
        if (node2 != null) {
            node2.parent = node3;
            node.child = null;
        }
        if (node3 != null) {
            node3.child = node2;
            node.parent = null;
        }
        return node2;
    }

    public static Modifier.Node updateNodeAndReplaceIfNeeded(Modifier.Element element, Modifier.Element element2, Modifier.Node node) {
        if (!(element instanceof ModifierNodeElement) || !(element2 instanceof ModifierNodeElement)) {
            if (!(node instanceof BackwardsCompatNode)) {
                throw new IllegalStateException("Unknown Modifier.Node type".toString());
            }
            BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) node;
            if (backwardsCompatNode.isAttached) {
                backwardsCompatNode.unInitializeModifier();
            }
            backwardsCompatNode.element = element2;
            backwardsCompatNode.kindSet = Sui.calculateNodeKindSetFrom(element2);
            if (backwardsCompatNode.isAttached) {
                backwardsCompatNode.initializeModifier(false);
            }
            if (node.isAttached) {
                Sui.autoInvalidateNode(node, 0);
            } else {
                node.updatedNodeAwaitingAttachForInvalidation = true;
            }
            return node;
        }
        ModifierNodeElement modifierNodeElement = (ModifierNodeElement) element2;
        NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = NodeChainKt.SentinelHead;
        Modifier.Node nodeUpdate = modifierNodeElement.update(node);
        if (nodeUpdate == node) {
            if (modifierNodeElement.getAutoInvalidate()) {
                if (nodeUpdate.isAttached) {
                    Sui.autoInvalidateNode(nodeUpdate, 0);
                } else {
                    nodeUpdate.updatedNodeAwaitingAttachForInvalidation = true;
                }
            }
            return nodeUpdate;
        }
        if (!(!nodeUpdate.isAttached)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        nodeUpdate.insertedNodeAwaitingAttachForInvalidation = true;
        if (node.isAttached) {
            Sui.autoInvalidateNode(node, 2);
            node.detach$ui_release();
        }
        Modifier.Node node2 = node.parent;
        if (node2 != null) {
            nodeUpdate.parent = node2;
            node2.child = nodeUpdate;
            node.parent = null;
        }
        Modifier.Node node3 = node.child;
        if (node3 != null) {
            nodeUpdate.child = node3;
            node3.parent = nodeUpdate;
            node.child = null;
        }
        nodeUpdate.coordinator = node.coordinator;
        return nodeUpdate;
    }

    public final void attach() {
        for (Modifier.Node node = this.head; node != null; node = node.child) {
            boolean z = node.isAttached;
            if (!z) {
                if (!(!z)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!(node.coordinator != null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                node.isAttached = true;
                node.onAttach();
                if (node.insertedNodeAwaitingAttachForInvalidation) {
                    Sui.autoInvalidateNode(node, 1);
                }
                if (node.updatedNodeAwaitingAttachForInvalidation) {
                    Sui.autoInvalidateNode(node, 0);
                }
                node.insertedNodeAwaitingAttachForInvalidation = false;
                node.updatedNodeAwaitingAttachForInvalidation = false;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Modifier.Node node = this.head;
        NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = this.tail;
        if (node == nodeChainKt$SentinelHead$1) {
            sb.append("]");
            break;
        }
        while (node != null && node != nodeChainKt$SentinelHead$1) {
            sb.append(String.valueOf(node));
            if (node.child == nodeChainKt$SentinelHead$1) {
                sb.append("]");
                break;
            }
            sb.append(",");
            node = node.child;
        }
        return sb.toString();
    }
}
