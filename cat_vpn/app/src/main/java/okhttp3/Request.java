package okhttp3;

import android.R;
import android.view.ActionMode;
import android.view.Menu;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.startup.StartupException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.UIntArray;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import okhttp3.Headers;
import okhttp3.internal.Util;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Request {
    public final /* synthetic */ int $r8$classId = 1;
    public Object body;
    public Object headers;
    public Object lazyCacheControl;
    public Object method;
    public Object tags;
    public final Object url;

    public final class Builder {
        public RequestBody$Companion$toRequestBody$2 body;
        public Headers.Builder headers;
        public String method;
        public final LinkedHashMap tags;
        public HttpUrl url;

        public Builder() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        public final Request build() {
            HttpUrl httpUrl = this.url;
            if (httpUrl == null) {
                throw new IllegalStateException("url == null".toString());
            }
            String str = this.method;
            Headers headersBuild = this.headers.build();
            RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2 = this.body;
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            LinkedHashMap linkedHashMap = this.tags;
            return new Request(httpUrl, str, headersBuild, requestBody$Companion$toRequestBody$2, linkedHashMap.isEmpty() ? EmptyMap.INSTANCE : Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap)));
        }

        public final void header(String str, String str2) {
            this.headers.set(str, str2);
        }

        public final void method(String str, RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("method.isEmpty() == true".toString());
            }
            if (requestBody$Companion$toRequestBody$2 == null) {
                if (!(!(UnsignedKt.areEqual(str, "POST") || UnsignedKt.areEqual(str, "PUT") || UnsignedKt.areEqual(str, "PATCH") || UnsignedKt.areEqual(str, "PROPPATCH") || UnsignedKt.areEqual(str, "REPORT")))) {
                    throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                }
            } else if (!ResultKt.permitsRequestBody(str)) {
                throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
            }
            this.method = str;
            this.body = requestBody$Companion$toRequestBody$2;
        }

        public final void removeHeader(String str) {
            this.headers.removeAll(str);
        }

        public Builder(Request request) {
            this.tags = new LinkedHashMap();
            this.url = (HttpUrl) request.url;
            this.method = (String) request.method;
            this.body = (RequestBody$Companion$toRequestBody$2) request.body;
            this.tags = ((Map) request.tags).isEmpty() ? new LinkedHashMap() : new LinkedHashMap((Map) request.tags);
            this.headers = ((Headers) request.headers).newBuilder();
        }
    }

    public /* synthetic */ Request(LayoutNode$_foldedChildren$1 layoutNode$_foldedChildren$1) {
        this(layoutNode$_foldedChildren$1, Rect.Zero, null, null, null, null);
    }

    public static void addMenuItem$ui_release(Menu menu, int i) {
        int i2;
        if (i == 0) {
            throw null;
        }
        int i3 = i - 1;
        if (i3 == 0) {
            i2 = R.string.copy;
        } else if (i3 == 1) {
            i2 = R.string.paste;
        } else if (i3 == 2) {
            i2 = R.string.cut;
        } else {
            if (i3 != 3) {
                throw new StartupException();
            }
            i2 = R.string.selectAll;
        }
        if (i == 0 || i == 0) {
            throw null;
        }
        menu.add(0, i3, i3, i2).setShowAsAction(1);
    }

    public static void addOrRemoveMenuItem(Menu menu, int i, Function0 function0) {
        if (function0 != null) {
            if (i == 0) {
                throw null;
            }
            if (menu.findItem(i - 1) == null) {
                addMenuItem$ui_release(menu, i);
                return;
            }
        }
        if (function0 == null) {
            if (i == 0) {
                throw null;
            }
            int i2 = i - 1;
            if (menu.findItem(i2) != null) {
                if (i == 0) {
                    throw null;
                }
                menu.removeItem(i2);
            }
        }
    }

    public final String header(String str) {
        return ((Headers) this.headers).get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d A[PHI: r4
  0x000d: PHI (r4v8 kotlin.jvm.functions.Function0) = 
  (r4v3 kotlin.jvm.functions.Function0)
  (r4v5 kotlin.jvm.functions.Function0)
  (r4v7 kotlin.jvm.functions.Function0)
  (r4v10 kotlin.jvm.functions.Function0)
 binds: [B:19:0x002b, B:14:0x0021, B:9:0x0017, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onActionItemClicked(android.view.ActionMode r3, android.view.MenuItem r4) {
        /*
            r2 = this;
            int r4 = r4.getItemId()
            r0 = 1
            if (r4 != 0) goto L11
            java.lang.Object r4 = r2.headers
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            if (r4 == 0) goto L2e
        Ld:
            r4.invoke()
            goto L2e
        L11:
            if (r4 != r0) goto L1a
            java.lang.Object r4 = r2.body
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            if (r4 == 0) goto L2e
            goto Ld
        L1a:
            r1 = 2
            if (r4 != r1) goto L24
            java.lang.Object r4 = r2.tags
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            if (r4 == 0) goto L2e
            goto Ld
        L24:
            r1 = 3
            if (r4 != r1) goto L34
            java.lang.Object r4 = r2.lazyCacheControl
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            if (r4 == 0) goto L2e
            goto Ld
        L2e:
            if (r3 == 0) goto L33
            r3.finish()
        L33:
            return r0
        L34:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Request.onActionItemClicked(android.view.ActionMode, android.view.MenuItem):boolean");
    }

    public final void onCreateActionMode(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (((Function0) this.headers) != null) {
            addMenuItem$ui_release(menu, 1);
        }
        if (((Function0) this.body) != null) {
            addMenuItem$ui_release(menu, 2);
        }
        if (((Function0) this.tags) != null) {
            addMenuItem$ui_release(menu, 3);
        }
        if (((Function0) this.lazyCacheControl) != null) {
            addMenuItem$ui_release(menu, 4);
        }
    }

    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        addOrRemoveMenuItem(menu, 1, (Function0) this.headers);
        addOrRemoveMenuItem(menu, 2, (Function0) this.body);
        addOrRemoveMenuItem(menu, 3, (Function0) this.tags);
        addOrRemoveMenuItem(menu, 4, (Function0) this.lazyCacheControl);
        return true;
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.method);
                sb.append(", url=");
                sb.append((HttpUrl) this.url);
                if (((Headers) this.headers).namesAndValues.length / 2 != 0) {
                    sb.append(", headers=[");
                    Iterator it = ((Headers) this.headers).iterator();
                    int i = 0;
                    while (true) {
                        UIntArray.Iterator iterator = (UIntArray.Iterator) it;
                        if (iterator.hasNext()) {
                            Object next = iterator.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                Sui.throwIndexOverflow();
                                throw null;
                            }
                            Pair pair = (Pair) next;
                            String str = (String) pair.first;
                            String str2 = (String) pair.second;
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append(str);
                            sb.append(':');
                            sb.append(str2);
                            i = i2;
                        } else {
                            sb.append(']');
                        }
                    }
                }
                if (!((Map) this.tags).isEmpty()) {
                    sb.append(", tags=");
                    sb.append((Map) this.tags);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public Request(Function0 function0, Rect rect, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        this.url = function0;
        this.method = rect;
        this.headers = function02;
        this.body = function03;
        this.tags = function04;
        this.lazyCacheControl = function05;
    }

    public Request(HttpUrl httpUrl, String str, Headers headers, RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2, Map map) {
        this.url = httpUrl;
        this.method = str;
        this.headers = headers;
        this.body = requestBody$Companion$toRequestBody$2;
        this.tags = map;
    }
}
