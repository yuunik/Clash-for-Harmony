package androidx.compose.ui.focus;

import androidx.compose.ui.layout.BeyondBoundsLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class OneDimensionalFocusSearchKt$generateAndSearchChildren$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $direction;
    public final /* synthetic */ FocusTargetModifierNode $focusedItem;
    public final /* synthetic */ Function1 $onFound;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FocusTargetModifierNode $this_generateAndSearchChildren;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OneDimensionalFocusSearchKt$generateAndSearchChildren$1(FocusTargetModifierNode focusTargetModifierNode, FocusTargetModifierNode focusTargetModifierNode2, int i, Function1 function1, int i2) {
        super(1);
        this.$r8$classId = i2;
        this.$this_generateAndSearchChildren = focusTargetModifierNode;
        this.$focusedItem = focusTargetModifierNode2;
        this.$direction = i;
        this.$onFound = function1;
    }

    public final Boolean invoke(BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope) {
        int i = this.$r8$classId;
        Function1 function1 = this.$onFound;
        int i2 = this.$direction;
        FocusTargetModifierNode focusTargetModifierNode = this.$focusedItem;
        FocusTargetModifierNode focusTargetModifierNode2 = this.$this_generateAndSearchChildren;
        switch (i) {
            case 0:
                Boolean boolValueOf = Boolean.valueOf(FocusModifierKt.m192searchChildren4C6V_qg(focusTargetModifierNode2, focusTargetModifierNode, i2, function1));
                if (boolValueOf.booleanValue() || !beyondBoundsScope.getHasMoreContent()) {
                    return boolValueOf;
                }
                return null;
            default:
                Boolean boolValueOf2 = Boolean.valueOf(FocusModifierKt.m193searchChildren4C6V_qg$1(focusTargetModifierNode2, focusTargetModifierNode, i2, function1));
                if (boolValueOf2.booleanValue() || !beyondBoundsScope.getHasMoreContent()) {
                    return boolValueOf2;
                }
                return null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$r8$classId) {
        }
        return invoke((BeyondBoundsLayout.BeyondBoundsScope) obj);
    }
}
