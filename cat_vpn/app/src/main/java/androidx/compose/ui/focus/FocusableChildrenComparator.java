package androidx.compose.ui.focus;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class FocusableChildrenComparator implements Comparator {
    public static final FocusableChildrenComparator INSTANCE = new FocusableChildrenComparator();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        FocusTargetModifierNode focusTargetModifierNode = (FocusTargetModifierNode) obj;
        FocusTargetModifierNode focusTargetModifierNode2 = (FocusTargetModifierNode) obj2;
        if (focusTargetModifierNode == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (focusTargetModifierNode2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int i = 0;
        if (!FocusModifierKt.isEligibleForFocusSearch(focusTargetModifierNode) || !FocusModifierKt.isEligibleForFocusSearch(focusTargetModifierNode2)) {
            if (FocusModifierKt.isEligibleForFocusSearch(focusTargetModifierNode)) {
                return -1;
            }
            return FocusModifierKt.isEligibleForFocusSearch(focusTargetModifierNode2) ? 1 : 0;
        }
        NodeCoordinator nodeCoordinator = focusTargetModifierNode.coordinator;
        LayoutNode parent$ui_release = nodeCoordinator != null ? nodeCoordinator.layoutNode : null;
        if (parent$ui_release == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        NodeCoordinator nodeCoordinator2 = focusTargetModifierNode2.coordinator;
        LayoutNode parent$ui_release2 = nodeCoordinator2 != null ? nodeCoordinator2.layoutNode : null;
        if (parent$ui_release2 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        if (UnsignedKt.areEqual(parent$ui_release, parent$ui_release2)) {
            return 0;
        }
        Object[] objArrCopyOf = new LayoutNode[16];
        int i2 = 0;
        while (parent$ui_release != null) {
            int i3 = i2 + 1;
            if (objArrCopyOf.length < i3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
            }
            if (i2 != 0) {
                System.arraycopy(objArrCopyOf, 0, objArrCopyOf, 0 + 1, i2 + 0);
            }
            objArrCopyOf[0] = parent$ui_release;
            i2++;
            parent$ui_release = parent$ui_release.getParent$ui_release();
        }
        Object[] objArrCopyOf2 = new LayoutNode[16];
        int i4 = 0;
        while (parent$ui_release2 != null) {
            int i5 = i4 + 1;
            if (objArrCopyOf2.length < i5) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i5, objArrCopyOf2.length * 2));
            }
            if (i4 != 0) {
                System.arraycopy(objArrCopyOf2, 0, objArrCopyOf2, 0 + 1, i4 + 0);
            }
            objArrCopyOf2[0] = parent$ui_release2;
            i4++;
            parent$ui_release2 = parent$ui_release2.getParent$ui_release();
        }
        int iMin = Math.min(i2 - 1, i4 - 1);
        if (iMin >= 0) {
            while (UnsignedKt.areEqual(objArrCopyOf[i], objArrCopyOf2[i])) {
                if (i != iMin) {
                    i++;
                }
            }
            return UnsignedKt.compare(((LayoutNode) objArrCopyOf[i]).placeOrder, ((LayoutNode) objArrCopyOf2[i]).placeOrder);
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
    }
}
