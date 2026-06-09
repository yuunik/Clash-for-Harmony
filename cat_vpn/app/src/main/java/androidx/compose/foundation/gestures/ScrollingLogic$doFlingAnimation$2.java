package androidx.compose.foundation.gestures;

import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ long $available;
    public final /* synthetic */ Ref$LongRef $result;
    public long J$0;
    public /* synthetic */ Object L$0;
    public ScrollingLogic L$1;
    public Ref$LongRef L$2;
    public int label;
    public final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(ScrollingLogic scrollingLogic, Ref$LongRef ref$LongRef, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic;
        this.$result = ref$LongRef;
        this.$available = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.this$0, this.$result, this.$available, continuation);
        scrollingLogic$doFlingAnimation$2.L$0 = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScrollingLogic$doFlingAnimation$2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        final ScrollingLogic scrollingLogic;
        Ref$LongRef ref$LongRef;
        long j;
        ScrollingLogic scrollingLogic2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Orientation orientation = Orientation.Horizontal;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScrollScope scrollScope = (ScrollScope) this.L$0;
            scrollingLogic = this.this$0;
            final Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(scrollingLogic, 7, scrollScope);
            ScrollScope scrollScope2 = new ScrollScope() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$scope$1
                @Override // androidx.compose.foundation.gestures.ScrollScope
                public final float scrollBy(float f) {
                    ScrollingLogic scrollingLogic3 = scrollingLogic;
                    return scrollingLogic3.m44toFloatk4lQ0M(((Offset) latch$await$2$2.invoke(new Offset(scrollingLogic3.m45toOffsettuRUvjQ(f)))).packedValue);
                }
            };
            DefaultFlingBehavior defaultFlingBehavior = scrollingLogic.flingBehavior;
            ref$LongRef = this.$result;
            long j2 = ref$LongRef.element;
            Orientation orientation2 = scrollingLogic.orientation;
            long j3 = this.$available;
            float fM478getXimpl = orientation2 == orientation ? Velocity.m478getXimpl(j3) : Velocity.m479getYimpl(j3);
            if (scrollingLogic.reverseDirection) {
                fM478getXimpl *= -1;
            }
            this.L$0 = scrollingLogic;
            this.L$1 = scrollingLogic;
            this.L$2 = ref$LongRef;
            this.J$0 = j2;
            this.label = 1;
            defaultFlingBehavior.getClass();
            obj = Sui.withContext(defaultFlingBehavior.motionDurationScale, new DefaultFlingBehavior$performFling$2(fM478getXimpl, defaultFlingBehavior, scrollScope2, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            j = j2;
            scrollingLogic2 = scrollingLogic;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            ref$LongRef = this.L$2;
            scrollingLogic = this.L$1;
            scrollingLogic2 = (ScrollingLogic) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        float fFloatValue = ((Number) obj).floatValue();
        if (scrollingLogic2.reverseDirection) {
            fFloatValue *= -1;
        }
        Orientation orientation3 = scrollingLogic.orientation;
        float f = 0.0f;
        if (orientation3 == orientation) {
            i2 = 2;
        } else {
            f = fFloatValue;
            fFloatValue = 0.0f;
        }
        ref$LongRef.element = Velocity.m477copyOhffZ5M$default(j, fFloatValue, f, i2);
        return Unit.INSTANCE;
    }
}
