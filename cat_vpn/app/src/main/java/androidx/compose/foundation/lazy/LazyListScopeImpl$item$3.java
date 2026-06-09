package androidx.compose.foundation.lazy;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListScopeImpl$item$3 extends Lambda implements Function4 {
    public final /* synthetic */ Function3 $content;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyListScopeImpl$item$3(ComposableLambdaImpl composableLambdaImpl, int i) {
        super(4);
        this.$r8$classId = i;
        this.$content = composableLambdaImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    @Override // kotlin.jvm.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            r6 = this;
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            int r1 = r6.$r8$classId
            r2 = 4
            r3 = 2
            kotlin.jvm.functions.Function3 r4 = r6.$content
            r5 = 130(0x82, float:1.82E-43)
            switch(r1) {
                case 0: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L49
        Le:
            androidx.compose.foundation.lazy.LazyItemScopeImpl r7 = (androidx.compose.foundation.lazy.LazyItemScopeImpl) r7
            java.lang.Number r8 = (java.lang.Number) r8
            r8.intValue()
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r8 = r10.intValue()
            r10 = r8 & 14
            if (r10 != 0) goto L2d
            r10 = r9
            androidx.compose.runtime.ComposerImpl r10 = (androidx.compose.runtime.ComposerImpl) r10
            boolean r10 = r10.changed(r7)
            if (r10 == 0) goto L2b
            goto L2c
        L2b:
            r2 = r3
        L2c:
            r8 = r8 | r2
        L2d:
            r10 = r8 & 651(0x28b, float:9.12E-43)
            if (r10 != r5) goto L3f
            r10 = r9
            androidx.compose.runtime.ComposerImpl r10 = (androidx.compose.runtime.ComposerImpl) r10
            boolean r1 = r10.getSkipping()
            if (r1 != 0) goto L3b
            goto L3f
        L3b:
            r10.skipToGroupEnd()
            goto L48
        L3f:
            r8 = r8 & 14
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.invoke(r7, r9, r8)
        L48:
            return r0
        L49:
            androidx.compose.foundation.lazy.grid.LazyGridItemScope r7 = (androidx.compose.foundation.lazy.grid.LazyGridItemScope) r7
            java.lang.Number r8 = (java.lang.Number) r8
            r8.intValue()
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r8 = r10.intValue()
            r10 = r8 & 14
            if (r10 != 0) goto L68
            r10 = r9
            androidx.compose.runtime.ComposerImpl r10 = (androidx.compose.runtime.ComposerImpl) r10
            boolean r10 = r10.changed(r7)
            if (r10 == 0) goto L66
            goto L67
        L66:
            r2 = r3
        L67:
            r8 = r8 | r2
        L68:
            r10 = r8 & 651(0x28b, float:9.12E-43)
            if (r10 != r5) goto L7a
            r10 = r9
            androidx.compose.runtime.ComposerImpl r10 = (androidx.compose.runtime.ComposerImpl) r10
            boolean r1 = r10.getSkipping()
            if (r1 != 0) goto L76
            goto L7a
        L76:
            r10.skipToGroupEnd()
            goto L83
        L7a:
            r8 = r8 & 14
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.invoke(r7, r9, r8)
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListScopeImpl$item$3.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
