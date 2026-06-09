package net.lingala.zip4j.model;

/* JADX INFO: loaded from: classes.dex */
public final class LocalFileHeader extends AbstractFileHeader {
    public boolean writeCompressedSizeInZip64ExtraRecord;

    public LocalFileHeader() {
        this.signature = 1;
    }
}
