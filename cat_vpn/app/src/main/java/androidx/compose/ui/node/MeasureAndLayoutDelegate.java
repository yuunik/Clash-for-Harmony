package androidx.compose.ui.node;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.runtime.Latch;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.unit.Constraints;
import androidx.startup.StartupException;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class MeasureAndLayoutDelegate {
    public boolean duringMeasureLayout;
    public final LayoutNode root;
    public Constraints rootConstraints;
    public final Latch relayoutNodes = new Latch(0);
    public final OnPositionedDispatcher onPositionedDispatcher = new OnPositionedDispatcher();
    public final MutableVector onLayoutCompletedListeners = new MutableVector(new Owner.OnLayoutCompletedListener[16]);
    public final long measureIteration = 1;
    public final MutableVector postponedMeasureRequests = new MutableVector(new PostponedRequest[16]);

    public final class PostponedRequest {
        public final boolean isForced;
        public final boolean isLookahead;
        public final LayoutNode node;

        public PostponedRequest(LayoutNode layoutNode, boolean z, boolean z2) {
            this.node = layoutNode;
            this.isLookahead = z;
            this.isForced = z2;
        }
    }

    public MeasureAndLayoutDelegate(LayoutNode layoutNode) {
        this.root = layoutNode;
    }

    public static boolean getCanAffectParentInLookahead(LayoutNode layoutNode) {
        LookaheadAlignmentLines lookaheadAlignmentLines;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        if (!layoutNodeLayoutDelegate.lookaheadLayoutPending) {
            return false;
        }
        if (layoutNode.measuredByParentInLookahead != 1) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate;
            if (!((lookaheadPassDelegate == null || (lookaheadAlignmentLines = lookaheadPassDelegate.alignmentLines) == null || !lookaheadAlignmentLines.getRequired$ui_release()) ? false : true)) {
                return false;
            }
        }
        return true;
    }

    public final void dispatchOnPositionedCallbacks(boolean z) {
        OnPositionedDispatcher onPositionedDispatcher = this.onPositionedDispatcher;
        if (z) {
            MutableVector mutableVector = onPositionedDispatcher.layoutNodes;
            mutableVector.clear();
            LayoutNode layoutNode = this.root;
            mutableVector.add(layoutNode);
            layoutNode.needsOnPositionedDispatch = true;
        }
        OnPositionedDispatcher$Companion$DepthComparator onPositionedDispatcher$Companion$DepthComparator = new Comparator() { // from class: androidx.compose.ui.node.OnPositionedDispatcher$Companion$DepthComparator
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                LayoutNode layoutNode2 = (LayoutNode) obj;
                LayoutNode layoutNode3 = (LayoutNode) obj2;
                int iCompare = UnsignedKt.compare(layoutNode3.depth, layoutNode2.depth);
                return iCompare != 0 ? iCompare : UnsignedKt.compare(layoutNode2.hashCode(), layoutNode3.hashCode());
            }
        };
        MutableVector mutableVector2 = onPositionedDispatcher.layoutNodes;
        Arrays.sort(mutableVector2.content, 0, mutableVector2.size, onPositionedDispatcher$Companion$DepthComparator);
        int i = mutableVector2.size;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = mutableVector2.content;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if (layoutNode2.needsOnPositionedDispatch) {
                    OnPositionedDispatcher.dispatchHierarchy(layoutNode2);
                }
                i2--;
            } while (i2 >= 0);
        }
        mutableVector2.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /* JADX INFO: renamed from: doLookaheadRemeasure-sdFAvZA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m364doLookaheadRemeasuresdFAvZA(androidx.compose.ui.node.LayoutNode r5, androidx.compose.ui.unit.Constraints r6) {
        /*
            r4 = this;
            okhttp3.ConnectionPool r0 = r5.mLookaheadScope
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r5.layoutDelegate
            if (r6 == 0) goto L17
            if (r0 == 0) goto L15
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r2.lookaheadPassDelegate
            long r2 = r6.value
            boolean r6 = r0.m359remeasureBRTryo0(r2)
            goto L29
        L15:
            r6 = r1
            goto L29
        L17:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r6 = r2.lookaheadPassDelegate
            if (r6 == 0) goto L1e
            androidx.compose.ui.unit.Constraints r2 = r6.lookaheadConstraints
            goto L1f
        L1e:
            r2 = 0
        L1f:
            if (r2 == 0) goto L15
            if (r0 == 0) goto L15
            long r2 = r2.value
            boolean r6 = r6.m359remeasureBRTryo0(r2)
        L29:
            androidx.compose.ui.node.LayoutNode r0 = r5.getParent$ui_release()
            if (r6 == 0) goto L48
            if (r0 == 0) goto L48
            okhttp3.ConnectionPool r2 = r0.mLookaheadScope
            if (r2 != 0) goto L39
            r4.requestRemeasure(r0, r1)
            goto L48
        L39:
            int r5 = r5.measuredByParentInLookahead
            r2 = 1
            if (r5 != r2) goto L42
            r4.requestLookaheadRemeasure(r0, r1)
            goto L48
        L42:
            r2 = 2
            if (r5 != r2) goto L48
            r4.requestLookaheadRelayout(r0, r1)
        L48:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.m364doLookaheadRemeasuresdFAvZA(androidx.compose.ui.node.LayoutNode, androidx.compose.ui.unit.Constraints):boolean");
    }

    /* JADX INFO: renamed from: doRemeasure-sdFAvZA, reason: not valid java name */
    public final boolean m365doRemeasuresdFAvZA(LayoutNode layoutNode, Constraints constraints) {
        boolean zM354remeasure_Sx5XlM$ui_release;
        if (constraints != null) {
            zM354remeasure_Sx5XlM$ui_release = layoutNode.m354remeasure_Sx5XlM$ui_release(constraints);
        } else {
            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNode.layoutDelegate.measurePassDelegate;
            zM354remeasure_Sx5XlM$ui_release = layoutNode.m354remeasure_Sx5XlM$ui_release(measurePassDelegate.measuredOnce ? new Constraints(measurePassDelegate.measurementConstraints) : null);
        }
        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
        if (zM354remeasure_Sx5XlM$ui_release && parent$ui_release != null) {
            int i = layoutNode.measuredByParent;
            if (i == 1) {
                requestRemeasure(parent$ui_release, false);
            } else if (i == 2) {
                requestRelayout(parent$ui_release, false);
            }
        }
        return zM354remeasure_Sx5XlM$ui_release;
    }

    public final void forceMeasureTheSubtree(LayoutNode layoutNode) {
        Latch latch = this.relayoutNodes;
        if (((TreeSet) latch.spareList).isEmpty()) {
            return;
        }
        if (!this.duringMeasureLayout) {
            throw new IllegalStateException("Check failed.".toString());
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        if (!(!layoutNodeLayoutDelegate.measurePending)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if (layoutNode2.layoutDelegate.measurePending && latch.remove(layoutNode2)) {
                    remeasureAndRelayoutIfNeeded(layoutNode2);
                }
                if (!layoutNode2.layoutDelegate.measurePending) {
                    forceMeasureTheSubtree(layoutNode2);
                }
                i2++;
            } while (i2 < i);
        }
        if (layoutNodeLayoutDelegate.measurePending && latch.remove(layoutNode)) {
            remeasureAndRelayoutIfNeeded(layoutNode);
        }
    }

    public final boolean measureAndLayout(LayoutNode$_foldedChildren$1 layoutNode$_foldedChildren$1) {
        boolean z;
        Latch latch = this.relayoutNodes;
        LayoutNode layoutNode = this.root;
        if (!layoutNode.isAttached()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!layoutNode.isPlaced) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(!this.duringMeasureLayout)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = 0;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            try {
                if (!((TreeSet) latch.spareList).isEmpty()) {
                    z = false;
                    while (!((TreeSet) latch.spareList).isEmpty()) {
                        LayoutNode layoutNode2 = (LayoutNode) ((TreeSet) latch.spareList).first();
                        latch.remove(layoutNode2);
                        boolean zRemeasureAndRelayoutIfNeeded = remeasureAndRelayoutIfNeeded(layoutNode2);
                        if (layoutNode2 == layoutNode && zRemeasureAndRelayoutIfNeeded) {
                            z = true;
                        }
                    }
                    if (layoutNode$_foldedChildren$1 != null) {
                        layoutNode$_foldedChildren$1.invoke();
                    }
                } else {
                    z = false;
                }
                this.duringMeasureLayout = false;
            } catch (Throwable th) {
                this.duringMeasureLayout = false;
                throw th;
            }
        } else {
            z = false;
        }
        MutableVector mutableVector = this.onLayoutCompletedListeners;
        int i2 = mutableVector.size;
        if (i2 > 0) {
            Object[] objArr = mutableVector.content;
            do {
                ((Owner.OnLayoutCompletedListener) objArr[i]).onLayoutComplete();
                i++;
            } while (i < i2);
        }
        mutableVector.clear();
        return z;
    }

    /* JADX INFO: renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    public final void m366measureAndLayout0kLqBqw(LayoutNode layoutNode, long j) {
        LayoutNode layoutNode2 = this.root;
        if (!(!UnsignedKt.areEqual(layoutNode, layoutNode2))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!layoutNode2.isAttached()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!layoutNode2.isPlaced) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(!this.duringMeasureLayout)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = 0;
        byte b = 0;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            try {
                this.relayoutNodes.remove(layoutNode);
                boolean zM364doLookaheadRemeasuresdFAvZA = m364doLookaheadRemeasuresdFAvZA(layoutNode, new Constraints(j));
                m365doRemeasuresdFAvZA(layoutNode, new Constraints(j));
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
                if ((zM364doLookaheadRemeasuresdFAvZA || layoutNodeLayoutDelegate.lookaheadLayoutPending) && UnsignedKt.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE)) {
                    layoutNode.lookaheadReplace$ui_release();
                }
                if (layoutNodeLayoutDelegate.layoutPending && layoutNode.isPlaced) {
                    layoutNode.replace$ui_release();
                    this.onPositionedDispatcher.layoutNodes.add(layoutNode);
                    layoutNode.needsOnPositionedDispatch = true;
                }
            } finally {
                this.duringMeasureLayout = false;
            }
        }
        MutableVector mutableVector = this.onLayoutCompletedListeners;
        int i2 = mutableVector.size;
        if (i2 > 0) {
            Object[] objArr = mutableVector.content;
            do {
                ((Owner.OnLayoutCompletedListener) objArr[i]).onLayoutComplete();
                i++;
            } while (i < i2);
        }
        mutableVector.clear();
    }

    public final void measureOnly() {
        LayoutNode layoutNode = this.root;
        if (!layoutNode.isAttached()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!layoutNode.isPlaced) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(!this.duringMeasureLayout)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            try {
                recurseRemeasure(layoutNode);
            } finally {
                this.duringMeasureLayout = false;
            }
        }
    }

    public final void recurseRemeasure(LayoutNode layoutNode) {
        remeasureOnly(layoutNode);
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                boolean z = true;
                if (layoutNode2.measuredByParent != 1 && !layoutNode2.layoutDelegate.measurePassDelegate.alignmentLines.getRequired$ui_release()) {
                    z = false;
                }
                if (z) {
                    recurseRemeasure(layoutNode2);
                }
                i2++;
            } while (i2 < i);
        }
        remeasureOnly(layoutNode);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean remeasureAndRelayoutIfNeeded(androidx.compose.ui.node.LayoutNode r11) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.remeasureAndRelayoutIfNeeded(androidx.compose.ui.node.LayoutNode):boolean");
    }

    public final void remeasureOnly(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        if (layoutNodeLayoutDelegate.measurePending || layoutNodeLayoutDelegate.lookaheadMeasurePending) {
            Constraints constraints = layoutNode == this.root ? this.rootConstraints : null;
            if (layoutNodeLayoutDelegate.lookaheadMeasurePending) {
                m364doLookaheadRemeasuresdFAvZA(layoutNode, constraints);
            }
            m365doRemeasuresdFAvZA(layoutNode, constraints);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean requestLookaheadRelayout(androidx.compose.ui.node.LayoutNode r6, boolean r7) {
        /*
            r5 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.layoutDelegate
            int r1 = r0.layoutState
            int r1 = androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility.ordinal(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1e
            if (r1 == r2) goto L67
            r4 = 2
            if (r1 == r4) goto L1e
            r4 = 3
            if (r1 == r4) goto L67
            r4 = 4
            if (r1 != r4) goto L18
            goto L1e
        L18:
            androidx.startup.StartupException r6 = new androidx.startup.StartupException
            r6.<init>()
            throw r6
        L1e:
            boolean r1 = r0.lookaheadMeasurePending
            if (r1 != 0) goto L26
            boolean r1 = r0.lookaheadLayoutPending
            if (r1 == 0) goto L29
        L26:
            if (r7 != 0) goto L29
            goto L67
        L29:
            r0.lookaheadLayoutPending = r2
            r0.lookaheadLayoutPendingForAlignment = r2
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.layoutDelegate
            r7.layoutPending = r2
            r7.layoutPendingForAlignment = r2
            java.lang.Boolean r7 = r6.isPlacedInLookahead()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.UnsignedKt.areEqual(r7, r0)
            if (r7 == 0) goto L62
            androidx.compose.ui.node.LayoutNode r7 = r6.getParent$ui_release()
            if (r7 == 0) goto L4d
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.layoutDelegate
            boolean r0 = r0.lookaheadMeasurePending
            if (r0 != r2) goto L4d
            r0 = r2
            goto L4e
        L4d:
            r0 = r3
        L4e:
            if (r0 != 0) goto L62
            if (r7 == 0) goto L5a
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r7.layoutDelegate
            boolean r7 = r7.lookaheadLayoutPending
            if (r7 != r2) goto L5a
            r7 = r2
            goto L5b
        L5a:
            r7 = r3
        L5b:
            if (r7 != 0) goto L62
            androidx.compose.runtime.Latch r7 = r5.relayoutNodes
            r7.add(r6)
        L62:
            boolean r6 = r5.duringMeasureLayout
            if (r6 != 0) goto L67
            goto L68
        L67:
            r2 = r3
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.requestLookaheadRelayout(androidx.compose.ui.node.LayoutNode, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean requestLookaheadRemeasure(androidx.compose.ui.node.LayoutNode r6, boolean r7) {
        /*
            r5 = this;
            okhttp3.ConnectionPool r0 = r6.mLookaheadScope
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            if (r0 == 0) goto L6a
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.layoutDelegate
            int r3 = r0.layoutState
            int r3 = androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility.ordinal(r3)
            if (r3 == 0) goto L5e
            if (r3 == r1) goto L68
            r4 = 2
            if (r3 == r4) goto L5e
            r4 = 3
            if (r3 == r4) goto L5e
            r4 = 4
            if (r3 != r4) goto L58
            boolean r3 = r0.lookaheadMeasurePending
            if (r3 == 0) goto L27
            if (r7 != 0) goto L27
            goto L68
        L27:
            r0.lookaheadMeasurePending = r1
            r0.measurePending = r1
            java.lang.Boolean r7 = r6.isPlacedInLookahead()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.UnsignedKt.areEqual(r7, r0)
            if (r7 != 0) goto L3d
            boolean r7 = getCanAffectParentInLookahead(r6)
            if (r7 == 0) goto L53
        L3d:
            androidx.compose.ui.node.LayoutNode r7 = r6.getParent$ui_release()
            if (r7 == 0) goto L4b
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r7.layoutDelegate
            boolean r7 = r7.lookaheadMeasurePending
            if (r7 != r1) goto L4b
            r7 = r1
            goto L4c
        L4b:
            r7 = r2
        L4c:
            if (r7 != 0) goto L53
            androidx.compose.runtime.Latch r7 = r5.relayoutNodes
            r7.add(r6)
        L53:
            boolean r6 = r5.duringMeasureLayout
            if (r6 != 0) goto L68
            goto L69
        L58:
            androidx.startup.StartupException r6 = new androidx.startup.StartupException
            r6.<init>()
            throw r6
        L5e:
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r0 = new androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest
            r0.<init>(r6, r1, r7)
            androidx.compose.runtime.collection.MutableVector r6 = r5.postponedMeasureRequests
            r6.add(r0)
        L68:
            r1 = r2
        L69:
            return r1
        L6a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadLayout"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.requestLookaheadRemeasure(androidx.compose.ui.node.LayoutNode, boolean):boolean");
    }

    public final boolean requestRelayout(LayoutNode layoutNode, boolean z) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(layoutNodeLayoutDelegate.layoutState);
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return false;
        }
        if (iOrdinal != 4) {
            throw new StartupException();
        }
        if (!z && (layoutNodeLayoutDelegate.measurePending || layoutNodeLayoutDelegate.layoutPending)) {
            return false;
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.layoutDelegate;
        layoutNodeLayoutDelegate2.layoutPending = true;
        layoutNodeLayoutDelegate2.layoutPendingForAlignment = true;
        if (layoutNode.isPlaced) {
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            if (!(parent$ui_release != null && parent$ui_release.layoutDelegate.layoutPending)) {
                if (!(parent$ui_release != null && parent$ui_release.layoutDelegate.measurePending)) {
                    this.relayoutNodes.add(layoutNode);
                }
            }
        }
        return !this.duringMeasureLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean requestRemeasure(androidx.compose.ui.node.LayoutNode r6, boolean r7) {
        /*
            r5 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.layoutDelegate
            int r1 = r0.layoutState
            int r1 = androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility.ordinal(r1)
            r2 = 0
            if (r1 == 0) goto L6b
            r3 = 1
            if (r1 == r3) goto L6b
            r4 = 2
            if (r1 == r4) goto L61
            r4 = 3
            if (r1 == r4) goto L61
            r4 = 4
            if (r1 != r4) goto L5b
            boolean r0 = r0.measurePending
            if (r0 == 0) goto L1e
            if (r7 != 0) goto L1e
            goto L6b
        L1e:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.layoutDelegate
            r7.measurePending = r3
            boolean r0 = r6.isPlaced
            if (r0 != 0) goto L3f
            int r0 = r6.measuredByParent
            if (r0 == r3) goto L37
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r7 = r7.measurePassDelegate
            androidx.compose.ui.node.LookaheadAlignmentLines r7 = r7.alignmentLines
            boolean r7 = r7.getRequired$ui_release()
            if (r7 == 0) goto L35
            goto L37
        L35:
            r7 = r2
            goto L38
        L37:
            r7 = r3
        L38:
            if (r7 == 0) goto L3c
            r7 = r3
            goto L3d
        L3c:
            r7 = r2
        L3d:
            if (r7 == 0) goto L55
        L3f:
            androidx.compose.ui.node.LayoutNode r7 = r6.getParent$ui_release()
            if (r7 == 0) goto L4d
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r7.layoutDelegate
            boolean r7 = r7.measurePending
            if (r7 != r3) goto L4d
            r7 = r3
            goto L4e
        L4d:
            r7 = r2
        L4e:
            if (r7 != 0) goto L55
            androidx.compose.runtime.Latch r7 = r5.relayoutNodes
            r7.add(r6)
        L55:
            boolean r6 = r5.duringMeasureLayout
            if (r6 != 0) goto L6b
            r2 = r3
            goto L6b
        L5b:
            androidx.startup.StartupException r6 = new androidx.startup.StartupException
            r6.<init>()
            throw r6
        L61:
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r0 = new androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest
            r0.<init>(r6, r2, r7)
            androidx.compose.runtime.collection.MutableVector r6 = r5.postponedMeasureRequests
            r6.add(r0)
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.requestRemeasure(androidx.compose.ui.node.LayoutNode, boolean):boolean");
    }

    /* JADX INFO: renamed from: updateRootConstraints-BRTryo0, reason: not valid java name */
    public final void m367updateRootConstraintsBRTryo0(long j) {
        Constraints constraints = this.rootConstraints;
        if (constraints == null ? false : Constraints.m445equalsimpl0(constraints.value, j)) {
            return;
        }
        if (!(!this.duringMeasureLayout)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.rootConstraints = new Constraints(j);
        LayoutNode layoutNode = this.root;
        layoutNode.layoutDelegate.measurePending = true;
        this.relayoutNodes.add(layoutNode);
    }
}
