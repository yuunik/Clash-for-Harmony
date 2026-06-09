package okhttp3.internal.connection;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.UInt;
import kotlin.collections.EmptyList;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class RouteSelector {
    public final Address address;
    public final UInt.Companion eventListener;
    public List inetSocketAddresses;
    public int nextProxyIndex;
    public final ArrayList postponedRoutes;
    public List proxies;
    public final ConnectionPool routeDatabase;

    public RouteSelector(Address address, ConnectionPool connectionPool, RealCall realCall, UInt.Companion companion) {
        List listImmutableListOf;
        this.address = address;
        this.routeDatabase = connectionPool;
        this.eventListener = companion;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.proxies = emptyList;
        this.inetSocketAddresses = emptyList;
        this.postponedRoutes = new ArrayList();
        Proxy proxy = address.proxy;
        if (proxy != null) {
            listImmutableListOf = Collections.singletonList(proxy);
        } else {
            URI uri = address.url.uri();
            if (uri.getHost() == null) {
                listImmutableListOf = Util.immutableListOf(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = address.proxySelector.select(uri);
                listImmutableListOf = listSelect == null || listSelect.isEmpty() ? Util.immutableListOf(Proxy.NO_PROXY) : Collections.unmodifiableList(new ArrayList(listSelect));
            }
        }
        this.proxies = listImmutableListOf;
        this.nextProxyIndex = 0;
    }

    public final boolean hasNext() {
        return (this.nextProxyIndex < this.proxies.size()) || (this.postponedRoutes.isEmpty() ^ true);
    }
}
