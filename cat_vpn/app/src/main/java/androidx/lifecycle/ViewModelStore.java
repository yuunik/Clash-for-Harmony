package androidx.lifecycle;

import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData;
import androidx.compose.ui.input.pointer.PointerInputEvent;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.input.pointer.PositionCalculator;
import androidx.compose.ui.platform.AndroidComposeView;
import com.github.kr328.clash.misc.BugReportBuilder;
import java.io.Closeable;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelStore {
    public final /* synthetic */ int $r8$classId;
    public final AbstractMap map;

    public ViewModelStore(int i) {
        this.$r8$classId = i;
        if (i == 1) {
            this.map = new LinkedHashMap();
            return;
        }
        if (i == 2) {
            this.map = new HashMap();
        } else if (i != 3) {
            this.map = new LinkedHashMap();
        } else {
            this.map = new ConcurrentHashMap(16);
        }
    }

    public final void clear() {
        switch (this.$r8$classId) {
            case 0:
                for (SavedStateHandlesVM savedStateHandlesVM : this.map.values()) {
                    HashMap map = savedStateHandlesVM.mBagOfTags;
                    if (map != null) {
                        synchronized (map) {
                            for (Object obj : savedStateHandlesVM.mBagOfTags.values()) {
                                if (obj instanceof Closeable) {
                                    try {
                                        ((Closeable) obj).close();
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                            }
                        }
                    }
                    LinkedHashSet linkedHashSet = savedStateHandlesVM.mCloseables;
                    if (linkedHashSet != null) {
                        synchronized (linkedHashSet) {
                            for (Closeable closeable : savedStateHandlesVM.mCloseables) {
                                if (closeable instanceof Closeable) {
                                    try {
                                        closeable.close();
                                    } catch (IOException e2) {
                                        throw new RuntimeException(e2);
                                    }
                                }
                            }
                        }
                    }
                }
                this.map.clear();
                return;
            default:
                this.map.clear();
                return;
        }
    }

    public final BugReportBuilder produce(PointerInputEvent pointerInputEvent, PositionCalculator positionCalculator) {
        boolean z;
        long j;
        long j2;
        int i;
        List list = pointerInputEvent.pointers;
        LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            PointerInputEventData pointerInputEventData = (PointerInputEventData) list.get(i2);
            AbstractMap abstractMap = this.map;
            PointerInputChangeEventProducer$PointerInputData pointerInputChangeEventProducer$PointerInputData = (PointerInputChangeEventProducer$PointerInputData) abstractMap.get(new PointerId(pointerInputEventData.id));
            if (pointerInputChangeEventProducer$PointerInputData == null) {
                j2 = pointerInputEventData.uptime;
                j = pointerInputEventData.position;
                z = false;
            } else {
                long jM388screenToLocalMKHz9U = ((AndroidComposeView) positionCalculator).m388screenToLocalMKHz9U(pointerInputChangeEventProducer$PointerInputData.positionOnScreen);
                long j3 = pointerInputChangeEventProducer$PointerInputData.uptime;
                z = pointerInputChangeEventProducer$PointerInputData.down;
                j = jM388screenToLocalMKHz9U;
                j2 = j3;
            }
            long j4 = pointerInputEventData.id;
            linkedHashMap.put(new PointerId(j4), new PointerInputChange(j4, pointerInputEventData.uptime, pointerInputEventData.position, pointerInputEventData.down, pointerInputEventData.pressure, j2, j, z, pointerInputEventData.type, pointerInputEventData.historical, pointerInputEventData.scrollDelta));
            boolean z2 = pointerInputEventData.down;
            long j5 = pointerInputEventData.id;
            if (z2) {
                i = i2;
                abstractMap.put(new PointerId(j5), new PointerInputChangeEventProducer$PointerInputData(pointerInputEventData.uptime, pointerInputEventData.positionOnScreen, z2));
            } else {
                i = i2;
                abstractMap.remove(new PointerId(j5));
            }
            i2 = i + 1;
        }
        return new BugReportBuilder(linkedHashMap, pointerInputEvent);
    }
}
