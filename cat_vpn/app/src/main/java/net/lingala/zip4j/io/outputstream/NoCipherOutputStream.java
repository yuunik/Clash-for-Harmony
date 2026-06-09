package net.lingala.zip4j.io.outputstream;

import androidx.compose.ui.platform.WeakCache;
import java.io.IOException;
import kotlin.UInt;
import kotlin.UnsignedKt;
import net.lingala.zip4j.crypto.Encrypter;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes.dex */
public final class NoCipherOutputStream extends CipherOutputStream {
    public final /* synthetic */ int $r8$classId = 0;

    public NoCipherOutputStream(ZipEntryOutputStream zipEntryOutputStream, ZipParameters zipParameters) {
        super(zipEntryOutputStream, zipParameters, null);
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream
    public final Encrypter initializeEncrypter(ZipParameters zipParameters, char[] cArr) throws IOException {
        switch (this.$r8$classId) {
            case 0:
                return new UInt.Companion();
            default:
                WeakCache weakCache = new WeakCache(cArr, zipParameters.writeExtendedLocalFileHeader ? (UnsignedKt.epochToExtendedDosTime(zipParameters.lastModifiedFileTime) & 65535) << 16 : zipParameters.entryCRC);
                byte[] bArr = (byte[]) weakCache.referenceQueue;
                ZipEntryOutputStream zipEntryOutputStream = this.zipEntryOutputStream;
                zipEntryOutputStream.getClass();
                zipEntryOutputStream.write(bArr, 0, bArr.length);
                return weakCache;
        }
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        switch (this.$r8$classId) {
            case 1:
                write(new byte[]{(byte) i});
                break;
            default:
                super.write(i);
                break;
        }
    }

    public NoCipherOutputStream(ZipEntryOutputStream zipEntryOutputStream, ZipParameters zipParameters, char[] cArr) {
        super(zipEntryOutputStream, zipParameters, cArr);
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        switch (this.$r8$classId) {
            case 1:
                write(bArr, 0, bArr.length);
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // net.lingala.zip4j.io.outputstream.CipherOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        switch (this.$r8$classId) {
            case 1:
                super.write(bArr, i, i2);
                break;
            default:
                super.write(bArr, i, i2);
                break;
        }
    }
}
