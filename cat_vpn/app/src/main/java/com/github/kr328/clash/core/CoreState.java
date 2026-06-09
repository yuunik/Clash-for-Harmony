package com.github.kr328.clash.core;

import com.google.flatbuffers.Table;

/* JADX INFO: loaded from: classes.dex */
public final class CoreState extends Table {
    public /* synthetic */ CoreState() {
        super(0);
    }

    public String getProfileName() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public Traffic getTraffic() {
        Traffic traffic = new Traffic();
        int i__offset = __offset(4);
        if (i__offset == 0) {
            return null;
        }
        int i = i__offset + this.bb_pos;
        traffic.bb = this.bb;
        traffic.bb_pos = i;
        return traffic;
    }
}
