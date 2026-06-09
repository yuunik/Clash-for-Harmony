package kotlinx.coroutines.internal;

import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class OpDescriptor {
    public abstract Object perform(Object obj);

    public final String toString() {
        return getClass().getSimpleName() + '@' + _UtilKt.getHexAddress(this);
    }
}
