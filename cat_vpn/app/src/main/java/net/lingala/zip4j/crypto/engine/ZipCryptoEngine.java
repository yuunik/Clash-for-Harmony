package net.lingala.zip4j.crypto.engine;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class ZipCryptoEngine {
    public static final int[] CRC_TABLE = new int[256];
    public final int[] keys = new int[3];

    static {
        for (int i = 0; i < 256; i++) {
            int i2 = i;
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = i2 & 1;
                i2 >>>= 1;
                if (i4 == 1) {
                    i2 ^= -306674912;
                }
            }
            CRC_TABLE[i] = i2;
        }
    }

    public final void initKeys(char[] cArr) {
        int[] iArr = this.keys;
        iArr[0] = 305419896;
        iArr[1] = 591751049;
        iArr[2] = 878082192;
        for (byte b : UnsignedKt.convertCharArrayToByteArray(cArr)) {
            updateKeys((byte) (b & 255));
        }
    }

    public final void updateKeys(byte b) {
        int[] iArr = this.keys;
        int i = iArr[0];
        int[] iArr2 = CRC_TABLE;
        int i2 = iArr2[(b ^ i) & 255] ^ (i >>> 8);
        iArr[0] = i2;
        int i3 = iArr[1] + (i2 & 255);
        iArr[1] = i3;
        int i4 = (i3 * 134775813) + 1;
        iArr[1] = i4;
        int i5 = iArr[2];
        iArr[2] = iArr2[(i5 ^ ((byte) (i4 >> 24))) & 255] ^ (i5 >>> 8);
    }
}
