package com.github.kr328.clash.app.window.insets;

import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.Alignment;
import com.github.kr328.clash.app.api.LocalKt;
import com.github.kr328.clash.app.text.TextKt$LocalI18n$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class InsetsKt {
    public static final DynamicProvidableCompositionLocal LocalLayoutInsets = _UtilKt.compositionLocalOf$default(TextKt$LocalI18n$1.INSTANCE$5);

    public static final void UseInsets(LayoutInsets layoutInsets, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1751783861);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(layoutInsets) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        int i3 = 0;
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            _UtilKt.CompositionLocalProvider(new ProvidedValue[]{LocalLayoutInsets.provides(layoutInsets)}, function2, composerImpl, (i2 & 112) | 8);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AnonymousClass1(layoutInsets, function2, i, i3);
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.window.insets.InsetsKt$UseInsets$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ Function2 $content;
        public final /* synthetic */ LayoutInsets $insets;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(LayoutInsets layoutInsets, Function2 function2, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$insets = layoutInsets;
            this.$content = function2;
            this.$$changed = i;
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
            Function2 function2 = this.$content;
            LayoutInsets layoutInsets = this.$insets;
            int i3 = this.$$changed;
            switch (i2) {
                case 0:
                    InsetsKt.UseInsets(layoutInsets, function2, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    InsetsKt.UseInsets(layoutInsets, Okio.composableLambda(composer, 361495000, new LocalKt.AnonymousClass2(function2, i3, 28)), composer, 48);
                    break;
            }
        }
    }

    public static final void UseInsets(Function1 function1, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1680612644);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalLayoutInsets;
            LayoutInsets layoutInsets = (LayoutInsets) composerImpl.consume(dynamicProvidableCompositionLocal);
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged = composerImpl.changed(layoutInsets);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = (LayoutInsets) function1.invoke(layoutInsets);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            _UtilKt.CompositionLocalProvider(new ProvidedValue[]{dynamicProvidableCompositionLocal.provides((LayoutInsets) objNextSlot)}, Okio.composableLambda(composerImpl, 2084536420, new LocalKt.AnonymousClass2(function2, i2, 20)), composerImpl, 56);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(i, 26, function2, function1);
    }
}
