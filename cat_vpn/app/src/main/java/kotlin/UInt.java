package kotlin;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.github.kr328.clash.ShizukuService;
import com.github.kr328.clash.misc.CommandService;
import com.github.kr328.clash.misc.ILogcatService;
import com.github.robtimus.net.ip.Messages;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.StartedLazily;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import moe.shizuku.server.IShizukuService;
import net.lingala.zip4j.crypto.Encrypter;
import okhttp3.Authenticator;
import okhttp3.CipherSuite;
import okhttp3.CookieJar;
import okhttp3.Dns;
import okhttp3.Handshake;
import okhttp3.Handshake$Companion$handshake$1;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.http2.PushObserver;
import okio.Buffer;
import rikka.shizuku.Shizuku;
import rikka.shizuku.ShizukuServiceConnection;
import rikka.shizuku.ShizukuServiceConnections;

/* JADX INFO: loaded from: classes.dex */
public final class UInt implements Comparable {
    public final int data;

    public /* synthetic */ UInt(int i) {
        this.data = i;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m559toStringimpl(int i) {
        return String.valueOf(((long) i) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return UnsignedKt.compare(this.data ^ Integer.MIN_VALUE, ((UInt) obj).data ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof UInt) {
            return this.data == ((UInt) obj).data;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.data);
    }

    public final String toString() {
        return m559toStringimpl(this.data);
    }

    public final class Companion implements CoroutineContext.Key, Authenticator, Encrypter, CookieJar, Dns, PushObserver {
        public static Companion DEFAULT;
        public static final Companion INSTANCE = new Companion();
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final /* synthetic */ Companion $$INSTANCE$1 = new Companion();
        public static final /* synthetic */ Companion $$INSTANCE$2 = new Companion();
        public static final StartedLazily Eagerly = new StartedLazily(1);
        public static final StartedLazily Lazily = new StartedLazily(0);
        public static final Companion INSTANCE$1 = new Companion();
        public static final Companion NONE = new Companion();

        public static StartedWhileSubscribed WhileSubscribed$default() {
            return new StartedWhileSubscribed(0L, Long.MAX_VALUE);
        }

        public static final CipherSuite access$init(Companion companion, String str) {
            CipherSuite cipherSuite = new CipherSuite(str);
            CipherSuite.INSTANCES.put(str, cipherSuite);
            return cipherSuite;
        }

        public static Shizuku.UserServiceArgs args(Context context) {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            int i = Build.VERSION.SDK_INT;
            long longVersionCode = i >= 28 ? (i >= 33 ? packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(packageName, 0)).getLongVersionCode() : r0.versionCode;
            Shizuku.UserServiceArgs userServiceArgs = new Shizuku.UserServiceArgs(new ComponentName(context, (Class<?>) ShizukuService.class));
            userServiceArgs.daemon = true;
            userServiceArgs.versionCode = (int) longVersionCode;
            userServiceArgs.processName = "shizuku";
            userServiceArgs.tag = context.getPackageName();
            return userServiceArgs;
        }

        public static String canonicalize$okhttp$default(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
            int i4 = 0;
            int i5 = (i3 & 1) != 0 ? 0 : i;
            int length = (i3 & 2) != 0 ? str.length() : i2;
            boolean z5 = (i3 & 8) != 0 ? false : z;
            boolean z6 = (i3 & 16) != 0 ? false : z2;
            boolean z7 = (i3 & 32) != 0 ? false : z3;
            boolean z8 = (i3 & 64) != 0 ? false : z4;
            int iCharCount = i5;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                int i6 = 43;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z8) || StringsKt__StringsKt.contains$default(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z5 || (z6 && !isPercentEncoded(iCharCount, length, str)))) || (iCodePointAt == 43 && z7)))) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(i5, iCharCount, str);
                    Buffer buffer2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = str.codePointAt(iCharCount);
                        if (!z5 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == i6 && z7) {
                                String str3 = z5 ? "+" : "%2B";
                                buffer.writeUtf8(i4, str3.length(), str3);
                            } else {
                                if (iCodePointAt2 >= 32 && iCodePointAt2 != 127) {
                                    if ((iCodePointAt2 < 128 || z8) && !StringsKt__StringsKt.contains$default(str2, (char) iCodePointAt2) && (iCodePointAt2 != 37 || (z5 && (!z6 || isPercentEncoded(iCharCount, length, str))))) {
                                        buffer.writeUtf8CodePoint(iCodePointAt2);
                                    }
                                }
                                if (buffer2 == null) {
                                    buffer2 = new Buffer();
                                }
                                buffer2.writeUtf8CodePoint(iCodePointAt2);
                                while (!buffer2.exhausted()) {
                                    int i7 = buffer2.readByte() & 255;
                                    buffer.m598writeByte(37);
                                    char[] cArr = HttpUrl.HEX_DIGITS;
                                    buffer.m598writeByte((int) cArr[(i7 >> 4) & 15]);
                                    buffer.m598writeByte((int) cArr[i7 & 15]);
                                }
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i4 = 0;
                        i6 = 43;
                    }
                    return buffer.readUtf8();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            return str.substring(i5, length);
        }

        public static void checkName(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty".toString());
            }
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (!('!' <= cCharAt && cCharAt < 127)) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
                }
                i = i2;
            }
        }

        public static void checkRangeIndexes$kotlin_stdlib(int i, int i2, int i3) {
            if (i >= 0 && i2 <= i3) {
                if (i > i2) {
                    throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("fromIndex: ", i, " > toIndex: ", i2));
                }
                return;
            }
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void checkValue(java.lang.String r7, java.lang.String r8) {
            /*
                int r0 = r7.length()
                r1 = 0
                r2 = r1
            L6:
                if (r2 >= r0) goto L5d
                int r3 = r2 + 1
                char r4 = r7.charAt(r2)
                r5 = 9
                r6 = 1
                if (r4 == r5) goto L23
                r5 = 32
                if (r5 > r4) goto L1d
                r5 = 127(0x7f, float:1.78E-43)
                if (r4 >= r5) goto L1d
                r5 = r6
                goto L1e
            L1d:
                r5 = r1
            L1e:
                if (r5 == 0) goto L21
                goto L23
            L21:
                r5 = r1
                goto L24
            L23:
                r5 = r6
            L24:
                if (r5 != 0) goto L5b
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
                r0[r1] = r3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                r0[r6] = r1
                r1 = 2
                r0[r1] = r8
                java.lang.String r1 = "Unexpected char %#04x at %d in %s value"
                java.lang.String r0 = okhttp3.internal.Util.format(r1, r0)
                boolean r8 = okhttp3.internal.Util.isSensitiveHeader(r8)
                if (r8 == 0) goto L47
                java.lang.String r7 = ""
                goto L4d
            L47:
                java.lang.String r8 = ": "
                java.lang.String r7 = kotlin.UnsignedKt.stringPlus(r7, r8)
            L4d:
                java.lang.String r7 = kotlin.UnsignedKt.stringPlus(r7, r0)
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r7 = r7.toString()
                r8.<init>(r7)
                throw r8
            L5b:
                r2 = r3
                goto L6
            L5d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.UInt.Companion.checkValue(java.lang.String, java.lang.String):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int dateCharacterOffset(java.lang.String r5, int r6, int r7, boolean r8) {
            /*
            L0:
                if (r6 >= r7) goto L49
                int r0 = r6 + 1
                char r1 = r5.charAt(r6)
                r2 = 32
                r3 = 1
                if (r1 >= r2) goto L11
                r2 = 9
                if (r1 != r2) goto L41
            L11:
                r2 = 127(0x7f, float:1.78E-43)
                if (r1 >= r2) goto L41
                r2 = 57
                r4 = 0
                if (r1 > r2) goto L20
                r2 = 48
                if (r2 > r1) goto L20
                r2 = r3
                goto L21
            L20:
                r2 = r4
            L21:
                if (r2 != 0) goto L41
                r2 = 122(0x7a, float:1.71E-43)
                if (r1 > r2) goto L2d
                r2 = 97
                if (r2 > r1) goto L2d
                r2 = r3
                goto L2e
            L2d:
                r2 = r4
            L2e:
                if (r2 != 0) goto L41
                r2 = 90
                if (r1 > r2) goto L3a
                r2 = 65
                if (r2 > r1) goto L3a
                r2 = r3
                goto L3b
            L3a:
                r2 = r4
            L3b:
                if (r2 != 0) goto L41
                r2 = 58
                if (r1 != r2) goto L42
            L41:
                r4 = r3
            L42:
                r1 = r8 ^ 1
                if (r4 != r1) goto L47
                return r6
            L47:
                r6 = r0
                goto L0
            L49:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.UInt.Companion.dateCharacterOffset(java.lang.String, int, int, boolean):int");
        }

        public static Handshake get(SSLSession sSLSession) throws IOException {
            Certificate[] peerCertificates;
            List listImmutableListOf = EmptyList.INSTANCE;
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null".toString());
            }
            if (UnsignedKt.areEqual(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : UnsignedKt.areEqual(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException(UnsignedKt.stringPlus(cipherSuite, "cipherSuite == "));
            }
            CipherSuite cipherSuiteForJavaName = CipherSuite.Companion.forJavaName(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null".toString());
            }
            if (UnsignedKt.areEqual("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            TlsVersion tlsVersionForJavaName = TlsVersion.Companion.forJavaName(protocol);
            try {
                peerCertificates = sSLSession.getPeerCertificates();
            } catch (SSLPeerUnverifiedException unused) {
            }
            List listImmutableListOf2 = peerCertificates != null ? Util.immutableListOf(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listImmutableListOf;
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                listImmutableListOf = Util.immutableListOf(Arrays.copyOf(localCertificates, localCertificates.length));
            }
            return new Handshake(tlsVersionForJavaName, cipherSuiteForJavaName, listImmutableListOf, new Handshake$Companion$handshake$1(0, listImmutableListOf2));
        }

        public static int indexOfElement(int i, String str, String str2) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 1;
                if (StringsKt__StringsKt.contains$default(str2, str.charAt(i))) {
                    return i;
                }
                i = i2;
            }
            return str.length();
        }

        public static String invalidPrefixLength(Integer num, Integer num2) {
            ConcurrentHashMap concurrentHashMap = Messages.BUNDLES;
            Locale locale = Locale.getDefault(Locale.Category.FORMAT);
            final Locale locale2 = locale != null ? locale : Locale.getDefault(Locale.Category.FORMAT);
            return String.format(locale, ((ResourceBundle) Messages.BUNDLES.computeIfAbsent(locale2, new java.util.function.Function() { // from class: com.github.robtimus.net.ip.Messages$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ResourceBundle.getBundle("com.github.robtimus.net.ip.ip", locale2);
                }
            })).getString("IPAddress.invalidPrefixLength"), num, num2);
        }

        public static boolean isPercentEncoded(int i, int i2, String str) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && Util.parseHexDigit(str.charAt(i + 1)) != -1 && Util.parseHexDigit(str.charAt(i3)) != -1;
        }

        public static Headers of(String... strArr) {
            int i = 0;
            if (!(strArr.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2 + 1;
                String str = strArr2[i2];
                if (!(str != null)) {
                    throw new IllegalArgumentException("Headers cannot be null".toString());
                }
                strArr2[i2] = StringsKt__StringsKt.trim(str).toString();
                i2 = i3;
            }
            int progressionLastElement = ResultKt.getProgressionLastElement(0, strArr2.length - 1, 2);
            if (progressionLastElement >= 0) {
                while (true) {
                    int i4 = i + 2;
                    String str2 = strArr2[i];
                    String str3 = strArr2[i + 1];
                    checkName(str2);
                    checkValue(str3, str2);
                    if (i == progressionLastElement) {
                        break;
                    }
                    i = i4;
                }
            }
            return new Headers(strArr2);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static okhttp3.CacheControl parse(okhttp3.Headers r24) {
            /*
                Method dump skipped, instruction units count: 385
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.UInt.Companion.parse(okhttp3.Headers):okhttp3.CacheControl");
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static long parseExpires(int r13, java.lang.String r14) {
            /*
                Method dump skipped, instruction units count: 352
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.UInt.Companion.parseExpires(int, java.lang.String):long");
        }

        public static String percentDecode$okhttp$default(String str, int i, int i2, boolean z, int i3) {
            int i4;
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            int iCharCount = i;
            while (iCharCount < i2) {
                int i5 = iCharCount + 1;
                char cCharAt = str.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z)) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(i, iCharCount, str);
                    while (iCharCount < i2) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                            int hexDigit = Util.parseHexDigit(str.charAt(iCharCount + 1));
                            int hexDigit2 = Util.parseHexDigit(str.charAt(i4));
                            if (hexDigit == -1 || hexDigit2 == -1) {
                                buffer.writeUtf8CodePoint(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                buffer.m598writeByte((hexDigit << 4) + hexDigit2);
                                iCharCount = Character.charCount(iCodePointAt) + i4;
                            }
                        } else if (iCodePointAt == 43 && z) {
                            buffer.m598writeByte(32);
                            iCharCount++;
                        } else {
                            buffer.writeUtf8CodePoint(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return buffer.readUtf8();
                }
                iCharCount = i5;
            }
            return str.substring(i, i2);
        }

        public static int runCommand(final String str) {
            final CompletableFuture completableFuture = new CompletableFuture();
            ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.github.kr328.clash.misc.CommandService$Companion$runCommand$connection$1
                @Override // android.content.ServiceConnection
                public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    ILogcatService proxy;
                    CompletableFuture completableFuture2 = completableFuture;
                    try {
                        if (completableFuture2.isDone()) {
                            return;
                        }
                        int i = ILogcatService.Stub.$r8$clinit;
                        if (iBinder == null) {
                            proxy = null;
                        } else {
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.github.kr328.clash.misc.ILogcatService");
                            proxy = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILogcatService)) ? new ILogcatService.Stub.Proxy(iBinder) : (ILogcatService) iInterfaceQueryLocalInterface;
                        }
                        completableFuture2.complete(Integer.valueOf(proxy.runCommand(str)));
                    } catch (Exception e) {
                        completableFuture2.completeExceptionally(e);
                    }
                }

                @Override // android.content.ServiceConnection
                public final void onServiceDisconnected(ComponentName componentName) {
                    completableFuture.completeExceptionally(new DeadObjectException("Remote dead"));
                }
            };
            Shizuku.UserServiceArgs userServiceArgs = new Shizuku.UserServiceArgs(new ComponentName(UnsignedKt.getGlobalContext(), (Class<?>) CommandService.class));
            userServiceArgs.daemon = false;
            userServiceArgs.versionCode = 2;
            userServiceArgs.processName = "commands";
            userServiceArgs.debuggable = false;
            IBinder iBinder = Shizuku.binder;
            ShizukuServiceConnection shizukuServiceConnection = ShizukuServiceConnections.get(userServiceArgs);
            shizukuServiceConnection.connections.add(serviceConnection);
            try {
                ((IShizukuService.Stub.Proxy) Shizuku.requireService()).addUserService(shizukuServiceConnection, Shizuku.UserServiceArgs.access$1100(userServiceArgs));
                try {
                    return ((Number) completableFuture.get()).intValue();
                } finally {
                    Shizuku.unbindUserService(userServiceArgs, false);
                }
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }

        public static ArrayList toQueryNamesAndValues$okhttp(String str) {
            String strSubstring;
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '&', i, false, 4);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = str.length();
                }
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, '=', i, false, 4);
                if (iIndexOf$default2 == -1 || iIndexOf$default2 > iIndexOf$default) {
                    arrayList.add(str.substring(i, iIndexOf$default));
                    strSubstring = null;
                } else {
                    arrayList.add(str.substring(i, iIndexOf$default2));
                    strSubstring = str.substring(iIndexOf$default2 + 1, iIndexOf$default);
                }
                arrayList.add(strSubstring);
                i = iIndexOf$default + 1;
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object destroy(android.content.Context r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.github.kr328.clash.ShizukuService$Companion$destroy$1
                if (r0 == 0) goto L13
                r0 = r7
                com.github.kr328.clash.ShizukuService$Companion$destroy$1 r0 = (com.github.kr328.clash.ShizukuService$Companion$destroy$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.github.kr328.clash.ShizukuService$Companion$destroy$1 r0 = new com.github.kr328.clash.ShizukuService$Companion$destroy$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L30
                if (r2 != r4) goto L28
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L41
                goto L4b
            L28:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L30:
                kotlin.ResultKt.throwOnFailure(r7)
                com.github.kr328.clash.ShizukuService$Companion$destroy$2 r7 = new com.github.kr328.clash.ShizukuService$Companion$destroy$2     // Catch: java.lang.Exception -> L41
                r7.<init>(r3)     // Catch: java.lang.Exception -> L41
                r0.label = r4     // Catch: java.lang.Exception -> L41
                java.lang.Object r6 = r5.withBound(r6, r4, r7, r0)     // Catch: java.lang.Exception -> L41
                if (r6 != r1) goto L4b
                return r1
            L41:
                r6 = move-exception
                java.lang.String r7 = "Stop remote process failed"
                r0 = 8
                java.lang.String r1 = "Shizuku"
                com.github.kr328.clash.misc.Logger.warn$default(r1, r7, r6, r3, r0)
            L4b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.UInt.Companion.destroy(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // net.lingala.zip4j.crypto.Encrypter
        public int encryptData(byte[] bArr, int i, int i2) {
            return i2;
        }

        public synchronized CipherSuite forJavaName(String str) {
            CipherSuite cipherSuite;
            LinkedHashMap linkedHashMap = CipherSuite.INSTANCES;
            cipherSuite = (CipherSuite) linkedHashMap.get(str);
            if (cipherSuite == null) {
                cipherSuite = (CipherSuite) linkedHashMap.get(str.startsWith("TLS_") ? UnsignedKt.stringPlus(str.substring(4), "SSL_") : str.startsWith("SSL_") ? UnsignedKt.stringPlus(str.substring(4), "TLS_") : str);
                if (cipherSuite == null) {
                    cipherSuite = new CipherSuite(str);
                }
                linkedHashMap.put(str, cipherSuite);
            }
            return cipherSuite;
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01b5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01b6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object withBound(android.content.Context r17, boolean r18, kotlin.jvm.functions.Function2 r19, kotlin.coroutines.Continuation r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 489
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.UInt.Companion.withBound(android.content.Context, boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static MediaType get(String str) {
            Matcher matcher = MediaType.TYPE_SUBTYPE.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String strGroup = matcher.group(1);
            Locale locale = Locale.US;
            String lowerCase = strGroup.toLowerCase(locale);
            String lowerCase2 = matcher.group(2).toLowerCase(locale);
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = MediaType.PARAMETER.matcher(str);
            for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
                }
                String strGroup2 = matcher2.group(1);
                if (strGroup2 != null) {
                    String strGroup3 = matcher2.group(2);
                    if (strGroup3 == null) {
                        strGroup3 = matcher2.group(3);
                    } else if (strGroup3.startsWith("'") && strGroup3.endsWith("'") && strGroup3.length() > 2) {
                        strGroup3 = strGroup3.substring(1, strGroup3.length() - 1);
                    }
                    arrayList.add(strGroup2);
                    arrayList.add(strGroup3);
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new MediaType(str, lowerCase, lowerCase2, (String[]) array);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        public static MediaType parse(String str) {
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: get, reason: collision with other method in class */
        public static Protocol m560get(String str) throws IOException {
            if (UnsignedKt.areEqual(str, "http/1.0")) {
                return Protocol.HTTP_1_0;
            }
            if (UnsignedKt.areEqual(str, "http/1.1")) {
                return Protocol.HTTP_1_1;
            }
            if (UnsignedKt.areEqual(str, "h2_prior_knowledge")) {
                return Protocol.H2_PRIOR_KNOWLEDGE;
            }
            if (UnsignedKt.areEqual(str, "h2")) {
                return Protocol.HTTP_2;
            }
            if (UnsignedKt.areEqual(str, "spdy/3.1")) {
                return Protocol.SPDY_3;
            }
            if (UnsignedKt.areEqual(str, "quic")) {
                return Protocol.QUIC;
            }
            throw new IOException(UnsignedKt.stringPlus(str, "Unexpected protocol: "));
        }
    }
}
