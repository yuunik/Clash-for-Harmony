package okhttp3;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.input.pointer.util.Vector;
import androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat$Impl23;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealConnectionPool;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionPool implements EmojiCompat.MetadataRepoLoader, ProfileInstaller$DiagnosticsCallback {
    public final Object delegate;

    public ConnectionPool(int i, int i2) {
        Vector[] vectorArr = new Vector[i];
        for (int i3 = 0; i3 < i; i3++) {
            vectorArr[i3] = new Vector(i2);
        }
        this.delegate = vectorArr;
    }

    public static Object findBestFont(Object[] objArr, int i, TlsVersion.Companion companion) {
        int i2;
        boolean z;
        int i3 = (i & 1) == 0 ? 400 : 700;
        boolean z2 = (i & 2) != 0;
        Object obj = null;
        int i4 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int i5 = companion.$r8$classId;
            switch (i5) {
                case 0:
                    i2 = ((FontsContractCompat$FontInfo) obj2).mWeight;
                    break;
                default:
                    ((FontResourcesParserCompat$FontFileResourceEntry) obj2).getClass();
                    i2 = 0;
                    break;
            }
            int iAbs = Math.abs(i2 - i3) * 2;
            switch (i5) {
                case 0:
                    z = ((FontsContractCompat$FontInfo) obj2).mItalic;
                    break;
                default:
                    ((FontResourcesParserCompat$FontFileResourceEntry) obj2).getClass();
                    z = false;
                    break;
            }
            int i6 = iAbs + (z == z2 ? 0 : 1);
            if (obj == null || i4 > i6) {
                obj = obj2;
                i4 = i6;
            }
        }
        return obj;
    }

    public Typeface createFromFontInfo(Context context, FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (fontsContractCompat$FontInfoArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(findBestInfo(i, fontsContractCompat$FontInfoArr).mUri);
        } catch (IOException unused) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Typeface typefaceCreateFromInputStream = createFromInputStream(context, inputStreamOpenInputStream);
            _UtilKt.closeQuietly(inputStreamOpenInputStream);
            return typefaceCreateFromInputStream;
        } catch (IOException unused2) {
            _UtilKt.closeQuietly(inputStreamOpenInputStream);
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = inputStreamOpenInputStream;
            _UtilKt.closeQuietly(inputStream);
            throw th;
        }
    }

    public Typeface createFromInputStream(Context context, InputStream inputStream) {
        File tempFile = _UtilKt.getTempFile(context);
        if (tempFile == null) {
            return null;
        }
        try {
            if (_UtilKt.copyToFile(tempFile, inputStream)) {
                return Typeface.createFromFile(tempFile.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            tempFile.delete();
        }
    }

    public FontsContractCompat$FontInfo findBestInfo(int i, FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr) {
        return (FontsContractCompat$FontInfo) findBestFont(fontsContractCompat$FontInfoArr, i, new TlsVersion.Companion(0));
    }

    public final float get(int i, int i2) {
        return ((Float[]) ((Vector[]) this.delegate)[i].elements)[i2].floatValue();
    }

    public final AndroidCanvas getAndroidCanvas() {
        return (AndroidCanvas) this.delegate;
    }

    public final Vector getRow(int i) {
        return ((Vector[]) this.delegate)[i];
    }

    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
    public final void load(final Okio okio2) {
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ConcurrencyHelpers$$ExternalSyntheticLambda0("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionPool connectionPool = this.f$0;
                final Okio okio3 = okio2;
                final ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                connectionPool.getClass();
                try {
                    FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigM644create = Utf8.m644create((Context) connectionPool.delegate);
                    if (fontRequestEmojiCompatConfigM644create == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) fontRequestEmojiCompatConfigM644create.mMetadataLoader;
                    synchronized (fontRequestMetadataLoader.mLock) {
                        fontRequestMetadataLoader.mExecutor = threadPoolExecutor2;
                    }
                    fontRequestEmojiCompatConfigM644create.mMetadataLoader.load(new Okio() { // from class: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1
                        @Override // okio.Okio
                        public final void onFailed(Throwable th) {
                            ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor2;
                            try {
                                okio3.onFailed(th);
                            } finally {
                                threadPoolExecutor3.shutdown();
                            }
                        }

                        @Override // okio.Okio
                        public final void onLoaded(MetadataRepo metadataRepo) {
                            ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor2;
                            try {
                                okio3.onLoaded(metadataRepo);
                            } finally {
                                threadPoolExecutor3.shutdown();
                            }
                        }
                    });
                } catch (Throwable th) {
                    okio3.onFailed(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public final void onDiagnosticReceived() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public final void onResultReceived(int i, Object obj) {
        ActualKt.LOG_DIAGNOSTICS.onResultReceived(i, obj);
        ((ProfileInstallReceiver) this.delegate).setResultCode(i);
    }

    public final long readUnsignedInt() {
        return ((long) ((ByteBuffer) this.delegate).getInt()) & 4294967295L;
    }

    public final void set(int i, int i2, float f) {
        ((Float[]) ((Vector[]) this.delegate)[i].elements)[i2] = Float.valueOf(f);
    }

    public final void skip(int i) {
        Object obj = this.delegate;
        ((ByteBuffer) obj).position(((ByteBuffer) obj).position() + i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectionPool(int i, Object obj) {
        this(TimeUnit.MINUTES);
        if (i == 4) {
            this.delegate = new AndroidCanvas();
            return;
        }
        if (i == 7) {
            this.delegate = Build.VERSION.SDK_INT >= 28 ? new TlsVersion.Companion(1) : new TlsVersion.Companion(0);
            return;
        }
        if (i == 19) {
            this.delegate = new LinkedHashSet();
            return;
        }
        if (i == 10) {
            this.delegate = new ConcurrentHashMap();
        } else if (i != 11) {
        } else {
            int i2 = Build.VERSION.SDK_INT;
            this.delegate = i2 >= 30 ? new WindowInsetsCompat.BuilderImpl30() : i2 >= 29 ? new WindowInsetsCompat.BuilderImpl29() : new WindowInsetsCompat.BuilderImpl20();
        }
    }

    public ConnectionPool(Context context) {
        this.delegate = context.getApplicationContext();
    }

    public ConnectionPool(final Window window, final View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.delegate = new TlsVersion.Companion(window) { // from class: androidx.core.view.WindowInsetsControllerCompat$Impl30
                public final WindowInsetsController mInsetsController;
                public final Window mWindow;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(14);
                    WindowInsetsController insetsController = window.getInsetsController();
                    this.mInsetsController = insetsController;
                    this.mWindow = window;
                }

                @Override // okhttp3.TlsVersion.Companion
                public final void hide() {
                    this.mInsetsController.hide(8);
                }

                @Override // okhttp3.TlsVersion.Companion
                public final void show() {
                    Window window2 = this.mWindow;
                    if (window2 != null && Build.VERSION.SDK_INT < 33) {
                        ((InputMethodManager) window2.getContext().getSystemService("input_method")).isActive();
                    }
                    this.mInsetsController.show(8);
                }
            };
        } else {
            this.delegate = i >= 26 ? new WindowInsetsControllerCompat$Impl23(window, view) { // from class: androidx.core.view.WindowInsetsControllerCompat$Impl26
            } : new WindowInsetsControllerCompat$Impl23(window, view);
        }
    }

    public /* synthetic */ ConnectionPool(Object obj) {
        this.delegate = obj;
    }

    public ConnectionPool(ByteBuffer byteBuffer) {
        this.delegate = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    public ConnectionPool(TimeUnit timeUnit) {
        this.delegate = new RealConnectionPool(TaskRunner.INSTANCE, timeUnit);
    }
}
