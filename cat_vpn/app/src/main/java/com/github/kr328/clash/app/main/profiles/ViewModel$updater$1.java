package com.github.kr328.clash.app.main.profiles;

import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.Sessions$CreateSessionSpec;
import com.github.kr328.clash.misc.Logger;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$updater$1 extends SuspendLambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewModel$updater$1(ViewModel viewModel, Continuation continuation, int i) {
        super(3, continuation);
        this.$r8$classId = i;
        this.this$0 = viewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        ViewModel viewModel = this.this$0;
        switch (i) {
            case 0:
                ViewModel$updater$1 viewModel$updater$1 = new ViewModel$updater$1(viewModel, (Continuation) obj3, 0);
                viewModel$updater$1.L$0 = (Profiles.Profile) obj2;
                return viewModel$updater$1.invokeSuspend(unit);
            default:
                ViewModel$updater$1 viewModel$updater$12 = new ViewModel$updater$1(viewModel, (Continuation) obj3, 1);
                viewModel$updater$12.L$0 = (Sessions$CreateSessionSpec) obj2;
                return viewModel$updater$12.invokeSuspend(unit);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Profiles.Profile profile;
        Exception e;
        Profiles.Profile profile2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.$r8$classId;
        ViewModel viewModel = this.this$0;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.label;
                int i4 = 2;
                try {
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        profile = (Profiles.Profile) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Logger.debug$default("Profiles", "[Finish] update", null, new ViewModel$update$1(profile, i4), 4);
                            return Unit.INSTANCE;
                        } catch (Exception e2) {
                            e = e2;
                            Logger.debug$default("Profiles", "[Err] update", null, new MainActivity.AnonymousClass2.AnonymousClass1(profile, 8, e), 4);
                            throw e;
                        }
                    }
                    ResultKt.throwOnFailure(obj);
                    Profiles.Profile profile3 = (Profiles.Profile) this.L$0;
                    Logger.debug$default("Profiles", "[Run] update", null, new ViewModel$update$1(profile3, i2), 4);
                    try {
                        Profiles profiles = viewModel.context.api.profiles;
                        UUID uuid = profile3.id;
                        this.L$0 = profile3;
                        this.label = 1;
                        if (profiles.update(uuid, this) == profile2) {
                            return profile2;
                        }
                        profile = profile3;
                        Logger.debug$default("Profiles", "[Finish] update", null, new ViewModel$update$1(profile, i4), 4);
                        return Unit.INSTANCE;
                    } catch (Exception e3) {
                        profile = profile3;
                        e = e3;
                        Logger.debug$default("Profiles", "[Err] update", null, new MainActivity.AnonymousClass2.AnonymousClass1(profile, 8, e), 4);
                        throw e;
                    } catch (Throwable th) {
                        profile2 = profile3;
                        th = th;
                        Logger.debug$default("Profiles", "[Finish] update", null, new ViewModel$update$1(profile2, i4), 4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            default:
                int i5 = this.label;
                if (i5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Sessions$CreateSessionSpec sessions$CreateSessionSpec = (Sessions$CreateSessionSpec) this.L$0;
                    General general = viewModel.context.api.sessions;
                    this.label = 1;
                    obj = general.newSession(sessions$CreateSessionSpec, this);
                    if (obj == profile2) {
                        return profile2;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
        }
    }
}
