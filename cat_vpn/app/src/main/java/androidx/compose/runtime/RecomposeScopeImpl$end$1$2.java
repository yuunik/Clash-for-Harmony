package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.internal.JsonPath;

/* JADX INFO: loaded from: classes.dex */
public final class RecomposeScopeImpl$end$1$2 extends Lambda implements Function1 {
    public final /* synthetic */ Object $instances;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int $token;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecomposeScopeImpl$end$1$2(DerivedSnapshotState derivedSnapshotState, JsonPath jsonPath, int i) {
        super(1);
        this.$r8$classId = 3;
        this.this$0 = derivedSnapshotState;
        this.$instances = jsonPath;
        this.$token = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.RecomposeScopeImpl$end$1$2.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RecomposeScopeImpl$end$1$2(Object obj, int i, Object obj2, int i2) {
        super(1);
        this.$r8$classId = i2;
        this.this$0 = obj;
        this.$token = i;
        this.$instances = obj2;
    }
}
