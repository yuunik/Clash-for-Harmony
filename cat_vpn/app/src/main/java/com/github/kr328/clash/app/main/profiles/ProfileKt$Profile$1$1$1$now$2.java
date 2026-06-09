package com.github.kr328.clash.app.main.profiles;

import androidx.compose.runtime.ProduceStateScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileKt$Profile$1$1$1$now$2 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;

    public ProfileKt$Profile$1$1$1$now$2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ProfileKt$Profile$1$1$1$now$2 profileKt$Profile$1$1$1$now$2 = new ProfileKt$Profile$1$1$1$now$2(continuation);
        profileKt$Profile$1$1$1$now$2.L$0 = obj;
        return profileKt$Profile$1$1$1$now$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ProfileKt$Profile$1$1$1$now$2) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r6.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            goto L36
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            androidx.compose.runtime.ProduceStateScope r7 = (androidx.compose.runtime.ProduceStateScope) r7
            r1 = r7
            r7 = r6
        L23:
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MINUTES
            r4 = 1
            long r3 = r3.toMillis(r4)
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r3 = kotlin.ResultKt.delay(r3, r7)
            if (r3 != r0) goto L36
            return r0
        L36:
            kotlinx.datetime.Instant$Companion r3 = kotlinx.datetime.Instant.Companion
            r3.getClass()
            kotlinx.datetime.Instant r3 = new kotlinx.datetime.Instant
            j$.time.Clock r4 = j$.time.Clock.systemUTC()
            j$.time.Instant r4 = r4.instant()
            r3.<init>(r4)
            androidx.compose.runtime.ProduceStateScopeImpl r1 = (androidx.compose.runtime.ProduceStateScopeImpl) r1
            r1.setValue(r3)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.ProfileKt$Profile$1$1$1$now$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
