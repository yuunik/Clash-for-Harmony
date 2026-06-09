package com.github.kr328.clash;

import androidx.compose.ui.ActualKt;
import com.github.kr328.clash.core.LockInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class AliveLocks {
    public static final LinkedHashMap locks;
    public static final ReadonlyStateFlow updatingTasks;
    public static final StateFlowImpl updatingTasksState;
    public static final ReadonlyStateFlow usingListeners;
    public static final StateFlowImpl usingListenersState;

    static {
        StateFlowImpl stateFlowImplMutableStateFlow = ActualKt.MutableStateFlow(0);
        usingListenersState = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = ActualKt.MutableStateFlow(0);
        updatingTasksState = stateFlowImplMutableStateFlow2;
        usingListeners = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        updatingTasks = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        locks = new LinkedHashMap();
    }

    public static void updateLocksStatusLocked() {
        int i;
        LinkedHashMap linkedHashMap = locks;
        int i2 = 0;
        if (linkedHashMap.isEmpty()) {
            i = 0;
        } else {
            Iterator it = linkedHashMap.entrySet().iterator();
            i = 0;
            while (it.hasNext()) {
                LockInfo lockInfo = (LockInfo) ((Map.Entry) it.next()).getValue();
                int i__offset = lockInfo.__offset(4);
                if ((i__offset != 0 ? lockInfo.bb.get(i__offset + lockInfo.bb_pos) : (byte) 0) == 0) {
                    i++;
                }
            }
        }
        usingListenersState.setValue(Integer.valueOf(i));
        if (!linkedHashMap.isEmpty()) {
            Iterator it2 = linkedHashMap.entrySet().iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                LockInfo lockInfo2 = (LockInfo) ((Map.Entry) it2.next()).getValue();
                int i__offset2 = lockInfo2.__offset(4);
                if ((i__offset2 != 0 ? lockInfo2.bb.get(i__offset2 + lockInfo2.bb_pos) : (byte) 0) == 1) {
                    i3++;
                }
            }
            i2 = i3;
        }
        updatingTasksState.setValue(Integer.valueOf(i2));
    }
}
