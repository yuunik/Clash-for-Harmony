package androidx.compose.ui.input.pointer;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class PointerInputEventData {
    public final boolean down;
    public final List historical;
    public final long id;
    public final boolean issuesEnterExit;
    public final long position;
    public final long positionOnScreen;
    public final float pressure;
    public final long scrollDelta;
    public final int type;
    public final long uptime;

    public PointerInputEventData(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5) {
        this.id = j;
        this.uptime = j2;
        this.positionOnScreen = j3;
        this.position = j4;
        this.down = z;
        this.pressure = f;
        this.type = i;
        this.issuesEnterExit = z2;
        this.historical = arrayList;
        this.scrollDelta = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerInputEventData)) {
            return false;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) obj;
        if (PointerId.m330equalsimpl0(this.id, pointerInputEventData.id) && this.uptime == pointerInputEventData.uptime && Offset.m201equalsimpl0(this.positionOnScreen, pointerInputEventData.positionOnScreen) && Offset.m201equalsimpl0(this.position, pointerInputEventData.position) && this.down == pointerInputEventData.down && Float.compare(this.pressure, pointerInputEventData.pressure) == 0) {
            return (this.type == pointerInputEventData.type) && this.issuesEnterExit == pointerInputEventData.issuesEnterExit && UnsignedKt.areEqual(this.historical, pointerInputEventData.historical) && Offset.m201equalsimpl0(this.scrollDelta, pointerInputEventData.scrollDelta);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final int hashCode() {
        int iM = _BOUNDARY$$ExternalSyntheticOutline0.m(this.uptime, Long.hashCode(this.id) * 31, 31);
        int i = Offset.$r8$clinit;
        int iM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(this.position, _BOUNDARY$$ExternalSyntheticOutline0.m(this.positionOnScreen, iM, 31), 31);
        boolean z = this.down;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(this.type, _BOUNDARY$$ExternalSyntheticOutline0.m(this.pressure, (iM2 + r2) * 31, 31), 31);
        boolean z2 = this.issuesEnterExit;
        return Long.hashCode(this.scrollDelta) + ((this.historical.hashCode() + ((iM3 + (z2 ? 1 : z2)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) PointerId.m331toStringimpl(this.id));
        sb.append(", uptime=");
        sb.append(this.uptime);
        sb.append(", positionOnScreen=");
        sb.append((Object) Offset.m208toStringimpl(this.positionOnScreen));
        sb.append(", position=");
        sb.append((Object) Offset.m208toStringimpl(this.position));
        sb.append(", down=");
        sb.append(this.down);
        sb.append(", pressure=");
        sb.append(this.pressure);
        sb.append(", type=");
        int i = this.type;
        sb.append((Object) (i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", issuesEnterExit=");
        sb.append(this.issuesEnterExit);
        sb.append(", historical=");
        sb.append(this.historical);
        sb.append(", scrollDelta=");
        sb.append((Object) Offset.m208toStringimpl(this.scrollDelta));
        sb.append(')');
        return sb.toString();
    }
}
