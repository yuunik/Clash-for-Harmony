package com.github.kr328.clash.app.main.settings.preference;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;

/* JADX INFO: loaded from: classes.dex */
public final class UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 {
    public final /* synthetic */ SnapshotStateList $mutableValue;
    public final /* synthetic */ MutableState $showNewEditor$delegate;

    public UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1(SnapshotStateList snapshotStateList, MutableState mutableState) {
        this.$mutableValue = snapshotStateList;
        this.$showNewEditor$delegate = mutableState;
    }

    public final void commit(Object obj) {
        SnapshotStateList snapshotStateList = this.$mutableValue;
        if (!snapshotStateList.contains(obj)) {
            snapshotStateList.add(obj);
        }
        this.$showNewEditor$delegate.setValue(Boolean.FALSE);
    }
}
