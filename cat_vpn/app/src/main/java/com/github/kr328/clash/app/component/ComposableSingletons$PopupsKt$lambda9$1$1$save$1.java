package com.github.kr328.clash.app.component;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.MutableState;
import com.github.kr328.clash.ShizukuService$Companion$withBound$3;
import com.github.kr328.clash.app.shell.BugReporter;
import com.github.kr328.clash.app.shell.BugReporter$dumpAndSave$2;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import rikka.sui.Sui;

/* JADX INFO: renamed from: com.github.kr328.clash.app.component.ComposableSingletons$PopupsKt$lambda-9$1$1$save$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$PopupsKt$lambda9$1$1$save$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $encrypt;
    public final /* synthetic */ BugReporter $reporter;
    public final /* synthetic */ MutableState $saving$delegate;
    public final /* synthetic */ SnackbarHostState $toasts;
    public Exception L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableSingletons$PopupsKt$lambda9$1$1$save$1(BugReporter bugReporter, boolean z, SnackbarHostState snackbarHostState, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$reporter = bugReporter;
        this.$encrypt = z;
        this.$toasts = snackbarHostState;
        this.$saving$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ComposableSingletons$PopupsKt$lambda9$1$1$save$1(this.$reporter, this.$encrypt, this.$toasts, this.$saving$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposableSingletons$PopupsKt$lambda9$1$1$save$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Exception exc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        boolean z = this.$encrypt;
        MutableState mutableState = this.$saving$delegate;
        try {
        } catch (Exception e) {
            mutableState.setValue(Boolean.FALSE);
            Object message = e.getMessage();
            if (message == null) {
                message = e;
            }
            String str = "Create failed: " + message;
            this.L$0 = e;
            this.label = 2;
            if (SnackbarHostState.showSnackbar$default(this.$toasts, str, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            exc = e;
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableState.setValue(Boolean.TRUE);
            BugReporter bugReporter = this.$reporter;
            this.label = 1;
            bugReporter.getClass();
            Object objWithContext = Sui.withContext(Dispatchers.IO, new BugReporter$dumpAndSave$2(bugReporter, z, null), this);
            if (objWithContext != coroutineSingletons) {
                objWithContext = unit;
            }
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                exc = this.L$0;
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = Logger.providers;
                Logger.log(3, "BugReport", "Create failed", exc, new ShizukuService$Companion$withBound$3(2, z));
                return unit;
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue(Boolean.FALSE);
        return unit;
    }
}
