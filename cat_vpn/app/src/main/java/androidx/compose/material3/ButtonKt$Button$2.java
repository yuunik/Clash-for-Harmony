package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.AndroidCursorHandle_androidKt;
import androidx.compose.foundation.text.selection.HandleReferencePoint;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ButtonKt$Button$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ long $contentColor;
    public final /* synthetic */ Object $contentPadding;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonKt$Button$2(long j, int i, SnackbarHostState.SnackbarDataImpl snackbarDataImpl, String str) {
        super(2);
        this.$r8$classId = 3;
        this.$contentColor = j;
        this.$$dirty = i;
        this.$contentPadding = snackbarDataImpl;
        this.$content = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 2:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ButtonKt$Button$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ int $$dirty;
        public final /* synthetic */ Function3 $content;
        public final /* synthetic */ PaddingValuesImpl $contentPadding;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(PaddingValuesImpl paddingValuesImpl, Function3 function3, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$contentPadding = paddingValuesImpl;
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
            int i3 = 1;
            PaddingValuesImpl paddingValuesImpl = this.$contentPadding;
            int i4 = this.$$dirty;
            Function3 function3 = this.$content;
            switch (i2) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                            return;
                        }
                    }
                    TextKt.ProvideTextStyle(((Typography) ((ComposerImpl) composer).consume(TypographyKt.LocalTypography)).labelLarge, Okio.composableLambda(composer, -2136309793, new AnonymousClass1(paddingValuesImpl, function3, i4, i3)), composer, 48);
                    return;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                            return;
                        }
                    }
                    Modifier modifierPadding = Sui.padding(SizeKt.m55defaultMinSizeVpY3zN4(Modifier.Companion.$$INSTANCE, ButtonDefaults.MinWidth, ButtonDefaults.MinHeight), paddingValuesImpl);
                    Arrangement$Center$1 arrangement$Center$1 = Arrangement.Center;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    int i5 = ((i4 >> 18) & 7168) | 432;
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    composerImpl3.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$Center$1, vertical, composer);
                    composerImpl3.startReplaceableGroup(-1323940314);
                    Density density = (Density) composerImpl3.consume(CompositionLocalsKt.LocalDensity);
                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl3.consume(CompositionLocalsKt.LocalLayoutDirection);
                    ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl3.consume(CompositionLocalsKt.LocalViewConfiguration);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierPadding);
                    int i6 = ((((i5 << 3) & 112) << 9) & 7168) | 6;
                    if (composerImpl3.applier instanceof Applier) {
                        composerImpl3.startReusableNode();
                        if (composerImpl3.inserting) {
                            composerImpl3.createNode(shapesKt$LocalShapes$1);
                        } else {
                            composerImpl3.useNode();
                        }
                        composerImpl3.reusing = false;
                        _UtilKt.m659setimpl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        _UtilKt.m659setimpl(composer, density, ComposeUiNode.Companion.SetDensity);
                        _UtilKt.m659setimpl(composer, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                        _UtilKt.m659setimpl(composer, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
                        composerImpl3.enableReusing();
                        composableLambdaImplMaterializerOf.invoke(new SkippableUpdater(composer), composer, Integer.valueOf((i6 >> 3) & 112));
                        composerImpl3.startReplaceableGroup(2058660585);
                        composerImpl3.startReplaceableGroup(-678309503);
                        if (((i6 >> 9) & 14 & 11) == 2 && composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        } else {
                            function3.invoke(RowScopeInstance.INSTANCE, composer, Integer.valueOf(((i5 >> 6) & 112) | 6));
                        }
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, false, false, true, false);
                        composerImpl3.end(false);
                        return;
                    }
                    _UtilKt.invalidApplier();
                    throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ButtonKt$Button$2(long j, Object obj, Function function, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$contentColor = j;
        this.$contentPadding = obj;
        this.$content = function;
        this.$$dirty = i;
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(Composer composer, int i) {
        long j = this.$contentColor;
        int i2 = this.$r8$classId;
        int i3 = 0;
        int i4 = this.$$dirty;
        Object obj = this.$content;
        Object obj2 = this.$contentPadding;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                _UtilKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.LocalContentColor.provides(new Color(j))}, Okio.composableLambda(composer, 1582292974, new AnonymousClass1((PaddingValuesImpl) obj2, (Function3) obj, i4, i3)), composer, 56);
                break;
            case 1:
                AndroidCursorHandle_androidKt.m80CursorHandleULxng0E(this.$contentColor, (Modifier) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 2:
                ResultKt.m549HandlePopupULxng0E(this.$contentColor, (HandleReferencePoint) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                ButtonColors buttonColorsM104textButtonColorsro_MJ88 = ButtonDefaults.m104textButtonColorsro_MJ88(j, composer, 13);
                SnackbarHostState.SnackbarDataImpl snackbarDataImpl = (SnackbarHostState.SnackbarDataImpl) obj2;
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                composerImpl3.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl3.changed(snackbarDataImpl);
                Object objNextSlot = composerImpl3.nextSlot();
                if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = new SnackbarKt$Snackbar$actionComposable$1$1$1(snackbarDataImpl, 0);
                    composerImpl3.updateValue(objNextSlot);
                }
                composerImpl3.end(false);
                final String str = (String) obj;
                ActualKt.TextButton((Function0) objNextSlot, null, false, null, buttonColorsM104textButtonColorsro_MJ88, null, null, null, null, Okio.composableLambda(composer, 521110564, new Function3() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
                    @Override // kotlin.jvm.functions.Function3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r25, java.lang.Object r26, java.lang.Object r27) {
                        /*
                            r24 = this;
                            r0 = r25
                            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
                            r20 = r26
                            androidx.compose.runtime.Composer r20 = (androidx.compose.runtime.Composer) r20
                            r0 = r27
                            java.lang.Number r0 = (java.lang.Number) r0
                            int r0 = r0.intValue()
                            r0 = r0 & 81
                            r1 = 16
                            if (r0 != r1) goto L25
                            r0 = r20
                            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
                            boolean r1 = r0.getSkipping()
                            if (r1 != 0) goto L21
                            goto L25
                        L21:
                            r0.skipToGroupEnd()
                            goto L4d
                        L25:
                            androidx.compose.runtime.OpaqueKey r0 = okio.Utf8.invocation
                            r15 = r24
                            java.lang.String r0 = r1
                            r1 = 0
                            r2 = 0
                            r4 = 0
                            r6 = 0
                            r7 = 0
                            r8 = 0
                            r9 = 0
                            r11 = 0
                            r12 = 0
                            r13 = 0
                            r16 = 0
                            r15 = r16
                            r17 = 0
                            r18 = 0
                            r19 = 0
                            r21 = 0
                            r22 = 0
                            r23 = 65534(0xfffe, float:9.1833E-41)
                            androidx.compose.material3.TextKt.m161TextfLXpl1I(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                        L4d:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$2.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                }), composer, 805306368, 494);
                break;
        }
    }
}
