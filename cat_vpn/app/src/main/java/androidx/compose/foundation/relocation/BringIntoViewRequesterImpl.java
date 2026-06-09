package androidx.compose.foundation.relocation;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class BringIntoViewRequesterImpl implements BringIntoViewRequester {
    public final MutableVector modifiers = new MutableVector(new BringIntoViewRequesterModifier[16]);

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public Rect L$0;
        public Object[] L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BringIntoViewRequesterImpl.this.bringIntoView(null, this);
        }
    }

    /* JADX WARN: Path cross not found for [B:26:0x0078, B:23:0x006b], limit reached: 33 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object bringIntoView(androidx.compose.ui.geometry.Rect r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r14
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            int r13 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object[] r5 = r0.L$1
            androidx.compose.ui.geometry.Rect r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r6
            r6 = r5
            r5 = r3
            r3 = r2
            r2 = r1
            goto L7c
        L36:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3e:
            kotlin.ResultKt.throwOnFailure(r14)
            androidx.compose.runtime.collection.MutableVector r14 = r12.modifiers
            int r2 = r14.size
            if (r2 <= 0) goto L80
            java.lang.Object[] r14 = r14.content
            r5 = 0
            r6 = r14
            r14 = r13
            r13 = r5
            r5 = r3
            r3 = r2
            r2 = r1
        L50:
            r7 = r6[r13]
            androidx.compose.foundation.relocation.BringIntoViewRequesterModifier r7 = (androidx.compose.foundation.relocation.BringIntoViewRequesterModifier) r7
            r0.L$0 = r14
            r0.L$1 = r6
            r0.I$0 = r3
            r0.I$1 = r13
            r0.label = r4
            androidx.compose.foundation.relocation.BringIntoViewParent r8 = r7.localParent
            if (r8 != 0) goto L64
            androidx.compose.foundation.relocation.BringIntoViewParent r8 = r7.defaultParent
        L64:
            androidx.compose.ui.layout.LayoutCoordinates r9 = r7.getLayoutCoordinates()
            if (r9 != 0) goto L6b
            goto L78
        L6b:
            androidx.compose.ui.node.NodeCoordinator$invoke$1 r10 = new androidx.compose.ui.node.NodeCoordinator$invoke$1
            r11 = 4
            r10.<init>(r14, r11, r7)
            java.lang.Object r7 = r8.bringChildIntoView(r9, r10, r0)
            if (r7 != r1) goto L78
            goto L79
        L78:
            r7 = r5
        L79:
            if (r7 != r2) goto L7c
            return r2
        L7c:
            int r13 = r13 + r4
            if (r13 < r3) goto L50
            r3 = r5
        L80:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.bringIntoView(androidx.compose.ui.geometry.Rect, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
