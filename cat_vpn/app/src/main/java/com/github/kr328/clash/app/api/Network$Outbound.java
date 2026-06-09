package com.github.kr328.clash.app.api;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
@Serializable
public final class Network$Outbound {
    public static final Companion Companion = new Companion();
    public final boolean ipv6;

    public final class Companion {
        public final KSerializer serializer() {
            return Network$Outbound$$serializer.INSTANCE;
        }
    }

    public Network$Outbound(int i, boolean z) {
        if (1 == (i & 1)) {
            this.ipv6 = z;
        } else {
            Okio.throwMissingFieldException(i, 1, Network$Outbound$$serializer.descriptor);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Network$Outbound) && this.ipv6 == ((Network$Outbound) obj).ipv6;
    }

    public final int hashCode() {
        boolean z = this.ipv6;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return "Outbound(ipv6=" + this.ipv6 + ")";
    }

    public Network$Outbound(boolean z) {
        this.ipv6 = z;
    }
}
