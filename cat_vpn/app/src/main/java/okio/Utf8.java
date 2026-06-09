package okio;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SizeF;
import android.view.View;
import android.widget.EdgeEffect;
import androidx.compose.foundation.Api31Impl;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.GlowEdgeEffectCompat;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.AspectRatioModifier;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.HorizontalAlignModifier;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.ComposeRuntimeError;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.Invalidation;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.OpaqueKey;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.SlotWriter$groupSlots$1;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.ComposedModifierKt$materialize$result$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.colorspace.WhitePoint;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.EmojiSupportMatch;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.content.res.FontResourcesParserCompat$Api21Impl;
import androidx.core.os.BundleApi18ImplKt;
import androidx.core.os.BundleApi21ImplKt;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.startup.StartupException;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.R;
import com.github.kr328.clash.Store;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.AppKt$App$2;
import com.github.kr328.clash.app.api.API;
import com.github.kr328.clash.app.api.LocalKt;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.Providers$Provider;
import com.github.kr328.clash.app.api.Proxies$Proxy;
import com.github.kr328.clash.app.api.Proxies$Type;
import com.github.kr328.clash.app.api.client.Http;
import com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1;
import com.github.kr328.clash.app.core.CoreManager;
import com.github.kr328.clash.app.core.ManagerKt;
import com.github.kr328.clash.app.main.overview.ComposableSingletons$ProvidersKt;
import com.github.kr328.clash.app.main.overview.ProvidersKt$ProviderItem$1;
import com.github.kr328.clash.app.main.profiles.ListKt;
import com.github.kr328.clash.app.main.profiles.creator.ComposableSingletons$CreateFieldsKt;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.profiles.editor.BasicKt$BasicPage$1;
import com.github.kr328.clash.app.main.profiles.editor.BasicKt$BasicPage$4;
import com.github.kr328.clash.app.main.profiles.editor.BasicState;
import com.github.kr328.clash.app.main.profiles.editor.ComposableSingletons$BasicKt;
import com.github.kr328.clash.app.main.proxy.ComposableSingletons$HeaderKt;
import com.github.kr328.clash.app.main.proxy.HeaderKt$Header$1$1$1;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$2;
import com.github.kr328.clash.app.main.settings.ComposableSingletons$HelpKt;
import com.github.kr328.clash.app.main.settings.ViewModel;
import com.github.kr328.clash.app.pref.StoreProvider;
import com.github.kr328.clash.app.pref.StoreProviderKt;
import com.github.kr328.clash.app.shell.FilePicker;
import com.github.kr328.clash.app.shell.ShellFile;
import com.github.kr328.clash.app.vm.BaseViewModel;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.app.window.snackbar.SnackbarKt;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.i18n.I18n;
import com.github.kr328.clash.i18n.I18nImpl;
import com.github.kr328.clash.misc.Logger$warn$1;
import java.io.IOException;
import java.io.Serializable;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsafeLazyImpl;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.concurrent.ThreadsKt$thread$thread$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.ContextDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.ObjectSerializer$descriptor$2;
import kotlinx.serialization.internal.SerialDescriptorForNullable;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.CharMappings;
import okhttp3.CertificatePinner;
import okhttp3.CertificatePinner$check$1;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;
import rikka.preference.MultiProcessPreference;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class Utf8 {
    public static final UInt.Companion JsonDeserializationNamesKey;
    public static ImageVector _check;
    public static ImageVector _close;
    public static ImageVector _fileOpen;
    public static ImageVector _insertChart;
    public static ImageVector _systemUpdateAlt;
    public static ImageVector _warning;
    public static final OpaqueKey invocation = new OpaqueKey("provider");
    public static final OpaqueKey provider = new OpaqueKey("provider");
    public static final OpaqueKey compositionLocalMap = new OpaqueKey("compositionLocalMap");
    public static final OpaqueKey providerValues = new OpaqueKey("providerValues");
    public static final OpaqueKey providerMaps = new OpaqueKey("providers");
    public static final OpaqueKey reference = new OpaqueKey("reference");
    public static final WhitePoint C = new WhitePoint(0.31006f, 0.31616f);
    public static final WhitePoint D50 = new WhitePoint(0.34567f, 0.3585f);
    public static final WhitePoint D60 = new WhitePoint(0.32168f, 0.33767f);
    public static final WhitePoint D65 = new WhitePoint(0.31271f, 0.32902f);
    public static final float[] D50Xyz = {0.964212f, 1.0f, 0.825188f};
    public static final byte[] V015_S = {48, 49, 53, 0};
    public static final byte[] V010_P = {48, 49, 48, 0};
    public static final byte[] V009_O_MR1 = {48, 48, 57, 0};
    public static final byte[] V005_O = {48, 48, 53, 0};
    public static final byte[] V001_N = {48, 48, 49, 0};
    public static final byte[] METADATA_V001_N = {48, 48, 49, 0};
    public static final byte[] METADATA_V002 = {48, 48, 50, 0};
    public static final Symbol NULL = new Symbol("NULL", 0);
    public static final Symbol UNINITIALIZED = new Symbol("UNINITIALIZED", 0);
    public static final Symbol STATE_REG = new Symbol("STATE_REG", 0);
    public static final Symbol STATE_COMPLETED = new Symbol("STATE_COMPLETED", 0);
    public static final Symbol STATE_CANCELLED = new Symbol("STATE_CANCELLED", 0);
    public static final Symbol NO_RESULT = new Symbol("NO_RESULT", 0);

    static {
        new Symbol("PARAM_CLAUSE_0", 0);
        JsonDeserializationNamesKey = new UInt.Companion();
    }

    public static final void BasicPage(Function0 function0, Function1 function1, BasicState basicState, AutoUpdateExpr autoUpdateExpr, Profiles.Profile.Attributes attributes, List list, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(2080321103);
        Okio.SubpageLayout(25014, 8, composerImpl, null, ComposableSingletons$BasicKt.f76lambda1, Okio.composableLambda(composerImpl, -1200621534, new BasicKt$BasicPage$1(i, 0, function1)), Okio.composableLambda(composerImpl, -1904484509, new PopupsKt$ErrorPopup$1.AnonymousClass1(function0, i, 6)), Okio.composableLambda(composerImpl, -1042190852, new ListKt.AnonymousClass1(basicState, i, function1, attributes, autoUpdateExpr, list)));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new BasicKt$BasicPage$4(function0, function1, basicState, autoUpdateExpr, attributes, list, i, 0);
    }

    public static final long Constraints(int i, int i2, int i3, int i4) {
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("maxWidth(" + i2 + ") must be >= than minWidth(" + i + ')').toString());
        }
        if (!(i4 >= i3)) {
            throw new IllegalArgumentException(("maxHeight(" + i4 + ") must be >= than minHeight(" + i3 + ')').toString());
        }
        if (i >= 0 && i3 >= 0) {
            return TlsVersion.Companion.m590createConstraintsZbe2FdA$ui_unit_release(i, i2, i3, i4);
        }
        throw new IllegalArgumentException(("minWidth(" + i + ") and minHeight(" + i3 + ") must be >= 0").toString());
    }

    public static /* synthetic */ long Constraints$default(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return Constraints(0, i, 0, i2);
    }

    public static final void CreateFilePicker(ShellFile shellFile, Function1 function1, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1037763427);
        composerImpl.startReplaceableGroup(773894976);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        if (objNextSlot == Alignment.Companion.Empty) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
            composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
            objNextSlot = compositionScopedCoroutineScopeCanceller;
        }
        composerImpl.end(false);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot).coroutineScope;
        composerImpl.end(false);
        composerImpl.startReplaceableGroup(-483455358);
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
        Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
        boolean z = composerImpl.applier instanceof Applier;
        if (!z) {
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
        CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
        _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, anonymousClass1);
        CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
        _UtilKt.m659setimpl(composerImpl, density, anonymousClass12);
        CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
        _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
        CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
        composableLambdaImplMaterializerOf.invoke((Object) _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), (Object) composerImpl, (Object) 0);
        composerImpl.startReplaceableGroup(2058660585);
        FilePicker filePickerRememberFilePicker = Okio.rememberFilePicker(composerImpl);
        Modifier modifierClip = ClipKt.clip(new HorizontalAlignModifier(Alignment.Companion.CenterHorizontally).then(SizeKt.FillWholeMaxWidth).then(new AspectRatioModifier(false)), ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).medium);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = ColorSchemeKt.LocalColorScheme;
        Modifier modifierM169clickableXHw0xAI$default = ActualKt.m169clickableXHw0xAI$default(Okio.m609backgroundbw27NRU$default(modifierClip, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal4)).m125getPrimaryContainer0d7_KjU()), false, null, new CertificatePinner$check$1(coroutineScope, filePickerRememberFilePicker, function1, 11), 7);
        MeasurePolicy measurePolicyM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 733328855, Alignment.Companion.Center, false, composerImpl, -1323940314);
        Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierM169clickableXHw0xAI$default);
        if (!z) {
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
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyM, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585);
        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal4)).m117getOnPrimaryContainer0d7_KjU(), ContentColorKt.LocalContentColor)}, Okio.composableLambda(composerImpl, -1883281761, new ComposedModifierKt$materialize$result$1(11, shellFile)), composerImpl, 56);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 2), composerImpl, 6);
        TextKt.m161TextfLXpl1I(Okio.m624type_local_noteimpl(com.github.kr328.clash.app.text.TextKt.getT(composerImpl), composerImpl), Sui.m679paddingVpY3zN4$default(companion, 10, 0.0f, 2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelMedium, composerImpl, 48, 0, 32764);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(shellFile, function1, i, 18);
    }

    public static final void CreateUrlInput(String str, Function1 function1, Composer composer, int i) {
        int i2;
        Object failure;
        ComposerImpl composerImpl;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(1161354375);
        if ((i & 14) == 0) {
            i2 = (composerImpl2.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl2.changedInstance(function1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && composerImpl2.getSkipping()) {
            composerImpl2.skipToGroupEnd();
            composerImpl = composerImpl2;
        } else {
            composerImpl2.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2);
            composerImpl2.startReplaceableGroup(-1323940314);
            Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
            if (!(composerImpl2.applier instanceof Applier)) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl2.useNode();
            }
            composerImpl2.reusing = false;
            _UtilKt.m659setimpl(composerImpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl2, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl2, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl2), composerImpl2, 2058660585);
            FillModifier fillModifier = SizeKt.FillWholeMaxWidth;
            ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$CreateFieldsKt.f65lambda1;
            try {
                failure = new URL(str);
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            OutlinedTextFieldKt.OutlinedTextField(str, function1, fillModifier, false, false, null, composableLambdaImpl, null, null, null, null, failure instanceof Result.Failure, null, null, null, false, 0, null, null, null, composerImpl2, 1573248 | (i3 & 14) | (i3 & 112), 0, 1046456);
            float f = 10;
            composerImpl = composerImpl2;
            Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
            TextKt.m161TextfLXpl1I(Okio.m625type_remote_noteimpl(com.github.kr328.clash.app.text.TextKt.getT(composerImpl), composerImpl), Sui.m679paddingVpY3zN4$default(companion, f, 0.0f, 2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelMedium, composerImpl, 48, 0, 32764);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(str, function1, i, 19);
    }

    public static final void Header(Function0 function0, Function0 function02, DataViewModel.Group group, boolean z, Composer composer, int i) throws Throwable {
        AnnotatedString annotatedString;
        Throwable th;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(347853648);
        BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
        Modifier modifierClip = ClipKt.clip(Sui.m679paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 2, 1), ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).small);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
        Modifier modifierM677padding3ABfNKs = Sui.m677padding3ABfNKs(Okio.m609backgroundbw27NRU$default(modifierClip, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m125getPrimaryContainer0d7_KjU()), 10);
        Arrangement$Center$1 arrangement$Center$1 = Arrangement.SpaceBetween;
        composerImpl.startReplaceableGroup(693286680);
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$Center$1, vertical, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM677padding3ABfNKs);
        boolean z2 = composerImpl.applier instanceof Applier;
        if (!z2) {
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        String str = (String) group.now$delegate.getValue();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        String str2 = group.name;
        if (str != null) {
            composerImpl.startReplaceableGroup(1986571869);
            I18nImpl t = com.github.kr328.clash.app.text.TextKt.getT(composerImpl);
            FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE$1;
            AnnotatedString annotatedStringAnnotatedString$default = AnnotatedStringKt.AnnotatedString$default(str2, new SpanStyle(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m124getPrimary0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 16382));
            composerImpl.startReplaceableGroup(1505889820);
            Object[] objArr = {t, formatterKt$DefaultFormatter$1, annotatedStringAnnotatedString$default, str};
            composerImpl.startReplaceableGroup(-568225417);
            int i2 = 0;
            boolean zChanged = false;
            for (int i3 = 4; i2 < i3; i3 = 4) {
                zChanged |= composerImpl.changed(objArr[i2]);
                i2++;
            }
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == artificialStackFrames) {
                Resources resources = t.RES;
                objNextSlot = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_proxy_group_header_with_now), new Object[]{annotatedStringAnnotatedString$default, str});
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            composerImpl.end(false);
            th = null;
            annotatedString = (AnnotatedString) objNextSlot;
        } else {
            composerImpl.startReplaceableGroup(1986572121);
            I18nImpl t2 = com.github.kr328.clash.app.text.TextKt.getT(composerImpl);
            composerImpl.startReplaceableGroup(-920932208);
            FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$12 = FormatterKt$DefaultFormatter$1.INSTANCE;
            boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1256992095, 1618982084, t2) | composerImpl.changed(formatterKt$DefaultFormatter$12) | composerImpl.changed(str2);
            Object objNextSlot2 = composerImpl.nextSlot();
            if (zM || objNextSlot2 == artificialStackFrames) {
                Resources resources2 = t2.RES;
                objNextSlot2 = formatterKt$DefaultFormatter$12.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources2, 0), resources2.getString(R.string.i18n_proxy_group_header_without_now), new Object[]{str2});
                composerImpl.updateValue(objNextSlot2);
            }
            composerImpl.end(false);
            composerImpl.end(false);
            composerImpl.end(false);
            annotatedString = new AnnotatedString((String) objNextSlot2, (ArrayList) null, 6);
            th = null;
        }
        composerImpl.end(false);
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        TextKt.m160Text4IGK_g(annotatedString, RowScope.weight$default(rowScopeInstance, companion), ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m117getOnPrimaryContainer0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, null, null, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).titleMedium, composerImpl, 0, 3072, 57336);
        composerImpl.startReplaceableGroup(693286680);
        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density2 = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion);
        if (!z2) {
            _UtilKt.invalidApplier();
            throw th;
        }
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
            composerImpl.createNode(shapesKt$LocalShapes$12);
        } else {
            composerImpl.useNode();
        }
        composerImpl.reusing = false;
        _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density2, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
        _UtilKt.IconButton(function02, null, false, null, null, ComposableSingletons$HeaderKt.f83lambda1, composerImpl, ((i >> 3) & 14) | 196608, 30);
        Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 5), composerImpl, 6);
        _UtilKt.IconButton(function0, null, false, null, null, Okio.composableLambda(composerImpl, -1018049484, new HeaderKt$Header$1$1$1(i, 0, z)), composerImpl, (i & 14) | 196608, 30);
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CheckboxKt.AnonymousClass2(function0, function02, group, z, i, 1);
    }

    public static final void HelpProperties(Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1732830811);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ActualKt.Screen(null, ComposableSingletons$HelpKt.f96lambda4, composerImpl, 48, 1);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 8);
    }

    /* JADX INFO: renamed from: IntRect-VbeCjmY, reason: not valid java name */
    public static final IntRect m626IntRectVbeCjmY(long j, long j2) {
        int i = (int) (j >> 32);
        int iM464getYimpl = IntOffset.m464getYimpl(j);
        int i2 = IntSize.$r8$clinit;
        return new IntRect(i, iM464getYimpl, ((int) (j2 >> 32)) + i, IntSize.m468getHeightimpl(j2) + IntOffset.m464getYimpl(j));
    }

    public static final void ProfileProperties(ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(290727981);
        ActualKt.Screen(null, Okio.composableLambda(composerImpl, -1042047007, new AppKt$AppProperties$1(viewModel, 7)), composerImpl, 48, 1);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$AppProperties$2(viewModel, i, 6);
    }

    public static final void ProvidersManager(Function0 function0, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-780501559);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ResultKt.LargeDialog(function0, ComposableSingletons$ProvidersKt.f53lambda5, composerImpl, (i2 & 14) | 48);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupsKt$ErrorPopup$1.AnonymousClass1(function0, i, 3);
    }

    /* JADX INFO: renamed from: Rect-tz77jQw, reason: not valid java name */
    public static final Rect m627Recttz77jQw(long j, long j2) {
        return new Rect(Offset.m203getXimpl(j), Offset.m204getYimpl(j), Size.m214getWidthimpl(j2) + Offset.m203getXimpl(j), Size.m212getHeightimpl(j2) + Offset.m204getYimpl(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e7 A[LOOP:0: B:123:0x01e5->B:124:0x01e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010f  */
    /* JADX INFO: renamed from: Scrollbar-7zSek6w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m628Scrollbar7zSek6w(final float r22, final kotlin.jvm.functions.Function1 r23, final float r24, androidx.compose.ui.Modifier r25, long r26, long r28, float r30, androidx.compose.ui.graphics.Shape r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.m628Scrollbar7zSek6w(float, kotlin.jvm.functions.Function1, float, androidx.compose.ui.Modifier, long, long, float, androidx.compose.ui.graphics.Shape, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void VisibleEmptyHeader(Composer composer, int i) throws Throwable {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-171395332);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Header(new Function0() { // from class: com.github.kr328.clash.app.main.proxy.HeaderKt$VisibleEmptyHeader$1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new Function0() { // from class: com.github.kr328.clash.app.main.proxy.HeaderKt$VisibleEmptyHeader$2
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new DataViewModel.Group("", Proxies$Type.Selector, EmptyList.INSTANCE), true, composerImpl, 3638);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 6);
    }

    public static final void access$ProviderItem(Function0 function0, boolean z, Providers$Provider providers$Provider, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1668573791);
        float f = 2;
        SurfaceKt.m150SurfaceT9BRK9s(Sui.m679paddingVpY3zN4$default(Modifier.Companion.$$INSTANCE, 0.0f, f, 1), ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).medium, 0L, 0L, f, 0.0f, Okio.composableLambda(composerImpl, 1742380346, new ProvidersKt$ProviderItem$1(providers$Provider, z, function0, i)), composerImpl, 12607494, 108);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ProvidersKt$ProviderItem$1(function0, z, providers$Provider, i);
    }

    public static final boolean access$getHasEmojiCompat(TextStyle textStyle) {
        PlatformParagraphStyle platformParagraphStyle;
        PlatformTextStyle platformTextStyle = textStyle.platformStyle;
        EmojiSupportMatch emojiSupportMatch = (platformTextStyle == null || (platformParagraphStyle = platformTextStyle.paragraphStyle) == null) ? null : new EmojiSupportMatch(platformParagraphStyle.emojiSupportMatch);
        return true ^ (emojiSupportMatch != null && emojiSupportMatch.value == 1);
    }

    public static final void access$removeRange(int i, int i2, ArrayList arrayList) {
        int iFindLocation = findLocation(i, arrayList);
        if (iFindLocation < 0) {
            iFindLocation = -(iFindLocation + 1);
        }
        while (iFindLocation < arrayList.size() && ((Invalidation) arrayList.get(iFindLocation)).location < i2) {
            arrayList.remove(iFindLocation);
        }
    }

    public static final void appendElement(StringBuilder sb, Object obj, Function1 function1) {
        CharSequence charSequenceValueOf;
        if (function1 == null) {
            if (!(obj == null ? true : obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf(obj);
            }
            sb.append(charSequenceValueOf);
        }
        obj = function1.invoke(obj);
        charSequenceValueOf = (CharSequence) obj;
        sb.append(charSequenceValueOf);
    }

    public static Collection asMutableCollection(LinkedHashSet linkedHashSet) {
        if (!(linkedHashSet instanceof KMappedMarker) || (linkedHashSet instanceof KMutableCollection)) {
            return linkedHashSet;
        }
        throwCce(linkedHashSet, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static Map asMutableMap(AbstractMap abstractMap) {
        if (!(abstractMap instanceof KMappedMarker) || (abstractMap instanceof KMutableMap)) {
            return abstractMap;
        }
        throwCce(abstractMap, "kotlin.collections.MutableMap");
        throw null;
    }

    public static void beforeCheckcastToFunctionOfArity(int i, Object obj) {
        if (obj == null || isFunctionOfArity(i, obj)) {
            return;
        }
        throwCce(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static final Http.AnonymousClass3.AnonymousClass2 bindCancellationFun(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        return new Http.AnonymousClass3.AnonymousClass2(function1, obj, coroutineContext, 16);
    }

    public static final Bundle bundleOf(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.first;
            Object obj = pair.second;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                BundleApi18ImplKt.putBinder(bundle, str, (IBinder) obj);
            } else if (obj instanceof android.util.Size) {
                BundleApi21ImplKt.putSize(bundle, str, (android.util.Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                BundleApi21ImplKt.putSizeF(bundle, str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final void callUndeliveredElement(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        StartupException startupExceptionCallUndeliveredElementCatchingException = callUndeliveredElementCatchingException(function1, obj, null);
        if (startupExceptionCallUndeliveredElementCatchingException != null) {
            Sui.handleCoroutineException(coroutineContext, startupExceptionCallUndeliveredElementCatchingException);
        }
    }

    public static final StartupException callUndeliveredElementCatchingException(Function1 function1, Object obj, StartupException startupException) {
        try {
            function1.invoke(obj);
        } catch (Throwable th) {
            if (startupException == null || startupException.getCause() == th) {
                return new StartupException("Exception in undelivered element handler for " + obj, th);
            }
            UnsignedKt.addSuppressed(startupException, th);
        }
        return startupException;
    }

    /* JADX INFO: renamed from: cancel-impl, reason: not valid java name */
    public static final String m629cancelimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1687370891, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_cancel);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final void cancelConsumed(ReceiveChannel receiveChannel, Throwable th) {
        if (th != null) {
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationException == null) {
                cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                cancellationException.initCause(th);
            }
        }
        receiveChannel.cancel(cancellationException);
    }

    public static final boolean changedToUpIgnoreConsumed(PointerInputChange pointerInputChange) {
        return pointerInputChange.previousPressed && !pointerInputChange.pressed;
    }

    public static final byte charToTokenClass(char c) {
        if (c < '~') {
            return CharMappings.CHAR_TO_TOKEN[c];
        }
        return (byte) 0;
    }

    public static final double coerceIn(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static final void collectNodesFrom$lambda$10$collectFromGroup(SlotReader slotReader, ArrayList arrayList, int i) {
        if (slotReader.isNode(i)) {
            arrayList.add(slotReader.node(i));
            return;
        }
        int iGroupSize = i + 1;
        int iGroupSize2 = slotReader.groupSize(i) + i;
        while (iGroupSize < iGroupSize2) {
            collectNodesFrom$lambda$10$collectFromGroup(slotReader, arrayList, iGroupSize);
            iGroupSize += slotReader.groupSize(iGroupSize);
        }
    }

    public static final void composeRuntimeError(String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    /* JADX INFO: renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m630constrain4WqzIAM(long j, long j2) {
        int i = IntSize.$r8$clinit;
        return UnsignedKt.IntSize(coerceIn((int) (j2 >> 32), Constraints.m453getMinWidthimpl(j), Constraints.m451getMaxWidthimpl(j)), coerceIn(IntSize.m468getHeightimpl(j2), Constraints.m452getMinHeightimpl(j), Constraints.m450getMaxHeightimpl(j)));
    }

    /* JADX INFO: renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m631constrainN9IONVI(long j, long j2) {
        return Constraints(coerceIn(Constraints.m453getMinWidthimpl(j2), Constraints.m453getMinWidthimpl(j), Constraints.m451getMaxWidthimpl(j)), coerceIn(Constraints.m451getMaxWidthimpl(j2), Constraints.m453getMinWidthimpl(j), Constraints.m451getMaxWidthimpl(j)), coerceIn(Constraints.m452getMinHeightimpl(j2), Constraints.m452getMinHeightimpl(j), Constraints.m450getMaxHeightimpl(j)), coerceIn(Constraints.m450getMaxHeightimpl(j2), Constraints.m452getMinHeightimpl(j), Constraints.m450getMaxHeightimpl(j)));
    }

    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m632constrainHeightK40F9xA(long j, int i) {
        return coerceIn(i, Constraints.m452getMinHeightimpl(j), Constraints.m450getMaxHeightimpl(j));
    }

    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m633constrainWidthK40F9xA(long j, int i) {
        return coerceIn(i, Constraints.m453getMinWidthimpl(j), Constraints.m451getMaxWidthimpl(j));
    }

    /* JADX INFO: renamed from: content-impl, reason: not valid java name */
    public static final String m634contentimpl(I18nImpl i18nImpl, String str) {
        FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
        Resources resources = i18nImpl.RES;
        return (String) formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_notification_notifications_profile_update_failed_content), new Object[]{str});
    }

    public static final void copyOfRangeToIndexCheck(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static EdgeEffect create(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? Api31Impl.INSTANCE.create(context, null) : new GlowEdgeEffectCompat(context);
    }

    public static final MutableState createViewModel(Function1 function1, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1459850948);
        CoreManager coreManager = (CoreManager) composerImpl.consume(ManagerKt.LocalCoreManager);
        API api = (API) composerImpl.consume(LocalKt.LocalAPI);
        I18nImpl i18nImpl = ((I18n) composerImpl.consume(com.github.kr328.clash.app.text.TextKt.LocalI18n)).IMPL;
        StoreProvider storeProvider = (StoreProvider) composerImpl.consume(StoreProviderKt.LocalStoreProvider);
        SnackbarHostState snackbarHostState = (SnackbarHostState) composerImpl.consume(SnackbarKt.LocalSnackbarHost);
        composerImpl.startReplaceableGroup(-1508110439);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalLifecycleOwner);
        composerImpl.end(false);
        composerImpl.startReplaceableGroup(773894976);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objNextSlot == artificialStackFrames) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
            composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
            objNextSlot = compositionScopedCoroutineScopeCanceller;
        }
        composerImpl.end(false);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot).coroutineScope;
        composerImpl.end(false);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(api);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = UnsignedKt.CoroutineScope(coroutineScope.getCoroutineContext().plus(new JobImpl(Sui.getJob(coroutineScope.getCoroutineContext()))));
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        CoroutineScope coroutineScope2 = (CoroutineScope) objNextSlot2;
        Object[] objArr = {coroutineScope2, coreManager, api, new I18n(i18nImpl), storeProvider, snackbarHostState, lifecycleOwner};
        composerImpl.startReplaceableGroup(-568225417);
        boolean zChanged2 = false;
        for (int i = 0; i < 7; i++) {
            zChanged2 |= composerImpl.changed(objArr[i]);
        }
        Object objNextSlot3 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot3 == artificialStackFrames) {
            objNextSlot3 = (BaseViewModel) function1.invoke(new ViewModelContext(coroutineScope2, coreManager, api, i18nImpl, storeProvider, snackbarHostState, lifecycleOwner));
            composerImpl.updateValue(objNextSlot3);
        }
        composerImpl.end(false);
        BaseViewModel baseViewModel = (BaseViewModel) objNextSlot3;
        UnsignedKt.DisposableEffect(coroutineScope2, new MainActivity.AnonymousClass2.AnonymousClass1(baseViewModel, 16, coroutineScope2), composerImpl);
        MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(baseViewModel, composerImpl);
        composerImpl.end(false);
        return mutableStateRememberUpdatedState;
    }

    /* JADX INFO: renamed from: dns_hijack-impl, reason: not valid java name */
    public static final String m635dns_hijackimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1185419155, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_overview_listeners_fields_dns_hijack);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final int findLocation(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iCompare = UnsignedKt.compare(((Invalidation) list.get(i3)).location, i);
            if (iCompare < 0) {
                i2 = i3 + 1;
            } else {
                if (iCompare <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final void findOneLayerOfSemanticsWrappers(LayoutNode layoutNode, List list) {
        MutableVector zSortedChildren = layoutNode.getZSortedChildren();
        int i = zSortedChildren.size;
        if (i > 0) {
            Object[] objArr = zSortedChildren.content;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                SemanticsModifierNode outerSemantics = getOuterSemantics(layoutNode2);
                if (outerSemantics != null) {
                    list.add(outerSemantics);
                } else {
                    findOneLayerOfSemanticsWrappers(layoutNode2, list);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public static final KSerializer findPolymorphicSerializer(AbstractPolymorphicSerializer abstractPolymorphicSerializer, Encoder encoder, Object obj) {
        KSerializer kSerializerFindPolymorphicSerializerOrNull = abstractPolymorphicSerializer.findPolymorphicSerializerOrNull(encoder, obj);
        if (kSerializerFindPolymorphicSerializerOrNull != null) {
            return kSerializerFindPolymorphicSerializerOrNull;
        }
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(obj.getClass());
        KClass baseClass = abstractPolymorphicSerializer.getBaseClass();
        String simpleName = orCreateKotlinClass.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(orCreateKotlinClass);
        }
        throwSubtypeNotRegistered(simpleName, baseClass);
        throw null;
    }

    public static final String formatDuration(long j) {
        StringBuilder sb;
        long j2;
        long j3;
        long j4;
        if (j > -999500000) {
            if (j > -999500) {
                if (j <= 0) {
                    sb = new StringBuilder();
                    j4 = j - ((long) 500);
                } else if (j < 999500) {
                    sb = new StringBuilder();
                    j4 = j + ((long) 500);
                } else if (j < 999500000) {
                    sb = new StringBuilder();
                    j3 = j + ((long) 500000);
                } else {
                    sb = new StringBuilder();
                    j2 = j + ((long) 500000000);
                }
                sb.append(j4 / ((long) 1000));
                sb.append(" µs");
                return String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
            }
            sb = new StringBuilder();
            j3 = j - ((long) 500000);
            sb.append(j3 / ((long) 1000000));
            sb.append(" ms");
            return String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
        }
        sb = new StringBuilder();
        j2 = j - ((long) 500000000);
        sb.append(j2 / ((long) 1000000000));
        sb.append(" s ");
        return String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
    }

    public static final SavedStateRegistryOwner get(View view) {
        return (SavedStateRegistryOwner) SequencesKt.firstOrNull(new FilteringSequence(new GeneratorSequence(SequencesKt___SequencesJvmKt.generateSequence(view, VpnService$createTun$1$1.INSTANCE$5), VpnService$createTun$1$1.INSTANCE$6), false, Logger$warn$1.INSTANCE$27));
    }

    public static final KClass getCapturedKClass(SerialDescriptor serialDescriptor) {
        if (serialDescriptor instanceof ContextDescriptor) {
            return ((ContextDescriptor) serialDescriptor).kClass;
        }
        if (serialDescriptor instanceof SerialDescriptorForNullable) {
            return getCapturedKClass(((SerialDescriptorForNullable) serialDescriptor).original);
        }
        return null;
    }

    public static final ImageVector getCheck() {
        ImageVector imageVector = _check;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Check", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PathNode.MoveTo(9.0f, 16.17f));
        arrayList.add(new PathNode.LineTo(4.83f, 12.0f));
        arrayList.add(new PathNode.RelativeLineTo(-1.42f, 1.41f));
        arrayList.add(new PathNode.LineTo(9.0f, 19.0f));
        arrayList.add(new PathNode.LineTo(21.0f, 7.0f));
        arrayList.add(new PathNode.RelativeLineTo(-1.41f, -1.41f));
        arrayList.add(new PathNode.LineTo(9.0f, 16.17f));
        arrayList.add(PathNode.Close.INSTANCE);
        ImageVector.Builder.m323addPathoIyEayM$default(builder, arrayList, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _check = imageVectorBuild;
        return imageVectorBuild;
    }

    public static float getDistanceCompat(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.INSTANCE.getDistance(edgeEffect);
        }
        return 0.0f;
    }

    public static Set getExclusions() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static final ImageVector getFileOpen() {
        ImageVector imageVector = _fileOpen;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.FileOpen", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(15.0f, 22.0f);
        builder2.horizontalLineTo(6.0f);
        builder2.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        builder2.verticalLineTo(4.0f);
        builder2.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        builder2.horizontalLineToRelative(8.0f);
        builder2.lineToRelative(6.0f, 6.0f);
        builder2.verticalLineToRelative(6.0f);
        builder2.horizontalLineToRelative(-2.0f);
        builder2.verticalLineTo(9.0f);
        builder2.horizontalLineToRelative(-5.0f);
        builder2.verticalLineTo(4.0f);
        builder2.horizontalLineTo(6.0f);
        builder2.verticalLineToRelative(16.0f);
        builder2.horizontalLineToRelative(9.0f);
        builder2.verticalLineTo(22.0f);
        builder2.close();
        builder2.moveTo(19.0f, 21.66f);
        builder2.lineToRelative(0.0f, -2.24f);
        builder2.lineToRelative(2.95f, 2.95f);
        builder2.lineToRelative(1.41f, -1.41f);
        builder2.lineTo(20.41f, 18.0f);
        builder2.horizontalLineToRelative(2.24f);
        builder2.verticalLineToRelative(-2.0f);
        builder2.horizontalLineTo(17.0f);
        builder2.verticalLineToRelative(5.66f);
        builder2.horizontalLineTo(19.0f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _fileOpen = imageVectorBuild;
        return imageVectorBuild;
    }

    public static final int getJsonNameIndex(String str, SerialDescriptor serialDescriptor, Json json) {
        namingStrategy(serialDescriptor, json);
        int elementIndex = serialDescriptor.getElementIndex(str);
        if (elementIndex != -3 || !json.configuration.useAlternativeNames) {
            return elementIndex;
        }
        UInt.Companion companion = JsonDeserializationNamesKey;
        ObjectSerializer$descriptor$2 objectSerializer$descriptor$2 = new ObjectSerializer$descriptor$2(serialDescriptor, 1, json);
        AbstractMap abstractMap = json._schemaCache.map;
        Map map = (Map) abstractMap.get(serialDescriptor);
        Object obj = map != null ? map.get(companion) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = objectSerializer$descriptor$2.invoke();
            Object concurrentHashMap = abstractMap.get(serialDescriptor);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap(2);
                abstractMap.put(serialDescriptor, concurrentHashMap);
            }
            ((Map) concurrentHashMap).put(companion, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int getJsonNameIndexOrThrow(SerialDescriptor serialDescriptor, Json json, String str, String str2) {
        int jsonNameIndex = getJsonNameIndex(str, serialDescriptor, json);
        if (jsonNameIndex != -3) {
            return jsonNameIndex;
        }
        throw new SerializationException(serialDescriptor.getSerialName() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final SemanticsModifierNode getOuterMergingSemantics(LayoutNode layoutNode) {
        Modifier.Node node = layoutNode.nodes.head;
        int i = node.aggregateChildKindSet & 8;
        ?? r1 = node;
        if (i != 0) {
            while (r1 != 0) {
                if ((r1.kindSet & 8) == 0 || !(r1 instanceof SemanticsModifierNode) || !((SemanticsModifierNode) r1).getSemanticsConfiguration().isMergingSemanticsOfDescendants) {
                    if ((r1.aggregateChildKindSet & 8) == 0) {
                        break;
                    }
                    r1 = r1.child;
                } else {
                    break;
                }
            }
            r1 = 0;
        } else {
            r1 = 0;
        }
        return (SemanticsModifierNode) r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final SemanticsModifierNode getOuterSemantics(LayoutNode layoutNode) {
        Modifier.Node node = layoutNode.nodes.head;
        int i = node.aggregateChildKindSet & 8;
        ?? r1 = node;
        if (i != 0) {
            while (r1 != 0) {
                if ((r1.kindSet & 8) != 0 && (r1 instanceof SemanticsModifierNode)) {
                    break;
                }
                if ((r1.aggregateChildKindSet & 8) == 0) {
                    break;
                }
                r1 = r1.child;
            }
            r1 = 0;
        } else {
            r1 = 0;
        }
        return (SemanticsModifierNode) r1;
    }

    public static final Store getStore(Context context) {
        AtomicBoolean atomicBoolean = com.github.kr328.clash.StoreProvider.isLocalAtomic;
        if (com.github.kr328.clash.StoreProvider.isLocalAtomic.get()) {
            return new Store(context.getSharedPreferences("store", 0));
        }
        return new Store(new MultiProcessPreference(context, context.getPackageName() + ".store"));
    }

    public static final ImageVector getSystemUpdateAlt() {
        ImageVector imageVector = _systemUpdateAlt;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.SystemUpdateAlt", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(12.0f, 16.0f);
        builder2.lineToRelative(4.0f, -4.0f);
        builder2.horizontalLineToRelative(-3.0f);
        builder2.lineTo(13.0f, 3.0f);
        builder2.horizontalLineToRelative(-2.0f);
        builder2.verticalLineToRelative(9.0f);
        builder2.lineTo(8.0f, 12.0f);
        builder2.lineToRelative(4.0f, 4.0f);
        builder2.close();
        builder2.moveTo(21.0f, 3.0f);
        builder2.horizontalLineToRelative(-6.0f);
        builder2.verticalLineToRelative(1.99f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.verticalLineToRelative(14.03f);
        builder2.lineTo(3.0f, 19.02f);
        builder2.lineTo(3.0f, 4.99f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.lineTo(9.0f, 3.0f);
        builder2.lineTo(3.0f, 3.0f);
        builder2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        builder2.verticalLineToRelative(14.0f);
        builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        builder2.horizontalLineToRelative(18.0f);
        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        builder2.lineTo(23.0f, 5.0f);
        builder2.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        builder2.close();
        builder2.moveTo(12.0f, 16.0f);
        builder2.lineToRelative(4.0f, -4.0f);
        builder2.horizontalLineToRelative(-3.0f);
        builder2.lineTo(13.0f, 3.0f);
        builder2.horizontalLineToRelative(-2.0f);
        builder2.verticalLineToRelative(9.0f);
        builder2.lineTo(8.0f, 12.0f);
        builder2.lineToRelative(4.0f, 4.0f);
        builder2.close();
        builder2.moveTo(21.0f, 3.0f);
        builder2.horizontalLineToRelative(-6.0f);
        builder2.verticalLineToRelative(1.99f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.verticalLineToRelative(14.03f);
        builder2.lineTo(3.0f, 19.02f);
        builder2.lineTo(3.0f, 4.99f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.lineTo(9.0f, 3.0f);
        builder2.lineTo(3.0f, 3.0f);
        builder2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        builder2.verticalLineToRelative(14.0f);
        builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        builder2.horizontalLineToRelative(18.0f);
        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        builder2.lineTo(23.0f, 5.0f);
        builder2.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _systemUpdateAlt = imageVectorBuild;
        return imageVectorBuild;
    }

    public static boolean isFunctionOfArity(int i, Object obj) {
        int arity;
        if (!(obj instanceof Function)) {
            return false;
        }
        if (obj instanceof FunctionBase) {
            arity = ((FunctionBase) obj).getArity();
        } else if (obj instanceof Function0) {
            arity = 0;
        } else if (obj instanceof Function1) {
            arity = 1;
        } else if (obj instanceof Function2) {
            arity = 2;
        } else if (obj instanceof Function3) {
            arity = 3;
        } else if (obj instanceof Function4) {
            arity = 4;
        } else if (obj instanceof Function5) {
            arity = 5;
        } else if (obj instanceof Function6) {
            arity = 6;
        } else {
            boolean z = obj instanceof ComposableLambda;
            arity = z ? 7 : z ? 8 : z ? 9 : z ? 10 : z ? 11 : z ? 13 : z ? 14 : z ? 15 : z ? 16 : z ? 17 : z ? 18 : z ? 19 : z ? 20 : z ? 21 : -1;
        }
        return arity == i;
    }

    /* JADX INFO: renamed from: isOutOfBounds-O0kMr_c, reason: not valid java name */
    public static final boolean m636isOutOfBoundsO0kMr_c(PointerInputChange pointerInputChange, long j) {
        long j2 = pointerInputChange.position;
        float fM203getXimpl = Offset.m203getXimpl(j2);
        float fM204getYimpl = Offset.m204getYimpl(j2);
        return fM203getXimpl < 0.0f || fM203getXimpl > ((float) ((int) (j >> 32))) || fM204getYimpl < 0.0f || fM204getYimpl > ((float) IntSize.m468getHeightimpl(j));
    }

    /* JADX INFO: renamed from: isOutOfBounds-jwHxaWs, reason: not valid java name */
    public static final boolean m637isOutOfBoundsjwHxaWs(PointerInputChange pointerInputChange, long j, long j2) {
        if (!(pointerInputChange.type == 1)) {
            return m636isOutOfBoundsO0kMr_c(pointerInputChange, j);
        }
        long j3 = pointerInputChange.position;
        float fM203getXimpl = Offset.m203getXimpl(j3);
        float fM204getYimpl = Offset.m204getYimpl(j3);
        float f = -Size.m214getWidthimpl(j2);
        int i = IntSize.$r8$clinit;
        return fM203getXimpl < f || fM203getXimpl > Size.m214getWidthimpl(j2) + ((float) ((int) (j >> 32))) || fM204getYimpl < (-Size.m212getHeightimpl(j2)) || fM204getYimpl > Size.m212getHeightimpl(j2) + ((float) IntSize.m468getHeightimpl(j));
    }

    /* JADX INFO: renamed from: isSatisfiedBy-4WqzIAM, reason: not valid java name */
    public static final boolean m638isSatisfiedBy4WqzIAM(long j, long j2) {
        int iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(j);
        int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
        int i = IntSize.$r8$clinit;
        int i2 = (int) (j2 >> 32);
        if (iM453getMinWidthimpl <= i2 && i2 <= iM451getMaxWidthimpl) {
            int iM452getMinHeightimpl = Constraints.m452getMinHeightimpl(j);
            int iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
            int iM468getHeightimpl = IntSize.m468getHeightimpl(j2);
            if (iM452getMinHeightimpl <= iM468getHeightimpl && iM468getHeightimpl <= iM450getMaxHeightimpl) {
                return true;
            }
        }
        return false;
    }

    public static final Lazy lazy(int i, Function0 function0) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            return new SynchronizedLazyImpl(function0);
        }
        if (i2 == 1) {
            return new SafePublicationLazyImpl(function0);
        }
        if (i2 == 2) {
            return new UnsafeLazyImpl(function0);
        }
        throw new StartupException();
    }

    public static final float lerp(float f, float f2, float f3) {
        return (f3 * f2) + ((1 - f3) * f);
    }

    /* JADX INFO: renamed from: listen_at-impl, reason: not valid java name */
    public static final String m639listen_atimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1424677382, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_overview_listeners_fields_listen_at);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static CoroutineContext minusKey(CoroutineContext.Element element, CoroutineContext.Key key) {
        return UnsignedKt.areEqual(element.getKey(), key) ? EmptyCoroutineContext.INSTANCE : element;
    }

    public static final void namingStrategy(SerialDescriptor serialDescriptor, Json json) {
        if (UnsignedKt.areEqual(serialDescriptor.getKind(), StructureKind.MAP.INSTANCE$1)) {
            json.configuration.getClass();
        }
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m640offsetNN6EwU(int i, int i2, long j) {
        int iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(j) + i;
        if (iM453getMinWidthimpl < 0) {
            iM453getMinWidthimpl = 0;
        }
        int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
        if (iM451getMaxWidthimpl != Integer.MAX_VALUE && (iM451getMaxWidthimpl = iM451getMaxWidthimpl + i) < 0) {
            iM451getMaxWidthimpl = 0;
        }
        int iM452getMinHeightimpl = Constraints.m452getMinHeightimpl(j) + i2;
        if (iM452getMinHeightimpl < 0) {
            iM452getMinHeightimpl = 0;
        }
        int iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
        return Constraints(iM453getMinWidthimpl, iM451getMaxWidthimpl, iM452getMinHeightimpl, (iM450getMaxHeightimpl == Integer.MAX_VALUE || (iM450getMaxHeightimpl = iM450getMaxHeightimpl + i2) >= 0) ? iM450getMaxHeightimpl : 0);
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ long m641offsetNN6EwU$default(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m640offsetNN6EwU(i, i2, j);
    }

    public static void onPullDistanceCompat(EdgeEffect edgeEffect, float f) {
        if (Build.VERSION.SDK_INT >= 31) {
            Api31Impl.INSTANCE.onPullDistance(edgeEffect, f, 0.0f);
        } else {
            edgeEffect.onPull(f, 0.0f);
        }
    }

    public static final long positionChangeInternal(PointerInputChange pointerInputChange, boolean z) {
        long jM205minusMKHz9U = Offset.m205minusMKHz9U(pointerInputChange.position, pointerInputChange.previousPosition);
        if (z || !pointerInputChange.isConsumed()) {
            return jM205minusMKHz9U;
        }
        int i = Offset.$r8$clinit;
        return Offset.Zero;
    }

    public static MetadataList read(MappedByteBuffer mappedByteBuffer) throws IOException {
        Object obj;
        long unsignedInt;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        ConnectionPool connectionPool = new ConnectionPool(byteBufferDuplicate);
        connectionPool.skip(4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            throw new IOException("Cannot read metadata.");
        }
        connectionPool.skip(6);
        int i2 = 0;
        while (true) {
            obj = connectionPool.delegate;
            if (i2 >= i) {
                unsignedInt = -1;
                break;
            }
            int i3 = ((ByteBuffer) obj).getInt();
            connectionPool.skip(4);
            unsignedInt = connectionPool.readUnsignedInt();
            connectionPool.skip(4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (unsignedInt != -1) {
            connectionPool.skip((int) (unsignedInt - ((long) byteBufferDuplicate.position())));
            connectionPool.skip(12);
            long unsignedInt2 = connectionPool.readUnsignedInt();
            for (int i4 = 0; i4 < unsignedInt2; i4++) {
                int i5 = ((ByteBuffer) obj).getInt();
                long unsignedInt3 = connectionPool.readUnsignedInt();
                connectionPool.readUnsignedInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (unsignedInt3 + unsignedInt));
                    MetadataList metadataList = new MetadataList();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    metadataList.__reset(byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position()), byteBufferDuplicate);
                    return metadataList;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static List readCerts(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (FontResourcesParserCompat$Api21Impl.getType(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final Object recoverResult(Object obj) {
        return obj instanceof CompletedExceptionally ? new Result.Failure(((CompletedExceptionally) obj).cause) : obj;
    }

    public static final void removeCurrentGroup(SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
        RecomposeScopeImpl recomposeScopeImpl;
        CompositionImpl compositionImpl;
        int iDataIndex = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(slotWriter.currentGroup));
        int[] iArr = slotWriter.groups;
        int i = slotWriter.currentGroup;
        SlotWriter$groupSlots$1 slotWriter$groupSlots$1 = new SlotWriter$groupSlots$1(iDataIndex, slotWriter.dataIndex(iArr, slotWriter.groupIndexToAddress(slotWriter.groupSize(i) + i)), slotWriter);
        while (slotWriter$groupSlots$1.hasNext()) {
            Object next = slotWriter$groupSlots$1.next();
            if (next instanceof ComposeNodeLifecycleCallback) {
                ComposeNodeLifecycleCallback composeNodeLifecycleCallback = (ComposeNodeLifecycleCallback) next;
                ArrayList arrayList = rememberEventDispatcher.releasing;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    rememberEventDispatcher.releasing = arrayList;
                }
                arrayList.add(composeNodeLifecycleCallback);
            }
            if (next instanceof RememberObserver) {
                rememberEventDispatcher.forgetting((RememberObserver) next);
            }
            if ((next instanceof RecomposeScopeImpl) && (compositionImpl = (recomposeScopeImpl = (RecomposeScopeImpl) next).composition) != null) {
                compositionImpl.pendingInvalidScopes = true;
                recomposeScopeImpl.composition = null;
                recomposeScopeImpl.trackedInstances = null;
                recomposeScopeImpl.trackedDependencies = null;
            }
        }
        slotWriter.removeGroup();
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Function2 function2, Continuation continuation) {
        Object objCoroutineScope;
        Lifecycle.State state = Lifecycle.State.STARTED;
        LifecycleRegistry lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state2 = lifecycle.state;
        Lifecycle.State state3 = Lifecycle.State.DESTROYED;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (state2 == state3 || (objCoroutineScope = UnsignedKt.coroutineScope(new RepeatOnLifecycleKt$repeatOnLifecycle$3(lifecycle, state, function2, null), continuation)) != coroutineSingletons) {
            objCoroutineScope = unit;
        }
        return objCoroutineScope == coroutineSingletons ? objCoroutineScope : unit;
    }

    public static final void runtimeCheck(boolean z) {
        if (z) {
            return;
        }
        composeRuntimeError("Check failed".toString());
        throw null;
    }

    public static final Set setOf(Object... objArr) {
        int length;
        int length2 = objArr.length;
        EmptySet emptySet = EmptySet.INSTANCE;
        if (length2 <= 0 || (length = objArr.length) == 0) {
            return emptySet;
        }
        if (length == 1) {
            return Collections.singleton(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(UnsignedKt.mapCapacity(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static final IntProgression step(IntRange intRange, int i) {
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (z) {
            if (intRange.step <= 0) {
                i = -i;
            }
            return new IntProgression(intRange.first, intRange.last, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Thread, kotlin.concurrent.ThreadsKt$thread$thread$1] */
    public static ThreadsKt$thread$thread$1 thread$default(final Function0 function0) {
        ?? r0 = new Thread() { // from class: kotlin.concurrent.ThreadsKt$thread$thread$1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        };
        r0.setDaemon(true);
        r0.start();
        return r0;
    }

    public static void throwCce(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        UnsignedKt.sanitizeStackTrace(Utf8.class.getName(), classCastException);
        throw classCastException;
    }

    public static final void throwSubtypeNotRegistered(String str, KClass kClass) {
        String strM;
        StringBuilder sb = new StringBuilder("in the scope of '");
        ClassReference classReference = (ClassReference) kClass;
        sb.append(classReference.getSimpleName());
        sb.append('\'');
        String string = sb.toString();
        if (str == null) {
            strM = "Class discriminator was missing and no default polymorphic serializers were registered " + string;
        } else {
            StringBuilder sb2 = new StringBuilder("Class '");
            sb2.append(str);
            sb2.append("' is not registered for polymorphic serialization ");
            sb2.append(string);
            sb2.append(".\nTo be registered automatically, class '");
            sb2.append(str);
            sb2.append("' has to be '@Serializable', and the base class '");
            sb2.append(classReference.getSimpleName());
            sb2.append("' has to be sealed and '@Serializable'.\nAlternatively, register the serializer for '");
            strM = _BOUNDARY$$ExternalSyntheticOutline0.m(sb2, str, "' explicitly in a corresponding SerializersModule.");
        }
        throw new SerializationException(strM);
    }

    /* JADX INFO: renamed from: title-impl, reason: not valid java name */
    public static final String m642titleimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1809527253, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_providers_title);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final DataViewModel.Group toGroup(Proxies$Proxy proxies$Proxy, Map map) {
        Iterable iterable = proxies$Proxy.providers;
        if (iterable == null) {
            iterable = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            DataViewModel.Provider provider2 = (DataViewModel.Provider) map.get((String) it.next());
            if (provider2 != null) {
                arrayList.add(provider2);
            }
        }
        DataViewModel.Group group = new DataViewModel.Group(proxies$Proxy.name, proxies$Proxy.type, arrayList);
        group.now$delegate.setValue(proxies$Proxy.now);
        return group;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.github.kr328.clash.app.main.proxy.vm.DataViewModel.Proxy toProxy(com.github.kr328.clash.app.api.Proxies$Proxy r4, com.github.kr328.clash.app.main.proxy.vm.DataViewModel.Provider r5) {
        /*
            java.util.List r0 = r4.history
            java.lang.Object r0 = kotlin.collections.CollectionsKt___CollectionsKt.lastOrNull(r0)
            com.github.kr328.clash.app.api.Proxies$Proxy$Delay r0 = (com.github.kr328.clash.app.api.Proxies$Proxy.Delay) r0
            if (r0 == 0) goto L2a
            com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Proxy$Delay r1 = new com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Proxy$Delay
            int r2 = r0.delay
            int r0 = r0.meanDelay
            r1.<init>(r2, r0)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.compare(r2, r3)
            if (r2 > 0) goto L26
            r0 = r0 ^ r3
            int r0 = java.lang.Integer.compare(r0, r3)
            if (r0 <= 0) goto L24
            goto L26
        L24:
            r0 = 0
            goto L27
        L26:
            r0 = 1
        L27:
            if (r0 == 0) goto L2a
            goto L2b
        L2a:
            r1 = 0
        L2b:
            com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Proxy r0 = new com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Proxy
            java.lang.String r2 = r4.name
            com.github.kr328.clash.app.api.Proxies$Type r4 = r4.type
            r0.<init>(r2, r4, r1, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.toProxy(com.github.kr328.clash.app.api.Proxies$Proxy, com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Provider):com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Proxy");
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m643toStringimpl(int i) {
        if (i == 0) {
            return "None";
        }
        if (i == 1) {
            return "Characters";
        }
        if (i == 2) {
            return "Words";
        }
        return i == 3 ? "Sentences" : "Invalid";
    }

    public static final String trimIndent(String str) {
        int length;
        Comparable comparable;
        List listLines = StringsKt__StringsKt.lines(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLines) {
            if (!StringsKt__StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!UnsignedKt.isWhitespace(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int size = (listLines.size() * 0) + str.length();
        Logger$warn$1 logger$warn$1 = Logger$warn$1.INSTANCE$28;
        int lastIndex = Sui.getLastIndex(listLines);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listLines) {
            int i = length + 1;
            if (length < 0) {
                Sui.throwIndexOverflow();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == lastIndex) && StringsKt__StringsKt.isBlank(str3)) {
                str3 = null;
            } else {
                String str4 = (String) logger$warn$1.invoke((Object) StringsKt___StringsKt.drop(str3, iIntValue));
                if (str4 != null) {
                    str3 = str4;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            length = i;
        }
        StringBuilder sb = new StringBuilder(size);
        CollectionsKt___CollectionsKt.joinTo(arrayList3, sb, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        return sb.toString();
    }

    public static String trimMargin$default(String str) {
        if (!(!StringsKt__StringsKt.isBlank("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listLines = StringsKt__StringsKt.lines(str);
        int size = (listLines.size() * 0) + str.length();
        Logger$warn$1 logger$warn$1 = Logger$warn$1.INSTANCE$28;
        int lastIndex = Sui.getLastIndex(listLines);
        ArrayList arrayList = new ArrayList();
        Iterator it = listLines.iterator();
        int i = 0;
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(size);
                CollectionsKt___CollectionsKt.joinTo(arrayList, sb, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
                return sb.toString();
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                Sui.throwIndexOverflow();
                throw null;
            }
            String str2 = (String) next;
            if ((i != 0 && i != lastIndex) || !StringsKt__StringsKt.isBlank(str2)) {
                int length = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    if (!UnsignedKt.isWhitespace(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && StringsKt__StringsKt.startsWith(str2, "|", i3, false)) {
                    strSubstring = str2.substring("|".length() + i3);
                }
                if (strSubstring == null || (strSubstring = (String) logger$warn$1.invoke((Object) strSubstring)) == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i = i2;
        }
    }

    public static final void trySendBlocking(SendChannel sendChannel, Object obj) {
        Object objMo581trySendJP2dKIU = sendChannel.mo581trySendJP2dKIU(obj);
        if (!(objMo581trySendJP2dKIU instanceof ChannelResult.Failed)) {
        } else {
            Object obj2 = ((ChannelResult) Sui.runBlocking(EmptyCoroutineContext.INSTANCE, new ChannelsKt__ChannelsKt$trySendBlocking$2(sendChannel, obj, null))).holder;
        }
    }

    public static final IntRange until(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new IntRange(i, i2 - 1);
        }
        IntRange intRange = IntRange.EMPTY;
        return IntRange.EMPTY;
    }

    public static final float coerceIn(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004b A[EDGE_INSN: B:36:0x004b->B:20:0x004b BREAK  A[LOOP:0: B:7:0x002a->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[LOOP:0: B:7:0x002a->B:40:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.emoji2.text.FontRequestEmojiCompatConfig m644create(android.content.Context r8) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Lc
            androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API28 r0 = new androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API28
            r0.<init>()
            goto L11
        Lc:
            androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API19 r0 = new androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper_API19
            r0.<init>()
        L11:
            android.content.pm.PackageManager r1 = r8.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            kotlin.ResultKt.checkNotNull(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L2a:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L46
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L46
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L46
            goto L47
        L46:
            r7 = r3
        L47:
            if (r7 == 0) goto L2a
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 != 0) goto L4e
            goto L7c
        L4e:
            java.lang.String r2 = r4.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r4 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            android.content.pm.Signature[] r0 = r0.getSigningSignatures(r1, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            int r6 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
        L5c:
            if (r3 >= r6) goto L6a
            r7 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            byte[] r7 = r7.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            r1.add(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            int r3 = r3 + 1
            goto L5c
        L6a:
            java.util.List r0 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            androidx.core.provider.FontRequest r1 = new androidx.core.provider.FontRequest     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r3 = "emojicompat-emoji-font"
            r1.<init>(r2, r4, r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            goto L7d
        L76:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
        L7c:
            r1 = r5
        L7d:
            if (r1 != 0) goto L80
            goto L85
        L80:
            androidx.emoji2.text.FontRequestEmojiCompatConfig r5 = new androidx.emoji2.text.FontRequestEmojiCompatConfig
            r5.<init>(r8, r1)
        L85:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.m644create(android.content.Context):androidx.emoji2.text.FontRequestEmojiCompatConfig");
    }

    public static final int coerceIn(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final long coerceIn(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static final Comparable coerceIn(Comparable comparable, ClosedFloatRange closedFloatRange) {
        if (!(closedFloatRange._start > closedFloatRange._endInclusive)) {
            return (!ClosedFloatRange.lessThanOrEquals(comparable, closedFloatRange.getStart()) || ClosedFloatRange.lessThanOrEquals(closedFloatRange.getStart(), comparable)) ? (!ClosedFloatRange.lessThanOrEquals(closedFloatRange.getEndInclusive(), comparable) || ClosedFloatRange.lessThanOrEquals(comparable, closedFloatRange.getEndInclusive())) ? comparable : closedFloatRange.getEndInclusive() : closedFloatRange.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + closedFloatRange + '.');
    }

    public static CoroutineContext.Element get(CoroutineContext.Element element, CoroutineContext.Key key) {
        if (UnsignedKt.areEqual(element.getKey(), key)) {
            return element;
        }
        return null;
    }
}
