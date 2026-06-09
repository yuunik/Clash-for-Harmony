package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class DecodeHelper {
    public Parcel parcel = Parcel.obtain();

    public DecodeHelper() {
    }

    public final int dataAvailable() {
        return this.parcel.dataAvail();
    }

    public final float decodeFloat() {
        return this.parcel.readFloat();
    }

    /* JADX INFO: renamed from: decodeTextUnit-XSAIIZE, reason: not valid java name */
    public final long m400decodeTextUnitXSAIIZE() {
        byte b = this.parcel.readByte();
        long j = b == 1 ? 4294967296L : b == 2 ? 8589934592L : 0L;
        return TextUnitType.m475equalsimpl0(j, 0L) ? TextUnit.Unspecified : _UtilKt.pack(decodeFloat(), j);
    }

    public final void encode(byte b) {
        this.parcel.writeByte(b);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX INFO: renamed from: encode--R2X_6o, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m401encodeR2X_6o(long r7) {
        /*
            r6 = this;
            long r0 = androidx.compose.ui.unit.TextUnit.m472getTypeUIouoOA(r7)
            r2 = 0
            boolean r4 = androidx.compose.ui.unit.TextUnitType.m475equalsimpl0(r0, r2)
            if (r4 == 0) goto Ld
            goto L27
        Ld:
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r4 = androidx.compose.ui.unit.TextUnitType.m475equalsimpl0(r0, r4)
            if (r4 == 0) goto L1a
            r0 = 1
            goto L28
        L1a:
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m475equalsimpl0(r0, r4)
            if (r0 == 0) goto L27
            r0 = 2
            goto L28
        L27:
            r0 = 0
        L28:
            r6.encode(r0)
            long r0 = androidx.compose.ui.unit.TextUnit.m472getTypeUIouoOA(r7)
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m475equalsimpl0(r0, r2)
            if (r0 != 0) goto L3c
            float r7 = androidx.compose.ui.unit.TextUnit.m473getValueimpl(r7)
            r6.encode(r7)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.DecodeHelper.m401encodeR2X_6o(long):void");
    }

    public DecodeHelper(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        this.parcel.unmarshall(bArrDecode, 0, bArrDecode.length);
        this.parcel.setDataPosition(0);
    }

    public final void encode(float f) {
        this.parcel.writeFloat(f);
    }
}
