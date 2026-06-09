package kotlin;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.ProxyInfo;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.material3.CheckboxColors;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$realizeDowns$1;
import androidx.compose.runtime.DisposableEffectImpl;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.LaunchedEffectImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.DataPointAtTime;
import androidx.compose.ui.input.pointer.util.Vector;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticLambda0;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;
import androidx.compose.ui.platform.ScrollObservationScope;
import androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.android.Paint29;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.startup.StartupException;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.app.api.LocalKt$LocalAPI$1;
import com.github.kr328.clash.core.CoreState;
import com.github.kr328.clash.core.bridge.Channel;
import com.github.kr328.clash.core.bridge.Handler;
import com.github.kr328.clash.misc.DefaultLoggerKt$$ExternalSyntheticLambda0;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlin.time.Duration;
import kotlin.time.DurationJvmKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ConflatedBufferedChannel;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.HashSetSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.PairSerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.TripleSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonClassDiscriminator;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.JsonTreeDecoder;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;
import net.lingala.zip4j.util.InternalZipConstants;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionPool;
import okhttp3.Handshake$Companion$handshake$1;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class UnsignedKt implements Handler {
    public static ImageVector _dataUsage;
    public static ImageVector _filePresent;
    public static ImageVector _link;
    public static ImageVector _tableChart;
    public static ImageVector _visibility;
    public static final DisposableEffectScope InternalDisposableEffectScope = new DisposableEffectScope();
    public static final DensityImpl DefaultDensity = new DensityImpl(1.0f, 1.0f);
    public static final LayoutNode$$ExternalSyntheticLambda0 sByteArrayComparator = new LayoutNode$$ExternalSyntheticLambda0(2);
    public static final DefaultLoggerKt$$ExternalSyntheticLambda0 defaultLoggerProvider = new Object() { // from class: com.github.kr328.clash.misc.DefaultLoggerKt$$ExternalSyntheticLambda0
    };
    public static final Symbol RESUME_TOKEN = new Symbol("RESUME_TOKEN", 0);
    public static final Symbol NO_DECISION = new Symbol("NO_DECISION", 0);
    public static final Symbol NO_OWNER = new Symbol("NO_OWNER", 0);
    public static final UInt.Companion EmptySerializersModule = new UInt.Companion();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0445  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v4, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void App(androidx.compose.runtime.Composer r36, int r37) {
        /*
            Method dump skipped, instruction units count: 1151
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.App(androidx.compose.runtime.Composer, int):void");
    }

    public static BufferedChannel Channel$default(int i, BufferOverflow bufferOverflow, int i2) {
        BufferedChannel conflatedBufferedChannel;
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        BufferOverflow bufferOverflow2 = BufferOverflow.SUSPEND;
        if (i3 != 0) {
            bufferOverflow = bufferOverflow2;
        }
        if (i != -2) {
            if (i == -1) {
                if (bufferOverflow == bufferOverflow2) {
                    return new ConflatedBufferedChannel(1, BufferOverflow.DROP_OLDEST, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i != 0) {
                return i != Integer.MAX_VALUE ? bufferOverflow == bufferOverflow2 ? new BufferedChannel(i, null) : new ConflatedBufferedChannel(i, bufferOverflow, null) : new BufferedChannel(Integer.MAX_VALUE, null);
            }
            conflatedBufferedChannel = bufferOverflow == bufferOverflow2 ? new BufferedChannel(0, null) : new ConflatedBufferedChannel(1, bufferOverflow, null);
        } else if (bufferOverflow == bufferOverflow2) {
            Channel.Factory.getClass();
            conflatedBufferedChannel = new BufferedChannel(Channel.Factory.CHANNEL_DEFAULT_CAPACITY, null);
        } else {
            conflatedBufferedChannel = new ConflatedBufferedChannel(1, bufferOverflow, null);
        }
        return conflatedBufferedChannel;
    }

    public static final ContextScope CoroutineScope(CoroutineContext coroutineContext) {
        if (coroutineContext.get(UInt.Companion.$$INSTANCE$2) == null) {
            coroutineContext = coroutineContext.plus(new JobImpl(null));
        }
        return new ContextScope(coroutineContext);
    }

    public static final void DisposableEffect(Object obj, Function1 function1, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1371986847);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(obj);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            composerImpl.updateValue(new DisposableEffectImpl(function1));
        }
        composerImpl.end(false);
        composerImpl.end(false);
    }

    public static final long IntSize(int i, int i2) {
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = IntSize.$r8$clinit;
        return j;
    }

    public static final long Key(int i) {
        long j = (((long) i) << 32) | (((long) 0) & 4294967295L);
        int i2 = Key.$r8$clinit;
        return j;
    }

    public static final void LaunchedEffect(Object obj, Object obj2, Object obj3, Function2 function2, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-54093371);
        CoroutineContext effectCoroutineContext$runtime_release = composerImpl.parentContext.getEffectCoroutineContext$runtime_release();
        composerImpl.startReplaceableGroup(1618982084);
        boolean zChanged = composerImpl.changed(obj) | composerImpl.changed(obj2) | composerImpl.changed(obj3);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            composerImpl.updateValue(new LaunchedEffectImpl(effectCoroutineContext$runtime_release, function2));
        }
        composerImpl.end(false);
        composerImpl.end(false);
    }

    public static final ContextScope MainScope() {
        SupervisorJobImpl supervisorJobImpl = new SupervisorJobImpl(null);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return new ContextScope(plus(supervisorJobImpl, MainDispatcherLoader.dispatcher));
    }

    public static MutexImpl Mutex$default() {
        return new MutexImpl(false);
    }

    /* JADX INFO: renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final RoundRect m563RoundRectgG7oq9Y(float f, float f2, float f3, float f4, long j) {
        long jCornerRadius = _UtilKt.CornerRadius(CornerRadius.m198getXimpl(j), CornerRadius.m199getYimpl(j));
        return new RoundRect(f, f2, f3, f4, jCornerRadius, jCornerRadius, jCornerRadius, jCornerRadius);
    }

    public static final void SideEffect(Function0 function0, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1288466761);
        composerImpl.record(new ComposerImpl$realizeDowns$1(1, function0));
        composerImpl.end(false);
    }

    public static final long TextRange(int i, int i2) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
        }
        if (i2 >= 0) {
            long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
            int i3 = TextRange.$r8$clinit;
            return j;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
    }

    public static final boolean access$enabled(SemanticsNode semanticsNode) {
        return _UtilKt.getOrNull(semanticsNode.getConfig(), SemanticsProperties.Disabled) == null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean access$excludeLineAndPageGranularities(androidx.compose.ui.semantics.SemanticsNode r2) {
        /*
            boolean r0 = isTextField(r2)
            if (r0 == 0) goto L17
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsProperties.Focused
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r2.unmergedConfig
            java.lang.Object r0 = okio._UtilKt.getOrNull(r1, r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = areEqual(r0, r1)
            if (r0 != 0) goto L17
            goto L3e
        L17:
            androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1 r0 = androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1.INSTANCE$29
            androidx.compose.ui.node.LayoutNode r2 = r2.layoutNode
            androidx.compose.ui.node.LayoutNode r2 = findClosestParentNode(r2, r0)
            r0 = 0
            if (r2 == 0) goto L3f
            androidx.compose.ui.node.SemanticsModifierNode r2 = okio.Utf8.getOuterSemantics(r2)
            if (r2 == 0) goto L3b
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = rikka.sui.Sui.collapsedSemanticsConfiguration(r2)
            if (r2 == 0) goto L3b
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = androidx.compose.ui.semantics.SemanticsProperties.Focused
            java.lang.Object r2 = okio._UtilKt.getOrNull(r2, r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r2 = areEqual(r2, r1)
            goto L3c
        L3b:
            r2 = r0
        L3c:
            if (r2 != 0) goto L3f
        L3e:
            r0 = 1
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.access$excludeLineAndPageGranularities(androidx.compose.ui.semantics.SemanticsNode):boolean");
    }

    public static final boolean access$isRtl(SemanticsNode semanticsNode) {
        return semanticsNode.layoutNode.layoutDirection == LayoutDirection.Rtl;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long access$parseDuration(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.access$parseDuration(java.lang.String):long");
    }

    public static final void access$verify(Encoder encoder) {
        if ((encoder instanceof StreamingJsonEncoder ? (StreamingJsonEncoder) encoder : null) != null) {
            return;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + Reflection.getOrCreateKotlinClass(encoder.getClass()));
    }

    public static final void addPointerInputChange(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        int i = 0;
        int i2 = 1;
        boolean z = !pointerInputChange.previousPressed && pointerInputChange.pressed;
        long j = pointerInputChange.position;
        if (z) {
            velocityTracker.currentPointerPositionAccumulator = j;
            VelocityTracker1D velocityTracker1D = velocityTracker.xVelocityTracker;
            DataPointAtTime[] dataPointAtTimeArr = velocityTracker1D.samples;
            Arrays.fill(dataPointAtTimeArr, 0, dataPointAtTimeArr.length, (Object) null);
            velocityTracker1D.index = 0;
            VelocityTracker1D velocityTracker1D2 = velocityTracker.yVelocityTracker;
            DataPointAtTime[] dataPointAtTimeArr2 = velocityTracker1D2.samples;
            Arrays.fill(dataPointAtTimeArr2, 0, dataPointAtTimeArr2.length, (Object) null);
            velocityTracker1D2.index = 0;
        }
        List list = pointerInputChange._historical;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        int size = list.size();
        long j2 = pointerInputChange.previousPosition;
        while (i < size) {
            HistoricalChange historicalChange = (HistoricalChange) list.get(i);
            long jM206plusMKHz9U = Offset.m206plusMKHz9U(velocityTracker.currentPointerPositionAccumulator, Offset.m205minusMKHz9U(historicalChange.position, j2));
            velocityTracker.currentPointerPositionAccumulator = jM206plusMKHz9U;
            float fM203getXimpl = Offset.m203getXimpl(jM206plusMKHz9U);
            VelocityTracker1D velocityTracker1D3 = velocityTracker.xVelocityTracker;
            int i3 = (velocityTracker1D3.index + i2) % 20;
            velocityTracker1D3.index = i3;
            DataPointAtTime[] dataPointAtTimeArr3 = velocityTracker1D3.samples;
            DataPointAtTime dataPointAtTime = dataPointAtTimeArr3[i3];
            long j3 = j;
            long j4 = historicalChange.uptimeMillis;
            if (dataPointAtTime == null) {
                dataPointAtTimeArr3[i3] = new DataPointAtTime(fM203getXimpl, j4);
            } else {
                dataPointAtTime.time = j4;
                dataPointAtTime.dataPoint = fM203getXimpl;
            }
            float fM204getYimpl = Offset.m204getYimpl(jM206plusMKHz9U);
            VelocityTracker1D velocityTracker1D4 = velocityTracker.yVelocityTracker;
            int i4 = (velocityTracker1D4.index + 1) % 20;
            velocityTracker1D4.index = i4;
            DataPointAtTime[] dataPointAtTimeArr4 = velocityTracker1D4.samples;
            DataPointAtTime dataPointAtTime2 = dataPointAtTimeArr4[i4];
            if (dataPointAtTime2 == null) {
                dataPointAtTimeArr4[i4] = new DataPointAtTime(fM204getYimpl, j4);
            } else {
                dataPointAtTime2.time = j4;
                dataPointAtTime2.dataPoint = fM204getYimpl;
            }
            i++;
            j2 = historicalChange.position;
            j = j3;
            i2 = 1;
        }
        long jM206plusMKHz9U2 = Offset.m206plusMKHz9U(velocityTracker.currentPointerPositionAccumulator, Offset.m205minusMKHz9U(j, j2));
        velocityTracker.currentPointerPositionAccumulator = jM206plusMKHz9U2;
        float fM203getXimpl2 = Offset.m203getXimpl(jM206plusMKHz9U2);
        VelocityTracker1D velocityTracker1D5 = velocityTracker.xVelocityTracker;
        int i5 = (velocityTracker1D5.index + 1) % 20;
        velocityTracker1D5.index = i5;
        DataPointAtTime[] dataPointAtTimeArr5 = velocityTracker1D5.samples;
        DataPointAtTime dataPointAtTime3 = dataPointAtTimeArr5[i5];
        long j5 = pointerInputChange.uptimeMillis;
        if (dataPointAtTime3 == null) {
            dataPointAtTimeArr5[i5] = new DataPointAtTime(fM203getXimpl2, j5);
        } else {
            dataPointAtTime3.time = j5;
            dataPointAtTime3.dataPoint = fM203getXimpl2;
        }
        float fM204getYimpl2 = Offset.m204getYimpl(jM206plusMKHz9U2);
        VelocityTracker1D velocityTracker1D6 = velocityTracker.yVelocityTracker;
        int i6 = (velocityTracker1D6.index + 1) % 20;
        velocityTracker1D6.index = i6;
        DataPointAtTime[] dataPointAtTimeArr6 = velocityTracker1D6.samples;
        DataPointAtTime dataPointAtTime4 = dataPointAtTimeArr6[i6];
        if (dataPointAtTime4 == null) {
            dataPointAtTimeArr6[i6] = new DataPointAtTime(fM204getYimpl2, j5);
        } else {
            dataPointAtTime4.time = j5;
            dataPointAtTime4.dataPoint = fM204getYimpl2;
        }
    }

    public static final void addSuppressed(Throwable th, Throwable th2) {
        if (th != th2) {
            PlatformImplementationsKt.IMPLEMENTATIONS.addSuppressed(th, th2);
        }
    }

    public static boolean areEqual(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final JsonDecoder asJsonDecoder(Decoder decoder) {
        JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
        if (jsonDecoder != null) {
            return jsonDecoder;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + Reflection.getOrCreateKotlinClass(decoder.getClass()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object awaitClose(kotlinx.coroutines.channels.ProducerScope r4, kotlin.jvm.functions.Function0 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ProduceKt$awaitClose$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.channels.ProduceKt$awaitClose$1 r0 = (kotlinx.coroutines.channels.ProduceKt$awaitClose$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.channels.ProduceKt$awaitClose$1 r0 = new kotlinx.coroutines.channels.ProduceKt$awaitClose$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.functions.Function0 r5 = r0.L$1
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L29
            goto L6a
        L29:
            r4 = move-exception
            goto L70
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.UInt$Companion r6 = kotlin.UInt.Companion.$$INSTANCE$2
            kotlin.coroutines.CoroutineContext r2 = r0._context
            kotlin.coroutines.CoroutineContext$Element r6 = r2.get(r6)
            r2 = 0
            if (r6 != r4) goto L43
            r6 = r3
            goto L44
        L43:
            r6 = r2
        L44:
            if (r6 == 0) goto L74
            r0.getClass()     // Catch: java.lang.Throwable -> L29
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            kotlinx.coroutines.CancellableContinuationImpl r6 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> L29
            kotlin.coroutines.Continuation r0 = kotlin.ResultKt.intercepted(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.initCancellability()     // Catch: java.lang.Throwable -> L29
            kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1 r0 = new kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1     // Catch: java.lang.Throwable -> L29
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L29
            kotlinx.coroutines.channels.ProducerCoroutine r4 = (kotlinx.coroutines.channels.ProducerCoroutine) r4     // Catch: java.lang.Throwable -> L29
            r4.invokeOnClose(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.getResult()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L6a
            return r1
        L6a:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L70:
            r5.invoke()
            throw r4
        L74:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.awaitClose(kotlinx.coroutines.channels.ProducerScope, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean calculateIfHorizontallyStacked(ArrayList arrayList) {
        ?? arrayList2;
        Object objFirst;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = EmptyList.INSTANCE;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int lastIndex = Sui.getLastIndex(arrayList);
            int i = 0;
            while (i < lastIndex) {
                i++;
                Object obj2 = arrayList.get(i);
                SemanticsNode semanticsNode = (SemanticsNode) obj2;
                SemanticsNode semanticsNode2 = (SemanticsNode) obj;
                arrayList2.add(new Offset(ActualKt.Offset(Math.abs(Offset.m203getXimpl(semanticsNode2.getBoundsInRoot().m209getCenterF1C5BW0()) - Offset.m203getXimpl(semanticsNode.getBoundsInRoot().m209getCenterF1C5BW0())), Math.abs(Offset.m204getYimpl(semanticsNode2.getBoundsInRoot().m209getCenterF1C5BW0()) - Offset.m204getYimpl(semanticsNode.getBoundsInRoot().m209getCenterF1C5BW0())))));
                obj = obj2;
            }
        }
        if (arrayList2.size() == 1) {
            objFirst = CollectionsKt___CollectionsKt.first((List) arrayList2);
        } else {
            if (arrayList2.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            objFirst = CollectionsKt___CollectionsKt.first((List) arrayList2);
            int lastIndex2 = Sui.getLastIndex(arrayList2);
            if (1 <= lastIndex2) {
                int i2 = 1;
                while (true) {
                    objFirst = new Offset(Offset.m206plusMKHz9U(((Offset) objFirst).packedValue, ((Offset) arrayList2.get(i2)).packedValue));
                    if (i2 == lastIndex2) {
                        break;
                    }
                    i2++;
                }
            }
        }
        long j = ((Offset) objFirst).packedValue;
        return Offset.m204getYimpl(j) < Offset.m203getXimpl(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.Serializable call$suspendImpl(kotlin.UnsignedKt r24, int r25, java.nio.ByteBuffer r26, com.github.kr328.clash.core.bridge.Channel.FileDescriptor r27, kotlin.coroutines.Continuation r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.call$suspendImpl(kotlin.UnsignedKt, int, java.nio.ByteBuffer, com.github.kr328.clash.core.bridge.Channel$FileDescriptor, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public static void cancel$default(CoroutineScope coroutineScope) {
        Job job = (Job) coroutineScope.getCoroutineContext().get(UInt.Companion.$$INSTANCE$2);
        if (job != null) {
            job.cancel(null);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + coroutineScope).toString());
        }
    }

    public static final int ceilToInt(float f) {
        return (int) Math.ceil(f);
    }

    public static final void checkRadix(int i) {
        if (2 <= i && i <= new IntRange(2, 36).last) {
            return;
        }
        StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("radix ", i, " was not in valid range ");
        sbM1m.append(new IntRange(2, 36));
        throw new IllegalArgumentException(sbM1m.toString());
    }

    public static final String classDiscriminator(SerialDescriptor serialDescriptor, Json json) {
        for (Annotation annotation : serialDescriptor.getAnnotations()) {
            if (annotation instanceof JsonClassDiscriminator) {
                return ((JsonClassDiscriminator) annotation).discriminator();
            }
        }
        return json.configuration.classDiscriminator;
    }

    public static final void closeFinally(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                addSuppressed(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: colors-5tl4gsc, reason: not valid java name */
    public static CheckboxColors m564colors5tl4gsc(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-89536160);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
        long jFromToken = ColorSchemeKt.fromToken((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal), CheckboxTokens.SelectedContainerColor);
        long jFromToken2 = ColorSchemeKt.fromToken((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal), CheckboxTokens.UnselectedOutlineColor);
        long jFromToken3 = ColorSchemeKt.fromToken((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal), CheckboxTokens.SelectedIconColor);
        long jFromToken4 = ColorSchemeKt.fromToken((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal), CheckboxTokens.SelectedDisabledContainerColor);
        long jColor = Matrix.Color(Color.m257getRedimpl(jFromToken4), Color.m256getGreenimpl(jFromToken4), Color.m254getBlueimpl(jFromToken4), 0.38f, Color.m255getColorSpaceimpl(jFromToken4));
        long jFromToken5 = ColorSchemeKt.fromToken((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal), CheckboxTokens.UnselectedDisabledOutlineColor);
        long jColor2 = Matrix.Color(Color.m257getRedimpl(jFromToken5), Color.m256getGreenimpl(jFromToken5), Color.m254getBlueimpl(jFromToken5), 0.38f, Color.m255getColorSpaceimpl(jFromToken5));
        CheckboxColors checkboxColors = new CheckboxColors(jFromToken3, Matrix.Color(Color.m257getRedimpl(jFromToken3), Color.m256getGreenimpl(jFromToken3), Color.m254getBlueimpl(jFromToken3), 0.0f, Color.m255getColorSpaceimpl(jFromToken3)), jFromToken, Matrix.Color(Color.m257getRedimpl(jFromToken), Color.m256getGreenimpl(jFromToken), Color.m254getBlueimpl(jFromToken), 0.0f, Color.m255getColorSpaceimpl(jFromToken)), jColor, Matrix.Color(Color.m257getRedimpl(jColor2), Color.m256getGreenimpl(jColor2), Color.m254getBlueimpl(jColor2), 0.0f, Color.m255getColorSpaceimpl(jColor2)), jColor, jFromToken, jFromToken2, jColor, jColor);
        composerImpl.end(false);
        return checkboxColors;
    }

    public static int compare(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.comparisons.ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0] */
    public static final ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 compareBy(final Function1... function1Arr) {
        if (function1Arr.length > 0) {
            return new Comparator() { // from class: kotlin.comparisons.ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    for (Function1 function1 : function1Arr) {
                        int iCompareValues = UnsignedKt.compareValues((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                        if (iCompareValues != 0) {
                            return iCompareValues;
                        }
                    }
                    return 0;
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final int compareValues(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: constrain-8ffj60Q, reason: not valid java name */
    public static final long m565constrain8ffj60Q(int i, long j) {
        int i2 = TextRange.$r8$clinit;
        int i3 = (int) (j >> 32);
        int iCoerceIn = Utf8.coerceIn(i3, 0, i);
        int iCoerceIn2 = Utf8.coerceIn(TextRange.m427getEndimpl(j), 0, i);
        return (iCoerceIn == i3 && iCoerceIn2 == TextRange.m427getEndimpl(j)) ? j : TextRange(iCoerceIn, iCoerceIn2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x011b, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x015a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlinx.serialization.KSerializer constructSerializerForGivenTypeArgs(kotlin.reflect.KClass r16, kotlinx.serialization.KSerializer... r17) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.constructSerializerForGivenTypeArgs(kotlin.reflect.KClass, kotlinx.serialization.KSerializer[]):kotlinx.serialization.KSerializer");
    }

    public static byte[] convertCharArrayToByteArray(char[] cArr) {
        try {
            ByteBuffer byteBufferEncode = InternalZipConstants.CHARSET_UTF_8.encode(CharBuffer.wrap(cArr));
            byte[] bArr = new byte[byteBufferEncode.limit()];
            byteBufferEncode.get(bArr);
            return bArr;
        } catch (Exception unused) {
            byte[] bArr2 = new byte[cArr.length];
            for (int i = 0; i < cArr.length; i++) {
                bArr2[i] = (byte) cArr[i];
            }
            return bArr2;
        }
    }

    public static final Object coroutineScope(Function2 function2, Continuation continuation) {
        ScopeCoroutine scopeCoroutine = new ScopeCoroutine(continuation, continuation.getContext());
        return Okio.startUndispatchedOrReturn(scopeCoroutine, scopeCoroutine, function2);
    }

    public static final ContextScope createCompositionCoroutineScope(Composer composer) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        UInt.Companion companion = UInt.Companion.$$INSTANCE$2;
        CoroutineContext effectCoroutineContext$runtime_release = ((ComposerImpl) composer).parentContext.getEffectCoroutineContext$runtime_release();
        return CoroutineScope(effectCoroutineContext$runtime_release.plus(new JobImpl((Job) effectCoroutineContext$runtime_release.get(companion))).plus(emptyCoroutineContext));
    }

    public static final Object decodeSerializableValuePolymorphic(JsonDecoder jsonDecoder, DeserializationStrategy deserializationStrategy) {
        String str;
        if (!(deserializationStrategy instanceof AbstractPolymorphicSerializer) || jsonDecoder.getJson().configuration.useArrayPolymorphism) {
            return deserializationStrategy.deserialize(jsonDecoder);
        }
        String strClassDiscriminator = classDiscriminator(deserializationStrategy.getDescriptor(), jsonDecoder.getJson());
        JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
        SerialDescriptor descriptor = deserializationStrategy.getDescriptor();
        if (!(jsonElementDecodeJsonElement instanceof JsonObject)) {
            throw Sui.JsonDecodingException("Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class) + " as the serialized body of " + descriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementDecodeJsonElement.getClass()), -1);
        }
        JsonObject jsonObject = (JsonObject) jsonElementDecodeJsonElement;
        JsonElement jsonElement = (JsonElement) jsonObject.get(strClassDiscriminator);
        String content = null;
        if (jsonElement != null) {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.jsonUnquotedLiteralDescriptor;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null) {
                throw new IllegalArgumentException("Element " + Reflection.getOrCreateKotlinClass(jsonElement.getClass()) + " is not a JsonPrimitive");
            }
            content = jsonPrimitive.getContent();
        }
        DeserializationStrategy deserializationStrategyFindPolymorphicSerializerOrNull = ((AbstractPolymorphicSerializer) deserializationStrategy).findPolymorphicSerializerOrNull(jsonDecoder, content);
        if (deserializationStrategyFindPolymorphicSerializerOrNull != null) {
            return decodeSerializableValuePolymorphic(new JsonTreeDecoder(jsonDecoder.getJson(), jsonObject, strClassDiscriminator, deserializationStrategyFindPolymorphicSerializerOrNull.getDescriptor()), deserializationStrategyFindPolymorphicSerializerOrNull);
        }
        if (content == null) {
            str = "missing class discriminator ('null')";
        } else {
            str = "class discriminator '" + content + '\'';
        }
        throw Sui.JsonDecodingException("Polymorphic serializer was not found for " + str, jsonObject.toString(), -1);
    }

    public static final long durationOfMillis(long j) {
        long j2 = (j << 1) + 1;
        int i = Duration.$r8$clinit;
        int i2 = DurationJvmKt.$r8$clinit;
        return j2;
    }

    public static final long durationOfMillisNormalized(long j) {
        return new LongRange(-4611686018426L, 4611686018426L).contains(j) ? durationOfNanos(j * ((long) 1000000)) : durationOfMillis(Utf8.coerceIn(j, -4611686018427387903L, 4611686018427387903L));
    }

    public static final long durationOfNanos(long j) {
        long j2 = j << 1;
        int i = Duration.$r8$clinit;
        int i2 = DurationJvmKt.$r8$clinit;
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:13:0x002e, B:22:0x004f, B:26:0x0064, B:28:0x006c, B:18:0x0044, B:21:0x004b), top: B:42:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.channels.ProducerCoroutine] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007e -> B:14:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object emitAllImpl$FlowKt__ChannelsKt(kotlinx.coroutines.flow.FlowCollector r6, kotlinx.coroutines.channels.ProducerCoroutine r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L13
            r0 = r9
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L48
            if (r2 == r3) goto L3c
            if (r2 != r4) goto L34
            boolean r8 = r0.Z$0
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r6 = r0.L$2
            kotlinx.coroutines.channels.ReceiveChannel r7 = r0.L$1
            kotlinx.coroutines.flow.FlowCollector r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L81
        L31:
            r9 = r6
            r6 = r2
            goto L4f
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            boolean r8 = r0.Z$0
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r6 = r0.L$2
            kotlinx.coroutines.channels.ReceiveChannel r7 = r0.L$1
            kotlinx.coroutines.flow.FlowCollector r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L81
            goto L64
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r9 = r7.iterator()     // Catch: java.lang.Throwable -> L81
        L4f:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L81
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L81
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L81
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L81
            r0.label = r3     // Catch: java.lang.Throwable -> L81
            java.lang.Object r2 = r9.hasNext(r0)     // Catch: java.lang.Throwable -> L81
            if (r2 != r1) goto L60
            return r1
        L60:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L64:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L81
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L81
            if (r9 == 0) goto L83
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L81
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L81
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L81
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L81
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L81
            r0.label = r4     // Catch: java.lang.Throwable -> L81
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L81
            if (r9 != r1) goto L31
            return r1
        L81:
            r6 = move-exception
            goto L8c
        L83:
            if (r8 == 0) goto L89
            r6 = 0
            okio.Utf8.cancelConsumed(r7, r6)
        L89:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L8c:
            throw r6     // Catch: java.lang.Throwable -> L8d
        L8d:
            r9 = move-exception
            if (r8 == 0) goto L93
            okio.Utf8.cancelConsumed(r7, r6)
        L93:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.emitAllImpl$FlowKt__ChannelsKt(kotlinx.coroutines.flow.FlowCollector, kotlinx.coroutines.channels.ProducerCoroutine, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static long epochToExtendedDosTime(long j) {
        long j2;
        if (j < 0) {
            return 2162688L;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        if (i < 1980) {
            j2 = 2162688;
        } else {
            j2 = (calendar.get(13) >> 1) | ((i - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
        }
        if (j2 != 2162688) {
            return j2 + ((j % 2000) << 32);
        }
        return 2162688L;
    }

    public static final boolean equals(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final ScrollObservationScope findById(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((ScrollObservationScope) arrayList.get(i2)).semanticsNodeId == i) {
                return (ScrollObservationScope) arrayList.get(i2);
            }
        }
        return null;
    }

    public static final LayoutNode findClosestParentNode(LayoutNode layoutNode, AndroidComposeView$semanticsModifier$1 androidComposeView$semanticsModifier$1) {
        do {
            layoutNode = layoutNode.getParent$ui_release();
            if (layoutNode == null) {
                return null;
            }
        } while (!((Boolean) androidComposeView$semanticsModifier$1.invoke((Object) layoutNode)).booleanValue());
        return layoutNode;
    }

    public static final int findParagraphByIndex(int i, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i3);
            byte b = paragraphInfo.startIndex > i ? (byte) 1 : paragraphInfo.endIndex <= i ? (byte) -1 : (byte) 0;
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int findParagraphByLineIndex(int i, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i3);
            byte b = paragraphInfo.startLineIndex > i ? (byte) 1 : paragraphInfo.endLineIndex <= i ? (byte) -1 : (byte) 0;
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int findParagraphByY(ArrayList arrayList, float f) {
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i2);
            byte b = paragraphInfo.top > f ? (byte) 1 : paragraphInfo.bottom <= f ? (byte) -1 : (byte) 0;
            if (b < 0) {
                i = i2 + 1;
            } else {
                if (b <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void getAllUncoveredSemanticsNodesToMap$findAllSemanticNodesRecursive(Region region, SemanticsNode semanticsNode, LinkedHashMap linkedHashMap, SemanticsNode semanticsNode2) {
        LayoutNode layoutNode;
        LayoutNode layoutNode2 = semanticsNode2.layoutNode;
        boolean z = false;
        boolean z2 = (layoutNode2.isPlaced && layoutNode2.isAttached()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i = semanticsNode.id;
        int i2 = semanticsNode2.id;
        if (!zIsEmpty || i2 == i) {
            if (!z2 || semanticsNode2.isFake) {
                Rect rect = new Rect(ResultKt.roundToInt(semanticsNode2.getTouchBoundsInRoot().left), ResultKt.roundToInt(semanticsNode2.getTouchBoundsInRoot().top), ResultKt.roundToInt(semanticsNode2.getTouchBoundsInRoot().right), ResultKt.roundToInt(semanticsNode2.getTouchBoundsInRoot().bottom));
                Region region2 = new Region();
                region2.set(rect);
                if (i2 == i) {
                    i2 = -1;
                }
                if (region2.op(region, region2, Region.Op.INTERSECT)) {
                    linkedHashMap.put(Integer.valueOf(i2), new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                    List replacedChildren$ui_release = semanticsNode2.getReplacedChildren$ui_release();
                    for (int size = replacedChildren$ui_release.size() - 1; -1 < size; size--) {
                        getAllUncoveredSemanticsNodesToMap$findAllSemanticNodesRecursive(region, semanticsNode, linkedHashMap, (SemanticsNode) replacedChildren$ui_release.get(size));
                    }
                    region.op(rect, region, Region.Op.REVERSE_DIFFERENCE);
                    return;
                }
                if (!semanticsNode2.isFake) {
                    if (i2 == -1) {
                        linkedHashMap.put(Integer.valueOf(i2), new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                        return;
                    }
                    return;
                }
                SemanticsNode parent = semanticsNode2.getParent();
                if (parent != null && (layoutNode = parent.layoutNode) != null && layoutNode.isPlaced) {
                    z = true;
                }
                androidx.compose.ui.geometry.Rect boundsInRoot = z ? parent.getBoundsInRoot() : new androidx.compose.ui.geometry.Rect(0.0f, 0.0f, 10.0f, 10.0f);
                linkedHashMap.put(Integer.valueOf(i2), new SemanticsNodeWithAdjustedBounds(semanticsNode2, new Rect(ResultKt.roundToInt(boundsInRoot.left), ResultKt.roundToInt(boundsInRoot.top), ResultKt.roundToInt(boundsInRoot.right), ResultKt.roundToInt(boundsInRoot.bottom))));
            }
        }
    }

    public static final Rect getCharSequenceBounds(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 + (-1), i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        Paint29.getTextBounds(textPaint2, charSequence, i3, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            Paint29.getTextBounds(textPaint, charSequence, i3, i2, rect3);
        } else {
            textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        }
        return rect3;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008f A[LOOP:1: B:14:0x004c->B:29:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0093 A[EDGE_INSN: B:80:0x0093->B:31:0x0093 BREAK  A[LOOP:1: B:14:0x004c->B:29:0x008f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.compose.ui.input.pointer.util.Vector getFontFamilyResult(android.content.Context r20, androidx.core.provider.FontRequest r21) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.getFontFamilyResult(android.content.Context, androidx.core.provider.FontRequest):androidx.compose.ui.input.pointer.util.Vector");
    }

    public static final MainApp getGlobalContext() {
        MainApp mainApp = MainApp.app;
        return MainApp.Companion.getCurrent();
    }

    public static final Class getJavaClass(KClass kClass) {
        return ((ClassBasedDeclarationContainer) kClass).getJClass();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class getJavaObjectType(KClass kClass) {
        Class jClass = ((ClassBasedDeclarationContainer) kClass).getJClass();
        if (!jClass.isPrimitive()) {
            return jClass;
        }
        String name = jClass.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return jClass;
    }

    public static final ImageVector getTableChart() {
        ImageVector imageVector = _tableChart;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.TableChart", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(20.0f, 3.0f);
        builder2.lineTo(5.0f, 3.0f);
        builder2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        builder2.verticalLineToRelative(14.0f);
        builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        builder2.horizontalLineToRelative(15.0f);
        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        builder2.lineTo(22.0f, 5.0f);
        builder2.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        builder2.close();
        builder2.moveTo(20.0f, 5.0f);
        builder2.verticalLineToRelative(3.0f);
        builder2.lineTo(5.0f, 8.0f);
        builder2.lineTo(5.0f, 5.0f);
        builder2.horizontalLineToRelative(15.0f);
        builder2.close();
        builder2.moveTo(15.0f, 19.0f);
        builder2.horizontalLineToRelative(-5.0f);
        builder2.verticalLineToRelative(-9.0f);
        builder2.horizontalLineToRelative(5.0f);
        builder2.verticalLineToRelative(9.0f);
        builder2.close();
        builder2.moveTo(5.0f, 10.0f);
        builder2.horizontalLineToRelative(3.0f);
        builder2.verticalLineToRelative(9.0f);
        builder2.lineTo(5.0f, 19.0f);
        builder2.verticalLineToRelative(-9.0f);
        builder2.close();
        builder2.moveTo(17.0f, 19.0f);
        builder2.verticalLineToRelative(-9.0f);
        builder2.horizontalLineToRelative(3.0f);
        builder2.verticalLineToRelative(9.0f);
        builder2.horizontalLineToRelative(-3.0f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _tableChart = imageVectorBuild;
        return imageVectorBuild;
    }

    public static final boolean hasCollectionInfo(SemanticsNode semanticsNode) {
        return (_UtilKt.getOrNull(semanticsNode.getConfig(), SemanticsProperties.CollectionInfo) == null && _UtilKt.getOrNull(semanticsNode.getConfig(), SemanticsProperties.SelectableGroup) == null) ? false : true;
    }

    public static int indexOf(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("type needs to be >= FIRST and <= LAST, type=", i));
    }

    /* JADX INFO: renamed from: invertTo-JiSxe2E, reason: not valid java name */
    public static final boolean m566invertToJiSxe2E(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 == 0.0f) {
            return false;
        }
        float f30 = 1.0f / f29;
        fArr2[0] = ((f8 * f26) + ((f6 * f28) - (f7 * f27))) * f30;
        fArr2[1] = (((f3 * f27) + ((-f2) * f28)) - (f4 * f26)) * f30;
        fArr2[2] = ((f16 * f20) + ((f14 * f22) - (f15 * f21))) * f30;
        fArr2[3] = (((f11 * f21) + ((-f10) * f22)) - (f12 * f20)) * f30;
        float f31 = -f5;
        fArr2[4] = (((f7 * f25) + (f31 * f28)) - (f8 * f24)) * f30;
        fArr2[5] = ((f4 * f24) + ((f28 * f) - (f3 * f25))) * f30;
        float f32 = -f13;
        fArr2[6] = (((f15 * f19) + (f32 * f22)) - (f16 * f18)) * f30;
        fArr2[7] = ((f12 * f18) + ((f22 * f9) - (f11 * f19))) * f30;
        fArr2[8] = ((f8 * f23) + ((f5 * f27) - (f6 * f25))) * f30;
        fArr2[9] = (((f25 * f2) + ((-f) * f27)) - (f4 * f23)) * f30;
        fArr2[10] = ((f16 * f17) + ((f13 * f21) - (f14 * f19))) * f30;
        fArr2[11] = (((f19 * f10) + ((-f9) * f21)) - (f12 * f17)) * f30;
        fArr2[12] = (((f6 * f24) + (f31 * f26)) - (f7 * f23)) * f30;
        fArr2[13] = ((f3 * f23) + ((f * f26) - (f2 * f24))) * f30;
        fArr2[14] = (((f14 * f18) + (f32 * f20)) - (f15 * f17)) * f30;
        fArr2[15] = ((f11 * f17) + ((f9 * f20) - (f10 * f18))) * f30;
        return true;
    }

    public static final boolean isActive(CoroutineScope coroutineScope) {
        CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
        int i = Job.$r8$clinit;
        Job job = (Job) coroutineContext.get(UInt.Companion.$$INSTANCE$2);
        if (job != null) {
            return job.isActive();
        }
        return true;
    }

    public static final boolean isSimple(RoundRect roundRect) {
        long j = roundRect.topLeftCornerRadius;
        if (CornerRadius.m198getXimpl(j) == CornerRadius.m199getYimpl(j)) {
            float fM198getXimpl = CornerRadius.m198getXimpl(j);
            long j2 = roundRect.topRightCornerRadius;
            if (fM198getXimpl == CornerRadius.m198getXimpl(j2)) {
                if (CornerRadius.m198getXimpl(j) == CornerRadius.m199getYimpl(j2)) {
                    float fM198getXimpl2 = CornerRadius.m198getXimpl(j);
                    long j3 = roundRect.bottomRightCornerRadius;
                    if (fM198getXimpl2 == CornerRadius.m198getXimpl(j3)) {
                        if (CornerRadius.m198getXimpl(j) == CornerRadius.m199getYimpl(j3)) {
                            float fM198getXimpl3 = CornerRadius.m198getXimpl(j);
                            long j4 = roundRect.bottomLeftCornerRadius;
                            if (fM198getXimpl3 == CornerRadius.m198getXimpl(j4)) {
                                if (CornerRadius.m198getXimpl(j) == CornerRadius.m199getYimpl(j4)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean isStringNotNullAndNotEmpty(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static final boolean isTextField(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.GetTextLayoutResult;
        return semanticsConfiguration.contains(SemanticsActions.SetText);
    }

    public static final boolean isWhitespace(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static final int mapCapacity(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final KSerializer parametrizedSerializerOrNull(KClass kClass, ArrayList arrayList, Handshake$Companion$handshake$1 handshake$Companion$handshake$1) {
        KSerializer hashMapSerializer;
        KSerializer referenceArraySerializer;
        KSerializer tripleSerializer;
        if (areEqual(kClass, Reflection.getOrCreateKotlinClass(Collection.class)) ? true : areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) ? true : areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) ? true : areEqual(kClass, Reflection.getOrCreateKotlinClass(ArrayList.class))) {
            hashMapSerializer = new HashSetSerializer((KSerializer) arrayList.get(0), 1);
        } else if (areEqual(kClass, Reflection.getOrCreateKotlinClass(HashSet.class))) {
            hashMapSerializer = new HashSetSerializer((KSerializer) arrayList.get(0), 0);
        } else {
            if (areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) ? true : areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) ? true : areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashSet.class))) {
                hashMapSerializer = new HashSetSerializer((KSerializer) arrayList.get(0), 2);
            } else if (areEqual(kClass, Reflection.getOrCreateKotlinClass(HashMap.class))) {
                hashMapSerializer = new HashMapSerializer((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 0);
            } else {
                if (areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) ? true : areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) ? true : areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashMap.class))) {
                    hashMapSerializer = new HashMapSerializer((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 1);
                } else {
                    if (areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.Entry.class))) {
                        tripleSerializer = new PairSerializer((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 1);
                    } else {
                        if (areEqual(kClass, Reflection.getOrCreateKotlinClass(Pair.class))) {
                            referenceArraySerializer = new PairSerializer((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 0);
                        } else if (areEqual(kClass, Reflection.getOrCreateKotlinClass(Triple.class))) {
                            tripleSerializer = new TripleSerializer((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), (KSerializer) arrayList.get(2));
                        } else if (getJavaClass(kClass).isArray()) {
                            referenceArraySerializer = new ReferenceArraySerializer((KClass) handshake$Companion$handshake$1.invoke(), (KSerializer) arrayList.get(0));
                        } else {
                            hashMapSerializer = null;
                        }
                        hashMapSerializer = referenceArraySerializer;
                    }
                    hashMapSerializer = tripleSerializer;
                }
            }
        }
        if (hashMapSerializer != null) {
            return hashMapSerializer;
        }
        KSerializer[] kSerializerArr = (KSerializer[]) arrayList.toArray(new KSerializer[0]);
        return constructSerializerForGivenTypeArgs(kClass, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long parseOverLongIsoComponent(java.lang.String r7) {
        /*
            int r0 = r7.length()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L16
            java.lang.String r3 = "+-"
            char r4 = r7.charAt(r2)
            boolean r3 = kotlin.text.StringsKt__StringsKt.contains$default(r3, r4)
            if (r3 == 0) goto L16
            r3 = r1
            goto L17
        L16:
            r3 = r2
        L17:
            int r0 = r0 - r3
            r4 = 16
            if (r0 <= r4) goto L68
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            int r4 = kotlin.text.StringsKt__StringsKt.getLastIndex(r7)
            r0.<init>(r3, r4)
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L33
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L33
            goto L54
        L33:
            kotlin.ranges.IntProgressionIterator r0 = r0.iterator()
        L37:
            boolean r3 = r0.hasNext
            if (r3 == 0) goto L54
            int r3 = r0.nextInt()
            kotlin.ranges.CharRange r4 = new kotlin.ranges.CharRange
            r5 = 48
            r6 = 57
            r4.<init>(r5, r6)
            char r3 = r7.charAt(r3)
            boolean r3 = r4.contains(r3)
            if (r3 != 0) goto L37
            r0 = r2
            goto L55
        L54:
            r0 = r1
        L55:
            if (r0 == 0) goto L68
            char r7 = r7.charAt(r2)
            r0 = 45
            if (r7 != r0) goto L62
            r0 = -9223372036854775808
            goto L67
        L62:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L67:
            return r0
        L68:
            java.lang.String r0 = "+"
            boolean r0 = r7.startsWith(r0)
            if (r0 == 0) goto L74
            java.lang.String r7 = kotlin.text.StringsKt___StringsKt.drop(r7, r1)
        L74:
            long r0 = java.lang.Long.parseLong(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UnsignedKt.parseOverLongIsoComponent(java.lang.String):long");
    }

    public static CoroutineContext plus(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        return coroutineContext2 == EmptyCoroutineContext.INSTANCE ? coroutineContext : (CoroutineContext) coroutineContext2.fold(coroutineContext, CoroutineContext.AnonymousClass1.INSTANCE);
    }

    public static final ArrayList polyFitLeastSquares(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalArgumentException("x and y must be the same length");
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one point must be provided");
        }
        int size = 2 >= arrayList.size() ? arrayList.size() - 1 : 2;
        ArrayList arrayList3 = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList3.add(Float.valueOf(0.0f));
        }
        int size2 = arrayList.size();
        int i2 = size + 1;
        ConnectionPool connectionPool = new ConnectionPool(i2, size2);
        for (int i3 = 0; i3 < size2; i3++) {
            connectionPool.set(0, i3, 1.0f);
            for (int i4 = 1; i4 < i2; i4++) {
                connectionPool.set(i4, i3, ((Number) arrayList.get(i3)).floatValue() * connectionPool.get(i4 - 1, i3));
            }
        }
        ConnectionPool connectionPool2 = new ConnectionPool(i2, size2);
        ConnectionPool connectionPool3 = new ConnectionPool(i2, i2);
        int i5 = 0;
        while (i5 < i2) {
            for (int i6 = 0; i6 < size2; i6++) {
                connectionPool2.set(i5, i6, connectionPool.get(i5, i6));
            }
            for (int i7 = 0; i7 < i5; i7++) {
                float fTimes = connectionPool2.getRow(i5).times(connectionPool2.getRow(i7));
                for (int i8 = 0; i8 < size2; i8++) {
                    connectionPool2.set(i5, i8, connectionPool2.get(i5, i8) - (connectionPool2.get(i7, i8) * fTimes));
                }
            }
            Vector row = connectionPool2.getRow(i5);
            float fSqrt = (float) Math.sqrt(row.times(row));
            if (fSqrt < 1.0E-6d) {
                throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
            }
            float f = 1.0f / fSqrt;
            for (int i9 = 0; i9 < size2; i9++) {
                connectionPool2.set(i5, i9, connectionPool2.get(i5, i9) * f);
            }
            int i10 = 0;
            while (i10 < i2) {
                connectionPool3.set(i5, i10, i10 < i5 ? 0.0f : connectionPool2.getRow(i5).times(connectionPool.getRow(i10)));
                i10++;
            }
            i5++;
        }
        Vector vector = new Vector(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            ((Float[]) vector.elements)[i11] = Float.valueOf(((Number) arrayList2.get(i11)).floatValue() * 1.0f);
        }
        int i12 = i2 - 1;
        for (int i13 = i12; -1 < i13; i13--) {
            arrayList3.set(i13, Float.valueOf(connectionPool2.getRow(i13).times(vector)));
            int i14 = i13 + 1;
            if (i14 <= i12) {
                int i15 = i12;
                while (true) {
                    arrayList3.set(i13, Float.valueOf(((Number) arrayList3.get(i13)).floatValue() - (((Number) arrayList3.get(i15)).floatValue() * connectionPool3.get(i13, i15))));
                    if (i15 != i14) {
                        i15--;
                    }
                }
            }
            arrayList3.set(i13, Float.valueOf(((Number) arrayList3.get(i13)).floatValue() / connectionPool3.get(i13, i13)));
        }
        return arrayList3;
    }

    public static void sanitizeStackTrace(String str, RuntimeException runtimeException) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static final KSerializer serializer(UInt.Companion companion, KType kType) {
        KSerializer kSerializerSerializerByKTypeImpl$SerializersKt__SerializersKt = Okio.serializerByKTypeImpl$SerializersKt__SerializersKt(companion, kType, true);
        if (kSerializerSerializerByKTypeImpl$SerializersKt__SerializersKt != null) {
            return kSerializerSerializerByKTypeImpl$SerializersKt__SerializersKt;
        }
        String simpleName = ((ClassReference) ActualKt.kclass(kType)).getSimpleName();
        if (simpleName == null) {
            simpleName = "<local class name not available>";
        }
        throw new SerializationException("Serializer for class '" + simpleName + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n");
    }

    public static final ArrayList serializersForParameters(UInt.Companion companion, List list, boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(serializer(companion, (KType) it.next()));
            }
        } else {
            arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                KSerializer kSerializerSerializerByKTypeImpl$SerializersKt__SerializersKt = Okio.serializerByKTypeImpl$SerializersKt__SerializersKt(companion, (KType) it2.next(), false);
                if (kSerializerSerializerByKTypeImpl$SerializersKt__SerializersKt == null) {
                    return null;
                }
                arrayList.add(kSerializerSerializerByKTypeImpl$SerializersKt__SerializersKt);
            }
        }
        return arrayList;
    }

    public static final void setCollectionInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
        CollectionInfo collectionInfo = (CollectionInfo) _UtilKt.getOrNull(semanticsNode.getConfig(), SemanticsProperties.CollectionInfo);
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
        if (collectionInfo != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.rowCount, collectionInfo.columnCount, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (_UtilKt.getOrNull(semanticsNode.getConfig(), SemanticsProperties.SelectableGroup) != null) {
            List replacedChildren$ui_release = semanticsNode.getReplacedChildren$ui_release();
            int size = replacedChildren$ui_release.size();
            for (int i = 0; i < size; i++) {
                SemanticsNode semanticsNode2 = (SemanticsNode) replacedChildren$ui_release.get(i);
                if (semanticsNode2.getConfig().contains(SemanticsProperties.Selected)) {
                    arrayList.add(semanticsNode2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            boolean zCalculateIfHorizontallyStacked = calculateIfHorizontallyStacked(arrayList);
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zCalculateIfHorizontallyStacked ? 1 : arrayList.size(), zCalculateIfHorizontallyStacked ? arrayList.size() : 1, false, 0));
        }
    }

    public static final void setCollectionItemInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
        _BOUNDARY$$ExternalSyntheticOutline0.m(_UtilKt.getOrNull(semanticsNode.getConfig(), SemanticsProperties.CollectionItemInfo));
        SemanticsNode parent = semanticsNode.getParent();
        if (parent == null || _UtilKt.getOrNull(parent.getConfig(), SemanticsProperties.SelectableGroup) == null) {
            return;
        }
        CollectionInfo collectionInfo = (CollectionInfo) _UtilKt.getOrNull(parent.getConfig(), SemanticsProperties.CollectionInfo);
        if (collectionInfo != null) {
            if (collectionInfo.rowCount < 0 || collectionInfo.columnCount < 0) {
                return;
            }
        }
        if (semanticsNode.getConfig().contains(SemanticsProperties.Selected)) {
            ArrayList arrayList = new ArrayList();
            List replacedChildren$ui_release = parent.getReplacedChildren$ui_release();
            int size = replacedChildren$ui_release.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                SemanticsNode semanticsNode2 = (SemanticsNode) replacedChildren$ui_release.get(i2);
                if (semanticsNode2.getConfig().contains(SemanticsProperties.Selected)) {
                    arrayList.add(semanticsNode2);
                    if (semanticsNode2.layoutNode.placeOrder < semanticsNode.layoutNode.placeOrder) {
                        i++;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                boolean zCalculateIfHorizontallyStacked = calculateIfHorizontallyStacked(arrayList);
                int i3 = zCalculateIfHorizontallyStacked ? 0 : i;
                int i4 = zCalculateIfHorizontallyStacked ? i : 0;
                SemanticsConfiguration config = semanticsNode.getConfig();
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ContentDescription;
                config.getClass();
                SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.Selected;
                LocalKt$LocalAPI$1 localKt$LocalAPI$1 = LocalKt$LocalAPI$1.INSTANCE$25;
                Object objInvoke = config.props.get(semanticsPropertyKey2);
                if (objInvoke == null) {
                    objInvoke = localKt$LocalAPI$1.invoke();
                }
                accessibilityNodeInfoCompat.mInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, 1, i4, 1, false, ((Boolean) objInvoke).booleanValue()));
            }
        }
    }

    public static final String simpleIdentityToString(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static String stringPlus(Object obj, String str) {
        return str + obj;
    }

    public static void throwUninitializedPropertyAccessException(String str) {
        StartupException startupException = new StartupException("lateinit property " + str + " has not been initialized");
        sanitizeStackTrace(UnsignedKt.class.getName(), startupException);
        throw startupException;
    }

    public static final long toDuration(double d, DurationUnit durationUnit) {
        TimeUnit timeUnit = DurationUnit.NANOSECONDS.timeUnit;
        TimeUnit timeUnit2 = durationUnit.timeUnit;
        long jConvert = timeUnit.convert(1L, timeUnit2);
        double dConvert = jConvert > 0 ? jConvert * d : d / timeUnit2.convert(1L, timeUnit);
        if (!(!Double.isNaN(dConvert))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jRoundToLong = ResultKt.roundToLong(dConvert);
        if (new LongRange(-4611686018426999999L, 4611686018426999999L).contains(jRoundToLong)) {
            return durationOfNanos(jRoundToLong);
        }
        long jConvert2 = DurationUnit.MILLISECONDS.timeUnit.convert(1L, timeUnit2);
        return durationOfMillisNormalized(ResultKt.roundToLong(jConvert2 > 0 ? d * jConvert2 : d / timeUnit2.convert(1L, r0)));
    }

    public static final ProxyInfo toProxyInfo(CoreState coreState) {
        int i__offset = coreState.__offset(4);
        if (!((i__offset == 0 || coreState.bb.get(i__offset + coreState.bb_pos) == 0) ? false : true)) {
            return null;
        }
        int i__offset2 = coreState.__offset(6);
        String str__string = i__offset2 != 0 ? coreState.__string(i__offset2 + coreState.bb_pos) : null;
        int i__offset3 = coreState.__offset(8);
        int i = (i__offset3 != 0 ? coreState.bb.getShort(i__offset3 + coreState.bb_pos) : (short) 0) & 65535;
        int i__offset4 = coreState.__offset(10);
        int i__vector_len = i__offset4 != 0 ? coreState.__vector_len(i__offset4) : 0;
        ArrayList arrayList = new ArrayList(i__vector_len);
        for (int i2 = 0; i2 < i__vector_len; i2++) {
            int i__offset5 = coreState.__offset(10);
            arrayList.add(i__offset5 != 0 ? coreState.__string((i2 * 4) + coreState.__vector(i__offset5)) : null);
        }
        return ProxyInfo.buildDirectProxy(str__string, i, arrayList);
    }

    /* JADX INFO: renamed from: toSize-ozmzZPI, reason: not valid java name */
    public static final long m567toSizeozmzZPI(long j) {
        return _UtilKt.Size((int) (j >> 32), IntSize.m468getHeightimpl(j));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m568toStringimpl(int i) {
        if (i == 1) {
            return "Text";
        }
        if (i == 2) {
            return "Ascii";
        }
        if (i == 3) {
            return "Number";
        }
        if (i == 4) {
            return "Phone";
        }
        if (i == 5) {
            return "Uri";
        }
        if (i == 6) {
            return "Email";
        }
        if (i == 7) {
            return "Password";
        }
        if (i == 8) {
            return "NumberPassword";
        }
        return i == 9 ? "Decimal" : "Invalid";
    }

    public static final String toStringAsFixed(float f) {
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f2 = f * fPow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / fPow;
        return iMax > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }

    public static final double ulongToDouble(long j) {
        return ((j >>> 11) * ((double) 2048)) + (j & 2047);
    }

    @Override // com.github.kr328.clash.core.bridge.Handler
    public Serializable call(int i, ByteBuffer byteBuffer, Channel.FileDescriptor fileDescriptor, Continuation continuation) {
        return call$suspendImpl(this, i, byteBuffer, fileDescriptor, continuation);
    }

    public Object createAppSocket(int i, int i2, int i3) {
        throw new IllegalArgumentException("Unsupported");
    }

    public Object createVpn(CoreState coreState, Continuation continuation) {
        throw new IllegalArgumentException("Unsupported!");
    }

    public boolean isVpnWithSystemProxySupported() {
        return false;
    }

    public Object markSocket(Channel.FileDescriptor fileDescriptor) {
        throw new IllegalArgumentException("Unsupported!");
    }

    public Object releaseVpn() {
        throw new IllegalArgumentException("Unsupported");
    }

    public Object setSystemProxy(CoreState coreState) {
        throw new IllegalArgumentException("Unsupported!");
    }

    public static final long toDuration(long j, DurationUnit durationUnit) {
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        long jConvert = durationUnit.timeUnit.convert(4611686018426999999L, durationUnit2.timeUnit);
        boolean zContains = new LongRange(-jConvert, jConvert).contains(j);
        TimeUnit timeUnit = durationUnit.timeUnit;
        if (zContains) {
            return durationOfNanos(durationUnit2.timeUnit.convert(j, timeUnit));
        }
        return durationOfMillis(Utf8.coerceIn(DurationUnit.MILLISECONDS.timeUnit.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
    }

    public static final void LaunchedEffect(Object obj, Object obj2, Function2 function2, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(590241125);
        CoroutineContext effectCoroutineContext$runtime_release = composerImpl.parentContext.getEffectCoroutineContext$runtime_release();
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(obj) | composerImpl.changed(obj2);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            composerImpl.updateValue(new LaunchedEffectImpl(effectCoroutineContext$runtime_release, function2));
        }
        composerImpl.end(false);
        composerImpl.end(false);
    }

    public static final void LaunchedEffect(Object obj, Function2 function2, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1179185413);
        CoroutineContext effectCoroutineContext$runtime_release = composerImpl.parentContext.getEffectCoroutineContext$runtime_release();
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(obj);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            composerImpl.updateValue(new LaunchedEffectImpl(effectCoroutineContext$runtime_release, function2));
        }
        composerImpl.end(false);
        composerImpl.end(false);
    }

    public static final void LaunchedEffect(Object[] objArr, Function2 function2, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-139560008);
        CoroutineContext effectCoroutineContext$runtime_release = composerImpl.parentContext.getEffectCoroutineContext$runtime_release();
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        composerImpl.startReplaceableGroup(-568225417);
        boolean zChanged = false;
        for (Object obj : objArrCopyOf) {
            zChanged |= composerImpl.changed(obj);
        }
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            composerImpl.updateValue(new LaunchedEffectImpl(effectCoroutineContext$runtime_release, function2));
        }
        composerImpl.end(false);
        composerImpl.end(false);
    }
}
