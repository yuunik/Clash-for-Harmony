package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okhttp3.TlsVersion;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarKt {
    public static final float IndicatorHorizontalPadding;
    public static final float IndicatorVerticalOffset;
    public static final float IndicatorVerticalPadding;
    public static final float NavigationBarItemHorizontalPadding;
    public static final float NavigationBarItemVerticalPadding;

    /* JADX INFO: renamed from: androidx.compose.material3.NavigationBarKt$NavigationBarItemBaselineLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements MeasurePolicy {
        public final /* synthetic */ boolean $alwaysShowLabel;
        public final /* synthetic */ float $animationProgress;
        public final /* synthetic */ Function2 $label;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(float f, Function2 function2, boolean z, int i) {
            this.$r8$classId = i;
            this.$animationProgress = f;
            this.$label = function2;
            this.$alwaysShowLabel = z;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final MeasureResult mo2measure3p2s80s(final MeasureScope measureScope, List list, long j) {
            Object next;
            final Placeable placeableMo333measureBRTryo0;
            int i;
            int i2;
            Object next2;
            final Placeable placeableMo333measureBRTryo02;
            AnonymousClass2 anonymousClass2 = this;
            long j2 = j;
            EmptyMap emptyMap = EmptyMap.INSTANCE;
            int i3 = anonymousClass2.$r8$classId;
            Function2 function2 = anonymousClass2.$label;
            float f = anonymousClass2.$animationProgress;
            switch (i3) {
                case 0:
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Measurable measurable = (Measurable) it.next();
                        if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable), "icon")) {
                            final Placeable placeableMo333measureBRTryo03 = measurable.mo333measureBRTryo0(j2);
                            float f2 = 2;
                            int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(NavigationBarKt.IndicatorHorizontalPadding * f2) + placeableMo333measureBRTryo03.width;
                            int iRoundToInt = ResultKt.roundToInt(iMo30roundToPx0680j_4 * f);
                            int iMo30roundToPx0680j_42 = measureScope.mo30roundToPx0680j_4(f2 * NavigationBarKt.IndicatorVerticalPadding) + placeableMo333measureBRTryo03.height;
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                Measurable measurable2 = (Measurable) it2.next();
                                Iterator it3 = it2;
                                if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable2), "indicatorRipple")) {
                                    final Placeable placeableMo333measureBRTryo04 = measurable2.mo333measureBRTryo0(TlsVersion.Companion.m591fixedJhjzzOo(iMo30roundToPx0680j_4, iMo30roundToPx0680j_42));
                                    Iterator it4 = list.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            next = it4.next();
                                            if (UnsignedKt.areEqual(LayoutKt.getLayoutId((Measurable) next), "indicator")) {
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    Measurable measurable3 = (Measurable) next;
                                    Placeable placeableMo333measureBRTryo05 = measurable3 != null ? measurable3.mo333measureBRTryo0(TlsVersion.Companion.m591fixedJhjzzOo(iRoundToInt, iMo30roundToPx0680j_42)) : null;
                                    if (function2 != null) {
                                        Iterator it5 = list.iterator();
                                        while (it5.hasNext()) {
                                            Measurable measurable4 = (Measurable) it5.next();
                                            if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable4), "label")) {
                                                placeableMo333measureBRTryo0 = measurable4.mo333measureBRTryo0(Constraints.m444copyZbe2FdA$default(j, 0, 0, 0, 0, 11));
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    placeableMo333measureBRTryo0 = null;
                                    if (function2 == null) {
                                        final int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
                                        final int iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
                                        final int i4 = (iM451getMaxWidthimpl - placeableMo333measureBRTryo03.width) / 2;
                                        final int i5 = (iM450getMaxHeightimpl - placeableMo333measureBRTryo03.height) / 2;
                                        final int i6 = (iM451getMaxWidthimpl - placeableMo333measureBRTryo04.width) / 2;
                                        final int i7 = (iM450getMaxHeightimpl - placeableMo333measureBRTryo04.height) / 2;
                                        final int i8 = 0;
                                        final Placeable placeable = placeableMo333measureBRTryo05;
                                        return measureScope.layout(iM451getMaxWidthimpl, iM450getMaxHeightimpl, emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeIcon$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                Unit unit = Unit.INSTANCE;
                                                switch (i8) {
                                                    case 0:
                                                        invoke((Placeable.PlacementScope) obj);
                                                        break;
                                                    default:
                                                        invoke((Placeable.PlacementScope) obj);
                                                        break;
                                                }
                                                return unit;
                                            }

                                            public final void invoke(Placeable.PlacementScope placementScope) {
                                                int i9 = i7;
                                                int i10 = i6;
                                                Placeable placeable2 = placeableMo333measureBRTryo04;
                                                int i11 = i5;
                                                int i12 = i4;
                                                Placeable placeable3 = placeableMo333measureBRTryo03;
                                                int i13 = i8;
                                                int i14 = iM450getMaxHeightimpl;
                                                int i15 = iM451getMaxWidthimpl;
                                                Placeable placeable4 = placeable;
                                                switch (i13) {
                                                    case 0:
                                                        if (placeable4 != null) {
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, (i15 - placeable4.width) / 2, (i14 - placeable4.height) / 2);
                                                        }
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i12, i11);
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i10, i9);
                                                        break;
                                                    default:
                                                        if (placeable4 != null) {
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, (i15 - placeable4.width) / 2, (i14 - placeable4.height) / 2);
                                                        }
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i12, i11);
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i10, i9);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    final boolean z = anonymousClass2.$alwaysShowLabel;
                                    final float f3 = anonymousClass2.$animationProgress;
                                    int iM450getMaxHeightimpl2 = Constraints.m450getMaxHeightimpl(j);
                                    int i9 = iM450getMaxHeightimpl2 - placeableMo333measureBRTryo0.height;
                                    float f4 = NavigationBarKt.NavigationBarItemVerticalPadding;
                                    final int iMo30roundToPx0680j_43 = i9 - measureScope.mo30roundToPx0680j_4(f4);
                                    final int iMo30roundToPx0680j_44 = measureScope.mo30roundToPx0680j_4(f4);
                                    if (z) {
                                        i2 = iMo30roundToPx0680j_44;
                                        i = 2;
                                    } else {
                                        i = 2;
                                        i2 = (iM450getMaxHeightimpl2 - placeableMo333measureBRTryo03.height) / 2;
                                    }
                                    final int iRoundToInt2 = ResultKt.roundToInt((1 - f3) * (i2 - iMo30roundToPx0680j_44));
                                    final int iM451getMaxWidthimpl2 = Constraints.m451getMaxWidthimpl(j);
                                    int i10 = i;
                                    final int i11 = (iM451getMaxWidthimpl2 - placeableMo333measureBRTryo0.width) / i10;
                                    final int i12 = (iM451getMaxWidthimpl2 - placeableMo333measureBRTryo03.width) / i10;
                                    final int i13 = (iM451getMaxWidthimpl2 - placeableMo333measureBRTryo04.width) / 2;
                                    final int iMo30roundToPx0680j_45 = iMo30roundToPx0680j_44 - measureScope.mo30roundToPx0680j_4(NavigationBarKt.IndicatorVerticalPadding);
                                    final int i14 = 0;
                                    final Placeable placeable2 = placeableMo333measureBRTryo05;
                                    return measureScope.layout(iM451getMaxWidthimpl2, iM450getMaxHeightimpl2, emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            Unit unit = Unit.INSTANCE;
                                            switch (i14) {
                                                case 0:
                                                    invoke((Placeable.PlacementScope) obj);
                                                    break;
                                                default:
                                                    invoke((Placeable.PlacementScope) obj);
                                                    break;
                                            }
                                            return unit;
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
                                        /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                                        */
                                        public final void invoke(androidx.compose.ui.layout.Placeable.PlacementScope r19) {
                                            /*
                                                r18 = this;
                                                r0 = r18
                                                r1 = r19
                                                int r2 = r14
                                                androidx.compose.ui.layout.Placeable r3 = r13
                                                int r4 = r11
                                                androidx.compose.ui.layout.Placeable r5 = r10
                                                int r6 = r7
                                                androidx.compose.ui.layout.Placeable r7 = r6
                                                int r8 = r18
                                                int r11 = r15
                                                float r13 = r5
                                                int r14 = r8
                                                androidx.compose.ui.layout.MeasureScope r15 = r17
                                                int r9 = r16
                                                boolean r10 = r4
                                                androidx.compose.ui.layout.Placeable r12 = r3
                                                r16 = r2
                                                int r2 = r9
                                                r17 = r3
                                                int r3 = r12
                                                switch(r8) {
                                                    case 0: goto L30;
                                                    default: goto L2b;
                                                }
                                            L2b:
                                                r8 = r16
                                                r0 = r17
                                                goto L60
                                            L30:
                                                if (r12 == 0) goto L43
                                                int r8 = r12.width
                                                int r9 = r9 - r8
                                                int r9 = r9 / 2
                                                float r8 = androidx.compose.material3.NavigationBarKt.IndicatorVerticalPadding
                                                int r8 = r15.mo30roundToPx0680j_4(r8)
                                                int r8 = r3 - r8
                                                int r8 = r8 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r12, r9, r8)
                                            L43:
                                                if (r10 != 0) goto L4f
                                                r8 = 0
                                                int r8 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
                                                if (r8 != 0) goto L4c
                                                r9 = 1
                                                goto L4d
                                            L4c:
                                                r9 = 0
                                            L4d:
                                                if (r9 != 0) goto L53
                                            L4f:
                                                int r14 = r14 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r7, r6, r14)
                                            L53:
                                                int r3 = r3 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r5, r4, r3)
                                                int r11 = r11 + r2
                                                r8 = r16
                                                r2 = r17
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r2, r8, r11)
                                                return
                                            L60:
                                                r17 = r0
                                                if (r12 == 0) goto L75
                                                int r0 = r12.width
                                                int r9 = r9 - r0
                                                int r9 = r9 / 2
                                                float r0 = androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingWithLabel
                                                int r0 = r15.mo30roundToPx0680j_4(r0)
                                                int r0 = r3 - r0
                                                int r0 = r0 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r12, r9, r0)
                                            L75:
                                                if (r10 != 0) goto L81
                                                r0 = 0
                                                int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
                                                if (r0 != 0) goto L7e
                                                r9 = 1
                                                goto L7f
                                            L7e:
                                                r9 = 0
                                            L7f:
                                                if (r9 != 0) goto L85
                                            L81:
                                                int r14 = r14 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r7, r6, r14)
                                            L85:
                                                int r3 = r3 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r5, r4, r3)
                                                int r11 = r11 + r2
                                                r0 = r17
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r0, r8, r11)
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1.invoke(androidx.compose.ui.layout.Placeable$PlacementScope):void");
                                        }
                                    });
                                }
                                anonymousClass2 = this;
                                it2 = it3;
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        anonymousClass2 = this;
                        j2 = j;
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                default:
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        Measurable measurable5 = (Measurable) it6.next();
                        if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable5), "icon")) {
                            final Placeable placeableMo333measureBRTryo06 = measurable5.mo333measureBRTryo0(j);
                            float f5 = 2;
                            int iMo30roundToPx0680j_46 = measureScope.mo30roundToPx0680j_4(NavigationRailKt.IndicatorHorizontalPadding * f5) + placeableMo333measureBRTryo06.width;
                            int iRoundToInt3 = ResultKt.roundToInt(iMo30roundToPx0680j_46 * f);
                            int iMo30roundToPx0680j_47 = measureScope.mo30roundToPx0680j_4((function2 == null ? NavigationRailKt.IndicatorVerticalPaddingNoLabel : NavigationRailKt.IndicatorVerticalPaddingWithLabel) * f5) + placeableMo333measureBRTryo06.height;
                            Iterator it7 = list.iterator();
                            while (it7.hasNext()) {
                                Measurable measurable6 = (Measurable) it7.next();
                                if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable6), "indicatorRipple")) {
                                    final Placeable placeableMo333measureBRTryo07 = measurable6.mo333measureBRTryo0(TlsVersion.Companion.m591fixedJhjzzOo(iMo30roundToPx0680j_46, iMo30roundToPx0680j_47));
                                    Iterator it8 = list.iterator();
                                    while (true) {
                                        if (it8.hasNext()) {
                                            next2 = it8.next();
                                            if (UnsignedKt.areEqual(LayoutKt.getLayoutId((Measurable) next2), "indicator")) {
                                            }
                                        } else {
                                            next2 = null;
                                        }
                                    }
                                    Measurable measurable7 = (Measurable) next2;
                                    Placeable placeableMo333measureBRTryo08 = measurable7 != null ? measurable7.mo333measureBRTryo0(TlsVersion.Companion.m591fixedJhjzzOo(iRoundToInt3, iMo30roundToPx0680j_47)) : null;
                                    if (function2 != null) {
                                        Iterator it9 = list.iterator();
                                        while (it9.hasNext()) {
                                            Measurable measurable8 = (Measurable) it9.next();
                                            if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable8), "label")) {
                                                placeableMo333measureBRTryo02 = measurable8.mo333measureBRTryo0(Constraints.m444copyZbe2FdA$default(j, 0, 0, 0, 0, 11));
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    placeableMo333measureBRTryo02 = null;
                                    if (function2 == null) {
                                        final int iM633constrainWidthK40F9xA = Utf8.m633constrainWidthK40F9xA(j, Math.max(placeableMo333measureBRTryo06.width, Math.max(placeableMo333measureBRTryo07.width, placeableMo333measureBRTryo08 != null ? placeableMo333measureBRTryo08.width : 0)));
                                        final int iM450getMaxHeightimpl3 = Constraints.m450getMaxHeightimpl(j);
                                        final int i15 = (iM633constrainWidthK40F9xA - placeableMo333measureBRTryo06.width) / 2;
                                        final int i16 = (iM450getMaxHeightimpl3 - placeableMo333measureBRTryo06.height) / 2;
                                        final int i17 = (iM633constrainWidthK40F9xA - placeableMo333measureBRTryo07.width) / 2;
                                        final int i18 = (iM450getMaxHeightimpl3 - placeableMo333measureBRTryo07.height) / 2;
                                        final int i19 = 1;
                                        final Placeable placeable3 = placeableMo333measureBRTryo08;
                                        return measureScope.layout(iM633constrainWidthK40F9xA, iM450getMaxHeightimpl3, emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeIcon$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                Unit unit = Unit.INSTANCE;
                                                switch (i19) {
                                                    case 0:
                                                        invoke((Placeable.PlacementScope) obj);
                                                        break;
                                                    default:
                                                        invoke((Placeable.PlacementScope) obj);
                                                        break;
                                                }
                                                return unit;
                                            }

                                            public final void invoke(Placeable.PlacementScope placementScope) {
                                                int i92 = i18;
                                                int i102 = i17;
                                                Placeable placeable22 = placeableMo333measureBRTryo07;
                                                int i112 = i16;
                                                int i122 = i15;
                                                Placeable placeable32 = placeableMo333measureBRTryo06;
                                                int i132 = i19;
                                                int i142 = iM450getMaxHeightimpl3;
                                                int i152 = iM633constrainWidthK40F9xA;
                                                Placeable placeable4 = placeable3;
                                                switch (i132) {
                                                    case 0:
                                                        if (placeable4 != null) {
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, (i152 - placeable4.width) / 2, (i142 - placeable4.height) / 2);
                                                        }
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable32, i122, i112);
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable22, i102, i92);
                                                        break;
                                                    default:
                                                        if (placeable4 != null) {
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, (i152 - placeable4.width) / 2, (i142 - placeable4.height) / 2);
                                                        }
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable32, i122, i112);
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable22, i102, i92);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    final boolean z2 = this.$alwaysShowLabel;
                                    final float f6 = this.$animationProgress;
                                    int iM450getMaxHeightimpl4 = Constraints.m450getMaxHeightimpl(j);
                                    int i20 = iM450getMaxHeightimpl4 - placeableMo333measureBRTryo02.height;
                                    float f7 = NavigationRailKt.NavigationRailItemVerticalPadding;
                                    final int iMo30roundToPx0680j_48 = i20 - measureScope.mo30roundToPx0680j_4(f7);
                                    final int iMo30roundToPx0680j_49 = measureScope.mo30roundToPx0680j_4(f7);
                                    final int iRoundToInt4 = ResultKt.roundToInt((1 - f6) * ((z2 ? iMo30roundToPx0680j_49 : (iM450getMaxHeightimpl4 - placeableMo333measureBRTryo06.height) / 2) - iMo30roundToPx0680j_49));
                                    final int iM633constrainWidthK40F9xA2 = Utf8.m633constrainWidthK40F9xA(j, Math.max(placeableMo333measureBRTryo06.width, Math.max(placeableMo333measureBRTryo02.width, placeableMo333measureBRTryo08 != null ? placeableMo333measureBRTryo08.width : 0)));
                                    final int i21 = (iM633constrainWidthK40F9xA2 - placeableMo333measureBRTryo02.width) / 2;
                                    final int i22 = (iM633constrainWidthK40F9xA2 - placeableMo333measureBRTryo06.width) / 2;
                                    final int i23 = (iM633constrainWidthK40F9xA2 - placeableMo333measureBRTryo07.width) / 2;
                                    final int iMo30roundToPx0680j_410 = iMo30roundToPx0680j_49 - measureScope.mo30roundToPx0680j_4(NavigationRailKt.IndicatorVerticalPaddingWithLabel);
                                    final int i24 = 1;
                                    final Placeable placeable4 = placeableMo333measureBRTryo08;
                                    return measureScope.layout(iM633constrainWidthK40F9xA2, iM450getMaxHeightimpl4, emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            Unit unit = Unit.INSTANCE;
                                            switch (i24) {
                                                case 0:
                                                    invoke((Placeable.PlacementScope) obj);
                                                    break;
                                                default:
                                                    invoke((Placeable.PlacementScope) obj);
                                                    break;
                                            }
                                            return unit;
                                        }

                                        public final void invoke(Placeable.PlacementScope v) {
                                            /*
                                                this = this;
                                                r0 = r18
                                                r1 = r19
                                                int r2 = r14
                                                androidx.compose.ui.layout.Placeable r3 = r13
                                                int r4 = r11
                                                androidx.compose.ui.layout.Placeable r5 = r10
                                                int r6 = r7
                                                androidx.compose.ui.layout.Placeable r7 = r6
                                                int r8 = r18
                                                int r11 = r15
                                                float r13 = r5
                                                int r14 = r8
                                                androidx.compose.ui.layout.MeasureScope r15 = r17
                                                int r9 = r16
                                                boolean r10 = r4
                                                androidx.compose.ui.layout.Placeable r12 = r3
                                                r16 = r2
                                                int r2 = r9
                                                r17 = r3
                                                int r3 = r12
                                                switch(r8) {
                                                    case 0: goto L30;
                                                    default: goto L2b;
                                                }
                                            L2b:
                                                r8 = r16
                                                r0 = r17
                                                goto L60
                                            L30:
                                                if (r12 == 0) goto L43
                                                int r8 = r12.width
                                                int r9 = r9 - r8
                                                int r9 = r9 / 2
                                                float r8 = androidx.compose.material3.NavigationBarKt.IndicatorVerticalPadding
                                                int r8 = r15.mo30roundToPx0680j_4(r8)
                                                int r8 = r3 - r8
                                                int r8 = r8 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r12, r9, r8)
                                            L43:
                                                if (r10 != 0) goto L4f
                                                r8 = 0
                                                int r8 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
                                                if (r8 != 0) goto L4c
                                                r9 = 1
                                                goto L4d
                                            L4c:
                                                r9 = 0
                                            L4d:
                                                if (r9 != 0) goto L53
                                            L4f:
                                                int r14 = r14 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r7, r6, r14)
                                            L53:
                                                int r3 = r3 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r5, r4, r3)
                                                int r11 = r11 + r2
                                                r8 = r16
                                                r2 = r17
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r2, r8, r11)
                                                return
                                            L60:
                                                r17 = r0
                                                if (r12 == 0) goto L75
                                                int r0 = r12.width
                                                int r9 = r9 - r0
                                                int r9 = r9 / 2
                                                float r0 = androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingWithLabel
                                                int r0 = r15.mo30roundToPx0680j_4(r0)
                                                int r0 = r3 - r0
                                                int r0 = r0 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r12, r9, r0)
                                            L75:
                                                if (r10 != 0) goto L81
                                                r0 = 0
                                                int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
                                                if (r0 != 0) goto L7e
                                                r9 = 1
                                                goto L7f
                                            L7e:
                                                r9 = 0
                                            L7f:
                                                if (r9 != 0) goto L85
                                            L81:
                                                int r14 = r14 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r7, r6, r14)
                                            L85:
                                                int r3 = r3 + r2
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r5, r4, r3)
                                                int r11 = r11 + r2
                                                r0 = r17
                                                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r0, r8, r11)
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1.invoke(androidx.compose.ui.layout.Placeable$PlacementScope):void");
                                        }
                                    });
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
    }

    static {
        float f = NavigationBarTokens.ActiveIndicatorHeight;
        int i = Dp.$r8$clinit;
        NavigationBarItemHorizontalPadding = 8;
        NavigationBarItemVerticalPadding = 16;
        float f2 = NavigationBarTokens.ActiveIndicatorWidth;
        float f3 = NavigationBarTokens.IconSize;
        float f4 = 2;
        IndicatorHorizontalPadding = (f2 - f3) / f4;
        IndicatorVerticalPadding = (NavigationBarTokens.ActiveIndicatorHeight - f3) / f4;
        IndicatorVerticalOffset = 12;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void NavigationBarItem(final androidx.compose.foundation.layout.RowScope r30, final boolean r31, final kotlin.jvm.functions.Function0 r32, final kotlin.jvm.functions.Function2 r33, androidx.compose.ui.Modifier r34, boolean r35, kotlin.jvm.functions.Function2 r36, boolean r37, androidx.compose.material3.NavigationBarItemColors r38, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r39, androidx.compose.runtime.Composer r40, final int r41, final int r42) {
        /*
            Method dump skipped, instruction units count: 1025
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.NavigationBarKt.NavigationBarItem(androidx.compose.foundation.layout.RowScope, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.NavigationBarItemColors, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void NavigationBarItemBaselineLayout(Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z, float f, Composer composer, int i) {
        int i2;
        boolean z2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(591111291);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(function22) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changed(function23) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImpl.changed(function24) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImpl.changed(z) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerImpl.changed(f) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 374491) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(f, function24, z, 0);
            composerImpl.startReplaceableGroup(-1323940314);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
            boolean z3 = composerImpl.applier instanceof Applier;
            if (!z3) {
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
            _UtilKt.m659setimpl(composerImpl, anonymousClass2, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            _UtilKt.m659setimpl(composerImpl, density, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), composerImpl, 2058660585, 1170727090);
            function2.invoke(composerImpl, Integer.valueOf(i3 & 14));
            composerImpl.startReplaceableGroup(-311736667);
            if (f > 0.0f) {
                function22.invoke(composerImpl, Integer.valueOf((i3 >> 3) & 14));
            }
            composerImpl.end(false);
            Modifier modifierLayoutId = LayoutKt.layoutId("icon");
            composerImpl.startReplaceableGroup(733328855);
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(biasAlignment, false, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierLayoutId);
            if (!z3) {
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
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585, -2137368960);
            composerImpl.startReplaceableGroup(-1237554120);
            function23.invoke(composerImpl, Integer.valueOf((i3 >> 6) & 14));
            composerImpl.end(false);
            composerImpl.end(false);
            composerImpl.end(false);
            boolean z4 = true;
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, true, false, false);
            if (function24 != null) {
                Modifier modifierM679paddingVpY3zN4$default = Sui.m679paddingVpY3zN4$default(ClipKt.alpha(LayoutKt.layoutId("label"), z ? 1.0f : f), NavigationBarItemHorizontalPadding / 2, 0.0f, 2);
                composerImpl.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(biasAlignment, false, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                Density density3 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection3 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf3 = LayoutKt.materializerOf(modifierM679paddingVpY3zN4$default);
                if (!z3) {
                    _UtilKt.invalidApplier();
                    throw null;
                }
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(shapesKt$LocalShapes$1);
                } else {
                    composerImpl.useNode();
                }
                z2 = false;
                composerImpl.reusing = false;
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf3, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRememberBoxMeasurePolicy2, anonymousClass1, composerImpl, density3, anonymousClass12, composerImpl, layoutDirection3, anonymousClass13, composerImpl, viewConfiguration3, anonymousClass14, composerImpl), composerImpl, 2058660585, -2137368960);
                composerImpl.startReplaceableGroup(359627658);
                function24.invoke(composerImpl, Integer.valueOf((i3 >> 9) & 14));
                composerImpl.end(false);
                composerImpl.end(false);
                composerImpl.end(false);
                z4 = true;
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, true, false, false);
            } else {
                z2 = false;
            }
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z2, z2, z4, z2);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AnonymousClass3(function2, function22, function23, function24, z, f, i, 0);
    }

    /* JADX INFO: renamed from: androidx.compose.material3.NavigationBarKt$NavigationBarItemBaselineLayout$3, reason: invalid class name */
    public final class AnonymousClass3 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ boolean $alwaysShowLabel;
        public final /* synthetic */ float $animationProgress;
        public final /* synthetic */ Function2 $icon;
        public final /* synthetic */ Function2 $indicator;
        public final /* synthetic */ Function2 $indicatorRipple;
        public final /* synthetic */ Function2 $label;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z, float f, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$indicatorRipple = function2;
            this.$indicator = function22;
            this.$icon = function23;
            this.$label = function24;
            this.$alwaysShowLabel = z;
            this.$animationProgress = f;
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
            int i3 = this.$$changed;
            switch (i2) {
                case 0:
                    NavigationBarKt.NavigationBarItemBaselineLayout(this.$indicatorRipple, this.$indicator, this.$icon, this.$label, this.$alwaysShowLabel, this.$animationProgress, composer, i3 | 1);
                    break;
                default:
                    NavigationRailKt.NavigationRailItemBaselineLayout(this.$indicatorRipple, this.$indicator, this.$icon, this.$label, this.$alwaysShowLabel, this.$animationProgress, composer, i3 | 1);
                    break;
            }
        }
    }
}
