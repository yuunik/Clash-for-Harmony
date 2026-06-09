package net.lingala.zip4j.model;

/* JADX INFO: loaded from: classes.dex */
public final class AESExtraDataRecord extends ZipHeader {
    public int aesKeyStrength;
    public int aesVersion;
    public int compressionMethod;

    public AESExtraDataRecord() {
        this.signature = 12;
        this.aesVersion = 2;
        this.aesKeyStrength = 3;
        this.compressionMethod = 2;
    }
}
