package androidx.compose.ui.layout;

import android.view.ViewGroup;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.CompositionKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.UiApplier;
import androidx.compose.ui.platform.Wrapper_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState {
    public CompositionContext compositionContext;
    public int currentIndex;
    public int precomposedCount;
    public int reusableCount;
    public final LayoutNode root;
    public SubcomposeSlotReusePolicy slotReusePolicy;
    public final LinkedHashMap nodeToNodeState = new LinkedHashMap();
    public final LinkedHashMap slotIdToNode = new LinkedHashMap();
    public final Scope scope = new Scope();
    public final LinkedHashMap precomposeMap = new LinkedHashMap();
    public final SubcomposeSlotReusePolicy.SlotIdsSet reusableSlotIdsSet = new SubcomposeSlotReusePolicy.SlotIdsSet();
    public final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing,, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public final class NodeState {
        public Function2 content;
        public boolean forceRecompose;
        public Object slotId;
        public Composition composition = null;
        public final ParcelableSnapshotMutableState active$delegate = _UtilKt.mutableStateOf$default(Boolean.TRUE);

        public NodeState(Object obj, ComposableLambdaImpl composableLambdaImpl) {
            this.slotId = obj;
            this.content = composableLambdaImpl;
        }
    }

    public final class Scope implements MeasureScope {
        public float density;
        public float fontScale;
        public LayoutDirection layoutDirection = LayoutDirection.Rtl;

        public Scope() {
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            return this.density;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            return this.fontScale;
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        public final List subcompose(Object obj, Function2 function2) {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
            layoutNodeSubcompositionsState.makeSureStateIsConsistent();
            LayoutNode layoutNode = layoutNodeSubcompositionsState.root;
            int i = layoutNode.layoutDelegate.layoutState;
            if (!(i == 1 || i == 3)) {
                throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks".toString());
            }
            LinkedHashMap linkedHashMap = layoutNodeSubcompositionsState.slotIdToNode;
            Object objTakeNodeFromReusables = linkedHashMap.get(obj);
            if (objTakeNodeFromReusables == null) {
                objTakeNodeFromReusables = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.remove(obj);
                if (objTakeNodeFromReusables != null) {
                    int i2 = layoutNodeSubcompositionsState.precomposedCount;
                    if (!(i2 > 0)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    layoutNodeSubcompositionsState.precomposedCount = i2 - 1;
                } else {
                    objTakeNodeFromReusables = layoutNodeSubcompositionsState.takeNodeFromReusables(obj);
                    if (objTakeNodeFromReusables == null) {
                        int i3 = layoutNodeSubcompositionsState.currentIndex;
                        LayoutNode layoutNode2 = new LayoutNode(true, 2);
                        layoutNode.ignoreRemeasureRequests = true;
                        layoutNode.insertAt$ui_release(i3, layoutNode2);
                        layoutNode.ignoreRemeasureRequests = false;
                        objTakeNodeFromReusables = layoutNode2;
                    }
                }
                linkedHashMap.put(obj, objTakeNodeFromReusables);
            }
            LayoutNode layoutNode3 = (LayoutNode) objTakeNodeFromReusables;
            int iIndexOf = layoutNode.getFoldedChildren$ui_release().indexOf(layoutNode3);
            int i4 = layoutNodeSubcompositionsState.currentIndex;
            if (!(iIndexOf >= i4)) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i4 != iIndexOf) {
                layoutNode.ignoreRemeasureRequests = true;
                layoutNode.move$ui_release(iIndexOf, i4, 1);
                layoutNode.ignoreRemeasureRequests = false;
            }
            layoutNodeSubcompositionsState.currentIndex++;
            layoutNodeSubcompositionsState.subcompose(layoutNode3, obj, function2);
            return layoutNode3.getChildMeasurables$ui_release();
        }
    }

    public LayoutNodeSubcompositionsState(LayoutNode layoutNode, SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.root = layoutNode;
        this.slotReusePolicy = subcomposeSlotReusePolicy;
    }

    public final void disposeOrReuseStartingFromIndex(int i) {
        boolean z;
        boolean z2 = false;
        this.reusableCount = 0;
        int size = (this.root.getFoldedChildren$ui_release().size() - this.precomposedCount) - 1;
        if (i <= size) {
            this.reusableSlotIdsSet.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    this.reusableSlotIdsSet.set.add(((NodeState) this.nodeToNodeState.get((LayoutNode) this.root.getFoldedChildren$ui_release().get(i2))).slotId);
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.slotReusePolicy.getSlotsToRetain(this.reusableSlotIdsSet);
            Snapshot snapshotCreateTransparentSnapshotWithNoParentReadObserver = SnapshotKt.createTransparentSnapshotWithNoParentReadObserver((Snapshot) SnapshotKt.threadSnapshot.get(), null, false);
            try {
                Snapshot snapshotMakeCurrent = snapshotCreateTransparentSnapshotWithNoParentReadObserver.makeCurrent();
                z = false;
                while (size >= i) {
                    try {
                        LayoutNode layoutNode = (LayoutNode) this.root.getFoldedChildren$ui_release().get(size);
                        NodeState nodeState = (NodeState) this.nodeToNodeState.get(layoutNode);
                        Object obj = nodeState.slotId;
                        if (this.reusableSlotIdsSet.contains(obj)) {
                            layoutNode.measuredByParent = 3;
                            this.reusableCount++;
                            if (((Boolean) nodeState.active$delegate.getValue()).booleanValue()) {
                                nodeState.active$delegate.setValue(Boolean.FALSE);
                                z = true;
                            }
                        } else {
                            LayoutNode layoutNode2 = this.root;
                            layoutNode2.ignoreRemeasureRequests = true;
                            this.nodeToNodeState.remove(layoutNode);
                            Composition composition = nodeState.composition;
                            if (composition != null) {
                                composition.dispose();
                            }
                            this.root.removeAt$ui_release(size, 1);
                            layoutNode2.ignoreRemeasureRequests = false;
                        }
                        this.slotIdToNode.remove(obj);
                        size--;
                    } catch (Throwable th) {
                        Snapshot.restoreCurrent(snapshotMakeCurrent);
                        throw th;
                    }
                }
                Snapshot.restoreCurrent(snapshotMakeCurrent);
            } finally {
                snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
            }
        } else {
            z = false;
        }
        if (z) {
            synchronized (SnapshotKt.lock) {
                if (((GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get()).modified != null) {
                    if (!r1.isEmpty()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                SnapshotKt.advanceGlobalSnapshot(FocusProperties$exit$1.INSTANCE$11);
            }
        }
        makeSureStateIsConsistent();
    }

    public final void makeSureStateIsConsistent() {
        LinkedHashMap linkedHashMap = this.nodeToNodeState;
        int size = linkedHashMap.size();
        LayoutNode layoutNode = this.root;
        if (!(size == layoutNode.getFoldedChildren$ui_release().size())) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + linkedHashMap.size() + ") and the children count on the SubcomposeLayout (" + layoutNode.getFoldedChildren$ui_release().size() + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if (!((layoutNode.getFoldedChildren$ui_release().size() - this.reusableCount) - this.precomposedCount >= 0)) {
            throw new IllegalArgumentException(("Incorrect state. Total children " + layoutNode.getFoldedChildren$ui_release().size() + ". Reusable children " + this.reusableCount + ". Precomposed children " + this.precomposedCount).toString());
        }
        LinkedHashMap linkedHashMap2 = this.precomposeMap;
        if (linkedHashMap2.size() == this.precomposedCount) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + linkedHashMap2.size()).toString());
    }

    public final void subcompose(LayoutNode layoutNode, Object obj, Function2 function2) {
        LinkedHashMap linkedHashMap = this.nodeToNodeState;
        Object nodeState = linkedHashMap.get(layoutNode);
        if (nodeState == null) {
            nodeState = new NodeState(obj, ComposableSingletons$SubcomposeLayoutKt.f6lambda1);
            linkedHashMap.put(layoutNode, nodeState);
        }
        NodeState nodeState2 = (NodeState) nodeState;
        Composition composition = nodeState2.composition;
        boolean hasInvalidations = composition != null ? composition.getHasInvalidations() : true;
        if (nodeState2.content != function2 || hasInvalidations || nodeState2.forceRecompose) {
            nodeState2.content = function2;
            Snapshot snapshotCreateTransparentSnapshotWithNoParentReadObserver = SnapshotKt.createTransparentSnapshotWithNoParentReadObserver((Snapshot) SnapshotKt.threadSnapshot.get(), null, false);
            try {
                Snapshot snapshotMakeCurrent = snapshotCreateTransparentSnapshotWithNoParentReadObserver.makeCurrent();
                try {
                    LayoutNode layoutNode2 = this.root;
                    layoutNode2.ignoreRemeasureRequests = true;
                    Function2 function22 = nodeState2.content;
                    Composition compositionImpl = nodeState2.composition;
                    CompositionContext compositionContext = this.compositionContext;
                    if (compositionContext == null) {
                        throw new IllegalStateException("parent composition reference not set".toString());
                    }
                    ComposableLambdaImpl composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(new VectorPainter$composeVector$1(nodeState2, 10, function22), true, -34810602);
                    if (compositionImpl == null || compositionImpl.isDisposed()) {
                        ViewGroup.LayoutParams layoutParams = Wrapper_androidKt.DefaultLayoutParams;
                        UiApplier uiApplier = new UiApplier(layoutNode);
                        Object obj2 = CompositionKt.PendingApplyNoModifications;
                        compositionImpl = new CompositionImpl(compositionContext, uiApplier);
                    }
                    compositionImpl.setContent(composableLambdaImplComposableLambdaInstance);
                    nodeState2.composition = compositionImpl;
                    layoutNode2.ignoreRemeasureRequests = false;
                    snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
                    nodeState2.forceRecompose = false;
                } finally {
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                }
            } catch (Throwable th) {
                snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.node.LayoutNode takeNodeFromReusables(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.reusableCount
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.node.LayoutNode r0 = r9.root
            java.util.List r0 = r0.getFoldedChildren$ui_release()
            int r0 = r0.size()
            int r2 = r9.precomposedCount
            int r0 = r0 - r2
            int r2 = r9.reusableCount
            int r2 = r0 - r2
            r3 = 1
            int r0 = r0 - r3
            r4 = r0
        L1a:
            r5 = -1
            if (r4 < r2) goto L3e
            androidx.compose.ui.node.LayoutNode r6 = r9.root
            java.util.List r6 = r6.getFoldedChildren$ui_release()
            java.lang.Object r6 = r6.get(r4)
            androidx.compose.ui.node.LayoutNode r6 = (androidx.compose.ui.node.LayoutNode) r6
            java.util.LinkedHashMap r7 = r9.nodeToNodeState
            java.lang.Object r6 = r7.get(r6)
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r6 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r6
            java.lang.Object r6 = r6.slotId
            boolean r6 = kotlin.UnsignedKt.areEqual(r6, r10)
            if (r6 == 0) goto L3b
            r6 = r4
            goto L3f
        L3b:
            int r4 = r4 + (-1)
            goto L1a
        L3e:
            r6 = r5
        L3f:
            if (r6 != r5) goto L6a
        L41:
            if (r0 < r2) goto L69
            androidx.compose.ui.node.LayoutNode r4 = r9.root
            java.util.List r4 = r4.getFoldedChildren$ui_release()
            java.lang.Object r4 = r4.get(r0)
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            java.util.LinkedHashMap r7 = r9.nodeToNodeState
            java.lang.Object r4 = r7.get(r4)
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r4 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r4
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r7 = r9.slotReusePolicy
            java.lang.Object r8 = r4.slotId
            boolean r7 = r7.areCompatible(r10, r8)
            if (r7 == 0) goto L66
            r4.slotId = r10
            r4 = r0
            r6 = r4
            goto L6a
        L66:
            int r0 = r0 + (-1)
            goto L41
        L69:
            r4 = r0
        L6a:
            if (r6 != r5) goto L6d
            goto Lba
        L6d:
            r10 = 0
            if (r4 == r2) goto L79
            androidx.compose.ui.node.LayoutNode r0 = r9.root
            r0.ignoreRemeasureRequests = r3
            r0.move$ui_release(r4, r2, r3)
            r0.ignoreRemeasureRequests = r10
        L79:
            int r0 = r9.reusableCount
            int r0 = r0 + r5
            r9.reusableCount = r0
            androidx.compose.ui.node.LayoutNode r0 = r9.root
            java.util.List r0 = r0.getFoldedChildren$ui_release()
            java.lang.Object r0 = r0.get(r2)
            r1 = r0
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            java.util.LinkedHashMap r0 = r9.nodeToNodeState
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r0 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r0
            androidx.compose.runtime.ParcelableSnapshotMutableState r2 = r0.active$delegate
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r2.setValue(r4)
            r0.forceRecompose = r3
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.lock
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference r2 = androidx.compose.runtime.snapshots.SnapshotKt.currentGlobalSnapshot     // Catch: java.lang.Throwable -> Lbb
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.GlobalSnapshot r2 = (androidx.compose.runtime.snapshots.GlobalSnapshot) r2     // Catch: java.lang.Throwable -> Lbb
            java.util.Set r2 = r2.modified     // Catch: java.lang.Throwable -> Lbb
            if (r2 == 0) goto Lb3
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lbb
            r2 = r2 ^ r3
            if (r2 != r3) goto Lb3
            goto Lb4
        Lb3:
            r3 = r10
        Lb4:
            monitor-exit(r0)
            if (r3 == 0) goto Lba
            androidx.compose.runtime.snapshots.SnapshotKt.access$advanceGlobalSnapshot()
        Lba:
            return r1
        Lbb:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.LayoutNodeSubcompositionsState.takeNodeFromReusables(java.lang.Object):androidx.compose.ui.node.LayoutNode");
    }
}
