package com.github.kr328.clash.app.shell;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ShellFile$delete$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ShellFile this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellFile$delete$2(ShellFile shellFile, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shellFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShellFile$delete$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShellFile$delete$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        ShellFile shellFile = this.this$0;
        return new Integer(shellFile.context.getContentResolver().delete(shellFile.uri, null, null));
    }
}
