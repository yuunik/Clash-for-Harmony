package okhttp3.internal.connection;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.comparisons.NaturalOrderComparator;
import okhttp3.CipherSuite;
import okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1;
import okhttp3.ConnectionSpec;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionSpecSelector {
    public final List connectionSpecs;
    public boolean isFallback;
    public boolean isFallbackPossible;
    public int nextModeIndex;

    public ConnectionSpecSelector(List list) {
        this.connectionSpecs = list;
    }

    public final ConnectionSpec configureSecureSocket(SSLSocket sSLSocket) throws UnknownServiceException {
        ConnectionSpec connectionSpec;
        boolean z;
        int i = this.nextModeIndex;
        List list = this.connectionSpecs;
        int size = list.size();
        while (true) {
            if (i >= size) {
                connectionSpec = null;
                break;
            }
            int i2 = i + 1;
            connectionSpec = (ConnectionSpec) list.get(i);
            if (connectionSpec.isCompatible(sSLSocket)) {
                this.nextModeIndex = i2;
                break;
            }
            i = i2;
        }
        if (connectionSpec == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.isFallback + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        int i3 = this.nextModeIndex;
        int size2 = list.size();
        while (true) {
            if (i3 >= size2) {
                z = false;
                break;
            }
            int i4 = i3 + 1;
            if (((ConnectionSpec) list.get(i3)).isCompatible(sSLSocket)) {
                z = true;
                break;
            }
            i3 = i4;
        }
        this.isFallbackPossible = z;
        boolean z2 = this.isFallback;
        String[] strArr = connectionSpec.cipherSuitesAsString;
        String[] strArrIntersect = strArr != null ? Util.intersect(sSLSocket.getEnabledCipherSuites(), strArr, CipherSuite.ORDER_BY_NAME) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = connectionSpec.tlsVersionsAsString;
        String[] strArrIntersect2 = strArr2 != null ? Util.intersect(sSLSocket.getEnabledProtocols(), strArr2, NaturalOrderComparator.INSTANCE) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        CipherSuite$Companion$ORDER_BY_NAME$1 cipherSuite$Companion$ORDER_BY_NAME$1 = CipherSuite.ORDER_BY_NAME;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        int length = supportedCipherSuites.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            if (cipherSuite$Companion$ORDER_BY_NAME$1.compare(supportedCipherSuites[i5], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i5++;
        }
        if (z2 && i5 != -1) {
            String str = supportedCipherSuites[i5];
            strArrIntersect = (String[]) Arrays.copyOf(strArrIntersect, strArrIntersect.length + 1);
            strArrIntersect[strArrIntersect.length - 1] = str;
        }
        ConnectionSpec.Builder builder = new ConnectionSpec.Builder(connectionSpec);
        builder.cipherSuites((String[]) Arrays.copyOf(strArrIntersect, strArrIntersect.length));
        builder.tlsVersions((String[]) Arrays.copyOf(strArrIntersect2, strArrIntersect2.length));
        ConnectionSpec connectionSpecBuild = builder.build();
        if (connectionSpecBuild.tlsVersions() != null) {
            sSLSocket.setEnabledProtocols(connectionSpecBuild.tlsVersionsAsString);
        }
        if (connectionSpecBuild.cipherSuites() != null) {
            sSLSocket.setEnabledCipherSuites(connectionSpecBuild.cipherSuitesAsString);
        }
        return connectionSpec;
    }
}
