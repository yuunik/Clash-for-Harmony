package com.github.kr328.clash.misc;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultLoggerKt$defaultLoggerProvider$1$log$4 extends AdaptedFunctionReference implements Function3 {
    public static final DefaultLoggerKt$defaultLoggerProvider$1$log$4 INSTANCE = new DefaultLoggerKt$defaultLoggerProvider$1$log$4();

    public DefaultLoggerKt$defaultLoggerProvider$1$log$4() {
        super("e", "e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I");
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Log.e((String) obj, (String) obj2, (Throwable) obj3);
        return Unit.INSTANCE;
    }
}
