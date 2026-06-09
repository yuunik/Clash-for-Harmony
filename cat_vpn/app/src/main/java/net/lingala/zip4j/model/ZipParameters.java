package net.lingala.zip4j.model;

/* JADX INFO: loaded from: classes.dex */
public final class ZipParameters {
    public int aesKeyStrength;
    public final int aesVersion;
    public final int compressionLevel;
    public int compressionMethod;
    public boolean encryptFiles;
    public int encryptionMethod;
    public final long entryCRC;
    public long entrySize;
    public final String fileComment;
    public String fileNameInZip;
    public long lastModifiedFileTime;
    public final boolean unixMode;
    public boolean writeExtendedLocalFileHeader;

    public ZipParameters() {
        this.compressionMethod = 2;
        this.compressionLevel = 6;
        this.encryptFiles = false;
        this.encryptionMethod = 1;
        this.aesKeyStrength = 3;
        this.aesVersion = 2;
        this.lastModifiedFileTime = 0L;
        this.entrySize = -1L;
        this.writeExtendedLocalFileHeader = true;
    }

    public ZipParameters(ZipParameters zipParameters) {
        this.compressionMethod = 2;
        this.compressionLevel = 6;
        this.encryptFiles = false;
        this.encryptionMethod = 1;
        this.aesKeyStrength = 3;
        this.aesVersion = 2;
        this.lastModifiedFileTime = 0L;
        this.entrySize = -1L;
        this.writeExtendedLocalFileHeader = true;
        this.compressionMethod = zipParameters.compressionMethod;
        this.compressionLevel = zipParameters.compressionLevel;
        this.encryptFiles = zipParameters.encryptFiles;
        this.encryptionMethod = zipParameters.encryptionMethod;
        this.aesKeyStrength = zipParameters.aesKeyStrength;
        this.aesVersion = zipParameters.aesVersion;
        this.entryCRC = zipParameters.entryCRC;
        this.fileNameInZip = zipParameters.fileNameInZip;
        this.lastModifiedFileTime = zipParameters.lastModifiedFileTime;
        this.entrySize = zipParameters.entrySize;
        this.writeExtendedLocalFileHeader = zipParameters.writeExtendedLocalFileHeader;
        this.fileComment = zipParameters.fileComment;
        this.unixMode = zipParameters.unixMode;
    }
}
