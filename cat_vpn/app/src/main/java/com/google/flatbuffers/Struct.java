package com.google.flatbuffers;

import kotlin.collections.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class Struct {
    public Object bb;
    public int bb_pos;

    public Struct(int i) {
        if (i != 1) {
            return;
        }
        this.bb = new ArrayDeque();
    }
}
