package androidx.compose.runtime;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Stack {
    public final ArrayList backing = new ArrayList();

    public final Object pop() {
        return this.backing.remove(r0.size() - 1);
    }

    public final void push(Object obj) {
        this.backing.add(obj);
    }
}
