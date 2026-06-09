package com.github.kr328.clash.misc;

import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class Logger$log$builder$1 {
    public final ArrayList arguments = new ArrayList();

    public final void value(Object obj, String str) {
        this.arguments.add(new Pair(str, obj));
    }
}
