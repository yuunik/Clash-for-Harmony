package net.lingala.zip4j.crypto;

import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UnsignedKt;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlinx.coroutines.flow.SharingConfig;
import net.lingala.zip4j.crypto.engine.AESEngine;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes.dex */
public final class AESEncrypter implements Encrypter {
    public AESEngine aesEngine;
    public final byte[] counterBlock;
    public byte[] derivedPasswordVerifier;
    public boolean finished;
    public final byte[] iv;
    public SharingConfig mac;
    public byte[] saltBytes;
    public final SecureRandom random = new SecureRandom();
    public int nonce = 1;
    public int loopCount = 0;

    public AESEncrypter(char[] cArr, int i) throws ZipException {
        int i2 = 0;
        if (cArr == null || cArr.length == 0) {
            throw new ZipException("input password is empty or null");
        }
        if (i != 1 && i != 3) {
            throw new ZipException("Invalid AES key strength");
        }
        this.finished = false;
        this.counterBlock = new byte[16];
        this.iv = new byte[16];
        int saltLength = KVariance$EnumUnboxingLocalUtility.getSaltLength(i);
        if (saltLength != 8 && saltLength != 16) {
            throw new ZipException("invalid salt size, cannot generate salt");
        }
        int i3 = saltLength == 8 ? 2 : 4;
        byte[] bArr = new byte[saltLength];
        for (int i4 = 0; i4 < i3; i4++) {
            int iNextInt = this.random.nextInt();
            int i5 = i4 * 4;
            bArr[i5] = (byte) (iNextInt >> 24);
            bArr[i5 + 1] = (byte) (iNextInt >> 16);
            bArr[i5 + 2] = (byte) (iNextInt >> 8);
            bArr[i5 + 3] = (byte) iNextInt;
        }
        this.saltBytes = bArr;
        int keyLength = KVariance$EnumUnboxingLocalUtility.getKeyLength(i);
        int macLength = KVariance$EnumUnboxingLocalUtility.getMacLength(i);
        int i6 = keyLength + macLength;
        int i7 = i6 + 2;
        byte[] bArrConvertCharArrayToByteArray = UnsignedKt.convertCharArrayToByteArray(cArr);
        String str = "HmacSHA1";
        SharingConfig sharingConfig = new SharingConfig("HmacSHA1");
        try {
            ((Mac) sharingConfig.upstream).init(new SecretKeySpec(bArrConvertCharArrayToByteArray, (String) sharingConfig.onBufferOverflow));
            int i8 = i7 == 0 ? sharingConfig.extraBufferCapacity : i7;
            int i9 = sharingConfig.extraBufferCapacity;
            int i10 = (i8 / i9) + (i8 % i9 > 0 ? 1 : 0);
            int i11 = i8 - ((i10 - 1) * i9);
            byte[] bArr2 = new byte[i10 * i9];
            int i12 = 0;
            int i13 = 1;
            while (i13 <= i10) {
                int i14 = sharingConfig.extraBufferCapacity;
                int i15 = i10;
                byte[] bArr3 = new byte[i14];
                String str2 = str;
                byte[] bArrDoFinal = new byte[saltLength + 4];
                int i16 = macLength;
                System.arraycopy(bArr, 0, bArrDoFinal, 0, saltLength);
                bArrDoFinal[saltLength] = (byte) (i13 / 16777216);
                byte[] bArr4 = bArr;
                bArrDoFinal[saltLength + 1] = (byte) (i13 / 65536);
                bArrDoFinal[saltLength + 2] = (byte) (i13 / 256);
                bArrDoFinal[saltLength + 3] = (byte) i13;
                for (int i17 = 0; i17 < 1000; i17++) {
                    if (((ByteArrayOutputStream) sharingConfig.context).size() > 0) {
                        sharingConfig.doMacUpdate();
                    }
                    bArrDoFinal = ((Mac) sharingConfig.upstream).doFinal(bArrDoFinal);
                    int i18 = 0;
                    while (i18 < i14) {
                        bArr3[i18] = (byte) (bArr3[i18] ^ bArrDoFinal[i18]);
                        i18++;
                        saltLength = saltLength;
                    }
                }
                int i19 = i12;
                System.arraycopy(bArr3, 0, bArr2, i19, i14);
                i12 = i19 + i9;
                i13++;
                i10 = i15;
                str = str2;
                i2 = 0;
                macLength = i16;
                bArr = bArr4;
                saltLength = saltLength;
            }
            int i20 = macLength;
            int i21 = i2;
            String str3 = str;
            if (i11 < i9) {
                byte[] bArr5 = new byte[i8];
                System.arraycopy(bArr2, i21, bArr5, i21, i8);
                bArr2 = bArr5;
            }
            if (bArr2.length != i7) {
                throw new ZipException(String.format("Derived Key invalid for Key Length [%d] MAC Length [%d]", Integer.valueOf(keyLength), Integer.valueOf(i20)));
            }
            byte[] bArr6 = new byte[2];
            System.arraycopy(bArr2, i6, bArr6, i21, 2);
            this.derivedPasswordVerifier = bArr6;
            byte[] bArr7 = new byte[keyLength];
            System.arraycopy(bArr2, i21, bArr7, i21, keyLength);
            this.aesEngine = new AESEngine(bArr7);
            byte[] bArr8 = new byte[i20];
            System.arraycopy(bArr2, keyLength, bArr8, i21, i20);
            SharingConfig sharingConfig2 = new SharingConfig(str3);
            try {
                ((Mac) sharingConfig2.upstream).init(new SecretKeySpec(bArr8, (String) sharingConfig2.onBufferOverflow));
                this.mac = sharingConfig2;
            } catch (InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (InvalidKeyException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // net.lingala.zip4j.crypto.Encrypter
    public final int encryptData(byte[] bArr, int i, int i2) throws ZipException {
        int[] iArr;
        int i3;
        if (this.finished) {
            throw new ZipException("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)");
        }
        char c = 1;
        if (i2 % 16 != 0) {
            this.finished = true;
        }
        int i4 = i;
        while (true) {
            int i5 = i + i2;
            if (i4 >= i5) {
                return i2;
            }
            int i6 = i4 + 16;
            this.loopCount = i6 <= i5 ? 16 : i5 - i4;
            int i7 = this.nonce;
            byte[] bArr2 = this.iv;
            bArr2[0] = (byte) i7;
            bArr2[c] = (byte) (i7 >> 8);
            bArr2[2] = (byte) (i7 >> 16);
            bArr2[3] = (byte) (i7 >> 24);
            for (int i8 = 4; i8 <= 15; i8++) {
                bArr2[i8] = 0;
            }
            AESEngine aESEngine = this.aesEngine;
            int[][] iArr2 = aESEngine.workingKey;
            if (iArr2 == null) {
                throw new ZipException("AES engine not initialised");
            }
            if (16 > bArr2.length) {
                throw new ZipException("input buffer too short");
            }
            byte[] bArr3 = this.counterBlock;
            if (16 > bArr3.length) {
                throw new ZipException("output buffer too short");
            }
            int i9 = ((bArr2[c] & 255) << 8) | (bArr2[0] & 255) | ((bArr2[2] & 255) << 16) | (bArr2[3] << 24);
            int i10 = ((bArr2[5] & 255) << 8) | (bArr2[4] & 255) | ((bArr2[6] & 255) << 16) | (bArr2[7] << 24);
            int i11 = (bArr2[8] & 255) | ((bArr2[9] & 255) << 8) | ((bArr2[10] & 255) << 16) | (bArr2[11] << 24);
            int i12 = ((bArr2[14] & 255) << 16) | (bArr2[12] & 255) | ((bArr2[13] & 255) << 8) | (bArr2[15] << 24);
            int[] iArr3 = iArr2[0];
            aESEngine.C0 = i9 ^ iArr3[0];
            aESEngine.C1 = i10 ^ iArr3[1];
            aESEngine.C2 = iArr3[2] ^ i11;
            aESEngine.C3 = i12 ^ iArr3[3];
            int i13 = 1;
            while (true) {
                int i14 = aESEngine.rounds - 1;
                iArr = AESEngine.T0;
                if (i13 >= i14) {
                    break;
                }
                int i15 = aESEngine.C0;
                int i16 = iArr[i15 & 255];
                int i17 = aESEngine.C1;
                int i18 = iArr[(i17 >> 8) & 255];
                int i19 = i16 ^ ((i18 << (-24)) | (i18 >>> 24));
                int i20 = aESEngine.C2;
                int i21 = iArr[(i20 >> 16) & 255];
                int i22 = i19 ^ ((i21 << (-16)) | (i21 >>> 16));
                int i23 = aESEngine.C3;
                int i24 = iArr[(i23 >> 24) & 255];
                int i25 = i22 ^ ((i24 << (-8)) | (i24 >>> 8));
                int[] iArr4 = iArr2[i13];
                int i26 = i25 ^ iArr4[0];
                int i27 = iArr[i17 & 255];
                int i28 = i6;
                int i29 = iArr[(i20 >> 8) & 255];
                int i30 = ((i29 << (-24)) | (i29 >>> 24)) ^ i27;
                int i31 = iArr[(i23 >> 16) & 255];
                int i32 = i30 ^ ((i31 << (-16)) | (i31 >>> 16));
                int i33 = iArr[(i15 >> 24) & 255];
                int i34 = (i32 ^ ((i33 << (-8)) | (i33 >>> 8))) ^ iArr4[1];
                int i35 = iArr[i20 & 255];
                int i36 = iArr[(i23 >> 8) & 255];
                int i37 = ((i36 << (-24)) | (i36 >>> 24)) ^ i35;
                int i38 = iArr[(i15 >> 16) & 255];
                int i39 = i37 ^ ((i38 << (-16)) | (i38 >>> 16));
                int i40 = iArr[(i17 >> 24) & 255];
                int i41 = (i39 ^ ((i40 << (-8)) | (i40 >>> 8))) ^ iArr4[2];
                int i42 = iArr[i23 & 255];
                int i43 = iArr[(i15 >> 8) & 255];
                int i44 = ((i43 << (-24)) | (i43 >>> 24)) ^ i42;
                int i45 = iArr[(i17 >> 16) & 255];
                int i46 = i44 ^ ((i45 << (-16)) | (i45 >>> 16));
                int i47 = iArr[(i20 >> 24) & 255];
                int i48 = i13 + 1;
                int i49 = (i46 ^ ((i47 << (-8)) | (i47 >>> 8))) ^ iArr4[3];
                int i50 = iArr[i26 & 255];
                int i51 = iArr[(i34 >> 8) & 255];
                int i52 = i50 ^ ((i51 << (-24)) | (i51 >>> 24));
                int i53 = iArr[(i41 >> 16) & 255];
                int i54 = i52 ^ ((i53 << (-16)) | (i53 >>> 16));
                int i55 = iArr[(i49 >> 24) & 255];
                int i56 = i54 ^ ((i55 << (-8)) | (i55 >>> 8));
                int[] iArr5 = iArr2[i48];
                aESEngine.C0 = i56 ^ iArr5[0];
                int i57 = iArr[i34 & 255];
                int i58 = iArr[(i41 >> 8) & 255];
                int i59 = i57 ^ ((i58 << (-24)) | (i58 >>> 24));
                int i60 = iArr[(i49 >> 16) & 255];
                int i61 = i59 ^ ((i60 << (-16)) | (i60 >>> 16));
                int i62 = iArr[(i26 >> 24) & 255];
                aESEngine.C1 = (i61 ^ ((i62 << (-8)) | (i62 >>> 8))) ^ iArr5[1];
                int i63 = iArr[i41 & 255];
                int i64 = iArr[(i49 >> 8) & 255];
                int i65 = i63 ^ ((i64 << (-24)) | (i64 >>> 24));
                int i66 = iArr[(i26 >> 16) & 255];
                int i67 = i65 ^ ((i66 << (-16)) | (i66 >>> 16));
                int i68 = iArr[(i34 >> 24) & 255];
                aESEngine.C2 = (i67 ^ ((i68 << (-8)) | (i68 >>> 8))) ^ iArr5[2];
                int i69 = iArr[i49 & 255];
                int i70 = iArr[(i26 >> 8) & 255];
                int i71 = iArr[(i34 >> 16) & 255];
                int i72 = iArr[(i41 >> 24) & 255];
                i13 = i48 + 1;
                aESEngine.C3 = (((i72 << (-8)) | (i72 >>> 8)) ^ ((i69 ^ ((i70 << (-24)) | (i70 >>> 24))) ^ ((i71 << (-16)) | (i71 >>> 16)))) ^ iArr5[3];
                i6 = i28;
            }
            int i73 = i6;
            int i74 = aESEngine.C0;
            int i75 = iArr[i74 & 255];
            int i76 = aESEngine.C1;
            int i77 = iArr[(i76 >> 8) & 255];
            int i78 = i75 ^ ((i77 << (-24)) | (i77 >>> 24));
            int i79 = aESEngine.C2;
            int i80 = iArr[(i79 >> 16) & 255];
            int i81 = i78 ^ ((i80 << (-16)) | (i80 >>> 16));
            int i82 = aESEngine.C3;
            int i83 = iArr[(i82 >> 24) & 255];
            int i84 = i81 ^ ((i83 << (-8)) | (i83 >>> 8));
            int[] iArr6 = iArr2[i13];
            int i85 = i84 ^ iArr6[0];
            int i86 = iArr[i76 & 255];
            int i87 = iArr[(i79 >> 8) & 255];
            int i88 = i86 ^ ((i87 << (-24)) | (i87 >>> 24));
            int i89 = iArr[(i82 >> 16) & 255];
            int i90 = i88 ^ ((i89 << (-16)) | (i89 >>> 16));
            int i91 = iArr[(i74 >> 24) & 255];
            int i92 = (i90 ^ ((i91 << (-8)) | (i91 >>> 8))) ^ iArr6[1];
            int i93 = iArr[i79 & 255];
            int i94 = iArr[(i82 >> 8) & 255];
            int i95 = i93 ^ ((i94 << (-24)) | (i94 >>> 24));
            int i96 = iArr[(i74 >> 16) & 255];
            int i97 = i95 ^ ((i96 << (-16)) | (i96 >>> 16));
            int i98 = iArr[(i76 >> 24) & 255];
            int i99 = (i97 ^ ((i98 << (-8)) | (i98 >>> 8))) ^ iArr6[2];
            int i100 = iArr[i82 & 255];
            int i101 = iArr[(i74 >> 8) & 255];
            int i102 = iArr[(i76 >> 16) & 255];
            int i103 = (((i101 << (-24)) | (i101 >>> 24)) ^ i100) ^ ((i102 << (-16)) | (i102 >>> 16));
            int i104 = iArr[(i79 >> 24) & 255];
            int i105 = (i103 ^ ((i104 << (-8)) | (i104 >>> 8))) ^ iArr6[3];
            byte[] bArr4 = AESEngine.S;
            int i106 = (((bArr4[i85 & 255] & 255) ^ ((bArr4[(i92 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i99 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i105 >> 24) & 255] << 24);
            int[] iArr7 = iArr2[i13 + 1];
            int i107 = i106 ^ iArr7[0];
            aESEngine.C0 = i107;
            int i108 = ((((bArr4[i92 & 255] & 255) ^ ((bArr4[(i99 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i105 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i85 >> 24) & 255] << 24)) ^ iArr7[1];
            aESEngine.C1 = i108;
            int i109 = ((((bArr4[i99 & 255] & 255) ^ ((bArr4[(i105 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i85 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i92 >> 24) & 255] << 24)) ^ iArr7[2];
            aESEngine.C2 = i109;
            int i110 = ((((bArr4[i105 & 255] & 255) ^ ((bArr4[(i85 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i92 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i99 >> 24) & 255] << 24)) ^ iArr7[3];
            aESEngine.C3 = i110;
            bArr3[0] = (byte) i107;
            bArr3[1] = (byte) (i107 >> 8);
            bArr3[2] = (byte) (i107 >> 16);
            bArr3[3] = (byte) (i107 >> 24);
            bArr3[4] = (byte) i108;
            bArr3[5] = (byte) (i108 >> 8);
            bArr3[6] = (byte) (i108 >> 16);
            bArr3[7] = (byte) (i108 >> 24);
            bArr3[8] = (byte) i109;
            bArr3[9] = (byte) (i109 >> 8);
            bArr3[10] = (byte) (i109 >> 16);
            bArr3[11] = (byte) (i109 >> 24);
            bArr3[12] = (byte) i110;
            bArr3[13] = (byte) (i110 >> 8);
            bArr3[14] = (byte) (i110 >> 16);
            bArr3[15] = (byte) (i110 >> 24);
            int i111 = 0;
            while (true) {
                i3 = this.loopCount;
                if (i111 >= i3) {
                    break;
                }
                int i112 = i4 + i111;
                bArr[i112] = (byte) (bArr[i112] ^ bArr3[i111]);
                i111++;
            }
            SharingConfig sharingConfig = this.mac;
            sharingConfig.getClass();
            try {
                if (((ByteArrayOutputStream) sharingConfig.context).size() + i3 > 4096) {
                    sharingConfig.doMacUpdate();
                }
                ((ByteArrayOutputStream) sharingConfig.context).write(bArr, i4, i3);
                this.nonce++;
                c = 1;
                i4 = i73;
            } catch (IllegalStateException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
