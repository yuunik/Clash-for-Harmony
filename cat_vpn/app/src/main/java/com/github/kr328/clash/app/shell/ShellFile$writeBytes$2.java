package com.github.kr328.clash.app.shell;

import java.io.FileNotFoundException;
import java.io.OutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ShellFile$writeBytes$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte[] $data;
    public final /* synthetic */ ShellFile this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellFile$writeBytes$2(ShellFile shellFile, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shellFile;
        this.$data = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShellFile$writeBytes$2(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws FileNotFoundException {
        ShellFile$writeBytes$2 shellFile$writeBytes$2 = (ShellFile$writeBytes$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        shellFile$writeBytes$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws FileNotFoundException {
        ResultKt.throwOnFailure(obj);
        ShellFile shellFile = this.this$0;
        OutputStream outputStreamOpenOutputStream = shellFile.context.getContentResolver().openOutputStream(shellFile.uri);
        Unit unit = Unit.INSTANCE;
        Unit unit2 = null;
        if (outputStreamOpenOutputStream != null) {
            try {
                outputStreamOpenOutputStream.write(this.$data);
                UnsignedKt.closeFinally(outputStreamOpenOutputStream, null);
                unit2 = unit;
            } finally {
            }
        }
        if (unit2 != null) {
            return unit;
        }
        throw new FileNotFoundException("File " + shellFile.uri + " not found");
    }
}
