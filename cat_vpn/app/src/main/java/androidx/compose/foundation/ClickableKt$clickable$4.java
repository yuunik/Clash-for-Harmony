package androidx.compose.foundation;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$recordInsert$2;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.OnKeyEventElement;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.InspectableModifier;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ClickableKt$clickable$4 extends Lambda implements Function3 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Indication $indication;
    public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
    public final /* synthetic */ Function0 $onClick;
    public final /* synthetic */ String $onClickLabel;
    public final /* synthetic */ Role $role;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$clickable$4(Function0 function0, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Indication indication, String str, Role role) {
        super(3);
        this.$onClick = function0;
        this.$enabled = z;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$indication = indication;
        this.$onClickLabel = str;
        this.$role = role;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Map map;
        Boolean bool;
        boolean z;
        ((Number) obj3).intValue();
        ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj2);
        composerImpl.startReplaceableGroup(92076020);
        MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(this.$onClick, composerImpl);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objNextSlot == artificialStackFrames) {
            objNextSlot = _UtilKt.mutableStateOf$default(null);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new LinkedHashMap();
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        Map map2 = (Map) objNextSlot2;
        composerImpl.startReplaceableGroup(1841981561);
        MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
        boolean z2 = this.$enabled;
        if (z2) {
            ActualKt.PressedInteractionSourceDisposableEffect(mutableInteractionSourceImpl, mutableState, map2, composerImpl, 560);
        }
        composerImpl.end(false);
        int i = Clickable_androidKt.$r8$clinit;
        composerImpl.startReplaceableGroup(-1990508712);
        LayoutNode$_foldedChildren$1 layoutNode$_foldedChildren$1 = new LayoutNode$_foldedChildren$1(2, (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView));
        composerImpl.end(false);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot3 = composerImpl.nextSlot();
        if (objNextSlot3 == artificialStackFrames) {
            objNextSlot3 = _UtilKt.mutableStateOf$default(Boolean.TRUE);
            composerImpl.updateValue(objNextSlot3);
        }
        composerImpl.end(false);
        final MutableState mutableState2 = (MutableState) objNextSlot3;
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(mutableState2) | composerImpl.changed(layoutNode$_foldedChildren$1);
        Object objNextSlot4 = composerImpl.nextSlot();
        if (zChanged || objNextSlot4 == artificialStackFrames) {
            objNextSlot4 = new NodeCoordinator.AnonymousClass1(mutableState2, 1, layoutNode$_foldedChildren$1);
            composerImpl.updateValue(objNextSlot4);
        }
        composerImpl.end(false);
        MutableState mutableStateRememberUpdatedState2 = _UtilKt.rememberUpdatedState(objNextSlot4, composerImpl);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot5 = composerImpl.nextSlot();
        if (objNextSlot5 == artificialStackFrames) {
            objNextSlot5 = _UtilKt.mutableStateOf$default(new Offset(Offset.Zero));
            composerImpl.updateValue(objNextSlot5);
        }
        composerImpl.end(false);
        MutableState mutableState3 = (MutableState) objNextSlot5;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Boolean boolValueOf = Boolean.valueOf(z2);
        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = this.$interactionSource;
        Object[] objArr = {mutableState3, Boolean.valueOf(z2), mutableInteractionSourceImpl2, mutableState, mutableStateRememberUpdatedState2, mutableStateRememberUpdatedState};
        boolean z3 = this.$enabled;
        composerImpl.startReplaceableGroup(-568225417);
        boolean zChanged2 = false;
        for (int i2 = 0; i2 < 6; i2++) {
            zChanged2 |= composerImpl.changed(objArr[i2]);
        }
        Object objNextSlot6 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot6 == artificialStackFrames) {
            map = map2;
            bool = boolValueOf;
            ClickableKt$clickable$4$gesture$1$1 clickableKt$clickable$4$gesture$1$1 = new ClickableKt$clickable$4$gesture$1$1(mutableState3, z3, mutableInteractionSourceImpl2, mutableState, mutableStateRememberUpdatedState2, mutableStateRememberUpdatedState, null);
            composerImpl.updateValue(clickableKt$clickable$4$gesture$1$1);
            objNextSlot6 = clickableKt$clickable$4$gesture$1$1;
            z = false;
        } else {
            map = map2;
            z = false;
            bool = boolValueOf;
        }
        composerImpl.end(z);
        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
        SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$3;
        Modifier modifierComposed = _UtilKt.composed(companion, saversKt$ColorSaver$2, new ComposerImpl$recordInsert$2(mutableInteractionSourceImpl, bool, (Function2) objNextSlot6, 1));
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot7 = composerImpl.nextSlot();
        if (objNextSlot7 == artificialStackFrames) {
            objNextSlot7 = new ModifierLocalConsumer() { // from class: androidx.compose.foundation.ClickableKt$clickable$4$1$1
                @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
                public final void onModifierLocalsUpdated(ModifierLocalReadScope modifierLocalReadScope) {
                    mutableState2.setValue(modifierLocalReadScope.getCurrent(ScrollableKt.ModifierLocalScrollableContainer));
                }
            };
            composerImpl.updateValue(objNextSlot7);
        }
        composerImpl.end(false);
        Modifier modifier = (Modifier) objNextSlot7;
        MutableInteractionSourceImpl mutableInteractionSourceImpl3 = this.$interactionSource;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, 773894976, -492369756);
        if (objM0m == artificialStackFrames) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
            composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
            objM0m = compositionScopedCoroutineScopeCanceller;
        }
        composerImpl.end(false);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objM0m).coroutineScope;
        composerImpl.end(false);
        boolean z4 = this.$enabled;
        Function0 function0 = this.$onClick;
        Modifier modifierComposed2 = _UtilKt.composed(IndicationKt.indication(ResultKt.semantics(modifier, true, new LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1(this.$role, this.$onClickLabel, z4, function0)).then(new OnKeyEventElement(new LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1(z4, map, mutableState3, coroutineScope, function0, mutableInteractionSourceImpl3))), mutableInteractionSourceImpl3, this.$indication), saversKt$ColorSaver$2, new FocusableKt$focusable$2(mutableInteractionSourceImpl3, z4, 2));
        InspectableModifier inspectableModifier = FocusableKt.focusGroupInspectorInfo;
        Modifier modifierThen = _UtilKt.composed(modifierComposed2, saversKt$ColorSaver$2, new FocusableKt$focusable$2(mutableInteractionSourceImpl3, z4)).then(modifierComposed);
        composerImpl.end(false);
        return modifierThen;
    }
}
