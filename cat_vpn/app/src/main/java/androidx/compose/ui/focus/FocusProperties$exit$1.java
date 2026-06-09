package androidx.compose.ui.focus;

import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.ui.node.AlignmentLinesOwner;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class FocusProperties$exit$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final FocusProperties$exit$1 INSTANCE$1 = new FocusProperties$exit$1(1);
    public static final FocusProperties$exit$1 INSTANCE$2 = new FocusProperties$exit$1(2);
    public static final FocusProperties$exit$1 INSTANCE$3 = new FocusProperties$exit$1(3);
    public static final FocusProperties$exit$1 INSTANCE$4 = new FocusProperties$exit$1(4);
    public static final FocusProperties$exit$1 INSTANCE$5 = new FocusProperties$exit$1(5);
    public static final FocusProperties$exit$1 INSTANCE$6 = new FocusProperties$exit$1(6);
    public static final FocusProperties$exit$1 INSTANCE$7 = new FocusProperties$exit$1(7);
    public static final FocusProperties$exit$1 INSTANCE$8 = new FocusProperties$exit$1(8);
    public static final FocusProperties$exit$1 INSTANCE$9 = new FocusProperties$exit$1(10);
    public static final FocusProperties$exit$1 INSTANCE$10 = new FocusProperties$exit$1(11);
    public static final FocusProperties$exit$1 INSTANCE$11 = new FocusProperties$exit$1(12);
    public static final FocusProperties$exit$1 INSTANCE$12 = new FocusProperties$exit$1(13);
    public static final FocusProperties$exit$1 INSTANCE$13 = new FocusProperties$exit$1(14);
    public static final FocusProperties$exit$1 INSTANCE$14 = new FocusProperties$exit$1(15);
    public static final FocusProperties$exit$1 INSTANCE$16 = new FocusProperties$exit$1(17);
    public static final FocusProperties$exit$1 INSTANCE$17 = new FocusProperties$exit$1(18);
    public static final FocusProperties$exit$1 INSTANCE$18 = new FocusProperties$exit$1(19);
    public static final FocusProperties$exit$1 INSTANCE$19 = new FocusProperties$exit$1(20);
    public static final FocusProperties$exit$1 INSTANCE$20 = new FocusProperties$exit$1(21);
    public static final FocusProperties$exit$1 INSTANCE$21 = new FocusProperties$exit$1(22);
    public static final FocusProperties$exit$1 INSTANCE$22 = new FocusProperties$exit$1(23);
    public static final FocusProperties$exit$1 INSTANCE$23 = new FocusProperties$exit$1(24);
    public static final FocusProperties$exit$1 INSTANCE$24 = new FocusProperties$exit$1(25);
    public static final FocusProperties$exit$1 INSTANCE$25 = new FocusProperties$exit$1(26);
    public static final FocusProperties$exit$1 INSTANCE$26 = new FocusProperties$exit$1(27);
    public static final FocusProperties$exit$1 INSTANCE$27 = new FocusProperties$exit$1(28);
    public static final FocusProperties$exit$1 INSTANCE$28 = new FocusProperties$exit$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FocusProperties$exit$1(int i) {
        super(1);
        this.$r8$classId = i;
    }

    public final DeleteSurroundingTextCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection) {
        switch (this.$r8$classId) {
            case 1:
                Integer lineStartByOffset = textFieldPreparedSelection.getLineStartByOffset();
                if (lineStartByOffset == null) {
                    return null;
                }
                return new DeleteSurroundingTextCommand(TextRange.m427getEndimpl(textFieldPreparedSelection.selection) - lineStartByOffset.intValue(), 0);
            default:
                Integer lineEndByOffset = textFieldPreparedSelection.getLineEndByOffset();
                if (lineEndByOffset != null) {
                    return new DeleteSurroundingTextCommand(0, lineEndByOffset.intValue() - TextRange.m427getEndimpl(textFieldPreparedSelection.selection));
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
    public final FocusRequester m196invoke3ESFkO8() {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 16:
                break;
            case 17:
                break;
        }
        return FocusRequester.Default;
    }

    public final Boolean invoke(FocusTargetModifierNode focusTargetModifierNode) {
        switch (this.$r8$classId) {
            case 15:
                break;
            case 19:
                break;
        }
        return Boolean.valueOf(FocusModifierKt.requestFocus(focusTargetModifierNode));
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusProperties$exit$1.invoke(java.lang.Object):java.lang.Object");
    }

    public final void invoke(AlignmentLinesOwner alignmentLinesOwner) {
        switch (this.$r8$classId) {
            case 26:
                alignmentLinesOwner.getAlignmentLines().usedDuringParentLayout = false;
                break;
            case 27:
                alignmentLinesOwner.getAlignmentLines().previousUsedDuringParentLayout = alignmentLinesOwner.getAlignmentLines().usedDuringParentLayout;
                break;
            default:
                alignmentLinesOwner.getAlignmentLines().usedDuringParentMeasurement = false;
                break;
        }
    }
}
