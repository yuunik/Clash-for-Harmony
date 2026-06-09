package com.github.kr328.clash.app.main.profiles;

import com.github.kr328.clash.app.api.API;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.main.profiles.ViewModel$delete$1;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class SessionsKt$releaseSession$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ UUID $sessionId;
    public final /* synthetic */ API $this_releaseSession;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionsKt$releaseSession$1(API api, UUID uuid, Continuation continuation) {
        super(2, continuation);
        this.$this_releaseSession = api;
        this.$sessionId = uuid;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SessionsKt$releaseSession$1(this.$this_releaseSession, this.$sessionId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SessionsKt$releaseSession$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        UUID uuid = this.$sessionId;
        int i2 = 1;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                General general = this.$this_releaseSession.sessions;
                this.label = 1;
                if (general.deleteSession(uuid, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            ArrayList arrayList = Logger.providers;
            Logger.log(3, "Sessions", "Release session failed", e, new ViewModel$delete$1.AnonymousClass1(uuid, i2));
        }
        return Unit.INSTANCE;
    }
}
