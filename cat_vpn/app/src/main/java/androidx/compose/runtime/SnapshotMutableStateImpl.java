package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateRecord;

/* JADX INFO: loaded from: classes.dex */
public abstract class SnapshotMutableStateImpl implements StateObject, MutableState {
    public StateStateRecord next;
    public final SnapshotMutationPolicy policy;

    public final class StateStateRecord extends StateRecord {
        public Object value;

        public StateStateRecord(Object obj) {
            this.value = obj;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void assign(StateRecord stateRecord) {
            this.value = ((StateStateRecord) stateRecord).value;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord create() {
            return new StateStateRecord(this.value);
        }
    }

    public SnapshotMutableStateImpl(Object obj, SnapshotMutationPolicy snapshotMutationPolicy) {
        this.policy = snapshotMutationPolicy;
        this.next = new StateStateRecord(obj);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.next;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return ((StateStateRecord) SnapshotKt.readable(this.next, this)).value;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord mergeRecords(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        if (this.policy.equivalent(((StateStateRecord) stateRecord2).value, ((StateStateRecord) stateRecord3).value)) {
            return stateRecord2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        this.next = (StateStateRecord) stateRecord;
    }

    @Override // androidx.compose.runtime.MutableState
    public final void setValue(Object obj) {
        Snapshot snapshotCurrentSnapshot;
        StateRecord stateRecord;
        StateStateRecord stateStateRecord = (StateStateRecord) SnapshotKt.current(this.next);
        if (this.policy.equivalent(stateStateRecord.value, obj)) {
            return;
        }
        StateStateRecord stateStateRecord2 = this.next;
        Object obj2 = SnapshotKt.lock;
        synchronized (obj2) {
            snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
            if (snapshotCurrentSnapshot.getReadOnly()) {
                snapshotCurrentSnapshot.recordModified$runtime_release(this);
            }
            int id = snapshotCurrentSnapshot.getId();
            if (stateStateRecord.snapshotId == id) {
                stateRecord = stateStateRecord;
            } else {
                synchronized (obj2) {
                    StateRecord stateRecordNewOverwritableRecordLocked = SnapshotKt.newOverwritableRecordLocked(stateStateRecord2, this);
                    stateRecordNewOverwritableRecordLocked.snapshotId = id;
                    snapshotCurrentSnapshot.recordModified$runtime_release(this);
                    stateRecord = stateRecordNewOverwritableRecordLocked;
                }
            }
            ((StateStateRecord) stateRecord).value = obj;
        }
        SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((StateStateRecord) SnapshotKt.current(this.next)).value + ")@" + hashCode();
    }
}
