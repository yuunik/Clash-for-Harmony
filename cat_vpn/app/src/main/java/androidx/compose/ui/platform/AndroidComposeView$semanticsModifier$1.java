package androidx.compose.ui.platform;

import androidx.compose.ui.focus.FocusModifierKt;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.AlignmentLinesOwner;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeOwnerScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$semanticsModifier$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$1 = new AndroidComposeView$semanticsModifier$1(1);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$2 = new AndroidComposeView$semanticsModifier$1(2);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$3 = new AndroidComposeView$semanticsModifier$1(3);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$4 = new AndroidComposeView$semanticsModifier$1(4);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$5 = new AndroidComposeView$semanticsModifier$1(5);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$6 = new AndroidComposeView$semanticsModifier$1(6);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$7 = new AndroidComposeView$semanticsModifier$1(7);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$8 = new AndroidComposeView$semanticsModifier$1(8);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$9 = new AndroidComposeView$semanticsModifier$1(9);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$10 = new AndroidComposeView$semanticsModifier$1(10);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$11 = new AndroidComposeView$semanticsModifier$1(11);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$12 = new AndroidComposeView$semanticsModifier$1(12);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$13 = new AndroidComposeView$semanticsModifier$1(13);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$14 = new AndroidComposeView$semanticsModifier$1(14);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$15 = new AndroidComposeView$semanticsModifier$1(15);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE = new AndroidComposeView$semanticsModifier$1(0);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$16 = new AndroidComposeView$semanticsModifier$1(16);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$17 = new AndroidComposeView$semanticsModifier$1(17);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$18 = new AndroidComposeView$semanticsModifier$1(18);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$19 = new AndroidComposeView$semanticsModifier$1(19);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$20 = new AndroidComposeView$semanticsModifier$1(20);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$21 = new AndroidComposeView$semanticsModifier$1(21);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$22 = new AndroidComposeView$semanticsModifier$1(22);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$23 = new AndroidComposeView$semanticsModifier$1(23);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$24 = new AndroidComposeView$semanticsModifier$1(24);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$25 = new AndroidComposeView$semanticsModifier$1(25);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$26 = new AndroidComposeView$semanticsModifier$1(26);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$27 = new AndroidComposeView$semanticsModifier$1(27);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$28 = new AndroidComposeView$semanticsModifier$1(28);
    public static final AndroidComposeView$semanticsModifier$1 INSTANCE$29 = new AndroidComposeView$semanticsModifier$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidComposeView$semanticsModifier$1(int i) {
        super(1);
        this.$r8$classId = i;
    }

    public final Boolean invoke(LayoutNode layoutNode) {
        SemanticsConfiguration semanticsConfigurationCollapsedSemanticsConfiguration;
        SemanticsConfiguration semanticsConfigurationCollapsedSemanticsConfiguration2;
        switch (this.$r8$classId) {
            case 16:
                SemanticsModifierNode outerSemantics = Utf8.getOuterSemantics(layoutNode);
                return Boolean.valueOf((outerSemantics == null || (semanticsConfigurationCollapsedSemanticsConfiguration = Sui.collapsedSemanticsConfiguration(outerSemantics)) == null || !semanticsConfigurationCollapsedSemanticsConfiguration.isMergingSemanticsOfDescendants) ? false : true);
            case 25:
                SemanticsModifierNode outerSemantics2 = Utf8.getOuterSemantics(layoutNode);
                return Boolean.valueOf((outerSemantics2 == null || (semanticsConfigurationCollapsedSemanticsConfiguration2 = Sui.collapsedSemanticsConfiguration(outerSemantics2)) == null || !semanticsConfigurationCollapsedSemanticsConfiguration2.isMergingSemanticsOfDescendants) ? false : true);
            case 26:
                return Boolean.valueOf(Utf8.getOuterSemantics(layoutNode) != null);
            default:
                SemanticsModifierNode outerSemantics3 = Utf8.getOuterSemantics(layoutNode);
                SemanticsConfiguration semanticsConfigurationCollapsedSemanticsConfiguration3 = outerSemantics3 != null ? Sui.collapsedSemanticsConfiguration(outerSemantics3) : null;
                return Boolean.valueOf((semanticsConfigurationCollapsedSemanticsConfiguration3 != null && semanticsConfigurationCollapsedSemanticsConfiguration3.isMergingSemanticsOfDescendants) && semanticsConfigurationCollapsedSemanticsConfiguration3.contains(SemanticsActions.SetText));
        }
    }

    public final Float invoke(SemanticsNode semanticsNode) {
        switch (this.$r8$classId) {
            case 17:
                return Float.valueOf(semanticsNode.getBoundsInWindow().right);
            case 18:
                return Float.valueOf(semanticsNode.getBoundsInWindow().top);
            case 19:
                return Float.valueOf(semanticsNode.getBoundsInWindow().bottom);
            case 20:
                return Float.valueOf(semanticsNode.getBoundsInWindow().left);
            case 21:
                return Float.valueOf(semanticsNode.getBoundsInWindow().left);
            case 22:
                return Float.valueOf(semanticsNode.getBoundsInWindow().top);
            case 23:
                return Float.valueOf(semanticsNode.getBoundsInWindow().bottom);
            default:
                return Float.valueOf(semanticsNode.getBoundsInWindow().right);
        }
    }

    public final Float invoke(Pair pair) {
        switch (this.$r8$classId) {
            case 27:
                return Float.valueOf(((Rect) pair.first).top);
            default:
                return Float.valueOf(((Rect) pair.first).bottom);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                invoke((AlignmentLinesOwner) obj);
                break;
            case 2:
                invoke((AlignmentLinesOwner) obj);
                break;
            case 3:
                invoke((AlignmentLinesOwner) obj);
                break;
            case 4:
                ModifierNodeOwnerScope modifierNodeOwnerScope = (ModifierNodeOwnerScope) obj;
                if (modifierNodeOwnerScope.isValidOwnerScope()) {
                    FocusTargetModifierNode focusTargetModifierNode = (FocusTargetModifierNode) modifierNodeOwnerScope.observerNode;
                    FocusStateImpl focusStateImpl = focusTargetModifierNode.focusStateImpl;
                    focusTargetModifierNode.invalidateFocus$ui_release();
                    if (!UnsignedKt.areEqual(focusStateImpl, focusTargetModifierNode.focusStateImpl)) {
                        FocusModifierKt.refreshFocusEventNodes(focusTargetModifierNode);
                    }
                }
                break;
            case 5:
                invoke((NodeCoordinator) obj);
                break;
            case 6:
                invoke((NodeCoordinator) obj);
                break;
            case 8:
                m390invoke((LayoutNode) obj);
                break;
            case 9:
                m390invoke((LayoutNode) obj);
                break;
            case 10:
                m390invoke((LayoutNode) obj);
                break;
            case 11:
                m390invoke((LayoutNode) obj);
                break;
            case 12:
                m390invoke((LayoutNode) obj);
                break;
            case 13:
                m390invoke((LayoutNode) obj);
                break;
            case 14:
                break;
            case 15:
                break;
        }
        return invoke((Pair) obj);
    }

    public final void invoke(AlignmentLinesOwner alignmentLinesOwner) {
        switch (this.$r8$classId) {
            case 1:
                alignmentLinesOwner.getAlignmentLines().getClass();
                break;
            case 2:
                alignmentLinesOwner.getAlignmentLines().previousUsedDuringParentLayout = alignmentLinesOwner.getAlignmentLines().usedDuringParentLayout;
                break;
            default:
                alignmentLinesOwner.getAlignmentLines().usedDuringParentMeasurement = false;
                break;
        }
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m390invoke(LayoutNode layoutNode) {
        switch (this.$r8$classId) {
            case 8:
                if (layoutNode.isAttached()) {
                    layoutNode.requestRelayout$ui_release(false);
                }
                break;
            case 9:
                if (layoutNode.isAttached()) {
                    layoutNode.requestRelayout$ui_release(false);
                }
                break;
            case 10:
                if (layoutNode.isAttached()) {
                    layoutNode.requestLookaheadRelayout$ui_release(false);
                }
                break;
            case 11:
                if (layoutNode.isAttached()) {
                    layoutNode.requestLookaheadRelayout$ui_release(false);
                }
                break;
            case 12:
                if (layoutNode.isAttached()) {
                    layoutNode.requestLookaheadRemeasure$ui_release(false);
                }
                break;
            default:
                if (layoutNode.isAttached()) {
                    layoutNode.requestRemeasure$ui_release(false);
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(androidx.compose.ui.node.NodeCoordinator r8) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1.invoke(androidx.compose.ui.node.NodeCoordinator):void");
    }
}
