package androidx.compose.ui.text.font;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.text.font.FontFamily;
import com.github.kr328.clash.Clash;
import okhttp3.ConnectionPool;

/* JADX INFO: loaded from: classes.dex */
public final class FontFamilyResolverImpl implements FontFamily.Resolver {
    public final FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter;
    public final ConnectionPool platformFamilyTypefaceAdapter;
    public final Alignment.Companion platformFontLoader;
    public final PlatformResolveInterceptor platformResolveInterceptor;
    public final WeakCache typefaceRequestCache;

    public FontFamilyResolverImpl(Alignment.Companion companion, AndroidFontResolveInterceptor androidFontResolveInterceptor) {
        WeakCache weakCache = FontFamilyResolverKt.GlobalTypefaceRequestCache;
        FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter = new FontListFontFamilyTypefaceAdapter(FontFamilyResolverKt.GlobalAsyncTypefaceCache);
        ConnectionPool connectionPool = new ConnectionPool(7, (Object) null);
        this.platformFontLoader = companion;
        this.platformResolveInterceptor = androidFontResolveInterceptor;
        this.typefaceRequestCache = weakCache;
        this.fontListFontFamilyTypefaceAdapter = fontListFontFamilyTypefaceAdapter;
        this.platformFamilyTypefaceAdapter = connectionPool;
        new Clash.AnonymousClass1.C00151.C00161(6, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.text.font.TypefaceResult resolve(androidx.compose.ui.text.font.TypefaceRequest r6) {
        /*
            r5 = this;
            androidx.compose.ui.platform.WeakCache r0 = r5.typefaceRequestCache
            androidx.compose.runtime.Latch$await$2$2 r1 = new androidx.compose.runtime.Latch$await$2$2
            r2 = 27
            r1.<init>(r5, r2, r6)
            java.lang.Object r2 = r0.values
            androidx.compose.ui.Alignment$Companion r2 = (androidx.compose.ui.Alignment.Companion) r2
            monitor-enter(r2)
            java.lang.Object r3 = r0.referenceQueue     // Catch: java.lang.Throwable -> L67
            androidx.compose.ui.text.caches.LruCache r3 = (androidx.compose.ui.text.caches.LruCache) r3     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = r3.get(r6)     // Catch: java.lang.Throwable -> L67
            androidx.compose.ui.text.font.TypefaceResult r3 = (androidx.compose.ui.text.font.TypefaceResult) r3     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L2d
            r4 = r3
            androidx.compose.ui.text.font.TypefaceResult$Immutable r4 = (androidx.compose.ui.text.font.TypefaceResult.Immutable) r4     // Catch: java.lang.Throwable -> L67
            boolean r4 = r4.cacheable     // Catch: java.lang.Throwable -> L67
            if (r4 == 0) goto L23
            monitor-exit(r2)
            goto L5a
        L23:
            java.lang.Object r3 = r0.referenceQueue     // Catch: java.lang.Throwable -> L67
            androidx.compose.ui.text.caches.LruCache r3 = (androidx.compose.ui.text.caches.LruCache) r3     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = r3.remove(r6)     // Catch: java.lang.Throwable -> L67
            androidx.compose.ui.text.font.TypefaceResult r3 = (androidx.compose.ui.text.font.TypefaceResult) r3     // Catch: java.lang.Throwable -> L67
        L2d:
            monitor-exit(r2)
            androidx.compose.runtime.Latch$await$2$2 r2 = new androidx.compose.runtime.Latch$await$2$2     // Catch: java.lang.Exception -> L5e
            r3 = 28
            r2.<init>(r0, r3, r6)     // Catch: java.lang.Exception -> L5e
            java.lang.Object r1 = r1.invoke(r2)     // Catch: java.lang.Exception -> L5e
            r3 = r1
            androidx.compose.ui.text.font.TypefaceResult r3 = (androidx.compose.ui.text.font.TypefaceResult) r3     // Catch: java.lang.Exception -> L5e
            java.lang.Object r1 = r0.values
            androidx.compose.ui.Alignment$Companion r1 = (androidx.compose.ui.Alignment.Companion) r1
            monitor-enter(r1)
            java.lang.Object r2 = r0.referenceQueue     // Catch: java.lang.Throwable -> L5b
            androidx.compose.ui.text.caches.LruCache r2 = (androidx.compose.ui.text.caches.LruCache) r2     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Throwable -> L5b
            if (r2 != 0) goto L59
            r2 = r3
            androidx.compose.ui.text.font.TypefaceResult$Immutable r2 = (androidx.compose.ui.text.font.TypefaceResult.Immutable) r2     // Catch: java.lang.Throwable -> L5b
            boolean r2 = r2.cacheable     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L59
            java.lang.Object r0 = r0.referenceQueue     // Catch: java.lang.Throwable -> L5b
            androidx.compose.ui.text.caches.LruCache r0 = (androidx.compose.ui.text.caches.LruCache) r0     // Catch: java.lang.Throwable -> L5b
            r0.put(r6, r3)     // Catch: java.lang.Throwable -> L5b
        L59:
            monitor-exit(r1)
        L5a:
            return r3
        L5b:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        L5e:
            r6 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not load font"
            r0.<init>(r1, r6)
            throw r0
        L67:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.FontFamilyResolverImpl.resolve(androidx.compose.ui.text.font.TypefaceRequest):androidx.compose.ui.text.font.TypefaceResult");
    }

    /* JADX INFO: renamed from: resolve-DPcqOEQ, reason: not valid java name */
    public final TypefaceResult m434resolveDPcqOEQ(FontFamily fontFamily, FontWeight fontWeight, int i, int i2) {
        PlatformResolveInterceptor platformResolveInterceptor = this.platformResolveInterceptor;
        platformResolveInterceptor.getClass();
        FontWeight fontWeightInterceptFontWeight = platformResolveInterceptor.interceptFontWeight(fontWeight);
        this.platformFontLoader.getClass();
        return resolve(new TypefaceRequest(fontFamily, fontWeightInterceptFontWeight, i, i2, null));
    }
}
