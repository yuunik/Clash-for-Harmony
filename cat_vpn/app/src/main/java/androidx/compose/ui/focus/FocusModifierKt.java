package androidx.compose.ui.focus;

import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Owner;
import androidx.startup.StartupException;
import java.util.Arrays;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class FocusModifierKt {
    public static final boolean backwardFocusSearch(FocusTargetModifierNode focusTargetModifierNode, Function1 function1) {
        int iOrdinal = focusTargetModifierNode.focusStateImpl.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetModifierNode activeChild = getActiveChild(focusTargetModifierNode);
                if (activeChild == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = activeChild.focusStateImpl.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new StartupException();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (!backwardFocusSearch(activeChild, function1) && !m189generateAndSearchChildren4C6V_qg(focusTargetModifierNode, activeChild, 2, function1) && (!activeChild.fetchFocusProperties$ui_release().canFocus || !((Boolean) function1.invoke(activeChild)).booleanValue())) {
                        return false;
                    }
                }
                return m189generateAndSearchChildren4C6V_qg(focusTargetModifierNode, activeChild, 2, function1);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new StartupException();
                }
                if (!pickChildForBackwardSearch(focusTargetModifierNode, function1)) {
                    if (!(focusTargetModifierNode.fetchFocusProperties$ui_release().canFocus ? ((Boolean) function1.invoke(focusTargetModifierNode)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return pickChildForBackwardSearch(focusTargetModifierNode, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX INFO: renamed from: beamBeats-I7lrPNg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m186beamBeatsI7lrPNg(androidx.compose.ui.geometry.Rect r16, androidx.compose.ui.geometry.Rect r17, androidx.compose.ui.geometry.Rect r18, int r19) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.m186beamBeatsI7lrPNg(androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, int):boolean");
    }

    public static final boolean beamBeats_I7lrPNg$inSourceBeam(int i, Rect rect, Rect rect2) {
        if (!((i == 3) || i == 4)) {
            if (!((i == 5) || i == 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (rect.right <= rect2.left || rect.left >= rect2.right) {
                return false;
            }
        } else if (rect.bottom <= rect2.top || rect.top >= rect2.bottom) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean clearFocus(androidx.compose.ui.focus.FocusTargetModifierNode r4, boolean r5, boolean r6) {
        /*
            androidx.compose.ui.focus.FocusStateImpl r0 = r4.focusStateImpl
            int r0 = r0.ordinal()
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            r2 = 1
            if (r0 == 0) goto L39
            if (r0 == r2) goto L24
            r3 = 2
            if (r0 == r3) goto L1a
            r4 = 3
            if (r0 != r4) goto L14
            goto L40
        L14:
            androidx.startup.StartupException r4 = new androidx.startup.StartupException
            r4.<init>()
            throw r4
        L1a:
            if (r5 == 0) goto L41
            r4.focusStateImpl = r1
            if (r6 == 0) goto L41
            refreshFocusEventNodes(r4)
            goto L41
        L24:
            androidx.compose.ui.focus.FocusTargetModifierNode r0 = getActiveChild(r4)
            if (r0 == 0) goto L2f
            boolean r5 = clearFocus(r0, r5, r6)
            goto L30
        L2f:
            r5 = r2
        L30:
            if (r5 == 0) goto L37
            r4.focusStateImpl = r1
            if (r6 == 0) goto L40
            goto L3d
        L37:
            r5 = 0
            goto L41
        L39:
            r4.focusStateImpl = r1
            if (r6 == 0) goto L40
        L3d:
            refreshFocusEventNodes(r4)
        L40:
            r5 = r2
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.clearFocus(androidx.compose.ui.focus.FocusTargetModifierNode, boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0095 -> B:8:0x001a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void collectAccessibleChildren(androidx.compose.ui.node.DelegatableNode r8, androidx.compose.runtime.collection.MutableVector r9) {
        /*
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            androidx.compose.ui.Modifier$Node r8 = r8.node
            boolean r0 = r8.isAttached
            if (r0 == 0) goto L9a
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r1 = new androidx.compose.ui.Modifier.Node[r1]
            r0.<init>(r1)
            androidx.compose.ui.Modifier$Node r1 = r8.child
            if (r1 != 0) goto L17
            goto L95
        L17:
            r0.add(r1)
        L1a:
            boolean r8 = r0.isNotEmpty()
            if (r8 == 0) goto L99
            int r8 = r0.size
            r1 = 1
            int r8 = r8 - r1
            java.lang.Object r8 = r0.removeAt(r8)
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r2 = r8.aggregateChildKindSet
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L95
            r2 = r8
        L31:
            if (r2 == 0) goto L95
            int r3 = r2.kindSet
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L92
            boolean r3 = r2 instanceof androidx.compose.ui.focus.FocusTargetModifierNode
            if (r3 == 0) goto L8f
            r3 = r2
            androidx.compose.ui.focus.FocusTargetModifierNode r3 = (androidx.compose.ui.focus.FocusTargetModifierNode) r3
            boolean r4 = r3.isAttached
            r5 = 0
            if (r4 != 0) goto L46
            goto L90
        L46:
            androidx.compose.ui.focus.FocusPropertiesImpl r4 = r3.fetchFocusProperties$ui_release()
            boolean r4 = r4.canFocus
            if (r4 == 0) goto L52
            r9.add(r3)
            goto L90
        L52:
            androidx.compose.ui.focus.FocusPropertiesImpl r3 = r3.fetchFocusProperties$ui_release()
            androidx.compose.ui.focus.FocusDirection r4 = new androidx.compose.ui.focus.FocusDirection
            r6 = 7
            r4.<init>(r6)
            androidx.compose.ui.focus.FocusProperties$exit$1 r3 = r3.enter
            java.lang.Object r3 = r3.invoke(r4)
            r4 = r3
            androidx.compose.ui.focus.FocusRequester r4 = (androidx.compose.ui.focus.FocusRequester) r4
            androidx.compose.ui.focus.FocusRequester r6 = androidx.compose.ui.focus.FocusRequester.Default
            boolean r4 = kotlin.UnsignedKt.areEqual(r4, r6)
            if (r4 != 0) goto L6e
            goto L6f
        L6e:
            r3 = 0
        L6f:
            androidx.compose.ui.focus.FocusRequester r3 = (androidx.compose.ui.focus.FocusRequester) r3
            if (r3 == 0) goto L8f
            androidx.compose.ui.focus.FocusRequester r4 = androidx.compose.ui.focus.FocusRequester.Cancel
            boolean r4 = kotlin.UnsignedKt.areEqual(r3, r4)
            if (r4 != 0) goto L90
            androidx.compose.runtime.collection.MutableVector r3 = r3.focusRequesterNodes
            int r4 = r3.size
            if (r4 <= 0) goto L90
            java.lang.Object[] r3 = r3.content
            r6 = r5
        L84:
            r7 = r3[r6]
            androidx.compose.ui.focus.FocusRequesterModifierNode r7 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r7
            collectAccessibleChildren(r7, r9)
            int r6 = r6 + r1
            if (r6 < r4) goto L84
            goto L90
        L8f:
            r5 = r1
        L90:
            if (r5 == 0) goto L1a
        L92:
            androidx.compose.ui.Modifier$Node r2 = r2.child
            goto L31
        L95:
            rikka.sui.Sui.access$addLayoutNodeChildren(r0, r8)
            goto L1a
        L99:
            return
        L9a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Check failed."
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.collectAccessibleChildren(androidx.compose.ui.node.DelegatableNode, androidx.compose.runtime.collection.MutableVector):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0030, code lost:
    
        rikka.sui.Sui.access$addLayoutNodeChildren(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0030, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.focus.FocusTargetModifierNode findActiveFocusNode(androidx.compose.ui.focus.FocusTargetModifierNode r4) {
        /*
            androidx.compose.ui.focus.FocusStateImpl r0 = r4.focusStateImpl
            int r0 = r0.ordinal()
            if (r0 == 0) goto L6e
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L19
            r1 = 2
            if (r0 == r1) goto L6e
            r4 = 3
            if (r0 != r4) goto L13
            return r2
        L13:
            androidx.startup.StartupException r4 = new androidx.startup.StartupException
            r4.<init>()
            throw r4
        L19:
            androidx.compose.ui.Modifier$Node r4 = r4.node
            boolean r0 = r4.isAttached
            if (r0 == 0) goto L62
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r3 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r3]
            r0.<init>(r3)
            androidx.compose.ui.Modifier$Node r3 = r4.child
            if (r3 != 0) goto L2d
            goto L45
        L2d:
            r0.add(r3)
        L30:
            boolean r4 = r0.isNotEmpty()
            if (r4 == 0) goto L61
            int r4 = r0.size
            int r4 = r4 - r1
            java.lang.Object r4 = r0.removeAt(r4)
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r3 = r4.aggregateChildKindSet
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L49
        L45:
            rikka.sui.Sui.access$addLayoutNodeChildren(r0, r4)
            goto L30
        L49:
            if (r4 == 0) goto L30
            int r3 = r4.kindSet
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L5e
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusTargetModifierNode
            if (r3 == 0) goto L30
            androidx.compose.ui.focus.FocusTargetModifierNode r4 = (androidx.compose.ui.focus.FocusTargetModifierNode) r4
            androidx.compose.ui.focus.FocusTargetModifierNode r4 = findActiveFocusNode(r4)
            if (r4 == 0) goto L30
            return r4
        L5e:
            androidx.compose.ui.Modifier$Node r4 = r4.child
            goto L49
        L61:
            return r2
        L62:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.findActiveFocusNode(androidx.compose.ui.focus.FocusTargetModifierNode):androidx.compose.ui.focus.FocusTargetModifierNode");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /* JADX INFO: renamed from: findBestCandidate-4WY_MpI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.focus.FocusTargetModifierNode m187findBestCandidate4WY_MpI(androidx.compose.runtime.collection.MutableVector r12, androidx.compose.ui.geometry.Rect r13, int r14) {
        /*
            r0 = 3
            r1 = 0
            r2 = 1
            if (r14 != r0) goto L7
            r0 = r2
            goto L8
        L7:
            r0 = r1
        L8:
            float r3 = r13.left
            float r4 = r13.right
            r5 = 0
            if (r0 == 0) goto L13
            float r4 = r4 - r3
            float r0 = (float) r2
            float r4 = r4 + r0
            goto L1f
        L13:
            r0 = 4
            if (r14 != r0) goto L18
            r0 = r2
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 == 0) goto L24
            float r4 = r4 - r3
            float r0 = (float) r2
            float r4 = r4 + r0
            float r4 = -r4
        L1f:
            androidx.compose.ui.geometry.Rect r0 = r13.translate(r4, r5)
            goto L44
        L24:
            r0 = 5
            if (r14 != r0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            float r3 = r13.top
            float r4 = r13.bottom
            if (r0 == 0) goto L34
            float r4 = r4 - r3
            float r0 = (float) r2
            float r4 = r4 + r0
            goto L40
        L34:
            r0 = 6
            if (r14 != r0) goto L39
            r0 = r2
            goto L3a
        L39:
            r0 = r1
        L3a:
            if (r0 == 0) goto L8e
            float r4 = r4 - r3
            float r0 = (float) r2
            float r4 = r4 + r0
            float r4 = -r4
        L40:
            androidx.compose.ui.geometry.Rect r0 = r13.translate(r5, r4)
        L44:
            int r3 = r12.size
            r4 = 0
            if (r3 <= 0) goto L8d
            java.lang.Object[] r12 = r12.content
            r5 = r1
        L4c:
            r6 = r12[r5]
            androidx.compose.ui.focus.FocusTargetModifierNode r6 = (androidx.compose.ui.focus.FocusTargetModifierNode) r6
            boolean r7 = isEligibleForFocusSearch(r6)
            if (r7 == 0) goto L89
            androidx.compose.ui.geometry.Rect r7 = focusRect(r6)
            boolean r8 = isBetterCandidate_I7lrPNg$isCandidate(r14, r7, r13)
            if (r8 != 0) goto L61
            goto L84
        L61:
            boolean r8 = isBetterCandidate_I7lrPNg$isCandidate(r14, r0, r13)
            if (r8 != 0) goto L68
            goto L82
        L68:
            boolean r8 = m186beamBeatsI7lrPNg(r13, r7, r0, r14)
            if (r8 == 0) goto L6f
            goto L82
        L6f:
            boolean r8 = m186beamBeatsI7lrPNg(r13, r0, r7, r14)
            if (r8 == 0) goto L76
            goto L84
        L76:
            long r8 = isBetterCandidate_I7lrPNg$weightedDistance(r14, r13, r7)
            long r10 = isBetterCandidate_I7lrPNg$weightedDistance(r14, r13, r0)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L84
        L82:
            r8 = r2
            goto L85
        L84:
            r8 = r1
        L85:
            if (r8 == 0) goto L89
            r4 = r6
            r0 = r7
        L89:
            int r5 = r5 + 1
            if (r5 < r3) goto L4c
        L8d:
            return r4
        L8e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "This function should only be used for 2-D focus search"
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.m187findBestCandidate4WY_MpI(androidx.compose.runtime.collection.MutableVector, androidx.compose.ui.geometry.Rect, int):androidx.compose.ui.focus.FocusTargetModifierNode");
    }

    /* JADX INFO: renamed from: findChildCorrespondingToFocusEnter--OM-vw8, reason: not valid java name */
    public static final boolean m188findChildCorrespondingToFocusEnterOMvw8(FocusTargetModifierNode focusTargetModifierNode, int i, Function1 function1) {
        Rect rect;
        Object objInvoke = focusTargetModifierNode.fetchFocusProperties$ui_release().enter.invoke(new FocusDirection(i));
        if (UnsignedKt.areEqual((FocusRequester) objInvoke, FocusRequester.Default)) {
            objInvoke = null;
        }
        FocusRequester focusRequester = (FocusRequester) objInvoke;
        if (focusRequester != null) {
            if (UnsignedKt.areEqual(focusRequester, FocusRequester.Cancel)) {
                return false;
            }
            return focusRequester.findFocusTarget$ui_release(function1);
        }
        MutableVector mutableVector = new MutableVector(new FocusTargetModifierNode[16]);
        collectAccessibleChildren(focusTargetModifierNode, mutableVector);
        boolean z = true;
        if (mutableVector.size <= 1) {
            FocusTargetModifierNode focusTargetModifierNode2 = (FocusTargetModifierNode) (mutableVector.isEmpty() ? null : mutableVector.content[0]);
            if (focusTargetModifierNode2 != null) {
                return ((Boolean) function1.invoke(focusTargetModifierNode2)).booleanValue();
            }
            return false;
        }
        if (i == 7) {
            i = 4;
        }
        if ((i == 4) || i == 6) {
            Rect rectFocusRect = focusRect(focusTargetModifierNode);
            float f = rectFocusRect.left;
            float f2 = rectFocusRect.top;
            rect = new Rect(f, f2, f, f2);
        } else {
            if (!(i == 3) && i != 5) {
                z = false;
            }
            if (!z) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            Rect rectFocusRect2 = focusRect(focusTargetModifierNode);
            float f3 = rectFocusRect2.right;
            float f4 = rectFocusRect2.bottom;
            rect = new Rect(f3, f4, f3, f4);
        }
        FocusTargetModifierNode focusTargetModifierNodeM187findBestCandidate4WY_MpI = m187findBestCandidate4WY_MpI(mutableVector, rect, i);
        if (focusTargetModifierNodeM187findBestCandidate4WY_MpI != null) {
            return ((Boolean) function1.invoke(focusTargetModifierNodeM187findBestCandidate4WY_MpI)).booleanValue();
        }
        return false;
    }

    public static final Modifier focusProperties(Modifier modifier, Function1 function1) {
        return modifier.then(new FocusPropertiesElement(function1));
    }

    public static final Rect focusRect(FocusTargetModifierNode focusTargetModifierNode) {
        Rect rectLocalBoundingBoxOf;
        NodeCoordinator nodeCoordinator = focusTargetModifierNode.coordinator;
        return (nodeCoordinator == null || (rectLocalBoundingBoxOf = LayoutKt.findRootCoordinates(nodeCoordinator).localBoundingBoxOf(nodeCoordinator, false)) == null) ? Rect.Zero : rectLocalBoundingBoxOf;
    }

    public static final Modifier focusRequester(Modifier modifier, FocusRequester focusRequester) {
        return modifier.then(new FocusRequesterElement(focusRequester));
    }

    public static final boolean forwardFocusSearch(FocusTargetModifierNode focusTargetModifierNode, Function1 function1) {
        int iOrdinal = focusTargetModifierNode.focusStateImpl.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetModifierNode activeChild = getActiveChild(focusTargetModifierNode);
                if (activeChild != null) {
                    return forwardFocusSearch(activeChild, function1) || m189generateAndSearchChildren4C6V_qg(focusTargetModifierNode, activeChild, 1, function1);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new StartupException();
                }
                if (focusTargetModifierNode.fetchFocusProperties$ui_release().canFocus) {
                    return ((Boolean) function1.invoke(focusTargetModifierNode)).booleanValue();
                }
            }
        }
        return pickChildForForwardSearch(focusTargetModifierNode, function1);
    }

    /* JADX INFO: renamed from: generateAndSearchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m189generateAndSearchChildren4C6V_qg(FocusTargetModifierNode focusTargetModifierNode, FocusTargetModifierNode focusTargetModifierNode2, int i, Function1 function1) {
        if (m192searchChildren4C6V_qg(focusTargetModifierNode, focusTargetModifierNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) m191searchBeyondBoundsOMvw8(focusTargetModifierNode, i, new OneDimensionalFocusSearchKt$generateAndSearchChildren$1(focusTargetModifierNode, focusTargetModifierNode2, i, function1, 0));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: generateAndSearchChildren-4C6V_qg$1, reason: not valid java name */
    public static final boolean m190generateAndSearchChildren4C6V_qg$1(FocusTargetModifierNode focusTargetModifierNode, FocusTargetModifierNode focusTargetModifierNode2, int i, Function1 function1) {
        if (m193searchChildren4C6V_qg$1(focusTargetModifierNode, focusTargetModifierNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) m191searchBeyondBoundsOMvw8(focusTargetModifierNode, i, new OneDimensionalFocusSearchKt$generateAndSearchChildren$1(focusTargetModifierNode, focusTargetModifierNode2, i, function1, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x001b, code lost:
    
        rikka.sui.Sui.access$addLayoutNodeChildren(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x001b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.focus.FocusTargetModifierNode getActiveChild(androidx.compose.ui.focus.FocusTargetModifierNode r4) {
        /*
            androidx.compose.ui.Modifier$Node r4 = r4.node
            boolean r0 = r4.isAttached
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            if (r0 == 0) goto L56
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r2 = new androidx.compose.ui.Modifier.Node[r2]
            r0.<init>(r2)
            androidx.compose.ui.Modifier$Node r2 = r4.child
            if (r2 != 0) goto L18
            goto L31
        L18:
            r0.add(r2)
        L1b:
            boolean r4 = r0.isNotEmpty()
            if (r4 == 0) goto L55
            int r4 = r0.size
            r2 = 1
            int r4 = r4 - r2
            java.lang.Object r4 = r0.removeAt(r4)
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r3 = r4.aggregateChildKindSet
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L35
        L31:
            rikka.sui.Sui.access$addLayoutNodeChildren(r0, r4)
            goto L1b
        L35:
            if (r4 == 0) goto L1b
            int r3 = r4.kindSet
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L52
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusTargetModifierNode
            if (r3 == 0) goto L1b
            androidx.compose.ui.focus.FocusTargetModifierNode r4 = (androidx.compose.ui.focus.FocusTargetModifierNode) r4
            androidx.compose.ui.focus.FocusStateImpl r3 = r4.focusStateImpl
            int r3 = r3.ordinal()
            if (r3 == 0) goto L51
            if (r3 == r2) goto L51
            r2 = 2
            if (r3 == r2) goto L51
            goto L1b
        L51:
            return r4
        L52:
            androidx.compose.ui.Modifier$Node r4 = r4.child
            goto L35
        L55:
            return r1
        L56:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.getActiveChild(androidx.compose.ui.focus.FocusTargetModifierNode):androidx.compose.ui.focus.FocusTargetModifierNode");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0019, code lost:
    
        rikka.sui.Sui.access$addLayoutNodeChildren(r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0019, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.focus.FocusStateImpl getFocusState(androidx.compose.ui.focus.FocusEventModifierNode r3) {
        /*
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            androidx.compose.ui.Modifier$Node r3 = r3.node
            boolean r0 = r3.isAttached
            if (r0 == 0) goto L56
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r1 = new androidx.compose.ui.Modifier.Node[r1]
            r0.<init>(r1)
            androidx.compose.ui.Modifier$Node r1 = r3.child
            if (r1 != 0) goto L16
            goto L2f
        L16:
            r0.add(r1)
        L19:
            boolean r3 = r0.isNotEmpty()
            if (r3 == 0) goto L53
            int r3 = r0.size
            r1 = 1
            int r3 = r3 - r1
            java.lang.Object r3 = r0.removeAt(r3)
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r2 = r3.aggregateChildKindSet
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L33
        L2f:
            rikka.sui.Sui.access$addLayoutNodeChildren(r0, r3)
            goto L19
        L33:
            if (r3 == 0) goto L19
            int r2 = r3.kindSet
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L50
            boolean r2 = r3 instanceof androidx.compose.ui.focus.FocusTargetModifierNode
            if (r2 == 0) goto L19
            androidx.compose.ui.focus.FocusTargetModifierNode r3 = (androidx.compose.ui.focus.FocusTargetModifierNode) r3
            androidx.compose.ui.focus.FocusStateImpl r3 = r3.focusStateImpl
            int r2 = r3.ordinal()
            if (r2 == 0) goto L4f
            if (r2 == r1) goto L4f
            r1 = 2
            if (r2 == r1) goto L4f
            goto L19
        L4f:
            return r3
        L50:
            androidx.compose.ui.Modifier$Node r3 = r3.child
            goto L33
        L53:
            androidx.compose.ui.focus.FocusStateImpl r3 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            return r3
        L56:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.getFocusState(androidx.compose.ui.focus.FocusEventModifierNode):androidx.compose.ui.focus.FocusStateImpl");
    }

    public static final void grantFocus(FocusTargetModifierNode focusTargetModifierNode) {
        Sui.observeReads(focusTargetModifierNode, new LayoutNode$_foldedChildren$1(13, focusTargetModifierNode));
        int iOrdinal = focusTargetModifierNode.focusStateImpl.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            focusTargetModifierNode.focusStateImpl = FocusStateImpl.Active;
        }
    }

    public static final boolean isBetterCandidate_I7lrPNg$isCandidate(int i, Rect rect, Rect rect2) {
        boolean z = i == 3;
        float f = rect.left;
        float f2 = rect.right;
        float f3 = rect2.left;
        float f4 = rect2.right;
        if (!z) {
            if (!(i == 4)) {
                boolean z2 = i == 5;
                float f5 = rect.top;
                float f6 = rect.bottom;
                float f7 = rect2.top;
                float f8 = rect2.bottom;
                if (!z2) {
                    if (!(i == 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    if ((f7 < f5 || f8 <= f5) && f8 < f6) {
                        return true;
                    }
                } else if ((f8 > f6 || f7 >= f6) && f7 > f5) {
                    return true;
                }
            } else if ((f3 < f || f4 <= f) && f4 < f2) {
                return true;
            }
        } else if ((f4 > f2 || f3 >= f2) && f3 > f) {
            return true;
        }
        return false;
    }

    public static final long isBetterCandidate_I7lrPNg$weightedDistance(int i, Rect rect, Rect rect2) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean z = i == 3;
        float f5 = rect.bottom;
        float f6 = rect.top;
        float f7 = rect.right;
        float f8 = rect.left;
        float f9 = rect2.top;
        float f10 = rect2.bottom;
        float f11 = rect2.left;
        float f12 = rect2.right;
        if (z) {
            f2 = f8;
            f = f12;
        } else {
            if (i == 4) {
                f = f7;
                f2 = f11;
            } else {
                if (i == 5) {
                    f2 = f6;
                    f = f10;
                } else {
                    if (!(i == 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    f = f5;
                    f2 = f9;
                }
            }
        }
        long jAbs = (long) Math.abs(Math.max(0.0f, f2 - f));
        if ((i == 3) || i == 4) {
            f3 = 2;
            f4 = ((f5 - f6) / f3) + f6;
        } else {
            if (!((i == 5) || i == 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            f3 = 2;
            f4 = ((f7 - f8) / f3) + f8;
            f10 = f12;
            f9 = f11;
        }
        long jAbs2 = (long) Math.abs(f4 - (((f10 - f9) / f3) + f9));
        return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
    }

    public static final boolean isEligibleForFocusSearch(FocusTargetModifierNode focusTargetModifierNode) {
        LayoutNode layoutNode;
        LayoutNode layoutNode2;
        NodeCoordinator nodeCoordinator = focusTargetModifierNode.coordinator;
        if ((nodeCoordinator == null || (layoutNode2 = nodeCoordinator.layoutNode) == null || !layoutNode2.isPlaced) ? false : true) {
            if ((nodeCoordinator == null || (layoutNode = nodeCoordinator.layoutNode) == null || !layoutNode.isAttached()) ? false : true) {
                return true;
            }
        }
        return false;
    }

    public static final Modifier onFocusChanged(Modifier modifier, Function1 function1) {
        return modifier.then(new FocusChangedElement(function1));
    }

    public static final boolean pickChildForBackwardSearch(FocusTargetModifierNode focusTargetModifierNode, Function1 function1) {
        Object[] objArrCopyOf = new FocusTargetModifierNode[16];
        Modifier.Node node = focusTargetModifierNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.child;
        if (node2 == null) {
            Sui.access$addLayoutNodeChildren(mutableVector, node);
        } else {
            mutableVector.add(node2);
        }
        int i = 0;
        while (mutableVector.isNotEmpty()) {
            Modifier.Node node3 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
            if ((node3.aggregateChildKindSet & 1024) == 0) {
                Sui.access$addLayoutNodeChildren(mutableVector, node3);
            } else {
                while (true) {
                    if (node3 == null) {
                        break;
                    }
                    if ((node3.kindSet & 1024) == 0) {
                        node3 = node3.child;
                    } else if (node3 instanceof FocusTargetModifierNode) {
                        FocusTargetModifierNode focusTargetModifierNode2 = (FocusTargetModifierNode) node3;
                        int i2 = i + 1;
                        if (objArrCopyOf.length < i2) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i2, objArrCopyOf.length * 2));
                        }
                        objArrCopyOf[i] = focusTargetModifierNode2;
                        i = i2;
                    }
                }
            }
        }
        Arrays.sort(objArrCopyOf, 0, i, FocusableChildrenComparator.INSTANCE);
        if (i > 0) {
            int i3 = i - 1;
            do {
                FocusTargetModifierNode focusTargetModifierNode3 = (FocusTargetModifierNode) objArrCopyOf[i3];
                if (isEligibleForFocusSearch(focusTargetModifierNode3) && backwardFocusSearch(focusTargetModifierNode3, function1)) {
                    return true;
                }
                i3--;
            } while (i3 >= 0);
        }
        return false;
    }

    public static final boolean pickChildForForwardSearch(FocusTargetModifierNode focusTargetModifierNode, Function1 function1) {
        Object[] objArrCopyOf = new FocusTargetModifierNode[16];
        Modifier.Node node = focusTargetModifierNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.child;
        if (node2 == null) {
            Sui.access$addLayoutNodeChildren(mutableVector, node);
        } else {
            mutableVector.add(node2);
        }
        int i = 0;
        while (mutableVector.isNotEmpty()) {
            Modifier.Node node3 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
            if ((node3.aggregateChildKindSet & 1024) == 0) {
                Sui.access$addLayoutNodeChildren(mutableVector, node3);
            } else {
                while (true) {
                    if (node3 == null) {
                        break;
                    }
                    if ((node3.kindSet & 1024) == 0) {
                        node3 = node3.child;
                    } else if (node3 instanceof FocusTargetModifierNode) {
                        FocusTargetModifierNode focusTargetModifierNode2 = (FocusTargetModifierNode) node3;
                        int i2 = i + 1;
                        if (objArrCopyOf.length < i2) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i2, objArrCopyOf.length * 2));
                        }
                        objArrCopyOf[i] = focusTargetModifierNode2;
                        i = i2;
                    }
                }
            }
        }
        Arrays.sort(objArrCopyOf, 0, i, FocusableChildrenComparator.INSTANCE);
        if (i <= 0) {
            return false;
        }
        int i3 = 0;
        do {
            FocusTargetModifierNode focusTargetModifierNode3 = (FocusTargetModifierNode) objArrCopyOf[i3];
            if (isEligibleForFocusSearch(focusTargetModifierNode3) && forwardFocusSearch(focusTargetModifierNode3, function1)) {
                return true;
            }
            i3++;
        } while (i3 < i);
        return false;
    }

    public static final void refreshFocusEventNodes(FocusTargetModifierNode focusTargetModifierNode) {
        NodeChain nodeChain;
        Modifier.Node node = focusTargetModifierNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Node node2 = node.parent;
        LayoutNode layoutNodeRequireLayoutNode = Sui.requireLayoutNode(focusTargetModifierNode);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & 5120) != 0) {
                while (node2 != null) {
                    int i = node2.kindSet;
                    if ((i & 5120) != 0) {
                        if ((i & 1024) != 0) {
                            return;
                        }
                        if (!(node2 instanceof FocusEventModifierNode)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) node2;
                        focusEventModifierNode.onFocusEvent(getFocusState(focusEventModifierNode));
                    }
                    node2 = node2.parent;
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
        }
    }

    public static final boolean requestFocus(FocusTargetModifierNode focusTargetModifierNode) {
        if (!focusTargetModifierNode.node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!focusTargetModifierNode.fetchFocusProperties$ui_release().canFocus) {
            return m188findChildCorrespondingToFocusEnterOMvw8(focusTargetModifierNode, 7, FocusProperties$exit$1.INSTANCE$19);
        }
        int iOrdinal = focusTargetModifierNode.focusStateImpl.ordinal();
        boolean z = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetModifierNode activeChild = getActiveChild(focusTargetModifierNode);
                if (activeChild != null ? clearFocus(activeChild, false, true) : true) {
                    grantFocus(focusTargetModifierNode);
                } else {
                    z = false;
                }
                if (z) {
                    refreshFocusEventNodes(focusTargetModifierNode);
                }
                return z;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new StartupException();
                }
                Modifier.Node nodeNearestAncestor = Sui.nearestAncestor(focusTargetModifierNode, 1024);
                if (!(nodeNearestAncestor instanceof FocusTargetModifierNode)) {
                    nodeNearestAncestor = null;
                }
                FocusTargetModifierNode focusTargetModifierNode2 = (FocusTargetModifierNode) nodeNearestAncestor;
                if (focusTargetModifierNode2 != null) {
                    return requestFocusForChild(focusTargetModifierNode2, focusTargetModifierNode);
                }
                if (requestFocusForOwner(focusTargetModifierNode)) {
                    grantFocus(focusTargetModifierNode);
                } else {
                    z = false;
                }
                if (z) {
                    refreshFocusEventNodes(focusTargetModifierNode);
                }
                return z;
            }
        }
        refreshFocusEventNodes(focusTargetModifierNode);
        return true;
    }

    public static final boolean requestFocusForChild(FocusTargetModifierNode focusTargetModifierNode, FocusTargetModifierNode focusTargetModifierNode2) {
        Modifier.Node nodeNearestAncestor = Sui.nearestAncestor(focusTargetModifierNode2, 1024);
        if (!(nodeNearestAncestor instanceof FocusTargetModifierNode)) {
            nodeNearestAncestor = null;
        }
        if (!UnsignedKt.areEqual((FocusTargetModifierNode) nodeNearestAncestor, focusTargetModifierNode)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int iOrdinal = focusTargetModifierNode.focusStateImpl.ordinal();
        FocusStateImpl focusStateImpl = FocusStateImpl.ActiveParent;
        if (iOrdinal == 0) {
            grantFocus(focusTargetModifierNode2);
            focusTargetModifierNode.focusStateImpl = focusStateImpl;
            refreshFocusEventNodes(focusTargetModifierNode2);
            refreshFocusEventNodes(focusTargetModifierNode);
            return true;
        }
        if (iOrdinal == 1) {
            if (getActiveChild(focusTargetModifierNode) == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            FocusTargetModifierNode activeChild = getActiveChild(focusTargetModifierNode);
            if (activeChild != null ? clearFocus(activeChild, false, true) : true) {
                grantFocus(focusTargetModifierNode2);
            } else {
                z = false;
            }
            if (!z) {
                return z;
            }
            refreshFocusEventNodes(focusTargetModifierNode2);
            return z;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new StartupException();
            }
            Modifier.Node nodeNearestAncestor2 = Sui.nearestAncestor(focusTargetModifierNode, 1024);
            FocusTargetModifierNode focusTargetModifierNode3 = (FocusTargetModifierNode) (nodeNearestAncestor2 instanceof FocusTargetModifierNode ? nodeNearestAncestor2 : null);
            if (focusTargetModifierNode3 == null && requestFocusForOwner(focusTargetModifierNode)) {
                focusTargetModifierNode.focusStateImpl = FocusStateImpl.Active;
                refreshFocusEventNodes(focusTargetModifierNode);
                return requestFocusForChild(focusTargetModifierNode, focusTargetModifierNode2);
            }
            if (focusTargetModifierNode3 != null && requestFocusForChild(focusTargetModifierNode3, focusTargetModifierNode)) {
                boolean zRequestFocusForChild = requestFocusForChild(focusTargetModifierNode, focusTargetModifierNode2);
                if (focusTargetModifierNode.focusStateImpl == focusStateImpl) {
                    return zRequestFocusForChild;
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        return false;
    }

    public static final boolean requestFocusForOwner(FocusTargetModifierNode focusTargetModifierNode) {
        LayoutNode layoutNode;
        Owner owner;
        NodeCoordinator nodeCoordinator = focusTargetModifierNode.coordinator;
        if (nodeCoordinator == null || (layoutNode = nodeCoordinator.layoutNode) == null || (owner = layoutNode.owner) == null) {
            throw new IllegalStateException("Owner not initialized.".toString());
        }
        return owner.requestFocus();
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x015e, code lost:
    
        r13.remove((androidx.compose.foundation.lazy.LazyListBeyondBoundsInfo.Interval) r12.element);
        r0 = (androidx.compose.ui.layout.Remeasurement) r7.remeasurement$delegate.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x016d, code lost:
    
        if (r0 == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x016f, code lost:
    
        r0.forceRemeasure();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0126  */
    /* JADX INFO: renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m191searchBeyondBoundsOMvw8(androidx.compose.ui.focus.FocusTargetModifierNode r17, int r18, androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1 r19) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.m191searchBeyondBoundsOMvw8(androidx.compose.ui.focus.FocusTargetModifierNode, int, androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1):java.lang.Object");
    }

    /* JADX INFO: renamed from: searchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m192searchChildren4C6V_qg(FocusTargetModifierNode focusTargetModifierNode, FocusTargetModifierNode focusTargetModifierNode2, int i, Function1 function1) {
        if (!(focusTargetModifierNode.focusStateImpl == FocusStateImpl.ActiveParent)) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        Object[] objArrCopyOf = new FocusTargetModifierNode[16];
        Modifier.Node node = focusTargetModifierNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.child;
        if (node2 == null) {
            Sui.access$addLayoutNodeChildren(mutableVector, node);
        } else {
            mutableVector.add(node2);
        }
        int i2 = 0;
        while (mutableVector.isNotEmpty()) {
            Modifier.Node node3 = (Modifier.Node) mutableVector.removeAt(mutableVector.size - 1);
            if ((node3.aggregateChildKindSet & 1024) == 0) {
                Sui.access$addLayoutNodeChildren(mutableVector, node3);
            } else {
                while (true) {
                    if (node3 == null) {
                        break;
                    }
                    if ((node3.kindSet & 1024) == 0) {
                        node3 = node3.child;
                    } else if (node3 instanceof FocusTargetModifierNode) {
                        FocusTargetModifierNode focusTargetModifierNode3 = (FocusTargetModifierNode) node3;
                        int i3 = i2 + 1;
                        if (objArrCopyOf.length < i3) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                        }
                        objArrCopyOf[i2] = focusTargetModifierNode3;
                        i2 = i3;
                    }
                }
            }
        }
        Arrays.sort(objArrCopyOf, 0, i2, FocusableChildrenComparator.INSTANCE);
        if (i == 1) {
            int i4 = new IntRange(0, i2 - 1).last;
            if (i4 >= 0) {
                boolean z = false;
                int i5 = 0;
                while (true) {
                    if (z) {
                        FocusTargetModifierNode focusTargetModifierNode4 = (FocusTargetModifierNode) objArrCopyOf[i5];
                        if (isEligibleForFocusSearch(focusTargetModifierNode4) && forwardFocusSearch(focusTargetModifierNode4, function1)) {
                            return true;
                        }
                    }
                    if (UnsignedKt.areEqual(objArrCopyOf[i5], focusTargetModifierNode2)) {
                        z = true;
                    }
                    if (i5 == i4) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            if (!(i == 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i6 = new IntRange(0, i2 - 1).last;
            if (i6 >= 0) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        FocusTargetModifierNode focusTargetModifierNode5 = (FocusTargetModifierNode) objArrCopyOf[i6];
                        if (isEligibleForFocusSearch(focusTargetModifierNode5) && backwardFocusSearch(focusTargetModifierNode5, function1)) {
                            return true;
                        }
                    }
                    if (UnsignedKt.areEqual(objArrCopyOf[i6], focusTargetModifierNode2)) {
                        z2 = true;
                    }
                    if (i6 == 0) {
                        break;
                    }
                    i6--;
                }
            }
        }
        if (!(i == 1) && focusTargetModifierNode.fetchFocusProperties$ui_release().canFocus) {
            Modifier.Node nodeNearestAncestor = Sui.nearestAncestor(focusTargetModifierNode, 1024);
            if (!(nodeNearestAncestor instanceof FocusTargetModifierNode)) {
                nodeNearestAncestor = null;
            }
            if (!(((FocusTargetModifierNode) nodeNearestAncestor) == null)) {
                return ((Boolean) function1.invoke(focusTargetModifierNode)).booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x001e, code lost:
    
        rikka.sui.Sui.access$addLayoutNodeChildren(r2, r6);
     */
    /* JADX INFO: renamed from: searchChildren-4C6V_qg$1, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m193searchChildren4C6V_qg$1(androidx.compose.ui.focus.FocusTargetModifierNode r6, androidx.compose.ui.focus.FocusTargetModifierNode r7, int r8, kotlin.jvm.functions.Function1 r9) {
        /*
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.focus.FocusTargetModifierNode[] r2 = new androidx.compose.ui.focus.FocusTargetModifierNode[r1]
            r0.<init>(r2)
            androidx.compose.ui.Modifier$Node r6 = r6.node
            boolean r2 = r6.isAttached
            if (r2 == 0) goto Lac
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r1 = new androidx.compose.ui.Modifier.Node[r1]
            r2.<init>(r1)
            androidx.compose.ui.Modifier$Node r1 = r6.child
            if (r1 != 0) goto L1b
            goto L34
        L1b:
            r2.add(r1)
        L1e:
            boolean r6 = r2.isNotEmpty()
            r1 = 1
            if (r6 == 0) goto L4d
            int r6 = r2.size
            int r6 = r6 - r1
            java.lang.Object r6 = r2.removeAt(r6)
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            int r1 = r6.aggregateChildKindSet
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 != 0) goto L38
        L34:
            rikka.sui.Sui.access$addLayoutNodeChildren(r2, r6)
            goto L1e
        L38:
            if (r6 == 0) goto L1e
            int r1 = r6.kindSet
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L4a
            boolean r1 = r6 instanceof androidx.compose.ui.focus.FocusTargetModifierNode
            if (r1 == 0) goto L1e
            androidx.compose.ui.focus.FocusTargetModifierNode r6 = (androidx.compose.ui.focus.FocusTargetModifierNode) r6
            r0.add(r6)
            goto L1e
        L4a:
            androidx.compose.ui.Modifier$Node r6 = r6.child
            goto L38
        L4d:
            boolean r6 = r0.isNotEmpty()
            r2 = 0
            if (r6 == 0) goto Lab
            androidx.compose.ui.geometry.Rect r6 = focusRect(r7)
            androidx.compose.ui.focus.FocusTargetModifierNode r6 = m187findBestCandidate4WY_MpI(r0, r6, r8)
            if (r6 != 0) goto L5f
            return r2
        L5f:
            androidx.compose.ui.focus.FocusPropertiesImpl r3 = r6.fetchFocusProperties$ui_release()
            boolean r3 = r3.canFocus
            if (r3 == 0) goto L72
            java.lang.Object r6 = r9.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            return r6
        L72:
            androidx.compose.ui.focus.FocusPropertiesImpl r3 = r6.fetchFocusProperties$ui_release()
            androidx.compose.ui.focus.FocusDirection r4 = new androidx.compose.ui.focus.FocusDirection
            r4.<init>(r8)
            androidx.compose.ui.focus.FocusProperties$exit$1 r3 = r3.enter
            java.lang.Object r3 = r3.invoke(r4)
            r4 = r3
            androidx.compose.ui.focus.FocusRequester r4 = (androidx.compose.ui.focus.FocusRequester) r4
            androidx.compose.ui.focus.FocusRequester r5 = androidx.compose.ui.focus.FocusRequester.Default
            boolean r4 = kotlin.UnsignedKt.areEqual(r4, r5)
            if (r4 != 0) goto L8d
            goto L8e
        L8d:
            r3 = 0
        L8e:
            androidx.compose.ui.focus.FocusRequester r3 = (androidx.compose.ui.focus.FocusRequester) r3
            if (r3 == 0) goto La0
            androidx.compose.ui.focus.FocusRequester r6 = androidx.compose.ui.focus.FocusRequester.Cancel
            boolean r6 = kotlin.UnsignedKt.areEqual(r3, r6)
            if (r6 == 0) goto L9b
            goto L9f
        L9b:
            boolean r2 = r3.findFocusTarget$ui_release(r9)
        L9f:
            return r2
        La0:
            boolean r2 = m190generateAndSearchChildren4C6V_qg$1(r6, r7, r8, r9)
            if (r2 == 0) goto La7
            return r1
        La7:
            r0.remove(r6)
            goto L4d
        Lab:
            return r2
        Lac:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusModifierKt.m193searchChildren4C6V_qg$1(androidx.compose.ui.focus.FocusTargetModifierNode, androidx.compose.ui.focus.FocusTargetModifierNode, int, kotlin.jvm.functions.Function1):boolean");
    }

    /* JADX INFO: renamed from: twoDimensionalFocusSearch--OM-vw8, reason: not valid java name */
    public static final Boolean m194twoDimensionalFocusSearchOMvw8(FocusTargetModifierNode focusTargetModifierNode, int i, MagnifierKt$magnifier$4.AnonymousClass3 anonymousClass3) {
        boolean zM188findChildCorrespondingToFocusEnterOMvw8;
        int iOrdinal = focusTargetModifierNode.focusStateImpl.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return focusTargetModifierNode.fetchFocusProperties$ui_release().canFocus ? (Boolean) anonymousClass3.invoke(focusTargetModifierNode) : Boolean.FALSE;
                    }
                    throw new StartupException();
                }
                zM188findChildCorrespondingToFocusEnterOMvw8 = m188findChildCorrespondingToFocusEnterOMvw8(focusTargetModifierNode, i, anonymousClass3);
            } else {
                FocusTargetModifierNode activeChild = getActiveChild(focusTargetModifierNode);
                if (activeChild == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = activeChild.focusStateImpl.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolM194twoDimensionalFocusSearchOMvw8 = m194twoDimensionalFocusSearchOMvw8(activeChild, i, anonymousClass3);
                        if (!UnsignedKt.areEqual(boolM194twoDimensionalFocusSearchOMvw8, Boolean.FALSE)) {
                            return boolM194twoDimensionalFocusSearchOMvw8;
                        }
                        Object objInvoke = activeChild.fetchFocusProperties$ui_release().exit.invoke(new FocusDirection(i));
                        if (UnsignedKt.areEqual((FocusRequester) objInvoke, FocusRequester.Default)) {
                            objInvoke = null;
                        }
                        FocusRequester focusRequester = (FocusRequester) objInvoke;
                        if (focusRequester != null) {
                            if (UnsignedKt.areEqual(focusRequester, FocusRequester.Cancel)) {
                                return null;
                            }
                            return Boolean.valueOf(focusRequester.findFocusTarget$ui_release(anonymousClass3));
                        }
                        if (!(activeChild.focusStateImpl == FocusStateImpl.ActiveParent)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        activeChild = findActiveFocusNode(activeChild);
                        if (activeChild == null) {
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new StartupException();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                }
                zM188findChildCorrespondingToFocusEnterOMvw8 = m190generateAndSearchChildren4C6V_qg$1(focusTargetModifierNode, activeChild, i, anonymousClass3);
            }
        } else {
            zM188findChildCorrespondingToFocusEnterOMvw8 = m188findChildCorrespondingToFocusEnterOMvw8(focusTargetModifierNode, i, anonymousClass3);
        }
        return Boolean.valueOf(zM188findChildCorrespondingToFocusEnterOMvw8);
    }
}
