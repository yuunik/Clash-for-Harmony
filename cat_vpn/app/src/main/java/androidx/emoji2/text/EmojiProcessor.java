package androidx.emoji2.text;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.NodeParent;
import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.WeakCache;
import androidx.core.graphics.PaintCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.lifecycle.ViewModelStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import kotlinx.coroutines.internal.Symbol;
import okhttp3.TlsVersion;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class EmojiProcessor {
    public Object mEmojiAsDefaultStyleExceptions;
    public final Object mGlyphChecker;
    public final Object mMetadataRepo;
    public final Object mSpanFactory;
    public boolean mUseEmojiAsDefaultStyle;

    public final class EmojiProcessAddSpanCallback implements EmojiProcessCallback {
        public final TlsVersion.Companion mSpanFactory;
        public UnprecomputeTextOnModificationSpannable spannable;

        public EmojiProcessAddSpanCallback(UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable, TlsVersion.Companion companion) {
            this.spannable = unprecomputeTextOnModificationSpannable;
            this.mSpanFactory = companion;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final Object getResult() {
            return this.spannable;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if ((typefaceEmojiRasterizer.mCache & 4) > 0) {
                return true;
            }
            if (this.spannable == null) {
                this.spannable = new UnprecomputeTextOnModificationSpannable(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.mSpanFactory.getClass();
            this.spannable.setSpan(new TypefaceEmojiSpan(typefaceEmojiRasterizer), i, i2, 33);
            return true;
        }
    }

    public interface EmojiProcessCallback {
        Object getResult();

        boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    public final class EmojiProcessLookupCallback implements EmojiProcessCallback {
        public final int mOffset;
        public int start = -1;
        public int end = -1;

        public EmojiProcessLookupCallback(int i) {
            this.mOffset = i;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final Object getResult() {
            return this;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            int i3 = this.mOffset;
            if (i > i3 || i3 >= i2) {
                return i2 <= i3;
            }
            this.start = i;
            this.end = i2;
            return false;
        }
    }

    public final class ProcessorSm {
        public int mCurrentDepth;
        public MetadataRepo.Node mCurrentNode;
        public final int[] mEmojiAsDefaultStyleExceptions;
        public MetadataRepo.Node mFlushNode;
        public int mLastCodepoint;
        public final MetadataRepo.Node mRootNode;
        public int mState = 1;
        public final boolean mUseEmojiAsDefaultStyle;

        public ProcessorSm(MetadataRepo.Node node, boolean z, int[] iArr) {
            this.mRootNode = node;
            this.mCurrentNode = node;
            this.mUseEmojiAsDefaultStyle = z;
            this.mEmojiAsDefaultStyleExceptions = iArr;
        }

        public final boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
            int[] iArr;
            MetadataItem metadataItem = this.mCurrentNode.mData.getMetadataItem();
            int i__offset = metadataItem.__offset(6);
            if ((i__offset == 0 || metadataItem.bb.get(i__offset + metadataItem.bb_pos) == 0) ? false : true) {
                return true;
            }
            if (this.mLastCodepoint == 65039) {
                return true;
            }
            return this.mUseEmojiAsDefaultStyle && ((iArr = this.mEmojiAsDefaultStyleExceptions) == null || Arrays.binarySearch(iArr, this.mCurrentNode.mData.getCodepointAt(0)) < 0);
        }
    }

    public EmojiProcessor(MutableState mutableState, boolean z) {
        this.mUseEmojiAsDefaultStyle = z;
        this.mSpanFactory = mutableState;
        this.mMetadataRepo = Okio.Animatable$default(0.0f);
        this.mGlyphChecker = new ArrayList();
    }

    public final boolean hasGlyph(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if ((typefaceEmojiRasterizer.mCache & 3) == 0) {
            EmojiCompat.GlyphChecker glyphChecker = (EmojiCompat.GlyphChecker) this.mGlyphChecker;
            MetadataItem metadataItem = typefaceEmojiRasterizer.getMetadataItem();
            int i__offset = metadataItem.__offset(8);
            if (i__offset != 0) {
                metadataItem.bb.getShort(i__offset + metadataItem.bb_pos);
            }
            DefaultGlyphChecker defaultGlyphChecker = (DefaultGlyphChecker) glyphChecker;
            defaultGlyphChecker.getClass();
            ThreadLocal threadLocal = DefaultGlyphChecker.sStringBuilder;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = defaultGlyphChecker.mTextPaint;
            String string = sb.toString();
            int i3 = PaintCompat.$r8$clinit;
            boolean zHasGlyph = PaintCompat.Api23Impl.hasGlyph(textPaint, string);
            int i4 = typefaceEmojiRasterizer.mCache & 4;
            typefaceEmojiRasterizer.mCache = zHasGlyph ? i4 | 2 : i4 | 1;
        }
        return (typefaceEmojiRasterizer.mCache & 3) == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object process(java.lang.CharSequence r17, int r18, int r19, int r20, boolean r21, androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback r22) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.process(java.lang.CharSequence, int, int, int, boolean, androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:6:0x000b, B:8:0x001b, B:10:0x0023, B:29:0x0050, B:30:0x0058, B:33:0x0060, B:35:0x0068, B:37:0x006c, B:42:0x0075, B:46:0x007c, B:48:0x0098, B:49:0x00ab, B:58:0x00e2, B:61:0x00e7, B:63:0x00ef, B:66:0x00f6, B:67:0x00fa, B:69:0x0100, B:71:0x0113, B:52:0x00c6, B:13:0x002a, B:14:0x002e, B:16:0x0034, B:18:0x003e), top: B:86:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0124  */
    /* JADX INFO: renamed from: process-BIzXfog, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m506processBIzXfog(androidx.compose.ui.input.pointer.PointerInputEvent r18, androidx.compose.ui.input.pointer.PositionCalculator r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.m506processBIzXfog(androidx.compose.ui.input.pointer.PointerInputEvent, androidx.compose.ui.input.pointer.PositionCalculator, boolean):int");
    }

    public final void processCancel() {
        if (this.mUseEmojiAsDefaultStyle) {
            return;
        }
        ((ViewModelStore) this.mGlyphChecker).clear();
        WeakCache weakCache = (WeakCache) this.mMetadataRepo;
        ((NodeParent) weakCache.referenceQueue).dispatchCancel();
        ((NodeParent) weakCache.referenceQueue).children.clear();
    }

    public EmojiProcessor(LayoutNode layoutNode) {
        this.mSpanFactory = layoutNode;
        this.mMetadataRepo = new WeakCache(layoutNode.nodes.innerCoordinator);
        this.mGlyphChecker = new ViewModelStore(1);
        this.mEmojiAsDefaultStyleExceptions = new HitTestResult();
    }

    public EmojiProcessor(MetadataRepo metadataRepo, TlsVersion.Companion companion, DefaultGlyphChecker defaultGlyphChecker, Set set) {
        this.mSpanFactory = companion;
        this.mMetadataRepo = metadataRepo;
        this.mGlyphChecker = defaultGlyphChecker;
        this.mUseEmojiAsDefaultStyle = false;
        this.mEmojiAsDefaultStyleExceptions = null;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            process(str, 0, str.length(), 1, true, new Symbol(str, 1));
        }
    }
}
