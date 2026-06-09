package androidx.compose.foundation.layout;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.AndroidCursorHandle_androidKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class BoxKt {
    public static final BoxKt$boxMeasurePolicy$1 DefaultBoxMeasurePolicy = new BoxKt$boxMeasurePolicy$1(Alignment.Companion.TopStart, false);
    public static final BoxKt$EmptyBoxMeasurePolicy$1 EmptyBoxMeasurePolicy = BoxKt$EmptyBoxMeasurePolicy$1.INSTANCE;

    public static final void Box(Modifier modifier, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-211209833);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if ((i2 & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceableGroup(-1323940314);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifier);
            int i4 = (((((i2 << 3) & 112) | 384) << 9) & 7168) | 6;
            if (!(composerImpl.applier instanceof Applier)) {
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
            _UtilKt.m659setimpl(composerImpl, EmptyBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            composableLambdaImplMaterializerOf.invoke(_BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, Integer.valueOf((i4 >> 3) & 112));
            composerImpl.startReplaceableGroup(2058660585);
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AnonymousClass3(modifier, i, i3);
    }

    public static final void access$placeInBox(Placeable.PlacementScope placementScope, Placeable placeable, Measurable measurable, LayoutDirection layoutDirection, int i, int i2, Alignment alignment) {
        Alignment alignment2;
        BoxChildData boxChildData = getBoxChildData(measurable);
        if (boxChildData != null && (alignment2 = boxChildData.alignment) != null) {
            alignment = alignment2;
        }
        long jM177alignKFBX0sM = ((BiasAlignment) alignment).m177alignKFBX0sM(UnsignedKt.IntSize(placeable.width, placeable.height), UnsignedKt.IntSize(i, i2), layoutDirection);
        placementScope.getClass();
        Placeable.PlacementScope.m345place70tqf50(placeable, jM177alignKFBX0sM, 0.0f);
    }

    public static final BoxChildData getBoxChildData(Measurable measurable) {
        Object parentData = measurable.getParentData();
        if (parentData instanceof BoxChildData) {
            return (BoxChildData) parentData;
        }
        return null;
    }

    public static final MeasurePolicy rememberBoxMeasurePolicy(Alignment alignment, boolean z, Composer composer) {
        MeasurePolicy measurePolicy;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(56522820);
        if (!UnsignedKt.areEqual(alignment, Alignment.Companion.TopStart) || z) {
            Boolean boolValueOf = Boolean.valueOf(z);
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(boolValueOf) | composerImpl.changed(alignment);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new BoxKt$boxMeasurePolicy$1(alignment, z);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            measurePolicy = (MeasurePolicy) objNextSlot;
        } else {
            measurePolicy = DefaultBoxMeasurePolicy;
        }
        composerImpl.end(false);
        return measurePolicy;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.BoxKt$Box$3, reason: invalid class name */
    public final class AnonymousClass3 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ Modifier $modifier;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(Modifier modifier, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$modifier = modifier;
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
            Modifier modifier = this.$modifier;
            int i3 = this.$$changed;
            switch (i2) {
                case 0:
                    BoxKt.Box(modifier, composer, i3 | 1);
                    break;
                default:
                    AndroidCursorHandle_androidKt.DefaultCursorHandle(modifier, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
            }
        }
    }
}
