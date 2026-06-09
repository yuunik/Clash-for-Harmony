package com.github.kr328.clash.app.main.profiles;

import androidx.compose.runtime.State;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class ProfilesKt$ProfilesBody$13$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ State $model$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilesKt$ProfilesBody$13$1(State state, Continuation continuation) {
        super(2, continuation);
        this.$model$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ProfilesKt$ProfilesBody$13$1(this.$model$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ProfilesKt$ProfilesBody$13$1 profilesKt$ProfilesBody$13$1 = (ProfilesKt$ProfilesBody$13$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        profilesKt$ProfilesBody$13$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Okio.access$ProfilesBody$lambda$0(this.$model$delegate).updater.reset();
        return Unit.INSTANCE;
    }
}
