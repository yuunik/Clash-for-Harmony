package androidx.compose.animation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.draw.PainterModifierNode$measure$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntSize;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class SizeAnimationModifier extends LayoutModifierWithPassThroughIntrinsics {
    public final ParcelableSnapshotMutableState animData$delegate = _UtilKt.mutableStateOf$default(null);
    public final AnimationSpec animSpec;
    public Function2 listener;
    public final CoroutineScope scope;

    public final class AnimData {
        public final Animatable anim;
        public long startSize;

        public AnimData(Animatable animatable, long j) {
            this.anim = animatable;
            this.startSize = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) obj;
            return UnsignedKt.areEqual(this.anim, animData.anim) && IntSize.m467equalsimpl0(this.startSize, animData.startSize);
        }

        public final int hashCode() {
            int iHashCode = this.anim.hashCode() * 31;
            long j = this.startSize;
            int i = IntSize.$r8$clinit;
            return Long.hashCode(j) + iHashCode;
        }

        public final String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + ((Object) IntSize.m469toStringimpl(this.startSize)) + ')';
        }
    }

    public SizeAnimationModifier(FiniteAnimationSpec finiteAnimationSpec, CoroutineScope coroutineScope) {
        this.animSpec = finiteAnimationSpec;
        this.scope = coroutineScope;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(j);
        long jIntSize = UnsignedKt.IntSize(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.animData$delegate;
        AnimData animData = (AnimData) parcelableSnapshotMutableState.getValue();
        if (animData != null) {
            Animatable animatable = animData.anim;
            if (!IntSize.m467equalsimpl0(jIntSize, ((IntSize) animatable.targetValue$delegate.getValue()).packedValue)) {
                animData.startSize = ((IntSize) animatable.getValue()).packedValue;
                Sui.launch$default(this.scope, null, 0, new SizeAnimationModifier$animateTo$data$1$1(animData, jIntSize, this, null), 3);
            }
        } else {
            animData = new AnimData(new Animatable(new IntSize(jIntSize), VectorConvertersKt.IntSizeToVector, new IntSize(UnsignedKt.IntSize(1, 1)), 8, 0), jIntSize);
        }
        parcelableSnapshotMutableState.setValue(animData);
        long j2 = ((IntSize) animData.anim.getValue()).packedValue;
        return measureScope.layout((int) (j2 >> 32), IntSize.m468getHeightimpl(j2), EmptyMap.INSTANCE, new PainterModifierNode$measure$1(placeableMo333measureBRTryo0, 1));
    }
}
