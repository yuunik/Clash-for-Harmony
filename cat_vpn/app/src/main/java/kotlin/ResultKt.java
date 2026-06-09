package kotlin;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.text.Layout;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorizedFloatAnimationSpec;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.ImageKt$Image$2;
import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxChildData;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.relocation.AndroidBringIntoViewParent;
import androidx.compose.foundation.text.selection.HandlePositionProvider;
import androidx.compose.foundation.text.selection.HandleReferencePoint;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt$SimpleLayout$1;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material3.ButtonKt$Button$2;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationRailKt$NavigationRail$1;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$recordInsert$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$4;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.ComposedModifierKt$materialize$result$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt$drawWithCache$2;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilterHelper;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.colorspace.Adaptation;
import androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.WhitePoint;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorGroup;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.VectorNode;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import androidx.compose.ui.graphics.vector.VectorPath;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$4;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierCore;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayoutKt;
import androidx.compose.ui.text.android.style.IndentationFixSpanKt$WhenMappings;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupLayout;
import androidx.compose.ui.window.PopupProperties;
import androidx.lifecycle.LifecycleOwner;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.MainActivity$onCreate$2$2$1;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.AppKt$App$2;
import com.github.kr328.clash.app.api.API;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Listeners$Type;
import com.github.kr328.clash.app.api.LocalKt;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.client.Client;
import com.github.kr328.clash.app.compat.FeaturesKt;
import com.github.kr328.clash.app.component.LayoutKt$PopupLayout$1$2;
import com.github.kr328.clash.app.component.LayoutKt$SubpageLayout$1$2$1;
import com.github.kr328.clash.app.component.PagerKt$Pager$1$1$placeables$1$1$1;
import com.github.kr328.clash.app.component.PagerKt$Pager$2;
import com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1;
import com.github.kr328.clash.app.component.WarningKt$Warning$2;
import com.github.kr328.clash.app.main.overview.AppStatus;
import com.github.kr328.clash.app.main.overview.GeneralKt;
import com.github.kr328.clash.app.main.overview.ListenersKt$Listener$4;
import com.github.kr328.clash.app.main.overview.ListenersKt$ListenerController$1;
import com.github.kr328.clash.app.main.overview.StatusScope;
import com.github.kr328.clash.app.main.profiles.ProfileKt$ProfileMeasurer$1;
import com.github.kr328.clash.app.main.profiles.ProfileKt$ProfileMeasurer$2;
import com.github.kr328.clash.app.main.profiles.creator.CreatePageKt$CreatePage$4;
import com.github.kr328.clash.app.main.profiles.editor.BasicKt$BasicPage$1;
import com.github.kr328.clash.app.main.profiles.editor.EditorKt$ProfileEditor$2;
import com.github.kr328.clash.app.main.proxy.OverviewKt$GroupOverview$1$1$1$1;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.LayoutKt$ProxyListLayout$1;
import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$2;
import com.github.kr328.clash.app.main.settings.ComposableSingletons$LaunchingKt;
import com.github.kr328.clash.app.main.settings.ViewModel;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.app.util.APIKt$subscribe$1;
import com.github.kr328.clash.app.util.LifecycleImplKt$collectAsStateOnVisible$1;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.overlays.OverlaysHostKt;
import com.github.kr328.clash.compat.WindowDecorationsKt$LegacyWindowDecoration$2;
import com.github.kr328.clash.i18n.I18nImpl;
import com.github.kr328.clash.misc.BugReportKt$encryptPassword$1;
import com.github.kr328.clash.misc.Logger;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.builders.MapBuilder;
import kotlin.concurrent.ThreadsKt$thread$thread$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CompletedWithCancellation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DispatchedCoroutine;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Empty;
import kotlinx.coroutines.EventLoopImplPlatform;
import kotlinx.coroutines.Incomplete;
import kotlinx.coroutines.IncompleteStateBox;
import kotlinx.coroutines.InvokeOnCompletion;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobNode;
import kotlinx.coroutines.LazyStandaloneCoroutine;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutCoroutine;
import kotlinx.coroutines.UndispatchedCoroutine;
import kotlinx.coroutines.UndispatchedMarker;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.ChannelFlowBuilder;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharingConfig;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2;
import kotlinx.coroutines.flow.internal.FlowCoroutine;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.flow.internal.NopCollector;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.datetime.Instant;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PrimitiveArrayDescriptor;
import kotlinx.serialization.json.JsonObject;
import okhttp3.CertificatePinner;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResultKt implements Decoder, CompositeDecoder {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static ImageVector _appRegistration;
    public static ImageVector _done;
    public static ImageVector _filterList;
    public static ImageVector _logo;
    public static ImageVector _moreVert;
    public static ImageVector _update;
    public static final RippleAlpha DefaultRippleAlpha = new RippleAlpha(0.16f, 0.12f, 0.08f, 0.12f);
    public static final Alignment.Companion DetachedModifierLocalReadScope = new Alignment.Companion();
    public static final Symbol COMPLETING_ALREADY = new Symbol("COMPLETING_ALREADY", 0);
    public static final Symbol COMPLETING_WAITING_CHILDREN = new Symbol("COMPLETING_WAITING_CHILDREN", 0);
    public static final Symbol COMPLETING_RETRY = new Symbol("COMPLETING_RETRY", 0);
    public static final Symbol TOO_LATE_TO_CANCEL = new Symbol("TOO_LATE_TO_CANCEL", 0);
    public static final Symbol SEALED = new Symbol("SEALED", 0);
    public static final Empty EMPTY_NEW = new Empty(false);
    public static final Empty EMPTY_ACTIVE = new Empty(true);
    public static final Symbol UNDEFINED = new Symbol("UNDEFINED", 0);
    public static final Symbol REUSABLE_CLAIMED = new Symbol("REUSABLE_CLAIMED", 0);
    public static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final void AppBanner(Composer composer, int i) {
        ComposerImpl composerImpl;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(1211561527);
        if (i == 0 && composerImpl2.getSkipping()) {
            composerImpl2.skipToGroupEnd();
            composerImpl = composerImpl2;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(companion, 24, 15);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            composerImpl2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl2);
            composerImpl2.startReplaceableGroup(-1323940314);
            Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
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
            _UtilKt.m659setimpl(composerImpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl2, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl2, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl2), composerImpl2, 2058660585);
            ImageVector imageVectorBuild = _logo;
            if (imageVectorBuild == null) {
                float f = (float) 64.0d;
                ImageVector.Builder builder = new ImageVector.Builder("Logo", f, f, 64.0f, 64.0f);
                SolidColor solidColor = new SolidColor(Matrix.Color(4278190080L));
                CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
                builder2.moveTo(11.0444f, 52.278f);
                builder2.curveTo(12.4099f, 34.7191f, 13.8993f, 23.7219f, 17.463f, 5.8044f);
                builder2.curveTo(17.6232f, 4.9985f, 18.6336f, 4.7206f, 19.1838f, 5.3309f);
                builder2.lineTo(25.871f, 12.7492f);
                builder2.curveTo(26.1403f, 13.0479f, 26.5633f, 13.1541f, 26.9458f, 13.0299f);
                builder2.curveTo(30.8276f, 11.7692f, 33.2995f, 11.8531f, 36.9707f, 13.0338f);
                builder2.curveTo(37.3516f, 13.1564f, 37.7718f, 13.0493f, 38.0397f, 12.7521f);
                builder2.lineTo(44.6859f, 5.3793f);
                builder2.curveTo(45.2439f, 4.7602f, 46.2701f, 5.0574f, 46.4124f, 5.8786f);
                builder2.curveTo(49.6566f, 24.5953f, 51.1424f, 35.7394f, 53.0155f, 54.5167f);
                builder2.curveTo(53.069f, 55.0528f, 52.6837f, 55.5416f, 52.1495f, 55.6117f);
                builder2.curveTo(36.6621f, 57.6452f, 27.4798f, 57.6398f, 11.7428f, 55.6069f);
                builder2.curveTo(11.6831f, 55.5991f, 11.6251f, 55.5862f, 11.5694f, 55.5685f);
                builder2.curveTo(-0.3868f, 54.8517f, 4.1368f, 42.3029f, 7.1814f, 43.0641f);
                builder2.curveTo(8.2922f, 43.3418f, 7.9267f, 44.5052f, 7.4802f, 45.9266f);
                builder2.curveTo(6.7353f, 48.2975f, 5.765f, 51.3859f, 11.0444f, 52.278f);
                builder2.close();
                builder2.moveTo(40.5754f, 27.3606f);
                builder2.curveTo(41.8735f, 27.3606f, 42.9259f, 26.3082f, 42.9259f, 25.01f);
                builder2.curveTo(42.9259f, 23.7118f, 41.8735f, 22.6594f, 40.5754f, 22.6594f);
                builder2.curveTo(39.2772f, 22.6594f, 38.2248f, 23.7118f, 38.2248f, 25.01f);
                builder2.curveTo(38.2248f, 26.3082f, 39.2772f, 27.3606f, 40.5754f, 27.3606f);
                builder2.close();
                builder2.moveTo(25.6886f, 25.01f);
                builder2.curveTo(25.6886f, 26.3082f, 24.6362f, 27.3606f, 23.338f, 27.3606f);
                builder2.curveTo(22.0398f, 27.3606f, 20.9874f, 26.3082f, 20.9874f, 25.01f);
                builder2.curveTo(20.9874f, 23.7119f, 22.0398f, 22.6595f, 23.338f, 22.6595f);
                builder2.curveTo(24.6362f, 22.6595f, 25.6886f, 23.7119f, 25.6886f, 25.01f);
                builder2.close();
                builder2.moveTo(31.9567f, 32.54f);
                builder2.curveTo(32.3716f, 33.1087f, 33.0133f, 33.5186f, 33.6997f, 33.7251f);
                builder2.curveTo(34.4534f, 33.9518f, 35.2935f, 33.9427f, 35.9864f, 33.5952f);
                builder2.curveTo(36.1098f, 33.5333f, 36.1596f, 33.383f, 36.0977f, 33.2596f);
                builder2.curveTo(36.0358f, 33.1362f, 35.8856f, 33.0863f, 35.7622f, 33.1482f);
                builder2.curveTo(35.2088f, 33.4258f, 34.5053f, 33.4453f, 33.8438f, 33.2463f);
                builder2.curveTo(33.1823f, 33.0473f, 32.5953f, 32.6396f, 32.2671f, 32.106f);
                builder2.curveTo(32.1262f, 31.877f, 31.7871f, 31.877f, 31.6463f, 32.106f);
                builder2.curveTo(31.3181f, 32.6396f, 30.731f, 33.0473f, 30.0696f, 33.2463f);
                builder2.curveTo(29.408f, 33.4453f, 28.7045f, 33.4258f, 28.1512f, 33.1482f);
                builder2.curveTo(28.0278f, 33.0863f, 27.8775f, 33.1362f, 27.8156f, 33.2596f);
                builder2.curveTo(27.7537f, 33.383f, 27.8036f, 33.5333f, 27.927f, 33.5952f);
                builder2.curveTo(28.6199f, 33.9427f, 29.46f, 33.9518f, 30.2136f, 33.7251f);
                builder2.curveTo(30.9001f, 33.5186f, 31.5417f, 33.1087f, 31.9567f, 32.54f);
                builder2.close();
                ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 1, solidColor, 0.0f, 0, 4.0f);
                imageVectorBuild = builder.build();
                _logo = imageVectorBuild;
            }
            I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, 980062080, 1157296644);
            boolean zChanged = composerImpl2.changed(i18nImplM);
            Object objNextSlot = composerImpl2.nextSlot();
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            if (zChanged || objNextSlot == artificialStackFrames) {
                objNextSlot = i18nImplM.RES.getString(R.string.i18n_overview_logo_description);
                composerImpl2.updateValue(objNextSlot);
            }
            composerImpl2.end(false);
            composerImpl2.end(false);
            Modifier modifierM58size3ABfNKs = SizeKt.m58size3ABfNKs(companion, 42);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            IconKt.m137Iconww6aTOc(imageVectorBuild, (String) objNextSlot, modifierM58size3ABfNKs, ((ColorScheme) composerImpl2.consume(staticProvidableCompositionLocal)).m124getPrimary0d7_KjU(), composerImpl2, 384, 0);
            Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 14), composerImpl2, 6);
            I18nImpl t = TextKt.getT(composerImpl2);
            composerImpl2.startReplaceableGroup(-1956988453);
            composerImpl2.startReplaceableGroup(1157296644);
            boolean zChanged2 = composerImpl2.changed(t);
            Object objNextSlot2 = composerImpl2.nextSlot();
            if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                objNextSlot2 = t.RES.getString(R.string.i18n_app_name);
                composerImpl2.updateValue(objNextSlot2);
            }
            composerImpl2.end(false);
            composerImpl2.end(false);
            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, ((ColorScheme) composerImpl2.consume(staticProvidableCompositionLocal)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).titleLarge, composerImpl2, 0, 0, 32762);
            composerImpl = composerImpl2;
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 2);
    }

    public static final void AppProperties(ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(825305005);
        int i2 = 0;
        ActualKt.Screen(null, Okio.composableLambda(composerImpl, -750939295, new AppKt$AppProperties$1(viewModel, i2)), composerImpl, 48, 1);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$AppProperties$2(viewModel, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BasicTextField(java.lang.String r41, kotlin.jvm.functions.Function1 r42, androidx.compose.ui.Modifier r43, boolean r44, boolean r45, androidx.compose.ui.text.TextStyle r46, androidx.compose.foundation.text.KeyboardOptions r47, androidx.compose.foundation.text.KeyboardActions r48, boolean r49, int r50, int r51, androidx.compose.ui.text.input.VisualTransformation r52, kotlin.jvm.functions.Function1 r53, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r54, androidx.compose.ui.graphics.Brush r55, kotlin.jvm.functions.Function3 r56, androidx.compose.runtime.Composer r57, int r58, int r59, int r60) {
        /*
            Method dump skipped, instruction units count: 1168
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.BasicTextField(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void Canvas(Modifier modifier, Function1 function1, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-932836462);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        int i3 = 0;
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Sui.Spacer(ClipKt.drawBehind(modifier, function1), composerImpl, 0);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(modifier, function1, i, i3);
    }

    public static final void DefaultSelectionHandle(final Modifier modifier, final boolean z, final ResolvedTextDirection resolvedTextDirection, final boolean z2, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(47957398);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changed(resolvedTextDirection) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImpl.changed(z2) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Sui.Spacer(_UtilKt.composed$default(SizeKt.m59sizeVpY3zN4(modifier, SelectionHandlesKt.HandleWidth, SelectionHandlesKt.HandleHeight), new Function3() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Modifier modifier2 = (Modifier) obj;
                    ((Number) obj3).intValue();
                    ComposerImpl composerImpl2 = (ComposerImpl) ((Composer) obj2);
                    composerImpl2.startReplaceableGroup(-1538687176);
                    final long j = ((TextSelectionColors) composerImpl2.consume(TextSelectionColorsKt.LocalTextSelectionColors)).handleColor;
                    Object[] objArr = {new Color(j), Boolean.valueOf(z), resolvedTextDirection, Boolean.valueOf(z2)};
                    final boolean z3 = z;
                    final ResolvedTextDirection resolvedTextDirection2 = resolvedTextDirection;
                    final boolean z4 = z2;
                    composerImpl2.startReplaceableGroup(-568225417);
                    boolean zChanged = false;
                    for (int i3 = 0; i3 < 4; i3++) {
                        zChanged |= composerImpl2.changed(objArr[i3]);
                    }
                    Object objNextSlot = composerImpl2.nextSlot();
                    if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                        objNextSlot = new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj4;
                                final AndroidImageBitmap androidImageBitmapCreateHandleImage = ResultKt.createHandleImage(cacheDrawScope, Size.m214getWidthimpl(cacheDrawScope.m180getSizeNHjbRc()) / 2.0f);
                                int i4 = Build.VERSION.SDK_INT;
                                long j2 = j;
                                final ColorFilter colorFilter = new ColorFilter(i4 >= 29 ? BlendModeColorFilterHelper.INSTANCE.m247BlendModeColorFilterxETnrds(j2, 5) : new PorterDuffColorFilter(Matrix.m274toArgb8_81llA(j2), Matrix.m276toPorterDuffModes9anfk8(5)));
                                final boolean z5 = z3;
                                final ResolvedTextDirection resolvedTextDirection3 = resolvedTextDirection2;
                                final boolean z6 = z4;
                                return cacheDrawScope.onDrawWithContent(new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
                                    @Override // kotlin.jvm.functions.Function1
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                                    */
                                    public final java.lang.Object invoke(java.lang.Object r9) {
                                        /*
                                            r8 = this;
                                            androidx.compose.ui.graphics.drawscope.ContentDrawScope r9 = (androidx.compose.ui.graphics.drawscope.ContentDrawScope) r9
                                            r0 = r9
                                            androidx.compose.ui.node.LayoutNodeDrawScope r0 = (androidx.compose.ui.node.LayoutNodeDrawScope) r0
                                            r0.drawContent()
                                            androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
                                            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
                                            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r2
                                            boolean r4 = r3
                                            boolean r5 = r1
                                            r6 = 1
                                            r7 = 0
                                            if (r5 == 0) goto L1f
                                            if (r3 != r2) goto L1a
                                            if (r4 == 0) goto L2e
                                        L1a:
                                            if (r3 != r1) goto L2d
                                            if (r4 == 0) goto L2d
                                            goto L2e
                                        L1f:
                                            if (r3 != r2) goto L23
                                            if (r4 == 0) goto L27
                                        L23:
                                            if (r3 != r1) goto L29
                                            if (r4 == 0) goto L29
                                        L27:
                                            r1 = r6
                                            goto L2a
                                        L29:
                                            r1 = r7
                                        L2a:
                                            if (r1 != 0) goto L2d
                                            goto L2e
                                        L2d:
                                            r6 = r7
                                        L2e:
                                            androidx.compose.ui.graphics.ColorFilter r1 = r5
                                            androidx.compose.ui.graphics.AndroidImageBitmap r2 = r4
                                            if (r6 == 0) goto L5a
                                            long r3 = r0.mo320getCenterF1C5BW0()
                                            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r9 = r0.canvasDrawScope
                                            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1 r9 = r9.drawContext
                                            long r5 = r9.m304getSizeNHjbRc()
                                            androidx.compose.ui.graphics.Canvas r7 = r9.getCanvas()
                                            r7.save()
                                            androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1 r7 = r9.transform
                                            r7.m307scale0AR0LA0(r3)
                                            androidx.compose.ui.graphics.drawscope.DrawScope.m311drawImagegbVJVH8$default(r0, r2, r1)
                                            androidx.compose.ui.graphics.Canvas r0 = r9.getCanvas()
                                            r0.restore()
                                            r9.m305setSizeuvyYCjk(r5)
                                            goto L5d
                                        L5a:
                                            androidx.compose.ui.graphics.drawscope.DrawScope.m311drawImagegbVJVH8$default(r9, r2, r1)
                                        L5d:
                                            kotlin.Unit r9 = kotlin.Unit.INSTANCE
                                            return r9
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                                    }
                                });
                            }
                        };
                        composerImpl2.updateValue(objNextSlot);
                    }
                    composerImpl2.end(false);
                    Modifier modifierThen = modifier2.then(_UtilKt.composed(Modifier.Companion.$$INSTANCE, SaversKt$ColorSaver$2.INSTANCE$3, new DrawModifierKt$drawWithCache$2(0, (Function1) objNextSlot)));
                    composerImpl2.end(false);
                    return modifierThen;
                }
            }), composerImpl, 0);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$DefaultSelectionHandle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                ResultKt.DefaultSelectionHandle(modifier, z, resolvedTextDirection, z2, (Composer) obj, _UtilKt.updateChangedFlags(i | 1));
                return Unit.INSTANCE;
            }
        };
    }

    public static final DensityImpl Density(Context context) {
        return new DensityImpl(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FadeInFadeOutWithScale(androidx.compose.material3.SnackbarHostState.SnackbarDataImpl r18, androidx.compose.ui.Modifier r19, kotlin.jvm.functions.Function3 r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.FadeInFadeOutWithScale(androidx.compose.material3.SnackbarHostState$SnackbarDataImpl, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [com.github.kr328.clash.app.main.proxy.OverviewKt$GroupOverview$1$1$2$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final void GroupOverview(Function1 function1, final Function1 function12, List list, Function1 function13, int i, Composer composer, int i2) {
        Pair pair;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1308366384);
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Modifier modifierWidth = Sui.width(_UtilKt.verticalScroll$default(companion, _UtilKt.rememberScrollState(composerImpl)));
        composerImpl.startReplaceableGroup(-483455358);
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierWidth);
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
        ?? r9 = 0;
        composerImpl.reusing = false;
        _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585, -126500286);
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                Sui.throwIndexOverflow();
                throw null;
            }
            final DataViewModel.Group group = (DataViewModel.Group) obj;
            if (i == i3) {
                composerImpl.startReplaceableGroup(-364663191);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
                pair = new Pair(new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m126getSecondary0d7_KjU()), new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m118getOnSecondary0d7_KjU()));
            } else {
                composerImpl.startReplaceableGroup(-364663077);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = ColorSchemeKt.LocalColorScheme;
                pair = new Pair(new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).m128getSurface0d7_KjU()), new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).m120getOnSurface0d7_KjU()));
            }
            composerImpl.end(r9);
            long j = ((Color) pair.first).value;
            long j2 = ((Color) pair.second).value;
            Modifier modifierM609backgroundbw27NRU$default = Okio.m609backgroundbw27NRU$default(SizeKt.FillWholeMaxWidth, ((Color) SingleValueAnimationKt.m5animateColorAsStateeuL9pac(j, null, null, composerImpl, 0, 14).getValue()).value);
            Integer numValueOf = Integer.valueOf(i3);
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(numValueOf) | composerImpl.changed(function1);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new OverviewKt$GroupOverview$1$1$1$1(i3, r9, function1);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(r9);
            Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(ActualKt.m169clickableXHw0xAI$default(modifierM609backgroundbw27NRU$default, r9, null, (Function0) objNextSlot, 7), 2, 8);
            Arrangement$Center$1 arrangement$Center$1 = Arrangement.SpaceBetween;
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            composerImpl.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$Center$1, vertical, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
            if (!z) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(shapesKt$LocalShapes$12);
            } else {
                composerImpl.useNode();
            }
            composerImpl.reusing = r9;
            _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl, density2, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
            _BOUNDARY$$ExternalSyntheticOutline0.m((int) r9, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
            final long j3 = ((Color) SingleValueAnimationKt.m5animateColorAsStateeuL9pac(j2, null, null, composerImpl, 0, 14).getValue()).value;
            float f = 10;
            Modifier.Companion companion2 = companion;
            androidx.compose.material3.TextKt.m161TextfLXpl1I(group.name, Sui.m679paddingVpY3zN4$default(companion, f, 0.0f, 2), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 48, 0, 65528);
            Sui.Spacer(SizeKt.m60width3ABfNKs(companion2, f), composerImpl, 6);
            Okio.Crossfade(function13.invoke(group), (Modifier) null, (FiniteAnimationSpec) null, (String) null, Okio.composableLambda(composerImpl, 1488652501, new Function3() { // from class: com.github.kr328.clash.app.main.proxy.OverviewKt$GroupOverview$1$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
                /* JADX WARN: Type inference failed for: r11v5, types: [com.github.kr328.clash.app.main.proxy.OverviewKt$GroupOverview$1$1$2$1$2, kotlin.jvm.internal.Lambda] */
                @Override // kotlin.jvm.functions.Function3
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
                    /*
                        r9 = this;
                        java.lang.Boolean r10 = (java.lang.Boolean) r10
                        boolean r10 = r10.booleanValue()
                        r6 = r11
                        androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
                        java.lang.Number r12 = (java.lang.Number) r12
                        int r11 = r12.intValue()
                        r12 = r11 & 14
                        if (r12 != 0) goto L20
                        r12 = r6
                        androidx.compose.runtime.ComposerImpl r12 = (androidx.compose.runtime.ComposerImpl) r12
                        boolean r12 = r12.changed(r10)
                        if (r12 == 0) goto L1e
                        r12 = 4
                        goto L1f
                    L1e:
                        r12 = 2
                    L1f:
                        r11 = r11 | r12
                    L20:
                        r11 = r11 & 91
                        r12 = 18
                        if (r11 != r12) goto L34
                        r11 = r6
                        androidx.compose.runtime.ComposerImpl r11 = (androidx.compose.runtime.ComposerImpl) r11
                        boolean r12 = r11.getSkipping()
                        if (r12 != 0) goto L30
                        goto L34
                    L30:
                        r11.skipToGroupEnd()
                        goto L58
                    L34:
                        androidx.compose.ui.node.NodeCoordinator$invoke$1 r0 = new androidx.compose.ui.node.NodeCoordinator$invoke$1
                        kotlin.jvm.functions.Function1 r11 = r1
                        com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Group r12 = r2
                        r1 = 19
                        r0.<init>(r11, r1, r12)
                        r1 = 0
                        r2 = 0
                        r3 = 0
                        r4 = 0
                        com.github.kr328.clash.app.main.proxy.OverviewKt$GroupOverview$1$1$2$1$2 r11 = new com.github.kr328.clash.app.main.proxy.OverviewKt$GroupOverview$1$1$2$1$2
                        long r7 = r3
                        r11.<init>()
                        r10 = 1056293554(0x3ef5c2b2, float:0.48000103)
                        androidx.compose.runtime.internal.ComposableLambdaImpl r5 = okio.Okio.composableLambda(r6, r10, r11)
                        r7 = 196608(0x30000, float:2.75506E-40)
                        r8 = 30
                        okio._UtilKt.IconButton(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                    L58:
                        kotlin.Unit r10 = kotlin.Unit.INSTANCE
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.proxy.OverviewKt$GroupOverview$1$1$2$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }), composerImpl, 24576, 14);
            r9 = 0;
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
            companion = companion2;
            i3 = i4;
            z = z;
        }
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, (boolean) r9, (boolean) r9, true, (boolean) r9);
        composerImpl.end(r9);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PagerKt$Pager$2(function1, function12, list, function13, i, i2);
    }

    /* JADX INFO: renamed from: HandlePopup-ULxng0E, reason: not valid java name */
    public static final void m549HandlePopupULxng0E(long j, HandleReferencePoint handleReferencePoint, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1409050158);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(handleReferencePoint) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            long jIntOffset = IntOffset(roundToInt(Offset.m203getXimpl(j)), roundToInt(Offset.m204getYimpl(j)));
            IntOffset intOffset = new IntOffset(jIntOffset);
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(intOffset) | composerImpl.changed(handleReferencePoint);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new HandlePositionProvider(handleReferencePoint, jIntOffset);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            AndroidPopup_androidKt.Popup((HandlePositionProvider) objNextSlot, null, new PopupProperties(true, 15), function2, composerImpl, ((i2 << 3) & 7168) | 384, 2);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ButtonKt$Button$2(j, handleReferencePoint, function2, i, 2);
    }

    public static final void Image(final Painter painter, final String str, Modifier modifier, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter, Composer composer, final int i, final int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1142754848);
        int i3 = i2 & 4;
        Modifier modifierSemantics = Modifier.Companion.$$INSTANCE;
        Modifier modifier2 = i3 != 0 ? modifierSemantics : modifier;
        Alignment alignment2 = (i2 & 8) != 0 ? Alignment.Companion.Center : alignment;
        ContentScale contentScale2 = (i2 & 16) != 0 ? Alignment.Companion.Fit : contentScale;
        float f2 = (i2 & 32) != 0 ? 1.0f : f;
        ColorFilter colorFilter2 = (i2 & 64) != 0 ? null : colorFilter;
        composerImpl.startReplaceableGroup(-816794123);
        int i4 = 1;
        if (str != null) {
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged = composerImpl.changed(str);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new Client.AnonymousClass1(str, i4);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            modifierSemantics = semantics(modifierSemantics, false, (Function1) objNextSlot);
        }
        composerImpl.end(false);
        Modifier modifierPaint$default = ClipKt.paint$default(ClipKt.clipToBounds(modifier2.then(modifierSemantics)), painter, alignment2, contentScale2, f2, colorFilter2, 2);
        ImageKt$Image$2 imageKt$Image$2 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$2
            @Override // androidx.compose.ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: measure-3p2s80s */
            public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
                return measureScope.layout(Constraints.m453getMinWidthimpl(j), Constraints.m452getMinHeightimpl(j), EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.foundation.ImageKt$Image$2$measure$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return Unit.INSTANCE;
                    }
                });
            }
        };
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierPaint$default);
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
        _UtilKt.m659setimpl(composerImpl, imageKt$Image$2, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _UtilKt.m659setimpl(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
        composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composerImpl), (Object) composerImpl, (Object) 0);
        composerImpl.startReplaceableGroup(2058660585);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        final Modifier modifier3 = modifier2;
        final Alignment alignment3 = alignment2;
        final ContentScale contentScale3 = contentScale2;
        final float f3 = f2;
        final ColorFilter colorFilter3 = colorFilter2;
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.ImageKt$Image$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                ResultKt.Image(painter, str, modifier3, alignment3, contentScale3, f3, colorFilter3, (Composer) obj, _UtilKt.updateChangedFlags(i | 1), i2);
                return Unit.INSTANCE;
            }
        };
    }

    public static final long IntOffset(int i, int i2) {
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = IntOffset.$r8$clinit;
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.github.kr328.clash.app.component.ButtonsKt$LabeledIconButton$1, kotlin.jvm.internal.Lambda] */
    /* JADX INFO: renamed from: LabeledIconButton-vRFhKjU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m550LabeledIconButtonvRFhKjU(final kotlin.jvm.functions.Function0 r19, final boolean r20, androidx.compose.ui.Modifier r21, long r22, long r24, kotlin.jvm.functions.Function2 r26, final kotlin.jvm.functions.Function2 r27, androidx.compose.runtime.Composer r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.m550LabeledIconButtonvRFhKjU(kotlin.jvm.functions.Function0, boolean, androidx.compose.ui.Modifier, long, long, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void LargeDialog(Function0 function0, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(794272291);
        int i3 = 4;
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            OverlaysHostKt.m542Overlay4pNj0vI(function0, null, null, null, null, 0L, Okio.composableLambda(composerImpl, -2137525630, new LocalKt.AnonymousClass2(function2, i2, 29)), composerImpl, (i2 & 14) | 1572864, 62);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupsKt$ErrorPopup$1(function0, function2, i, i3);
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [com.github.kr328.clash.app.main.settings.LaunchingKt$LaunchModeDescriptor$1$1$1$1, kotlin.jvm.internal.Lambda] */
    public static final void LaunchModeDescriptor(final Function0 function0, final Function0 function02, final String str, final String str2, final String str3, final boolean z, final boolean z2, Composer composer, final int i) {
        int i2;
        final boolean z3;
        ComposerImpl composerImpl;
        Modifier.Companion companion;
        boolean z4;
        ComposerImpl composerImpl2;
        ComposerImpl composerImpl3 = (ComposerImpl) composer;
        composerImpl3.startRestartGroup(1311962819);
        if ((i & 14) == 0) {
            i2 = (composerImpl3.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl3.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl3.changed(str) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImpl3.changed(str2) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImpl3.changed(str3) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerImpl3.changed(z) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= composerImpl3.changed(z2) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((i3 & 2995931) == 599186 && composerImpl3.getSkipping()) {
            composerImpl3.skipToGroupEnd();
            composerImpl2 = composerImpl3;
        } else {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(ActualKt.m167borderxT4_qwU(ClipKt.clip(SizeKt.FillWholeMaxWidth, _UtilKt.getShapes(composerImpl3).medium), 1, _UtilKt.getColorScheme(composerImpl3).m124getPrimary0d7_KjU(), _UtilKt.getShapes(composerImpl3).medium), 20, 15);
            composerImpl3.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3);
            composerImpl3.startReplaceableGroup(-1323940314);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl3.consume(staticProvidableCompositionLocal);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl3.consume(staticProvidableCompositionLocal2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl3.consume(staticProvidableCompositionLocal3);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
            boolean z5 = composerImpl3.applier instanceof Applier;
            if (!z5) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl3.useNode();
            }
            composerImpl3.reusing = false;
            CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
            _UtilKt.m659setimpl(composerImpl3, measurePolicyColumnMeasurePolicy, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            _UtilKt.m659setimpl(composerImpl3, density, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            _UtilKt.m659setimpl(composerImpl3, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            composableLambdaImplMaterializerOf.invoke((Object) _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, viewConfiguration, anonymousClass14, composerImpl3), (Object) composerImpl3, (Object) 0);
            composerImpl3.startReplaceableGroup(2058660585);
            androidx.compose.material3.TextKt.m161TextfLXpl1I(str, null, _UtilKt.getColorScheme(composerImpl3).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, _UtilKt.getTypography(composerImpl3).bodyLarge, composerImpl3, (i3 >> 6) & 14, 0, 32762);
            Sui.Spacer(SizeKt.m57height3ABfNKs(companion2, 5), composerImpl3, 6);
            androidx.compose.material3.TextKt.m161TextfLXpl1I(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, _UtilKt.getTypography(composerImpl3).bodyMedium, composerImpl3, (i3 >> 9) & 14, 0, 32766);
            float f = 8;
            Sui.Spacer(SizeKt.m57height3ABfNKs(companion2, f), composerImpl3, 6);
            androidx.compose.material3.TextKt.m161TextfLXpl1I(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, _UtilKt.getTypography(composerImpl3).bodySmall, composerImpl3, (i3 >> 12) & 14, 0, 32766);
            Sui.Spacer(SizeKt.m57height3ABfNKs(companion2, f), composerImpl3, 6);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            composerImpl3.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl3);
            composerImpl3.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl3.consume(staticProvidableCompositionLocal);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl3.consume(staticProvidableCompositionLocal2);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl3.consume(staticProvidableCompositionLocal3);
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion2);
            if (!z5) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl3.useNode();
            }
            composerImpl3.reusing = false;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, measurePolicyRowMeasurePolicy, anonymousClass1, composerImpl3, density2, anonymousClass12, composerImpl3, layoutDirection2, anonymousClass13, composerImpl3, viewConfiguration2, anonymousClass14, composerImpl3), composerImpl3, 2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (function0 != null) {
                composerImpl3.startReplaceableGroup(1620744622);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion2);
                composerImpl3.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl3);
                composerImpl3.startReplaceableGroup(-1323940314);
                Density density3 = (Density) composerImpl3.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection3 = (LayoutDirection) composerImpl3.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerImpl3.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf3 = LayoutKt.materializerOf(modifierWeight$default);
                if (!z5) {
                    _UtilKt.invalidApplier();
                    throw null;
                }
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(shapesKt$LocalShapes$1);
                } else {
                    composerImpl3.useNode();
                }
                composerImpl3.reusing = false;
                composableLambdaImplMaterializerOf3.invoke((Object) _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl3, density3, anonymousClass12, composerImpl3, layoutDirection3, anonymousClass13, composerImpl3, viewConfiguration3, anonymousClass14, composerImpl3), (Object) composerImpl3, (Object) 0);
                composerImpl3.startReplaceableGroup(2058660585);
                z3 = z;
                z4 = false;
                ActualKt.TextButton(function0, null, false, null, null, null, null, null, null, Okio.composableLambda(composerImpl3, 1605550907, new Function3() { // from class: com.github.kr328.clash.app.main.settings.LaunchingKt$LaunchModeDescriptor$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
                    @Override // kotlin.jvm.functions.Function3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r27, java.lang.Object r28, java.lang.Object r29) {
                        /*
                            r26 = this;
                            r0 = r27
                            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
                            r20 = r28
                            androidx.compose.runtime.Composer r20 = (androidx.compose.runtime.Composer) r20
                            r0 = r29
                            java.lang.Number r0 = (java.lang.Number) r0
                            int r0 = r0.intValue()
                            r0 = r0 & 81
                            r1 = 16
                            if (r0 != r1) goto L26
                            r0 = r20
                            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
                            boolean r1 = r0.getSkipping()
                            if (r1 != 0) goto L21
                            goto L26
                        L21:
                            r0.skipToGroupEnd()
                            goto Laa
                        L26:
                            com.github.kr328.clash.i18n.I18nImpl r0 = com.github.kr328.clash.app.text.TextKt.getT(r20)
                            r1 = r20
                            androidx.compose.runtime.ComposerImpl r1 = (androidx.compose.runtime.ComposerImpl) r1
                            r2 = 1229940713(0x494f67e9, float:849534.56)
                            r3 = 1157296644(0x44faf204, float:2007.563)
                            boolean r2 = _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0.m(r1, r2, r3, r0)
                            java.lang.Object r3 = r1.nextSlot()
                            if (r2 != 0) goto L42
                            _COROUTINE.ArtificialStackFrames r2 = androidx.compose.ui.Alignment.Companion.Empty
                            if (r3 != r2) goto L4e
                        L42:
                            android.content.res.Resources r0 = r0.RES
                            r2 = 2131362113(0x7f0a0141, float:1.8343997E38)
                            java.lang.String r3 = r0.getString(r2)
                            r1.updateValue(r3)
                        L4e:
                            r0 = 0
                            r1.end(r0)
                            r2 = r3
                            java.lang.String r2 = (java.lang.String) r2
                            r1.end(r0)
                            r3 = 0
                            r15 = r26
                            boolean r4 = r1
                            if (r4 == 0) goto L72
                            r4 = -1715935099(0xffffffff99b8e885, float:-1.9119068E-23)
                            r1.startReplaceableGroup(r4)
                            androidx.compose.runtime.StaticProvidableCompositionLocal r4 = androidx.compose.material3.ColorSchemeKt.LocalColorScheme
                            java.lang.Object r4 = r1.consume(r4)
                            androidx.compose.material3.ColorScheme r4 = (androidx.compose.material3.ColorScheme) r4
                            long r4 = r4.m109getError0d7_KjU()
                            goto L82
                        L72:
                            r4 = -1715935070(0xffffffff99b8e8a2, float:-1.9119114E-23)
                            r1.startReplaceableGroup(r4)
                            androidx.compose.runtime.DynamicProvidableCompositionLocal r4 = androidx.compose.material3.ContentColorKt.LocalContentColor
                            java.lang.Object r4 = r1.consume(r4)
                            androidx.compose.ui.graphics.Color r4 = (androidx.compose.ui.graphics.Color) r4
                            long r4 = r4.value
                        L82:
                            r24 = r4
                            r1.end(r0)
                            r4 = 0
                            r6 = 0
                            r7 = 0
                            r8 = 0
                            r9 = 0
                            r11 = 0
                            r12 = 0
                            r13 = 0
                            r0 = 0
                            r15 = r0
                            r16 = 0
                            r17 = 0
                            r18 = 0
                            r19 = 0
                            r21 = 0
                            r22 = 0
                            r23 = 65530(0xfffa, float:9.1827E-41)
                            r0 = r2
                            r1 = r3
                            r2 = r24
                            androidx.compose.material3.TextKt.m161TextfLXpl1I(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                        Laa:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.LaunchingKt$LaunchModeDescriptor$1$1$1$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                }), composerImpl3, (i3 & 14) | 805306368, 510);
                composerImpl = composerImpl3;
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
                companion = companion2;
            } else {
                z3 = z;
                composerImpl = composerImpl3;
                composerImpl.startReplaceableGroup(1620745021);
                companion = companion2;
                Sui.Spacer(RowScope.weight$default(rowScopeInstance, companion), composerImpl, 0);
                z4 = false;
            }
            composerImpl.end(z4);
            Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 10), composerImpl, 6);
            composerImpl2 = composerImpl;
            ActualKt.Button(function02, null, (z2 || z3) ? z4 : true, null, null, null, null, null, null, ComposableSingletons$LaunchingKt.f143lambda1, composerImpl, ((i3 >> 3) & 14) | 805306368, 506);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, z4, true, z4, z4);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, z4, true, z4, z4);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl2.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.github.kr328.clash.app.main.settings.LaunchingKt$LaunchModeDescriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                ResultKt.LaunchModeDescriptor(function0, function02, str, str2, str3, z, z2, (Composer) obj, _UtilKt.updateChangedFlags(i | 1));
                return Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v18, types: [kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Launching(final com.github.kr328.clash.app.main.settings.ViewModel r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            Method dump skipped, instruction units count: 949
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.Launching(com.github.kr328.clash.app.main.settings.ViewModel, androidx.compose.runtime.Composer, int):void");
    }

    public static final void LazyLayoutPrefetcher(LazyLayoutPrefetchState lazyLayoutPrefetchState, LazyLayoutItemContentFactory lazyLayoutItemContentFactory, SubcomposeLayoutState subcomposeLayoutState, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1113453182);
        View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
        composerImpl.startReplaceableGroup(1618982084);
        boolean zChanged = composerImpl.changed(subcomposeLayoutState) | composerImpl.changed(lazyLayoutPrefetchState) | composerImpl.changed(view);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            composerImpl.updateValue(new LazyLayoutPrefetcher(lazyLayoutPrefetchState, subcomposeLayoutState, lazyLayoutItemContentFactory, view));
        }
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new NavigationRailKt$NavigationRail$1(lazyLayoutPrefetchState, lazyLayoutItemContentFactory, subcomposeLayoutState, i, 2);
    }

    public static final void LazySaveableStateHolderProvider(Function3 function3, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(674185128);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 1;
        if ((i2 & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = SaveableStateRegistryKt.LocalSaveableStateRegistry;
            SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) composerImpl.consume(staticProvidableCompositionLocal);
            ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1 = ScrollState$Companion$Saver$1.INSTANCE$21;
            LazySaveableStateHolder.AnonymousClass1 anonymousClass1 = new LazySaveableStateHolder.AnonymousClass1(saveableStateRegistry, i3);
            SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.AutoSaver;
            LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) ActualKt.rememberSaveable(new Object[]{saveableStateRegistry}, new SaverKt$Saver$1(scrollState$Companion$Saver$1, anonymousClass1), new LayoutNode$_foldedChildren$1(7, saveableStateRegistry), composerImpl, 4);
            _UtilKt.CompositionLocalProvider(new ProvidedValue[]{staticProvidableCompositionLocal.provides(lazySaveableStateHolder)}, Okio.composableLambda(composerImpl, 1863926504, new CanvasKt$Canvas$1(lazySaveableStateHolder, function3, i2, 6)), composerImpl, 56);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new LayoutKt$PopupLayout$1$2(function3, i, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0100  */
    /* JADX WARN: Type inference failed for: r5v10, types: [int] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void LazyVerticalGrid(final androidx.compose.foundation.lazy.grid.GridCells r29, androidx.compose.ui.Modifier r30, androidx.compose.foundation.lazy.grid.LazyGridState r31, androidx.compose.foundation.layout.PaddingValuesImpl r32, boolean r33, androidx.compose.foundation.layout.Arrangement.Vertical r34, androidx.compose.foundation.layout.Arrangement.Horizontal r35, androidx.compose.foundation.gestures.DefaultFlingBehavior r36, boolean r37, final kotlin.jvm.functions.Function1 r38, androidx.compose.runtime.Composer r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.LazyVerticalGrid(androidx.compose.foundation.lazy.grid.GridCells, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.layout.PaddingValuesImpl, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.gestures.DefaultFlingBehavior, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void LegacyWindowDecoration(boolean z, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(942737213);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            FillModifier fillModifier = SizeKt.FillWholeMaxSize;
            composerImpl.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(fillModifier);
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
            _UtilKt.m659setimpl(composerImpl, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
            function2.invoke(composerImpl, Integer.valueOf((i2 >> 3) & 14));
            composerImpl.startReplaceableGroup(-559932236);
            if (!z && Build.VERSION.SDK_INT < 27) {
                Modifier modifierM57height3ABfNKs = SizeKt.m57height3ABfNKs(new BoxChildData(Alignment.Companion.BottomCenter).then(SizeKt.FillWholeMaxWidth), ((LayoutInsets) composerImpl.consume(InsetsKt.LocalLayoutInsets)).bottom);
                long j = Color.Black;
                BoxKt.Box(Okio.m609backgroundbw27NRU$default(modifierM57height3ABfNKs, Matrix.Color(Color.m257getRedimpl(j), Color.m256getGreenimpl(j), Color.m254getBlueimpl(j), 0.35f, Color.m255getColorSpaceimpl(j))), composerImpl, 0);
            }
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, false, true, false);
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new WindowDecorationsKt$LegacyWindowDecoration$2(z, function2, i);
    }

    public static final void ListenerController(com.github.kr328.clash.app.main.overview.ViewModel viewModel, Listeners$Type listeners$Type, Listeners$Listener listeners$Listener, String str, Function1 function1, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1443715193);
        _UtilKt.m647FilledBlockdjqsMU(null, 0.0f, 8, Okio.composableLambda(composerImpl, 565684086, new ListenersKt$ListenerController$1(str, i, listeners$Listener, viewModel, listeners$Type, function1)), composerImpl, 3456, 3);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ListenersKt$ListenerController$1(viewModel, listeners$Type, listeners$Listener, str, function1, i);
    }

    public static final void Listeners(com.github.kr328.clash.app.main.overview.ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(515330864);
        int i2 = 1;
        _UtilKt.AnimatedVisibility(!((List) r0.getValue()).isEmpty(), (Modifier) null, EnterExitTransitionKt.fadeIn$default(), EnterExitTransitionKt.fadeOut$default(), (String) null, Okio.composableLambda(composerImpl, 1297635848, new ComposerImpl$recordInsert$1(collectAsStateOnVisible(viewModel.listeners, EmptyList.INSTANCE, null, composerImpl, 2), 12, viewModel)), composerImpl, 200064, 18);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new GeneralKt.AnonymousClass2(viewModel, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0372  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void MaterialTheme(androidx.compose.material3.ColorScheme r71, androidx.compose.material3.Shapes r72, androidx.compose.material3.Typography r73, kotlin.jvm.functions.Function2 r74, androidx.compose.runtime.Composer r75, int r76, int r77) {
        /*
            Method dump skipped, instruction units count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.MaterialTheme(androidx.compose.material3.ColorScheme, androidx.compose.material3.Shapes, androidx.compose.material3.Typography, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Pager(com.github.kr328.clash.app.component.PagerState r16, androidx.compose.ui.Modifier r17, androidx.compose.foundation.gestures.Orientation r18, kotlin.jvm.functions.Function1 r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.Pager(com.github.kr328.clash.app.component.PagerState, androidx.compose.ui.Modifier, androidx.compose.foundation.gestures.Orientation, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void Profile(final Function0 function0, final Function0 function02, final Profiles.Profile profile, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        long jM128getSurface0d7_KjU;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(297174973);
        int i3 = i2 & 16;
        Modifier modifierM167borderxT4_qwU = Modifier.Companion.$$INSTANCE;
        Modifier modifier2 = i3 != 0 ? modifierM167borderxT4_qwU : modifier;
        if (z) {
            composerImpl.startReplaceableGroup(-1539353585);
            jM128getSurface0d7_KjU = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m126getSecondary0d7_KjU();
        } else {
            composerImpl.startReplaceableGroup(-1539353528);
            jM128getSurface0d7_KjU = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m128getSurface0d7_KjU();
        }
        long j = jM128getSurface0d7_KjU;
        composerImpl.end(false);
        State stateM5animateColorAsStateeuL9pac = SingleValueAnimationKt.m5animateColorAsStateeuL9pac(j, null, null, composerImpl, 0, 14);
        State stateM5animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m5animateColorAsStateeuL9pac(ColorSchemeKt.m133contentColorForek8zF_U(j, composerImpl), null, null, composerImpl, 0, 14);
        int i4 = 2;
        Modifier modifierM677padding3ABfNKs = Sui.m677padding3ABfNKs(modifier2, 2);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ShapesKt.LocalShapes;
        Modifier modifierM169clickableXHw0xAI$default = ActualKt.m169clickableXHw0xAI$default(Okio.m609backgroundbw27NRU$default(ClipKt.clip(modifierM677padding3ABfNKs, ((Shapes) composerImpl.consume(staticProvidableCompositionLocal)).medium), ((Color) stateM5animateColorAsStateeuL9pac.getValue()).value), false, null, function0, 7);
        composerImpl.startReplaceableGroup(-1539353081);
        if (!z) {
            modifierM167borderxT4_qwU = ActualKt.m167borderxT4_qwU(modifierM167borderxT4_qwU, 1, ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m125getPrimaryContainer0d7_KjU(), ((Shapes) composerImpl.consume(staticProvidableCompositionLocal)).medium);
        }
        composerImpl.end(false);
        Modifier modifierM677padding3ABfNKs2 = Sui.m677padding3ABfNKs(modifierM169clickableXHw0xAI$default.then(modifierM167borderxT4_qwU), 10);
        composerImpl.startReplaceableGroup(693286680);
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM677padding3ABfNKs2);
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((Color) stateM5animateColorAsStateeuL9pac2.getValue()).value, ContentColorKt.LocalContentColor)}, Okio.composableLambda(composerImpl, 1530400537, new MainActivity$onCreate$2$2$1(RowScopeInstance.INSTANCE, function02, profile, i4)), composerImpl, 56);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        final Modifier modifier3 = modifier2;
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.github.kr328.clash.app.main.profiles.ProfileKt$Profile$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                ResultKt.Profile(function0, function02, profile, z, modifier3, (Composer) obj, _UtilKt.updateChangedFlags(i | 1), i2);
                return Unit.INSTANCE;
            }
        };
    }

    public static final void ProfileCreator(Function0 function0, Function1 function1, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1262031661);
        int i3 = 2;
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            LargeDialog(function0, Okio.composableLambda(composerImpl, 1613987932, new CreatePageKt$CreatePage$4(function0, function1, i2, 1)), composerImpl, (i2 & 14) | 48);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CreatePageKt$CreatePage$4(function0, function1, i, i3);
    }

    public static final void ProfileEditor(Function0 function0, UUID uuid, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-374650442);
        LargeDialog(new Function0() { // from class: com.github.kr328.clash.app.main.profiles.editor.EditorKt$ProfileEditor$1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Unit.INSTANCE;
            }
        }, Okio.composableLambda(composerImpl, 1113880127, new EditorKt$ProfileEditor$2(function0, i, uuid)), composerImpl, 54);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new EditorKt$ProfileEditor$2(function0, uuid, i);
    }

    public static final void ProfileMeasurer(Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-484504701);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ProfileKt$ProfileMeasurer$1 profileKt$ProfileMeasurer$1 = new Function0() { // from class: com.github.kr328.clash.app.main.profiles.ProfileKt$ProfileMeasurer$1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            ProfileKt$ProfileMeasurer$2 profileKt$ProfileMeasurer$2 = new Function0() { // from class: com.github.kr328.clash.app.main.profiles.ProfileKt$ProfileMeasurer$2
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            if (objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = UUID.randomUUID();
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            Instant.Companion.getClass();
            Profile(profileKt$ProfileMeasurer$1, profileKt$ProfileMeasurer$2, new Profiles.Profile((UUID) objNextSlot, new Profiles.Profile.Attributes("", Instant.DISTANT_PAST, "", ""), new Profiles.Profile.UserInfo(Instant.DISTANT_FUTURE)), true, null, composerImpl, 3638, 16);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 4);
    }

    public static final void ProxyListLayout(ProxyListLayoutState proxyListLayoutState, List list, LayoutHints layoutHints, Function3 function3, Function4 function4, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1134270641);
        LayoutKt.SubcomposeLayout(ScrollableKt.scrollable$default(proxyListLayoutState, Orientation.Vertical, false, false, null, 60), new LayoutKt$ProxyListLayout$1(list, proxyListLayoutState, layoutHints, function3, i, function4), composerImpl, 0, 0);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new LayoutKt$ProxyListLayout$1(proxyListLayoutState, list, layoutHints, function3, function4, i);
    }

    public static final void RenderVectorGroup(VectorGroup vectorGroup, Map map, Composer composer, int i, int i2) {
        int i3;
        Map map2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-446179233);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = i | (composerImpl.changed(vectorGroup) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 16;
        }
        if (i4 == 2 && (i3 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            map2 = map;
        } else {
            Map map3 = i4 != 0 ? EmptyMap.INSTANCE : map;
            for (VectorNode vectorNode : vectorGroup.children) {
                if (vectorNode instanceof VectorPath) {
                    composerImpl.startReplaceableGroup(-326285735);
                    VectorPath vectorPath = (VectorPath) vectorNode;
                    _UtilKt.m651Path9cdaXJ4(vectorPath.pathData, vectorPath.pathFillType, vectorPath.name, vectorPath.fill, Float.valueOf(vectorPath.fillAlpha).floatValue(), vectorPath.stroke, Float.valueOf(vectorPath.strokeAlpha).floatValue(), Float.valueOf(vectorPath.strokeLineWidth).floatValue(), vectorPath.strokeLineCap, vectorPath.strokeLineJoin, vectorPath.strokeLineMiter, Float.valueOf(vectorPath.trimPathStart).floatValue(), Float.valueOf(vectorPath.trimPathEnd).floatValue(), Float.valueOf(vectorPath.trimPathOffset).floatValue(), composerImpl, 8, 0, 0);
                    composerImpl.end(false);
                    map3 = map3;
                } else {
                    Map map4 = map3;
                    if (vectorNode instanceof VectorGroup) {
                        composerImpl.startReplaceableGroup(-326283877);
                        VectorGroup vectorGroup2 = (VectorGroup) vectorNode;
                        map3 = map4;
                        _UtilKt.Group(vectorGroup2.name, Float.valueOf(vectorGroup2.rotation).floatValue(), Float.valueOf(vectorGroup2.pivotX).floatValue(), Float.valueOf(vectorGroup2.pivotY).floatValue(), Float.valueOf(vectorGroup2.scaleX).floatValue(), Float.valueOf(vectorGroup2.scaleY).floatValue(), Float.valueOf(vectorGroup2.translationX).floatValue(), Float.valueOf(vectorGroup2.translationY).floatValue(), vectorGroup2.clipPathData, Okio.composableLambda(composerImpl, 1450046638, new VectorPainter$composeVector$1(vectorNode, 9, map3)), composerImpl, 939524096, 0);
                    } else {
                        map3 = map4;
                        composerImpl.startReplaceableGroup(-326282407);
                    }
                    composerImpl.end(false);
                }
            }
            map2 = map3;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new LayoutKt$SubpageLayout$1$2$1(vectorGroup, map2, i, i2, 1);
    }

    public static final void RunningStatus(com.github.kr328.clash.app.main.overview.ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(376270235);
        String str = null;
        MutableState mutableStateCollectAsStateOnVisible = collectAsStateOnVisible(viewModel.appStatus, AppStatus.Idle.INSTANCE$3, null, composerImpl, 2);
        composerImpl.startReplaceableGroup(-483455358);
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        _UtilKt.m647FilledBlockdjqsMU(null, 0.0f, 0.0f, Okio.composableLambda(composerImpl, -820929400, new GeneralKt.AnonymousClass1(viewModel, mutableStateCollectAsStateOnVisible)), composerImpl, 3072, 7);
        AppStatus appStatus = (AppStatus) mutableStateCollectAsStateOnVisible.getValue();
        boolean zAreEqual = UnsignedKt.areEqual(appStatus, AppStatus.Idle.INSTANCE);
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (zAreEqual) {
            I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1069385334, composerImpl, 1107122273, 1157296644);
            boolean zChanged = composerImpl.changed(i18nImplM);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == artificialStackFrames) {
                objNextSlot = i18nImplM.RES.getString(R.string.i18n_overview_status_tips_idle);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            str = (String) objNextSlot;
            composerImpl.end(false);
        } else if (UnsignedKt.areEqual(appStatus, AppStatus.Idle.INSTANCE$1)) {
            I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1069385399, composerImpl, -1620323542, 1157296644);
            boolean zChanged2 = composerImpl.changed(i18nImplM2);
            Object objNextSlot2 = composerImpl.nextSlot();
            if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_overview_status_tips_no_profile);
                composerImpl.updateValue(objNextSlot2);
            }
            composerImpl.end(false);
            str = (String) objNextSlot2;
            composerImpl.end(false);
        } else {
            composerImpl.startReplaceableGroup(-1208789975);
        }
        composerImpl.end(false);
        _UtilKt.AnimatedVisibility(columnScopeInstance, str != null, (Modifier) null, (EnterTransitionImpl) null, (ExitTransitionImpl) null, (String) null, Okio.composableLambda(composerImpl, -351897459, new LayoutKt.AnonymousClass1(7, str)), composerImpl, 1572870, 30);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new GeneralKt.AnonymousClass2(viewModel, i, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX INFO: renamed from: SelectionHandle-8fL75-g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m551SelectionHandle8fL75g(long r18, boolean r20, androidx.compose.ui.text.style.ResolvedTextDirection r21, boolean r22, androidx.compose.ui.Modifier r23, kotlin.jvm.functions.Function2 r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.m551SelectionHandle8fL75g(long, boolean, androidx.compose.ui.text.style.ResolvedTextDirection, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public static final void SimpleLayout(Modifier modifier, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-2105228848);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.Companion.$$INSTANCE;
            }
            SimpleLayoutKt$SimpleLayout$1 simpleLayoutKt$SimpleLayout$1 = new MeasurePolicy() { // from class: androidx.compose.foundation.text.selection.SimpleLayoutKt$SimpleLayout$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
                    ArrayList arrayList = new ArrayList(list.size());
                    int size = list.size();
                    Integer numValueOf = 0;
                    for (int i5 = 0; i5 < size; i5++) {
                        arrayList.add(((Measurable) list.get(i5)).mo333measureBRTryo0(j));
                    }
                    int size2 = arrayList.size();
                    Integer numValueOf2 = numValueOf;
                    for (int i6 = 0; i6 < size2; i6++) {
                        numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((Placeable) arrayList.get(i6)).width));
                    }
                    int iIntValue = numValueOf2.intValue();
                    int size3 = arrayList.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((Placeable) arrayList.get(i7)).height));
                    }
                    return measureScope.layout(iIntValue, numValueOf.intValue(), EmptyMap.INSTANCE, new RootMeasurePolicy$measure$4(5, arrayList));
                }
            };
            composerImpl.startReplaceableGroup(-1323940314);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifier);
            int i5 = (((((i3 << 3) & 112) | ((i3 >> 3) & 14)) << 9) & 7168) | 6;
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
            _UtilKt.m659setimpl(composerImpl, simpleLayoutKt$SimpleLayout$1, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _UtilKt.m659setimpl(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
            _BOUNDARY$$ExternalSyntheticOutline0.m((i5 >> 3) & 112, composableLambdaImplMaterializerOf, new SkippableUpdater(composerImpl), composerImpl, 2058660585);
            function2.invoke(composerImpl, Integer.valueOf((i5 >> 9) & 14));
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
        }
        Modifier modifier2 = modifier;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new WarningKt$Warning$2(modifier2, function2, i, i2, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SnackbarHost(androidx.compose.material3.SnackbarHostState r12, androidx.compose.ui.Modifier r13, kotlin.jvm.functions.Function3 r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
        /*
            r1 = r12
            r4 = r16
            r0 = r15
            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
            r2 = 464178177(0x1baacc01, float:2.8255975E-22)
            r0.startRestartGroup(r2)
            r2 = r17 & 1
            if (r2 == 0) goto L13
            r2 = r4 | 6
            goto L23
        L13:
            r2 = r4 & 14
            if (r2 != 0) goto L22
            boolean r2 = r0.changed(r12)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r4
            goto L23
        L22:
            r2 = r4
        L23:
            r3 = r17 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3c
        L2a:
            r5 = r4 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L3c
            r5 = r13
            boolean r6 = r0.changed(r13)
            if (r6 == 0) goto L38
            r6 = 32
            goto L3a
        L38:
            r6 = 16
        L3a:
            r2 = r2 | r6
            goto L3d
        L3c:
            r5 = r13
        L3d:
            r6 = r17 & 4
            if (r6 == 0) goto L44
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L56
        L44:
            r7 = r4 & 896(0x380, float:1.256E-42)
            if (r7 != 0) goto L56
            r7 = r14
            boolean r8 = r0.changed(r14)
            if (r8 == 0) goto L52
            r8 = 256(0x100, float:3.59E-43)
            goto L54
        L52:
            r8 = 128(0x80, float:1.8E-43)
        L54:
            r2 = r2 | r8
            goto L57
        L56:
            r7 = r14
        L57:
            r8 = r2 & 731(0x2db, float:1.024E-42)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L6a
            boolean r8 = r0.getSkipping()
            if (r8 != 0) goto L64
            goto L6a
        L64:
            r0.skipToGroupEnd()
            r2 = r5
            r3 = r7
            goto La7
        L6a:
            if (r3 == 0) goto L6f
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion.$$INSTANCE
            goto L70
        L6f:
            r3 = r5
        L70:
            if (r6 == 0) goto L76
            androidx.compose.runtime.internal.ComposableLambdaImpl r5 = androidx.compose.material3.ComposableSingletons$SnackbarHostKt.f4lambda1
            r11 = r5
            goto L77
        L76:
            r11 = r7
        L77:
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = r1.currentSnackbarData$delegate
            java.lang.Object r5 = r5.getValue()
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r5 = (androidx.compose.material3.SnackbarHostState.SnackbarDataImpl) r5
            androidx.compose.runtime.StaticProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.LocalAccessibilityManager
            java.lang.Object r6 = r0.consume(r6)
            androidx.compose.ui.platform.AccessibilityManager r6 = (androidx.compose.ui.platform.AccessibilityManager) r6
            androidx.compose.material3.SnackbarHostKt$SnackbarHost$1 r7 = new androidx.compose.material3.SnackbarHostKt$SnackbarHost$1
            r8 = 0
            r7.<init>(r5, r6, r8)
            kotlin.UnsignedKt.LaunchedEffect(r5, r7, r0)
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = r1.currentSnackbarData$delegate
            java.lang.Object r5 = r5.getValue()
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r5 = (androidx.compose.material3.SnackbarHostState.SnackbarDataImpl) r5
            r6 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 & 896(0x380, float:1.256E-42)
            r9 = r6 | r2
            r10 = 0
            r6 = r3
            r7 = r11
            r8 = r0
            FadeInFadeOutWithScale(r5, r6, r7, r8, r9, r10)
            r2 = r3
            r3 = r11
        La7:
            androidx.compose.runtime.RecomposeScopeImpl r7 = r0.endRestartGroup()
            if (r7 != 0) goto Lae
            goto Lbc
        Lae:
            androidx.compose.material3.SnackbarHostKt$SnackbarHost$2 r8 = new androidx.compose.material3.SnackbarHostKt$SnackbarHost$2
            r6 = 0
            r0 = r8
            r1 = r12
            r4 = r16
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.block = r8
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.SnackbarHost(androidx.compose.material3.SnackbarHostState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final long Velocity(float f, float f2) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
        int i = Velocity.$r8$clinit;
        return jFloatToIntBits;
    }

    public static final void Warning(Modifier modifier, Function2 function2, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        Modifier modifier3;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(497978962);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i4 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
            Modifier modifierClip = ClipKt.clip(modifier3, ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).extraSmall);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(Okio.m609backgroundbw27NRU$default(modifierClip, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m126getSecondary0d7_KjU()), 16, 12);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            composerImpl.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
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
            _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
            _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m118getOnSecondary0d7_KjU(), ContentColorKt.LocalContentColor)}, Okio.composableLambda(composerImpl, -1918624082, new LocalKt.AnonymousClass2(function2, i3, 9)), composerImpl, 56);
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new WarningKt$Warning$2(modifier3, function2, i, i2, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void access$BooleanText(boolean r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.access$BooleanText(boolean, androidx.compose.runtime.Composer, int):void");
    }

    public static final void access$Listener(final com.github.kr328.clash.app.main.overview.ViewModel viewModel, Listeners$Type listeners$Type, final Listeners$Listener listeners$Listener, Composer composer, int i) {
        String str;
        Object objNextSlot;
        Function1 function1;
        String str2;
        Function1 function12;
        String str3;
        Function1 function13;
        int i2;
        Function1 function14;
        String str4;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(265413691);
        int iOrdinal = listeners$Type.ordinal();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        final int i3 = 0;
        switch (iOrdinal) {
            case 0:
                composerImpl.startReplaceableGroup(-1142197376);
                Listeners$Listener.Status status = listeners$Listener.status;
                Listeners$Listener.Status.VPN vpn = status instanceof Listeners$Listener.Status.VPN ? (Listeners$Listener.Status.VPN) status : null;
                if (((vpn == null || !vpn.hasChanges) ? 0 : 1) == 0) {
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142197178, composerImpl, -1713243417, 1157296644);
                    boolean zChanged = composerImpl.changed(i18nImplM);
                    Object objNextSlot2 = composerImpl.nextSlot();
                    if (zChanged || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = i18nImplM.RES.getString(R.string.i18n_overview_listeners_types_vpn);
                        composerImpl.updateValue(objNextSlot2);
                    }
                    composerImpl.end(false);
                    str = (String) objNextSlot2;
                    composerImpl.end(false);
                } else {
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142197100, composerImpl, 52921554, 1157296644);
                    boolean zChanged2 = composerImpl.changed(i18nImplM2);
                    Object objNextSlot3 = composerImpl.nextSlot();
                    if (zChanged2 || objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = i18nImplM2.RES.getString(R.string.i18n_overview_listeners_types_vpn_changed);
                        composerImpl.updateValue(objNextSlot3);
                    }
                    composerImpl.end(false);
                    str = (String) objNextSlot3;
                    composerImpl.end(false);
                }
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged3 = composerImpl.changed(listeners$Listener);
                objNextSlot = composerImpl.nextSlot();
                if (zChanged3 || objNextSlot == artificialStackFrames) {
                    function1 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i3) {
                                case 0:
                                    invoke((StatusScope) obj);
                                    break;
                                case 1:
                                    invoke((StatusScope) obj);
                                    break;
                                case 2:
                                    invoke((StatusScope) obj);
                                    break;
                                case 3:
                                    invoke((StatusScope) obj);
                                    break;
                                case 4:
                                    invoke((StatusScope) obj);
                                    break;
                                default:
                                    invoke((StatusScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(StatusScope statusScope) {
                            int i4 = i3;
                            int i5 = 1;
                            Listeners$Listener listeners$Listener2 = listeners$Listener;
                            switch (i4) {
                                case 0:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.VPN) {
                                        StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                        impl.item(ComposableSingletons$ListenersKt.f31lambda1, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, i5), true, 1340212562));
                                        impl.item(ComposableSingletons$ListenersKt.f41lambda2, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 2), true, -793512133));
                                    }
                                    break;
                                case 1:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.SystemProxy) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f42lambda3, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 3), true, -1618729975));
                                    }
                                    break;
                                case 2:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TUN) {
                                        StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                        impl2.item(ComposableSingletons$ListenersKt.f43lambda4, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 4), true, 1852555850));
                                        impl2.item(ComposableSingletons$ListenersKt.f44lambda5, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 5), true, 42524147));
                                        impl2.item(ComposableSingletons$ListenersKt.f45lambda6, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 6), true, -2141751790));
                                        impl2.item(ComposableSingletons$ListenersKt.f46lambda7, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 7), true, -31060431));
                                    }
                                    break;
                                case 3:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.HTTPSocks5) {
                                        StatusScope.Impl impl3 = (StatusScope.Impl) statusScope;
                                        impl3.item(ComposableSingletons$ListenersKt.f34lambda12, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 10), true, 205192908));
                                        impl3.item(ComposableSingletons$ListenersKt.f35lambda13, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 11), true, -1604838795));
                                    }
                                    break;
                                case 4:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.Redirect) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f36lambda14, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 12), true, -618488563));
                                    }
                                    break;
                                default:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TransProxy) {
                                        StatusScope.Impl impl4 = (StatusScope.Impl) statusScope;
                                        impl4.item(ComposableSingletons$ListenersKt.f37lambda15, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 13), true, -1442170034));
                                        impl4.item(ComposableSingletons$ListenersKt.f38lambda16, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 14), true, 1042765559));
                                    }
                                    break;
                            }
                        }
                    };
                    objNextSlot = function1;
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                function12 = (Function1) objNextSlot;
                str2 = str;
                i2 = (i & 112) | 8 | (i & 896);
                function14 = function12;
                str4 = str2;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            case 1:
                I18nImpl i18nImplM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142196505, composerImpl, -1199624223, 1157296644);
                boolean zChanged4 = composerImpl.changed(i18nImplM3);
                Object objNextSlot4 = composerImpl.nextSlot();
                if (zChanged4 || objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = i18nImplM3.RES.getString(R.string.i18n_overview_listeners_types_system_proxy);
                    composerImpl.updateValue(objNextSlot4);
                }
                composerImpl.end(false);
                str2 = (String) objNextSlot4;
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged5 = composerImpl.changed(listeners$Listener);
                Object objNextSlot5 = composerImpl.nextSlot();
                if (zChanged5 || objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i) {
                                case 0:
                                    invoke((StatusScope) obj);
                                    break;
                                case 1:
                                    invoke((StatusScope) obj);
                                    break;
                                case 2:
                                    invoke((StatusScope) obj);
                                    break;
                                case 3:
                                    invoke((StatusScope) obj);
                                    break;
                                case 4:
                                    invoke((StatusScope) obj);
                                    break;
                                default:
                                    invoke((StatusScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(StatusScope statusScope) {
                            int i4 = i;
                            int i5 = 1;
                            Listeners$Listener listeners$Listener2 = listeners$Listener;
                            switch (i4) {
                                case 0:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.VPN) {
                                        StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                        impl.item(ComposableSingletons$ListenersKt.f31lambda1, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, i5), true, 1340212562));
                                        impl.item(ComposableSingletons$ListenersKt.f41lambda2, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 2), true, -793512133));
                                    }
                                    break;
                                case 1:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.SystemProxy) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f42lambda3, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 3), true, -1618729975));
                                    }
                                    break;
                                case 2:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TUN) {
                                        StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                        impl2.item(ComposableSingletons$ListenersKt.f43lambda4, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 4), true, 1852555850));
                                        impl2.item(ComposableSingletons$ListenersKt.f44lambda5, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 5), true, 42524147));
                                        impl2.item(ComposableSingletons$ListenersKt.f45lambda6, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 6), true, -2141751790));
                                        impl2.item(ComposableSingletons$ListenersKt.f46lambda7, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 7), true, -31060431));
                                    }
                                    break;
                                case 3:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.HTTPSocks5) {
                                        StatusScope.Impl impl3 = (StatusScope.Impl) statusScope;
                                        impl3.item(ComposableSingletons$ListenersKt.f34lambda12, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 10), true, 205192908));
                                        impl3.item(ComposableSingletons$ListenersKt.f35lambda13, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 11), true, -1604838795));
                                    }
                                    break;
                                case 4:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.Redirect) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f36lambda14, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 12), true, -618488563));
                                    }
                                    break;
                                default:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TransProxy) {
                                        StatusScope.Impl impl4 = (StatusScope.Impl) statusScope;
                                        impl4.item(ComposableSingletons$ListenersKt.f37lambda15, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 13), true, -1442170034));
                                        impl4.item(ComposableSingletons$ListenersKt.f38lambda16, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 14), true, 1042765559));
                                    }
                                    break;
                            }
                        }
                    };
                    composerImpl.updateValue(objNextSlot5);
                }
                composerImpl.end(false);
                function12 = (Function1) objNextSlot5;
                i2 = (i & 112) | 8 | (i & 896);
                function14 = function12;
                str4 = str2;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            case 2:
                I18nImpl i18nImplM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142196018, composerImpl, -463566162, 1157296644);
                boolean zChanged6 = composerImpl.changed(i18nImplM4);
                Object objNextSlot6 = composerImpl.nextSlot();
                if (zChanged6 || objNextSlot6 == artificialStackFrames) {
                    objNextSlot6 = i18nImplM4.RES.getString(R.string.i18n_overview_listeners_types_tun);
                    composerImpl.updateValue(objNextSlot6);
                }
                composerImpl.end(false);
                str = (String) objNextSlot6;
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged7 = composerImpl.changed(listeners$Listener);
                objNextSlot = composerImpl.nextSlot();
                if (zChanged7 || objNextSlot == artificialStackFrames) {
                    final int i4 = 2;
                    function1 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i4) {
                                case 0:
                                    invoke((StatusScope) obj);
                                    break;
                                case 1:
                                    invoke((StatusScope) obj);
                                    break;
                                case 2:
                                    invoke((StatusScope) obj);
                                    break;
                                case 3:
                                    invoke((StatusScope) obj);
                                    break;
                                case 4:
                                    invoke((StatusScope) obj);
                                    break;
                                default:
                                    invoke((StatusScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(StatusScope statusScope) {
                            int i42 = i4;
                            int i5 = 1;
                            Listeners$Listener listeners$Listener2 = listeners$Listener;
                            switch (i42) {
                                case 0:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.VPN) {
                                        StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                        impl.item(ComposableSingletons$ListenersKt.f31lambda1, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, i5), true, 1340212562));
                                        impl.item(ComposableSingletons$ListenersKt.f41lambda2, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 2), true, -793512133));
                                    }
                                    break;
                                case 1:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.SystemProxy) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f42lambda3, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 3), true, -1618729975));
                                    }
                                    break;
                                case 2:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TUN) {
                                        StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                        impl2.item(ComposableSingletons$ListenersKt.f43lambda4, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 4), true, 1852555850));
                                        impl2.item(ComposableSingletons$ListenersKt.f44lambda5, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 5), true, 42524147));
                                        impl2.item(ComposableSingletons$ListenersKt.f45lambda6, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 6), true, -2141751790));
                                        impl2.item(ComposableSingletons$ListenersKt.f46lambda7, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 7), true, -31060431));
                                    }
                                    break;
                                case 3:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.HTTPSocks5) {
                                        StatusScope.Impl impl3 = (StatusScope.Impl) statusScope;
                                        impl3.item(ComposableSingletons$ListenersKt.f34lambda12, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 10), true, 205192908));
                                        impl3.item(ComposableSingletons$ListenersKt.f35lambda13, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 11), true, -1604838795));
                                    }
                                    break;
                                case 4:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.Redirect) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f36lambda14, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 12), true, -618488563));
                                    }
                                    break;
                                default:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TransProxy) {
                                        StatusScope.Impl impl4 = (StatusScope.Impl) statusScope;
                                        impl4.item(ComposableSingletons$ListenersKt.f37lambda15, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 13), true, -1442170034));
                                        impl4.item(ComposableSingletons$ListenersKt.f38lambda16, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 14), true, 1042765559));
                                    }
                                    break;
                            }
                        }
                    };
                    objNextSlot = function1;
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                function12 = (Function1) objNextSlot;
                str2 = str;
                i2 = (i & 112) | 8 | (i & 896);
                function14 = function12;
                str4 = str2;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            case 3:
                I18nImpl i18nImplM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142194860, composerImpl, 286372882, 1157296644);
                boolean zChanged8 = composerImpl.changed(i18nImplM5);
                Object objNextSlot7 = composerImpl.nextSlot();
                if (zChanged8 || objNextSlot7 == artificialStackFrames) {
                    objNextSlot7 = i18nImplM5.RES.getString(R.string.i18n_overview_listeners_types_dns);
                    composerImpl.updateValue(objNextSlot7);
                }
                composerImpl.end(false);
                str3 = (String) objNextSlot7;
                composerImpl.end(false);
                function13 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        Unit unit = Unit.INSTANCE;
                        switch (i3) {
                            case 0:
                                invoke((StatusScope) obj);
                                break;
                            default:
                                invoke((StatusScope) obj);
                                break;
                        }
                        return unit;
                    }

                    public final void invoke(StatusScope statusScope) {
                        int i5 = i3;
                        ViewModel viewModel2 = viewModel;
                        int i6 = 1;
                        Listeners$Listener listeners$Listener2 = listeners$Listener;
                        switch (i5) {
                            case 0:
                                if (listeners$Listener2.status instanceof Listeners$Listener.Status.DNS) {
                                    StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                    impl.item(ComposableSingletons$ListenersKt.f47lambda8, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 0), true, 1028874379));
                                    impl.item(ComposableSingletons$ListenersKt.f48lambda9, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 8), true, -781157324));
                                    impl.item(ComposableSingletons$ListenersKt.f32lambda10, Okio.composableLambdaInstance(new TrafficsKt$Traffics$1(viewModel2, i6), true, 1329534035));
                                    impl.item(ComposableSingletons$ListenersKt.f33lambda11, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 9), true, -854741902));
                                }
                                break;
                            default:
                                if (listeners$Listener2.status instanceof Listeners$Listener.Status.ExternalController) {
                                    StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                    impl2.item(ComposableSingletons$ListenersKt.f39lambda17, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 15), true, 2029115791));
                                    impl2.item(ComposableSingletons$ListenersKt.f40lambda18, Okio.composableLambdaInstance(new VectorPainter$composeVector$1(listeners$Listener2, 12, viewModel2), true, 219084088));
                                }
                                break;
                        }
                    }

                    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$4$1, reason: invalid class name */
                    public final class AnonymousClass1 extends Lambda implements Function2 {
                        public final /* synthetic */ Listeners$Listener $listener;
                        public final /* synthetic */ int $r8$classId;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public /* synthetic */ AnonymousClass1(Listeners$Listener listeners$Listener, int i) {
                            super(2);
                            this.$r8$classId = i;
                            this.$listener = listeners$Listener;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            Unit unit = Unit.INSTANCE;
                            switch (this.$r8$classId) {
                                case 0:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 1:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 2:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 3:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 4:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 5:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 6:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 7:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 8:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 9:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 10:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 11:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 12:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 13:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 14:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                default:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(Composer composer, int i) {
                            ComposerImpl composerImpl;
                            int i2 = this.$r8$classId;
                            Listeners$Listener listeners$Listener = this.$listener;
                            switch (i2) {
                                case 0:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                                        if (composerImpl2.getSkipping()) {
                                            composerImpl2.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.DNS) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 1:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                                        if (composerImpl3.getSkipping()) {
                                            composerImpl3.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.VPN) listeners$Listener.status).dnsHijacked, composer, 0);
                                    break;
                                case 2:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) composer;
                                        if (composerImpl4.getSkipping()) {
                                            composerImpl4.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.VPN) listeners$Listener.status).systemProxyListening, composer, 0);
                                    break;
                                case 3:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                                        if (composerImpl5.getSkipping()) {
                                            composerImpl5.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.SystemProxy) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 4:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl6 = (ComposerImpl) composer;
                                        if (composerImpl6.getSkipping()) {
                                            composerImpl6.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.TUN) listeners$Listener.status).address, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 5:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl7 = (ComposerImpl) composer;
                                        if (composerImpl7.getSkipping()) {
                                            composerImpl7.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.TUN) listeners$Listener.status).routeInserted, composer, 0);
                                    break;
                                case 6:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl8 = (ComposerImpl) composer;
                                        if (composerImpl8.getSkipping()) {
                                            composerImpl8.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.TUN) listeners$Listener.status).dnsHijacked, composer, 0);
                                    break;
                                case 7:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl9 = (ComposerImpl) composer;
                                        if (composerImpl9.getSkipping()) {
                                            composerImpl9.skipToGroupEnd();
                                        }
                                    }
                                    if (FeaturesKt.isAutoRedirSupported) {
                                        composerImpl = (ComposerImpl) composer;
                                        composerImpl.startReplaceableGroup(861410312);
                                        ResultKt.access$BooleanText(((Listeners$Listener.Status.TUN) listeners$Listener.status).boosted, composerImpl, 0);
                                    } else {
                                        composerImpl = (ComposerImpl) composer;
                                        I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 861410410, composerImpl, -461852381, 1157296644);
                                        boolean zChanged = composerImpl.changed(i18nImplM);
                                        Object objNextSlot = composerImpl.nextSlot();
                                        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                                            objNextSlot = i18nImplM.RES.getString(R.string.i18n_overview_listeners_field_values_unsupported);
                                            composerImpl.updateValue(objNextSlot);
                                        }
                                        composerImpl.end(false);
                                        composerImpl.end(false);
                                        androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                                    }
                                    composerImpl.end(false);
                                    break;
                                case 8:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl10 = (ComposerImpl) composer;
                                        if (composerImpl10.getSkipping()) {
                                            composerImpl10.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.DNS) listeners$Listener.status).ipv6, composer, 0);
                                    break;
                                case 9:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl11 = (ComposerImpl) composer;
                                        if (composerImpl11.getSkipping()) {
                                            composerImpl11.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.DNS) listeners$Listener.status).useHosts, composer, 0);
                                    break;
                                case 10:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl12 = (ComposerImpl) composer;
                                        if (composerImpl12.getSkipping()) {
                                            composerImpl12.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.HTTPSocks5) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 11:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl13 = (ComposerImpl) composer;
                                        if (composerImpl13.getSkipping()) {
                                            composerImpl13.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(!((Listeners$Listener.Status.HTTPSocks5) listeners$Listener.status).users.isEmpty(), composer, 0);
                                    break;
                                case 12:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl14 = (ComposerImpl) composer;
                                        if (composerImpl14.getSkipping()) {
                                            composerImpl14.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.Redirect) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 13:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl15 = (ComposerImpl) composer;
                                        if (composerImpl15.getSkipping()) {
                                            composerImpl15.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.TransProxy) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 14:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl16 = (ComposerImpl) composer;
                                        if (composerImpl16.getSkipping()) {
                                            composerImpl16.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.TransProxy) listeners$Listener.status).udp, composer, 0);
                                    break;
                                default:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl17 = (ComposerImpl) composer;
                                        if (composerImpl17.getSkipping()) {
                                            composerImpl17.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.ExternalController) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                            }
                        }
                    }
                };
                i2 = (i & 112) | 8 | (i & 896);
                str4 = str3;
                function14 = function13;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            case 4:
                I18nImpl i18nImplM6 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142193891, composerImpl, 887332950, 1157296644);
                boolean zChanged9 = composerImpl.changed(i18nImplM6);
                Object objNextSlot8 = composerImpl.nextSlot();
                if (zChanged9 || objNextSlot8 == artificialStackFrames) {
                    objNextSlot8 = i18nImplM6.RES.getString(R.string.i18n_overview_listeners_types_http_and_socks5);
                    composerImpl.updateValue(objNextSlot8);
                }
                composerImpl.end(false);
                str = (String) objNextSlot8;
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged10 = composerImpl.changed(listeners$Listener);
                objNextSlot = composerImpl.nextSlot();
                if (zChanged10 || objNextSlot == artificialStackFrames) {
                    final int i5 = 3;
                    function1 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i5) {
                                case 0:
                                    invoke((StatusScope) obj);
                                    break;
                                case 1:
                                    invoke((StatusScope) obj);
                                    break;
                                case 2:
                                    invoke((StatusScope) obj);
                                    break;
                                case 3:
                                    invoke((StatusScope) obj);
                                    break;
                                case 4:
                                    invoke((StatusScope) obj);
                                    break;
                                default:
                                    invoke((StatusScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(StatusScope statusScope) {
                            int i42 = i5;
                            int i52 = 1;
                            Listeners$Listener listeners$Listener2 = listeners$Listener;
                            switch (i42) {
                                case 0:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.VPN) {
                                        StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                        impl.item(ComposableSingletons$ListenersKt.f31lambda1, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, i52), true, 1340212562));
                                        impl.item(ComposableSingletons$ListenersKt.f41lambda2, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 2), true, -793512133));
                                    }
                                    break;
                                case 1:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.SystemProxy) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f42lambda3, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 3), true, -1618729975));
                                    }
                                    break;
                                case 2:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TUN) {
                                        StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                        impl2.item(ComposableSingletons$ListenersKt.f43lambda4, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 4), true, 1852555850));
                                        impl2.item(ComposableSingletons$ListenersKt.f44lambda5, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 5), true, 42524147));
                                        impl2.item(ComposableSingletons$ListenersKt.f45lambda6, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 6), true, -2141751790));
                                        impl2.item(ComposableSingletons$ListenersKt.f46lambda7, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 7), true, -31060431));
                                    }
                                    break;
                                case 3:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.HTTPSocks5) {
                                        StatusScope.Impl impl3 = (StatusScope.Impl) statusScope;
                                        impl3.item(ComposableSingletons$ListenersKt.f34lambda12, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 10), true, 205192908));
                                        impl3.item(ComposableSingletons$ListenersKt.f35lambda13, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 11), true, -1604838795));
                                    }
                                    break;
                                case 4:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.Redirect) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f36lambda14, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 12), true, -618488563));
                                    }
                                    break;
                                default:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TransProxy) {
                                        StatusScope.Impl impl4 = (StatusScope.Impl) statusScope;
                                        impl4.item(ComposableSingletons$ListenersKt.f37lambda15, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 13), true, -1442170034));
                                        impl4.item(ComposableSingletons$ListenersKt.f38lambda16, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 14), true, 1042765559));
                                    }
                                    break;
                            }
                        }
                    };
                    objNextSlot = function1;
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                function12 = (Function1) objNextSlot;
                str2 = str;
                i2 = (i & 112) | 8 | (i & 896);
                function14 = function12;
                str4 = str2;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            case 5:
                I18nImpl i18nImplM7 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142193221, composerImpl, -1973134941, 1157296644);
                boolean zChanged11 = composerImpl.changed(i18nImplM7);
                Object objNextSlot9 = composerImpl.nextSlot();
                if (zChanged11 || objNextSlot9 == artificialStackFrames) {
                    objNextSlot9 = i18nImplM7.RES.getString(R.string.i18n_overview_listeners_types_redirect);
                    composerImpl.updateValue(objNextSlot9);
                }
                composerImpl.end(false);
                str = (String) objNextSlot9;
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged12 = composerImpl.changed(listeners$Listener);
                objNextSlot = composerImpl.nextSlot();
                if (zChanged12 || objNextSlot == artificialStackFrames) {
                    final int i6 = 4;
                    function1 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i6) {
                                case 0:
                                    invoke((StatusScope) obj);
                                    break;
                                case 1:
                                    invoke((StatusScope) obj);
                                    break;
                                case 2:
                                    invoke((StatusScope) obj);
                                    break;
                                case 3:
                                    invoke((StatusScope) obj);
                                    break;
                                case 4:
                                    invoke((StatusScope) obj);
                                    break;
                                default:
                                    invoke((StatusScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(StatusScope statusScope) {
                            int i42 = i6;
                            int i52 = 1;
                            Listeners$Listener listeners$Listener2 = listeners$Listener;
                            switch (i42) {
                                case 0:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.VPN) {
                                        StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                        impl.item(ComposableSingletons$ListenersKt.f31lambda1, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, i52), true, 1340212562));
                                        impl.item(ComposableSingletons$ListenersKt.f41lambda2, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 2), true, -793512133));
                                    }
                                    break;
                                case 1:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.SystemProxy) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f42lambda3, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 3), true, -1618729975));
                                    }
                                    break;
                                case 2:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TUN) {
                                        StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                        impl2.item(ComposableSingletons$ListenersKt.f43lambda4, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 4), true, 1852555850));
                                        impl2.item(ComposableSingletons$ListenersKt.f44lambda5, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 5), true, 42524147));
                                        impl2.item(ComposableSingletons$ListenersKt.f45lambda6, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 6), true, -2141751790));
                                        impl2.item(ComposableSingletons$ListenersKt.f46lambda7, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 7), true, -31060431));
                                    }
                                    break;
                                case 3:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.HTTPSocks5) {
                                        StatusScope.Impl impl3 = (StatusScope.Impl) statusScope;
                                        impl3.item(ComposableSingletons$ListenersKt.f34lambda12, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 10), true, 205192908));
                                        impl3.item(ComposableSingletons$ListenersKt.f35lambda13, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 11), true, -1604838795));
                                    }
                                    break;
                                case 4:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.Redirect) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f36lambda14, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 12), true, -618488563));
                                    }
                                    break;
                                default:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TransProxy) {
                                        StatusScope.Impl impl4 = (StatusScope.Impl) statusScope;
                                        impl4.item(ComposableSingletons$ListenersKt.f37lambda15, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 13), true, -1442170034));
                                        impl4.item(ComposableSingletons$ListenersKt.f38lambda16, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 14), true, 1042765559));
                                    }
                                    break;
                            }
                        }
                    };
                    objNextSlot = function1;
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                function12 = (Function1) objNextSlot;
                str2 = str;
                i2 = (i & 112) | 8 | (i & 896);
                function14 = function12;
                str4 = str2;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            case 6:
                I18nImpl i18nImplM8 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142192734, composerImpl, 1668010115, 1157296644);
                boolean zChanged13 = composerImpl.changed(i18nImplM8);
                Object objNextSlot10 = composerImpl.nextSlot();
                if (zChanged13 || objNextSlot10 == artificialStackFrames) {
                    objNextSlot10 = i18nImplM8.RES.getString(R.string.i18n_overview_listeners_types_transport_proxy);
                    composerImpl.updateValue(objNextSlot10);
                }
                composerImpl.end(false);
                str = (String) objNextSlot10;
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged14 = composerImpl.changed(listeners$Listener);
                objNextSlot = composerImpl.nextSlot();
                if (zChanged14 || objNextSlot == artificialStackFrames) {
                    final int i7 = 5;
                    function1 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i7) {
                                case 0:
                                    invoke((StatusScope) obj);
                                    break;
                                case 1:
                                    invoke((StatusScope) obj);
                                    break;
                                case 2:
                                    invoke((StatusScope) obj);
                                    break;
                                case 3:
                                    invoke((StatusScope) obj);
                                    break;
                                case 4:
                                    invoke((StatusScope) obj);
                                    break;
                                default:
                                    invoke((StatusScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(StatusScope statusScope) {
                            int i42 = i7;
                            int i52 = 1;
                            Listeners$Listener listeners$Listener2 = listeners$Listener;
                            switch (i42) {
                                case 0:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.VPN) {
                                        StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                        impl.item(ComposableSingletons$ListenersKt.f31lambda1, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, i52), true, 1340212562));
                                        impl.item(ComposableSingletons$ListenersKt.f41lambda2, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 2), true, -793512133));
                                    }
                                    break;
                                case 1:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.SystemProxy) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f42lambda3, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 3), true, -1618729975));
                                    }
                                    break;
                                case 2:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TUN) {
                                        StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                        impl2.item(ComposableSingletons$ListenersKt.f43lambda4, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 4), true, 1852555850));
                                        impl2.item(ComposableSingletons$ListenersKt.f44lambda5, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 5), true, 42524147));
                                        impl2.item(ComposableSingletons$ListenersKt.f45lambda6, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 6), true, -2141751790));
                                        impl2.item(ComposableSingletons$ListenersKt.f46lambda7, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 7), true, -31060431));
                                    }
                                    break;
                                case 3:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.HTTPSocks5) {
                                        StatusScope.Impl impl3 = (StatusScope.Impl) statusScope;
                                        impl3.item(ComposableSingletons$ListenersKt.f34lambda12, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 10), true, 205192908));
                                        impl3.item(ComposableSingletons$ListenersKt.f35lambda13, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 11), true, -1604838795));
                                    }
                                    break;
                                case 4:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.Redirect) {
                                        ((StatusScope.Impl) statusScope).item(ComposableSingletons$ListenersKt.f36lambda14, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 12), true, -618488563));
                                    }
                                    break;
                                default:
                                    if (listeners$Listener2.status instanceof Listeners$Listener.Status.TransProxy) {
                                        StatusScope.Impl impl4 = (StatusScope.Impl) statusScope;
                                        impl4.item(ComposableSingletons$ListenersKt.f37lambda15, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 13), true, -1442170034));
                                        impl4.item(ComposableSingletons$ListenersKt.f38lambda16, Okio.composableLambdaInstance(new ListenersKt$Listener$4.AnonymousClass1(listeners$Listener2, 14), true, 1042765559));
                                    }
                                    break;
                            }
                        }
                    };
                    objNextSlot = function1;
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                function12 = (Function1) objNextSlot;
                str2 = str;
                i2 = (i & 112) | 8 | (i & 896);
                function14 = function12;
                str4 = str2;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            case 7:
                I18nImpl i18nImplM9 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1142192078, composerImpl, 269593547, 1157296644);
                boolean zChanged15 = composerImpl.changed(i18nImplM9);
                Object objNextSlot11 = composerImpl.nextSlot();
                if (zChanged15 || objNextSlot11 == artificialStackFrames) {
                    objNextSlot11 = i18nImplM9.RES.getString(R.string.i18n_overview_listeners_types_external_controller);
                    composerImpl.updateValue(objNextSlot11);
                }
                composerImpl.end(false);
                str3 = (String) objNextSlot11;
                composerImpl.end(false);
                function13 = new Function1() { // from class: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                invoke((StatusScope) obj);
                                break;
                            default:
                                invoke((StatusScope) obj);
                                break;
                        }
                        return unit;
                    }

                    public final void invoke(StatusScope statusScope) {
                        int i52 = i;
                        ViewModel viewModel2 = viewModel;
                        int i62 = 1;
                        Listeners$Listener listeners$Listener2 = listeners$Listener;
                        switch (i52) {
                            case 0:
                                if (listeners$Listener2.status instanceof Listeners$Listener.Status.DNS) {
                                    StatusScope.Impl impl = (StatusScope.Impl) statusScope;
                                    impl.item(ComposableSingletons$ListenersKt.f47lambda8, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 0), true, 1028874379));
                                    impl.item(ComposableSingletons$ListenersKt.f48lambda9, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 8), true, -781157324));
                                    impl.item(ComposableSingletons$ListenersKt.f32lambda10, Okio.composableLambdaInstance(new TrafficsKt$Traffics$1(viewModel2, i62), true, 1329534035));
                                    impl.item(ComposableSingletons$ListenersKt.f33lambda11, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 9), true, -854741902));
                                }
                                break;
                            default:
                                if (listeners$Listener2.status instanceof Listeners$Listener.Status.ExternalController) {
                                    StatusScope.Impl impl2 = (StatusScope.Impl) statusScope;
                                    impl2.item(ComposableSingletons$ListenersKt.f39lambda17, Okio.composableLambdaInstance(new AnonymousClass1(listeners$Listener2, 15), true, 2029115791));
                                    impl2.item(ComposableSingletons$ListenersKt.f40lambda18, Okio.composableLambdaInstance(new VectorPainter$composeVector$1(listeners$Listener2, 12, viewModel2), true, 219084088));
                                }
                                break;
                        }
                    }

                    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.overview.ListenersKt$Listener$4$1, reason: invalid class name */
                    public final class AnonymousClass1 extends Lambda implements Function2 {
                        public final /* synthetic */ Listeners$Listener $listener;
                        public final /* synthetic */ int $r8$classId;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public /* synthetic */ AnonymousClass1(Listeners$Listener listeners$Listener, int i) {
                            super(2);
                            this.$r8$classId = i;
                            this.$listener = listeners$Listener;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            Unit unit = Unit.INSTANCE;
                            switch (this.$r8$classId) {
                                case 0:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 1:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 2:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 3:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 4:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 5:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 6:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 7:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 8:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 9:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 10:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 11:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 12:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 13:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                case 14:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                                default:
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(Composer composer, int i) {
                            ComposerImpl composerImpl;
                            int i2 = this.$r8$classId;
                            Listeners$Listener listeners$Listener = this.$listener;
                            switch (i2) {
                                case 0:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                                        if (composerImpl2.getSkipping()) {
                                            composerImpl2.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.DNS) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 1:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                                        if (composerImpl3.getSkipping()) {
                                            composerImpl3.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.VPN) listeners$Listener.status).dnsHijacked, composer, 0);
                                    break;
                                case 2:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) composer;
                                        if (composerImpl4.getSkipping()) {
                                            composerImpl4.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.VPN) listeners$Listener.status).systemProxyListening, composer, 0);
                                    break;
                                case 3:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                                        if (composerImpl5.getSkipping()) {
                                            composerImpl5.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.SystemProxy) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 4:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl6 = (ComposerImpl) composer;
                                        if (composerImpl6.getSkipping()) {
                                            composerImpl6.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.TUN) listeners$Listener.status).address, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 5:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl7 = (ComposerImpl) composer;
                                        if (composerImpl7.getSkipping()) {
                                            composerImpl7.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.TUN) listeners$Listener.status).routeInserted, composer, 0);
                                    break;
                                case 6:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl8 = (ComposerImpl) composer;
                                        if (composerImpl8.getSkipping()) {
                                            composerImpl8.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.TUN) listeners$Listener.status).dnsHijacked, composer, 0);
                                    break;
                                case 7:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl9 = (ComposerImpl) composer;
                                        if (composerImpl9.getSkipping()) {
                                            composerImpl9.skipToGroupEnd();
                                        }
                                    }
                                    if (FeaturesKt.isAutoRedirSupported) {
                                        composerImpl = (ComposerImpl) composer;
                                        composerImpl.startReplaceableGroup(861410312);
                                        ResultKt.access$BooleanText(((Listeners$Listener.Status.TUN) listeners$Listener.status).boosted, composerImpl, 0);
                                    } else {
                                        composerImpl = (ComposerImpl) composer;
                                        I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 861410410, composerImpl, -461852381, 1157296644);
                                        boolean zChanged = composerImpl.changed(i18nImplM);
                                        Object objNextSlot = composerImpl.nextSlot();
                                        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                                            objNextSlot = i18nImplM.RES.getString(R.string.i18n_overview_listeners_field_values_unsupported);
                                            composerImpl.updateValue(objNextSlot);
                                        }
                                        composerImpl.end(false);
                                        composerImpl.end(false);
                                        androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                                    }
                                    composerImpl.end(false);
                                    break;
                                case 8:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl10 = (ComposerImpl) composer;
                                        if (composerImpl10.getSkipping()) {
                                            composerImpl10.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.DNS) listeners$Listener.status).ipv6, composer, 0);
                                    break;
                                case 9:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl11 = (ComposerImpl) composer;
                                        if (composerImpl11.getSkipping()) {
                                            composerImpl11.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.DNS) listeners$Listener.status).useHosts, composer, 0);
                                    break;
                                case 10:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl12 = (ComposerImpl) composer;
                                        if (composerImpl12.getSkipping()) {
                                            composerImpl12.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.HTTPSocks5) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 11:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl13 = (ComposerImpl) composer;
                                        if (composerImpl13.getSkipping()) {
                                            composerImpl13.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(!((Listeners$Listener.Status.HTTPSocks5) listeners$Listener.status).users.isEmpty(), composer, 0);
                                    break;
                                case 12:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl14 = (ComposerImpl) composer;
                                        if (composerImpl14.getSkipping()) {
                                            composerImpl14.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.Redirect) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 13:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl15 = (ComposerImpl) composer;
                                        if (composerImpl15.getSkipping()) {
                                            composerImpl15.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.TransProxy) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                                case 14:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl16 = (ComposerImpl) composer;
                                        if (composerImpl16.getSkipping()) {
                                            composerImpl16.skipToGroupEnd();
                                        }
                                    }
                                    ResultKt.access$BooleanText(((Listeners$Listener.Status.TransProxy) listeners$Listener.status).udp, composer, 0);
                                    break;
                                default:
                                    if ((i & 11) == 2) {
                                        ComposerImpl composerImpl17 = (ComposerImpl) composer;
                                        if (composerImpl17.getSkipping()) {
                                            composerImpl17.skipToGroupEnd();
                                        }
                                    }
                                    androidx.compose.material3.TextKt.m161TextfLXpl1I(((Listeners$Listener.Status.ExternalController) listeners$Listener.status).listenAt, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                                    break;
                            }
                        }
                    }
                };
                i2 = (i & 112) | 8 | (i & 896);
                str4 = str3;
                function14 = function13;
                ListenerController(viewModel, listeners$Type, listeners$Listener, str4, function14, composerImpl, i2);
                break;
            default:
                composerImpl.startReplaceableGroup(-1142190719);
                break;
        }
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new NavigationRailKt$NavigationRail$1(viewModel, listeners$Type, listeners$Listener, i, 12);
    }

    public static final void access$ListenerStatus(Function1 function1, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(984963048);
        if ((((i & 14) == 0 ? (composerImpl.changedInstance(function1) ? 4 : 2) | i : i) & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            if (objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new StatusScope.Impl();
                composerImpl.updateValue(objNextSlot);
            }
            boolean z = false;
            composerImpl.end(false);
            StatusScope.Impl impl = (StatusScope.Impl) objNextSlot;
            impl.elements.clear();
            function1.invoke(impl);
            ArrayList arrayList = impl.elements;
            if (!arrayList.isEmpty()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                float f = 8;
                Modifier modifierM679paddingVpY3zN4$default = Sui.m679paddingVpY3zN4$default(companion, 0.0f, f, 1);
                composerImpl.startReplaceableGroup(-483455358);
                Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM679paddingVpY3zN4$default);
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
                _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
                _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585, -505651890);
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList((size / 2) + (size % 2 == 0 ? 0 : 1));
                int i2 = 0;
                while (true) {
                    if (!(i2 >= 0 && i2 < size)) {
                        break;
                    }
                    int i3 = size - i2;
                    if (2 <= i3) {
                        i3 = 2;
                    }
                    ArrayList arrayList3 = new ArrayList(i3);
                    for (int i4 = 0; i4 < i3; i4++) {
                        arrayList3.add(arrayList.get(i4 + i2));
                    }
                    arrayList2.add(arrayList3);
                    i2 += 2;
                }
                int i5 = 0;
                for (Object obj : arrayList2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        Sui.throwIndexOverflow();
                        throw null;
                    }
                    List<Pair> list = (List) obj;
                    composerImpl.startReplaceableGroup(1150067873);
                    if (i5 > 0) {
                        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
                    }
                    composerImpl.end(z);
                    FillModifier fillModifier = SizeKt.FillWholeMaxWidth;
                    composerImpl.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl);
                    composerImpl.startReplaceableGroup(-1323940314);
                    Density density2 = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                    LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                    ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(fillModifier);
                    if (!z2) {
                        _UtilKt.invalidApplier();
                        throw null;
                    }
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(shapesKt$LocalShapes$12);
                    } else {
                        composerImpl.useNode();
                    }
                    composerImpl.reusing = false;
                    _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl, density2, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerImpl.startReplaceableGroup(1150068055);
                    for (Pair pair : list) {
                        Function2 function2 = (Function2) pair.first;
                        Function2 function22 = (Function2) pair.second;
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion);
                        composerImpl.startReplaceableGroup(-483455358);
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl);
                        composerImpl.startReplaceableGroup(-1323940314);
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                        Density density3 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
                        LayoutDirection layoutDirection3 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
                        RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                        ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                        ComposeUiNode.Companion.getClass();
                        BiasAlignment.Horizontal horizontal2 = horizontal;
                        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$13 = ComposeUiNode.Companion.Constructor;
                        ComposableLambdaImpl composableLambdaImplMaterializerOf3 = LayoutKt.materializerOf(modifierWeight$default);
                        if (!z2) {
                            _UtilKt.invalidApplier();
                            throw null;
                        }
                        composerImpl.startReusableNode();
                        float f2 = f;
                        if (composerImpl.inserting) {
                            composerImpl.createNode(shapesKt$LocalShapes$13);
                        } else {
                            composerImpl.useNode();
                        }
                        composerImpl.reusing = false;
                        CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
                        _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy2, anonymousClass1);
                        CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
                        _UtilKt.m659setimpl(composerImpl, density3, anonymousClass12);
                        CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
                        _UtilKt.m659setimpl(composerImpl, layoutDirection3, anonymousClass13);
                        CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
                        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf3, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration3, anonymousClass14, composerImpl), composerImpl, 2058660585);
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = TypographyKt.LocalTypography;
                        androidx.compose.material3.TextKt.ProvideTextStyle(((Typography) composerImpl.consume(staticProvidableCompositionLocal4)).labelMedium, Okio.composableLambda(composerImpl, -500690072, new PagerKt$Pager$1$1$placeables$1$1$1(2, function2)), composerImpl, 48);
                        composerImpl.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
                        composerImpl.startReplaceableGroup(-1323940314);
                        Density density4 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                        LayoutDirection layoutDirection4 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                        ViewConfiguration viewConfiguration4 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                        ComposableLambdaImpl composableLambdaImplMaterializerOf4 = LayoutKt.materializerOf(companion);
                        if (!z2) {
                            _UtilKt.invalidApplier();
                            throw null;
                        }
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(shapesKt$LocalShapes$13);
                        } else {
                            composerImpl.useNode();
                        }
                        composerImpl.reusing = false;
                        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf4, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl, density4, anonymousClass12, composerImpl, layoutDirection4, anonymousClass13, composerImpl, viewConfiguration4, anonymousClass14, composerImpl), composerImpl, 2058660585);
                        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{androidx.compose.material3.TextKt.LocalTextStyle.provides(((Typography) composerImpl.consume(staticProvidableCompositionLocal4)).bodyMedium)}, Okio.composableLambda(composerImpl, 403498301, new PagerKt$Pager$1$1$placeables$1$1$1(3, function22)), composerImpl, 56);
                        composerImpl.end(false);
                        composerImpl.end(true);
                        composerImpl.end(false);
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, false, true, false);
                        composerImpl.end(false);
                        horizontal = horizontal2;
                        rowScopeInstance = rowScopeInstance2;
                        f = f2;
                        companion = companion;
                        z2 = z2;
                    }
                    z = false;
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, false, true, false);
                    composerImpl.end(false);
                    i5 = i6;
                }
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z, z, true, z);
                composerImpl.end(z);
            }
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new BasicKt$BasicPage$1(i, 1, function1);
    }

    public static final void access$RunAsManagerPage(ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(2010028582);
        Okio.PopupLayout(24582, 14, composerImpl, null, ComposableSingletons$LaunchingKt.f144lambda2, null, null, Okio.composableLambda(composerImpl, 1208172118, new AppKt$AppProperties$1(viewModel, 4)));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$AppProperties$2(viewModel, i, 3);
    }

    public static final void access$ShizukuManagePager(ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1179946924);
        Okio.PopupLayout(24582, 14, composerImpl, null, ComposableSingletons$LaunchingKt.f145lambda3, null, null, Okio.composableLambda(composerImpl, -604968996, new AppKt$AppProperties$1(viewModel, 5)));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$AppProperties$2(viewModel, i, 4);
    }

    public static final void access$UserInfoLine(Profiles.Profile.UserInfo userInfo, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1363993296);
        Float fValueOf = Float.valueOf(Utf8.coerceIn(((float) UnsignedKt.ulongToDouble(userInfo.upload + userInfo.download)) / ((float) UnsignedKt.ulongToDouble(userInfo.total)), 0.0f, 1.0f));
        float fFloatValue = fValueOf.floatValue();
        if (Float.isNaN(fFloatValue) || Float.isInfinite(fFloatValue)) {
            fValueOf = null;
        }
        float fFloatValue2 = ((Number) AnimateAsStateKt.animateFloatAsState(fValueOf != null ? fValueOf.floatValue() : 0.0f, null, 0.0f, null, composerImpl, 0, 30).getValue()).floatValue();
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        ProgressIndicatorKt.m143LinearProgressIndicatoreaDK9VM(fFloatValue2, SizeKt.FillWholeMaxWidth, 0L, 0L, composerImpl, 48, 12);
        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 2), composerImpl, 6);
        androidx.compose.material3.TextKt.ProvideTextStyle(((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, Okio.composableLambda(composerImpl, -1622220031, new ComposedModifierKt$materialize$result$1(10, userInfo)), composerImpl, 48);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupLayout.AnonymousClass4(i, 7, userInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void access$buildBugReport$dumpCommandShizuku(OutputStream outputStream, String... strArr) throws InterruptedException, IOException {
        int iMyPid = Process.myPid();
        ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
        ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
        int i = 1;
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptorArrCreatePipe[1];
        try {
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
            try {
                ThreadsKt$thread$thread$1 threadsKt$thread$thread$1Thread$default = Utf8.thread$default(new NodeCoordinator.AnonymousClass1(autoCloseInputStream, 25, outputStream));
                Logger.debug$default("BugReport", "Call runCommand", null, new BugReportKt$encryptPassword$1(strArr, i), 4);
                UnsignedKt.getGlobalContext().getContentResolver().call(Uri.parse("content://" + UnsignedKt.getGlobalContext().getPackageName() + ".commands"), "runCommand", FilesKt__UtilsKt.joinToString$default(strArr, " ", 62) + " >> /proc/" + iMyPid + "/fd/" + parcelFileDescriptor2.getFd(), (Bundle) null);
                UnsignedKt.closeFinally(autoCloseInputStream, null);
                UnsignedKt.closeFinally(parcelFileDescriptor2, null);
                threadsKt$thread$thread$1Thread$default.join(TimeUnit.SECONDS.toMillis(10L));
            } finally {
            }
        } finally {
        }
    }

    public static final void access$checkIndex(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index " + i + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void access$checkSubIndex(int i, int i2, List list) {
        int size = list.size();
        if (i > i2) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("fromIndex (", i, ") is less than 0."));
        }
        if (i2 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
    }

    public static final int access$decodeHexDigit(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        char c2 = 'a';
        if (!('a' <= c && c < 'g')) {
            c2 = 'A';
            if (!('A' <= c && c < 'G')) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c2) + 10;
    }

    public static final MapBuilder access$dumpBuildFields(Class cls, String str) throws IllegalAccessException {
        String str2;
        Iterable iterableEntrySet;
        MapBuilder mapBuilder = new MapBuilder();
        for (Field field : cls.getFields()) {
            if (java.lang.reflect.Modifier.isPublic(field.getModifiers()) && java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                String string = null;
                Object obj = field.get(null);
                if (obj == null) {
                    str2 = str + field.getName().toLowerCase(Locale.ROOT);
                } else if (obj instanceof Object[]) {
                    str2 = str + field.getName().toLowerCase(Locale.ROOT);
                    string = FilesKt__UtilsKt.joinToString$default((Object[]) obj, null, 63);
                } else {
                    if (obj instanceof Collection) {
                        str2 = str + field.getName().toLowerCase(Locale.ROOT);
                        iterableEntrySet = (Iterable) obj;
                    } else {
                        boolean z = obj instanceof Map;
                        String name = field.getName();
                        if (z) {
                            str2 = str + name.toLowerCase(Locale.ROOT);
                            iterableEntrySet = ((Map) obj).entrySet();
                        } else {
                            str2 = str + name.toLowerCase(Locale.ROOT);
                            string = obj.toString();
                        }
                    }
                    string = CollectionsKt___CollectionsKt.joinToString$default(iterableEntrySet, null, null, null, null, 63);
                }
                mapBuilder.put(str2, string);
            }
        }
        mapBuilder.checkIsMutable$kotlin_stdlib();
        mapBuilder.isReadOnly = true;
        return mapBuilder;
    }

    public static ColorSpace adapt$default(ColorSpace colorSpace) {
        WhitePoint whitePoint = Utf8.D50;
        Adaptation$Companion$Bradford$1 adaptation$Companion$Bradford$1 = Adaptation.Bradford;
        if (!ColorModel.m284equalsimpl0(colorSpace.model, ColorModel.Rgb)) {
            return colorSpace;
        }
        Rgb rgb = (Rgb) colorSpace;
        if (compare(rgb.whitePoint, whitePoint)) {
            return colorSpace;
        }
        float[] xyz$ui_graphics_release = whitePoint.toXyz$ui_graphics_release();
        return new Rgb(rgb.name, rgb.primaries, whitePoint, mul3x3(chromaticAdaptation(adaptation$Companion$Bradford$1.transform, rgb.whitePoint.toXyz$ui_graphics_release(), xyz$ui_graphics_release), rgb.transform), rgb.oetfOrig, rgb.eotfOrig, rgb.min, rgb.max, rgb.transferParameters, -1);
    }

    /* JADX INFO: renamed from: animateColor-DTcfvLk, reason: not valid java name */
    public static final InfiniteTransition.TransitionAnimationState m552animateColorDTcfvLk(InfiniteTransition infiniteTransition, long j, long j2, InfiniteRepeatableSpec infiniteRepeatableSpec, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, 1901963533, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            int i = Color.$r8$clinit;
            objM0m = (TwoWayConverterImpl) EnterExitTransitionKt.AnonymousClass1.INSTANCE$2.invoke(Color.m255getColorSpaceimpl(j2));
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateValue = Okio.animateValue(infiniteTransition, new Color(j), new Color(j2), (TwoWayConverterImpl) objM0m, infiniteRepeatableSpec, "ColorAnimation", composerImpl);
        composerImpl.end(false);
        return transitionAnimationStateAnimateValue;
    }

    public static Modifier animateContentSize$default(Modifier modifier, SpringSpec springSpec, int i) {
        int i2 = 1;
        Object obj = null;
        if ((i & 1) != 0) {
            springSpec = Okio.spring$default(0.0f, null, 7);
        }
        return _UtilKt.composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new ComposerImpl$recordInsert$1(obj, i2, springSpec));
    }

    public static final Object awaitDeath(IBinder iBinder, Continuation continuation) throws RemoteException {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.github.kr328.clash.util.BindersKt$awaitDeath$2$onDeath$1
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                if (cancellableContinuation.isActive()) {
                    cancellableContinuation.resumeWith(Unit.INSTANCE);
                }
            }
        };
        iBinder.linkToDeath(deathRecipient, 0);
        cancellableContinuationImpl.invokeOnCancellation(new MainActivity.AnonymousClass2.AnonymousClass1(iBinder, 20, deathRecipient));
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void buildBugReport(com.github.kr328.clash.misc.BugReportBuilder r11) throws android.content.pm.PackageManager.NameNotFoundException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.buildBugReport(com.github.kr328.clash.misc.BugReportBuilder):void");
    }

    public static final CallbackFlowBuilder callbackFlow(Function2 function2) {
        return new CallbackFlowBuilder(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    /* JADX INFO: renamed from: cancel-impl, reason: not valid java name */
    public static final String m553cancelimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1031159252, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_preference_cancel);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final ChannelFlowBuilder channelFlow(Function2 function2) {
        return new ChannelFlowBuilder(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static void checkArgument(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static final void checkElementIndex$runtime_release(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void checkPositionIndex$runtime_release(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
    }

    public static final void checkRangeIndexes$runtime_release(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i > i2) {
                throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("fromIndex: ", i, " > toIndex: ", i2));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
    }

    public static final float[] chromaticAdaptation(float[] fArr, float[] fArr2, float[] fArr3) {
        mul3x3Float3(fArr, fArr2);
        mul3x3Float3(fArr, fArr3);
        return mul3x3(inverse3x3(fArr), mul3x3Diag(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static final MutableState collectAsStateOnVisible(Flow flow, Object obj, CoroutineContext coroutineContext, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1033963492);
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalLifecycleOwner);
        LifecycleImplKt$collectAsStateOnVisible$1 lifecycleImplKt$collectAsStateOnVisible$1 = new LifecycleImplKt$collectAsStateOnVisible$1(lifecycleOwner, coroutineContext, flow, null);
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, 1807205155, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = _UtilKt.mutableStateOf$default(obj);
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objM0m;
        UnsignedKt.LaunchedEffect(flow, coroutineContext, lifecycleOwner, new SnapshotStateKt__ProduceStateKt$produceState$4(lifecycleImplKt$collectAsStateOnVisible$1, mutableState, null), composerImpl);
        composerImpl.end(false);
        composerImpl.end(false);
        return mutableState;
    }

    public static final MutableState collectIsPressedAsState(InteractionSource interactionSource, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -1692965168, -492369756);
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objM0m == artificialStackFrames) {
            objM0m = _UtilKt.mutableStateOf$default(Boolean.FALSE);
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objM0m;
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(interactionSource) | composerImpl.changed(mutableState);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == artificialStackFrames) {
            objNextSlot = new PressInteractionKt$collectIsPressedAsState$1$1(interactionSource, mutableState, null);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        UnsignedKt.LaunchedEffect(interactionSource, (Function2) objNextSlot, composerImpl);
        composerImpl.end(false);
        return mutableState;
    }

    public static final Object collectLatest(Flow flow, Function2 function2, Continuation continuation) {
        int i = FlowKt__MergeKt.$r8$clinit;
        FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1(function2, (Continuation) null, 3);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        Object objCollect = Sui.fuse$default(new ChannelFlowTransformLatest(flowKt__ZipKt$combine$1$1, flow, emptyCoroutineContext, -2, bufferOverflow), null, 0, bufferOverflow, 1).collect(NopCollector.INSTANCE, continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? objCollect : unit;
    }

    public static final Object combineInternal(Continuation continuation, Function0 function0, Function3 function3, FlowCollector flowCollector, Flow[] flowArr) throws Throwable {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(null, function0, function3, flowCollector, flowArr);
        FlowCoroutine flowCoroutine = new FlowCoroutine(continuation, continuation.getContext());
        Object objStartUndispatchedOrReturn = Okio.startUndispatchedOrReturn(flowCoroutine, flowCoroutine, combineKt$combineInternal$2);
        return objStartUndispatchedOrReturn == CoroutineSingletons.COROUTINE_SUSPENDED ? objStartUndispatchedOrReturn : Unit.INSTANCE;
    }

    public static final boolean compare(WhitePoint whitePoint, WhitePoint whitePoint2) {
        if (whitePoint == whitePoint2) {
            return true;
        }
        return Math.abs(whitePoint.x - whitePoint2.x) < 0.001f && Math.abs(whitePoint.y - whitePoint2.y) < 0.001f;
    }

    public static byte[] compress(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlinx.coroutines.flow.SharingConfig configureSharing$FlowKt__ShareKt(kotlinx.coroutines.flow.Flow r7, int r8) {
        /*
            kotlinx.coroutines.channels.Channel$Factory r0 = kotlinx.coroutines.channels.Channel.Factory
            r0.getClass()
            int r0 = kotlinx.coroutines.channels.Channel.Factory.CHANNEL_DEFAULT_CAPACITY
            if (r8 >= r0) goto La
            goto Lb
        La:
            r0 = r8
        Lb:
            int r0 = r0 - r8
            boolean r1 = r7 instanceof kotlinx.coroutines.flow.internal.ChannelFlow
            kotlinx.coroutines.channels.BufferOverflow r2 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            if (r1 == 0) goto L3e
            r1 = r7
            kotlinx.coroutines.flow.internal.ChannelFlow r1 = (kotlinx.coroutines.flow.internal.ChannelFlow) r1
            kotlinx.coroutines.flow.Flow r3 = r1.dropChannelOperators()
            if (r3 == 0) goto L3e
            kotlinx.coroutines.flow.SharingConfig r7 = new kotlinx.coroutines.flow.SharingConfig
            int r4 = r1.capacity
            r5 = -3
            if (r4 == r5) goto L29
            r5 = -2
            if (r4 == r5) goto L29
            if (r4 == 0) goto L29
            r0 = r4
            goto L36
        L29:
            kotlinx.coroutines.channels.BufferOverflow r5 = r1.onBufferOverflow
            r6 = 0
            if (r5 != r2) goto L31
            if (r4 != 0) goto L36
            goto L35
        L31:
            if (r8 != 0) goto L35
            r0 = 1
            goto L36
        L35:
            r0 = r6
        L36:
            kotlinx.coroutines.channels.BufferOverflow r8 = r1.onBufferOverflow
            kotlin.coroutines.CoroutineContext r1 = r1.context
            r7.<init>(r0, r1, r8, r3)
            return r7
        L3e:
            kotlinx.coroutines.flow.SharingConfig r8 = new kotlinx.coroutines.flow.SharingConfig
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            r8.<init>(r0, r1, r2, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.configureSharing$FlowKt__ShareKt(kotlinx.coroutines.flow.Flow, int):kotlinx.coroutines.flow.SharingConfig");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Continuation createCoroutineUnintercepted(final Object obj, final Continuation continuation, final Function2 function2) {
        if (function2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function2).create(obj, continuation);
        }
        final CoroutineContext context = continuation.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(continuation) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            public int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj2) {
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                    this.label = 2;
                    ResultKt.throwOnFailure(obj2);
                    return obj2;
                }
                this.label = 1;
                ResultKt.throwOnFailure(obj2);
                Function2 function22 = function2;
                Utf8.beforeCheckcastToFunctionOfArity(2, function22);
                return function22.invoke(obj, this);
            }
        } : new ContinuationImpl(continuation, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            public int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj2) {
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                    this.label = 2;
                    ResultKt.throwOnFailure(obj2);
                    return obj2;
                }
                this.label = 1;
                ResultKt.throwOnFailure(obj2);
                Function2 function22 = function2;
                Utf8.beforeCheckcastToFunctionOfArity(2, function22);
                return function22.invoke(obj, this);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.graphics.AndroidImageBitmap createHandleImage(androidx.compose.ui.draw.CacheDrawScope r22, float r23) {
        /*
            r0 = r22
            r3 = r23
            double r1 = (double) r3
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            int r1 = r1 * 2
            androidx.compose.ui.graphics.AndroidImageBitmap r2 = okio.Okio.imageBitmap
            androidx.compose.ui.graphics.Canvas r4 = okio.Okio.canvas
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5 = okio.Okio.canvasDrawScope
            if (r2 == 0) goto L23
            if (r4 == 0) goto L23
            int r6 = r2.getWidth()
            if (r1 > r6) goto L23
            int r6 = r2.getHeight()
            if (r1 <= r6) goto L3e
        L23:
            r2 = 1
            r4 = 24
            androidx.compose.ui.graphics.AndroidImageBitmap r2 = androidx.compose.ui.graphics.Matrix.m261ImageBitmapx__hDU$default(r1, r1, r2, r4)
            okio.Okio.imageBitmap = r2
            android.graphics.Canvas r1 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.EmptyCanvas
            androidx.compose.ui.graphics.AndroidCanvas r4 = new androidx.compose.ui.graphics.AndroidCanvas
            r4.<init>()
            android.graphics.Canvas r1 = new android.graphics.Canvas
            android.graphics.Bitmap r6 = r2.bitmap
            r1.<init>(r6)
            r4.internalCanvas = r1
            okio.Okio.canvas = r4
        L3e:
            r7 = r2
            r8 = r4
            if (r5 != 0) goto L49
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r5.<init>()
            okio.Okio.canvasDrawScope = r5
        L49:
            r6 = r5
            androidx.compose.ui.draw.BuildDrawCacheParams r1 = r0.cacheParams
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            int r2 = r7.getWidth()
            float r2 = (float) r2
            int r4 = r7.getHeight()
            float r4 = (float) r4
            long r4 = okio._UtilKt.Size(r2, r4)
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r2 = r6.drawParams
            androidx.compose.ui.unit.Density r14 = r2.density
            androidx.compose.ui.unit.LayoutDirection r15 = r2.layoutDirection
            androidx.compose.ui.graphics.Canvas r12 = r2.canvas
            long r10 = r2.size
            r2.density = r0
            r2.layoutDirection = r1
            r2.canvas = r8
            r2.size = r4
            r8.save()
            long r0 = androidx.compose.ui.graphics.Color.Black
            r4 = 0
            long r16 = r6.mo321getSizeNHjbRc()
            r2 = 58
            r9 = r6
            r18 = r10
            r10 = r0
            r1 = r12
            r12 = r4
            r4 = r14
            r5 = r15
            r14 = r16
            r16 = r2
            androidx.compose.ui.graphics.drawscope.DrawScope.m316drawRectnJ9OG0$default(r9, r10, r12, r14, r16)
            r20 = 4278190080(0xff000000, double:2.113706745E-314)
            long r10 = androidx.compose.ui.graphics.Matrix.Color(r20)
            long r12 = androidx.compose.ui.geometry.Offset.Zero
            long r14 = okio._UtilKt.Size(r3, r3)
            r16 = 120(0x78, float:1.68E-43)
            androidx.compose.ui.graphics.drawscope.DrawScope.m316drawRectnJ9OG0$default(r9, r10, r12, r14, r16)
            long r9 = androidx.compose.ui.graphics.Matrix.Color(r20)
            long r11 = androidx.compose.ui.ActualKt.Offset(r3, r3)
            r13 = 120(0x78, float:1.68E-43)
            r0 = r6
            r14 = r1
            r1 = r9
            r3 = r23
            r9 = r4
            r10 = r5
            r4 = r11
            r11 = r6
            r6 = r13
            androidx.compose.ui.graphics.drawscope.DrawScope.m309drawCircleVaOC9Bg$default(r0, r1, r3, r4, r6)
            r8.restore()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r11.drawParams
            r0.density = r9
            r0.layoutDirection = r10
            r0.canvas = r14
            r1 = r18
            r0.size = r1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.createHandleImage(androidx.compose.ui.draw.CacheDrawScope, float):androidx.compose.ui.graphics.AndroidImageBitmap");
    }

    public static final Object delay(long j, Continuation continuation) {
        Unit unit = Unit.INSTANCE;
        if (j <= 0) {
            return unit;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        if (j < Long.MAX_VALUE) {
            getDelay(cancellableContinuationImpl.context).scheduleResumeAfterDelay(j, cancellableContinuationImpl);
        }
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : unit;
    }

    public static final Flow distinctUntilChanged(Flow flow) {
        if (flow instanceof StateFlow) {
            return flow;
        }
        JsonObject.AnonymousClass1 anonymousClass1 = JsonObject.AnonymousClass1.INSTANCE$2;
        CoroutineContext.AnonymousClass1 anonymousClass12 = CoroutineContext.AnonymousClass1.INSTANCE$12;
        if (flow instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) flow;
            if (distinctFlowImpl.keySelector == anonymousClass1 && distinctFlowImpl.areEquivalent == anonymousClass12) {
                return flow;
            }
        }
        return new DistinctFlowImpl(flow);
    }

    /* JADX INFO: renamed from: done-impl, reason: not valid java name */
    public static final String m554doneimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1367479716, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_preference_done);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r6.collect(r2, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object first(kotlinx.coroutines.flow.Flow r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3
            if (r0 == 0) goto L13
            r0 = r8
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlinx.coroutines.internal.Symbol r3 = okio.Utf8.NULL
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2 r6 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r7 = r0.L$1
            kotlin.jvm.functions.Function2 r0 = r0.L$0
            throwOnFailure(r8)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2f
            goto L64
        L2f:
            r8 = move-exception
            r5 = r8
            r8 = r7
            r7 = r0
            r0 = r5
            goto L5e
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            throwOnFailure(r8)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            r8.element = r3
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2 r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2
            r2.<init>(r7, r8)
            r0.L$0 = r7     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.L$1 = r8     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.L$2 = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.label = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            java.lang.Object r6 = r6.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            if (r6 != r1) goto L62
            goto L68
        L5b:
            r6 = move-exception
            r0 = r6
            r6 = r2
        L5e:
            kotlinx.coroutines.flow.FlowCollector r1 = r0.owner
            if (r1 != r6) goto L7d
        L62:
            r0 = r7
            r7 = r8
        L64:
            java.lang.Object r1 = r7.element
            if (r1 == r3) goto L69
        L68:
            return r1
        L69:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Expected at least one element matching the predicate "
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L7d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.first(kotlinx.coroutines.flow.Flow, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Flow flowOn(Flow flow, DefaultIoScheduler defaultIoScheduler) {
        if (defaultIoScheduler.get(UInt.Companion.$$INSTANCE$2) == null) {
            return UnsignedKt.areEqual(defaultIoScheduler, EmptyCoroutineContext.INSTANCE) ? flow : flow instanceof FusibleFlow ? Sui.fuse$default((FusibleFlow) flow, defaultIoScheduler, 0, null, 6) : new ChannelFlowOperatorImpl(flow, defaultIoScheduler, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + defaultIoScheduler).toString());
    }

    public static final CoroutineContext foldCopies(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z) {
        Boolean bool = Boolean.FALSE;
        CoroutineContext.AnonymousClass1 anonymousClass1 = CoroutineContext.AnonymousClass1.INSTANCE$11;
        boolean zBooleanValue = ((Boolean) coroutineContext.fold(bool, anonymousClass1)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.fold(bool, anonymousClass1)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.plus(coroutineContext2);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new StringsKt__StringsKt$rangesDelimitedBy$1(ref$ObjectRef, z, 3));
        if (zBooleanValue2) {
            ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).fold(emptyCoroutineContext, CoroutineContext.AnonymousClass1.INSTANCE$10);
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.element);
    }

    public static final Delay getDelay(CoroutineContext coroutineContext) {
        int i = ContinuationInterceptor.$r8$clinit;
        CoroutineContext.Element element = coroutineContext.get(UInt.Companion.$$INSTANCE);
        Delay delay = element instanceof Delay ? (Delay) element : null;
        return delay == null ? DefaultExecutorKt.DefaultDelay : delay;
    }

    public static final ImageVector getDone() {
        ImageVector imageVector = _done;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Done", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PathNode.MoveTo(9.0f, 16.2f));
        arrayList.add(new PathNode.LineTo(4.8f, 12.0f));
        arrayList.add(new PathNode.RelativeLineTo(-1.4f, 1.4f));
        arrayList.add(new PathNode.LineTo(9.0f, 19.0f));
        arrayList.add(new PathNode.LineTo(21.0f, 7.0f));
        arrayList.add(new PathNode.RelativeLineTo(-1.4f, -1.4f));
        arrayList.add(new PathNode.LineTo(9.0f, 16.2f));
        arrayList.add(PathNode.Close.INSTANCE);
        ImageVector.Builder.m323addPathoIyEayM$default(builder, arrayList, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _done = imageVectorBuild;
        return imageVectorBuild;
    }

    public static final float getEllipsizedLeftPadding(Layout layout, int i, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        TextAndroidCanvas textAndroidCanvas = TextLayoutKt.SharedTextAndroidCanvas;
        if (!(layout.getEllipsisCount(i) > 0) || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : IndentationFixSpanKt$WhenMappings.$EnumSwitchMapping$0[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float getEllipsizedRightPadding(Layout layout, int i, Paint paint) {
        TextAndroidCanvas textAndroidCanvas = TextLayoutKt.SharedTextAndroidCanvas;
        if (!(layout.getEllipsisCount(i) > 0)) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        int i2 = paragraphAlignment != null ? IndentationFixSpanKt$WhenMappings.$EnumSwitchMapping$0[paragraphAlignment.ordinal()] : -1;
        float width = layout.getWidth() - layout.getLineRight(i);
        float width2 = layout.getWidth() - fMeasureText;
        if (i2 == 1) {
            width2 /= 2.0f;
        }
        return width - width2;
    }

    public static final float getHorizontalPosition(TextLayoutResult textLayoutResult, int i, boolean z, boolean z2) {
        boolean z3 = textLayoutResult.getBidiRunDirection(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == textLayoutResult.getParagraphDirection(i);
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        multiParagraph.requireIndexInRangeInclusiveEnd(i);
        int length = multiParagraph.intrinsics.annotatedString.length();
        ArrayList arrayList = multiParagraph.paragraphInfoList;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i == length ? Sui.getLastIndex(arrayList) : UnsignedKt.findParagraphByIndex(i, arrayList));
        return paragraphInfo.paragraph.getHorizontalPosition(paragraphInfo.toLocalIndex(i), z3);
    }

    public static final int getProgressionLastElement(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i >= i2) {
                return i2;
            }
            int i4 = i2 % i3;
            if (i4 < 0) {
                i4 += i3;
            }
            int i5 = i % i3;
            if (i5 < 0) {
                i5 += i3;
            }
            int i6 = (i4 - i5) % i3;
            if (i6 < 0) {
                i6 += i3;
            }
            return i2 - i6;
        }
        if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i <= i2) {
            return i2;
        }
        int i7 = -i3;
        int i8 = i % i7;
        if (i8 < 0) {
            i8 += i7;
        }
        int i9 = i2 % i7;
        if (i9 < 0) {
            i9 += i7;
        }
        int i10 = (i8 - i9) % i7;
        if (i10 < 0) {
            i10 += i7;
        }
        return i2 + i10;
    }

    public static final AnnotatedString getSelectedText(TextFieldValue textFieldValue) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        annotatedString.getClass();
        long j = textFieldValue.selection;
        return annotatedString.subSequence(TextRange.m430getMinimpl(j), TextRange.m429getMaximpl(j));
    }

    public static final AnnotatedString getTextAfterSelection(TextFieldValue textFieldValue, int i) {
        long j = textFieldValue.selection;
        int iM429getMaximpl = TextRange.m429getMaximpl(j);
        int iM429getMaximpl2 = TextRange.m429getMaximpl(j) + i;
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        return annotatedString.subSequence(iM429getMaximpl, Math.min(iM429getMaximpl2, annotatedString.text.length()));
    }

    public static final AnnotatedString getTextBeforeSelection(TextFieldValue textFieldValue, int i) {
        long j = textFieldValue.selection;
        return textFieldValue.annotatedString.subSequence(Math.max(0, TextRange.m430getMinimpl(j) - i), TextRange.m430getMinimpl(j));
    }

    public static final ImageVector getUpdate() {
        ImageVector imageVector = _update;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Update", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(11.0f, 8.0f);
        builder2.verticalLineToRelative(5.0f);
        builder2.lineToRelative(4.25f, 2.52f);
        builder2.lineToRelative(0.77f, -1.28f);
        builder2.lineToRelative(-3.52f, -2.09f);
        builder2.verticalLineTo(8.0f);
        builder2.horizontalLineTo(11.0f);
        builder2.close();
        builder2.moveTo(21.0f, 10.0f);
        builder2.verticalLineTo(3.0f);
        builder2.lineToRelative(-2.64f, 2.64f);
        builder2.curveTo(16.74f, 4.01f, 14.49f, 3.0f, 12.0f, 3.0f);
        builder2.curveToRelative(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        builder2.reflectiveCurveToRelative(4.03f, 9.0f, 9.0f, 9.0f);
        builder2.reflectiveCurveToRelative(9.0f, -4.03f, 9.0f, -9.0f);
        builder2.horizontalLineToRelative(-2.0f);
        builder2.curveToRelative(0.0f, 3.86f, -3.14f, 7.0f, -7.0f, 7.0f);
        builder2.reflectiveCurveToRelative(-7.0f, -3.14f, -7.0f, -7.0f);
        builder2.reflectiveCurveToRelative(3.14f, -7.0f, 7.0f, -7.0f);
        builder2.curveToRelative(1.93f, 0.0f, 3.68f, 0.79f, 4.95f, 2.05f);
        builder2.lineTo(14.0f, 10.0f);
        builder2.horizontalLineTo(21.0f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _update = imageVectorBuild;
        return imageVectorBuild;
    }

    public static final boolean hasFontAttributes(SpanStyle spanStyle) {
        return (spanStyle.fontFamily == null && spanStyle.fontStyle == null && spanStyle.fontWeight == null) ? false : true;
    }

    public static final Continuation intercepted(Continuation continuation) {
        ContinuationImpl continuationImpl = continuation instanceof ContinuationImpl ? (ContinuationImpl) continuation : null;
        if (continuationImpl != null && (continuation = continuationImpl.intercepted) == null) {
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) continuationImpl.getContext().get(UInt.Companion.$$INSTANCE);
            continuation = continuationInterceptor != null ? new DispatchedContinuation((CoroutineDispatcher) continuationInterceptor, continuationImpl) : continuationImpl;
            continuationImpl.intercepted = continuation;
        }
        return continuation;
    }

    public static final float[] inverse3x3(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    public static /* synthetic */ DisposableHandle invokeOnCompletion$default(Job job, boolean z, JobNode jobNode, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        return job.invokeOnCompletion(z, (i & 2) != 0, jobNode);
    }

    public static final StandaloneCoroutine launchSharing$FlowKt__ShareKt(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Flow flow, MutableSharedFlow mutableSharedFlow, SharingStarted sharingStarted, Object obj) {
        int i = UnsignedKt.areEqual(sharingStarted, UInt.Companion.Eagerly) ? 1 : 4;
        Function2 flowKt__ShareKt$launchSharing$1 = new FlowKt__ShareKt$launchSharing$1(sharingStarted, flow, mutableSharedFlow, obj, null);
        CoroutineContext coroutineContextNewCoroutineContext = newCoroutineContext(coroutineScope, coroutineContext);
        StandaloneCoroutine lazyStandaloneCoroutine = i == 2 ? new LazyStandaloneCoroutine(coroutineContextNewCoroutineContext, flowKt__ShareKt$launchSharing$1) : new StandaloneCoroutine(coroutineContextNewCoroutineContext, true);
        lazyStandaloneCoroutine.start$enumunboxing$(i, lazyStandaloneCoroutine, flowKt__ShareKt$launchSharing$1);
        return lazyStandaloneCoroutine;
    }

    public static final float[] mul3x3(float[] fArr, float[] fArr2) {
        float f = fArr[0] * fArr2[0];
        float f2 = fArr[3];
        float f3 = fArr2[1];
        float f4 = fArr[6];
        float f5 = fArr2[2];
        float f6 = f4 * f5;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = f3 * f9;
        float f11 = fArr[7];
        float f12 = f11 * f5;
        float f13 = fArr[2] * f8;
        float f14 = fArr[5];
        float f15 = (fArr2[1] * f14) + f13;
        float f16 = fArr[8];
        float f17 = fArr[0];
        float f18 = fArr2[3] * f17;
        float f19 = fArr2[4];
        float f20 = (f2 * f19) + f18;
        float f21 = fArr2[5];
        float f22 = fArr[1];
        float f23 = fArr2[3];
        float f24 = f9 * f19;
        float f25 = fArr[2];
        float f26 = f14 * fArr2[4];
        float f27 = f17 * fArr2[6];
        float f28 = fArr[3];
        float f29 = fArr2[7];
        float f30 = (f28 * f29) + f27;
        float f31 = fArr2[8];
        float f32 = fArr2[6];
        return new float[]{f6 + (f2 * f3) + f, f12 + f10 + (f7 * f8), (f5 * f16) + f15, (f4 * f21) + f20, (f11 * f21) + f24 + (f22 * f23), (f21 * f16) + f26 + (f23 * f25), (f4 * f31) + f30, (f11 * f31) + (fArr[4] * f29) + (f22 * f32), (f16 * f31) + (fArr[5] * fArr2[7]) + (f25 * f32)};
    }

    public static final float[] mul3x3Diag(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        return new float[]{fArr[0] * fArr2[0], fArr[1] * fArr2[1], fArr[2] * fArr2[2], fArr2[3] * f, fArr2[4] * f2, fArr2[5] * f3, f * fArr2[6], f2 * fArr2[7], f3 * fArr2[8]};
    }

    public static final void mul3x3Float3(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
    }

    public static final float mul3x3Float3_0(float[] fArr, float f, float f2, float f3) {
        return (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
    }

    public static final float mul3x3Float3_1(float[] fArr, float f, float f2, float f3) {
        return (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
    }

    public static final float mul3x3Float3_2(float[] fArr, float f, float f2, float f3) {
        return (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
    }

    public static final CoroutineContext newCoroutineContext(CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextFoldCopies = foldCopies(coroutineScope.getCoroutineContext(), coroutineContext, true);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return (coroutineContextFoldCopies == defaultScheduler || coroutineContextFoldCopies.get(UInt.Companion.$$INSTANCE) != null) ? coroutineContextFoldCopies : coroutineContextFoldCopies.plus(defaultScheduler);
    }

    /* JADX INFO: renamed from: new_item-impl, reason: not valid java name */
    public static final String m555new_itemimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 126621228, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_preference_new_item);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: ok-impl, reason: not valid java name */
    public static final String m556okimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1546073910, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_preference_ok);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void paint(androidx.compose.ui.graphics.Canvas r13, androidx.compose.ui.text.TextLayoutResult r14) {
        /*
            long r0 = r14.size
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            androidx.compose.ui.text.MultiParagraph r3 = r14.multiParagraph
            float r4 = r3.width
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 >= 0) goto L14
            r4 = r6
            goto L15
        L14:
            r4 = r5
        L15:
            if (r4 != 0) goto L2f
            boolean r4 = r3.didExceedMaxLines
            if (r4 != 0) goto L29
            int r4 = androidx.compose.ui.unit.IntSize.m468getHeightimpl(r0)
            float r4 = (float) r4
            float r3 = r3.height
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L27
            goto L29
        L27:
            r3 = r5
            goto L2a
        L29:
            r3 = r6
        L2a:
            if (r3 == 0) goto L2d
            goto L2f
        L2d:
            r3 = r5
            goto L30
        L2f:
            r3 = r6
        L30:
            androidx.compose.ui.text.TextLayoutInput r4 = r14.layoutInput
            if (r3 == 0) goto L3f
            int r3 = r4.overflow
            r7 = 3
            if (r3 != r7) goto L3b
            r3 = r6
            goto L3c
        L3b:
            r3 = r5
        L3c:
            if (r3 != 0) goto L3f
            r5 = r6
        L3f:
            if (r5 == 0) goto L60
            int r0 = androidx.compose.ui.unit.IntSize.m468getHeightimpl(r0)
            float r0 = (float) r0
            long r6 = androidx.compose.ui.geometry.Offset.Zero
            long r0 = okio._UtilKt.Size(r2, r0)
            androidx.compose.ui.geometry.Rect r0 = okio.Utf8.m627Recttz77jQw(r6, r0)
            r13.save()
            r11 = 1
            float r7 = r0.left
            float r8 = r0.top
            float r9 = r0.right
            float r10 = r0.bottom
            r6 = r13
            r6.mo220clipRectN_I0leg(r7, r8, r9, r10, r11)
        L60:
            androidx.compose.ui.text.TextStyle r0 = r4.style
            androidx.compose.ui.text.SpanStyle r0 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r1 = r0.textDecoration
            if (r1 != 0) goto L6a
            androidx.compose.ui.text.style.TextDecoration r1 = androidx.compose.ui.text.style.TextDecoration.None
        L6a:
            r11 = r1
            androidx.compose.ui.graphics.Shadow r1 = r0.shadow
            if (r1 != 0) goto L71
            androidx.compose.ui.graphics.Shadow r1 = androidx.compose.ui.graphics.Shadow.None
        L71:
            r10 = r1
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = r0.drawStyle
            if (r1 != 0) goto L78
            androidx.compose.ui.graphics.drawscope.Fill r1 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
        L78:
            r12 = r1
            androidx.compose.ui.graphics.Brush r8 = r0.getBrush()     // Catch: java.lang.Throwable -> Laa
            androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r1 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r0.textForegroundStyle
            if (r8 == 0) goto L94
            if (r0 == r1) goto L8a
            float r0 = r0.getAlpha()     // Catch: java.lang.Throwable -> Laa
            goto L8c
        L8a:
            r0 = 1065353216(0x3f800000, float:1.0)
        L8c:
            r9 = r0
            androidx.compose.ui.text.MultiParagraph r6 = r14.multiParagraph     // Catch: java.lang.Throwable -> Laa
            r7 = r13
            androidx.compose.ui.text.MultiParagraph.m420painthn5TExg$default(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Laa
            goto La4
        L94:
            if (r0 == r1) goto L9b
            long r0 = r0.mo440getColor0d7_KjU()     // Catch: java.lang.Throwable -> Laa
            goto L9d
        L9b:
            long r0 = androidx.compose.ui.graphics.Color.Black     // Catch: java.lang.Throwable -> Laa
        L9d:
            r8 = r0
            androidx.compose.ui.text.MultiParagraph r6 = r14.multiParagraph     // Catch: java.lang.Throwable -> Laa
            r7 = r13
            androidx.compose.ui.text.MultiParagraph.m419paintLG529CI$default(r6, r7, r8, r10, r11, r12)     // Catch: java.lang.Throwable -> Laa
        La4:
            if (r5 == 0) goto La9
            r13.restore()
        La9:
            return
        Laa:
            r14 = move-exception
            if (r5 == 0) goto Lb0
            r13.restore()
        Lb0:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.paint(androidx.compose.ui.graphics.Canvas, androidx.compose.ui.text.TextLayoutResult):void");
    }

    public static final boolean permitsRequestBody(String str) {
        return (UnsignedKt.areEqual(str, "GET") || UnsignedKt.areEqual(str, "HEAD")) ? false : true;
    }

    public static byte[] read(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw new IllegalStateException(_BOUNDARY$$ExternalSyntheticOutline0.m("Not enough bytes to read: ", i));
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] readCompressed(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }

    public static long readUInt(InputStream inputStream, int i) {
        byte[] bArr = read(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArr[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    public static int readUInt16(InputStream inputStream) {
        return (int) readUInt(inputStream, 2);
    }

    public static final AndroidBringIntoViewParent rememberDefaultBringIntoViewParent(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1031410916);
        View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(view);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = new AndroidBringIntoViewParent(view);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        AndroidBringIntoViewParent androidBringIntoViewParent = (AndroidBringIntoViewParent) objNextSlot;
        composerImpl.end(false);
        return androidBringIntoViewParent;
    }

    /* JADX WARN: Finally extract failed */
    public static final void resumeCancellableWith(Continuation continuation, Object obj, Function1 function1) {
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation.resumeWith(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Throwable thM547exceptionOrNullimpl = Result.m547exceptionOrNullimpl(obj);
        boolean z = false;
        Object completedWithCancellation = thM547exceptionOrNullimpl == null ? function1 != null ? new CompletedWithCancellation(obj, function1) : obj : new CompletedExceptionally(thM547exceptionOrNullimpl, false);
        Continuation continuation2 = dispatchedContinuation.continuation;
        dispatchedContinuation.getContext();
        CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.dispatcher;
        if (coroutineDispatcher.isDispatchNeeded()) {
            dispatchedContinuation._state = completedWithCancellation;
            dispatchedContinuation.resumeMode = 1;
            coroutineDispatcher.dispatch(dispatchedContinuation.getContext(), dispatchedContinuation);
            return;
        }
        EventLoopImplPlatform eventLoop$kotlinx_coroutines_core = ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            dispatchedContinuation._state = completedWithCancellation;
            dispatchedContinuation.resumeMode = 1;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(dispatchedContinuation);
            return;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            Job job = (Job) dispatchedContinuation.getContext().get(UInt.Companion.$$INSTANCE$2);
            if (job != null && !job.isActive()) {
                CancellationException cancellationException = job.getCancellationException();
                dispatchedContinuation.cancelCompletedResult$kotlinx_coroutines_core(completedWithCancellation, cancellationException);
                dispatchedContinuation.resumeWith(new Result.Failure(cancellationException));
                z = true;
            }
            if (!z) {
                Object obj2 = dispatchedContinuation.countOrElement;
                CoroutineContext context = continuation2.getContext();
                Object objUpdateThreadContext = ActualKt.updateThreadContext(context, obj2);
                UndispatchedCoroutine undispatchedCoroutineUpdateUndispatchedCompletion = objUpdateThreadContext != ActualKt.NO_THREAD_ELEMENTS ? updateUndispatchedCompletion(continuation2, context, objUpdateThreadContext) : null;
                try {
                    continuation2.resumeWith(obj);
                    if (undispatchedCoroutineUpdateUndispatchedCompletion == null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                        ActualKt.restoreThreadContext(context, objUpdateThreadContext);
                    }
                } catch (Throwable th) {
                    if (undispatchedCoroutineUpdateUndispatchedCompletion == null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                        ActualKt.restoreThreadContext(context, objUpdateThreadContext);
                    }
                    throw th;
                }
            }
            while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final int roundToInt(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    public static final long roundToLong(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d);
    }

    public static final Modifier semantics(Modifier modifier, boolean z, Function1 function1) {
        boolean z2 = InspectableValueKt.isDebugInspectorInfoEnabled;
        return modifier.then(new SemanticsModifierCore(z, false, function1, SaversKt$ColorSaver$2.INSTANCE$3));
    }

    public static final Object setupTimeout(TimeoutCoroutine timeoutCoroutine, Function2 function2) throws Throwable {
        Object completedExceptionally;
        Object objMakeCompletingOnce$kotlinx_coroutines_core;
        int i = 1;
        timeoutCoroutine.invokeOnCompletion(new InvokeOnCompletion(i, getDelay(timeoutCoroutine.uCont.getContext()).invokeOnTimeout(timeoutCoroutine.time, timeoutCoroutine, timeoutCoroutine.context)));
        try {
            Utf8.beforeCheckcastToFunctionOfArity(2, function2);
            completedExceptionally = function2.invoke(timeoutCoroutine, timeoutCoroutine);
        } catch (Throwable th) {
            completedExceptionally = new CompletedExceptionally(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (completedExceptionally == coroutineSingletons || (objMakeCompletingOnce$kotlinx_coroutines_core = timeoutCoroutine.makeCompletingOnce$kotlinx_coroutines_core(completedExceptionally)) == COMPLETING_WAITING_CHILDREN) {
            return coroutineSingletons;
        }
        if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            Throwable th2 = ((CompletedExceptionally) objMakeCompletingOnce$kotlinx_coroutines_core).cause;
            if ((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).coroutine == timeoutCoroutine) {
                i = 0;
            }
            if (i != 0) {
                throw th2;
            }
            if (completedExceptionally instanceof CompletedExceptionally) {
                throw ((CompletedExceptionally) completedExceptionally).cause;
            }
        } else {
            completedExceptionally = unboxState(objMakeCompletingOnce$kotlinx_coroutines_core);
        }
        return completedExceptionally;
    }

    public static final ReadonlySharedFlow shareIn(ChannelFlowBuilder channelFlowBuilder, CoroutineScope coroutineScope, StartedWhileSubscribed startedWhileSubscribed, int i) {
        SharingConfig sharingConfigConfigureSharing$FlowKt__ShareKt = configureSharing$FlowKt__ShareKt(channelFlowBuilder, i);
        SharedFlowImpl sharedFlowImplMutableSharedFlow = Sui.MutableSharedFlow(i, sharingConfigConfigureSharing$FlowKt__ShareKt.extraBufferCapacity, (BufferOverflow) sharingConfigConfigureSharing$FlowKt__ShareKt.onBufferOverflow);
        launchSharing$FlowKt__ShareKt(coroutineScope, (CoroutineContext) sharingConfigConfigureSharing$FlowKt__ShareKt.context, (Flow) sharingConfigConfigureSharing$FlowKt__ShareKt.upstream, sharedFlowImplMutableSharedFlow, startedWhileSubscribed, Sui.NO_VALUE);
        return new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow);
    }

    public static final ReadonlyStateFlow stateIn(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, Object obj) {
        SharingConfig sharingConfigConfigureSharing$FlowKt__ShareKt = configureSharing$FlowKt__ShareKt(flow, 1);
        StateFlowImpl stateFlowImplMutableStateFlow = ActualKt.MutableStateFlow(obj);
        launchSharing$FlowKt__ShareKt(coroutineScope, (CoroutineContext) sharingConfigConfigureSharing$FlowKt__ShareKt.context, (Flow) sharingConfigConfigureSharing$FlowKt__ShareKt.upstream, stateFlowImplMutableStateFlow, sharingStarted, obj);
        return new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    public static final CallbackFlowBuilder subscribe(API api, Function1 function1, Function1 function12) {
        return callbackFlow(new APIKt$subscribe$1(function12, api, function1, null));
    }

    public static final void throwOnFailure(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }

    public static final UInt toUIntOrNull$1(String str) {
        int i;
        int i2;
        UnsignedKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (UnsignedKt.compare(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int i4 = 119304647;
        int i5 = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            int i6 = i3 ^ Integer.MIN_VALUE;
            if (Integer.compare(i6, i5 ^ Integer.MIN_VALUE) > 0) {
                if (i5 == i4) {
                    i2 = i;
                    i5 = (int) ((((long) (-1)) & 4294967295L) / (((long) 10) & 4294967295L));
                    if (Integer.compare(i6, i5 ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            i2 = i;
            int i7 = i3 * 10;
            int i8 = i7 + iDigit;
            if (Integer.compare(i8 ^ Integer.MIN_VALUE, i7 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i = i2 + 1;
            i3 = i8;
            i4 = 119304647;
        }
        return new UInt(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0087 A[PHI: r15
  0x0087: PHI (r15v2 long) = (r15v1 long), (r15v12 long) binds: [B:19:0x004d, B:35:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.ULong toULongOrNull(java.lang.String r23) {
        /*
            r0 = r23
            r1 = 10
            kotlin.UnsignedKt.checkRadix(r1)
            int r2 = r23.length()
            if (r2 != 0) goto Lf
            goto L9a
        Lf:
            r3 = 0
            char r4 = r0.charAt(r3)
            r5 = 48
            int r5 = kotlin.UnsignedKt.compare(r4, r5)
            r6 = 1
            if (r5 >= 0) goto L27
            if (r2 == r6) goto L9a
            r5 = 43
            if (r4 == r5) goto L25
            goto L9a
        L25:
            r4 = r6
            goto L28
        L27:
            r4 = r3
        L28:
            long r7 = (long) r1
            r9 = 0
            r11 = 512409557603043100(0x71c71c71c71c71c, double:2.0539100454284282E-274)
            r13 = r9
            r15 = r11
        L32:
            if (r4 >= r2) goto La7
            char r5 = r0.charAt(r4)
            int r5 = java.lang.Character.digit(r5, r1)
            if (r5 >= 0) goto L3f
            goto L9a
        L3f:
            r17 = -9223372036854775808
            r19 = r2
            long r1 = r13 ^ r17
            r20 = r4
            long r3 = r15 ^ r17
            int r3 = java.lang.Long.compare(r1, r3)
            if (r3 <= 0) goto L87
            int r3 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            if (r3 != 0) goto L9a
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r15 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 >= 0) goto L67
            long r3 = r7 ^ r17
            int r3 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r3 >= 0) goto L64
            r15 = r9
            goto L7e
        L64:
            r3 = 1
            goto L7d
        L67:
            long r15 = r15 / r7
            long r3 = r15 << r6
            long r15 = r3 * r7
            r21 = -1
            long r21 = r21 - r15
            long r15 = r21 ^ r17
            long r21 = r7 ^ r17
            int r15 = (r15 > r21 ? 1 : (r15 == r21 ? 0 : -1))
            if (r15 < 0) goto L7a
            r15 = r6
            goto L7b
        L7a:
            r15 = 0
        L7b:
            long r9 = (long) r15
            long r3 = r3 + r9
        L7d:
            r15 = r3
        L7e:
            long r3 = r15 ^ r17
            int r1 = java.lang.Long.compare(r1, r3)
            if (r1 <= 0) goto L87
            goto L9a
        L87:
            long r13 = r13 * r7
            long r1 = (long) r5
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            long r1 = r1 + r13
            long r3 = r1 ^ r17
            long r9 = r13 ^ r17
            int r3 = java.lang.Long.compare(r3, r9)
            if (r3 >= 0) goto L9c
        L9a:
            r0 = 0
            goto Lac
        L9c:
            int r4 = r20 + 1
            r13 = r1
            r2 = r19
            r1 = 10
            r3 = 0
            r9 = 0
            goto L32
        La7:
            kotlin.ULong r0 = new kotlin.ULong
            r0.<init>(r13)
        Lac:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.toULongOrNull(java.lang.String):kotlin.ULong");
    }

    public static final Object unboxState(Object obj) {
        Incomplete incomplete;
        IncompleteStateBox incompleteStateBox = obj instanceof IncompleteStateBox ? (IncompleteStateBox) obj : null;
        return (incompleteStateBox == null || (incomplete = incompleteStateBox.state) == null) ? obj : incomplete;
    }

    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m557updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM430getMinimpl = TextRange.m430getMinimpl(j);
        int iM429getMaximpl = TextRange.m429getMaximpl(j);
        if (TextRange.m430getMinimpl(j2) < TextRange.m429getMaximpl(j) && TextRange.m430getMinimpl(j) < TextRange.m429getMaximpl(j2)) {
            if (TextRange.m430getMinimpl(j2) <= TextRange.m430getMinimpl(j) && TextRange.m429getMaximpl(j) <= TextRange.m429getMaximpl(j2)) {
                iM430getMinimpl = TextRange.m430getMinimpl(j2);
                iM429getMaximpl = iM430getMinimpl;
            } else {
                if (TextRange.m430getMinimpl(j) <= TextRange.m430getMinimpl(j2) && TextRange.m429getMaximpl(j2) <= TextRange.m429getMaximpl(j)) {
                    iM429getMaximpl -= TextRange.m428getLengthimpl(j2);
                } else {
                    if (iM430getMinimpl < TextRange.m429getMaximpl(j2) && TextRange.m430getMinimpl(j2) <= iM430getMinimpl) {
                        iM430getMinimpl = TextRange.m430getMinimpl(j2);
                        iM429getMaximpl -= TextRange.m428getLengthimpl(j2);
                    } else {
                        iM429getMaximpl = TextRange.m430getMinimpl(j2);
                    }
                }
            }
        } else if (iM429getMaximpl > TextRange.m430getMinimpl(j2)) {
            iM430getMinimpl -= TextRange.m428getLengthimpl(j2);
            iM429getMaximpl -= TextRange.m428getLengthimpl(j2);
        }
        return UnsignedKt.TextRange(iM430getMinimpl, iM429getMaximpl);
    }

    public static final UndispatchedCoroutine updateUndispatchedCompletion(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        UndispatchedCoroutine undispatchedCoroutine = null;
        if (!(continuation instanceof CoroutineStackFrame)) {
            return null;
        }
        if (!(coroutineContext.get(UndispatchedMarker.INSTANCE) != null)) {
            return null;
        }
        CoroutineStackFrame callerFrame = (CoroutineStackFrame) continuation;
        while (true) {
            if ((callerFrame instanceof DispatchedCoroutine) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                break;
            }
            if (callerFrame instanceof UndispatchedCoroutine) {
                undispatchedCoroutine = (UndispatchedCoroutine) callerFrame;
                break;
            }
        }
        if (undispatchedCoroutine != null) {
            undispatchedCoroutine.saveThreadContext(coroutineContext, obj);
        }
        return undispatchedCoroutine;
    }

    public static final void validateMinMaxLines(int i, int i2) {
        if (i > 0 && i2 > 0) {
            if (!(i <= i2)) {
                throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("minLines ", i, " must be less than or equal to maxLines ", i2).toString());
            }
            return;
        }
        throw new IllegalArgumentException(("both minLines " + i + " and maxLines " + i2 + " must be greater than zero").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object withTimeoutOrNull(long r7, kotlin.jvm.functions.Function2 r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1 r0 = (kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1 r0 = new kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            kotlin.jvm.internal.Ref$ObjectRef r7 = r0.L$1
            throwOnFailure(r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L2a
            goto L58
        L2a:
            r8 = move-exception
            goto L5c
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            throwOnFailure(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L3e
            return r3
        L3e:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            r0.getClass()     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r0.L$1 = r10     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r0.label = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            kotlinx.coroutines.TimeoutCoroutine r2 = new kotlinx.coroutines.TimeoutCoroutine     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r2.<init>(r7, r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r10.element = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            java.lang.Object r10 = setupTimeout(r2, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            if (r10 != r1) goto L58
            return r1
        L58:
            return r10
        L59:
            r7 = move-exception
            r8 = r7
            r7 = r10
        L5c:
            kotlinx.coroutines.Job r9 = r8.coroutine
            java.lang.Object r7 = r7.element
            if (r9 != r7) goto L63
            return r3
        L63:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.withTimeoutOrNull(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void writeUInt(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void writeUInt16(ByteArrayOutputStream byteArrayOutputStream, int i) {
        writeUInt(byteArrayOutputStream, i, 2);
    }

    public abstract int align$foundation_layout_release(int i, LayoutDirection layoutDirection);

    @Override // kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor serialDescriptor) {
        return this;
    }

    public abstract Intent createIntent(ComponentActivity componentActivity, Object obj);

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean decodeBoolean() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public boolean decodeBooleanElement(SerialDescriptor serialDescriptor, int i) {
        return decodeBoolean();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract byte decodeByte();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public byte decodeByteElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        return decodeByte();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char decodeChar() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public char decodeCharElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        return decodeChar();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double decodeDouble() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public double decodeDoubleElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        return decodeDouble();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int decodeEnum(SerialDescriptor serialDescriptor) {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float decodeFloat() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public float decodeFloatElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        return decodeFloat();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder decodeInline(SerialDescriptor serialDescriptor) {
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public Decoder decodeInlineElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        return decodeInline(primitiveArrayDescriptor.getElementDescriptor(i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract int decodeInt();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int decodeIntElement(SerialDescriptor serialDescriptor, int i) {
        return decodeInt();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract long decodeLong();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public long decodeLongElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        return decodeLong();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public void decodeNull() {
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public Object decodeNullableSerializableElement(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor, int i, KSerializer kSerializer, Object obj) {
        if (kSerializer.getDescriptor().isNullable() || decodeNotNullMark()) {
            return decodeSerializableValue$1(kSerializer);
        }
        decodeNull();
        return null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public void decodeSequentially() {
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public Object decodeSerializableElement(SerialDescriptor serialDescriptor, int i, DeserializationStrategy deserializationStrategy, Object obj) {
        return decodeSerializableValue$1(deserializationStrategy);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Object decodeSerializableValue$1(DeserializationStrategy deserializationStrategy) {
        return deserializationStrategy.deserialize(this);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract short decodeShort();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public short decodeShortElement(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        return decodeShort();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String decodeString() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public String decodeStringElement(SerialDescriptor serialDescriptor, int i) {
        return decodeString();
    }

    public void decodeValue() {
        throw new SerializationException(Reflection.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor serialDescriptor) {
    }

    public VectorizedFloatAnimationSpec.AnonymousClass1 getSynchronousResult(ComponentActivity componentActivity, Object obj) {
        return null;
    }

    public abstract Object parseResult(Intent intent, int i);

    /* JADX WARN: Removed duplicated region for block: B:108:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BasicTextField(final java.lang.String r40, final kotlin.jvm.functions.Function1 r41, androidx.compose.ui.Modifier r42, boolean r43, boolean r44, androidx.compose.ui.text.TextStyle r45, androidx.compose.foundation.text.KeyboardOptions r46, androidx.compose.foundation.text.KeyboardActions r47, boolean r48, int r49, androidx.compose.ui.text.input.VisualTransformation r50, kotlin.jvm.functions.Function1 r51, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r52, androidx.compose.ui.graphics.Brush r53, kotlin.jvm.functions.Function3 r54, androidx.compose.runtime.Composer r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instruction units count: 807
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ResultKt.BasicTextField(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
