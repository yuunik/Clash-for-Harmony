package com.github.kr328.clash.app.component;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutKt$PopupLayout$1$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Function3 $content;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LayoutKt$PopupLayout$1$2(Function3 function3, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$content = function3;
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

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        Function3 function3 = this.$content;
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
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(733328855);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl2);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
                if (composerImpl2.applier instanceof Applier) {
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    composerImpl2.reusing = false;
                    _UtilKt.m659setimpl(composerImpl2, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl2, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl2, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl2), composerImpl2, 2058660585);
                    function3.invoke(BoxScopeInstance.INSTANCE, composerImpl2, Integer.valueOf(((i3 >> 9) & 112) | 6));
                    composerImpl2.end(false);
                    composerImpl2.end(true);
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            default:
                ResultKt.LazySaveableStateHolderProvider(function3, composer, _UtilKt.updateChangedFlags(i3 | 1));
                return;
        }
    }
}
