package androidx.compose.runtime.snapshots;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class NestedMutableSnapshot extends MutableSnapshot {
    public boolean deactivated;
    public final MutableSnapshot parent;

    public NestedMutableSnapshot(int i, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function12, MutableSnapshot mutableSnapshot) {
        super(i, snapshotIdSet, function1, function12);
        this.parent = mutableSnapshot;
        mutableSnapshot.nestedActivated$runtime_release();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final Okio apply() {
        MutableSnapshot mutableSnapshot = this.parent;
        if (mutableSnapshot.applied || mutableSnapshot.disposed) {
            return new SnapshotApplyResult$Failure();
        }
        Set set = this.modified;
        int i = this.id;
        HashMap mapAccess$optimisticMerges = set != null ? SnapshotKt.access$optimisticMerges(mutableSnapshot, this, mutableSnapshot.getInvalid$runtime_release()) : null;
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            SnapshotKt.access$validateOpen(this);
            if (set == null || set.size() == 0) {
                closeAndReleasePinning$runtime_release();
            } else {
                Okio okioInnerApplyLocked$runtime_release = innerApplyLocked$runtime_release(this.parent.getId(), mapAccess$optimisticMerges, this.parent.getInvalid$runtime_release());
                if (!UnsignedKt.areEqual(okioInnerApplyLocked$runtime_release, SnapshotApplyResult$Success.INSTANCE)) {
                    return okioInnerApplyLocked$runtime_release;
                }
                Set modified$runtime_release = this.parent.getModified$runtime_release();
                Set set2 = modified$runtime_release;
                if (modified$runtime_release == null) {
                    HashSet hashSet = new HashSet();
                    this.parent.setModified(hashSet);
                    set2 = hashSet;
                }
                set2.addAll(set);
            }
            if (this.parent.getId() < i) {
                this.parent.advance$runtime_release();
            }
            MutableSnapshot mutableSnapshot2 = this.parent;
            mutableSnapshot2.setInvalid$runtime_release(mutableSnapshot2.getInvalid$runtime_release().clear(i).andNot(this.previousIds));
            this.parent.recordPrevious$runtime_release(i);
            MutableSnapshot mutableSnapshot3 = this.parent;
            int i2 = this.pinningTrackingHandle;
            this.pinningTrackingHandle = -1;
            if (i2 >= 0) {
                int[] iArr = mutableSnapshot3.previousPinnedSnapshots;
                int length = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                iArrCopyOf[length] = i2;
                mutableSnapshot3.previousPinnedSnapshots = iArrCopyOf;
            } else {
                mutableSnapshot3.getClass();
            }
            MutableSnapshot mutableSnapshot4 = this.parent;
            SnapshotIdSet snapshotIdSet = this.previousIds;
            mutableSnapshot4.getClass();
            synchronized (obj) {
                mutableSnapshot4.previousIds = mutableSnapshot4.previousIds.or(snapshotIdSet);
                MutableSnapshot mutableSnapshot5 = this.parent;
                int[] iArr2 = this.previousPinnedSnapshots;
                mutableSnapshot5.getClass();
                if (!(iArr2.length == 0)) {
                    int[] iArr3 = mutableSnapshot5.previousPinnedSnapshots;
                    if (iArr3.length == 0) {
                        mutableSnapshot5.previousPinnedSnapshots = iArr2;
                    } else {
                        int length2 = iArr3.length;
                        int length3 = iArr2.length;
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                        System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                        mutableSnapshot5.previousPinnedSnapshots = iArrCopyOf2;
                    }
                }
            }
            this.applied = true;
            if (!this.deactivated) {
                this.deactivated = true;
                this.parent.nestedDeactivated$runtime_release();
            }
            return SnapshotApplyResult$Success.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void dispose() {
        if (this.disposed) {
            return;
        }
        super.dispose();
        if (this.deactivated) {
            return;
        }
        this.deactivated = true;
        this.parent.nestedDeactivated$runtime_release();
    }
}
