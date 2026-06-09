package net.lingala.zip4j.util;

import androidx.activity.ComponentActivity$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.text.font.TypefaceResult;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.UnsignedKt;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.io.outputstream.CountingOutputStream;
import net.lingala.zip4j.io.outputstream.OutputStreamWithSplitZipSupport;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.model.EndOfCentralDirectoryRecord;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.Zip64EndOfCentralDirectoryLocator;
import net.lingala.zip4j.model.Zip64EndOfCentralDirectoryRecord;
import net.lingala.zip4j.model.ZipModel;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RawIO {
    public Object intBuff;
    public Object longBuff;
    public Object shortBuff;

    public RawIO(int i) {
        if (i != 1) {
            if (i != 7) {
                this.shortBuff = new byte[2];
                this.intBuff = new byte[4];
                this.longBuff = new byte[8];
            } else {
                this.longBuff = new RawIO(0);
                this.shortBuff = new byte[8];
                this.intBuff = new byte[4];
            }
        }
    }

    public static Zip64EndOfCentralDirectoryRecord buildZip64EndOfCentralDirectoryRecord(ZipModel zipModel, int i, long j) {
        List list;
        Zip64EndOfCentralDirectoryRecord zip64EndOfCentralDirectoryRecord = new Zip64EndOfCentralDirectoryRecord();
        zip64EndOfCentralDirectoryRecord.signature = 10;
        zip64EndOfCentralDirectoryRecord.sizeOfZip64EndCentralDirectoryRecord = 44L;
        WeakCache weakCache = zipModel.centralDirectory;
        if (weakCache != null && (list = (List) weakCache.values) != null && list.size() > 0) {
            FileHeader fileHeader = (FileHeader) ((List) weakCache.values).get(0);
            zip64EndOfCentralDirectoryRecord.versionMadeBy = fileHeader.versionMadeBy;
            zip64EndOfCentralDirectoryRecord.versionNeededToExtract = fileHeader.versionNeededToExtract;
        }
        EndOfCentralDirectoryRecord endOfCentralDirectoryRecord = zipModel.endOfCentralDirectoryRecord;
        zip64EndOfCentralDirectoryRecord.numberOfThisDisk = endOfCentralDirectoryRecord.numberOfThisDisk;
        zip64EndOfCentralDirectoryRecord.numberOfThisDiskStartOfCentralDirectory = endOfCentralDirectoryRecord.numberOfThisDiskStartOfCentralDir;
        long size = ((List) weakCache.values).size();
        zip64EndOfCentralDirectoryRecord.totalNumberOfEntriesInCentralDirectoryOnThisDisk = size;
        zip64EndOfCentralDirectoryRecord.totalNumberOfEntriesInCentralDirectory = size;
        zip64EndOfCentralDirectoryRecord.sizeOfCentralDirectory = i;
        zip64EndOfCentralDirectoryRecord.offsetStartCentralDirectoryWRTStartDiskNumber = j;
        return zip64EndOfCentralDirectoryRecord;
    }

    public static void processHeaderData(ZipModel zipModel, CountingOutputStream countingOutputStream) {
        if (countingOutputStream instanceof OutputStreamWithSplitZipSupport) {
            zipModel.endOfCentralDirectoryRecord.offsetOfStartOfCentralDirectory = countingOutputStream.numberOfBytesWritten;
            countingOutputStream.getClass();
        }
        boolean z = zipModel.isZip64Format;
        EndOfCentralDirectoryRecord endOfCentralDirectoryRecord = zipModel.endOfCentralDirectoryRecord;
        if (z) {
            if (zipModel.zip64EndOfCentralDirectoryRecord == null) {
                zipModel.zip64EndOfCentralDirectoryRecord = new Zip64EndOfCentralDirectoryRecord();
            }
            if (zipModel.zip64EndOfCentralDirectoryLocator == null) {
                zipModel.zip64EndOfCentralDirectoryLocator = new Zip64EndOfCentralDirectoryLocator();
            }
            zipModel.zip64EndOfCentralDirectoryRecord.offsetStartCentralDirectoryWRTStartDiskNumber = endOfCentralDirectoryRecord.offsetOfStartOfCentralDirectory;
            Zip64EndOfCentralDirectoryLocator zip64EndOfCentralDirectoryLocator = zipModel.zip64EndOfCentralDirectoryLocator;
            zip64EndOfCentralDirectoryLocator.numberOfDiskStartOfZip64EndOfCentralDirectoryRecord = 0;
            zip64EndOfCentralDirectoryLocator.totalNumberOfDiscs = 1;
        }
        endOfCentralDirectoryRecord.numberOfThisDisk = 0;
        endOfCentralDirectoryRecord.numberOfThisDiskStartOfCentralDir = 0;
    }

    public static void writeEndOfCentralDirectoryRecord(ZipModel zipModel, int i, long j, ByteArrayOutputStream byteArrayOutputStream, RawIO rawIO, Charset charset) throws IOException {
        byte[] bArr = new byte[8];
        rawIO.writeIntLittleEndian(byteArrayOutputStream, (int) 101010256);
        rawIO.writeShortLittleEndian(byteArrayOutputStream, zipModel.endOfCentralDirectoryRecord.numberOfThisDisk);
        EndOfCentralDirectoryRecord endOfCentralDirectoryRecord = zipModel.endOfCentralDirectoryRecord;
        rawIO.writeShortLittleEndian(byteArrayOutputStream, endOfCentralDirectoryRecord.numberOfThisDiskStartOfCentralDir);
        long size = ((List) zipModel.centralDirectory.values).size();
        rawIO.writeShortLittleEndian(byteArrayOutputStream, (int) (size > 65535 ? 65535L : size));
        if (size > 65535) {
            size = 65535;
        }
        rawIO.writeShortLittleEndian(byteArrayOutputStream, (int) size);
        rawIO.writeIntLittleEndian(byteArrayOutputStream, i);
        if (j > 4294967295L) {
            writeLongLittleEndian(bArr, 4294967295L);
        } else {
            writeLongLittleEndian(bArr, j);
        }
        byteArrayOutputStream.write(bArr, 0, 4);
        String str = endOfCentralDirectoryRecord.comment;
        if (!UnsignedKt.isStringNotNullAndNotEmpty(str)) {
            rawIO.writeShortLittleEndian(byteArrayOutputStream, 0);
            return;
        }
        byte[] bytesFromString = Sui.getBytesFromString(str, charset);
        rawIO.writeShortLittleEndian(byteArrayOutputStream, bytesFromString.length);
        byteArrayOutputStream.write(bytesFromString);
    }

    public static void writeZip64EndOfCentralDirectoryRecord(Zip64EndOfCentralDirectoryRecord zip64EndOfCentralDirectoryRecord, ByteArrayOutputStream byteArrayOutputStream, RawIO rawIO) throws IOException {
        rawIO.writeIntLittleEndian(byteArrayOutputStream, (int) KVariance$EnumUnboxingLocalUtility.getValue(zip64EndOfCentralDirectoryRecord.signature));
        rawIO.writeLongLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.sizeOfZip64EndCentralDirectoryRecord);
        rawIO.writeShortLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.versionMadeBy);
        rawIO.writeShortLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.versionNeededToExtract);
        rawIO.writeIntLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.numberOfThisDisk);
        rawIO.writeIntLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.numberOfThisDiskStartOfCentralDirectory);
        rawIO.writeLongLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.totalNumberOfEntriesInCentralDirectoryOnThisDisk);
        rawIO.writeLongLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.totalNumberOfEntriesInCentralDirectory);
        rawIO.writeLongLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.sizeOfCentralDirectory);
        rawIO.writeLongLittleEndian(byteArrayOutputStream, zip64EndOfCentralDirectoryRecord.offsetStartCentralDirectoryWRTStartDiskNumber);
    }

    public final KeyboardActions getKeyboardActions() {
        KeyboardActions keyboardActions = (KeyboardActions) this.shortBuff;
        if (keyboardActions != null) {
            return keyboardActions;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("keyboardActions");
        throw null;
    }

    public final boolean isStaleResolvedFont() {
        if (((State) this.shortBuff).getValue() == this.longBuff) {
            Object obj = this.intBuff;
            if (((RawIO) obj) == null || !((RawIO) obj).isStaleResolvedFont()) {
                return false;
            }
        }
        return true;
    }

    public final void writeCentralDirectory(ZipModel zipModel, ByteArrayOutputStream byteArrayOutputStream, RawIO rawIO, Charset charset) throws ZipException {
        List list;
        boolean z;
        WeakCache weakCache = zipModel.centralDirectory;
        if (weakCache == null || (list = (List) weakCache.values) == null || list.size() <= 0) {
            return;
        }
        for (FileHeader fileHeader : (List) zipModel.centralDirectory.values) {
            if (fileHeader == null) {
                throw new ZipException("input parameters is null, cannot write local file header");
            }
            try {
                byte[] bArr = {0, 0};
                boolean z2 = fileHeader.compressedSize >= 4294967295L || fileHeader.uncompressedSize >= 4294967295L || fileHeader.offsetLocalHeader >= 4294967295L || fileHeader.diskNumberStart >= 65535;
                rawIO.writeIntLittleEndian(byteArrayOutputStream, (int) KVariance$EnumUnboxingLocalUtility.getValue(fileHeader.signature));
                rawIO.writeShortLittleEndian(byteArrayOutputStream, fileHeader.versionMadeBy);
                rawIO.writeShortLittleEndian(byteArrayOutputStream, fileHeader.versionNeededToExtract);
                byteArrayOutputStream.write(fileHeader.generalPurposeFlag);
                rawIO.writeShortLittleEndian(byteArrayOutputStream, KVariance$EnumUnboxingLocalUtility.getCode$1(fileHeader.compressionMethod));
                writeLongLittleEndian((byte[]) this.shortBuff, fileHeader.lastModifiedTime);
                byteArrayOutputStream.write((byte[]) this.shortBuff, 0, 4);
                writeLongLittleEndian((byte[]) this.shortBuff, fileHeader.crc);
                byteArrayOutputStream.write((byte[]) this.shortBuff, 0, 4);
                if (z2) {
                    writeLongLittleEndian((byte[]) this.shortBuff, 4294967295L);
                    byteArrayOutputStream.write((byte[]) this.shortBuff, 0, 4);
                    byteArrayOutputStream.write((byte[]) this.shortBuff, 0, 4);
                    zipModel.isZip64Format = true;
                } else {
                    writeLongLittleEndian((byte[]) this.shortBuff, fileHeader.compressedSize);
                    byteArrayOutputStream.write((byte[]) this.shortBuff, 0, 4);
                    writeLongLittleEndian((byte[]) this.shortBuff, fileHeader.uncompressedSize);
                    byteArrayOutputStream.write((byte[]) this.shortBuff, 0, 4);
                }
                byte[] bytesFromString = new byte[0];
                if (UnsignedKt.isStringNotNullAndNotEmpty(fileHeader.fileName)) {
                    bytesFromString = Sui.getBytesFromString(fileHeader.fileName, charset);
                }
                rawIO.writeShortLittleEndian(byteArrayOutputStream, bytesFromString.length);
                byte[] bArr2 = new byte[4];
                if (z2) {
                    z = z2;
                    writeLongLittleEndian((byte[]) this.shortBuff, 4294967295L);
                    System.arraycopy((byte[]) this.shortBuff, 0, bArr2, 0, 4);
                } else {
                    z = z2;
                    writeLongLittleEndian((byte[]) this.shortBuff, fileHeader.offsetLocalHeader);
                    System.arraycopy((byte[]) this.shortBuff, 0, bArr2, 0, 4);
                }
                int i = z ? 32 : 0;
                if (fileHeader.aesExtraDataRecord != null) {
                    i += 11;
                }
                rawIO.writeShortLittleEndian(byteArrayOutputStream, i);
                String str = fileHeader.fileComment;
                byte[] bytesFromString2 = new byte[0];
                if (UnsignedKt.isStringNotNullAndNotEmpty(str)) {
                    bytesFromString2 = Sui.getBytesFromString(str, charset);
                }
                rawIO.writeShortLittleEndian(byteArrayOutputStream, bytesFromString2.length);
                if (z) {
                    Object obj = this.intBuff;
                    byte[] bArr3 = (byte[]) obj;
                    bArr3[3] = (byte) 0;
                    bArr3[2] = (byte) 0;
                    bArr3[1] = (byte) 255;
                    bArr3[0] = (byte) 255;
                    byteArrayOutputStream.write((byte[]) obj, 0, 2);
                } else {
                    rawIO.writeShortLittleEndian(byteArrayOutputStream, fileHeader.diskNumberStart);
                }
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(fileHeader.externalFileAttributes);
                byteArrayOutputStream.write(bArr2);
                if (bytesFromString.length > 0) {
                    byteArrayOutputStream.write(bytesFromString);
                }
                if (z) {
                    zipModel.isZip64Format = true;
                    rawIO.writeShortLittleEndian(byteArrayOutputStream, (int) 1);
                    rawIO.writeShortLittleEndian(byteArrayOutputStream, 28);
                    rawIO.writeLongLittleEndian(byteArrayOutputStream, fileHeader.uncompressedSize);
                    rawIO.writeLongLittleEndian(byteArrayOutputStream, fileHeader.compressedSize);
                    rawIO.writeLongLittleEndian(byteArrayOutputStream, fileHeader.offsetLocalHeader);
                    rawIO.writeIntLittleEndian(byteArrayOutputStream, fileHeader.diskNumberStart);
                }
                AESExtraDataRecord aESExtraDataRecord = fileHeader.aesExtraDataRecord;
                if (aESExtraDataRecord != null) {
                    rawIO.writeShortLittleEndian(byteArrayOutputStream, (int) KVariance$EnumUnboxingLocalUtility.getValue(aESExtraDataRecord.signature));
                    rawIO.writeShortLittleEndian(byteArrayOutputStream, 7);
                    rawIO.writeShortLittleEndian(byteArrayOutputStream, KVariance$EnumUnboxingLocalUtility.getVersionNumber(aESExtraDataRecord.aesVersion));
                    byteArrayOutputStream.write(Sui.getBytesFromString("AE", charset));
                    byteArrayOutputStream.write(new byte[]{(byte) KVariance$EnumUnboxingLocalUtility.getRawCode(aESExtraDataRecord.aesKeyStrength)});
                    rawIO.writeShortLittleEndian(byteArrayOutputStream, KVariance$EnumUnboxingLocalUtility.getCode$1(aESExtraDataRecord.compressionMethod));
                }
                if (bytesFromString2.length > 0) {
                    byteArrayOutputStream.write(bytesFromString2);
                }
            } catch (Exception e) {
                throw new ZipException(e);
            }
        }
    }

    public final void writeIntLittleEndian(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        Object obj = this.intBuff;
        byte[] bArr = (byte[]) obj;
        bArr[3] = (byte) (i >>> 24);
        bArr[2] = (byte) (i >>> 16);
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
        byteArrayOutputStream.write((byte[]) obj);
    }

    public final void writeLongLittleEndian(ByteArrayOutputStream byteArrayOutputStream, long j) throws IOException {
        writeLongLittleEndian((byte[]) this.longBuff, j);
        byteArrayOutputStream.write((byte[]) this.longBuff);
    }

    public final void writeShortLittleEndian(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        byte[] bArr = (byte[]) this.shortBuff;
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
        byteArrayOutputStream.write(bArr);
    }

    public static void writeLongLittleEndian(byte[] bArr, long j) {
        bArr[7] = (byte) (j >>> 56);
        bArr[6] = (byte) (j >>> 48);
        bArr[5] = (byte) (j >>> 40);
        bArr[4] = (byte) (j >>> 32);
        bArr[3] = (byte) (j >>> 24);
        bArr[2] = (byte) (j >>> 16);
        bArr[1] = (byte) (j >>> 8);
        bArr[0] = (byte) (j & 255);
    }

    public RawIO(ComponentActivity$$ExternalSyntheticLambda0 componentActivity$$ExternalSyntheticLambda0) {
        this.intBuff = new CopyOnWriteArrayList();
        this.longBuff = new HashMap();
        this.shortBuff = componentActivity$$ExternalSyntheticLambda0;
    }

    public RawIO(TypefaceResult typefaceResult, RawIO rawIO) {
        this.shortBuff = typefaceResult;
        this.intBuff = rawIO;
        this.longBuff = typefaceResult.getValue();
    }

    public RawIO(Method method, Method method2, Method method3) {
        this.shortBuff = method;
        this.intBuff = method2;
        this.longBuff = method3;
    }
}
