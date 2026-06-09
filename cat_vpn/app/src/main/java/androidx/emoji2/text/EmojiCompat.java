package androidx.emoji2.text;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import androidx.collection.ArraySet;
import androidx.core.app.ActivityCompat$1;
import androidx.emoji2.text.EmojiProcessor;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;
import okio.Okio;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class EmojiCompat {
    public static final Object INSTANCE_LOCK = new Object();
    public static volatile EmojiCompat sInstance;
    public final DefaultGlyphChecker mGlyphChecker;
    public final CompatInternal19 mHelper;
    public final ArraySet mInitCallbacks;
    public final ReentrantReadWriteLock mInitLock;
    public volatile int mLoadState;
    public final Handler mMainHandler;
    public final int mMetadataLoadStrategy;
    public final MetadataRepoLoader mMetadataLoader;
    public final TlsVersion.Companion mSpanFactory;

    public final class CompatInternal19 extends ConnectionPool {
        public volatile MetadataRepo mMetadataRepo;
        public volatile EmojiProcessor mProcessor;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompat$CompatInternal19$1, reason: invalid class name */
        public final class AnonymousClass1 extends Okio {
            public AnonymousClass1() {
            }

            @Override // okio.Okio
            public final void onFailed(Throwable th) {
                ((EmojiCompat) CompatInternal19.this.delegate).onMetadataLoadFailed(th);
            }

            @Override // okio.Okio
            public final void onLoaded(MetadataRepo metadataRepo) {
                CompatInternal19 compatInternal19 = CompatInternal19.this;
                compatInternal19.mMetadataRepo = metadataRepo;
                MetadataRepo metadataRepo2 = compatInternal19.mMetadataRepo;
                Object obj = compatInternal19.delegate;
                EmojiCompat emojiCompat = (EmojiCompat) obj;
                TlsVersion.Companion companion = emojiCompat.mSpanFactory;
                DefaultGlyphChecker defaultGlyphChecker = emojiCompat.mGlyphChecker;
                ((EmojiCompat) obj).getClass();
                compatInternal19.mProcessor = new EmojiProcessor(metadataRepo2, companion, defaultGlyphChecker, Build.VERSION.SDK_INT >= 34 ? EmojiExclusions$EmojiExclusions_Api34.getExclusions() : Utf8.getExclusions());
                ((EmojiCompat) compatInternal19.delegate).onMetadataLoadSuccess();
            }
        }

        public CompatInternal19(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        public final int getEmojiEnd(CharSequence charSequence, int i) {
            EmojiProcessor emojiProcessor = this.mProcessor;
            emojiProcessor.getClass();
            if (i < 0 || i >= charSequence.length()) {
                return -1;
            }
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                TypefaceEmojiSpan[] typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) spanned.getSpans(i, i + 1, TypefaceEmojiSpan.class);
                if (typefaceEmojiSpanArr.length > 0) {
                    return spanned.getSpanEnd(typefaceEmojiSpanArr[0]);
                }
            }
            return ((EmojiProcessor.EmojiProcessLookupCallback) emojiProcessor.process(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor.EmojiProcessLookupCallback(i))).end;
        }

        public final int getEmojiStart(CharSequence charSequence, int i) {
            EmojiProcessor emojiProcessor = this.mProcessor;
            emojiProcessor.getClass();
            if (i < 0 || i >= charSequence.length()) {
                return -1;
            }
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                TypefaceEmojiSpan[] typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) spanned.getSpans(i, i + 1, TypefaceEmojiSpan.class);
                if (typefaceEmojiSpanArr.length > 0) {
                    return spanned.getSpanStart(typefaceEmojiSpanArr[0]);
                }
            }
            return ((EmojiProcessor.EmojiProcessLookupCallback) emojiProcessor.process(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor.EmojiProcessLookupCallback(i))).start;
        }

        public final CharSequence process(CharSequence charSequence, int i, boolean z) {
            int i2;
            int i3;
            UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable;
            TypefaceEmojiSpan[] typefaceEmojiSpanArr;
            EmojiProcessor emojiProcessor = this.mProcessor;
            emojiProcessor.getClass();
            UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable2 = charSequence instanceof Spannable ? new UnprecomputeTextOnModificationSpannable((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(-1, i + 1, TypefaceEmojiSpan.class) > i) ? null : new UnprecomputeTextOnModificationSpannable((String) charSequence);
            if (unprecomputeTextOnModificationSpannable2 == null || (typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) unprecomputeTextOnModificationSpannable2.getSpans(0, i, TypefaceEmojiSpan.class)) == null || typefaceEmojiSpanArr.length <= 0) {
                i2 = 0;
                i3 = i;
            } else {
                int iMin = 0;
                for (TypefaceEmojiSpan typefaceEmojiSpan : typefaceEmojiSpanArr) {
                    int spanStart = unprecomputeTextOnModificationSpannable2.getSpanStart(typefaceEmojiSpan);
                    int spanEnd = unprecomputeTextOnModificationSpannable2.getSpanEnd(typefaceEmojiSpan);
                    if (spanStart != i) {
                        unprecomputeTextOnModificationSpannable2.removeSpan(typefaceEmojiSpan);
                    }
                    iMin = Math.min(spanStart, iMin);
                    i = Math.max(spanEnd, i);
                }
                i3 = i;
                i2 = iMin;
            }
            return (i2 == i3 || i2 >= ((String) charSequence).length() || (unprecomputeTextOnModificationSpannable = (UnprecomputeTextOnModificationSpannable) emojiProcessor.process(charSequence, i2, i3, Integer.MAX_VALUE, z, new EmojiProcessor.EmojiProcessAddSpanCallback(unprecomputeTextOnModificationSpannable2, (TlsVersion.Companion) emojiProcessor.mSpanFactory))) == null) ? charSequence : unprecomputeTextOnModificationSpannable.mDelegate;
        }

        public final void updateEditorInfoAttrs(EditorInfo editorInfo) {
            Bundle bundle = editorInfo.extras;
            MetadataList metadataList = this.mMetadataRepo.mMetadataList;
            int i__offset = metadataList.__offset(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i__offset != 0 ? metadataList.bb.getInt(i__offset + metadataList.bb_pos) : 0);
            Bundle bundle2 = editorInfo.extras;
            ((EmojiCompat) this.delegate).getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    public abstract class Config {
        public final MetadataRepoLoader mMetadataLoader;
        public int mMetadataLoadStrategy = 0;
        public final DefaultGlyphChecker mGlyphChecker = new DefaultGlyphChecker();

        public Config(MetadataRepoLoader metadataRepoLoader) {
            this.mMetadataLoader = metadataRepoLoader;
        }
    }

    public interface GlyphChecker {
    }

    public interface MetadataRepoLoader {
        void load(Okio okio2);
    }

    public EmojiCompat(FontRequestEmojiCompatConfig fontRequestEmojiCompatConfig) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mInitLock = reentrantReadWriteLock;
        this.mLoadState = 3;
        this.mMetadataLoader = fontRequestEmojiCompatConfig.mMetadataLoader;
        int i = fontRequestEmojiCompatConfig.mMetadataLoadStrategy;
        this.mMetadataLoadStrategy = i;
        this.mGlyphChecker = fontRequestEmojiCompatConfig.mGlyphChecker;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mInitCallbacks = new ArraySet(0);
        this.mSpanFactory = new TlsVersion.Companion(16);
        CompatInternal19 compatInternal19 = new CompatInternal19(this);
        this.mHelper = compatInternal19;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.mLoadState = 0;
            } catch (Throwable th) {
                this.mInitLock.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (getLoadState() == 0) {
            try {
                this.mMetadataLoader.load(compatInternal19.new AnonymousClass1());
            } catch (Throwable th2) {
                onMetadataLoadFailed(th2);
            }
        }
    }

    public static EmojiCompat get() {
        EmojiCompat emojiCompat;
        synchronized (INSTANCE_LOCK) {
            emojiCompat = sInstance;
            if (!(emojiCompat != null)) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return emojiCompat;
    }

    public static boolean isConfigured() {
        return sInstance != null;
    }

    public final int getLoadState() {
        this.mInitLock.readLock().lock();
        try {
            return this.mLoadState;
        } finally {
            this.mInitLock.readLock().unlock();
        }
    }

    public final void load() {
        if (!(this.mMetadataLoadStrategy == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (getLoadState() == 1) {
            return;
        }
        this.mInitLock.writeLock().lock();
        try {
            if (this.mLoadState == 0) {
                return;
            }
            this.mLoadState = 0;
            this.mInitLock.writeLock().unlock();
            CompatInternal19 compatInternal19 = this.mHelper;
            Object obj = compatInternal19.delegate;
            try {
                ((EmojiCompat) obj).mMetadataLoader.load(compatInternal19.new AnonymousClass1());
            } catch (Throwable th) {
                ((EmojiCompat) obj).onMetadataLoadFailed(th);
            }
        } finally {
            this.mInitLock.writeLock().unlock();
        }
    }

    public final void onMetadataLoadFailed(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.mInitLock.writeLock().lock();
        try {
            this.mLoadState = 2;
            arrayList.addAll(this.mInitCallbacks);
            this.mInitCallbacks.clear();
            this.mInitLock.writeLock().unlock();
            this.mMainHandler.post(new ActivityCompat$1(arrayList, this.mLoadState, th));
        } catch (Throwable th2) {
            this.mInitLock.writeLock().unlock();
            throw th2;
        }
    }

    public final void onMetadataLoadSuccess() {
        ArrayList arrayList = new ArrayList();
        this.mInitLock.writeLock().lock();
        try {
            this.mLoadState = 1;
            arrayList.addAll(this.mInitCallbacks);
            this.mInitCallbacks.clear();
            this.mInitLock.writeLock().unlock();
            this.mMainHandler.post(new ActivityCompat$1(this.mLoadState, arrayList));
        } catch (Throwable th) {
            this.mInitLock.writeLock().unlock();
            throw th;
        }
    }
}
