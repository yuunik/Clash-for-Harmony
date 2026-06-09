package com.github.kr328.clash.misc;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultLoggerKt$defaultLoggerProvider$1$log$5 extends AdaptedFunctionReference implements Function3 {
    public static final DefaultLoggerKt$defaultLoggerProvider$1$log$5 INSTANCE = new DefaultLoggerKt$defaultLoggerProvider$1$log$5();

    public DefaultLoggerKt$defaultLoggerProvider$1$log$5() {
        super("wtf", "wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I");
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Log.wtf((String) obj, (String) obj2, (Throwable) obj3);
        return Unit.INSTANCE;
    }
}
