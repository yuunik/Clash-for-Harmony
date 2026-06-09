package net.lingala.zip4j.model;

/* JADX INFO: loaded from: classes.dex */
public final class EndOfCentralDirectoryRecord extends ZipHeader {
    public String comment = "";
    public int numberOfThisDisk;
    public int numberOfThisDiskStartOfCentralDir;
    public long offsetOfStartOfCentralDirectory;

    public EndOfCentralDirectoryRecord() {
        this.signature = 4;
    }
}
