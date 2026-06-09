package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.ObserverHandle;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function0 $block;
    public /* synthetic */ Object L$0;
    public Set L$1;
    public Function1 L$2;
    public Channel L$3;
    public ObserverHandle L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$block = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(this.$block, continuation);
        snapshotStateKt__SnapshotFlowKt$snapshotFlow$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:35:0x00c1, B:59:0x010a], limit reached: 113 */
    /* JADX WARN: Path cross not found for [B:59:0x010a, B:35:0x00c1], limit reached: 113 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[Catch: all -> 0x0154, TryCatch #0 {all -> 0x0154, blocks: (B:11:0x002a, B:33:0x00bc, B:35:0x00c1, B:37:0x00cb, B:60:0x010b, B:64:0x0115, B:67:0x011c, B:71:0x0134, B:73:0x013d, B:85:0x015e, B:86:0x0161, B:30:0x00a7, B:40:0x00d2, B:41:0x00d6, B:43:0x00dc, B:46:0x00e7, B:49:0x00ee, B:50:0x00f2, B:52:0x00f8, B:14:0x0040, B:21:0x0078, B:25:0x008d, B:95:0x0170, B:96:0x0173, B:68:0x0129, B:70:0x0131, B:83:0x015a, B:84:0x015d, B:22:0x0082, B:24:0x008a, B:93:0x016c, B:94:0x016f), top: B:102:0x000b, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011c A[Catch: all -> 0x0154, TRY_LEAVE, TryCatch #0 {all -> 0x0154, blocks: (B:11:0x002a, B:33:0x00bc, B:35:0x00c1, B:37:0x00cb, B:60:0x010b, B:64:0x0115, B:67:0x011c, B:71:0x0134, B:73:0x013d, B:85:0x015e, B:86:0x0161, B:30:0x00a7, B:40:0x00d2, B:41:0x00d6, B:43:0x00dc, B:46:0x00e7, B:49:0x00ee, B:50:0x00f2, B:52:0x00f8, B:14:0x0040, B:21:0x0078, B:25:0x008d, B:95:0x0170, B:96:0x0173, B:68:0x0129, B:70:0x0131, B:83:0x015a, B:84:0x015d, B:22:0x0082, B:24:0x008a, B:93:0x016c, B:94:0x016f), top: B:102:0x000b, inners: #1, #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0162 -> B:30:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
