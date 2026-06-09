package com.github.kr328.clash.app.main.proxy.vm;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReloadAction {

    public final class All extends ReloadAction {
        public static final All INSTANCE = new All();
    }

    public final class Provider extends ReloadAction {
        public final String name;

        public Provider(String str) {
            this.name = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Provider) && UnsignedKt.areEqual(this.name, ((Provider) obj).name);
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final String toString() {
            return _BOUNDARY$$ExternalSyntheticOutline0.m(new StringBuilder("Provider(name="), this.name, ")");
        }
    }
}
