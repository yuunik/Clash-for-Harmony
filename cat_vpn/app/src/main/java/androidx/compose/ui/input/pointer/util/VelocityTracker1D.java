package androidx.compose.ui.input.pointer.util;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.startup.StartupException;

/* JADX INFO: loaded from: classes.dex */
public final class VelocityTracker1D {
    public int index;
    public final int minSampleSize;
    public final DataPointAtTime[] samples;
    public final boolean isDataDifferential = false;
    public final int strategy = 1;

    public VelocityTracker1D() {
        int i;
        int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(1);
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                throw new StartupException();
            }
            i = 2;
        }
        this.minSampleSize = i;
        DataPointAtTime[] dataPointAtTimeArr = new DataPointAtTime[20];
        for (int i2 = 0; i2 < 20; i2++) {
            dataPointAtTimeArr[i2] = null;
        }
        this.samples = dataPointAtTimeArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float calculateVelocity() {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.util.VelocityTracker1D.calculateVelocity():float");
    }
}
