package okhttp3.internal.tls;

import kotlin.UnsignedKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class BasicCertificateChainCleaner extends Sui {
    public final TrustRootIndex trustRootIndex;

    public BasicCertificateChainCleaner(TrustRootIndex trustRootIndex) {
        this.trustRootIndex = trustRootIndex;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[LOOP:1: B:22:0x005f->B:60:?, LOOP_END, SYNTHETIC] */
    @Override // rikka.sui.Sui
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List clean(java.lang.String r10, java.util.List r11) throws javax.net.ssl.SSLPeerUnverifiedException {
        /*
            r9 = this;
            java.util.ArrayDeque r10 = new java.util.ArrayDeque
            r10.<init>(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.Object r0 = r10.removeFirst()
            r11.add(r0)
            r0 = 0
            r1 = r0
            r2 = r1
        L14:
            r3 = 9
            if (r1 >= r3) goto La6
            int r1 = r1 + 1
            int r3 = r11.size()
            r4 = 1
            int r3 = r3 - r4
            java.lang.Object r3 = r11.get(r3)
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            okhttp3.internal.tls.TrustRootIndex r5 = r9.trustRootIndex
            java.security.cert.X509Certificate r5 = r5.findByIssuerAndSignature(r3)
            if (r5 == 0) goto L5b
            int r2 = r11.size()
            if (r2 > r4) goto L3a
            boolean r2 = kotlin.UnsignedKt.areEqual(r3, r5)
            if (r2 != 0) goto L3d
        L3a:
            r11.add(r5)
        L3d:
            java.security.Principal r2 = r5.getIssuerDN()
            java.security.Principal r3 = r5.getSubjectDN()
            boolean r2 = kotlin.UnsignedKt.areEqual(r2, r3)
            if (r2 != 0) goto L4c
            goto L55
        L4c:
            java.security.PublicKey r2 = r5.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L55
            r5.verify(r2)     // Catch: java.security.GeneralSecurityException -> L55
            r2 = r4
            goto L56
        L55:
            r2 = r0
        L56:
            if (r2 == 0) goto L59
            return r11
        L59:
            r2 = r4
            goto L14
        L5b:
            java.util.Iterator r5 = r10.iterator()
        L5f:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L97
            java.lang.Object r6 = r5.next()
            if (r6 == 0) goto L8f
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6
            java.security.Principal r7 = r3.getIssuerDN()
            java.security.Principal r8 = r6.getSubjectDN()
            boolean r7 = kotlin.UnsignedKt.areEqual(r7, r8)
            if (r7 != 0) goto L7c
            goto L85
        L7c:
            java.security.PublicKey r7 = r6.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L85
            r3.verify(r7)     // Catch: java.security.GeneralSecurityException -> L85
            r7 = r4
            goto L86
        L85:
            r7 = r0
        L86:
            if (r7 == 0) goto L5f
            r5.remove()
            r11.add(r6)
            goto L14
        L8f:
            java.lang.NullPointerException r10 = new java.lang.NullPointerException
            java.lang.String r11 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            r10.<init>(r11)
            throw r10
        L97:
            if (r2 == 0) goto L9a
            return r11
        L9a:
            javax.net.ssl.SSLPeerUnverifiedException r10 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.String r11 = "Failed to find a trusted cert that signed "
            java.lang.String r11 = kotlin.UnsignedKt.stringPlus(r3, r11)
            r10.<init>(r11)
            throw r10
        La6:
            javax.net.ssl.SSLPeerUnverifiedException r10 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.String r0 = "Certificate chain too long: "
            java.lang.String r11 = kotlin.UnsignedKt.stringPlus(r11, r0)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.BasicCertificateChainCleaner.clean(java.lang.String, java.util.List):java.util.List");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof BasicCertificateChainCleaner) && UnsignedKt.areEqual(((BasicCertificateChainCleaner) obj).trustRootIndex, this.trustRootIndex);
    }

    public final int hashCode() {
        return this.trustRootIndex.hashCode();
    }
}
