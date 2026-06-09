package okhttp3.internal;

import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda1 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Util$$ExternalSyntheticLambda1(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 1:
                return Utf8.coerceIn(((Rgb) obj).oetfOrig.invoke(d), r1.min, r1.max);
            default:
                return ((Rgb) obj).eotfOrig.invoke(Utf8.coerceIn(d, r1.min, r1.max));
        }
    }
}
