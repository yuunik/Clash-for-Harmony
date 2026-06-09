package rikka.sui;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.inputmethod.EditorInfo;
import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.layout.AlignmentLineOffsetDp;
import androidx.compose.foundation.layout.InsetsValues;
import androidx.compose.foundation.layout.MaxIntrinsicWidthModifier;
import androidx.compose.foundation.layout.MinIntrinsicWidthModifier;
import androidx.compose.foundation.layout.PaddingModifier;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.PaddingValuesModifier;
import androidx.compose.foundation.layout.RowColumnParentData;
import androidx.compose.foundation.layout.SpacerMeasurePolicy;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.node.ModifierNodeOwnerScope;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverNode;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifier;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.android.StaticLayoutFactory23;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.concurrent.futures.AbstractResolvableFuture;
import androidx.core.graphics.Insets;
import androidx.startup.StartupException;
import com.github.kr328.clash.R;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.i18n.I18nImpl;
import com.github.kr328.clash.misc.BugReportBuilder;
import com.github.kr328.clash.misc.BugReportKt$encryptPassword$1;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.misc.Logger$warn$1;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.IDN;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Function;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArrayAsCollection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt___MapsJvmKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Active;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletedContinuation;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DispatchedCoroutine;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.LazyStandaloneCoroutine;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.UndispatchedCoroutine;
import kotlinx.coroutines.YieldContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.internal.CoroutineExceptionHandlerImplKt;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.NullableSerializer;
import kotlinx.serialization.internal.PrimitiveArrayDescriptor;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.StringJsonLexer;
import net.lingala.zip4j.io.outputstream.ZipOutputStream;
import net.lingala.zip4j.util.InternalZipConstants;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class Sui implements Encoder, CompositeEncoder {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final int CaretColor = 20;
    public static final int ContainerColor = 27;
    public static final int ContainerShape = 4;
    public static final int DisabledActiveIndicatorColor = 14;
    public static final int DisabledInputColor = 14;
    public static final int DisabledLabelColor = 14;
    public static final int DisabledLeadingIconColor = 14;
    public static final int DisabledSupportingColor = 14;
    public static final int DisabledTrailingIconColor = 14;
    public static final int ErrorActiveIndicatorColor = 2;
    public static final int ErrorFocusCaretColor = 2;
    public static final int ErrorLabelColor = 2;
    public static final int ErrorLeadingIconColor = 15;
    public static final int ErrorSupportingColor = 2;
    public static final int ErrorTrailingIconColor = 2;
    public static final int FocusActiveIndicatorColor = 20;
    public static final int FocusLabelColor = 20;
    public static final int FocusLeadingIconColor = 15;
    public static final int FocusSupportingColor = 15;
    public static final int FocusTrailingIconColor = 15;
    public static final int InputColor = 14;
    public static final int InputPlaceholderColor = 15;
    public static final int LabelColor = 15;
    public static final int LeadingIconColor = 15;
    public static final int SupportingColor = 15;
    public static final int TrailingIconColor = 15;
    public static ImageVector _arrowDownward;
    public static ImageVector _edit;
    public static ImageVector _flashOn;
    public static ImageVector _public;
    public static ImageVector _uploadFile;
    public static boolean isSui;
    public static final int[] EMPTY_INTS = new int[0];
    public static final Object[] EMPTY_OBJECTS = new Object[0];
    public static final ThreadMap emptyThreadMap = new ThreadMap(0, new long[0], new Object[0]);
    public static final StaticLayoutFactory23 delegate = new StaticLayoutFactory23();
    public static final Alignment.Companion SAVED_STATE_REGISTRY_OWNER_KEY = new Alignment.Companion();
    public static final Alignment.Companion VIEW_MODEL_STORE_OWNER_KEY = new Alignment.Companion();
    public static final Alignment.Companion DEFAULT_ARGS_KEY = new Alignment.Companion();
    public static final Symbol NO_VALUE = new Symbol("NO_VALUE", 0);
    public static final Symbol CONDITION_FALSE = new Symbol("CONDITION_FALSE", 0);

    public /* synthetic */ Sui() {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BoxWithConstraints(androidx.compose.ui.Modifier r13, androidx.compose.ui.Alignment r14, boolean r15, final kotlin.jvm.functions.Function3 r16, androidx.compose.runtime.Composer r17, final int r18, final int r19) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rikka.sui.Sui.BoxWithConstraints(androidx.compose.ui.Modifier, androidx.compose.ui.Alignment, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlinx.serialization.internal.InlineClassDescriptorKt$InlinePrimitiveDescriptor$1] */
    public static final InlineClassDescriptor InlinePrimitiveDescriptor(String str, final KSerializer kSerializer) {
        return new InlineClassDescriptor(str, new GeneratedSerializer() { // from class: kotlinx.serialization.internal.InlineClassDescriptorKt$InlinePrimitiveDescriptor$1
            @Override // kotlinx.serialization.internal.GeneratedSerializer
            public final KSerializer[] childSerializers() {
                return new KSerializer[]{kSerializer};
            }

            @Override // kotlinx.serialization.DeserializationStrategy
            public final Object deserialize(Decoder decoder) {
                throw new IllegalStateException("unsupported".toString());
            }

            @Override // kotlinx.serialization.DeserializationStrategy
            public final SerialDescriptor getDescriptor() {
                throw new IllegalStateException("unsupported".toString());
            }

            @Override // kotlinx.serialization.KSerializer
            public final void serialize(Encoder encoder, Object obj) {
                throw new IllegalStateException("unsupported".toString());
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            public final void typeParametersSerializers() {
            }
        });
    }

    public static final JsonDecodingException InvalidFloatingPointDecoded(Number number, String str, String str2) {
        return JsonDecodingException("Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) minify(str2, -1)), -1);
    }

    public static final JsonDecodingException InvalidFloatingPointEncoded(Number number, String str) {
        return new JsonDecodingException("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) minify(str, -1)), 1);
    }

    public static final JsonDecodingException InvalidKeyKindException(SerialDescriptor serialDescriptor) {
        return new JsonDecodingException("Value of type '" + serialDescriptor.getSerialName() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptor.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.", 1);
    }

    public static final JsonDecodingException JsonDecodingException(String str, int i) {
        if (i >= 0) {
            str = "Unexpected JSON token at offset " + i + ": " + str;
        }
        return new JsonDecodingException(str, 0);
    }

    public static final SharedFlowImpl MutableSharedFlow(int i, int i2, BufferOverflow bufferOverflow) {
        boolean z = true;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("replay cannot be negative, but was ", i).toString());
        }
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("extraBufferCapacity cannot be negative, but was ", i2).toString());
        }
        if (i <= 0 && i2 <= 0 && bufferOverflow != BufferOverflow.SUSPEND) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + bufferOverflow).toString());
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new SharedFlowImpl(i, i3, bufferOverflow);
    }

    /* JADX INFO: renamed from: PaddingValues-YgX7TsA$default, reason: not valid java name */
    public static PaddingValuesImpl m663PaddingValuesYgX7TsA$default(float f, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        float f2 = (i & 2) != 0 ? 0 : 0.0f;
        return new PaddingValuesImpl(f, f2, f, f2);
    }

    public static final PrimitiveSerialDescriptor PrimitiveSerialDescriptor(String str) {
        PrimitiveKind.INT r0 = PrimitiveKind.INT.INSTANCE$8;
        if (!(!StringsKt__StringsKt.isBlank(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        Iterator it = PrimitivesKt.BUILTIN_SERIALIZERS.keySet().iterator();
        while (it.hasNext()) {
            String strCapitalize = PrimitivesKt.capitalize(((ClassReference) ((KClass) it.next())).getSimpleName());
            if (StringsKt__StringsKt.equals(str, "kotlin." + strCapitalize) || StringsKt__StringsKt.equals(str, strCapitalize)) {
                throw new IllegalArgumentException(Utf8.trimIndent("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exist " + PrimitivesKt.capitalize(strCapitalize) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        return new PrimitiveSerialDescriptor(str, r0);
    }

    public static final void Spacer(Modifier modifier, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-72882467);
        SpacerMeasurePolicy spacerMeasurePolicy = SpacerMeasurePolicy.INSTANCE;
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifier);
        int i2 = (((((i << 3) & 112) | 384) << 9) & 7168) | 6;
        if (!(composerImpl.applier instanceof Applier)) {
            _UtilKt.invalidApplier();
            throw null;
        }
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
            composerImpl.createNode(shapesKt$LocalShapes$1);
        } else {
            composerImpl.useNode();
        }
        composerImpl.reusing = false;
        _UtilKt.m659setimpl(composerImpl, spacerMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        composableLambdaImplMaterializerOf.invoke(_BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, Integer.valueOf((i2 >> 3) & 112));
        composerImpl.startReplaceableGroup(2058660585);
        composerImpl.end(false);
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, true, false, false);
    }

    public static final long access$DistanceAndInLayer(float f, boolean z) {
        return ((z ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f)) << 32);
    }

    public static final void access$addLayoutNodeChildren(MutableVector mutableVector, Modifier.Node node) {
        MutableVector mutableVector2 = requireLayoutNode(node).get_children$ui_release();
        int i = mutableVector2.size;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = mutableVector2.content;
            do {
                mutableVector.add(((LayoutNode) objArr[i2]).nodes.head);
                i2--;
            } while (i2 >= 0);
        }
    }

    public static final int access$calculateAlignmentAndPlaceChildAsNeeded(LookaheadCapablePlaceable lookaheadCapablePlaceable, AlignmentLine alignmentLine) {
        int iM464getYimpl;
        LookaheadCapablePlaceable child = lookaheadCapablePlaceable.getChild();
        if (!(child != null)) {
            throw new IllegalStateException(("Child of " + lookaheadCapablePlaceable + " cannot be null when calculating alignment line").toString());
        }
        if (lookaheadCapablePlaceable.getMeasureResult$ui_release().getAlignmentLines().containsKey(alignmentLine)) {
            Integer num = (Integer) lookaheadCapablePlaceable.getMeasureResult$ui_release().getAlignmentLines().get(alignmentLine);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int i = child.get(alignmentLine);
        if (i == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        child.isShallowPlacing = true;
        lookaheadCapablePlaceable.isPlacingForAlignment = true;
        lookaheadCapablePlaceable.replace$ui_release();
        child.isShallowPlacing = false;
        lookaheadCapablePlaceable.isPlacingForAlignment = false;
        if (alignmentLine instanceof HorizontalAlignmentLine) {
            iM464getYimpl = IntOffset.m464getYimpl(child.mo363getPositionnOccac());
        } else {
            long jMo363getPositionnOccac = child.mo363getPositionnOccac();
            int i2 = IntOffset.$r8$clinit;
            iM464getYimpl = (int) (jMo363getPositionnOccac >> 32);
        }
        return iM464getYimpl + i;
    }

    public static final int access$intrinsicSize(List list, ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1, ScrollState$Companion$Saver$1 scrollState$Companion$Saver$12, int i, int i2, int i3, int i4) {
        if (i3 == i4) {
            int size = list.size();
            float f = 0.0f;
            int iMax = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) list.get(i6);
                float weight = getWeight(getRowColumnParentData(intrinsicMeasurable));
                int iIntValue = ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue();
                if (weight == 0.0f) {
                    i5 += iIntValue;
                } else if (weight > 0.0f) {
                    f += weight;
                    iMax = Math.max(iMax, ResultKt.roundToInt(iIntValue / weight));
                }
            }
            return ((list.size() - 1) * i2) + ResultKt.roundToInt(iMax * f) + i5;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size2 = list.size();
        float f2 = 0.0f;
        int iMax2 = 0;
        for (int i7 = 0; i7 < size2; i7++) {
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) list.get(i7);
            float weight2 = getWeight(getRowColumnParentData(intrinsicMeasurable2));
            if (weight2 == 0.0f) {
                int iMin2 = Math.min(((Number) scrollState$Companion$Saver$12.invoke((Object) intrinsicMeasurable2, (Object) Integer.MAX_VALUE)).intValue(), i - iMin);
                iMin += iMin2;
                iMax2 = Math.max(iMax2, ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable2, Integer.valueOf(iMin2))).intValue());
            } else if (weight2 > 0.0f) {
                f2 += weight2;
            }
        }
        int iRoundToInt = f2 == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : ResultKt.roundToInt(Math.max(i - iMin, 0) / f2);
        int size3 = list.size();
        for (int i8 = 0; i8 < size3; i8++) {
            IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) list.get(i8);
            float weight3 = getWeight(getRowColumnParentData(intrinsicMeasurable3));
            if (weight3 > 0.0f) {
                iMax2 = Math.max(iMax2, ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable3, Integer.valueOf(iRoundToInt != Integer.MAX_VALUE ? ResultKt.roundToInt(iRoundToInt * weight3) : Integer.MAX_VALUE))).intValue());
            }
        }
        return iMax2;
    }

    /* JADX INFO: renamed from: access$nextUncheckedUntil-hw7D004, reason: not valid java name */
    public static final Modifier.Node m664access$nextUncheckedUntilhw7D004(DelegatableNode delegatableNode, int i) {
        Modifier.Node node = ((Modifier.Node) delegatableNode).node.child;
        if (node != null && (node.aggregateChildKindSet & i) != 0) {
            while (node != null) {
                int i2 = node.kindSet;
                if ((i2 & 2) != 0) {
                    break;
                }
                if ((i2 & i) != 0) {
                    return node;
                }
                node = node.child;
            }
        }
        return null;
    }

    public static final void access$updateChildMeasurables(LayoutNode layoutNode, MutableVector mutableVector, FocusProperties$exit$1 focusProperties$exit$1) {
        MutableVector mutableVector2 = layoutNode.get_children$ui_release();
        int i = mutableVector2.size;
        if (i > 0) {
            Object[] objArr = mutableVector2.content;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                int i3 = mutableVector.size;
                Object objInvoke = focusProperties$exit$1.invoke(layoutNode2);
                if (i3 <= i2) {
                    mutableVector.add(objInvoke);
                } else {
                    Object[] objArr2 = mutableVector.content;
                    Object obj = objArr2[i2];
                    objArr2[i2] = objInvoke;
                }
                i2++;
            } while (i2 < i);
        }
        mutableVector.removeRange(layoutNode.getChildren$ui_release().size(), mutableVector.size);
    }

    public static final ArrayList ancestors(DelegatableNode delegatableNode, int i) {
        NodeChain nodeChain;
        Modifier.Node node = ((Modifier.Node) delegatableNode).node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Node node2 = node.parent;
        LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(delegatableNode);
        ArrayList arrayList = null;
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & i) != 0) {
                while (node2 != null) {
                    if ((node2.kindSet & i) != 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(node2);
                    }
                    node2 = node2.parent;
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
        }
        return arrayList;
    }

    public static final ArrayList arrayListOf(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ArrayAsCollection(objArr, true));
    }

    public static final Object[] arrayOfUninitializedElements(int i) {
        if (i >= 0) {
            return new Object[i];
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0102, code lost:
    
        access$addLayoutNodeChildren(r1, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void autoInvalidateNode(androidx.compose.ui.Modifier.Node r8, int r9) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rikka.sui.Sui.autoInvalidateNode(androidx.compose.ui.Modifier$Node, int):void");
    }

    public static int binarySearch(int[] iArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static int binarySearch$default(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        int i = 0;
        rangeCheck$CollectionsKt__CollectionsKt(arrayList.size(), 0, size);
        int i2 = size - 1;
        while (i <= i2) {
            int i3 = (i + i2) >>> 1;
            int iCompareValues = UnsignedKt.compareValues((Comparable) arrayList.get(i3), comparable);
            if (iCompareValues < 0) {
                i = i3 + 1;
            } else {
                if (iCompareValues <= 0) {
                    return i3;
                }
                i2 = i3 - 1;
            }
        }
        return -(i + 1);
    }

    public static final ListBuilder build(List list) {
        ListBuilder listBuilder = (ListBuilder) list;
        if (listBuilder.backing != null) {
            throw new IllegalStateException();
        }
        listBuilder.checkIsMutable();
        listBuilder.isReadOnly = true;
        return listBuilder;
    }

    public static final SerialDescriptorImpl buildClassSerialDescriptor(String str, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (!(!StringsKt__StringsKt.isBlank(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(str);
        function1.invoke(classSerialDescriptorBuilder);
        return new SerialDescriptorImpl(str, StructureKind.MAP.INSTANCE$1, classSerialDescriptorBuilder.elementNames.size(), FilesKt__UtilsKt.toList(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    public static final SerialDescriptorImpl buildSerialDescriptor(String str, SerialKind serialKind, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (!(!StringsKt__StringsKt.isBlank(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        if (!(!UnsignedKt.areEqual(serialKind, StructureKind.MAP.INSTANCE$1))) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(str);
        function1.invoke(classSerialDescriptorBuilder);
        return new SerialDescriptorImpl(str, serialKind, classSerialDescriptorBuilder.elementNames.size(), FilesKt__UtilsKt.toList(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    public static final float calculateEndPadding(PaddingValuesImpl paddingValuesImpl, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValuesImpl.m54calculateRightPaddingu2uoSUM(layoutDirection) : paddingValuesImpl.m53calculateLeftPaddingu2uoSUM(layoutDirection);
    }

    public static final int calculateNodeKindSetFrom(Modifier.Element element) {
        int i = element instanceof LayoutModifier ? 3 : 1;
        if (element instanceof DrawModifier) {
            i |= 4;
        }
        if (element instanceof SemanticsModifier) {
            i |= 8;
        }
        if (element instanceof PointerInputModifier) {
            i |= 16;
        }
        if ((element instanceof ModifierLocalConsumer) || (element instanceof ModifierLocalProvider)) {
            i |= 32;
        }
        if (element instanceof OnGloballyPositionedModifier) {
            i |= 256;
        }
        if (element instanceof ParentDataModifier) {
            i |= 64;
        }
        return ((element instanceof OnPlacedModifier) || (element instanceof OnRemeasuredModifier)) ? i | 128 : i;
    }

    public static final float calculateStartPadding(PaddingValuesImpl paddingValuesImpl, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValuesImpl.m53calculateLeftPaddingu2uoSUM(layoutDirection) : paddingValuesImpl.m54calculateRightPaddingu2uoSUM(layoutDirection);
    }

    public static void cancelChildren$default(CoroutineContext coroutineContext) {
        Sequence children;
        Job job = (Job) coroutineContext.get(UInt.Companion.$$INSTANCE$2);
        if (job == null || (children = job.getChildren()) == null) {
            return;
        }
        Iterator it = children.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).cancel(null);
        }
    }

    public static final SerialDescriptor carrierDescriptor(SerialDescriptor serialDescriptor, UInt.Companion companion) {
        if (!UnsignedKt.areEqual(serialDescriptor.getKind(), SerialKind.CONTEXTUAL.INSTANCE)) {
            return serialDescriptor.isInline() ? carrierDescriptor(serialDescriptor.getElementDescriptor(0), companion) : serialDescriptor;
        }
        if (Utf8.getCapturedKClass(serialDescriptor) == null) {
            return serialDescriptor;
        }
        companion.getClass();
        return serialDescriptor;
    }

    public static void checkBounds(CharSequence charSequence, int i) {
        if (i > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static final void checkParallelism(int i) {
        if (!(i >= 1)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Expected positive parallelism level, but got ", i).toString());
        }
    }

    public static final void closeFinally(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                UnsignedKt.addSuppressed(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SemanticsConfiguration collapsedSemanticsConfiguration(SemanticsModifierNode semanticsModifierNode) {
        Modifier.Node node = ((Modifier.Node) semanticsModifierNode).node.child;
        if (node == null || (node.aggregateChildKindSet & 8) == 0) {
            node = null;
        } else {
            while (node != null) {
                if ((node.kindSet & 8) != 0) {
                    break;
                }
                node = node.child;
            }
            node = null;
        }
        SemanticsModifierNode semanticsModifierNode2 = (SemanticsModifierNode) (node instanceof SemanticsModifierNode ? node : null);
        if (semanticsModifierNode2 == null || semanticsModifierNode.getSemanticsConfiguration().isClearingSemantics) {
            return semanticsModifierNode.getSemanticsConfiguration();
        }
        SemanticsConfiguration semanticsConfiguration = semanticsModifierNode.getSemanticsConfiguration();
        semanticsConfiguration.getClass();
        SemanticsConfiguration semanticsConfiguration2 = new SemanticsConfiguration();
        semanticsConfiguration2.isMergingSemanticsOfDescendants = semanticsConfiguration.isMergingSemanticsOfDescendants;
        semanticsConfiguration2.isClearingSemantics = semanticsConfiguration.isClearingSemantics;
        semanticsConfiguration2.props.putAll(semanticsConfiguration.props);
        SemanticsConfiguration semanticsConfigurationCollapsedSemanticsConfiguration = collapsedSemanticsConfiguration(semanticsModifierNode2);
        if (semanticsConfigurationCollapsedSemanticsConfiguration.isMergingSemanticsOfDescendants) {
            semanticsConfiguration2.isMergingSemanticsOfDescendants = true;
        }
        if (semanticsConfigurationCollapsedSemanticsConfiguration.isClearingSemantics) {
            semanticsConfiguration2.isClearingSemantics = true;
        }
        for (Map.Entry entry : semanticsConfigurationCollapsedSemanticsConfiguration.props.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = semanticsConfiguration2.props;
            if (!linkedHashMap.containsKey(semanticsPropertyKey)) {
                linkedHashMap.put(semanticsPropertyKey, value);
            } else if (value instanceof AccessibilityAction) {
                AccessibilityAction accessibilityAction = (AccessibilityAction) linkedHashMap.get(semanticsPropertyKey);
                String str = accessibilityAction.label;
                if (str == null) {
                    str = ((AccessibilityAction) value).label;
                }
                Function function = accessibilityAction.action;
                if (function == null) {
                    function = ((AccessibilityAction) value).action;
                }
                linkedHashMap.put(semanticsPropertyKey, new AccessibilityAction(str, function));
            }
        }
        return semanticsConfiguration2;
    }

    public static final void collectBugReport(OutputStream outputStream, boolean z) {
        String hexString;
        LinkedHashMap linkedHashMap;
        if (z) {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            hexString = toHexString(bArr);
        } else {
            hexString = null;
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream, hexString != null ? hexString.toCharArray() : null);
        try {
            if (hexString != null) {
                Pair[] pairArr = {new Pair("archive.password", toHexString(encryptPassword(hexString)))};
                linkedHashMap = new LinkedHashMap(UnsignedKt.mapCapacity(1));
                MapsKt___MapsJvmKt.putAll(linkedHashMap, pairArr);
            } else {
                linkedHashMap = new LinkedHashMap();
            }
            ResultKt.buildBugReport(new BugReportBuilder(zipOutputStream, hexString != null, linkedHashMap));
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.entrySet(), "\n", null, null, Logger$warn$1.INSTANCE$20, 30);
            if (zipOutputStream.streamClosed) {
                throw new IOException("Stream is closed");
            }
            zipOutputStream.zipModel.endOfCentralDirectoryRecord.comment = strJoinToString$default;
            UnsignedKt.closeFinally(zipOutputStream, null);
        } finally {
        }
    }

    /* JADX INFO: renamed from: compareTo-S_HNhKs, reason: not valid java name */
    public static final int m665compareToS_HNhKs(long j, long j2) {
        boolean zM673isInLayerimpl = m673isInLayerimpl(j);
        return zM673isInLayerimpl != m673isInLayerimpl(j2) ? zM673isInLayerimpl ? -1 : 1 : (int) Math.signum(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
    }

    public static void copyTo$default(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    /* JADX INFO: renamed from: cron_expr-impl, reason: not valid java name */
    public static final String m666cron_exprimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 147872467, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_auto_update_cron_expr);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: daily-impl, reason: not valid java name */
    public static final String m667dailyimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1242351962, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_auto_update_daily);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00dd, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f A[LOOP:2: B:24:0x004c->B:49:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a0 A[EDGE_INSN: B:90:0x00a0->B:53:0x00a0 BREAK  A[LOOP:2: B:24:0x004c->B:49:0x008f], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.net.InetAddress decodeIpv6(int r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rikka.sui.Sui.decodeIpv6(int, int, java.lang.String):java.net.InetAddress");
    }

    /* JADX INFO: renamed from: disabled-impl, reason: not valid java name */
    public static final String m668disabledimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -67582427, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_auto_update_disabled);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final byte[] encryptPassword(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, CertificateException {
        Signature signature;
        int i = Build.VERSION.SDK_INT;
        int i2 = 0;
        if (i >= 28) {
            signature = (i >= 33 ? UnsignedKt.getGlobalContext().getPackageManager().getPackageInfo(UnsignedKt.getGlobalContext().getPackageName(), PackageManager.PackageInfoFlags.of(134217728L)).signingInfo : UnsignedKt.getGlobalContext().getPackageManager().getPackageInfo(UnsignedKt.getGlobalContext().getPackageName(), 134217728).signingInfo).getSigningCertificateHistory()[0];
        } else {
            signature = UnsignedKt.getGlobalContext().getPackageManager().getPackageInfo(UnsignedKt.getGlobalContext().getPackageName(), 64).signatures[0];
        }
        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        Logger.debug$default("BugReport", "Signature loaded", null, new BugReportKt$encryptPassword$1(certificateGenerateCertificate, i2), 4);
        if (UnsignedKt.areEqual(certificateGenerateCertificate.getPublicKey().getAlgorithm(), "RSA")) {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, certificateGenerateCertificate.getPublicKey());
            return cipher.doFinal(str.getBytes(Charsets.UTF_8));
        }
        throw new UnsupportedOperationException("Unsupported public key algorithm: " + certificateGenerateCertificate.getPublicKey().getAlgorithm());
    }

    public static final void ensureActive(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.get(UInt.Companion.$$INSTANCE$2);
        if (job != null && !job.isActive()) {
            throw job.getCancellationException();
        }
    }

    public static final LinkedHashMap extractSingleLine(Cursor cursor) {
        Object objValueOf;
        if (cursor.getCount() != 1) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Unexpected column count ", cursor.getColumnCount()));
        }
        cursor.moveToFirst();
        String[] columnNames = cursor.getColumnNames();
        int iMapCapacity = UnsignedKt.mapCapacity(columnNames.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (String str : columnNames) {
            int columnIndex = cursor.getColumnIndex(str);
            int type = cursor.getType(columnIndex);
            if (type == 0) {
                objValueOf = null;
            } else if (type == 1) {
                objValueOf = Integer.valueOf(cursor.getInt(columnIndex));
            } else if (type == 2) {
                objValueOf = Float.valueOf(cursor.getFloat(columnIndex));
            } else if (type == 3) {
                objValueOf = cursor.getString(columnIndex);
            } else {
                if (type != 4) {
                    throw new IllegalArgumentException("Unreachable");
                }
                objValueOf = cursor.getBlob(columnIndex);
            }
            linkedHashMap.put(str, objValueOf);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: fixed_interval-impl, reason: not valid java name */
    public static final String m669fixed_intervalimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1512602791, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_auto_update_fixed_interval);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static /* synthetic */ Flow fuse$default(FusibleFlow fusibleFlow, DefaultIoScheduler defaultIoScheduler, int i, BufferOverflow bufferOverflow, int i2) {
        CoroutineContext coroutineContext = defaultIoScheduler;
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return fusibleFlow.fuse(coroutineContext, i, bufferOverflow);
    }

    public static byte[] getBytesFromString(String str, Charset charset) {
        return charset == null ? str.getBytes(InternalZipConstants.ZIP4J_DEFAULT_CHARSET) : str.getBytes(charset);
    }

    public static final ImageVector getFlashOn() {
        ImageVector imageVector = _flashOn;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.FlashOn", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PathNode.MoveTo(7.0f, 2.0f));
        arrayList.add(new PathNode.RelativeVerticalTo(11.0f));
        arrayList.add(new PathNode.RelativeHorizontalTo(3.0f));
        arrayList.add(new PathNode.RelativeVerticalTo(9.0f));
        arrayList.add(new PathNode.RelativeLineTo(7.0f, -12.0f));
        arrayList.add(new PathNode.RelativeHorizontalTo(-4.0f));
        arrayList.add(new PathNode.RelativeLineTo(3.0f, -8.0f));
        arrayList.add(PathNode.Close.INSTANCE);
        ImageVector.Builder.m323addPathoIyEayM$default(builder, arrayList, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _flashOn = imageVectorBuild;
        return imageVectorBuild;
    }

    /* JADX INFO: renamed from: getIncludeSelfInTraversal-H91voCI, reason: not valid java name */
    public static final boolean m670getIncludeSelfInTraversalH91voCI(int i) {
        return (i & 128) != 0;
    }

    public static final Job getJob(CoroutineContext coroutineContext) {
        int i = Job.$r8$clinit;
        Job job = (Job) coroutineContext.get(UInt.Companion.$$INSTANCE$2);
        if (job != null) {
            return job;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    public static final int getLastIndex(List list) {
        return list.size() - 1;
    }

    public static final KSerializer getNullable(KSerializer kSerializer) {
        return kSerializer.getDescriptor().isNullable() ? kSerializer : new NullableSerializer(kSerializer);
    }

    public static final CancellableContinuationImpl getOrCreateCancellableContinuation(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl;
        boolean z;
        boolean z2 = true;
        if (!(continuation instanceof DispatchedContinuation)) {
            return new CancellableContinuationImpl(1, continuation);
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = DispatchedContinuation._reusableCancellableContinuation$FU;
            Object obj = atomicReferenceFieldUpdater.get(dispatchedContinuation);
            Symbol symbol = ResultKt.REUSABLE_CLAIMED;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(dispatchedContinuation, symbol);
                cancellableContinuationImpl = null;
                break;
            }
            if (obj instanceof CancellableContinuationImpl) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(dispatchedContinuation, obj, symbol)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(dispatchedContinuation) != obj) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    cancellableContinuationImpl = (CancellableContinuationImpl) obj;
                    break;
                }
            } else if (obj != symbol && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (cancellableContinuationImpl != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = CancellableContinuationImpl._state$FU;
            Object obj2 = atomicReferenceFieldUpdater2.get(cancellableContinuationImpl);
            if (!(obj2 instanceof CompletedContinuation) || ((CompletedContinuation) obj2).idempotentResume == null) {
                CancellableContinuationImpl._decisionAndIndex$FU.set(cancellableContinuationImpl, 536870911);
                atomicReferenceFieldUpdater2.set(cancellableContinuationImpl, Active.INSTANCE);
            } else {
                cancellableContinuationImpl.detachChild$kotlinx_coroutines_core();
                z2 = false;
            }
            CancellableContinuationImpl cancellableContinuationImpl2 = z2 ? cancellableContinuationImpl : null;
            if (cancellableContinuationImpl2 != null) {
                return cancellableContinuationImpl2;
            }
        }
        return new CancellableContinuationImpl(2, continuation);
    }

    public static final RowColumnParentData getRowColumnParentData(IntrinsicMeasurable intrinsicMeasurable) {
        Object parentData = intrinsicMeasurable.getParentData();
        if (parentData instanceof RowColumnParentData) {
            return (RowColumnParentData) parentData;
        }
        return null;
    }

    /* JADX INFO: renamed from: getSegment-impl, reason: not valid java name */
    public static final Segment m671getSegmentimpl(Object obj) {
        if (obj != _UtilKt.CLOSED) {
            return (Segment) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final float getWeight(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.weight;
        }
        return 0.0f;
    }

    public static final void handleCoroutineException(CoroutineContext coroutineContext, Throwable th) {
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) coroutineContext.get(UInt.Companion.$$INSTANCE$1);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.handleException(coroutineContext, th);
            } else {
                handleUncaughtCoroutineException(coroutineContext, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                UnsignedKt.addSuppressed(runtimeException, th);
                th = runtimeException;
            }
            handleUncaughtCoroutineException(coroutineContext, th);
        }
    }

    public static void handleFourBytes(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (!isNotTrailingByte(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !isNotTrailingByte(b3) && !isNotTrailingByte(b4)) {
                int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw new IllegalArgumentException("Invalid UTF-8");
    }

    public static void handleThreeBytes(byte b, byte b2, byte b3, char[] cArr, int i) {
        if (isNotTrailingByte(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || isNotTrailingByte(b3)))) {
            throw new IllegalArgumentException("Invalid UTF-8");
        }
        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }

    public static void handleTwoBytes(byte b, byte b2, char[] cArr, int i) {
        if (b < -62) {
            throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
        }
        if (isNotTrailingByte(b2)) {
            throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    public static final void handleUncaughtCoroutineException(CoroutineContext coroutineContext, Throwable th) {
        Throwable runtimeException;
        Iterator it = CoroutineExceptionHandlerImplKt.platformExceptionHandlers.iterator();
        while (it.hasNext()) {
            try {
                ((CoroutineExceptionHandler) it.next()).handleException(coroutineContext, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    UnsignedKt.addSuppressed(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            UnsignedKt.addSuppressed(th, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final int hashCodeImpl(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        int iHashCode = (serialDescriptor.getSerialName().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        int elementsCount = serialDescriptor.getElementsCount();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(elementsCount > 0)) {
                break;
            }
            int i2 = elementsCount - 1;
            int i3 = i * 31;
            String serialName = serialDescriptor.getElementDescriptor(serialDescriptor.getElementsCount() - elementsCount).getSerialName();
            if (serialName != null) {
                iHashCode2 = serialName.hashCode();
            }
            i = i3 + iHashCode2;
            elementsCount = i2;
        }
        int elementsCount2 = serialDescriptor.getElementsCount();
        int iHashCode3 = 1;
        while (true) {
            if (!(elementsCount2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = elementsCount2 - 1;
            int i5 = iHashCode3 * 31;
            SerialKind kind = serialDescriptor.getElementDescriptor(serialDescriptor.getElementsCount() - elementsCount2).getKind();
            iHashCode3 = i5 + (kind != null ? kind.hashCode() : 0);
            elementsCount2 = i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void invalidateDraw(DrawModifierNode drawModifierNode) {
        if (((Modifier.Node) drawModifierNode).node.isAttached) {
            m682requireCoordinator64DMado(drawModifierNode, 1).invalidateLayer();
        }
    }

    public static final boolean isActive(CoroutineContext coroutineContext) {
        int i = Job.$r8$clinit;
        Job job = (Job) coroutineContext.get(UInt.Companion.$$INSTANCE$2);
        if (job != null) {
            return job.isActive();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean isAttached(PointerInputModifierNode pointerInputModifierNode) {
        return ((Modifier.Node) pointerInputModifierNode).node.isAttached;
    }

    /* JADX INFO: renamed from: isClosed-impl, reason: not valid java name */
    public static final boolean m672isClosedimpl(Object obj) {
        return obj == _UtilKt.CLOSED;
    }

    /* JADX INFO: renamed from: isInLayer-impl, reason: not valid java name */
    public static final boolean m673isInLayerimpl(long j) {
        return ((int) (j & 4294967295L)) != 0;
    }

    public static boolean isNotTrailingByte(byte b) {
        return b > -65;
    }

    public static StandaloneCoroutine launch$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, int i, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = 1;
        }
        CoroutineContext coroutineContextNewCoroutineContext = ResultKt.newCoroutineContext(coroutineScope, coroutineContext);
        StandaloneCoroutine lazyStandaloneCoroutine = i == 2 ? new LazyStandaloneCoroutine(coroutineContextNewCoroutineContext, function2) : new StandaloneCoroutine(coroutineContextNewCoroutineContext, true);
        lazyStandaloneCoroutine.start$enumunboxing$(i, lazyStandaloneCoroutine, function2);
        return lazyStandaloneCoroutine;
    }

    public static final List listOf(Object... objArr) {
        return objArr.length > 0 ? Arrays.asList(objArr) : EmptyList.INSTANCE;
    }

    public static final CharSequence minify(CharSequence charSequence, int i) {
        if (charSequence.length() < 200) {
            return charSequence;
        }
        if (i == -1) {
            int length = charSequence.length() - 60;
            if (length <= 0) {
                return charSequence;
            }
            return "....." + charSequence.subSequence(length, charSequence.length()).toString();
        }
        int i2 = i - 30;
        int i3 = i + 30;
        String str = i2 <= 0 ? "" : ".....";
        String str2 = i3 >= charSequence.length() ? "" : ".....";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (i2 < 0) {
            i2 = 0;
        }
        int length2 = charSequence.length();
        if (i3 > length2) {
            i3 = length2;
        }
        sb.append(charSequence.subSequence(i2, i3).toString());
        sb.append(str2);
        return sb.toString();
    }

    public static final ArrayList mutableListOf(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ArrayAsCollection(objArr, true));
    }

    /* JADX INFO: renamed from: n-impl, reason: not valid java name */
    public static final String m674nimpl(I18nImpl i18nImpl, long j, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1068878358);
        FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
        composerImpl.startReplaceableGroup(1259739109);
        Long lValueOf = Long.valueOf(j);
        composerImpl.startReplaceableGroup(1618982084);
        boolean zChanged = composerImpl.changed(lValueOf) | composerImpl.changed(i18nImpl) | composerImpl.changed(formatterKt$DefaultFormatter$1);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            Resources resources = i18nImpl.RES;
            objNextSlot = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_profiles_edit_profile_providers_requires_upload_n), new Object[]{Long.valueOf(j)});
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: name-impl$3, reason: not valid java name */
    public static final String m675nameimpl$3(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1136656214, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_launching_runas_name);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final Modifier.Node nearestAncestor(DelegatableNode delegatableNode, int i) {
        NodeChain nodeChain;
        Modifier.Node node = ((Modifier.Node) delegatableNode).node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Node node2 = node.parent;
        LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(delegatableNode);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & i) != 0) {
                while (node2 != null) {
                    if ((node2.kindSet & i) != 0) {
                        return node2;
                    }
                    node2 = node2.parent;
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void observeReads(Modifier.Node node, Function0 function0) {
        ModifierNodeOwnerScope modifierNodeOwnerScope = node.ownerScope;
        if (modifierNodeOwnerScope == null) {
            modifierNodeOwnerScope = new ModifierNodeOwnerScope((ObserverNode) node);
            node.ownerScope = modifierNodeOwnerScope;
        }
        requireOwner(node).getSnapshotObserver().observeReads$ui_release(modifierNodeOwnerScope, AndroidComposeView$semanticsModifier$1.INSTANCE$4, function0);
    }

    /* JADX INFO: renamed from: one-impl, reason: not valid java name */
    public static final String m676oneimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -2069526402, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_providers_requires_upload_one);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final List optimizeReadOnlyList(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : Collections.singletonList(list.get(0)) : EmptyList.INSTANCE;
    }

    public static final Modifier padding(Modifier modifier, PaddingValuesImpl paddingValuesImpl) {
        return modifier.then(new PaddingValuesModifier(paddingValuesImpl));
    }

    /* JADX INFO: renamed from: padding-3ABfNKs, reason: not valid java name */
    public static final Modifier m677padding3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new PaddingModifier(f, f, f, f));
    }

    /* JADX INFO: renamed from: padding-VpY3zN4, reason: not valid java name */
    public static final Modifier m678paddingVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(new PaddingModifier(f, f2, f, f2));
    }

    /* JADX INFO: renamed from: padding-VpY3zN4$default, reason: not valid java name */
    public static Modifier m679paddingVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return m678paddingVpY3zN4(modifier, f, f2);
    }

    /* JADX INFO: renamed from: padding-qDBjuR0$default, reason: not valid java name */
    public static Modifier m680paddingqDBjuR0$default(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return modifier.then(new PaddingModifier(f, f2, f3, f4));
    }

    /* JADX INFO: renamed from: paddingFrom-4j6BHR0$default, reason: not valid java name */
    public static Modifier m681paddingFrom4j6BHR0$default(HorizontalAlignmentLine horizontalAlignmentLine, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = Float.NaN;
        }
        if ((i & 4) != 0) {
            f2 = Float.NaN;
        }
        return new AlignmentLineOffsetDp(horizontalAlignmentLine, f, f2);
    }

    public static final void rangeCheck$CollectionsKt__CollectionsKt(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("fromIndex (", i2, ") is less than zero."));
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    /* JADX INFO: renamed from: requireCoordinator-64DMado, reason: not valid java name */
    public static final NodeCoordinator m682requireCoordinator64DMado(DelegatableNode delegatableNode, int i) {
        NodeCoordinator nodeCoordinator = ((Modifier.Node) delegatableNode).node.coordinator;
        return (nodeCoordinator.getTail() == delegatableNode && m670getIncludeSelfInTraversalH91voCI(i)) ? nodeCoordinator.wrapped : nodeCoordinator;
    }

    public static final LayoutNode requireLayoutNode(DelegatableNode delegatableNode) {
        NodeCoordinator nodeCoordinator = ((Modifier.Node) delegatableNode).node.coordinator;
        if (nodeCoordinator != null) {
            return nodeCoordinator.layoutNode;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final Owner requireOwner(DelegatableNode delegatableNode) {
        Owner owner = requireLayoutNode(delegatableNode).owner;
        if (owner != null) {
            return owner;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final void resetRange(int i, int i2, Object[] objArr) {
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static final void resume(DispatchedTask dispatchedTask, Continuation continuation, boolean z) {
        Object objTakeState$kotlinx_coroutines_core = dispatchedTask.takeState$kotlinx_coroutines_core();
        Throwable exceptionalResult$kotlinx_coroutines_core = dispatchedTask.getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        Object failure = exceptionalResult$kotlinx_coroutines_core != null ? new Result.Failure(exceptionalResult$kotlinx_coroutines_core) : dispatchedTask.getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        if (!z) {
            continuation.resumeWith(failure);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Continuation continuation2 = dispatchedContinuation.continuation;
        CoroutineContext context = continuation2.getContext();
        Object objUpdateThreadContext = ActualKt.updateThreadContext(context, dispatchedContinuation.countOrElement);
        UndispatchedCoroutine undispatchedCoroutineUpdateUndispatchedCompletion = objUpdateThreadContext != ActualKt.NO_THREAD_ELEMENTS ? ResultKt.updateUndispatchedCompletion(continuation2, context, objUpdateThreadContext) : null;
        try {
            dispatchedContinuation.continuation.resumeWith(failure);
        } finally {
            if (undispatchedCoroutineUpdateUndispatchedCompletion == null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                ActualKt.restoreThreadContext(context, objUpdateThreadContext);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[PHI: r2 r3 r6
  0x0044: PHI (r2v10 kotlinx.coroutines.EventLoopImplPlatform) = (r2v4 kotlinx.coroutines.EventLoopImplPlatform), (r2v11 kotlinx.coroutines.EventLoopImplPlatform) binds: [B:15:0x0042, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0044: PHI (r3v2 kotlinx.coroutines.scheduling.DefaultScheduler) = (r3v1 kotlinx.coroutines.scheduling.DefaultScheduler), (r3v3 kotlinx.coroutines.scheduling.DefaultScheduler) binds: [B:15:0x0042, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0044: PHI (r6v7 kotlin.coroutines.CoroutineContext) = (r6v1 kotlin.coroutines.CoroutineContext), (r6v10 kotlin.coroutines.CoroutineContext) binds: [B:15:0x0042, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object runBlocking(kotlin.coroutines.CoroutineContext r6, kotlin.jvm.functions.Function2 r7) throws java.lang.Throwable {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            kotlin.UInt$Companion r1 = kotlin.UInt.Companion.$$INSTANCE
            kotlin.coroutines.CoroutineContext$Element r2 = r6.get(r1)
            kotlin.coroutines.ContinuationInterceptor r2 = (kotlin.coroutines.ContinuationInterceptor) r2
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            r4 = 1
            if (r2 != 0) goto L28
            kotlinx.coroutines.EventLoopImplPlatform r2 = kotlinx.coroutines.ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core()
            kotlin.coroutines.CoroutineContext r6 = r6.plus(r2)
            kotlin.coroutines.CoroutineContext r6 = kotlin.ResultKt.foldCopies(r3, r6, r4)
            kotlinx.coroutines.scheduling.DefaultScheduler r3 = kotlinx.coroutines.Dispatchers.Default
            if (r6 == r3) goto L48
            kotlin.coroutines.CoroutineContext$Element r1 = r6.get(r1)
            if (r1 != 0) goto L48
            goto L44
        L28:
            boolean r5 = r2 instanceof kotlinx.coroutines.EventLoopImplPlatform
            if (r5 == 0) goto L2e
            kotlinx.coroutines.EventLoopImplPlatform r2 = (kotlinx.coroutines.EventLoopImplPlatform) r2
        L2e:
            java.lang.ThreadLocal r2 = kotlinx.coroutines.ThreadLocalEventLoop.ref
            java.lang.Object r2 = r2.get()
            kotlinx.coroutines.EventLoopImplPlatform r2 = (kotlinx.coroutines.EventLoopImplPlatform) r2
            kotlin.coroutines.CoroutineContext r6 = kotlin.ResultKt.foldCopies(r3, r6, r4)
            kotlinx.coroutines.scheduling.DefaultScheduler r3 = kotlinx.coroutines.Dispatchers.Default
            if (r6 == r3) goto L48
            kotlin.coroutines.CoroutineContext$Element r1 = r6.get(r1)
            if (r1 != 0) goto L48
        L44:
            kotlin.coroutines.CoroutineContext r6 = r6.plus(r3)
        L48:
            kotlinx.coroutines.BlockingCoroutine r1 = new kotlinx.coroutines.BlockingCoroutine
            r1.<init>(r6, r0, r2)
            r1.start$enumunboxing$(r4, r1, r7)
            r6 = 0
            kotlinx.coroutines.EventLoopImplPlatform r7 = r1.eventLoop
            if (r7 == 0) goto L5a
            int r0 = kotlinx.coroutines.EventLoopImplPlatform.$r8$clinit
            r7.incrementUseCount(r6)
        L5a:
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L97
            if (r7 == 0) goto L67
            long r2 = r7.processNextEvent()     // Catch: java.lang.Throwable -> La0
            goto L6c
        L67:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L6c:
            java.lang.Object r0 = r1.getState$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> La0
            boolean r0 = r0 instanceof kotlinx.coroutines.Incomplete     // Catch: java.lang.Throwable -> La0
            r0 = r0 ^ r4
            if (r0 != 0) goto L79
            java.util.concurrent.locks.LockSupport.parkNanos(r1, r2)     // Catch: java.lang.Throwable -> La0
            goto L5a
        L79:
            if (r7 == 0) goto L80
            int r0 = kotlinx.coroutines.EventLoopImplPlatform.$r8$clinit
            r7.decrementUseCount(r6)
        L80:
            java.lang.Object r6 = r1.getState$kotlinx_coroutines_core()
            java.lang.Object r6 = kotlin.ResultKt.unboxState(r6)
            boolean r7 = r6 instanceof kotlinx.coroutines.CompletedExceptionally
            if (r7 == 0) goto L90
            r7 = r6
            kotlinx.coroutines.CompletedExceptionally r7 = (kotlinx.coroutines.CompletedExceptionally) r7
            goto L91
        L90:
            r7 = 0
        L91:
            if (r7 != 0) goto L94
            return r6
        L94:
            java.lang.Throwable r6 = r7.cause
            throw r6
        L97:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> La0
            r0.<init>()     // Catch: java.lang.Throwable -> La0
            r1.cancelImpl$kotlinx_coroutines_core(r0)     // Catch: java.lang.Throwable -> La0
            throw r0     // Catch: java.lang.Throwable -> La0
        La0:
            r0 = move-exception
            if (r7 == 0) goto La8
            int r1 = kotlinx.coroutines.EventLoopImplPlatform.$r8$clinit
            r7.decrementUseCount(r6)
        La8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rikka.sui.Sui.runBlocking(kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2):java.lang.Object");
    }

    public static void setSurroundingText(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static final MatrixCursor singleLineCursor(Map map) {
        List list = CollectionsKt___CollectionsKt.toList(map.entrySet());
        ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        MatrixCursor matrixCursor = new MatrixCursor((String[]) arrayList.toArray(new String[0]), 1);
        ArrayList arrayList2 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Map.Entry) it2.next()).getValue());
        }
        matrixCursor.addRow(arrayList2);
        return matrixCursor;
    }

    public static final int switchMode(SerialDescriptor serialDescriptor, Json json) {
        SerialKind kind = serialDescriptor.getKind();
        if (kind instanceof PolymorphicKind) {
            return 4;
        }
        if (!UnsignedKt.areEqual(kind, StructureKind.MAP.INSTANCE$2)) {
            if (!UnsignedKt.areEqual(kind, StructureKind.MAP.INSTANCE)) {
                return 1;
            }
            SerialDescriptor serialDescriptorCarrierDescriptor = carrierDescriptor(serialDescriptor.getElementDescriptor(0), json.serializersModule);
            SerialKind kind2 = serialDescriptorCarrierDescriptor.getKind();
            if ((kind2 instanceof PrimitiveKind) || UnsignedKt.areEqual(kind2, SerialKind.ENUM.INSTANCE)) {
                return 3;
            }
            if (!json.configuration.allowStructuredMapKeys) {
                throw InvalidKeyKindException(serialDescriptorCarrierDescriptor);
            }
        }
        return 2;
    }

    public static final void throwCountOverflow() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final void throwIndexOverflow() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static final void throwInvalidFloatingPointDecoded(StringJsonLexer stringJsonLexer, Number number) {
        StringJsonLexer.fail$default(stringJsonLexer, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    /* JADX INFO: renamed from: title-impl, reason: not valid java name */
    public static final String m683titleimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 959389605, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_auto_update_title);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: title-impl$11, reason: not valid java name */
    public static final String m684titleimpl$11(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1370977908, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_network_hosts_title);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final String toCanonicalHost(String str) {
        int i = 0;
        int i2 = -1;
        if (!StringsKt__StringsKt.contains(str, ":", false)) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i3 + 1;
                    char cCharAt = lowerCase.charAt(i3);
                    if (UnsignedKt.compare(cCharAt, 31) > 0 && UnsignedKt.compare(cCharAt, 127) < 0 && StringsKt__StringsKt.indexOf$default((CharSequence) " #%/:?@[\\]", cCharAt, 0, false, 6) == -1) {
                        i3 = i4;
                    }
                    i = 1;
                    break;
                }
                if (i != 0) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressDecodeIpv6 = (str.startsWith("[") && str.endsWith("]")) ? decodeIpv6(1, str.length() - 1, str) : decodeIpv6(0, str.length(), str);
        if (inetAddressDecodeIpv6 == null) {
            return null;
        }
        byte[] address = inetAddressDecodeIpv6.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressDecodeIpv6.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < address.length) {
            int i7 = i5;
            while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                i7 += 2;
            }
            int i8 = i7 - i5;
            if (i8 > i6 && i8 >= 4) {
                i2 = i5;
                i6 = i8;
            }
            i5 = i7 + 2;
        }
        Buffer buffer = new Buffer();
        while (i < address.length) {
            if (i == i2) {
                buffer.m598writeByte(58);
                i += i6;
                if (i == 16) {
                    buffer.m598writeByte(58);
                }
            } else {
                if (i > 0) {
                    buffer.m598writeByte(58);
                }
                byte b = address[i];
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                buffer.writeHexadecimalUnsignedLong(((b & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return buffer.readUtf8();
    }

    public static final String toHexString(byte[] bArr) {
        Logger$warn$1 logger$warn$1 = Logger$warn$1.INSTANCE$21;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (byte b : bArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) logger$warn$1.invoke(Byte.valueOf(b)));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final InsetsValues toInsetsValues(Insets insets) {
        return new InsetsValues(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: weekly-impl, reason: not valid java name */
    public static final String m685weeklyimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1907134442, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_auto_update_weekly);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final Modifier width(Modifier modifier) {
        Modifier modifier2;
        int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(2);
        if (iOrdinal == 0) {
            modifier2 = MinIntrinsicWidthModifier.INSTANCE;
        } else {
            if (iOrdinal != 1) {
                throw new StartupException();
            }
            modifier2 = MaxIntrinsicWidthModifier.INSTANCE;
        }
        return modifier.then(modifier2);
    }

    public static final Object withContext(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) throws Throwable {
        CoroutineContext context = continuation.getContext();
        boolean z = false;
        CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(Boolean.FALSE, CoroutineContext.AnonymousClass1.INSTANCE$11)).booleanValue() ? context.plus(coroutineContext) : ResultKt.foldCopies(context, coroutineContext, false);
        ensureActive(coroutineContextPlus);
        if (coroutineContextPlus == context) {
            ScopeCoroutine scopeCoroutine = new ScopeCoroutine(continuation, coroutineContextPlus);
            return Okio.startUndispatchedOrReturn(scopeCoroutine, scopeCoroutine, function2);
        }
        UInt.Companion companion = UInt.Companion.$$INSTANCE;
        if (UnsignedKt.areEqual(coroutineContextPlus.get(companion), context.get(companion))) {
            UndispatchedCoroutine undispatchedCoroutine = new UndispatchedCoroutine(continuation, coroutineContextPlus);
            CoroutineContext coroutineContext2 = undispatchedCoroutine.context;
            Object objUpdateThreadContext = ActualKt.updateThreadContext(coroutineContext2, null);
            try {
                return Okio.startUndispatchedOrReturn(undispatchedCoroutine, undispatchedCoroutine, function2);
            } finally {
                ActualKt.restoreThreadContext(coroutineContext2, objUpdateThreadContext);
            }
        }
        DispatchedCoroutine dispatchedCoroutine = new DispatchedCoroutine(continuation, coroutineContextPlus);
        try {
            ResultKt.resumeCancellableWith(ResultKt.intercepted(ResultKt.createCoroutineUnintercepted(dispatchedCoroutine, dispatchedCoroutine, function2)), Unit.INSTANCE, null);
            while (true) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = DispatchedCoroutine._decision$FU;
                int i = atomicIntegerFieldUpdater.get(dispatchedCoroutine);
                if (i != 0) {
                    if (i != 2) {
                        throw new IllegalStateException("Already suspended".toString());
                    }
                } else if (atomicIntegerFieldUpdater.compareAndSet(dispatchedCoroutine, 0, 1)) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }
            Object objUnboxState = ResultKt.unboxState(dispatchedCoroutine.getState$kotlinx_coroutines_core());
            if (objUnboxState instanceof CompletedExceptionally) {
                throw ((CompletedExceptionally) objUnboxState).cause;
            }
            return objUnboxState;
        } catch (Throwable th) {
            dispatchedCoroutine.resumeWith(new Result.Failure(th));
            throw th;
        }
    }

    public static final Object yield(ContinuationImpl continuationImpl) {
        Object obj;
        CoroutineContext context = continuationImpl.getContext();
        ensureActive(context);
        Continuation continuationIntercepted = ResultKt.intercepted(continuationImpl);
        DispatchedContinuation dispatchedContinuation = continuationIntercepted instanceof DispatchedContinuation ? (DispatchedContinuation) continuationIntercepted : null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (dispatchedContinuation == null) {
            obj = unit;
        } else {
            CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.dispatcher;
            if (!coroutineDispatcher.isDispatchNeeded()) {
                context = context.plus(new YieldContext());
            }
            dispatchedContinuation._state = unit;
            dispatchedContinuation.resumeMode = 1;
            coroutineDispatcher.dispatchYield(context, dispatchedContinuation);
            obj = coroutineSingletons;
        }
        return obj == coroutineSingletons ? obj : unit;
    }

    /* JADX INFO: renamed from: zero-impl, reason: not valid java name */
    public static final String m686zeroimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1507020772, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_providers_requires_upload_zero);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public abstract boolean casListeners(AbstractResolvableFuture abstractResolvableFuture, AbstractResolvableFuture.Listener listener);

    public abstract boolean casValue(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2);

    public abstract boolean casWaiters(AbstractResolvableFuture abstractResolvableFuture, AbstractResolvableFuture.Waiter waiter, AbstractResolvableFuture.Waiter waiter2);

    public abstract List clean(String str, List list);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeBoolean(boolean z);

    public void encodeBooleanElement(SerialDescriptor serialDescriptor, int i, boolean z) {
        encodeElement(serialDescriptor, i);
        encodeBoolean(z);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeByte(byte b);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeChar(char c);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeDouble(double d);

    public abstract void encodeElement(SerialDescriptor serialDescriptor, int i);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeFloat(float f);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract Encoder encodeInline(SerialDescriptor serialDescriptor);

    public Encoder encodeInlineElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        encodeElement(primitiveArrayDescriptor, i);
        return encodeInline(primitiveArrayDescriptor.getElementDescriptor(i));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeInt(int i);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeLong(long j);

    public void encodeNullableSerializableElement(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        encodeElement(serialDescriptor, i);
        if (!kSerializer.getDescriptor().isNullable() && obj == null) {
            encodeNull();
        } else {
            encodeSerializableValue(kSerializer, obj);
        }
    }

    public void encodeSerializableElement(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        encodeElement(serialDescriptor, i);
        encodeSerializableValue(kSerializer, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeSerializableValue(KSerializer kSerializer, Object obj);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeShort(short s);

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract void encodeString(String str);

    public void encodeStringElement(SerialDescriptor serialDescriptor, int i, String str) {
        encodeElement(serialDescriptor, i);
        encodeString(str);
    }

    public abstract boolean isValid(CharSequence charSequence, int i);

    public abstract void putNext(AbstractResolvableFuture.Waiter waiter, AbstractResolvableFuture.Waiter waiter2);

    public abstract void putThread(AbstractResolvableFuture.Waiter waiter, Thread thread);

    public abstract Optional tryParse(CharSequence charSequence, int i);

    public /* synthetic */ Sui(int i) {
    }

    public static final JsonDecodingException JsonDecodingException(String str, String str2, int i) {
        return JsonDecodingException(str + "\nJSON input: " + ((Object) minify(str2, i)), i);
    }

    public /* synthetic */ Sui(Object obj) {
    }

    public static final Owner requireOwner(LayoutNode layoutNode) {
        Owner owner = layoutNode.owner;
        if (owner != null) {
            return owner;
        }
        throw new IllegalStateException("LayoutNode should be attached to an owner".toString());
    }
}
