package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.emoji2.text.flatbuffer.MetadataList;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataRepo {
    public final char[] mEmojiCharArray;
    public final MetadataList mMetadataList;
    public final Node mRootNode = new Node(1024);
    public final Typeface mTypeface;

    public final class Node {
        public final SparseArray mChildren;
        public TypefaceEmojiRasterizer mData;

        public Node(int i) {
            this.mChildren = new SparseArray(i);
        }

        public final void put(TypefaceEmojiRasterizer typefaceEmojiRasterizer, int i, int i2) {
            int codepointAt = typefaceEmojiRasterizer.getCodepointAt(i);
            SparseArray sparseArray = this.mChildren;
            Node node = sparseArray == null ? null : (Node) sparseArray.get(codepointAt);
            if (node == null) {
                node = new Node(1);
                sparseArray.put(typefaceEmojiRasterizer.getCodepointAt(i), node);
            }
            if (i2 > i) {
                node.put(typefaceEmojiRasterizer, i + 1, i2);
            } else {
                node.mData = typefaceEmojiRasterizer;
            }
        }
    }

    public MetadataRepo(Typeface typeface, MetadataList metadataList) {
        this.mTypeface = typeface;
        this.mMetadataList = metadataList;
        int i__offset = metadataList.__offset(6);
        this.mEmojiCharArray = new char[(i__offset != 0 ? metadataList.__vector_len(i__offset) : 0) * 2];
        int i__offset2 = metadataList.__offset(6);
        int i__vector_len = i__offset2 != 0 ? metadataList.__vector_len(i__offset2) : 0;
        for (int i = 0; i < i__vector_len; i++) {
            TypefaceEmojiRasterizer typefaceEmojiRasterizer = new TypefaceEmojiRasterizer(this, i);
            MetadataItem metadataItem = typefaceEmojiRasterizer.getMetadataItem();
            int i__offset3 = metadataItem.__offset(4);
            Character.toChars(i__offset3 != 0 ? metadataItem.bb.getInt(i__offset3 + metadataItem.bb_pos) : 0, this.mEmojiCharArray, i * 2);
            ResultKt.checkArgument("invalid metadata codepoint length", typefaceEmojiRasterizer.getCodepointsLength() > 0);
            this.mRootNode.put(typefaceEmojiRasterizer, 0, typefaceEmojiRasterizer.getCodepointsLength() - 1);
        }
    }
}
