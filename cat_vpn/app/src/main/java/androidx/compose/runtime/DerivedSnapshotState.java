package androidx.compose.runtime;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateRecord;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.internal.JsonPath;

/* JADX INFO: loaded from: classes.dex */
public final class DerivedSnapshotState implements StateObject, State {
    public final Function0 calculation;
    public ResultRecord first = new ResultRecord();

    public final class ResultRecord extends StateRecord {
        public static final Object Unset = new Object();
        public JsonPath dependencies;
        public Object result = Unset;
        public int resultHash;

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void assign(StateRecord stateRecord) {
            ResultRecord resultRecord = (ResultRecord) stateRecord;
            this.dependencies = resultRecord.dependencies;
            this.result = resultRecord.result;
            this.resultHash = resultRecord.resultHash;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord create() {
            return new ResultRecord();
        }

        public final int readableHash(DerivedSnapshotState derivedSnapshotState, Snapshot snapshot) {
            JsonPath jsonPath;
            StateRecord stateRecordCurrentRecord;
            synchronized (SnapshotKt.lock) {
                jsonPath = this.dependencies;
            }
            int iIdentityHashCode = 7;
            if (jsonPath != null) {
                MutableVector mutableVector = (MutableVector) SnapshotStateKt__DerivedStateKt.derivedStateObservers.get();
                int i = 0;
                if (mutableVector == null) {
                    mutableVector = new MutableVector(new Pair[0]);
                }
                int i2 = mutableVector.size;
                if (i2 > 0) {
                    Object[] objArr = mutableVector.content;
                    int i3 = 0;
                    do {
                        ((Function1) ((Pair) objArr[i3]).first).invoke(derivedSnapshotState);
                        i3++;
                    } while (i3 < i2);
                }
                try {
                    int i4 = jsonPath.currentDepth;
                    for (int i5 = 0; i5 < i4; i5++) {
                        StateObject stateObject = (StateObject) jsonPath.currentObjectPath[i5];
                        if (((Number) ((Object[]) jsonPath.indicies)[i5]).intValue() == 1) {
                            if (stateObject instanceof DerivedSnapshotState) {
                                DerivedSnapshotState derivedSnapshotState2 = (DerivedSnapshotState) stateObject;
                                StateRecord stateRecord = SnapshotKt.readable(derivedSnapshotState2.first, snapshot.getId(), snapshot.getInvalid$runtime_release());
                                if (stateRecord == null) {
                                    SnapshotKt.readError();
                                    throw null;
                                }
                                stateRecordCurrentRecord = derivedSnapshotState2.currentRecord((ResultRecord) stateRecord, snapshot, false, derivedSnapshotState2.calculation);
                            } else {
                                stateRecordCurrentRecord = SnapshotKt.readable(stateObject.getFirstStateRecord(), snapshot.getId(), snapshot.getInvalid$runtime_release());
                                if (stateRecordCurrentRecord == null) {
                                    SnapshotKt.readError();
                                    throw null;
                                }
                            }
                            iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(stateRecordCurrentRecord)) * 31) + stateRecordCurrentRecord.snapshotId;
                        }
                    }
                    int i6 = mutableVector.size;
                    if (i6 > 0) {
                        Object[] objArr2 = mutableVector.content;
                        do {
                            ((Function1) ((Pair) objArr2[i]).second).invoke(derivedSnapshotState);
                            i++;
                        } while (i < i6);
                    }
                } catch (Throwable th) {
                    int i7 = mutableVector.size;
                    if (i7 > 0) {
                        Object[] objArr3 = mutableVector.content;
                        do {
                            ((Function1) ((Pair) objArr3[i]).second).invoke(derivedSnapshotState);
                            i++;
                        } while (i < i7);
                    }
                    throw th;
                }
            }
            return iIdentityHashCode;
        }
    }

    public DerivedSnapshotState(Function0 function0) {
        this.calculation = function0;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.DerivedSnapshotState.ResultRecord currentRecord(androidx.compose.runtime.DerivedSnapshotState.ResultRecord r9, androidx.compose.runtime.snapshots.Snapshot r10, boolean r11, kotlin.jvm.functions.Function0 r12) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedSnapshotState.currentRecord(androidx.compose.runtime.DerivedSnapshotState$ResultRecord, androidx.compose.runtime.snapshots.Snapshot, boolean, kotlin.jvm.functions.Function0):androidx.compose.runtime.DerivedSnapshotState$ResultRecord");
    }

    public final Object getCurrentValue() {
        return currentRecord((ResultRecord) SnapshotKt.current(this.first), SnapshotKt.currentSnapshot(), false, this.calculation).result;
    }

    public final Object[] getDependencies() {
        Object[] objArr;
        JsonPath jsonPath = currentRecord((ResultRecord) SnapshotKt.current(this.first), SnapshotKt.currentSnapshot(), false, this.calculation).dependencies;
        return (jsonPath == null || (objArr = jsonPath.currentObjectPath) == null) ? new Object[0] : objArr;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        Function1 readObserver$runtime_release = SnapshotKt.currentSnapshot().getReadObserver$runtime_release();
        if (readObserver$runtime_release != null) {
            readObserver$runtime_release.invoke(this);
        }
        return currentRecord((ResultRecord) SnapshotKt.current(this.first), SnapshotKt.currentSnapshot(), true, this.calculation).result;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        this.first = (ResultRecord) stateRecord;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.current(this.first);
        sb.append(resultRecord.result != ResultRecord.Unset && resultRecord.resultHash == resultRecord.readableHash(this, SnapshotKt.currentSnapshot()) ? String.valueOf(resultRecord.result) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
