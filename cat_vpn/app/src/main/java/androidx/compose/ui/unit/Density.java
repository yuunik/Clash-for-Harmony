package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Size;
import kotlin.ResultKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public interface Density {
    float getDensity();

    float getFontScale();

    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo30roundToPx0680j_4(float f) {
        float fMo36toPx0680j_4 = mo36toPx0680j_4(f);
        if (Float.isInfinite(fMo36toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return ResultKt.roundToInt(fMo36toPx0680j_4);
    }

    /* JADX INFO: renamed from: toDp-GaN1DYA */
    default float mo31toDpGaN1DYA(long j) {
        if (!TextUnitType.m475equalsimpl0(TextUnit.m472getTypeUIouoOA(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px".toString());
        }
        return getFontScale() * TextUnit.m473getValueimpl(j);
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo32toDpu2uoSUM(float f) {
        float density = f / getDensity();
        int i = Dp.$r8$clinit;
        return density;
    }

    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo34toDpSizekrfVVM(long j) {
        return (j > Size.Unspecified ? 1 : (j == Size.Unspecified ? 0 : -1)) != 0 ? _UtilKt.m646DpSizeYgX7TsA(mo32toDpu2uoSUM(Size.m214getWidthimpl(j)), mo32toDpu2uoSUM(Size.m212getHeightimpl(j))) : DpSize.Unspecified;
    }

    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo35toPxR2X_6o(long j) {
        if (!TextUnitType.m475equalsimpl0(TextUnit.m472getTypeUIouoOA(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px".toString());
        }
        return getDensity() * getFontScale() * TextUnit.m473getValueimpl(j);
    }

    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo36toPx0680j_4(float f) {
        return getDensity() * f;
    }

    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo37toSizeXkaWNTQ(long j) {
        int i = DpSize.$r8$clinit;
        if (j != DpSize.Unspecified) {
            return _UtilKt.Size(mo36toPx0680j_4(DpSize.m460getWidthD9Ej5fM(j)), mo36toPx0680j_4(DpSize.m459getHeightD9Ej5fM(j)));
        }
        int i2 = Size.$r8$clinit;
        return Size.Unspecified;
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo33toDpu2uoSUM(int i) {
        return i / getDensity();
    }
}
