package net.lingala.zip4j.io.outputstream;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.zip.CRC32;
import kotlin.UInt;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.Zip4jConfig;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.util.RawIO;

/* JADX INFO: loaded from: classes.dex */
public final class ZipOutputStream extends OutputStream {
    public CompressedOutputStream compressedOutputStream;
    public final CountingOutputStream countingOutputStream;
    public final CRC32 crc32;
    public boolean entryClosed;
    public FileHeader fileHeader;
    public final UInt.Companion fileHeaderFactory;
    public final RawIO headerWriter;
    public LocalFileHeader localFileHeader;
    public final char[] password;
    public final RawIO rawIO;
    public boolean streamClosed;
    public long uncompressedSizeForThisEntry;
    public final Zip4jConfig zip4jConfig;
    public final ZipModel zipModel;

    public ZipOutputStream(OutputStream outputStream, char[] cArr) {
        Zip4jConfig zip4jConfig = new Zip4jConfig();
        ZipModel zipModel = new ZipModel();
        this.fileHeaderFactory = new UInt.Companion();
        this.headerWriter = new RawIO(7);
        this.crc32 = new CRC32();
        this.rawIO = new RawIO(0);
        this.uncompressedSizeForThisEntry = 0L;
        this.entryClosed = true;
        this.countingOutputStream = new CountingOutputStream(outputStream);
        this.password = cArr;
        this.zip4jConfig = zip4jConfig;
        this.zipModel = zipModel;
        this.streamClosed = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033 A[Catch: all -> 0x00ce, TryCatch #1 {all -> 0x00ce, blocks: (B:6:0x001f, B:8:0x0026, B:10:0x002a, B:14:0x0037, B:18:0x0052, B:27:0x00aa, B:29:0x00b9, B:32:0x00c6, B:33:0x00cd, B:20:0x0061, B:22:0x0065, B:23:0x006c, B:25:0x0070, B:26:0x0077, B:13:0x0033), top: B:42:0x001f }] */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.lingala.zip4j.io.outputstream.ZipOutputStream.close():void");
    }

    public final void closeEntry() {
        this.compressedOutputStream.closeEntry();
        long j = this.compressedOutputStream.cipherOutputStream.zipEntryOutputStream.numberOfBytesWrittenForThisEntry;
        FileHeader fileHeader = this.fileHeader;
        fileHeader.compressedSize = j;
        LocalFileHeader localFileHeader = this.localFileHeader;
        localFileHeader.compressedSize = j;
        long j2 = this.uncompressedSizeForThisEntry;
        fileHeader.uncompressedSize = j2;
        localFileHeader.uncompressedSize = j2;
        boolean zEquals = !(fileHeader.isEncrypted && AnimationEndReason$EnumUnboxingLocalUtility.equals(fileHeader.encryptionMethod, 4)) ? true : AnimationEndReason$EnumUnboxingLocalUtility.equals(fileHeader.aesExtraDataRecord.aesVersion, 1);
        CRC32 crc32 = this.crc32;
        if (zEquals) {
            this.fileHeader.crc = crc32.getValue();
            this.localFileHeader.crc = crc32.getValue();
        }
        ZipModel zipModel = this.zipModel;
        zipModel.localFileHeaders.add(this.localFileHeader);
        ((List) zipModel.centralDirectory.values).add(this.fileHeader);
        LocalFileHeader localFileHeader2 = this.localFileHeader;
        if (localFileHeader2.dataDescriptorExists) {
            RawIO rawIO = this.headerWriter;
            rawIO.getClass();
            CountingOutputStream countingOutputStream = this.countingOutputStream;
            if (countingOutputStream == null) {
                throw new ZipException("input parameters is null, cannot write extended local header");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ((RawIO) rawIO.longBuff).writeIntLittleEndian(byteArrayOutputStream, (int) 134695760);
                RawIO rawIO2 = (RawIO) rawIO.longBuff;
                byte[] bArr = (byte[]) rawIO.shortBuff;
                long j3 = localFileHeader2.crc;
                rawIO2.getClass();
                RawIO.writeLongLittleEndian(bArr, j3);
                byteArrayOutputStream.write((byte[]) rawIO.shortBuff, 0, 4);
                if (localFileHeader2.writeCompressedSizeInZip64ExtraRecord) {
                    ((RawIO) rawIO.longBuff).writeLongLittleEndian(byteArrayOutputStream, localFileHeader2.compressedSize);
                    ((RawIO) rawIO.longBuff).writeLongLittleEndian(byteArrayOutputStream, localFileHeader2.uncompressedSize);
                } else {
                    RawIO rawIO3 = (RawIO) rawIO.longBuff;
                    byte[] bArr2 = (byte[]) rawIO.shortBuff;
                    long j4 = localFileHeader2.compressedSize;
                    rawIO3.getClass();
                    RawIO.writeLongLittleEndian(bArr2, j4);
                    byteArrayOutputStream.write((byte[]) rawIO.shortBuff, 0, 4);
                    RawIO rawIO4 = (RawIO) rawIO.longBuff;
                    byte[] bArr3 = (byte[]) rawIO.shortBuff;
                    long j5 = localFileHeader2.uncompressedSize;
                    rawIO4.getClass();
                    RawIO.writeLongLittleEndian(bArr3, j5);
                    byteArrayOutputStream.write((byte[]) rawIO.shortBuff, 0, 4);
                }
                countingOutputStream.write(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        this.uncompressedSizeForThisEntry = 0L;
        crc32.reset();
        this.compressedOutputStream.close();
        this.entryClosed = true;
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.streamClosed) {
            this.crc32.update(bArr, i, i2);
            this.compressedOutputStream.write(bArr, i, i2);
            this.uncompressedSizeForThisEntry += (long) i2;
            return;
        }
        throw new IOException("Stream is closed");
    }
}
