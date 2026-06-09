package okhttp3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.app.Activity;
import android.app.FragmentManager;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Spannable;
import android.util.Log;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec;
import androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.PlatformTypefaces;
import androidx.compose.ui.unit.Constraints;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ReportFragment;
import androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import kotlin.UnsignedKt;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Response;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.AndroidPlatform;
import okhttp3.internal.platform.BouncyCastlePlatform;
import okhttp3.internal.platform.Jdk8WithJettyBootPlatform;
import okhttp3.internal.platform.OpenJSSEPlatform;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public enum TlsVersion {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    public final String javaName;

    public class Companion implements VectorizedDurationBasedAnimationSpec, SelectionAdjustment, ContentScale, NodeCoordinator.HitTestSource, PlatformTypefaces, ProfileInstaller$DiagnosticsCallback {
        public static Companion DEFAULT;
        public final int $r8$classId;

        public /* synthetic */ Companion() {
            this.$r8$classId = 19;
        }

        public static final Response access$stripBody(Response response) {
            int i = CacheInterceptor.$r8$clinit;
            if ((response == null ? null : response.body) == null) {
                return response;
            }
            response.getClass();
            Response.Builder builder = new Response.Builder(response);
            builder.body = null;
            return builder.build();
        }

        public static ArrayList alpnProtocolNames(List list) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Protocol) it.next()).protocol);
            }
            return arrayList2;
        }

        public static int bitsNeedForSize(int i) {
            if (i < 8191) {
                return 13;
            }
            if (i < 32767) {
                return 15;
            }
            if (i < 65535) {
                return 16;
            }
            if (i < 262143) {
                return 18;
            }
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Can't represent a size of ", i, " in Constraints"));
        }

        public static byte[] concatLengthPrefixed(List list) {
            Buffer buffer = new Buffer();
            for (String str : alpnProtocolNames(list)) {
                buffer.m598writeByte(str.length());
                buffer.writeUtf8(0, str.length(), str);
            }
            return buffer.readByteArray();
        }

        /* JADX INFO: renamed from: createAndroidTypefaceApi28-RetOiIg, reason: not valid java name */
        public static Typeface m588createAndroidTypefaceApi28RetOiIg(String str, FontWeight fontWeight, int i) {
            if ((i == 0) && UnsignedKt.areEqual(fontWeight, FontWeight.Normal)) {
                if (str == null || str.length() == 0) {
                    return Typeface.DEFAULT;
                }
            }
            return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), fontWeight.weight, i == 1);
        }

        /* JADX INFO: renamed from: createAndroidTypefaceUsingTypefaceStyle-RetOiIg, reason: not valid java name */
        public static Typeface m589createAndroidTypefaceUsingTypefaceStyleRetOiIg(String str, FontWeight fontWeight, int i) {
            boolean z = true;
            if ((i == 0) && UnsignedKt.areEqual(fontWeight, FontWeight.Normal)) {
                if (str == null || str.length() == 0) {
                    return Typeface.DEFAULT;
                }
            }
            int iM612getAndroidTypefaceStyleFO1MlWM = Okio.m612getAndroidTypefaceStyleFO1MlWM(fontWeight, i);
            if (str != null && str.length() != 0) {
                z = false;
            }
            return z ? Typeface.defaultFromStyle(iM612getAndroidTypefaceStyleFO1MlWM) : Typeface.create(str, iM612getAndroidTypefaceStyleFO1MlWM);
        }

        /* JADX INFO: renamed from: createConstraints-Zbe2FdA$ui_unit_release, reason: not valid java name */
        public static long m590createConstraintsZbe2FdA$ui_unit_release(int i, int i2, int i3, int i4) {
            long j;
            int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
            int iBitsNeedForSize = bitsNeedForSize(i5);
            int i6 = i2 == Integer.MAX_VALUE ? i : i2;
            int iBitsNeedForSize2 = bitsNeedForSize(i6);
            if (iBitsNeedForSize + iBitsNeedForSize2 > 31) {
                throw new IllegalArgumentException("Can't represent a width of " + i6 + " and height of " + i5 + " in Constraints");
            }
            if (iBitsNeedForSize2 == 13) {
                j = 3;
            } else if (iBitsNeedForSize2 == 18) {
                j = 1;
            } else if (iBitsNeedForSize2 == 15) {
                j = 2;
            } else {
                if (iBitsNeedForSize2 != 16) {
                    throw new IllegalStateException("Should only have the provided constants.");
                }
                j = 0;
            }
            int i7 = i2 == Integer.MAX_VALUE ? 0 : i2 + 1;
            int i8 = i4 != Integer.MAX_VALUE ? i4 + 1 : 0;
            int i9 = Constraints.MinHeightOffsets[(int) j];
            return (((long) i7) << 33) | j | (((long) i) << 2) | (((long) i3) << i9) | (((long) i8) << (i9 + 31));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void dispatch$lifecycle_runtime_release(Activity activity, Lifecycle.Event event) {
            if (activity instanceof LifecycleOwner) {
                LifecycleRegistry lifecycle = ((LifecycleOwner) activity).getLifecycle();
                if (lifecycle instanceof LifecycleRegistry) {
                    lifecycle.handleLifecycleEvent(event);
                }
            }
        }

        /* JADX INFO: renamed from: fixed-JhjzzOo, reason: not valid java name */
        public static long m591fixedJhjzzOo(int i, int i2) {
            if (i >= 0 && i2 >= 0) {
                return m590createConstraintsZbe2FdA$ui_unit_release(i, i, i2, i2);
            }
            throw new IllegalArgumentException(("width(" + i + ") and height(" + i2 + ") must be >= 0").toString());
        }

        /* JADX INFO: renamed from: fixedHeight-OenEA2s, reason: not valid java name */
        public static long m592fixedHeightOenEA2s(int i) {
            if (i >= 0) {
                return m590createConstraintsZbe2FdA$ui_unit_release(0, Integer.MAX_VALUE, i, i);
            }
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("height(", i, ") must be >= 0").toString());
        }

        /* JADX INFO: renamed from: fixedWidth-OenEA2s, reason: not valid java name */
        public static long m593fixedWidthOenEA2s(int i) {
            if (i >= 0) {
                return m590createConstraintsZbe2FdA$ui_unit_release(i, i, 0, Integer.MAX_VALUE);
            }
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("width(", i, ") must be >= 0").toString());
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static TlsVersion forJavaName(String str) {
            int iHashCode = str.hashCode();
            if (iHashCode != 79201641) {
                if (iHashCode != 79923350) {
                    switch (iHashCode) {
                        case -503070503:
                            if (str.equals("TLSv1.1")) {
                                return TlsVersion.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (str.equals("TLSv1.2")) {
                                return TlsVersion.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return TlsVersion.TLS_1_3;
                            }
                            break;
                    }
                } else if (str.equals("TLSv1")) {
                    return TlsVersion.TLS_1_0;
                }
            } else if (str.equals("SSLv3")) {
                return TlsVersion.SSL_3_0;
            }
            throw new IllegalArgumentException(UnsignedKt.stringPlus(str, "Unexpected TLS version: "));
        }

        public static void injectIfNeededIn(Activity activity) {
            if (Build.VERSION.SDK_INT >= 29) {
                ReportFragment.LifecycleCallbacks.Companion.getClass();
                activity.registerActivityLifecycleCallbacks(new ReportFragment.LifecycleCallbacks());
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
                fragmentManager.beginTransaction().add(new ReportFragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
                fragmentManager.executePendingTransactions();
            }
        }

        public static boolean isAndroid() {
            return UnsignedKt.areEqual("Dalvik", System.getProperty("java.vm.name"));
        }

        public static boolean isEndToEnd(String str) {
            return (StringsKt__StringsKt.equals("Connection", str) || StringsKt__StringsKt.equals("Keep-Alive", str) || StringsKt__StringsKt.equals("Proxy-Authenticate", str) || StringsKt__StringsKt.equals("Proxy-Authorization", str) || StringsKt__StringsKt.equals("TE", str) || StringsKt__StringsKt.equals("Trailers", str) || StringsKt__StringsKt.equals("Transfer-Encoding", str) || StringsKt__StringsKt.equals("Upgrade", str)) ? false : true;
        }

        public static int lengthWithoutPadding(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException(_BOUNDARY$$ExternalSyntheticOutline0.m("PROTOCOL_ERROR padding ", i3, " > remaining length ", i));
        }

        public static StatusLine parse(String str) throws ProtocolException {
            int i;
            String strSubstring;
            boolean zStartsWith = str.startsWith("HTTP/1.");
            Protocol protocol = Protocol.HTTP_1_0;
            if (zStartsWith) {
                i = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException(UnsignedKt.stringPlus(str, "Unexpected status line: "));
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt != 0) {
                    if (iCharAt != 1) {
                        throw new ProtocolException(UnsignedKt.stringPlus(str, "Unexpected status line: "));
                    }
                    protocol = Protocol.HTTP_1_1;
                }
            } else {
                if (!str.startsWith("ICY ")) {
                    throw new ProtocolException(UnsignedKt.stringPlus(str, "Unexpected status line: "));
                }
                i = 4;
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException(UnsignedKt.stringPlus(str, "Unexpected status line: "));
            }
            try {
                int i3 = Integer.parseInt(str.substring(i, i2));
                if (str.length() <= i2) {
                    strSubstring = "";
                } else {
                    if (str.charAt(i2) != ' ') {
                        throw new ProtocolException(UnsignedKt.stringPlus(str, "Unexpected status line: "));
                    }
                    strSubstring = str.substring(i + 4);
                }
                return new StatusLine(protocol, i3, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(UnsignedKt.stringPlus(str, "Unexpected status line: "));
            }
        }

        public static int snapToWordBoundary(TextLayoutResult textLayoutResult, int i, int i2, int i3, boolean z, boolean z2) {
            long jM424getWordBoundaryjx7JFs = textLayoutResult.m424getWordBoundaryjx7JFs(i);
            int lineStart = (int) (jM424getWordBoundaryjx7JFs >> 32);
            if (textLayoutResult.getLineForOffset(lineStart) != i2) {
                lineStart = textLayoutResult.getLineStart(i2);
            }
            int iM427getEndimpl = textLayoutResult.getLineForOffset(TextRange.m427getEndimpl(jM424getWordBoundaryjx7JFs)) == i2 ? TextRange.m427getEndimpl(jM424getWordBoundaryjx7JFs) : textLayoutResult.getLineEnd(i2, false);
            if (lineStart == i3) {
                return iM427getEndimpl;
            }
            if (iM427getEndimpl == i3) {
                return lineStart;
            }
            int i4 = (lineStart + iM427getEndimpl) / 2;
            if (z ^ z2) {
                if (i <= i4) {
                    return lineStart;
                }
            } else if (i < i4) {
                return lineStart;
            }
            return iM427getEndimpl;
        }

        public static int updateSelectionBoundary(TextLayoutResult textLayoutResult, int i, int i2, int i3, boolean z, boolean z2) {
            if (i == -1) {
                return i2;
            }
            int lineForOffset = textLayoutResult.getLineForOffset(i);
            if (lineForOffset == textLayoutResult.getLineForOffset(i2)) {
                long jM424getWordBoundaryjx7JFs = textLayoutResult.m424getWordBoundaryjx7JFs(i2);
                if (!(i2 == ((int) (jM424getWordBoundaryjx7JFs >> 32)) || i2 == TextRange.m427getEndimpl(jM424getWordBoundaryjx7JFs))) {
                    return i;
                }
            }
            return snapToWordBoundary(textLayoutResult, i, lineForOffset, i3, z, z2);
        }

        /* JADX INFO: renamed from: adjust-ZXO7KMw, reason: not valid java name */
        public long m594adjustZXO7KMw(TextLayoutResult textLayoutResult, long j, boolean z, TextRange textRange) {
            int iUpdateSelectionBoundary;
            int iUpdateSelectionBoundary2;
            TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
            switch (this.$r8$classId) {
                case 0:
                    return j;
                case 1:
                    if (!TextRange.m426getCollapsedimpl(j)) {
                        return j;
                    }
                    boolean zM431getReversedimpl = textRange != null ? TextRange.m431getReversedimpl(textRange.packedValue) : false;
                    AnnotatedString annotatedString = textLayoutInput.text;
                    return ActualKt.ensureAtLeastOneChar(annotatedString.text, (int) (j >> 32), StringsKt__StringsKt.getLastIndex(annotatedString), z, zM431getReversedimpl);
                case 2:
                    if (textRange == null) {
                        return Alignment.Companion.Word.m594adjustZXO7KMw(textLayoutResult, j, z, textRange);
                    }
                    boolean zM426getCollapsedimpl = TextRange.m426getCollapsedimpl(j);
                    long j2 = textRange.packedValue;
                    if (zM426getCollapsedimpl) {
                        AnnotatedString annotatedString2 = textLayoutInput.text;
                        return ActualKt.ensureAtLeastOneChar(annotatedString2.text, (int) (j >> 32), StringsKt__StringsKt.getLastIndex(annotatedString2), z, TextRange.m431getReversedimpl(j2));
                    }
                    if (z) {
                        iUpdateSelectionBoundary2 = updateSelectionBoundary(textLayoutResult, (int) (j >> 32), (int) (j2 >> 32), TextRange.m427getEndimpl(j), true, TextRange.m431getReversedimpl(j));
                        iUpdateSelectionBoundary = TextRange.m427getEndimpl(j);
                    } else {
                        int i = (int) (j >> 32);
                        iUpdateSelectionBoundary = updateSelectionBoundary(textLayoutResult, TextRange.m427getEndimpl(j), TextRange.m427getEndimpl(j2), i, false, TextRange.m431getReversedimpl(j));
                        iUpdateSelectionBoundary2 = i;
                    }
                    return UnsignedKt.TextRange(iUpdateSelectionBoundary2, iUpdateSelectionBoundary);
                case 3:
                    return Alignment.Companion.m175access$adjustByBoundaryDvylE(textLayoutResult, j, new TextFieldKeyInputKt$textFieldKeyInput$2.AnonymousClass1(1, textLayoutInput.text));
                default:
                    return Alignment.Companion.m175access$adjustByBoundaryDvylE(textLayoutResult, j, new TextFieldKeyInputKt$textFieldKeyInput$2.AnonymousClass1(2, textLayoutResult));
            }
        }

        public Platform buildIfSupported() {
            switch (this.$r8$classId) {
                case 20:
                    if (isSupported()) {
                        return new Android10Platform();
                    }
                    return null;
                case 21:
                    if (isSupported()) {
                        return new AndroidPlatform();
                    }
                    return null;
                default:
                    try {
                        if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) >= 9) {
                            return null;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    try {
                        Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls2 = Class.forName(UnsignedKt.stringPlus("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
                        return new Jdk8WithJettyBootPlatform(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName(UnsignedKt.stringPlus("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null), Class.forName(UnsignedKt.stringPlus("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null));
                    } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                        return null;
                    }
            }
        }

        /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA, reason: not valid java name */
        public long m595computeScaleFactorH7hwNQA(long j, long j2) {
            switch (this.$r8$classId) {
                case 0:
                    float fMin = Math.min(Size.m214getWidthimpl(j2) / Size.m214getWidthimpl(j), Size.m212getHeightimpl(j2) / Size.m212getHeightimpl(j));
                    return LayoutKt.ScaleFactor(fMin, fMin);
                default:
                    float fMin2 = (Size.m214getWidthimpl(j) > Size.m214getWidthimpl(j2) || Size.m212getHeightimpl(j) > Size.m212getHeightimpl(j2)) ? Math.min(Size.m214getWidthimpl(j2) / Size.m214getWidthimpl(j), Size.m212getHeightimpl(j2) / Size.m212getHeightimpl(j)) : 1.0f;
                    return LayoutKt.ScaleFactor(fMin2, fMin2);
            }
        }

        /* JADX INFO: renamed from: entityType-OLwlOKw, reason: not valid java name */
        public int m596entityTypeOLwlOKw() {
            switch (this.$r8$classId) {
                case 0:
                    return 8;
                default:
                    return 16;
            }
        }

        @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
        public int getDelayMillis() {
            return this.$r8$classId;
        }

        @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
        public int getDurationMillis() {
            return 0;
        }

        public Logger getLogger() {
            switch (this.$r8$classId) {
                case 3:
                    return TaskRunner.logger;
                default:
                    return Http2Reader.logger;
            }
        }

        public Signature[] getSigningSignatures(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        @Override // androidx.compose.animation.core.VectorizedAnimationSpec
        public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
            return j < ((long) this.$r8$classId) * 1000000 ? animationVector : animationVector2;
        }

        @Override // androidx.compose.animation.core.VectorizedAnimationSpec
        public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
            return animationVector3;
        }

        public void hide() {
        }

        public boolean isPrecomputedText(Spannable spannable) {
            return false;
        }

        public boolean isSupported() {
            switch (this.$r8$classId) {
                case 20:
                    return Android10Platform.isSupported;
                case 21:
                    return AndroidPlatform.isSupported;
                case 22:
                    return BouncyCastlePlatform.isSupported;
                case 23:
                case 24:
                default:
                    Platform platform = Platform.platform;
                    return isAndroid() && Build.VERSION.SDK_INT >= 29;
                case 25:
                    return OpenJSSEPlatform.isSupported;
            }
        }

        @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
        public void onDiagnosticReceived() {
            switch (this.$r8$classId) {
                case 25:
                    break;
                default:
                    Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                    break;
            }
        }

        @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
        public void onResultReceived(int i, Object obj) {
            String str;
            switch (this.$r8$classId) {
                case 25:
                    break;
                default:
                    switch (i) {
                        case 1:
                            str = "RESULT_INSTALL_SUCCESS";
                            break;
                        case 2:
                            str = "RESULT_ALREADY_INSTALLED";
                            break;
                        case 3:
                            str = "RESULT_UNSUPPORTED_ART_VERSION";
                            break;
                        case 4:
                            str = "RESULT_NOT_WRITABLE";
                            break;
                        case 5:
                            str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                            break;
                        case 6:
                            str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                            break;
                        case 7:
                            str = "RESULT_IO_EXCEPTION";
                            break;
                        case 8:
                            str = "RESULT_PARSE_EXCEPTION";
                            break;
                        case 9:
                        default:
                            str = "";
                            break;
                        case 10:
                            str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                            break;
                        case 11:
                            str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                            break;
                    }
                    if (i == 6 || i == 7 || i == 8) {
                        Log.e("ProfileInstaller", str, (Throwable) obj);
                    } else {
                        Log.d("ProfileInstaller", str);
                    }
                    break;
            }
        }

        public void show() {
        }

        public /* synthetic */ Companion(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Companion(int i, int i2) {
            this(29);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this(1);
                    break;
                case 2:
                    this(2);
                    break;
                case 3:
                    this(3);
                    break;
                case 4:
                    this(4);
                    break;
                case 5:
                    this(5);
                    break;
                case 6:
                    this(6);
                    break;
                case 7:
                    this(7);
                    break;
                case 8:
                    this(8);
                    break;
                case 9:
                    this(9);
                    break;
                case 10:
                    this(10);
                    break;
                case 11:
                    this(11);
                    break;
                case 12:
                    this(12);
                    break;
                case 13:
                    this(13);
                    break;
                case 14:
                    this(14);
                    break;
                case 15:
                    this(15);
                    break;
                case 16:
                    this(16);
                    break;
                case 17:
                    this(17);
                    break;
                case 18:
                    this(18);
                    break;
                case 19:
                    this(19);
                    break;
                case 20:
                    this(20);
                    break;
                case 21:
                    this(21);
                    break;
                case 22:
                    this(22);
                    break;
                case 23:
                    this(23);
                    break;
                case 24:
                    this(24);
                    break;
                case 25:
                    this(25);
                    break;
                case 26:
                    this(26);
                    break;
                case 27:
                    this(27);
                    break;
                case 28:
                    this(28);
                    break;
                case 29:
                    break;
                default:
                    this(0);
                    break;
            }
        }
    }

    TlsVersion(String str) {
        this.javaName = str;
    }
}
