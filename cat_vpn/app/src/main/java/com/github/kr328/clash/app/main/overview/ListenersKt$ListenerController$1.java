package com.github.kr328.clash.app.main.overview;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Listeners$Type;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ListenersKt$ListenerController$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Listeners$Listener $listener;
    public final /* synthetic */ ViewModel $model;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Function1 $status;
    public final /* synthetic */ String $title;
    public final /* synthetic */ Listeners$Type $type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenersKt$ListenerController$1(ViewModel viewModel, Listeners$Type listeners$Type, Listeners$Listener listeners$Listener, String str, Function1 function1, int i) {
        super(2);
        this.$model = viewModel;
        this.$type = listeners$Type;
        this.$listener = listeners$Listener;
        this.$title = str;
        this.$status = function1;
        this.$$dirty = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenersKt$ListenerController$1(String str, int i, Listeners$Listener listeners$Listener, ViewModel viewModel, Listeners$Type listeners$Type, Function1 function1) {
        super(2);
        this.$title = str;
        this.$$dirty = i;
        this.$listener = listeners$Listener;
        this.$model = viewModel;
        this.$type = listeners$Type;
        this.$status = function1;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$dirty;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                String str = this.$title;
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-483455358);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2);
                composerImpl2.startReplaceableGroup(-1323940314);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                Density density = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
                boolean z = composerImpl2.applier instanceof Applier;
                if (!z) {
                    _UtilKt.invalidApplier();
                    throw null;
                }
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(shapesKt$LocalShapes$1);
                } else {
                    composerImpl2.useNode();
                }
                composerImpl2.reusing = false;
                CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
                _UtilKt.m659setimpl(composerImpl2, measurePolicyColumnMeasurePolicy, anonymousClass1);
                CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
                _UtilKt.m659setimpl(composerImpl2, density, anonymousClass12);
                CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
                _UtilKt.m659setimpl(composerImpl2, layoutDirection, anonymousClass13);
                CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
                FillModifier fillModifier = SizeKt.FillWholeMaxWidth;
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                composerImpl2.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl2);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density2 = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(fillModifier);
                if (!z) {
                    _UtilKt.invalidApplier();
                    throw null;
                }
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(shapesKt$LocalShapes$1);
                } else {
                    composerImpl2.useNode();
                }
                composerImpl2.reusing = false;
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, measurePolicyRowMeasurePolicy, anonymousClass1, composerImpl2, density2, anonymousClass12, composerImpl2, layoutDirection2, anonymousClass13, composerImpl2, viewConfiguration2, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyLarge, composerImpl2, (i3 >> 9) & 14, 0, 32766);
                Sui.Spacer(RowScope.weight$default(rowScopeInstance, SizeKt.m60width3ABfNKs(companion, 5)), composerImpl2, 0);
                SwitchKt.Switch(this.$listener.enabled, new MainActivity.AnonymousClass2.AnonymousClass1(this.$model, 6, this.$type), null, null, !r7.operatingListeners.contains(r9), null, null, composerImpl2, 0, 108);
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, true, false, false);
                Modifier modifierAnimateContentSize$default = ResultKt.animateContentSize$default(companion, null, 3);
                composerImpl2.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl2);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density3 = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection3 = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf3 = LayoutKt.materializerOf(modifierAnimateContentSize$default);
                if (z) {
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    composerImpl2.reusing = false;
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf3, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl2, density3, anonymousClass12, composerImpl2, layoutDirection3, anonymousClass13, composerImpl2, viewConfiguration3, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
                    ResultKt.access$ListenerStatus(this.$status, composerImpl2, (i3 >> 12) & 14);
                    composerImpl2.end(false);
                    composerImpl2.end(true);
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            default:
                ResultKt.ListenerController(this.$model, this.$type, this.$listener, this.$title, this.$status, composer, _UtilKt.updateChangedFlags(i3 | 1));
                return;
        }
    }
}
