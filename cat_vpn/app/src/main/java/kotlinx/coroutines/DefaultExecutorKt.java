package kotlinx.coroutines;

/* JADX INFO: loaded from: classes.dex */
public abstract class DefaultExecutorKt {
    public static final Delay DefaultDelay;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    static {
        /*
            java.lang.String r0 = "kotlinx.coroutines.main.delay"
            int r1 = kotlinx.coroutines.internal.SystemPropsKt__SystemPropsKt.AVAILABLE_PROCESSORS
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> L9
            goto La
        L9:
            r0 = 0
        La:
            if (r0 == 0) goto L11
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 != 0) goto L15
            goto L22
        L15:
            kotlinx.coroutines.scheduling.DefaultScheduler r0 = kotlinx.coroutines.Dispatchers.Default
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.internal.MainDispatcherLoader.dispatcher
            r1 = r0
            kotlinx.coroutines.android.HandlerContext r1 = (kotlinx.coroutines.android.HandlerContext) r1
            kotlinx.coroutines.android.HandlerContext r1 = r1.immediate
            boolean r1 = r0 instanceof kotlinx.coroutines.Delay
            if (r1 != 0) goto L25
        L22:
            kotlinx.coroutines.DefaultExecutor r0 = kotlinx.coroutines.DefaultExecutor.INSTANCE
            goto L27
        L25:
            kotlinx.coroutines.Delay r0 = (kotlinx.coroutines.Delay) r0
        L27:
            kotlinx.coroutines.DefaultExecutorKt.DefaultDelay = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DefaultExecutorKt.<clinit>():void");
    }
}
