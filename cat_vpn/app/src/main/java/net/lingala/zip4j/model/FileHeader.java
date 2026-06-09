package net.lingala.zip4j.model;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class FileHeader extends AbstractFileHeader {
    public int diskNumberStart;
    public byte[] externalFileAttributes;
    public String fileComment;
    public long offsetLocalHeader;
    public int versionMadeBy;

    public FileHeader() {
        this.signature = 3;
    }

    @Override // net.lingala.zip4j.model.AbstractFileHeader
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && FileHeader.class == obj.getClass() && super.equals(obj) && this.offsetLocalHeader == ((FileHeader) obj).offsetLocalHeader;
    }

    public final int hashCode() {
        return Objects.hash(this.fileName, Long.valueOf(this.offsetLocalHeader));
    }

    public final String toString() {
        return this.fileName;
    }
}
