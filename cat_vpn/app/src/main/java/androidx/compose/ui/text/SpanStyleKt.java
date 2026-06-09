package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class SpanStyleKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DefaultBackgroundColor;
    public static final long DefaultColor;
    public static final long DefaultFontSize = _UtilKt.getSp(14);
    public static final long DefaultLetterSpacing = _UtilKt.getSp(0);

    static {
        int i = Color.$r8$clinit;
        DefaultBackgroundColor = Color.Transparent;
        DefaultColor = Color.Black;
    }

    public static final Object lerpDiscrete(Object obj, Object obj2, float f) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    /* JADX INFO: renamed from: lerpTextUnitInheritable-C3pnCVY, reason: not valid java name */
    public static final long m422lerpTextUnitInheritableC3pnCVY(float f, long j, long j2) {
        if (_UtilKt.m657isUnspecifiedR2X_6o(j) || _UtilKt.m657isUnspecifiedR2X_6o(j2)) {
            return ((TextUnit) lerpDiscrete(new TextUnit(j), new TextUnit(j2), f)).packedValue;
        }
        if (!((_UtilKt.m657isUnspecifiedR2X_6o(j) || _UtilKt.m657isUnspecifiedR2X_6o(j2)) ? false : true)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        if (TextUnitType.m475equalsimpl0(TextUnit.m472getTypeUIouoOA(j), TextUnit.m472getTypeUIouoOA(j2))) {
            return _UtilKt.pack(Utf8.lerp(TextUnit.m473getValueimpl(j), TextUnit.m473getValueimpl(j2), f), TextUnit.m471getRawTypeimpl(j));
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) TextUnitType.m476toStringimpl(TextUnit.m472getTypeUIouoOA(j))) + " and " + ((Object) TextUnitType.m476toStringimpl(TextUnit.m472getTypeUIouoOA(j2)))).toString());
    }
}
