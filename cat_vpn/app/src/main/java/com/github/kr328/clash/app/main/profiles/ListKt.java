package com.github.kr328.clash.app.main.profiles;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.profiles.editor.BasicState;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import java.util.List;
import java.util.UUID;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListKt {
    public static final float ProfileMinWidth;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.profiles.ListKt$Profiles$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function3 {
        public final /* synthetic */ int $$dirty;
        public final /* synthetic */ Object $activeId;
        public final /* synthetic */ Function1 $onClick;
        public final /* synthetic */ Object $onMenuClick;
        public final /* synthetic */ Object $onNewClick;
        public final /* synthetic */ List $profiles;
        public final /* synthetic */ int $r8$classId = 1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BasicState basicState, int i, Function1 function1, Profiles.Profile.Attributes attributes, AutoUpdateExpr autoUpdateExpr, List list) {
            super(3);
            this.$onNewClick = basicState;
            this.$$dirty = i;
            this.$onClick = function1;
            this.$onMenuClick = attributes;
            this.$activeId = autoUpdateExpr;
            this.$profiles = list;
        }

        public static final void invoke$lambda$18$lambda$17$Button(Function0 function0, ImageVector imageVector, String str, String str2, Composer composer) {
            ComposerImpl composerImpl = (ComposerImpl) composer;
            composerImpl.startReplaceableGroup(-236379756);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f = 20;
            Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(ActualKt.m167borderxT4_qwU(ActualKt.m169clickableXHw0xAI$default(ClipKt.clip(companion, _UtilKt.getShapes(composerImpl).small), false, null, function0, 7), 1, _UtilKt.getColorScheme(composerImpl).m126getSecondary0d7_KjU(), _UtilKt.getShapes(composerImpl).small).then(SizeKt.FillWholeMaxWidth), f, 15);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            composerImpl.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
            boolean z = composerImpl.applier instanceof Applier;
            if (!z) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl.useNode();
            }
            composerImpl.reusing = false;
            CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
            _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            _UtilKt.m659setimpl(composerImpl, density, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl, composableLambdaImplMaterializerOf, composerImpl, 0, 2058660585);
            IconKt.m137Iconww6aTOc(imageVector, str, SizeKt.m58size3ABfNKs(companion, 28), _UtilKt.getColorScheme(composerImpl).m126getSecondary0d7_KjU(), composerImpl, 384, 0);
            Modifier modifierM679paddingVpY3zN4$default = Sui.m679paddingVpY3zN4$default(companion, f, 0.0f, 2);
            composerImpl.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierM679paddingVpY3zN4$default);
            if (!z) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl.useNode();
            }
            composerImpl.reusing = false;
            _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, anonymousClass1);
            _UtilKt.m659setimpl(composerImpl, density2, anonymousClass12);
            _UtilKt.m659setimpl(composerImpl, layoutDirection2, anonymousClass13);
            _UtilKt.m659setimpl(composerImpl, viewConfiguration2, anonymousClass14);
            composerImpl.enableReusing();
            composableLambdaImplMaterializerOf2.invoke((Object) new SkippableUpdater(composerImpl), (Object) composerImpl, (Object) 0);
            composerImpl.startReplaceableGroup(2058660585);
            TextKt.m161TextfLXpl1I(str, null, _UtilKt.getColorScheme(composerImpl).m126getSecondary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, _UtilKt.getTypography(composerImpl).bodyMedium, composerImpl, 0, 0, 32762);
            Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 2), composerImpl, 6);
            TextKt.m161TextfLXpl1I(str2, null, _UtilKt.getColorScheme(composerImpl).m126getSecondary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, _UtilKt.getTypography(composerImpl).bodySmall, composerImpl, 0, 0, 32762);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
            composerImpl.end(false);
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x01f9  */
        @Override // kotlin.jvm.functions.Function3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r51, java.lang.Object r52, java.lang.Object r53) {
            /*
                Method dump skipped, instruction units count: 2376
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.ListKt.AnonymousClass1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List list, Function0 function0, int i, Function1 function1, Function1 function12, UUID uuid) {
            super(3);
            this.$profiles = list;
            this.$onNewClick = function0;
            this.$$dirty = i;
            this.$onClick = function1;
            this.$onMenuClick = function12;
            this.$activeId = uuid;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.profiles.ListKt$Profiles$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ Object $activeId;
        public final /* synthetic */ Function $onClick;
        public final /* synthetic */ Object $onMenuClick;
        public final /* synthetic */ Object $onNewClick;
        public final /* synthetic */ Object $profiles;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, List list, Function1 function1, Function2 function2, Function2 function22, int i) {
            super(2);
            this.$r8$classId = 2;
            this.$onMenuClick = screenKt$Screen$1$1$scope$1;
            this.$profiles = list;
            this.$onClick = function1;
            this.$onNewClick = function2;
            this.$activeId = function22;
            this.$$changed = i;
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
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Function function, Object obj, Object obj2, Object obj3, Object obj4, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$onClick = function;
            this.$onMenuClick = obj;
            this.$onNewClick = obj2;
            this.$profiles = obj3;
            this.$activeId = obj4;
            this.$$changed = i;
        }

        public final void invoke(Composer composer, int i) {
            Object obj = this.$activeId;
            Object obj2 = this.$profiles;
            Object obj3 = this.$onNewClick;
            Object obj4 = this.$onMenuClick;
            int i2 = this.$r8$classId;
            int i3 = this.$$changed;
            Function function = this.$onClick;
            switch (i2) {
                case 0:
                    ListKt.Profiles((Function1) function, (Function1) obj4, (Function0) obj3, (List) obj2, (UUID) obj, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                case 1:
                    ((ComposableLambdaImpl) function).invoke(obj4, obj3, obj2, obj, composer, i3 | 1);
                    break;
                default:
                    Okio.access$NameServerList((ScreenKt$Screen$1$1$scope$1) obj4, (List) obj2, (Function1) function, (Function2) obj3, (Function2) obj, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
            }
        }
    }

    static {
        int i = Dp.$r8$clinit;
        ProfileMinWidth = 215;
    }

    public static final void Profiles(Function1 function1, Function1 function12, Function0 function0, List list, UUID uuid, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-654903426);
        Sui.BoxWithConstraints(SizeKt.FillWholeMaxSize, null, false, Okio.composableLambda(composerImpl, 792209236, new AnonymousClass1(list, function0, i, function1, function12, uuid)), composerImpl, 3078, 6);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AnonymousClass2(function1, function12, function0, list, uuid, i, 0);
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.github.kr328.clash.app.main.profiles.ListKt$ProfilesList$1, kotlin.jvm.internal.Lambda] */
    /* JADX INFO: renamed from: access$ProfilesList-HYR8e34, reason: not valid java name */
    public static final void m523access$ProfilesListHYR8e34(final Function1 function1, final Function1 function12, final Function0 function0, final List list, final UUID uuid, final float f, final int i, Composer composer, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1798424191);
        final LayoutInsets layoutInsets = (LayoutInsets) composerImpl.consume(InsetsKt.LocalLayoutInsets);
        InsetsKt.UseInsets(LayoutInsets.Zero, Okio.composableLambda(composerImpl, -234329266, new Function2() { // from class: com.github.kr328.clash.app.main.profiles.ListKt$ProfilesList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r20, java.lang.Object r21) {
                /*
                    r19 = this;
                    r0 = r19
                    r11 = r20
                    androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
                    r1 = r21
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    r1 = r1 & 11
                    r2 = 2
                    if (r1 != r2) goto L21
                    r1 = r11
                    androidx.compose.runtime.ComposerImpl r1 = (androidx.compose.runtime.ComposerImpl) r1
                    boolean r2 = r1.getSkipping()
                    if (r2 != 0) goto L1d
                    goto L21
                L1d:
                    r1.skipToGroupEnd()
                    goto L62
                L21:
                    androidx.compose.foundation.lazy.grid.GridCells$Fixed r1 = new androidx.compose.foundation.lazy.grid.GridCells$Fixed
                    int r2 = r1
                    r1.<init>(r2)
                    com.github.kr328.clash.app.window.insets.LayoutInsets r2 = r2
                    float r3 = r2.start
                    r4 = 5
                    float r4 = (float) r4
                    float r5 = r2.top
                    float r5 = r5 + r4
                    float r6 = r2.bottom
                    float r6 = r6 + r4
                    androidx.compose.foundation.layout.PaddingValuesImpl r4 = new androidx.compose.foundation.layout.PaddingValuesImpl
                    float r2 = r2.end
                    r4.<init>(r3, r5, r2, r6)
                    r3 = 0
                    androidx.compose.foundation.layout.FillModifier r2 = androidx.compose.foundation.layout.SizeKt.FillWholeMaxSize
                    r5 = 0
                    r6 = 0
                    r7 = 0
                    com.github.kr328.clash.app.main.profiles.ListKt$ProfilesList$1$1 r10 = new com.github.kr328.clash.app.main.profiles.ListKt$ProfilesList$1$1
                    java.util.List r13 = r3
                    java.util.UUID r14 = r4
                    float r15 = r5
                    kotlin.jvm.functions.Function1 r8 = r6
                    kotlin.jvm.functions.Function1 r9 = r7
                    kotlin.jvm.functions.Function0 r12 = r8
                    r18 = r12
                    r12 = r10
                    r16 = r8
                    r17 = r9
                    r12.<init>()
                    r12 = 48
                    r13 = 500(0x1f4, float:7.0E-43)
                    r9 = 0
                    r8 = 0
                    kotlin.ResultKt.LazyVerticalGrid(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                L62:
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.ListKt$ProfilesList$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }), composerImpl, 54);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ListKt$ProfilesList$2(function1, function12, function0, list, uuid, f, i, i2);
    }
}
