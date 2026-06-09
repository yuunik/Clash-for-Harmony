package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.compose.ui.input.pointer.util.Vector;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.os.TraceCompat;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import java.nio.MappedByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.UnsignedKt;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class FontRequestEmojiCompatConfig extends EmojiCompat.Config {
    public static final TlsVersion.Companion DEFAULT_FONTS_CONTRACT = new TlsVersion.Companion(17);

    public final class FontRequestMetadataLoader implements EmojiCompat.MetadataRepoLoader {
        public Okio mCallback;
        public final Context mContext;
        public Executor mExecutor;
        public final TlsVersion.Companion mFontProviderHelper;
        public final Object mLock;
        public Handler mMainHandler;
        public ThreadPoolExecutor mMyThreadPoolExecutor;
        public AnonymousClass1 mObserver;
        public final FontRequest mRequest;

        public FontRequestMetadataLoader(Context context, FontRequest fontRequest) {
            TlsVersion.Companion companion = FontRequestEmojiCompatConfig.DEFAULT_FONTS_CONTRACT;
            this.mLock = new Object();
            if (context == null) {
                throw new NullPointerException("Context cannot be null");
            }
            this.mContext = context.getApplicationContext();
            this.mRequest = fontRequest;
            this.mFontProviderHelper = companion;
        }

        public final void cleanUp() {
            synchronized (this.mLock) {
                this.mCallback = null;
                AnonymousClass1 anonymousClass1 = this.mObserver;
                if (anonymousClass1 != null) {
                    TlsVersion.Companion companion = this.mFontProviderHelper;
                    Context context = this.mContext;
                    companion.getClass();
                    context.getContentResolver().unregisterContentObserver(anonymousClass1);
                    this.mObserver = null;
                }
                Handler handler = this.mMainHandler;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.mMainHandler = null;
                ThreadPoolExecutor threadPoolExecutor = this.mMyThreadPoolExecutor;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.mExecutor = null;
                this.mMyThreadPoolExecutor = null;
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        public final void load(Okio okio2) {
            synchronized (this.mLock) {
                this.mCallback = okio2;
            }
            loadInternal();
        }

        public final void loadInternal() {
            synchronized (this.mLock) {
                if (this.mCallback == null) {
                    return;
                }
                if (this.mExecutor == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ConcurrencyHelpers$$ExternalSyntheticLambda0("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.mMyThreadPoolExecutor = threadPoolExecutor;
                    this.mExecutor = threadPoolExecutor;
                }
                final int i = 0;
                this.mExecutor.execute(new Runnable(this) { // from class: androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0
                    public final /* synthetic */ FontRequestEmojiCompatConfig.FontRequestMetadataLoader f$0;

                    {
                        this.f$0 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = this.f$0;
                                synchronized (fontRequestMetadataLoader.mLock) {
                                    if (fontRequestMetadataLoader.mCallback == null) {
                                        return;
                                    }
                                    try {
                                        FontsContractCompat$FontInfo fontsContractCompat$FontInfoRetrieveFontInfo = fontRequestMetadataLoader.retrieveFontInfo();
                                        int i2 = fontsContractCompat$FontInfoRetrieveFontInfo.mResultCode;
                                        if (i2 == 2) {
                                            synchronized (fontRequestMetadataLoader.mLock) {
                                            }
                                        }
                                        if (i2 != 0) {
                                            throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                                        }
                                        try {
                                            int i3 = TraceCompat.$r8$clinit;
                                            TraceCompat.Api18Impl.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                            TlsVersion.Companion companion = fontRequestMetadataLoader.mFontProviderHelper;
                                            Context context = fontRequestMetadataLoader.mContext;
                                            companion.getClass();
                                            Typeface typefaceCreateFromFontInfo = TypefaceCompat.sTypefaceCompatImpl.createFromFontInfo(context, new FontsContractCompat$FontInfo[]{fontsContractCompat$FontInfoRetrieveFontInfo}, 0);
                                            MappedByteBuffer mappedByteBufferMmap = _UtilKt.mmap(fontRequestMetadataLoader.mContext, fontsContractCompat$FontInfoRetrieveFontInfo.mUri);
                                            if (mappedByteBufferMmap == null || typefaceCreateFromFontInfo == null) {
                                                throw new RuntimeException("Unable to open file.");
                                            }
                                            try {
                                                TraceCompat.Api18Impl.beginSection("EmojiCompat.MetadataRepo.create");
                                                MetadataRepo metadataRepo = new MetadataRepo(typefaceCreateFromFontInfo, Utf8.read(mappedByteBufferMmap));
                                                TraceCompat.Api18Impl.endSection();
                                                TraceCompat.Api18Impl.endSection();
                                                synchronized (fontRequestMetadataLoader.mLock) {
                                                    Okio okio2 = fontRequestMetadataLoader.mCallback;
                                                    if (okio2 != null) {
                                                        okio2.onLoaded(metadataRepo);
                                                    }
                                                    break;
                                                }
                                                fontRequestMetadataLoader.cleanUp();
                                                return;
                                            } finally {
                                                int i4 = TraceCompat.$r8$clinit;
                                                TraceCompat.Api18Impl.endSection();
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        synchronized (fontRequestMetadataLoader.mLock) {
                                            Okio okio3 = fontRequestMetadataLoader.mCallback;
                                            if (okio3 != null) {
                                                okio3.onFailed(th2);
                                            }
                                            fontRequestMetadataLoader.cleanUp();
                                            return;
                                        }
                                    }
                                    break;
                                }
                            default:
                                this.f$0.loadInternal();
                                return;
                        }
                    }
                });
            }
        }

        public final FontsContractCompat$FontInfo retrieveFontInfo() {
            try {
                TlsVersion.Companion companion = this.mFontProviderHelper;
                Context context = this.mContext;
                FontRequest fontRequest = this.mRequest;
                companion.getClass();
                Vector fontFamilyResult = UnsignedKt.getFontFamilyResult(context, fontRequest);
                if (fontFamilyResult.length != 0) {
                    throw new RuntimeException("fetchFonts failed (" + fontFamilyResult.length + ")");
                }
                FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr = (FontsContractCompat$FontInfo[]) fontFamilyResult.elements;
                if (fontsContractCompat$FontInfoArr == null || fontsContractCompat$FontInfoArr.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return fontsContractCompat$FontInfoArr[0];
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("provider not found", e);
            }
        }
    }

    public FontRequestEmojiCompatConfig(Context context) {
        super(new ConnectionPool(context));
        this.mMetadataLoadStrategy = 1;
    }

    public FontRequestEmojiCompatConfig(Context context, FontRequest fontRequest) {
        super(new FontRequestMetadataLoader(context, fontRequest));
    }
}
