package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Recomposer $recomposer;
    public final /* synthetic */ WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 $self;
    public final /* synthetic */ LifecycleOwner $source;
    public final /* synthetic */ Ref$ObjectRef $systemDurationScaleSettingConsumer;
    public final /* synthetic */ View $this_createLifecycleAwareWindowRecomposer;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(Ref$ObjectRef ref$ObjectRef, Recomposer recomposer, LifecycleOwner lifecycleOwner, WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2, View view, Continuation continuation) {
        super(2, continuation);
        this.$systemDurationScaleSettingConsumer = ref$ObjectRef;
        this.$recomposer = recomposer;
        this.$source = lifecycleOwner;
        this.$self = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
        this.$this_createLifecycleAwareWindowRecomposer = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.$systemDurationScaleSettingConsumer, this.$recomposer, this.$source, this.$self, this.$this_createLifecycleAwareWindowRecomposer, continuation);
        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.L$0 = obj;
        return windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r3 = r11.$self
            androidx.lifecycle.LifecycleOwner r4 = r11.$source
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L24
            if (r1 != r5) goto L1c
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L19
            goto L92
        L19:
            r12 = move-exception
            goto Lb2
        L1c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L24:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            kotlin.jvm.internal.Ref$ObjectRef r1 = r11.$systemDurationScaleSettingConsumer     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r1 = r1.element     // Catch: java.lang.Throwable -> Lb0
            androidx.compose.ui.platform.MotionDurationScaleImpl r1 = (androidx.compose.ui.platform.MotionDurationScaleImpl) r1     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L60
            android.view.View r7 = r11.$this_createLifecycleAwareWindowRecomposer     // Catch: java.lang.Throwable -> Lb0
            android.content.Context r7 = r7.getContext()     // Catch: java.lang.Throwable -> Lb0
            android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> Lb0
            kotlinx.coroutines.flow.StateFlow r7 = androidx.compose.ui.platform.WindowRecomposer_androidKt.access$getAnimationScaleFlowFor(r7)     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r8 = r7.getValue()     // Catch: java.lang.Throwable -> Lb0
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> Lb0
            float r8 = r8.floatValue()     // Catch: java.lang.Throwable -> Lb0
            androidx.compose.runtime.ParcelableSnapshotMutableState r9 = r1.scaleFactor$delegate     // Catch: java.lang.Throwable -> Lb0
            java.lang.Float r8 = java.lang.Float.valueOf(r8)     // Catch: java.lang.Throwable -> Lb0
            r9.setValue(r8)     // Catch: java.lang.Throwable -> Lb0
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1 r8 = new androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1     // Catch: java.lang.Throwable -> Lb0
            r8.<init>(r7, r1, r6)     // Catch: java.lang.Throwable -> Lb0
            r1 = 3
            r7 = 0
            kotlinx.coroutines.StandaloneCoroutine r12 = rikka.sui.Sui.launch$default(r12, r6, r7, r8, r1)     // Catch: java.lang.Throwable -> Lb0
            goto L61
        L60:
            r12 = r6
        L61:
            androidx.compose.runtime.Recomposer r1 = r11.$recomposer     // Catch: java.lang.Throwable -> Lab
            r11.L$0 = r12     // Catch: java.lang.Throwable -> Lab
            r11.label = r5     // Catch: java.lang.Throwable -> Lab
            r1.getClass()     // Catch: java.lang.Throwable -> Lab
            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2 r5 = new androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2     // Catch: java.lang.Throwable -> Lab
            r5.<init>(r1, r6)     // Catch: java.lang.Throwable -> Lab
            kotlin.coroutines.CoroutineContext r7 = r11._context     // Catch: java.lang.Throwable -> Lab
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion.$$INSTANCE     // Catch: java.lang.Throwable -> Lab
            kotlin.coroutines.CoroutineContext$Element r7 = r7.get(r8)     // Catch: java.lang.Throwable -> Lab
            androidx.compose.runtime.MonotonicFrameClock r7 = (androidx.compose.runtime.MonotonicFrameClock) r7     // Catch: java.lang.Throwable -> Lab
            if (r7 == 0) goto L9f
            androidx.compose.runtime.Recomposer$recompositionRunner$2 r8 = new androidx.compose.runtime.Recomposer$recompositionRunner$2     // Catch: java.lang.Throwable -> Lab
            r8.<init>(r1, r5, r7, r6)     // Catch: java.lang.Throwable -> Lab
            androidx.compose.runtime.BroadcastFrameClock r1 = r1.broadcastFrameClock     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r1 = rikka.sui.Sui.withContext(r1, r8, r11)     // Catch: java.lang.Throwable -> Lab
            if (r1 != r0) goto L89
            goto L8a
        L89:
            r1 = r2
        L8a:
            if (r1 != r0) goto L8d
            goto L8e
        L8d:
            r1 = r2
        L8e:
            if (r1 != r0) goto L91
            return r0
        L91:
            r0 = r12
        L92:
            if (r0 == 0) goto L97
            r0.cancel(r6)
        L97:
            androidx.lifecycle.LifecycleRegistry r12 = r4.getLifecycle()
            r12.removeObserver(r3)
            return r2
        L9f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lab
            java.lang.String r1 = "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext."
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lab
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lab
            throw r0     // Catch: java.lang.Throwable -> Lab
        Lab:
            r0 = move-exception
            r10 = r0
            r0 = r12
            r12 = r10
            goto Lb2
        Lb0:
            r12 = move-exception
            r0 = r6
        Lb2:
            if (r0 == 0) goto Lb7
            r0.cancel(r6)
        Lb7:
            androidx.lifecycle.LifecycleRegistry r0 = r4.getLifecycle()
            r0.removeObserver(r3)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
