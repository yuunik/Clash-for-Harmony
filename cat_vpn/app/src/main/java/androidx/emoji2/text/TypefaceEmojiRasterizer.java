package androidx.emoji2.text;

import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.emoji2.text.flatbuffer.MetadataList;

/* JADX INFO: loaded from: classes.dex */
public final class TypefaceEmojiRasterizer {
    public static final ThreadLocal sMetadataItem = new ThreadLocal();
    public volatile int mCache = 0;
    public final int mIndex;
    public final MetadataRepo mMetadataRepo;

    public TypefaceEmojiRasterizer(MetadataRepo metadataRepo, int i) {
        this.mMetadataRepo = metadataRepo;
        this.mIndex = i;
    }

    public final int getCodepointAt(int i) {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(16);
        if (i__offset == 0) {
            return 0;
        }
        return metadataItem.bb.getInt((i * 4) + metadataItem.__vector(i__offset));
    }

    public final int getCodepointsLength() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(16);
        if (i__offset != 0) {
            return metadataItem.__vector_len(i__offset);
        }
        return 0;
    }

    public final MetadataItem getMetadataItem() {
        ThreadLocal threadLocal = sMetadataItem;
        MetadataItem metadataItem = (MetadataItem) threadLocal.get();
        if (metadataItem == null) {
            metadataItem = new MetadataItem();
            threadLocal.set(metadataItem);
        }
        MetadataList metadataList = this.mMetadataRepo.mMetadataList;
        int i__offset = metadataList.__offset(6);
        if (i__offset != 0) {
            metadataItem.__reset(metadataList.__indirect((this.mIndex * 4) + metadataList.__vector(i__offset)), metadataList.bb);
        }
        return metadataItem;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(4);
        sb.append(Integer.toHexString(i__offset != 0 ? metadataItem.bb.getInt(i__offset + metadataItem.bb_pos) : 0));
        sb.append(", codepoints:");
        int codepointsLength = getCodepointsLength();
        for (int i = 0; i < codepointsLength; i++) {
            sb.append(Integer.toHexString(getCodepointAt(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
