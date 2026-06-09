package net.lingala.zip4j.io.outputstream;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.crypto.Mac;
import kotlinx.coroutines.flow.SharingConfig;
import net.lingala.zip4j.crypto.AESEncrypter;
import net.lingala.zip4j.crypto.Encrypter;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes.dex */
public final class AesCipherOutputStream extends CipherOutputStream {
    public final byte[] pendingBuffer;
    public int pendingBufferLength;

    public AesCipherOutputStream(ZipEntryOutputStream zipEntryOutputStream, ZipParameters zipParameters, char[] cArr) {
        super(zipEntryOutputStream, zipParameters, cArr);
        this.pendingBuffer = new byte[16];
        this.pendingBufferLength = 0;
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream
    public final void closeEntry() throws IOException {
        int i = this.pendingBufferLength;
        if (i != 0) {
            super.write(this.pendingBuffer, 0, i);
            this.pendingBufferLength = 0;
        }
        SharingConfig sharingConfig = ((AESEncrypter) this.encrypter).mac;
        if (((ByteArrayOutputStream) sharingConfig.context).size() > 0) {
            sharingConfig.doMacUpdate();
        }
        byte[] bArr = new byte[10];
        System.arraycopy(((Mac) sharingConfig.upstream).doFinal(), 0, bArr, 0, 10);
        ZipEntryOutputStream zipEntryOutputStream = this.zipEntryOutputStream;
        zipEntryOutputStream.getClass();
        zipEntryOutputStream.write(bArr, 0, 10);
        super.closeEntry();
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream
    public final Encrypter initializeEncrypter(ZipParameters zipParameters, char[] cArr) throws IOException {
        AESEncrypter aESEncrypter = new AESEncrypter(cArr, zipParameters.aesKeyStrength);
        byte[] bArr = aESEncrypter.saltBytes;
        ZipEntryOutputStream zipEntryOutputStream = this.zipEntryOutputStream;
        zipEntryOutputStream.getClass();
        zipEntryOutputStream.write(bArr, 0, bArr.length);
        byte[] bArr2 = aESEncrypter.derivedPasswordVerifier;
        zipEntryOutputStream.getClass();
        zipEntryOutputStream.write(bArr2, 0, bArr2.length);
        return aESEncrypter;
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.pendingBufferLength;
        int i5 = 16 - i4;
        byte[] bArr2 = this.pendingBuffer;
        if (i2 < i5) {
            System.arraycopy(bArr, i, bArr2, i4, i2);
            this.pendingBufferLength += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i4, 16 - i4);
        super.write(bArr2, 0, bArr2.length);
        int i6 = 16 - this.pendingBufferLength;
        int i7 = i2 - i6;
        this.pendingBufferLength = 0;
        if (i7 != 0 && (i3 = i7 % 16) != 0) {
            System.arraycopy(bArr, (i7 + i6) - i3, bArr2, 0, i3);
            this.pendingBufferLength = i3;
            i7 -= i3;
        }
        super.write(bArr, i6, i7);
    }
}
