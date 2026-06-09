package com.github.kr328.clash;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import com.github.kr328.clash.app.util.ActivityKt;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class BaseActivity$starter$1$startActivityForResult$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ IIntentCallback $callback;
    public final /* synthetic */ Intent $intent;
    public int label;
    public final /* synthetic */ BaseActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseActivity$starter$1$startActivityForResult$1(BaseActivity baseActivity, Intent intent, IIntentCallback iIntentCallback, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseActivity;
        this.$intent = intent;
        this.$callback = iIntentCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseActivity$starter$1$startActivityForResult$1(this.this$0, this.$intent, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseActivity$starter$1$startActivityForResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        IIntentCallback iIntentCallback = this.$callback;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseActivity baseActivity = this.this$0;
                ActivityResultContracts$StartActivityForResult activityResultContracts$StartActivityForResult = new ActivityResultContracts$StartActivityForResult();
                Intent intent = this.$intent;
                this.label = 1;
                obj = ActivityKt.startActivityForResult(baseActivity, activityResultContracts$StartActivityForResult, intent, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ActivityResult activityResult = (ActivityResult) obj;
            iIntentCallback.onResult(activityResult.mData, activityResult.mResultCode);
        } catch (CancellationException unused) {
            iIntentCallback.onResult(null, 0);
        }
        return Unit.INSTANCE;
    }
}
