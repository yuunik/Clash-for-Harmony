package okhttp3.internal.http;

import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public final class CallServerInterceptor implements Interceptor {
    public final boolean forWebSocket;

    public CallServerInterceptor(boolean z) {
        this.forWebSocket = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0169 A[Catch: IOException -> 0x0195, TryCatch #2 {IOException -> 0x0195, blocks: (B:95:0x0157, B:99:0x015f, B:101:0x0175, B:103:0x0185, B:106:0x018e, B:122:0x01b8, B:126:0x01d3, B:127:0x01dd, B:125:0x01cb, B:119:0x01ad, B:111:0x0197, B:100:0x0169), top: B:142:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0185 A[Catch: IOException -> 0x0195, TryCatch #2 {IOException -> 0x0195, blocks: (B:95:0x0157, B:99:0x015f, B:101:0x0175, B:103:0x0185, B:106:0x018e, B:122:0x01b8, B:126:0x01d3, B:127:0x01dd, B:125:0x01cb, B:119:0x01ad, B:111:0x0197, B:100:0x0169), top: B:142:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0197 A[Catch: IOException -> 0x0195, TRY_LEAVE, TryCatch #2 {IOException -> 0x0195, blocks: (B:95:0x0157, B:99:0x015f, B:101:0x0175, B:103:0x0185, B:106:0x018e, B:122:0x01b8, B:126:0x01d3, B:127:0x01dd, B:125:0x01cb, B:119:0x01ad, B:111:0x0197, B:100:0x0169), top: B:142:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ad A[Catch: IOException -> 0x0195, TRY_ENTER, TryCatch #2 {IOException -> 0x0195, blocks: (B:95:0x0157, B:99:0x015f, B:101:0x0175, B:103:0x0185, B:106:0x018e, B:122:0x01b8, B:126:0x01d3, B:127:0x01dd, B:125:0x01cb, B:119:0x01ad, B:111:0x0197, B:100:0x0169), top: B:142:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b8 A[Catch: IOException -> 0x0195, TryCatch #2 {IOException -> 0x0195, blocks: (B:95:0x0157, B:99:0x015f, B:101:0x0175, B:103:0x0185, B:106:0x018e, B:122:0x01b8, B:126:0x01d3, B:127:0x01dd, B:125:0x01cb, B:119:0x01ad, B:111:0x0197, B:100:0x0169), top: B:142:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0107 A[PHI: r17
  0x0107: PHI (r17v3 okhttp3.Response$Builder) = (r17v2 okhttp3.Response$Builder), (r17v4 okhttp3.Response$Builder) binds: [B:70:0x00f7, B:73:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0134 A[Catch: IOException -> 0x01df, TryCatch #10 {IOException -> 0x01df, blocks: (B:72:0x00fa, B:74:0x0100, B:76:0x0109, B:89:0x0134, B:91:0x013b, B:92:0x013e, B:93:0x0152), top: B:156:0x00fa }] */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final okhttp3.Response intercept(okhttp3.internal.http.RealInterceptorChain r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.CallServerInterceptor.intercept(okhttp3.internal.http.RealInterceptorChain):okhttp3.Response");
    }
}
