package kotlinx.coroutines.internal;

import androidx.compose.runtime.snapshots.ReadonlySnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ExceptionsConstructorKt$safeCtor$1 extends Lambda implements Function1 {
    public final /* synthetic */ Function1 $block;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ExceptionsConstructorKt$safeCtor$1(int i, Function1 function1) {
        super(1);
        this.$r8$classId = i;
        this.$block = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object failure;
        int i;
        switch (this.$r8$classId) {
            case 0:
                Throwable th = (Throwable) obj;
                try {
                    Throwable th2 = (Throwable) this.$block.invoke(th);
                    boolean zAreEqual = UnsignedKt.areEqual(th.getMessage(), th2.getMessage());
                    failure = th2;
                    if (!zAreEqual) {
                        boolean zAreEqual2 = UnsignedKt.areEqual(th2.getMessage(), th.toString());
                        failure = th2;
                        if (!zAreEqual2) {
                            failure = null;
                        }
                    }
                } catch (Throwable th3) {
                    failure = new Result.Failure(th3);
                }
                return (Throwable) (failure instanceof Result.Failure ? null : failure);
            case 1:
                return new IntSize(m584invokemzRDjE0(((IntSize) obj).packedValue));
            case 2:
                return new IntSize(m584invokemzRDjE0(((IntSize) obj).packedValue));
            case 3:
                return new IntSize(m584invokemzRDjE0(((IntSize) obj).packedValue));
            case 4:
                return new IntSize(m584invokemzRDjE0(((IntSize) obj).packedValue));
            case 5:
                return new IntOffset(m583invokemHKZG7I(((IntSize) obj).packedValue));
            case 6:
                return new IntOffset(m583invokemHKZG7I(((IntSize) obj).packedValue));
            case 7:
                return this.$block.invoke(Long.valueOf(((Number) obj).longValue() / 1));
            case 8:
            case 9:
            default:
                long j = ((Offset) obj).packedValue;
                this.$block.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            case 10:
                SnapshotIdSet snapshotIdSet = (SnapshotIdSet) obj;
                synchronized (SnapshotKt.lock) {
                    i = SnapshotKt.nextSnapshotId;
                    SnapshotKt.nextSnapshotId = i + 1;
                }
                return new ReadonlySnapshot(i, snapshotIdSet, this.$block);
            case 11:
                Snapshot snapshot = (Snapshot) this.$block.invoke((SnapshotIdSet) obj);
                synchronized (SnapshotKt.lock) {
                    SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(snapshot.getId());
                }
                return snapshot;
        }
    }

    /* JADX INFO: renamed from: invoke-mHKZG7I, reason: not valid java name */
    public final long m583invokemHKZG7I(long j) {
        int i = this.$r8$classId;
        Function1 function1 = this.$block;
        switch (i) {
        }
        return ResultKt.IntOffset(0, ((Number) function1.invoke(Integer.valueOf(IntSize.m468getHeightimpl(j)))).intValue());
    }

    /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
    public final long m584invokemzRDjE0(long j) {
        int i = this.$r8$classId;
        Function1 function1 = this.$block;
        switch (i) {
            case 1:
                return UnsignedKt.IntSize(((Number) function1.invoke(Integer.valueOf((int) (j >> 32)))).intValue(), IntSize.m468getHeightimpl(j));
            case 2:
                return UnsignedKt.IntSize((int) (j >> 32), ((Number) function1.invoke(Integer.valueOf(IntSize.m468getHeightimpl(j)))).intValue());
            case 3:
                return UnsignedKt.IntSize(((Number) function1.invoke(Integer.valueOf((int) (j >> 32)))).intValue(), IntSize.m468getHeightimpl(j));
            default:
                return UnsignedKt.IntSize((int) (j >> 32), ((Number) function1.invoke(Integer.valueOf(IntSize.m468getHeightimpl(j)))).intValue());
        }
    }
}
