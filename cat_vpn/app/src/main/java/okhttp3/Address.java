package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Address {
    public final CertificatePinner certificatePinner;
    public final List connectionSpecs;
    public final Dns dns;
    public final HostnameVerifier hostnameVerifier;
    public final List protocols;
    public final Proxy proxy;
    public final Authenticator proxyAuthenticator;
    public final ProxySelector proxySelector;
    public final SocketFactory socketFactory;
    public final SSLSocketFactory sslSocketFactory;
    public final HttpUrl url;

    public Address(String str, int i, Dns dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, Authenticator authenticator, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        this.dns = dns;
        this.socketFactory = socketFactory;
        this.sslSocketFactory = sSLSocketFactory;
        this.hostnameVerifier = hostnameVerifier;
        this.certificatePinner = certificatePinner;
        this.proxyAuthenticator = authenticator;
        this.proxy = proxy;
        this.proxySelector = proxySelector;
        HttpUrl.Builder builder = new HttpUrl.Builder();
        String str2 = "https";
        String str3 = sSLSocketFactory != null ? "https" : "http";
        if (StringsKt__StringsKt.equals(str3, "http")) {
            str2 = "http";
        } else if (!StringsKt__StringsKt.equals(str3, "https")) {
            throw new IllegalArgumentException(UnsignedKt.stringPlus(str3, "unexpected scheme: "));
        }
        builder.scheme = str2;
        boolean z = false;
        String canonicalHost = Sui.toCanonicalHost(UInt.Companion.percentDecode$okhttp$default(str, 0, 0, false, 7));
        if (canonicalHost == null) {
            throw new IllegalArgumentException(UnsignedKt.stringPlus(str, "unexpected host: "));
        }
        builder.host = canonicalHost;
        if (1 <= i && i < 65536) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException(UnsignedKt.stringPlus(Integer.valueOf(i), "unexpected port: ").toString());
        }
        builder.port = i;
        this.url = builder.build();
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        this.protocols = Collections.unmodifiableList(new ArrayList(list));
        this.connectionSpecs = Collections.unmodifiableList(new ArrayList(list2));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Address) {
            Address address = (Address) obj;
            if (UnsignedKt.areEqual(this.url, address.url) && equalsNonHost$okhttp(address)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equalsNonHost$okhttp(Address address) {
        return UnsignedKt.areEqual(this.dns, address.dns) && UnsignedKt.areEqual(this.proxyAuthenticator, address.proxyAuthenticator) && UnsignedKt.areEqual(this.protocols, address.protocols) && UnsignedKt.areEqual(this.connectionSpecs, address.connectionSpecs) && UnsignedKt.areEqual(this.proxySelector, address.proxySelector) && UnsignedKt.areEqual(this.proxy, address.proxy) && UnsignedKt.areEqual(this.sslSocketFactory, address.sslSocketFactory) && UnsignedKt.areEqual(this.hostnameVerifier, address.hostnameVerifier) && UnsignedKt.areEqual(this.certificatePinner, address.certificatePinner) && this.url.port == address.url.port;
    }

    public final int hashCode() {
        return Objects.hashCode(this.certificatePinner) + ((Objects.hashCode(this.hostnameVerifier) + ((Objects.hashCode(this.sslSocketFactory) + ((Objects.hashCode(this.proxy) + ((this.proxySelector.hashCode() + ((this.connectionSpecs.hashCode() + ((this.protocols.hashCode() + ((this.proxyAuthenticator.hashCode() + ((this.dns.hashCode() + ((this.url.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        HttpUrl httpUrl = this.url;
        sb.append(httpUrl.host);
        sb.append(':');
        sb.append(httpUrl.port);
        sb.append(", ");
        Proxy proxy = this.proxy;
        sb.append(proxy != null ? UnsignedKt.stringPlus(proxy, "proxy=") : UnsignedKt.stringPlus(this.proxySelector, "proxySelector="));
        sb.append('}');
        return sb.toString();
    }
}
