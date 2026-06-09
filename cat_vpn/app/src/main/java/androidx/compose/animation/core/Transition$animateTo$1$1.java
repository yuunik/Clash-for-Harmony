package androidx.compose.animation.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class Transition$animateTo$1$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ Transition this$0;

    /* JADX INFO: renamed from: androidx.compose.animation.core.Transition$animateTo$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ float $durationScale;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(float f, Object obj, int i) {
            super(1);
            this.$r8$classId = i;
            this.$durationScale = f;
            this.this$0 = obj;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r17) {
            /*
                r16 = this;
                r0 = r16
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                int r2 = r0.$r8$classId
                float r3 = r0.$durationScale
                java.lang.Object r4 = r0.this$0
                switch(r2) {
                    case 0: goto L58;
                    case 1: goto Le;
                    default: goto Ld;
                }
            Ld:
                goto L6f
            Le:
                r2 = r17
                androidx.compose.ui.geometry.Size r2 = (androidx.compose.ui.geometry.Size) r2
                long r5 = r2.packedValue
                float r2 = androidx.compose.ui.geometry.Size.m214getWidthimpl(r5)
                float r2 = r2 * r3
                float r5 = androidx.compose.ui.geometry.Size.m212getHeightimpl(r5)
                float r5 = r5 * r3
                androidx.compose.runtime.MutableState r4 = (androidx.compose.runtime.MutableState) r4
                java.lang.Object r3 = r4.getValue()
                androidx.compose.ui.geometry.Size r3 = (androidx.compose.ui.geometry.Size) r3
                long r6 = r3.packedValue
                float r3 = androidx.compose.ui.geometry.Size.m214getWidthimpl(r6)
                int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                r6 = 1
                r7 = 0
                if (r3 != 0) goto L34
                r3 = r6
                goto L35
            L34:
                r3 = r7
            L35:
                if (r3 == 0) goto L4b
                java.lang.Object r3 = r4.getValue()
                androidx.compose.ui.geometry.Size r3 = (androidx.compose.ui.geometry.Size) r3
                long r8 = r3.packedValue
                float r3 = androidx.compose.ui.geometry.Size.m212getHeightimpl(r8)
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 != 0) goto L48
                goto L49
            L48:
                r6 = r7
            L49:
                if (r6 != 0) goto L57
            L4b:
                long r2 = okio._UtilKt.Size(r2, r5)
                androidx.compose.ui.geometry.Size r5 = new androidx.compose.ui.geometry.Size
                r5.<init>(r2)
                r4.setValue(r5)
            L57:
                return r1
            L58:
                r2 = r17
                java.lang.Number r2 = (java.lang.Number) r2
                long r5 = r2.longValue()
                androidx.compose.animation.core.Transition r4 = (androidx.compose.animation.core.Transition) r4
                boolean r2 = r4.isSeeking()
                if (r2 != 0) goto L6e
                r7 = 1
                long r5 = r5 / r7
                r4.onFrame$animation_core_release(r3, r5)
            L6e:
                return r1
            L6f:
                r7 = r17
                androidx.compose.ui.graphics.drawscope.ContentDrawScope r7 = (androidx.compose.ui.graphics.drawscope.ContentDrawScope) r7
                r2 = r7
                androidx.compose.ui.node.LayoutNodeDrawScope r2 = (androidx.compose.ui.node.LayoutNodeDrawScope) r2
                r2.drawContent()
                r5 = 0
                boolean r6 = androidx.compose.ui.unit.Dp.m455equalsimpl0(r3, r5)
                if (r6 == 0) goto L81
                goto Lae
            L81:
                float r6 = r2.getDensity()
                float r13 = r6 * r3
                long r8 = r2.mo321getSizeNHjbRc()
                float r3 = androidx.compose.ui.geometry.Size.m212getHeightimpl(r8)
                r6 = 2
                float r6 = (float) r6
                float r6 = r13 / r6
                float r3 = r3 - r6
                androidx.compose.foundation.BorderStroke r4 = (androidx.compose.foundation.BorderStroke) r4
                androidx.compose.ui.graphics.Brush r8 = r4.brush
                long r9 = androidx.compose.ui.ActualKt.Offset(r5, r3)
                long r4 = r2.mo321getSizeNHjbRc()
                float r2 = androidx.compose.ui.geometry.Size.m214getWidthimpl(r4)
                long r11 = androidx.compose.ui.ActualKt.Offset(r2, r3)
                r14 = 0
                r15 = 496(0x1f0, float:6.95E-43)
                androidx.compose.ui.graphics.drawscope.DrawScope.m312drawLine1RTmtNc$default(r7, r8, r9, r11, r13, r14, r15)
            Lae:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.Transition$animateTo$1$1.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Transition transition, float f) {
            super(1);
            this.$r8$classId = 0;
            this.this$0 = transition;
            this.$durationScale = f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transition$animateTo$1$1(Transition transition, Continuation continuation) {
        super(2, continuation);
        this.this$0 = transition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Transition$animateTo$1$1 transition$animateTo$1$1 = new Transition$animateTo$1$1(this.this$0, continuation);
        transition$animateTo$1$1.L$0 = obj;
        return transition$animateTo$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Transition$animateTo$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        AnonymousClass1 anonymousClass1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            anonymousClass1 = new AnonymousClass1(this.this$0, Okio.getDurationScale(coroutineScope.getCoroutineContext()));
            this.L$0 = coroutineScope;
            this.label = 1;
        } while (_UtilKt.withFrameNanos(anonymousClass1, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
