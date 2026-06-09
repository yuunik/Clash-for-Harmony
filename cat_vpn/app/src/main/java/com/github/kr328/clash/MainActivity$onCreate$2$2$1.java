package com.github.kr328.clash;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.MagnifierKt$magnifier$4$2$1;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.VerticalAlignModifier;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.OutlinedTextFieldKt$outlineCutout$1;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.startup.StartupException;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.client.Http;
import com.github.kr328.clash.app.main.profiles.ProfileKt$Profile$1$1$1$now$2;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import com.github.kr328.clash.app.main.settings.Category;
import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import com.github.kr328.clash.app.style.ColorSchemesKt;
import com.github.kr328.clash.app.style.OverlaysKt;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.navigation.BackHandlerKt;
import com.github.kr328.clash.app.window.overlays.OverlayState;
import com.github.kr328.clash.app.window.overlays.OverlayType;
import com.github.kr328.clash.app.window.overlays.OverlaysHostState;
import com.github.kr328.clash.app.window.overlays.OverlaysHostState$doCompose$1$1$children$1$1;
import com.github.kr328.clash.app.window.overlays.OverlaysHostState$doCompose$1$1$children$1$2$1;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.i18n.I18nImpl;
import j$.time.Clock;
import j$.time.DateTimeException;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import j$.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlin.time.Duration;
import kotlin.time.DurationJvmKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.datetime.Instant;
import kotlinx.datetime.TimeZone;
import okhttp3.CertificatePinner;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity$onCreate$2$2$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $store;
    public final /* synthetic */ Object $windowInsets$delegate;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$onCreate$2$2$1(MutableState mutableState, MutableState mutableState2) {
        super(2);
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        this.$r8$classId = 4;
        this.$windowInsets$delegate = mutableState;
        this.this$0 = rowScopeInstance;
        this.$store = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 1:
                Density density = (Density) obj;
                long j = ((Constraints) obj2).value;
                if (!(Constraints.m451getMaxWidthimpl(j) != Integer.MAX_VALUE)) {
                    throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.".toString());
                }
                PaddingValuesImpl paddingValuesImpl = (PaddingValuesImpl) this.this$0;
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j) - density.mo30roundToPx0680j_4(Sui.calculateEndPadding(paddingValuesImpl, layoutDirection) + Sui.calculateStartPadding(paddingValuesImpl, layoutDirection));
                GridCells gridCells = (GridCells) this.$store;
                int iMo30roundToPx0680j_4 = density.mo30roundToPx0680j_4(((Arrangement.Horizontal) this.$windowInsets$delegate).mo46getSpacingD9Ej5fM());
                int i = ((GridCells.Fixed) gridCells).count;
                int i2 = iM451getMaxWidthimpl - ((i - 1) * iMo30roundToPx0680j_4);
                int i3 = i2 / i;
                int i4 = i2 % i;
                ArrayList arrayList = new ArrayList(i);
                int i5 = 0;
                while (i5 < i) {
                    arrayList.add(Integer.valueOf((i5 < i4 ? 1 : 0) + i3));
                    i5++;
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                for (int i6 = 1; i6 < size; i6++) {
                    arrayList2.set(i6, Integer.valueOf(((Number) arrayList2.get(i6 - 1)).intValue() + ((Number) arrayList2.get(i6)).intValue()));
                }
                return arrayList2;
            case 2:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 4:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.MainActivity$onCreate$2$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ boolean $isDark;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ MutableState $windowInsets$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(MutableState mutableState, boolean z, int i) {
            super(2);
            this.$r8$classId = i;
            this.$windowInsets$delegate = mutableState;
            this.$isDark = z;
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

        /* JADX WARN: Type inference failed for: r3v1, types: [com.github.kr328.clash.MainActivity$onCreate$2$2$1$1$1$1, kotlin.jvm.internal.Lambda] */
        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            final boolean z = this.$isDark;
            MutableState mutableState = this.$windowInsets$delegate;
            switch (i2) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    SurfaceKt.m150SurfaceT9BRK9s(null, null, ((ColorScheme) ((ComposerImpl) composer).consume(ColorSchemeKt.LocalColorScheme)).m108getBackground0d7_KjU(), 0L, 0.0f, 0.0f, Okio.composableLambda(composer, -1167647742, new AnonymousClass1(mutableState, z, 1)), composer, 12582912, 123);
                    break;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        }
                    }
                    int i3 = MainActivity.$r8$clinit;
                    InsetsKt.UseInsets((LayoutInsets) mutableState.getValue(), Okio.composableLambda(composer, 1245299601, new Function2() { // from class: com.github.kr328.clash.MainActivity$onCreate$2$2$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
                        @Override // kotlin.jvm.functions.Function2
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
                            /*
                                r2 = this;
                                androidx.compose.runtime.Composer r3 = (androidx.compose.runtime.Composer) r3
                                java.lang.Number r4 = (java.lang.Number) r4
                                int r4 = r4.intValue()
                                r4 = r4 & 11
                                r0 = 2
                                if (r4 != r0) goto L1b
                                r4 = r3
                                androidx.compose.runtime.ComposerImpl r4 = (androidx.compose.runtime.ComposerImpl) r4
                                boolean r0 = r4.getSkipping()
                                if (r0 != 0) goto L17
                                goto L1b
                            L17:
                                r4.skipToGroupEnd()
                                goto L24
                            L1b:
                                androidx.compose.runtime.internal.ComposableLambdaImpl r4 = com.github.kr328.clash.ComposableSingletons$MainActivityKt.f9lambda1
                                r0 = 48
                                boolean r1 = r1
                                kotlin.ResultKt.LegacyWindowDecoration(r1, r4, r3, r0)
                            L24:
                                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                                return r3
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.MainActivity$onCreate$2$2$1$1$1$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                        }
                    }), composer, 48);
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivity$onCreate$2$2$1(Object obj, Object obj2, Object obj3, int i) {
        super(2);
        this.$r8$classId = i;
        this.this$0 = obj;
        this.$store = obj2;
        this.$windowInsets$delegate = obj3;
    }

    public final void invoke(Composer composer, int i) {
        long j;
        long j2;
        boolean zBooleanValue;
        Object objNextSlot;
        ColorScheme colorScheme;
        ColorScheme colorSchemeM134lightColorSchemeG1PFcw$default;
        long duration;
        boolean z;
        String str;
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        final int i2 = 0;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        int i3 = this.$r8$classId;
        Object obj = this.$windowInsets$delegate;
        Object obj2 = this.this$0;
        Object obj3 = this.$store;
        final int i4 = 1;
        switch (i3) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                Store store = (Store) obj3;
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-492369756);
                Object objNextSlot2 = composerImpl2.nextSlot();
                if (objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = Okio.asStateFlow(store, PropertiesKt.PropColorMode);
                    composerImpl2.updateValue(objNextSlot2);
                }
                composerImpl2.end(false);
                MutableState mutableStateCollectAsStateOnVisible = Okio.collectAsStateOnVisible((StateFlow) objNextSlot2, composerImpl2);
                composerImpl2.startReplaceableGroup(-492369756);
                Object objNextSlot3 = composerImpl2.nextSlot();
                if (objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = Okio.asStateFlow(store, PropertiesKt.PropColorScheme);
                    composerImpl2.updateValue(objNextSlot3);
                }
                composerImpl2.end(false);
                MutableState mutableStateCollectAsStateOnVisible2 = Okio.collectAsStateOnVisible((StateFlow) objNextSlot3, composerImpl2);
                ColorMode colorMode = (ColorMode) mutableStateCollectAsStateOnVisible.getValue();
                composerImpl2.startReplaceableGroup(829846237);
                if (colorMode == ColorMode.FollowSystem) {
                    zBooleanValue = ((Boolean) Okio.collectAsStateOnVisible(((MainActivity) obj2).isNight, composerImpl2).getValue()).booleanValue();
                } else if (colorMode == ColorMode.Light) {
                    zBooleanValue = false;
                } else {
                    if (colorMode != ColorMode.Dark) {
                        throw new StartupException();
                    }
                    zBooleanValue = true;
                }
                composerImpl2.end(false);
                int iOrdinal = ((com.github.kr328.clash.app.pref.ColorScheme) mutableStateCollectAsStateOnVisible2.getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        composerImpl2.startReplaceableGroup(829847029);
                        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                        composerImpl2.startReplaceableGroup(1157296644);
                        boolean zChanged = composerImpl2.changed(boolValueOf);
                        objNextSlot = composerImpl2.nextSlot();
                        if (zChanged || objNextSlot == artificialStackFrames) {
                            if (!zBooleanValue) {
                                colorSchemeM134lightColorSchemeG1PFcw$default = ColorSchemesKt.DefaultLightColors;
                            } else {
                                colorSchemeM134lightColorSchemeG1PFcw$default = ColorSchemesKt.DefaultDarkColors;
                            }
                            objNextSlot = colorSchemeM134lightColorSchemeG1PFcw$default;
                        }
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        ResultKt.MaterialTheme((ColorScheme) objNextSlot, null, null, Okio.composableLambda(composerImpl2, -903328857, new AnonymousClass1((MutableState) obj, zBooleanValue, 0)), composerImpl2, 3072, 6);
                        return;
                    }
                    composerImpl2.startReplaceableGroup(829841148);
                    composerImpl2.end(false);
                    throw new StartupException();
                }
                composerImpl2.startReplaceableGroup(829846578);
                Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
                MainActivity mainActivity = (MainActivity) obj2;
                composerImpl2.startReplaceableGroup(1157296644);
                boolean zChanged2 = composerImpl2.changed(boolValueOf2);
                objNextSlot = composerImpl2.nextSlot();
                if (zChanged2 || objNextSlot == artificialStackFrames) {
                    if (!zBooleanValue) {
                        colorScheme = ColorSchemesKt.DefaultLightColors;
                        if (Build.VERSION.SDK_INT >= 31) {
                            colorSchemeM134lightColorSchemeG1PFcw$default = ColorSchemeKt.m134lightColorSchemeG1PFcw$default(Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_600)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_0)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_900)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_200)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_600)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_0)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_900)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_600)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_0)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_900)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_10)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_900)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_10)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_900)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral2_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral2_700)), colorScheme.m129getSurfaceTint0d7_KjU(), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_800)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_50)), Matrix.Color(4289930782L), Matrix.Color(4294967295L), Matrix.Color(4294565596L), Matrix.Color(4282453515L), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral2_500)), 402653184);
                            objNextSlot = colorSchemeM134lightColorSchemeG1PFcw$default;
                        }
                        objNextSlot = colorScheme;
                    } else {
                        colorScheme = ColorSchemesKt.DefaultDarkColors;
                        if (Build.VERSION.SDK_INT >= 31) {
                            colorSchemeM134lightColorSchemeG1PFcw$default = ColorSchemeKt.m134lightColorSchemeG1PFcw$default(Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_200)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_800)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent1_600)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_200)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_800)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_700)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent2_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_200)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_800)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_700)), Matrix.Color(mainActivity.getColor(android.R.color.system_accent3_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_900)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_900)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral2_700)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral2_200)), colorScheme.m129getSurfaceTint0d7_KjU(), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_100)), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral1_800)), Matrix.Color(4294097077L), Matrix.Color(4284486672L), Matrix.Color(4287372568L), Matrix.Color(4294097077L), Matrix.Color(mainActivity.getColor(android.R.color.system_neutral2_400)), 402653184);
                            objNextSlot = colorSchemeM134lightColorSchemeG1PFcw$default;
                        }
                        objNextSlot = colorScheme;
                    }
                }
                composerImpl2.end(false);
                composerImpl2.end(false);
                ResultKt.MaterialTheme((ColorScheme) objNextSlot, null, null, Okio.composableLambda(composerImpl2, -903328857, new AnonymousClass1((MutableState) obj, zBooleanValue, 0)), composerImpl2, 3072, 6);
                return;
                composerImpl2.updateValue(objNextSlot);
                composerImpl2.end(false);
                composerImpl2.end(false);
                ResultKt.MaterialTheme((ColorScheme) objNextSlot, null, null, Okio.composableLambda(composerImpl2, -903328857, new AnonymousClass1((MutableState) obj, zBooleanValue, 0)), composerImpl2, 3072, 6);
                return;
            case 1:
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                composerImpl4.startReplaceableGroup(-492369756);
                Object objNextSlot4 = composerImpl4.nextSlot();
                if (objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = new MutableTransitionState(Boolean.FALSE);
                    composerImpl4.updateValue(objNextSlot4);
                }
                composerImpl4.end(false);
                MutableTransitionState mutableTransitionState = (MutableTransitionState) objNextSlot4;
                final OverlayState overlayState = (OverlayState) obj2;
                UnsignedKt.LaunchedEffect(Boolean.valueOf(mutableTransitionState.isIdle()), Boolean.valueOf(((Boolean) overlayState.removing$delegate.getValue()).booleanValue()), new OverlaysHostState$doCompose$1$1$children$1$1(mutableTransitionState, overlayState, (OverlaysHostState) obj3, (UUID) obj, null), composerImpl4);
                composerImpl4.startReplaceableGroup(65330776);
                OverlayType overlayType = OverlayType.Surface;
                OverlayType overlayType2 = overlayState.type;
                if (overlayType2 == overlayType) {
                    if (((Boolean) mutableTransitionState.targetState$delegate.getValue()).booleanValue()) {
                        j2 = OverlaysKt.OverlayOutboundBackground;
                    } else {
                        j2 = Color.Transparent;
                    }
                    j = ((Color) SingleValueAnimationKt.m5animateColorAsStateeuL9pac(j2, null, null, composerImpl4, 0, 14).getValue()).value;
                } else {
                    if (overlayType2 != OverlayType.Popup) {
                        throw new StartupException();
                    }
                    j = Color.Transparent;
                }
                composerImpl4.end(false);
                Modifier modifierM609backgroundbw27NRU$default = Okio.m609backgroundbw27NRU$default(companion, j);
                composerImpl4.startReplaceableGroup(1157296644);
                boolean zChanged3 = composerImpl4.changed(overlayState);
                Object objNextSlot5 = composerImpl4.nextSlot();
                if (zChanged3 || objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = new OverlaysHostState$doCompose$1$1$children$1$2$1(overlayState, null);
                    composerImpl4.updateValue(objNextSlot5);
                }
                composerImpl4.end(false);
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM609backgroundbw27NRU$default, overlayState, (Function2) objNextSlot5);
                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: com.github.kr328.clash.app.window.overlays.OverlaysHostState$doCompose$1$1$children$1$3
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j3) {
                        Integer numValueOf;
                        long jM444copyZbe2FdA$default = Constraints.m444copyZbe2FdA$default(j3, 0, 0, 0, 0, 10);
                        ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Measurable) it.next()).mo333measureBRTryo0(jM444copyZbe2FdA$default));
                        }
                        Iterator it2 = arrayList.iterator();
                        Integer numValueOf2 = null;
                        if (it2.hasNext()) {
                            numValueOf = Integer.valueOf(((Placeable) it2.next()).width);
                            while (it2.hasNext()) {
                                Integer numValueOf3 = Integer.valueOf(((Placeable) it2.next()).width);
                                if (numValueOf.compareTo(numValueOf3) < 0) {
                                    numValueOf = numValueOf3;
                                }
                            }
                        } else {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                        Iterator it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            numValueOf2 = Integer.valueOf(((Placeable) it3.next()).height);
                            while (it3.hasNext()) {
                                Integer numValueOf4 = Integer.valueOf(((Placeable) it3.next()).height);
                                if (numValueOf2.compareTo(numValueOf4) < 0) {
                                    numValueOf2 = numValueOf4;
                                }
                            }
                        }
                        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                        OverlayState overlayState2 = overlayState;
                        long jM177alignKFBX0sM = ((BiasAlignment) overlayState2.alignment).m177alignKFBX0sM(UnsignedKt.IntSize(iIntValue, iIntValue2), UnsignedKt.IntSize(Constraints.m451getMaxWidthimpl(j3), Constraints.m450getMaxHeightimpl(j3)), measureScope.getLayoutDirection());
                        long j4 = overlayState2.offset;
                        long jIntOffset = ResultKt.IntOffset(ResultKt.roundToInt(Offset.m203getXimpl(j4)), ResultKt.roundToInt(Offset.m204getYimpl(j4)));
                        return measureScope.layout(Constraints.m451getMaxWidthimpl(j3), Constraints.m450getMaxHeightimpl(j3), EmptyMap.INSTANCE, new OutlinedTextFieldKt$outlineCutout$1(arrayList, ResultKt.IntOffset(((int) (jM177alignKFBX0sM >> 32)) + ((int) (jIntOffset >> 32)), IntOffset.m464getYimpl(jIntOffset) + IntOffset.m464getYimpl(jM177alignKFBX0sM)), 3));
                    }
                };
                composerImpl4.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl4.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl4.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierPointerInput);
                if (composerImpl4.applier instanceof Applier) {
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    _UtilKt.m659setimpl(composerImpl4, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl4, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl4, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _UtilKt.m659setimpl(composerImpl4, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
                    composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composerImpl4), (Object) composerImpl4, (Object) 0);
                    composerImpl4.startReplaceableGroup(2058660585);
                    BackHandlerKt.OnBackPressedHandler(overlayState.onCloseRequest, Okio.composableLambda(composerImpl4, 687061398, new VectorPainter$composeVector$1(mutableTransitionState, 18, overlayState)), composerImpl4, 48);
                    composerImpl4.end(false);
                    composerImpl4.end(true);
                    composerImpl4.end(false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 2:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                        return;
                    }
                }
                RowScope rowScope = (RowScope) obj2;
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, companion);
                Profiles.Profile profile = (Profiles.Profile) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) composer;
                composerImpl6.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl6);
                composerImpl6.startReplaceableGroup(-1323940314);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                Density density2 = (Density) composerImpl6.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl6.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierWeight$default);
                if (composerImpl6.applier instanceof Applier) {
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(shapesKt$LocalShapes$12);
                    } else {
                        composerImpl6.useNode();
                    }
                    composerImpl6.reusing = false;
                    _UtilKt.m659setimpl(composerImpl6, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl6, density2, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl6, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration, composerImpl6, composableLambdaImplMaterializerOf2, composerImpl6, 0, 2058660585);
                    Instant.Companion.getClass();
                    MutableState mutableStateProduceState = _UtilKt.produceState(new Instant(Clock.systemUTC().instant()), new ProfileKt$Profile$1$1$1$now$2(null), composerImpl6);
                    Instant instant = (Instant) mutableStateProduceState.getValue();
                    composerImpl6.startReplaceableGroup(511388516);
                    boolean zChanged4 = composerImpl6.changed(instant) | composerImpl6.changed(profile);
                    Object objNextSlot6 = composerImpl6.nextSlot();
                    if (zChanged4 || objNextSlot6 == artificialStackFrames) {
                        Instant instant2 = (Instant) mutableStateProduceState.getValue();
                        Instant instant3 = profile.attributes.updatedAt;
                        instant2.getClass();
                        int i5 = Duration.$r8$clinit;
                        j$.time.Instant instant4 = instant2.value;
                        long epochSecond = instant4.getEpochSecond();
                        j$.time.Instant instant5 = instant3.value;
                        long epochSecond2 = epochSecond - instant5.getEpochSecond();
                        DurationUnit durationUnit = DurationUnit.SECONDS;
                        long duration2 = UnsignedKt.toDuration(epochSecond2, durationUnit);
                        int nano = instant4.getNano() - instant5.getNano();
                        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
                        if (durationUnit2.compareTo(durationUnit) <= 0) {
                            long j3 = nano;
                            TimeUnit timeUnit = durationUnit2.timeUnit;
                            duration = UnsignedKt.durationOfNanos(timeUnit.convert(j3, timeUnit));
                        } else {
                            duration = UnsignedKt.toDuration(nano, durationUnit2);
                        }
                        long jM575plusLRDsOJo = Duration.m575plusLRDsOJo(duration2, duration);
                        Instant instant6 = profile.attributes.updatedAt;
                        TimeZone.Companion.getClass();
                        try {
                            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instant6.value, TimeZone.Companion.ofZone$kotlinx_datetime(ZoneId.systemDefault()).zoneId);
                            if (jM575plusLRDsOJo < 0) {
                                jM575plusLRDsOJo = ((long) (((int) jM575plusLRDsOJo) & 1)) + ((-(jM575plusLRDsOJo >> 1)) << 1);
                                int i6 = DurationJvmKt.$r8$clinit;
                            }
                            objNextSlot6 = (Duration.m576toLongimpl(jM575plusLRDsOJo, DurationUnit.DAYS) > 0 ? DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT) : DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT)).format(localDateTimeOfInstant);
                            composerImpl6.updateValue(objNextSlot6);
                        } catch (DateTimeException e) {
                            throw new StartupException(e, 5);
                        }
                    }
                    composerImpl6.end(false);
                    String str2 = (String) objNextSlot6;
                    int iOrdinal2 = profile.attributes.getVehicleType().ordinal();
                    FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                    if (iOrdinal2 == 0) {
                        composerImpl6.startReplaceableGroup(502351659);
                        I18nImpl t = TextKt.getT(composerImpl6);
                        composerImpl6.startReplaceableGroup(2101934567);
                        composerImpl6.startReplaceableGroup(1657213790);
                        composerImpl6.startReplaceableGroup(1618982084);
                        boolean zChanged5 = composerImpl6.changed(t) | composerImpl6.changed(formatterKt$DefaultFormatter$1) | composerImpl6.changed(str2);
                        Object objNextSlot7 = composerImpl6.nextSlot();
                        if (zChanged5 || objNextSlot7 == artificialStackFrames) {
                            Resources resources = t.RES;
                            objNextSlot7 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_profiles_updated_at_remote), new Object[]{str2});
                            composerImpl6.updateValue(objNextSlot7);
                            z = false;
                        } else {
                            z = false;
                        }
                        composerImpl6.end(z);
                        composerImpl6.end(z);
                        str = (String) objNextSlot7;
                        composerImpl6.end(z);
                    } else {
                        if (iOrdinal2 != 1) {
                            if (iOrdinal2 != 2) {
                                composerImpl6.startReplaceableGroup(502345936);
                                composerImpl6.end(false);
                                throw new StartupException();
                            }
                            composerImpl6.startReplaceableGroup(502351728);
                            composerImpl6.end(false);
                            throw new IllegalArgumentException();
                        }
                        composerImpl6.startReplaceableGroup(502351575);
                        I18nImpl t2 = TextKt.getT(composerImpl6);
                        composerImpl6.startReplaceableGroup(857509758);
                        composerImpl6.startReplaceableGroup(-1667996633);
                        composerImpl6.startReplaceableGroup(1618982084);
                        boolean zChanged6 = composerImpl6.changed(t2) | composerImpl6.changed(formatterKt$DefaultFormatter$1) | composerImpl6.changed(str2);
                        Object objNextSlot8 = composerImpl6.nextSlot();
                        if (zChanged6 || objNextSlot8 == artificialStackFrames) {
                            Resources resources2 = t2.RES;
                            objNextSlot8 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources2, 0), resources2.getString(R.string.i18n_profiles_updated_at_local), new Object[]{str2});
                            composerImpl6.updateValue(objNextSlot8);
                            z = false;
                        } else {
                            z = false;
                        }
                        composerImpl6.end(z);
                        composerImpl6.end(z);
                        str = (String) objNextSlot8;
                        composerImpl6.end(z);
                    }
                    composerImpl6.end(z);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    androidx.compose.material3.TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, null, ((Typography) composerImpl6.consume(staticProvidableCompositionLocal2)).labelSmall, composerImpl6, 0, 3072, 24574);
                    Density density3 = (Density) composerImpl6.consume(staticProvidableCompositionLocal);
                    TextStyle textStyle = ((Typography) composerImpl6.consume(staticProvidableCompositionLocal2)).titleMedium;
                    composerImpl6.startReplaceableGroup(511388516);
                    boolean zChanged7 = composerImpl6.changed(density3) | composerImpl6.changed(textStyle);
                    Object objNextSlot9 = composerImpl6.nextSlot();
                    if (zChanged7 || objNextSlot9 == artificialStackFrames) {
                        float f = 2;
                        objNextSlot9 = new Dp((density3.mo31toDpGaN1DYA(textStyle.paragraphStyle.lineHeight) * f) + f);
                        composerImpl6.updateValue(objNextSlot9);
                    }
                    composerImpl6.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I(profile.attributes.name, SizeKt.m57height3ABfNKs(companion, ((Dp) objNextSlot9).value), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, null, textStyle, composerImpl6, 0, 3072, 24572);
                    composerImpl6.startReplaceableGroup(-45690789);
                    Profiles.Profile.UserInfo userInfo = profile.userInfo;
                    if (userInfo != null) {
                        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 10), composerImpl6, 6);
                        ResultKt.access$UserInfoLine(userInfo, composerImpl6, 8);
                    }
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, false, false, true, false);
                    composerImpl6.end(false);
                    Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 8), composerImpl6, 6);
                    ImageVector imageVectorBuild = ResultKt._moreVert;
                    if (imageVectorBuild == null) {
                        ImageVector.Builder builder = new ImageVector.Builder("Outlined.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f);
                        int i7 = VectorKt.$r8$clinit;
                        SolidColor solidColor = new SolidColor(Color.Black);
                        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
                        builder2.moveTo(12.0f, 8.0f);
                        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        builder2.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
                        builder2.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
                        builder2.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
                        builder2.close();
                        builder2.moveTo(12.0f, 10.0f);
                        builder2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        builder2.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
                        builder2.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
                        builder2.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
                        builder2.close();
                        builder2.moveTo(12.0f, 16.0f);
                        builder2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        builder2.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
                        builder2.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
                        builder2.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
                        builder2.close();
                        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
                        imageVectorBuild = builder.build();
                        ResultKt._moreVert = imageVectorBuild;
                    }
                    ImageVector imageVector = imageVectorBuild;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, 1299423147, 1157296644);
                    boolean zChanged8 = composerImpl6.changed(i18nImplM);
                    Object objNextSlot10 = composerImpl6.nextSlot();
                    if (zChanged8 || objNextSlot10 == artificialStackFrames) {
                        objNextSlot10 = i18nImplM.RES.getString(R.string.i18n_profiles_more);
                        composerImpl6.updateValue(objNextSlot10);
                    }
                    composerImpl6.end(false);
                    composerImpl6.end(false);
                    Modifier modifierM58size3ABfNKs = SizeKt.m58size3ABfNKs(Sui.m677padding3ABfNKs(ActualKt.m169clickableXHw0xAI$default(ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape), false, null, (Function0) obj3, 7), 6), 20);
                    ((RowScopeInstance) rowScope).getClass();
                    IconKt.m137Iconww6aTOc(imageVector, (String) objNextSlot10, modifierM58size3ABfNKs.then(new VerticalAlignModifier()), 0L, composerImpl6, 0, 8);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 3:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                        return;
                    }
                }
                final UIViewModel uIViewModel = (UIViewModel) obj2;
                ProxyListLayoutState proxyListLayoutState = (ProxyListLayoutState) obj3;
                Http.AnonymousClass3.AnonymousClass2 anonymousClass2 = new Http.AnonymousClass3.AnonymousClass2(uIViewModel, proxyListLayoutState, (LayoutHints) obj, 13);
                Function1 function1 = new Function1() { // from class: com.github.kr328.clash.app.main.proxy.ProxyKt$GroupList$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        int i8 = i2;
                        UIViewModel uIViewModel2 = uIViewModel;
                        switch (i8) {
                            case 0:
                                uIViewModel2.setVisible((DataViewModel.Group) obj4, !uIViewModel2.isVisible(r3));
                                return Unit.INSTANCE;
                            default:
                                return Boolean.valueOf(uIViewModel2.isVisible((DataViewModel.Group) obj4));
                        }
                    }
                };
                List groups = uIViewModel.getGroups();
                Function1 function12 = new Function1() { // from class: com.github.kr328.clash.app.main.proxy.ProxyKt$GroupList$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        int i8 = i4;
                        UIViewModel uIViewModel2 = uIViewModel;
                        switch (i8) {
                            case 0:
                                uIViewModel2.setVisible((DataViewModel.Group) obj4, !uIViewModel2.isVisible(r3));
                                return Unit.INSTANCE;
                            default:
                                return Boolean.valueOf(uIViewModel2.isVisible((DataViewModel.Group) obj4));
                        }
                    }
                };
                Pair pair = (Pair) proxyListLayoutState.firstVisibleGroup$delegate.getValue();
                ResultKt.GroupOverview(anonymousClass2, function1, groups, function12, pair != null ? ((Number) pair.first).intValue() : -1, composer, 512);
                return;
            case 4:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                        return;
                    }
                }
                MutableState mutableState = (MutableState) obj;
                Category category = (Category) mutableState.getValue();
                ComposerImpl composerImpl9 = (ComposerImpl) composer;
                composerImpl9.startReplaceableGroup(1157296644);
                boolean zChanged9 = composerImpl9.changed(mutableState);
                Object objNextSlot11 = composerImpl9.nextSlot();
                if (zChanged9 || objNextSlot11 == artificialStackFrames) {
                    objNextSlot11 = new MagnifierKt$magnifier$4$2$1(mutableState, 11);
                    composerImpl9.updateValue(objNextSlot11);
                }
                composerImpl9.end(false);
                Okio.Categories(category, (Function1) objNextSlot11, (LaunchMode) Okio.collectAsStateOnVisible(_UtilKt.access$SettingsBody$lambda$0((State) obj3).currentLaunchMode, composerImpl9).getValue(), RowScope.weight$default((RowScope) obj2, companion).then(SizeKt.FillWholeMaxSize), composerImpl9, 0, 0);
                return;
        }
    }
}
