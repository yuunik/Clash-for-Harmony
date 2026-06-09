package okio;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.graphics.Path;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.os.Trace;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.AndroidOverscrollKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.MagnifierKt$magnifier$4$2$1;
import androidx.compose.foundation.NoOpOverscrollEffect;
import androidx.compose.foundation.OverscrollConfiguration;
import androidx.compose.foundation.OverscrollConfigurationKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.BoxChildData;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1;
import androidx.compose.foundation.lazy.layout.LazyNearestItemsRangeKt$rememberLazyNearestItemsRangeState$1$1;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material.ripple.PlatformRipple;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationRailKt$NavigationRail$1;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SnackbarHostKt$SnackbarHost$2;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$apply$operation$1;
import androidx.compose.runtime.ComposerImpl.CompositionContextImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$2;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3;
import androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1;
import androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.ComposedModifierKt$materialize$result$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorApplier;
import androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.ParagraphStyleKt;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.SpanStyleKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.platform.ImmutableBool;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.core.graphics.TypefaceCompatUtil$Api19Impl;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.startup.StartupException;
import com.github.kr328.clash.MainActivity$onCreate$2$2$1;
import com.github.kr328.clash.R;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.AppKt$App$2;
import com.github.kr328.clash.app.api.LocalKt;
import com.github.kr328.clash.app.api.LocalKt$LocalAPI$1;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.Proxies$Type;
import com.github.kr328.clash.app.api.client.JsonKt;
import com.github.kr328.clash.app.api.client.Types;
import com.github.kr328.clash.app.component.ComposableSingletons$PopupsKt;
import com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1;
import com.github.kr328.clash.app.main.MainPageKt;
import com.github.kr328.clash.app.main.overview.GeneralKt;
import com.github.kr328.clash.app.main.overview.TrafficsKt$Traffics$1;
import com.github.kr328.clash.app.main.profiles.PopupKt$Options$1;
import com.github.kr328.clash.app.main.profiles.creator.ComposableSingletons$CreatePageKt;
import com.github.kr328.clash.app.main.profiles.creator.CreatePageKt$CreatePage$4;
import com.github.kr328.clash.app.main.profiles.creator.CreationState;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.profiles.editor.BasicState;
import com.github.kr328.clash.app.main.profiles.editor.EditPageKt$EditPage$1$1;
import com.github.kr328.clash.app.main.profiles.editor.Page;
import com.github.kr328.clash.app.main.profiles.editor.ViewModel;
import com.github.kr328.clash.app.main.proxy.layout.MeasureType;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$2;
import com.github.kr328.clash.app.main.settings.Category;
import com.github.kr328.clash.app.main.settings.ComposableSingletons$SettingsKt;
import com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3;
import com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$vm$2;
import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.shell.ContentViewer;
import com.github.kr328.clash.app.shell.FilePicker;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.layout.AppLayout;
import com.github.kr328.clash.app.window.layout.AppLayoutKt;
import com.github.kr328.clash.app.window.overlays.OverlaysHostKt;
import com.github.kr328.clash.misc.Logger$warn$1;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KProperty;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class _UtilKt implements ViewCompositionStrategy {
    public static final Symbol CLOSED_EMPTY;
    public static final Symbol DISPOSED_TASK;
    public static ImageVector _add = null;
    public static ImageVector _delete = null;
    public static ImageVector _fileUpload = null;
    public static ImageVector _login = null;
    public static ImageVector _tag = null;
    public static boolean sActionBarFieldsFetched = false;
    public static Method sActionBarOnMenuKeyMethod;
    public static Method sIsTagEnabledMethod;
    public static long sTraceTagApp;
    public static final ImmutableBool Falsey = new ImmutableBool(false);
    public static final Symbol CLOSED = new Symbol("CLOSED", 0);
    public static final byte[] DEFAULT_POSIX_FILE_ATTRIBUTES = {0, 0, -92, -127};
    public static final byte[] DEFAULT_POSIX_FOLDER_ATTRIBUTES = {0, 0, -19, 65};
    public static final Buffer.UnsafeCursor DEFAULT__new_UnsafeCursor = new Buffer.UnsafeCursor();

    static {
        int i = 0;
        DISPOSED_TASK = new Symbol("REMOVED_TASK", i);
        CLOSED_EMPTY = new Symbol("CLOSED_EMPTY", i);
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AnimatedEnterExitImpl(androidx.compose.animation.core.Transition r24, kotlin.jvm.functions.Function1 r25, androidx.compose.ui.Modifier r26, final androidx.compose.animation.EnterTransitionImpl r27, final androidx.compose.animation.ExitTransitionImpl r28, kotlin.jvm.functions.Function3 r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instruction units count: 1642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.AnimatedEnterExitImpl(androidx.compose.animation.core.Transition, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.animation.EnterTransitionImpl, androidx.compose.animation.ExitTransitionImpl, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AnimatedVisibility(final androidx.compose.animation.core.MutableTransitionState r17, androidx.compose.ui.Modifier r18, androidx.compose.animation.EnterTransitionImpl r19, androidx.compose.animation.ExitTransitionImpl r20, java.lang.String r21, final kotlin.jvm.functions.Function3 r22, androidx.compose.runtime.Composer r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.AnimatedVisibility(androidx.compose.animation.core.MutableTransitionState, androidx.compose.ui.Modifier, androidx.compose.animation.EnterTransitionImpl, androidx.compose.animation.ExitTransitionImpl, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void BugReportPopup(Function0 function0, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-155213356);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Dialog(function0, ComposableSingletons$PopupsKt.f19lambda10, composerImpl, (i2 & 14) | 48);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupsKt$ErrorPopup$1.AnonymousClass1(function0, i, 1);
    }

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
    public static final void CompositionLocalProvider(ProvidedValue[] providedValueArr, Function2 function2, Composer composer, int i) {
        PersistentMap persistentMapUpdateProviderMapGroup;
        boolean z;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1390796515);
        PersistentMap persistentMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
        composerImpl.startGroup(201, Utf8.provider);
        composerImpl.startGroup(203, Utf8.providerValues);
        VectorPainter$composeVector$1 vectorPainter$composeVector$1 = new VectorPainter$composeVector$1(providedValueArr, 8, persistentMapCurrentCompositionLocalScope);
        Utf8.beforeCheckcastToFunctionOfArity(2, vectorPainter$composeVector$1);
        PersistentMap persistentMap = (PersistentMap) vectorPainter$composeVector$1.invoke((Object) composerImpl, (Object) 1);
        composerImpl.end(false);
        if (composerImpl.inserting) {
            persistentMapUpdateProviderMapGroup = composerImpl.updateProviderMapGroup(persistentMapCurrentCompositionLocalScope, persistentMap);
            composerImpl.writerHasAProvider = true;
            z = false;
        } else {
            SlotReader slotReader = composerImpl.reader;
            PersistentMap persistentMap2 = (PersistentMap) slotReader.groupGet(slotReader.currentGroup, 0);
            SlotReader slotReader2 = composerImpl.reader;
            PersistentMap persistentMap3 = (PersistentMap) slotReader2.groupGet(slotReader2.currentGroup, 1);
            if (composerImpl.getSkipping() && UnsignedKt.areEqual(persistentMap3, persistentMap)) {
                composerImpl.groupNodeCount = composerImpl.reader.skipGroup() + composerImpl.groupNodeCount;
                z = false;
                persistentMapUpdateProviderMapGroup = persistentMap2;
            } else {
                persistentMapUpdateProviderMapGroup = composerImpl.updateProviderMapGroup(persistentMapCurrentCompositionLocalScope, persistentMap);
                z = !UnsignedKt.areEqual(persistentMapUpdateProviderMapGroup, persistentMap2);
            }
        }
        if (z && !composerImpl.inserting) {
            ((SparseArray) composerImpl.providerUpdates.delegate).put(composerImpl.reader.currentGroup, persistentMapUpdateProviderMapGroup);
        }
        boolean z2 = composerImpl.providersInvalid;
        IntStack intStack = composerImpl.providersInvalidStack;
        intStack.push(z2 ? 1 : 0);
        composerImpl.providersInvalid = z;
        composerImpl.providerCache = persistentMapUpdateProviderMapGroup;
        composerImpl.m162startBaiHCIY(Utf8.compositionLocalMap, 202, persistentMapUpdateProviderMapGroup, 0);
        function2.invoke(composerImpl, Integer.valueOf((i >> 3) & 14));
        composerImpl.end(false);
        composerImpl.end(false);
        composerImpl.providersInvalid = intStack.pop() != 0;
        composerImpl.providerCache = null;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(providedValueArr, function2, i, 11);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* JADX WARN: Type inference failed for: r5v30, types: [androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CoreTextField(final androidx.compose.ui.text.input.TextFieldValue r58, kotlin.jvm.functions.Function1 r59, androidx.compose.ui.Modifier r60, androidx.compose.ui.text.TextStyle r61, androidx.compose.ui.text.input.VisualTransformation r62, kotlin.jvm.functions.Function1 r63, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r64, androidx.compose.ui.graphics.Brush r65, boolean r66, int r67, int r68, androidx.compose.ui.text.input.ImeOptions r69, androidx.compose.foundation.text.KeyboardActions r70, boolean r71, boolean r72, kotlin.jvm.functions.Function3 r73, androidx.compose.runtime.Composer r74, int r75, int r76, int r77) {
        /*
            Method dump skipped, instruction units count: 2205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.CoreTextField(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.ui.graphics.Brush, boolean, int, int, androidx.compose.ui.text.input.ImeOptions, androidx.compose.foundation.text.KeyboardActions, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void CoreTextFieldRootBox(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, Function2 function2, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-20551815);
        composerImpl.startReplaceableGroup(733328855);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, true, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifier);
        int i2 = ((((((i & 14) | 384) << 3) & 112) << 9) & 7168) | 6;
        if (!(composerImpl.applier instanceof Applier)) {
            invalidApplier();
            throw null;
        }
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
            composerImpl.createNode(shapesKt$LocalShapes$1);
        } else {
            composerImpl.useNode();
        }
        composerImpl.reusing = false;
        m659setimpl(composerImpl, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m((i2 >> 3) & 112, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
        ActualKt.ContextMenuArea(textFieldSelectionManager, function2, composerImpl, ((i >> 3) & 112) | 8);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new NavigationRailKt$NavigationRail$1(modifier, textFieldSelectionManager, function2, i, 4);
    }

    public static final long CornerRadius(float f, float f2) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
        int i = CornerRadius.$r8$clinit;
        return jFloatToIntBits;
    }

    public static final void CreatePage(Function0 function0, Function1 function1, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1270223940);
        int i3 = 4;
        int i4 = 2;
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        int i5 = 0;
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            if (objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = mutableStateOf$default(CreationState.None.INSTANCE);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            MutableState mutableState = (MutableState) objNextSlot;
            Okio.SubpageLayout(25014, 8, composerImpl, null, ComposableSingletons$CreatePageKt.f66lambda1, Okio.composableLambda(composerImpl, 390733513, new CanvasKt$Canvas$1(mutableState, function1, i2, 20)), Okio.composableLambda(composerImpl, 535143208, new PopupsKt$ErrorPopup$1.AnonymousClass1(function0, i2, i3)), Okio.composableLambda(composerImpl, 1789468463, new MainPageKt.AnonymousClass1.AnonymousClass2(mutableState, i4)));
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CreatePageKt$CreatePage$4(function0, function1, i, i5);
    }

    public static final void Dialog(Function0 function0, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1754691967);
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
            OverlaysHostKt.m542Overlay4pNj0vI(function0, null, null, null, null, 0L, Okio.composableLambda(composerImpl, 1232004254, new LocalKt.AnonymousClass2(function2, i2, 26)), composerImpl, (i2 & 14) | 1572864, 62);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupsKt$ErrorPopup$1(function0, function2, i, 3);
    }

    /* JADX INFO: renamed from: DpOffset-YgX7TsA, reason: not valid java name */
    public static final long m645DpOffsetYgX7TsA(float f, float f2) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
        int i = DpOffset.$r8$clinit;
        return jFloatToIntBits;
    }

    /* JADX INFO: renamed from: DpSize-YgX7TsA, reason: not valid java name */
    public static final long m646DpSizeYgX7TsA(float f, float f2) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
        int i = DpSize.$r8$clinit;
        return jFloatToIntBits;
    }

    public static final void EditPage(Function0 function0, ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-940060086);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objNextSlot == artificialStackFrames) {
            objNextSlot = new BasicState(viewModel.getAttributes().name, viewModel.getAttributes().remoteURL);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        BasicState basicState = (BasicState) objNextSlot;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (objNextSlot2 == artificialStackFrames) {
            String str = viewModel.getAttributes().updateExpr;
            objNextSlot2 = mutableStateOf$default(str.length() == 0 ? new AutoUpdateExpr(AutoUpdateExpr.Mode.Disabled, "") : str.startsWith("@every") ? new AutoUpdateExpr(AutoUpdateExpr.Mode.FixedInterval, StringsKt__StringsKt.trim(StringsKt__StringsKt.removePrefix("@every", str)).toString()) : UnsignedKt.areEqual(str, "@daily") ? new AutoUpdateExpr(AutoUpdateExpr.Mode.Daily, "") : UnsignedKt.areEqual(str, "@weekly") ? new AutoUpdateExpr(AutoUpdateExpr.Mode.Weekly, "") : new AutoUpdateExpr(AutoUpdateExpr.Mode.CronExpr, StringsKt__StringsKt.trim(str).toString()));
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot2;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot3 = composerImpl.nextSlot();
        Page page = Page.Basic;
        if (objNextSlot3 == artificialStackFrames) {
            objNextSlot3 = mutableStateOf$default(page);
            composerImpl.updateValue(objNextSlot3);
        }
        composerImpl.end(false);
        MutableState mutableState2 = (MutableState) objNextSlot3;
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
            invalidApplier();
            throw null;
        }
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
            composerImpl.createNode(shapesKt$LocalShapes$1);
        } else {
            composerImpl.useNode();
        }
        composerImpl.reusing = false;
        m659setimpl(composerImpl, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        composableLambdaImplMaterializerOf.invoke((Object) _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), (Object) composerImpl, (Object) 0);
        composerImpl.startReplaceableGroup(2058660585);
        FilePicker filePickerRememberFilePicker = Okio.rememberFilePicker(composerImpl);
        composerImpl.startReplaceableGroup(-793626779);
        Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(context);
        Object objNextSlot4 = composerImpl.nextSlot();
        if (zChanged || objNextSlot4 == artificialStackFrames) {
            objNextSlot4 = new ContentViewer(context);
            composerImpl.updateValue(objNextSlot4);
        }
        composerImpl.end(false);
        ContentViewer contentViewer = (ContentViewer) objNextSlot4;
        composerImpl.end(false);
        EditPage$lambda$7$PageItem(mutableState2, page, Okio.composableLambda(composerImpl, -1186685964, new EditPageKt$EditPage$1$1(function0, basicState, viewModel, i, contentViewer, filePickerRememberFilePicker, mutableState2, mutableState)), composerImpl);
        EditPage$lambda$7$PageItem(mutableState2, Page.AutoUpdate, Okio.composableLambda(composerImpl, 1545147485, new VectorPainter$composeVector$1(mutableState2, 13, mutableState)), composerImpl);
        EditPage$lambda$7$PageItem(mutableState2, Page.Providers, Okio.composableLambda(composerImpl, 1239512956, new PopupKt$Options$1(mutableState2, viewModel, contentViewer, filePickerRememberFilePicker, 1)), composerImpl);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(function0, viewModel, i, 22);
    }

    public static final void EditPage$lambda$7$PageItem(MutableState mutableState, Page page, ComposableLambdaImpl composableLambdaImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(787634937);
        int i = 1;
        boolean z = ((Page) mutableState.getValue()) == page;
        AnimatedVisibility(z, SizeKt.FillWholeMaxSize, EnterExitTransitionKt.expandVertically$default(), EnterExitTransitionKt.shrinkVertically$default(), (String) null, Okio.composableLambda(composerImpl, -426043439, new PopupsKt$ErrorPopup$1.AnonymousClass2(composableLambdaImpl, 54, i)), composerImpl, 200112, 16);
        composerImpl.end(false);
    }

    public static final void ErrorPopup(Function0 function0, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1828183672);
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
            Dialog(function0, Okio.composableLambda(composerImpl, -2074783778, new PopupsKt$ErrorPopup$1(function0, i2, function2)), composerImpl, (i2 & 14) | 48);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupsKt$ErrorPopup$1(function0, function2, i, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: FilledBlock-djqs-MU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m647FilledBlockdjqsMU(androidx.compose.ui.Modifier r16, float r17, float r18, kotlin.jvm.functions.Function2 r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.m647FilledBlockdjqsMU(androidx.compose.ui.Modifier, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Group(java.lang.String r19, float r20, float r21, float r22, float r23, float r24, float r25, float r26, java.util.List r27, final kotlin.jvm.functions.Function2 r28, androidx.compose.runtime.Composer r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.Group(java.lang.String, float, float, float, float, float, float, float, java.util.List, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IconButton(kotlin.jvm.functions.Function0 r25, androidx.compose.ui.Modifier r26, boolean r27, androidx.compose.material3.IconButtonColors r28, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r29, kotlin.jvm.functions.Function2 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.IconButton(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.IconButtonColors, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void InboundsProperties(com.github.kr328.clash.app.main.settings.ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1594872047);
        int i2 = 1;
        ActualKt.Screen(null, Okio.composableLambda(composerImpl, 1803585989, new AppKt$AppProperties$1(viewModel, 3)), composerImpl, 48, 1);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$AppProperties$2(viewModel, i, i2);
    }

    /* JADX INFO: renamed from: Item-533V2PY, reason: not valid java name */
    public static final void m648Item533V2PY(final Function0 function0, final Function0 function02, final DataViewModel.Group group, final DataViewModel.Proxy proxy, final boolean z, final long j, Composer composer, final int i) {
        long jM128getSurface0d7_KjU;
        long jM120getOnSurface0d7_KjU;
        String str;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(189173833);
        if (z) {
            composerImpl.startReplaceableGroup(119975174);
            jM128getSurface0d7_KjU = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m126getSecondary0d7_KjU();
        } else {
            composerImpl.startReplaceableGroup(119975239);
            jM128getSurface0d7_KjU = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m128getSurface0d7_KjU();
        }
        composerImpl.end(false);
        State stateM5animateColorAsStateeuL9pac = SingleValueAnimationKt.m5animateColorAsStateeuL9pac(jM128getSurface0d7_KjU, null, null, composerImpl, 0, 14);
        if (z) {
            composerImpl.startReplaceableGroup(119975377);
            jM120getOnSurface0d7_KjU = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m118getOnSecondary0d7_KjU();
        } else {
            composerImpl.startReplaceableGroup(119975444);
            jM120getOnSurface0d7_KjU = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m120getOnSurface0d7_KjU();
        }
        composerImpl.end(false);
        State stateM5animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m5animateColorAsStateeuL9pac(jM120getOnSurface0d7_KjU, null, null, composerImpl, 0, 14);
        BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        float f = 2;
        Modifier modifierM169clickableXHw0xAI$default = ActualKt.m169clickableXHw0xAI$default(ClipKt.clip(Sui.m677padding3ABfNKs(SizeKt.FillWholeMaxWidth, f), getShapes(composerImpl).medium), group.type == Proxies$Type.Selector, null, function0, 6);
        composerImpl.startReplaceableGroup(119975831);
        Modifier modifierM167borderxT4_qwU = !z ? ActualKt.m167borderxT4_qwU(companion, 1, getColorScheme(composerImpl).m127getSecondaryContainer0d7_KjU(), getShapes(composerImpl).medium) : companion;
        composerImpl.end(false);
        Modifier modifierM609backgroundbw27NRU$default = Okio.m609backgroundbw27NRU$default(modifierM169clickableXHw0xAI$default.then(modifierM167borderxT4_qwU), ((Color) stateM5animateColorAsStateeuL9pac.getValue()).value);
        float f2 = 5;
        Modifier modifierM677padding3ABfNKs = Sui.m677padding3ABfNKs(modifierM609backgroundbw27NRU$default, f2);
        composerImpl.startReplaceableGroup(693286680);
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
        Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM677padding3ABfNKs);
        boolean z2 = composerImpl.applier instanceof Applier;
        if (!z2) {
            invalidApplier();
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
        m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass1);
        CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
        m659setimpl(composerImpl, density, anonymousClass12);
        CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
        m659setimpl(composerImpl, layoutDirection, anonymousClass13);
        CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), composerImpl, 2058660585);
        Modifier modifierM677padding3ABfNKs2 = Sui.m677padding3ABfNKs(RowScope.weight$default(RowScopeInstance.INSTANCE, companion), f);
        composerImpl.startReplaceableGroup(-483455358);
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierM677padding3ABfNKs2);
        if (!z2) {
            invalidApplier();
            throw null;
        }
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
            composerImpl.createNode(shapesKt$LocalShapes$1);
        } else {
            composerImpl.useNode();
        }
        composerImpl.reusing = false;
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyColumnMeasurePolicy, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585);
        TextKt.m161TextfLXpl1I(proxy.type.name(), null, ((Color) stateM5animateColorAsStateeuL9pac2.getValue()).value, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, null, getTypography(composerImpl).bodySmall, composerImpl, 0, 3072, 24570);
        Density density3 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        TextStyle textStyle = getTypography(composerImpl).labelMedium;
        String str2 = proxy.name;
        long j2 = ((Color) stateM5animateColorAsStateeuL9pac2.getValue()).value;
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(density3) | composerImpl.changed(textStyle);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = new Dp((density3.mo31toDpGaN1DYA(textStyle.paragraphStyle.lineHeight) * f) + f2);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        TextKt.m161TextfLXpl1I(str2, SizeKt.m57height3ABfNKs(companion, ((Dp) objNextSlot).value), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, null, textStyle, composerImpl, 0, 3072, 24568);
        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f2), composerImpl, 6);
        DataViewModel.Proxy.Delay delay = proxy.delay;
        if (delay != null) {
            str = UInt.m559toStringimpl(delay.max) + "ms(" + UInt.m559toStringimpl(delay.mean) + "ms)";
        } else {
            str = "";
        }
        TextKt.m161TextfLXpl1I(str, null, ((Color) stateM5animateColorAsStateeuL9pac2.getValue()).value, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, null, getTypography(composerImpl).bodySmall, composerImpl, 0, 3072, 24570);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        IconKt.m137Iconww6aTOc(Sui.getFlashOn(), (String) null, SizeKt.m58size3ABfNKs(Sui.m677padding3ABfNKs(ActualKt.m169clickableXHw0xAI$default(ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape), false, null, function02, 7), 8), 20), j, composerImpl, ((i >> 6) & 7168) | 48, 0);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.github.kr328.clash.app.main.proxy.ItemKt$Item$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                _UtilKt.m648Item533V2PY(function0, function02, group, proxy, z, j, (Composer) obj, _UtilKt.updateChangedFlags(i | 1));
                return Unit.INSTANCE;
            }
        };
    }

    public static final void LazyLayoutPinnableItem(Object obj, int i, LazyLayoutPinnedItemList lazyLayoutPinnedItemList, Function2 function2, Composer composer, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-2079116560);
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(obj) | composerImpl.changed(lazyLayoutPinnedItemList);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (zChanged || objNextSlot == artificialStackFrames) {
            objNextSlot = new LazyLayoutPinnableItem(obj, lazyLayoutPinnedItemList);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) objNextSlot;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyLayoutPinnableItem.index$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = lazyLayoutPinnableItem.parentHandle$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = lazyLayoutPinnableItem._parentPinnableContainer$delegate;
        parcelableSnapshotMutableState.setValue(Integer.valueOf(i));
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = PinnableContainerKt.LocalPinnableContainer;
        LazyLayoutPinnableItem lazyLayoutPinnableItem2 = (LazyLayoutPinnableItem) composerImpl.consume(dynamicProvidableCompositionLocal);
        Snapshot snapshotCreateTransparentSnapshotWithNoParentReadObserver = SnapshotKt.createTransparentSnapshotWithNoParentReadObserver((Snapshot) SnapshotKt.threadSnapshot.get(), null, false);
        try {
            Snapshot snapshotMakeCurrent = snapshotCreateTransparentSnapshotWithNoParentReadObserver.makeCurrent();
            try {
                if (lazyLayoutPinnableItem2 != ((LazyLayoutPinnableItem) parcelableSnapshotMutableState3.getValue())) {
                    parcelableSnapshotMutableState3.setValue(lazyLayoutPinnableItem2);
                    if (lazyLayoutPinnableItem.getPinsCount() > 0) {
                        LazyLayoutPinnableItem lazyLayoutPinnableItem3 = (LazyLayoutPinnableItem) parcelableSnapshotMutableState2.getValue();
                        if (lazyLayoutPinnableItem3 != null) {
                            lazyLayoutPinnableItem3.release();
                        }
                        if (lazyLayoutPinnableItem2 != null) {
                            lazyLayoutPinnableItem2.pin();
                        } else {
                            lazyLayoutPinnableItem2 = null;
                        }
                        parcelableSnapshotMutableState2.setValue(lazyLayoutPinnableItem2);
                    }
                }
                snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged2 = composerImpl.changed(lazyLayoutPinnableItem);
                Object objNextSlot2 = composerImpl.nextSlot();
                if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = new MagnifierKt$magnifier$4.AnonymousClass3(15, lazyLayoutPinnableItem);
                    composerImpl.updateValue(objNextSlot2);
                }
                composerImpl.end(false);
                UnsignedKt.DisposableEffect(lazyLayoutPinnableItem, (Function1) objNextSlot2, composerImpl);
                CompositionLocalProvider(new ProvidedValue[]{dynamicProvidableCompositionLocal.provides(lazyLayoutPinnableItem)}, function2, composerImpl, ((i2 >> 6) & 112) | 8);
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                    return;
                }
                recomposeScopeImplEndRestartGroup.block = new SnackbarHostKt$SnackbarHost$2(obj, i, lazyLayoutPinnedItemList, function2, i2);
            } finally {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
            }
        } catch (Throwable th) {
            snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
            throw th;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v6 ??, still in use, count: 1, list:
          (r12v6 ?? I:java.lang.Object) from 0x012b: INVOKE (r11v1 ?? I:androidx.compose.runtime.ComposerImpl), (r12v6 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:300)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    /* JADX INFO: renamed from: MeasuredLayoutHints-RfXq3Jk, reason: not valid java name */
    public static final void m649MeasuredLayoutHintsRfXq3Jk(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v6 ??, still in use, count: 1, list:
          (r12v6 ?? I:java.lang.Object) from 0x012b: INVOKE (r11v1 ?? I:androidx.compose.runtime.ComposerImpl), (r12v6 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:300)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r17v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:88)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
        */

    public static final void Options(Function0 function0, Function1 function1, com.github.kr328.clash.app.main.profiles.ViewModel viewModel, Profiles.Profile profile, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-647403479);
        Dialog(function0, Okio.composableLambda(composerImpl, -1505497857, new PopupKt$Options$1(profile, function1, viewModel, function0, 0)), composerImpl, (i & 14) | 48);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CrossfadeKt$Crossfade$5$1(function0, function1, viewModel, profile, i, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: OutlineBlock-djqs-MU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m650OutlineBlockdjqsMU(androidx.compose.ui.Modifier r16, float r17, float r18, kotlin.jvm.functions.Function2 r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.m650OutlineBlockdjqsMU(androidx.compose.ui.Modifier, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: Path-9cdaXJ4, reason: not valid java name */
    public static final void m651Path9cdaXJ4(final List list, int i, String str, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1478270750);
        if ((i6 & 2) != 0) {
            int i10 = VectorKt.$r8$clinit;
            i7 = 0;
        } else {
            i7 = i;
        }
        String str2 = (i6 & 4) != 0 ? "" : str;
        Brush brush3 = (i6 & 8) != 0 ? null : brush;
        float f8 = (i6 & 16) != 0 ? 1.0f : f;
        Brush brush4 = (i6 & 32) != 0 ? null : brush2;
        float f9 = (i6 & 64) != 0 ? 1.0f : f2;
        float f10 = (i6 & 128) != 0 ? 0.0f : f3;
        if ((i6 & 256) != 0) {
            int i11 = VectorKt.$r8$clinit;
            i8 = 0;
        } else {
            i8 = i2;
        }
        if ((i6 & 512) != 0) {
            int i12 = VectorKt.$r8$clinit;
            i9 = 0;
        } else {
            i9 = i3;
        }
        float f11 = (i6 & 1024) != 0 ? 4.0f : f4;
        float f12 = (i6 & 2048) != 0 ? 0.0f : f5;
        float f13 = (i6 & 4096) != 0 ? 1.0f : f6;
        float f14 = (i6 & 8192) != 0 ? 0.0f : f7;
        VectorComposeKt$Path$1 vectorComposeKt$Path$1 = new Function0() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new PathComponent();
            }
        };
        composerImpl.startReplaceableGroup(1886828752);
        if (!(composerImpl.applier instanceof VectorApplier)) {
            invalidApplier();
            throw null;
        }
        composerImpl.m162startBaiHCIY(null, 125, null, 1);
        composerImpl.nodeExpected = true;
        if (composerImpl.inserting) {
            composerImpl.createNode(new Handshake.AnonymousClass2(vectorComposeKt$Path$1, 4));
        } else {
            composerImpl.useNode();
        }
        m659setimpl(composerImpl, str2, new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((PathComponent) obj).invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, list, new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.pathData = (List) obj2;
                pathComponent.isPathDirty = true;
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, new PathFillType(i7), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                int i13 = ((PathFillType) obj2).value;
                AndroidPath androidPath = pathComponent.renderPath;
                androidPath.getClass();
                androidPath.internalPath.setFillType(i13 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, brush3, new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.fill = (Brush) obj2;
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, Float.valueOf(f8), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.fillAlpha = ((Number) obj2).floatValue();
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, brush4, new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.stroke = (Brush) obj2;
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, Float.valueOf(f9), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.strokeAlpha = ((Number) obj2).floatValue();
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, Float.valueOf(f10), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.strokeLineWidth = ((Number) obj2).floatValue();
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, new StrokeJoin(i9), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.strokeLineJoin = ((StrokeJoin) obj2).value;
                pathComponent.isStrokeDirty = true;
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, new StrokeCap(i8), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.strokeLineCap = ((StrokeCap) obj2).value;
                pathComponent.isStrokeDirty = true;
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, Float.valueOf(f11), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                pathComponent.strokeLineMiter = ((Number) obj2).floatValue();
                pathComponent.isStrokeDirty = true;
                pathComponent.invalidate();
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, Float.valueOf(f12), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                if (!(pathComponent.trimPathStart == fFloatValue)) {
                    pathComponent.trimPathStart = fFloatValue;
                    pathComponent.isTrimPathDirty = true;
                    pathComponent.invalidate();
                }
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, Float.valueOf(f13), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                if (!(pathComponent.trimPathEnd == fFloatValue)) {
                    pathComponent.trimPathEnd = fFloatValue;
                    pathComponent.isTrimPathDirty = true;
                    pathComponent.invalidate();
                }
                return Unit.INSTANCE;
            }
        });
        m659setimpl(composerImpl, Float.valueOf(f14), new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PathComponent pathComponent = (PathComponent) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                if (!(pathComponent.trimPathOffset == fFloatValue)) {
                    pathComponent.trimPathOffset = fFloatValue;
                    pathComponent.isTrimPathDirty = true;
                    pathComponent.invalidate();
                }
                return Unit.INSTANCE;
            }
        });
        composerImpl.end(true);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        final int i13 = i7;
        final String str3 = str2;
        final Brush brush5 = brush3;
        final float f15 = f8;
        final Brush brush6 = brush4;
        final float f16 = f9;
        final float f17 = f10;
        final int i14 = i8;
        final int i15 = i9;
        final float f18 = f11;
        final float f19 = f12;
        final float f20 = f13;
        final float f21 = f14;
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                _UtilKt.m651Path9cdaXJ4(list, i13, str3, brush5, f15, brush6, f16, f17, i14, i15, f18, f19, f20, f21, (Composer) obj, _UtilKt.updateChangedFlags(i4 | 1), _UtilKt.updateChangedFlags(i5), i6);
                return Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ProgressPopup(kotlin.jvm.functions.Function0 r15, kotlin.jvm.functions.Function2 r16, kotlin.jvm.functions.Function2 r17, kotlin.jvm.functions.Function2 r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.ProgressPopup(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void SettingsBody(Composer composer, int i) {
        boolean z;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-777331766);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MutableState mutableStateCreateViewModel = Utf8.createViewModel(SettingsKt$SettingsBody$vm$2.INSTANCE, composerImpl);
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            Object obj = objNextSlot;
            if (objNextSlot == artificialStackFrames) {
                ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = mutableStateOf$default(Category.None);
                composerImpl.updateValue(parcelableSnapshotMutableStateMutableStateOf$default);
                obj = parcelableSnapshotMutableStateMutableStateOf$default;
            }
            composerImpl.end(false);
            MutableState mutableState = (MutableState) obj;
            int iOrdinal = ((AppLayout) composerImpl.consume(AppLayoutKt.LocalAppLayout)).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                composerImpl.startReplaceableGroup(1191543707);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl.changed(mutableState);
                Object objNextSlot2 = composerImpl.nextSlot();
                Object obj2 = objNextSlot2;
                if (zChanged || objNextSlot2 == artificialStackFrames) {
                    MagnifierKt$magnifier$4$2$1 magnifierKt$magnifier$4$2$1 = new MagnifierKt$magnifier$4$2$1(mutableState, 10);
                    composerImpl.updateValue(magnifierKt$magnifier$4$2$1);
                    obj2 = magnifierKt$magnifier$4$2$1;
                }
                composerImpl.end(false);
                Okio.Categories(null, (Function1) obj2, (LaunchMode) Okio.collectAsStateOnVisible(((com.github.kr328.clash.app.main.settings.ViewModel) mutableStateCreateViewModel.getValue()).currentLaunchMode, composerImpl).getValue(), SizeKt.FillWholeMaxSize, composerImpl, 3078, 0);
                if (((Category) mutableState.getValue()) != Category.None) {
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged2 = composerImpl.changed(mutableState);
                    Object objNextSlot3 = composerImpl.nextSlot();
                    Object objM = objNextSlot3;
                    if (zChanged2 || objNextSlot3 == artificialStackFrames) {
                        objM = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 22, composerImpl);
                    }
                    z = false;
                    composerImpl.end(false);
                    ResultKt.LargeDialog((Function0) objM, Okio.composableLambda(composerImpl, -1892902816, new SettingsKt$SettingsBody$3(mutableState, mutableStateCreateViewModel, false ? 1 : 0)), composerImpl, 48);
                } else {
                    z = false;
                }
            } else if (iOrdinal != 2) {
                composerImpl.startReplaceableGroup(1191548438);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceableGroup(1191546238);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifierPadding = Sui.padding(SizeKt.FillWholeMaxSize, ((LayoutInsets) composerImpl.consume(InsetsKt.LocalLayoutInsets)).withoutVertical().asPaddingValues(composerImpl));
                composerImpl.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierPadding);
                boolean z2 = composerImpl.applier instanceof Applier;
                if (!z2) {
                    invalidApplier();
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
                m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass1);
                CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
                m659setimpl(composerImpl, density, anonymousClass12);
                CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
                m659setimpl(composerImpl, layoutDirection, anonymousClass13);
                CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), composerImpl, 2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$4$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ((LayoutInsets) obj3).withoutHorizontal();
                    }
                }, Okio.composableLambda(composerImpl, -113890188, new MainActivity$onCreate$2$2$1(mutableState, mutableStateCreateViewModel)), composerImpl, 54);
                Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 10), composerImpl, 6);
                Modifier modifierThen = RowScope.weight$default(rowScopeInstance, companion).then(SizeKt.FillWholeMaxSize);
                composerImpl.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierThen);
                if (!z2) {
                    invalidApplier();
                    throw null;
                }
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(shapesKt$LocalShapes$1);
                } else {
                    composerImpl.useNode();
                }
                composerImpl.reusing = false;
                composableLambdaImplMaterializerOf2.invoke((Object) _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), (Object) composerImpl, (Object) 0);
                composerImpl.startReplaceableGroup(2058660585);
                if (((Category) mutableState.getValue()) == Category.None) {
                    composerImpl.startReplaceableGroup(-1152408510);
                    z = false;
                    ResultKt.Warning(new BoxChildData(Alignment.Companion.Center), ComposableSingletons$SettingsKt.f188lambda1, composerImpl, 48, 0);
                } else {
                    z = false;
                    composerImpl.startReplaceableGroup(-1152408313);
                    InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$4$3$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return ((LayoutInsets) obj3).withoutHorizontal();
                        }
                    }, Okio.composableLambda(composerImpl, -1469914294, new SettingsKt$SettingsBody$3(mutableStateCreateViewModel, mutableState)), composerImpl, 54);
                }
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z, z, true, z);
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z, z, true, z);
                composerImpl.end(z);
            }
            composerImpl.end(z);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 9);
    }

    public static final long Size(float f, float f2) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
        int i = Size.$r8$clinit;
        return jFloatToIntBits;
    }

    public static final void Statistics(com.github.kr328.clash.app.main.overview.ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1567696292);
        int i2 = 2;
        m652SurfaceBlockOzFHAWw(2, 0, null, 0.0f, 0.0f, Okio.composableLambda(composerImpl, 1141008654, new TrafficsKt$Traffics$1(viewModel, i2)), composerImpl, 196662, 28);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new GeneralKt.AnonymousClass2(viewModel, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.github.kr328.clash.app.main.overview.ComponentsKt$SurfaceBlock$1, kotlin.jvm.internal.Lambda] */
    /* JADX INFO: renamed from: SurfaceBlock-OzFHAWw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m652SurfaceBlockOzFHAWw(final float r20, final float r21, androidx.compose.ui.Modifier r22, float r23, float r24, final kotlin.jvm.functions.Function2 r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.m652SurfaceBlockOzFHAWw(float, float, androidx.compose.ui.Modifier, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TextFieldCursorHandle(androidx.compose.foundation.text.selection.TextFieldSelectionManager r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.TextFieldCursorHandle(androidx.compose.foundation.text.selection.TextFieldSelectionManager, androidx.compose.runtime.Composer, int):void");
    }

    public static final void VisibleEmptyProxy(Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1489690343);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            m648Item533V2PY(new Function0() { // from class: com.github.kr328.clash.app.main.proxy.ItemKt$VisibleEmptyProxy$1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new Function0() { // from class: com.github.kr328.clash.app.main.proxy.ItemKt$VisibleEmptyProxy$2
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new DataViewModel.Group("", Proxies$Type.Selector, EmptyList.INSTANCE), new DataViewModel.Proxy("", Proxies$Type.Direct, null, new DataViewModel.Provider("")), false, Color.Transparent, composerImpl, 221750);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void access$SelectionToolbarAndHandles(androidx.compose.foundation.text.selection.TextFieldSelectionManager r7, boolean r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.access$SelectionToolbarAndHandles(androidx.compose.foundation.text.selection.TextFieldSelectionManager, boolean, androidx.compose.runtime.Composer, int):void");
    }

    public static final com.github.kr328.clash.app.main.settings.ViewModel access$SettingsBody$lambda$0(State state) {
        return (com.github.kr328.clash.app.main.settings.ViewModel) state.getValue();
    }

    public static final void access$StatisticLine(String str, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl;
        Function2 function22;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(736506874);
        if ((i & 14) == 0) {
            i2 = (composerImpl2.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl2.changedInstance(function2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && composerImpl2.getSkipping()) {
            composerImpl2.skipToGroupEnd();
            composerImpl = composerImpl2;
            function22 = function2;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM56defaultMinSizeVpY3zN4$default = SizeKt.m56defaultMinSizeVpY3zN4$default(Sui.m679paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 2, 1), 0.0f, 34, 1);
            Arrangement$Center$1 arrangement$Center$1 = Arrangement.SpaceBetween;
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            composerImpl2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$Center$1, vertical, composerImpl2);
            composerImpl2.startReplaceableGroup(-1323940314);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM56defaultMinSizeVpY3zN4$default);
            boolean z = composerImpl2.applier instanceof Applier;
            if (!z) {
                invalidApplier();
                throw null;
            }
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl2.useNode();
            }
            composerImpl2.reusing = false;
            CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
            m659setimpl(composerImpl2, measurePolicyRowMeasurePolicy, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            m659setimpl(composerImpl2, density, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            m659setimpl(composerImpl2, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
            TextKt.m161TextfLXpl1I(str, null, ((ColorScheme) composerImpl2.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl2, i3 & 14, 0, 32762);
            composerImpl = composerImpl2;
            composerImpl.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion);
            if (!z) {
                invalidApplier();
                throw null;
            }
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl.useNode();
            }
            composerImpl.reusing = false;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585);
            function22 = function2;
            function22.invoke(composerImpl, Integer.valueOf((i3 >> 3) & 14));
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, false, true, false);
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(str, function22, i, 17);
    }

    /* JADX INFO: renamed from: access$animateBorderStrokeAsState-NuRrP5Q, reason: not valid java name */
    public static final MutableState m653access$animateBorderStrokeAsStateNuRrP5Q(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f2, Composer composer, int i) {
        State stateRememberUpdatedState;
        State stateRememberUpdatedState2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1633063017);
        MutableState mutableStateCollectIsFocusedAsState = Okio.collectIsFocusedAsState(interactionSource, composerImpl, (i >> 6) & 14);
        textFieldColors.getClass();
        composerImpl.startReplaceableGroup(-1877482635);
        long j = !z ? textFieldColors.disabledIndicatorColor : z2 ? textFieldColors.errorIndicatorColor : ((Boolean) Okio.collectIsFocusedAsState(interactionSource, composerImpl, (((i & 7168) | (((i & 14) | (i & 112)) | (i & 896))) >> 6) & 14).getValue()).booleanValue() ? textFieldColors.focusedIndicatorColor : textFieldColors.unfocusedIndicatorColor;
        if (z) {
            composerImpl.startReplaceableGroup(715730990);
            stateRememberUpdatedState = SingleValueAnimationKt.m4animateColorAsStateKTwxG1Y(j, Okio.tween$default(150, null, 6), composerImpl, 48);
        } else {
            composerImpl.startReplaceableGroup(715731095);
            stateRememberUpdatedState = rememberUpdatedState(new Color(j), composerImpl);
        }
        State state = stateRememberUpdatedState;
        composerImpl.end(false);
        composerImpl.end(false);
        float f3 = ((Boolean) mutableStateCollectIsFocusedAsState.getValue()).booleanValue() ? f : f2;
        if (z) {
            composerImpl.startReplaceableGroup(-1927801001);
            TweenSpec tweenSpecTween$default = Okio.tween$default(150, null, 6);
            SpringSpec springSpec = AnimateAsStateKt.defaultAnimation;
            composerImpl.startReplaceableGroup(704104481);
            stateRememberUpdatedState2 = AnimateAsStateKt.animateValueAsState(new Dp(f3), VectorConvertersKt.DpToVector, tweenSpecTween$default, null, null, null, composerImpl, 384, 24);
            composerImpl.end(false);
        } else {
            composerImpl.startReplaceableGroup(-1927800903);
            stateRememberUpdatedState2 = rememberUpdatedState(new Dp(f2), composerImpl);
        }
        composerImpl.end(false);
        MutableState mutableStateRememberUpdatedState = rememberUpdatedState(new BorderStroke(((Dp) stateRememberUpdatedState2.getValue()).value, new SolidColor(((Color) state.getValue()).value)), composerImpl);
        composerImpl.end(false);
        return mutableStateRememberUpdatedState;
    }

    public static final int access$binarySearch(int i, MutableVector mutableVector) {
        int i2 = mutableVector.size - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = mutableVector.content;
            int i5 = ((IntervalList.Interval) objArr[i4]).startIndex;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((IntervalList.Interval) objArr[i3]).startIndex) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    public static final boolean access$containsMark(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 67108864) != 0;
    }

    public static final Rect access$getCursorRectInScroller(MeasureScope measureScope, int i, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z, int i2) {
        Rect cursorRect = textLayoutResult != null ? textLayoutResult.getCursorRect(transformedText.offsetMapping.originalToTransformed(i)) : Rect.Zero;
        int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(TextFieldCursorKt.DefaultCursorThickness);
        float f = cursorRect.left;
        return new Rect(z ? (i2 - f) - iMo30roundToPx0680j_4 : f, cursorRect.top, z ? i2 - f : iMo30roundToPx0680j_4 + f, cursorRect.bottom);
    }

    public static final int access$groupSize(int[] iArr, int i) {
        return iArr[(i * 5) + 3];
    }

    public static final boolean access$hasAux(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 268435456) != 0;
    }

    public static final Object[] access$insertEntryAtIndex(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        FilesKt__UtilsKt.copyInto$default(objArr, objArr2, 0, i, 6);
        System.arraycopy(objArr, i, objArr2, i + 2, objArr.length - i);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final boolean access$isNode(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 1073741824) != 0;
    }

    public static final int access$locationOf(ArrayList arrayList, int i, int i2) {
        int iSearch = search(arrayList, i, i2);
        return iSearch >= 0 ? iSearch : -(iSearch + 1);
    }

    /* JADX INFO: renamed from: access$measureIntrinsicSize-rqJ1uqs, reason: not valid java name */
    public static final long m654access$measureIntrinsicSizerqJ1uqs(LayoutNodeSubcompositionsState.Scope scope, MeasureType measureType, long j, Function2 function2) {
        Integer numValueOf;
        List listSubcompose = scope.subcompose(measureType, function2);
        ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(listSubcompose, 10));
        Iterator it = ((MutableVector.MutableVectorList) listSubcompose).iterator();
        while (it.hasNext()) {
            arrayList.add(((Measurable) it.next()).mo333measureBRTryo0(j));
        }
        Iterator it2 = arrayList.iterator();
        Integer numValueOf2 = null;
        if (it2.hasNext()) {
            numValueOf = Integer.valueOf(((Placeable) it2.next()).width);
            while (it2.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((Placeable) it2.next()).width);
                if (numValueOf.compareTo(numValueOf3) < 0) {
                    numValueOf = numValueOf3;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            numValueOf2 = Integer.valueOf(((Placeable) it3.next()).height);
            while (it3.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(((Placeable) it3.next()).height);
                if (numValueOf2.compareTo(numValueOf4) < 0) {
                    numValueOf2 = numValueOf4;
                }
            }
        }
        return UnsignedKt.IntSize(iIntValue, numValueOf2 != null ? numValueOf2.intValue() : 0);
    }

    public static final int access$nodeCount(int[] iArr, int i) {
        return iArr[(i * 5) + 1] & 67108863;
    }

    public static final Object[] access$removeEntryAtIndex(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 2];
        FilesKt__UtilsKt.copyInto$default(objArr, objArr2, 0, i, 6);
        int i2 = i + 2;
        System.arraycopy(objArr, i2, objArr2, i, objArr.length - i2);
        return objArr2;
    }

    public static final int access$slotAnchor(int[] iArr, int i) {
        int i2 = i * 5;
        return countOneBits(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    public static final void access$updateGroupSize(int[] iArr, int i, int i2) {
        Utf8.runtimeCheck(i2 >= 0);
        iArr[(i * 5) + 3] = i2;
    }

    public static final void access$updateNodeCount(int[] iArr, int i, int i2) {
        Utf8.runtimeCheck(i2 >= 0 && i2 < 67108863);
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & (-67108864));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object animateScrollBy(androidx.compose.foundation.gestures.ScrollableState r5, float r6, androidx.compose.animation.core.AnimationSpec r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$1 r0 = (androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$1 r0 = new androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.jvm.internal.Ref$FloatRef r5 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.Ref$FloatRef r8 = new kotlin.jvm.internal.Ref$FloatRef
            r8.<init>()
            androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2 r2 = new androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2
            r4 = 0
            r2.<init>(r6, r7, r8, r4)
            r0.L$0 = r8
            r0.label = r3
            androidx.compose.foundation.MutatePriority r6 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r5 = r5.scroll(r6, r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = r8
        L4d:
            float r5 = r5.element
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.animateScrollBy(androidx.compose.foundation.gestures.ScrollableState, float, androidx.compose.animation.core.AnimationSpec, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: checkArithmetic--R2X_6o, reason: not valid java name */
    public static final void m655checkArithmeticR2X_6o(long j) {
        if (!(!m657isUnspecifiedR2X_6o(j))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
    }

    public static final void checkOffsetAndCount(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final MutableState collectAsState(Flow flow, Boolean bool, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-606625098);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        SnapshotStateKt__SnapshotFlowKt$collectAsState$1 snapshotStateKt__SnapshotFlowKt$collectAsState$1 = new SnapshotStateKt__SnapshotFlowKt$collectAsState$1(emptyCoroutineContext, flow, null);
        composerImpl.startReplaceableGroup(-1703169085);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        if (objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = mutableStateOf$default(bool);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot;
        UnsignedKt.LaunchedEffect(flow, emptyCoroutineContext, new SnapshotStateKt__ProduceStateKt$produceState$3(snapshotStateKt__SnapshotFlowKt$collectAsState$1, mutableState, null), composerImpl);
        composerImpl.end(false);
        composerImpl.end(false);
        return mutableState;
    }

    public static final Modifier composed(Modifier modifier, Function1 function1, Function3 function3) {
        return modifier.then(new ComposedModifier(function1, function3));
    }

    public static /* synthetic */ Modifier composed$default(Modifier modifier, Function3 function3) {
        return composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, function3);
    }

    public static DynamicProvidableCompositionLocal compositionLocalOf$default(Function0 function0) {
        return new DynamicProvidableCompositionLocal(StructuralEqualityPolicy.INSTANCE, function0);
    }

    public static boolean copyToFile(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            closeQuietly(fileOutputStream);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (IOException e) {
                    e = e;
                    fileOutputStream2 = fileOutputStream;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    closeQuietly(fileOutputStream2);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    closeQuietly(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public static final int countOneBits(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static Handler createAsync(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e) {
            e = e;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final Object decode(ResponseBody responseBody, TypeReference typeReference) throws IOException {
        BufferedSource bufferedSource;
        if (responseBody == null) {
            if (UnsignedKt.areEqual(typeReference, Reflection.typeOf(Unit.class))) {
                return Unit.INSTANCE;
            }
            throw new SerializationException("Unacceptable empty response, requires " + typeReference);
        }
        if (UnsignedKt.areEqual(typeReference, Reflection.typeOf(byte[].class))) {
            RealResponseBody realResponseBody = (RealResponseBody) responseBody;
            long j = realResponseBody.contentLength;
            if (j > 2147483647L) {
                throw new IOException(UnsignedKt.stringPlus(Long.valueOf(j), "Cannot buffer entire body for content length: "));
            }
            bufferedSource = realResponseBody.source;
            try {
                byte[] byteArray = bufferedSource.readByteArray();
                UnsignedKt.closeFinally(bufferedSource, null);
                int length = byteArray.length;
                if (j == -1 || j == length) {
                    return byteArray;
                }
                throw new IOException("Content-Length (" + j + ") and stream length (" + length + ") disagree");
            } finally {
            }
        } else {
            MediaType mediaTypeContentType = responseBody.contentType();
            boolean z = false;
            if (mediaTypeContentType != null) {
                MediaType mediaType = Types.Json;
                if (UnsignedKt.areEqual(mediaTypeContentType.type, mediaType.type) && UnsignedKt.areEqual(mediaTypeContentType.subtype, mediaType.subtype)) {
                    z = true;
                }
            }
            if (!z) {
                throw new SerializationException("Unacceptable response content type " + responseBody.contentType());
            }
            JsonImpl jsonImpl = JsonKt.AppJson;
            KSerializer kSerializerSerializer = UnsignedKt.serializer(jsonImpl.serializersModule, typeReference);
            bufferedSource = ((RealResponseBody) responseBody).source;
            try {
                MediaType mediaTypeContentType2 = responseBody.contentType();
                Charset charset = mediaTypeContentType2 == null ? null : mediaTypeContentType2.charset(Charsets.UTF_8);
                if (charset == null) {
                    charset = Charsets.UTF_8;
                }
                String string = bufferedSource.readString(Util.readBomAsCharset(bufferedSource, charset));
                UnsignedKt.closeFinally(bufferedSource, null);
                return jsonImpl.decodeFromString(kSerializerSerializer, string);
            } finally {
            }
        }
    }

    public static boolean deleteFilesRecursively(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = deleteFilesRecursively(file2) && z;
        }
        return z;
    }

    public static final DerivedSnapshotState derivedStateOf(Function0 function0) {
        WeakCache weakCache = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
        return new DerivedSnapshotState(function0);
    }

    public static boolean dispatchBeforeHierarchy(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        int iIndexOfKey;
        int i = ViewCompat.$r8$clinit;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = ViewCompat.UnhandledKeyEventManager.sViewsWithListeners;
            ViewCompat.UnhandledKeyEventManager unhandledKeyEventManager = (ViewCompat.UnhandledKeyEventManager) view.getTag(R.id.tag_unhandled_key_event_manager);
            if (unhandledKeyEventManager == null) {
                unhandledKeyEventManager = new ViewCompat.UnhandledKeyEventManager();
                view.setTag(R.id.tag_unhandled_key_event_manager, unhandledKeyEventManager);
            }
            WeakReference weakReference2 = unhandledKeyEventManager.mLastDispatchedPreViewKeyEvent;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                unhandledKeyEventManager.mLastDispatchedPreViewKeyEvent = new WeakReference(keyEvent);
                if (unhandledKeyEventManager.mCapturedKeys == null) {
                    unhandledKeyEventManager.mCapturedKeys = new SparseArray();
                }
                SparseArray sparseArray = unhandledKeyEventManager.mCapturedKeys;
                if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
                    weakReference = null;
                } else {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !ViewCompat.Api19Impl.isAttachedToWindow(view2)) {
                        return true;
                    }
                    ViewCompat.UnhandledKeyEventManager.onUnhandledKeyEvent(view2);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int findFollowingBreak(java.lang.String r6, int r7) {
        /*
            boolean r0 = androidx.emoji2.text.EmojiCompat.isConfigured()
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L19
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()
            int r4 = r0.getLoadState()
            if (r4 != r2) goto L15
            r4 = r2
            goto L16
        L15:
            r4 = r1
        L16:
            if (r4 == 0) goto L19
            goto L1a
        L19:
            r0 = r3
        L1a:
            if (r0 == 0) goto L31
            androidx.emoji2.text.EmojiCompat$CompatInternal19 r0 = r0.mHelper
            int r0 = r0.getEmojiEnd(r6, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r4 = r0.intValue()
            r5 = -1
            if (r4 != r5) goto L2e
            r1 = r2
        L2e:
            if (r1 != 0) goto L31
            r3 = r0
        L31:
            if (r3 == 0) goto L38
            int r6 = r3.intValue()
            return r6
        L38:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r6)
            int r6 = r0.following(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.findFollowingBreak(java.lang.String, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int findPrecedingBreak(java.lang.String r6, int r7) {
        /*
            boolean r0 = androidx.emoji2.text.EmojiCompat.isConfigured()
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L19
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()
            int r4 = r0.getLoadState()
            if (r4 != r2) goto L15
            r4 = r2
            goto L16
        L15:
            r4 = r1
        L16:
            if (r4 == 0) goto L19
            goto L1a
        L19:
            r0 = r3
        L1a:
            if (r0 == 0) goto L37
            int r4 = r7 + (-1)
            int r4 = java.lang.Math.max(r1, r4)
            androidx.emoji2.text.EmojiCompat$CompatInternal19 r0 = r0.mHelper
            int r0 = r0.getEmojiStart(r6, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r4 = r0.intValue()
            r5 = -1
            if (r4 != r5) goto L34
            r1 = r2
        L34:
            if (r1 != 0) goto L37
            r3 = r0
        L37:
            if (r3 == 0) goto L3e
            int r6 = r3.intValue()
            return r6
        L3e:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r6)
            int r6 = r0.preceding(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.findPrecedingBreak(java.lang.String, int):int");
    }

    public static final Object findSegmentInternal(kotlinx.coroutines.internal.Segment segment, long j, Function2 function2) {
        boolean z;
        while (true) {
            if (segment.id >= j && !segment.isRemoved()) {
                return segment;
            }
            Object obj = ConcurrentLinkedListNode._next$FU.get(segment);
            Symbol symbol = CLOSED;
            if (obj == symbol) {
                return symbol;
            }
            kotlinx.coroutines.internal.Segment segment2 = (kotlinx.coroutines.internal.Segment) ((ConcurrentLinkedListNode) obj);
            if (segment2 == null) {
                segment2 = (kotlinx.coroutines.internal.Segment) function2.invoke(Long.valueOf(segment.id + 1), segment);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ConcurrentLinkedListNode._next$FU;
                    if (atomicReferenceFieldUpdater.compareAndSet(segment, null, segment2)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(segment) != null) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    if (segment.isRemoved()) {
                        segment.remove();
                    }
                }
            }
            segment = segment2;
        }
    }

    public static DefaultFlingBehavior flingBehavior(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1107739818);
        float f = SplineBasedFloatDecayAnimationSpec_androidKt.platformFlingScrollFriction;
        composerImpl.startReplaceableGroup(904445851);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        Float fValueOf = Float.valueOf(density.getDensity());
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(fValueOf);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (zChanged || objNextSlot == artificialStackFrames) {
            objNextSlot = new DecayAnimationSpecImpl(new SplineBasedFloatDecayAnimationSpec(density));
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        DecayAnimationSpecImpl decayAnimationSpecImpl = (DecayAnimationSpecImpl) objNextSlot;
        composerImpl.end(false);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged2 = composerImpl.changed(decayAnimationSpecImpl);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new DefaultFlingBehavior(decayAnimationSpecImpl);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        DefaultFlingBehavior defaultFlingBehavior = (DefaultFlingBehavior) objNextSlot2;
        composerImpl.end(false);
        return defaultFlingBehavior;
    }

    public static final LifecycleOwner get(View view) {
        return (LifecycleOwner) SequencesKt.firstOrNull(new FilteringSequence(new GeneratorSequence(SequencesKt___SequencesJvmKt.generateSequence(view, VpnService$createTun$1$1.INSTANCE$1), VpnService$createTun$1$1.INSTANCE$2), false, Logger$warn$1.INSTANCE$27));
    }

    public static final ImageVector getAdd() {
        ImageVector imageVector = _add;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Add", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(19.0f, 13.0f);
        builder2.horizontalLineToRelative(-6.0f);
        builder2.verticalLineToRelative(6.0f);
        builder2.horizontalLineToRelative(-2.0f);
        builder2.verticalLineToRelative(-6.0f);
        builder2.horizontalLineTo(5.0f);
        builder2.verticalLineToRelative(-2.0f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.verticalLineTo(5.0f);
        builder2.horizontalLineToRelative(2.0f);
        builder2.verticalLineToRelative(6.0f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.verticalLineToRelative(2.0f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _add = imageVectorBuild;
        return imageVectorBuild;
    }

    /* JADX INFO: renamed from: getCenter-uvyYCjk, reason: not valid java name */
    public static final long m656getCenteruvyYCjk(long j) {
        return ActualKt.Offset(Size.m214getWidthimpl(j) / 2.0f, Size.m212getHeightimpl(j) / 2.0f);
    }

    public static ColorScheme getColorScheme(Composer composer) {
        return (ColorScheme) ((ComposerImpl) composer).consume(ColorSchemeKt.LocalColorScheme);
    }

    public static final ImageVector getDelete() {
        ImageVector imageVector = _delete;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Delete", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(16.0f, 9.0f);
        builder2.verticalLineToRelative(10.0f);
        builder2.horizontalLineTo(8.0f);
        builder2.verticalLineTo(9.0f);
        builder2.horizontalLineToRelative(8.0f);
        builder2.pins.add(new PathNode.RelativeMoveTo(-1.5f, -6.0f));
        builder2.horizontalLineToRelative(-5.0f);
        builder2.lineToRelative(-1.0f, 1.0f);
        builder2.horizontalLineTo(5.0f);
        builder2.verticalLineToRelative(2.0f);
        builder2.horizontalLineToRelative(14.0f);
        builder2.verticalLineTo(4.0f);
        builder2.horizontalLineToRelative(-3.5f);
        builder2.lineToRelative(-1.0f, -1.0f);
        builder2.close();
        builder2.moveTo(18.0f, 7.0f);
        builder2.horizontalLineTo(6.0f);
        builder2.verticalLineToRelative(12.0f);
        builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        builder2.horizontalLineToRelative(8.0f);
        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        builder2.verticalLineTo(7.0f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _delete = imageVectorBuild;
        return imageVectorBuild;
    }

    public static final String getHexAddress(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final Object getOrNull(SemanticsConfiguration semanticsConfiguration, SemanticsPropertyKey semanticsPropertyKey) {
        LocalKt$LocalAPI$1 localKt$LocalAPI$1 = LocalKt$LocalAPI$1.INSTANCE$27;
        Object obj = semanticsConfiguration.props.get(semanticsPropertyKey);
        return obj == null ? localKt$LocalAPI$1.invoke() : obj;
    }

    public static Shapes getShapes(Composer composer) {
        return (Shapes) ((ComposerImpl) composer).consume(ShapesKt.LocalShapes);
    }

    public static final long getSp(double d) {
        return pack((float) d, 4294967296L);
    }

    public static File getTempFile(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static Typography getTypography(Composer composer) {
        return (Typography) ((ComposerImpl) composer).consume(TypographyKt.LocalTypography);
    }

    public static final void invalidApplier() {
        throw new IllegalStateException("Invalid applier".toString());
    }

    public static boolean isEnabled() {
        try {
            if (sIsTagEnabledMethod == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (sIsTagEnabledMethod == null) {
                sTraceTagApp = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                sIsTagEnabledMethod = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) sIsTagEnabledMethod.invoke(null, Long.valueOf(sTraceTagApp))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e);
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX INFO: renamed from: isUnspecified--R2X_6o, reason: not valid java name */
    public static final boolean m657isUnspecifiedR2X_6o(long j) {
        return TextUnit.m471getRawTypeimpl(j) == 0;
    }

    public static boolean isZipEntryDirectory(String str) {
        return str.endsWith("/") || str.endsWith("\\");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014a A[LOOP:1: B:45:0x0144->B:47:0x014a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.Serializable loadGroups(com.github.kr328.clash.app.api.API r11, com.github.kr328.clash.app.api.General.Config.Mode r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.loadGroups(com.github.kr328.clash.app.api.API, com.github.kr328.clash.app.api.General$Config$Mode, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public static final Modifier materialize(Composer composer, Modifier modifier) {
        if (modifier.all(FocusProperties$exit$1.INSTANCE$13)) {
            return modifier;
        }
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1219399079);
        int i = Modifier.$r8$clinit;
        Modifier modifier2 = (Modifier) modifier.foldIn(Modifier.Companion.$$INSTANCE, new ComposedModifierKt$materialize$result$1(0, composer));
        composerImpl.end(false);
        return modifier2;
    }

    public static MappedByteBuffer mmap(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = TypefaceCompatUtil$Api19Impl.openFileDescriptor(context.getContentResolver(), uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static ParcelableSnapshotMutableState mutableStateOf$default(Object obj) {
        return new ParcelableSnapshotMutableState(obj, StructuralEqualityPolicy.INSTANCE);
    }

    public static final void notifyFocusedRect(TextFieldState textFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping) {
        Snapshot snapshotCreateTransparentSnapshotWithNoParentReadObserver = SnapshotKt.createTransparentSnapshotWithNoParentReadObserver((Snapshot) SnapshotKt.threadSnapshot.get(), null, false);
        try {
            Snapshot snapshotMakeCurrent = snapshotCreateTransparentSnapshotWithNoParentReadObserver.makeCurrent();
            try {
                TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                if (layoutResult == null) {
                    return;
                }
                TextInputSession textInputSession = textFieldState.inputSession;
                if (textInputSession == null) {
                    return;
                }
                LayoutCoordinates layoutCoordinates = textFieldState.layoutCoordinates;
                if (layoutCoordinates == null) {
                    return;
                }
                ArtificialStackFrames.notifyFocusedRect$foundation_release(textFieldValue, textFieldState.textDelegate, layoutResult.value, layoutCoordinates, textInputSession, textFieldState.getHasFocus(), offsetMapping);
            } finally {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
            }
        } finally {
            snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
        }
    }

    public static final void observeDerivedStateRecalculations(Function1 function1, Function1 function12, Function0 function0) {
        WeakCache weakCache = SnapshotStateKt__DerivedStateKt.derivedStateObservers;
        MutableVector mutableVector = (MutableVector) weakCache.get();
        if (mutableVector == null) {
            mutableVector = new MutableVector(new Pair[16]);
            weakCache.set(mutableVector);
        }
        try {
            mutableVector.add(new Pair(function1, function12));
            function0.invoke();
        } finally {
            mutableVector.removeAt(mutableVector.size - 1);
        }
    }

    public static final void onBlur(TextFieldState textFieldState) {
        boolean z;
        TextInputSession textInputSession = textFieldState.inputSession;
        if (textInputSession != null) {
            textFieldState.onValueChange.invoke(TextFieldValue.m438copy3r_uNRQ$default(textFieldState.processor.mBufferState, null, 0L, 3));
            TextInputService textInputService = textInputSession.textInputService;
            AtomicReference atomicReference = textInputService._currentInputSession;
            while (true) {
                if (atomicReference.compareAndSet(textInputSession, null)) {
                    z = true;
                    break;
                } else if (atomicReference.get() != textInputSession) {
                    z = false;
                    break;
                }
            }
            if (z) {
                TextInputServiceAndroid textInputServiceAndroid = (TextInputServiceAndroid) textInputService.platformTextInputService;
                PlatformTextInputPluginRegistryImpl.AdapterInput adapterInput = textInputServiceAndroid.platformTextInput;
                if (adapterInput != null) {
                    PlatformTextInputPluginRegistryImpl platformTextInputPluginRegistryImpl = adapterInput.this$0;
                    if (UnsignedKt.areEqual(platformTextInputPluginRegistryImpl.focusedPlugin, adapterInput.plugin)) {
                        platformTextInputPluginRegistryImpl.focusedPlugin = null;
                    }
                }
                textInputServiceAndroid.onEditCommand = SaversKt$ColorSaver$2.INSTANCE$27;
                textInputServiceAndroid.onImeActionPerformed = SaversKt$ColorSaver$2.INSTANCE$28;
                textInputServiceAndroid.focusedRect = null;
                textInputServiceAndroid.sendInputCommand(TextInputServiceAndroid.TextInputCommand.StopInput);
            }
        }
        textFieldState.inputSession = null;
    }

    public static OverscrollEffect overscrollEffect(Composer composer) {
        OverscrollEffect overscrollEffect;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1809802212);
        Modifier modifier = AndroidOverscrollKt.StretchOverscrollNonClippingLayer;
        composerImpl.startReplaceableGroup(-81138291);
        Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) composerImpl.consume(OverscrollConfigurationKt.LocalOverscrollConfiguration);
        if (overscrollConfiguration != null) {
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(context) | composerImpl.changed(overscrollConfiguration);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new AndroidEdgeEffectOverscrollEffect(context, overscrollConfiguration);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            overscrollEffect = (OverscrollEffect) objNextSlot;
        } else {
            overscrollEffect = NoOpOverscrollEffect.INSTANCE;
        }
        composerImpl.end(false);
        composerImpl.end(false);
        return overscrollEffect;
    }

    public static final long pack(float f, long j) {
        long jFloatToIntBits = j | (((long) Float.floatToIntBits(f)) & 4294967295L);
        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
        return jFloatToIntBits;
    }

    public static final MutableState produceState(Serializable serializable, Object obj, Function2 function2, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -1928268701, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = mutableStateOf$default(serializable);
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objM0m;
        UnsignedKt.LaunchedEffect(obj, new SnapshotStateKt__ProduceStateKt$produceState$2(function2, mutableState, null), composerImpl);
        composerImpl.end(false);
        return mutableState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object reloadProvider(com.github.kr328.clash.app.api.API r9, com.github.kr328.clash.app.main.proxy.vm.DataViewModel.Provider r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            boolean r0 = r11 instanceof com.github.kr328.clash.app.main.proxy.vm.LoaderKt$reloadProvider$1
            if (r0 == 0) goto L13
            r0 = r11
            com.github.kr328.clash.app.main.proxy.vm.LoaderKt$reloadProvider$1 r0 = (com.github.kr328.clash.app.main.proxy.vm.LoaderKt$reloadProvider$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.github.kr328.clash.app.main.proxy.vm.LoaderKt$reloadProvider$1 r0 = new com.github.kr328.clash.app.main.proxy.vm.LoaderKt$reloadProvider$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Provider r10 = r0.L$1
            com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Provider r9 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r10
            r10 = r9
            r9 = r8
            goto L66
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            kotlin.ResultKt.throwOnFailure(r11)
            com.github.kr328.clash.app.api.ProxyProviders r9 = r9.proxyProviders
            java.lang.String r11 = r10.name
            r0.L$0 = r10
            r0.L$1 = r10
            r0.label = r3
            com.github.kr328.clash.app.api.API r9 = r9.api
            com.github.kr328.clash.app.api.client.Http r3 = r9.http
            java.lang.String r9 = android.net.Uri.encode(r11)
            java.lang.String r11 = "/providers/proxies/"
            java.lang.String r4 = r11.concat(r9)
            com.github.kr328.clash.app.api.client.RequestBuilder$Method r5 = com.github.kr328.clash.app.api.client.RequestBuilder.Method.GET
            com.github.kr328.clash.VpnService$createTun$1$1 r6 = com.github.kr328.clash.VpnService$createTun$1$1.INSTANCE$9
            kotlinx.coroutines.scheduling.DefaultIoScheduler r9 = kotlinx.coroutines.Dispatchers.IO
            com.github.kr328.clash.app.api.ProxyProviders$get$$inlined$request$default$1 r11 = new com.github.kr328.clash.app.api.ProxyProviders$get$$inlined$request$default$1
            r7 = 0
            r2 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            java.lang.Object r11 = rikka.sui.Sui.withContext(r9, r11, r0)
            if (r11 != r1) goto L65
            return r1
        L65:
            r9 = r10
        L66:
            com.github.kr328.clash.app.api.Providers$Provider r11 = (com.github.kr328.clash.app.api.Providers$Provider) r11
            java.util.List r11 = r11.proxies
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.sequences.SequencesKt___SequencesJvmKt.collectionSizeOrDefault(r11, r1)
            r0.<init>(r1)
            java.util.Iterator r11 = r11.iterator()
        L79:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L8d
            java.lang.Object r1 = r11.next()
            com.github.kr328.clash.app.api.Proxies$Proxy r1 = (com.github.kr328.clash.app.api.Proxies$Proxy) r1
            com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Proxy r1 = okio.Utf8.toProxy(r1, r10)
            r0.add(r1)
            goto L79
        L8d:
            androidx.compose.runtime.ParcelableSnapshotMutableState r9 = r9.proxies$delegate
            r9.setValue(r0)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.reloadProvider(com.github.kr328.clash.app.api.API, com.github.kr328.clash.app.main.proxy.vm.DataViewModel$Provider, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ComposerImpl.CompositionContextImpl rememberCompositionContext(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1165786124);
        composerImpl.startGroup(206, Utf8.reference);
        if (composerImpl.inserting) {
            SlotWriter.markGroup$default(composerImpl.writer);
        }
        Object objNextSlot = composerImpl.nextSlot();
        ComposerImpl.CompositionContextHolder compositionContextHolder = objNextSlot instanceof ComposerImpl.CompositionContextHolder ? (ComposerImpl.CompositionContextHolder) objNextSlot : null;
        if (compositionContextHolder == null) {
            compositionContextHolder = new ComposerImpl.CompositionContextHolder(composerImpl.new CompositionContextImpl(composerImpl.compoundKeyHash, composerImpl.forceRecomposeScopes));
            composerImpl.updateValue(compositionContextHolder);
        }
        compositionContextHolder.ref.compositionLocalScope$delegate.setValue(composerImpl.currentCompositionLocalScope());
        composerImpl.end(false);
        composerImpl.end(false);
        return compositionContextHolder.ref;
    }

    public static final MutableState rememberLazyNearestItemsRangeState(Function0 function0, Function0 function02, Function0 function03, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(429733345);
        composerImpl.startReplaceableGroup(1618982084);
        boolean zChanged = composerImpl.changed(function0) | composerImpl.changed(function02) | composerImpl.changed(function03);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (zChanged || objNextSlot == artificialStackFrames) {
            Snapshot snapshotCreateTransparentSnapshotWithNoParentReadObserver = SnapshotKt.createTransparentSnapshotWithNoParentReadObserver((Snapshot) SnapshotKt.threadSnapshot.get(), null, false);
            try {
                Snapshot snapshotMakeCurrent = snapshotCreateTransparentSnapshotWithNoParentReadObserver.makeCurrent();
                try {
                    int iIntValue = ((Number) function0.invoke()).intValue();
                    int iIntValue2 = ((Number) function02.invoke()).intValue();
                    int iIntValue3 = ((Number) function03.invoke()).intValue();
                    int i = (iIntValue / iIntValue2) * iIntValue2;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = mutableStateOf$default(Utf8.until(Math.max(i - iIntValue3, 0), i + iIntValue2 + iIntValue3));
                    snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
                    composerImpl.updateValue(parcelableSnapshotMutableStateMutableStateOf$default);
                    objNextSlot = parcelableSnapshotMutableStateMutableStateOf$default;
                } finally {
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                }
            } catch (Throwable th) {
                snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
                throw th;
            }
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot;
        Object[] objArr = {function0, function02, function03, mutableState};
        composerImpl.startReplaceableGroup(-568225417);
        boolean zChanged2 = false;
        for (int i2 = 0; i2 < 4; i2++) {
            zChanged2 |= composerImpl.changed(objArr[i2]);
        }
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new LazyNearestItemsRangeKt$rememberLazyNearestItemsRangeState$1$1(function0, function02, function03, mutableState, null);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        UnsignedKt.LaunchedEffect(mutableState, (Function2) objNextSlot2, composerImpl);
        composerImpl.end(false);
        return mutableState;
    }

    public static final ScrollState rememberScrollState(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1464256199);
        final int i = 0;
        Object[] objArr = new Object[0];
        SaverKt$Saver$1 saver = ScrollState.Companion.getSaver();
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed((Object) 0);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = new Function0() { // from class: androidx.compose.foundation.ScrollKt$rememberScrollState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new ScrollState(i);
                }
            };
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        ScrollState scrollState = (ScrollState) ActualKt.rememberSaveable(objArr, saver, (Function0) objNextSlot, composerImpl, 4);
        composerImpl.end(false);
        return scrollState;
    }

    public static final MutableState rememberUpdatedState(Object obj, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -1058319986, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = mutableStateOf$default(obj);
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objM0m;
        mutableState.setValue(obj);
        composerImpl.end(false);
        return mutableState;
    }

    public static final TextStyle resolveDefaults(TextStyle textStyle, LayoutDirection layoutDirection) {
        int i;
        int i2 = SpanStyleKt.$r8$clinit;
        LocalKt$LocalAPI$1 localKt$LocalAPI$1 = LocalKt$LocalAPI$1.INSTANCE$28;
        SpanStyle spanStyle = textStyle.spanStyle;
        TextForegroundStyle textForegroundStyle = spanStyle.textForegroundStyle;
        textForegroundStyle.getClass();
        if (UnsignedKt.areEqual(textForegroundStyle, TextForegroundStyle.Unspecified.INSTANCE)) {
            textForegroundStyle = (TextForegroundStyle) localKt$LocalAPI$1.invoke();
        }
        TextForegroundStyle textForegroundStyle2 = textForegroundStyle;
        long j = spanStyle.fontSize;
        if (m657isUnspecifiedR2X_6o(j)) {
            j = SpanStyleKt.DefaultFontSize;
        }
        long j2 = j;
        FontWeight fontWeight = spanStyle.fontWeight;
        if (fontWeight == null) {
            fontWeight = FontWeight.Normal;
        }
        FontWeight fontWeight2 = fontWeight;
        FontStyle fontStyle = spanStyle.fontStyle;
        FontStyle fontStyle2 = new FontStyle(fontStyle != null ? fontStyle.value : 0);
        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
        FontSynthesis fontSynthesis2 = new FontSynthesis(fontSynthesis != null ? fontSynthesis.value : 1);
        FontFamily fontFamily = spanStyle.fontFamily;
        if (fontFamily == null) {
            fontFamily = FontFamily.Default;
        }
        FontFamily fontFamily2 = fontFamily;
        String str = spanStyle.fontFeatureSettings;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j3 = spanStyle.letterSpacing;
        if (m657isUnspecifiedR2X_6o(j3)) {
            j3 = SpanStyleKt.DefaultLetterSpacing;
        }
        BaselineShift baselineShift = spanStyle.baselineShift;
        BaselineShift baselineShift2 = new BaselineShift(baselineShift != null ? baselineShift.multiplier : 0.0f);
        TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.None;
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList current = spanStyle.localeList;
        if (current == null) {
            current = PlatformLocaleKt.platformLocaleDelegate.getCurrent();
        }
        LocaleList localeList = current;
        long j4 = Color.Unspecified;
        long j5 = spanStyle.background;
        if (!(j5 != j4)) {
            j5 = SpanStyleKt.DefaultBackgroundColor;
        }
        long j6 = j5;
        TextDecoration textDecoration = spanStyle.textDecoration;
        if (textDecoration == null) {
            textDecoration = TextDecoration.None;
        }
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow = spanStyle.shadow;
        if (shadow == null) {
            shadow = Shadow.None;
        }
        Shadow shadow2 = shadow;
        PlatformSpanStyle platformSpanStyle = spanStyle.platformStyle;
        DrawStyle drawStyle = spanStyle.drawStyle;
        if (drawStyle == null) {
            drawStyle = Fill.INSTANCE;
        }
        SpanStyle spanStyle2 = new SpanStyle(textForegroundStyle2, j2, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j3, baselineShift2, textGeometricTransform2, localeList, j6, textDecoration2, shadow2, platformSpanStyle, drawStyle);
        int i3 = ParagraphStyleKt.$r8$clinit;
        ParagraphStyle paragraphStyle = textStyle.paragraphStyle;
        TextAlign textAlign = new TextAlign(paragraphStyle.textAlignOrDefault);
        TextDirection textDirection = paragraphStyle.textDirection;
        if (textDirection != null && textDirection.value == 3) {
            int iOrdinal = layoutDirection.ordinal();
            if (iOrdinal == 0) {
                i = 4;
            } else {
                if (iOrdinal != 1) {
                    throw new StartupException();
                }
                i = 5;
            }
        } else if (textDirection == null) {
            int iOrdinal2 = layoutDirection.ordinal();
            if (iOrdinal2 == 0) {
                i = 1;
            } else {
                if (iOrdinal2 != 1) {
                    throw new StartupException();
                }
                i = 2;
            }
        } else {
            i = textDirection.value;
        }
        TextDirection textDirection2 = new TextDirection(i);
        long j7 = paragraphStyle.lineHeight;
        if (m657isUnspecifiedR2X_6o(j7)) {
            j7 = ParagraphStyleKt.DefaultLineHeight;
        }
        TextIndent textIndent = paragraphStyle.textIndent;
        if (textIndent == null) {
            textIndent = TextIndent.None;
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformParagraphStyle = paragraphStyle.platformStyle;
        LineHeightStyle lineHeightStyle = paragraphStyle.lineHeightStyle;
        LineBreak lineBreak = new LineBreak(paragraphStyle.lineBreakOrDefault);
        Hyphens hyphens = new Hyphens(paragraphStyle.hyphensOrDefault);
        TextMotion textMotion = paragraphStyle.textMotion;
        if (textMotion == null) {
            textMotion = TextMotion.Static;
        }
        return new TextStyle(spanStyle2, new ParagraphStyle(textAlign, textDirection2, j7, textIndent2, platformParagraphStyle, lineHeightStyle, lineBreak, hyphens, textMotion), textStyle.platformStyle);
    }

    /* JADX INFO: renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    public static final float m658resolveLineHeightInPxo2QH7mI(long j, float f, Density density) {
        long jM472getTypeUIouoOA = TextUnit.m472getTypeUIouoOA(j);
        if (TextUnitType.m475equalsimpl0(jM472getTypeUIouoOA, 4294967296L)) {
            return density.mo35toPxR2X_6o(j);
        }
        if (TextUnitType.m475equalsimpl0(jM472getTypeUIouoOA, 8589934592L)) {
            return TextUnit.m473getValueimpl(j) * f;
        }
        return Float.NaN;
    }

    public static final int search(ArrayList arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((Anchor) arrayList.get(i4)).location;
            if (i5 < 0) {
                i5 += i2;
            }
            int iCompare = UnsignedKt.compare(i5, i);
            if (iCompare < 0) {
                i3 = i4 + 1;
            } else {
                if (iCompare <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m659setimpl(Composer composer, Object obj, Function2 function2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.inserting || !UnsignedKt.areEqual(composerImpl.nextSlot(), obj)) {
            composerImpl.updateValue(obj);
            ComposerImpl$apply$operation$1 composerImpl$apply$operation$1 = new ComposerImpl$apply$operation$1(function2, obj);
            if (composerImpl.inserting) {
                composerImpl.insertFixups.add(composerImpl$apply$operation$1);
            } else {
                composerImpl.recordApplierOperation(composerImpl$apply$operation$1);
            }
        }
    }

    /* JADX INFO: renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m660setColorRPmYEkk(Spannable spannable, long j, int i, int i2) {
        if (j != Color.Unspecified) {
            setSpan(spannable, new ForegroundColorSpan(Matrix.m274toArgb8_81llA(j)), i, i2);
        }
    }

    /* JADX INFO: renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m661setFontSizeKmRG4DE(Spannable spannable, long j, Density density, int i, int i2) {
        long jM472getTypeUIouoOA = TextUnit.m472getTypeUIouoOA(j);
        if (TextUnitType.m475equalsimpl0(jM472getTypeUIouoOA, 4294967296L)) {
            setSpan(spannable, new AbsoluteSizeSpan(ResultKt.roundToInt(density.mo35toPxR2X_6o(j)), false), i, i2);
        } else if (TextUnitType.m475equalsimpl0(jM472getTypeUIouoOA, 8589934592L)) {
            setSpan(spannable, new RelativeSizeSpan(TextUnit.m473getValueimpl(j)), i, i2);
        }
    }

    public static final void setSpan(Spannable spannable, Object obj, int i, int i2) {
        spannable.setSpan(obj, i, i2, 33);
    }

    public static final SafeFlow snapshotFlow(Function0 function0) {
        return new SafeFlow(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(function0, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.animation.EnterExitState targetEnterExit(androidx.compose.animation.core.Transition r6, kotlin.jvm.functions.Function1 r7, java.lang.Object r8, androidx.compose.runtime.Composer r9) {
        /*
            androidx.compose.runtime.ComposerImpl r9 = (androidx.compose.runtime.ComposerImpl) r9
            r0 = 361571134(0x158d233e, float:5.700505E-26)
            r9.startReplaceableGroup(r0)
            r0 = 0
            r1 = -721837504(0xffffffffd4f9a240, float:-8.5773517E12)
            r2 = 0
            r9.m162startBaiHCIY(r6, r1, r0, r2)
            boolean r0 = r6.isSeeking()
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.PostExit
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.PreEnter
            androidx.compose.animation.EnterExitState r4 = androidx.compose.animation.EnterExitState.Visible
            if (r0 == 0) goto L3a
            java.lang.Object r8 = r7.invoke(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L29
            goto L77
        L29:
            java.lang.Object r6 = r6.getCurrentState()
            java.lang.Object r6 = r7.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L86
            goto L87
        L3a:
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r9.startReplaceableGroup(r0)
            java.lang.Object r0 = r9.nextSlot()
            _COROUTINE.ArtificialStackFrames r5 = androidx.compose.ui.Alignment.Companion.Empty
            if (r0 != r5) goto L51
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = mutableStateOf$default(r0)
            r9.updateValue(r0)
        L51:
            r9.end(r2)
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            java.lang.Object r6 = r6.getCurrentState()
            java.lang.Object r6 = r7.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L6b
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r0.setValue(r6)
        L6b:
            java.lang.Object r6 = r7.invoke(r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L79
        L77:
            r1 = r4
            goto L87
        L79:
            java.lang.Object r6 = r0.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L86
            goto L87
        L86:
            r1 = r3
        L87:
            r9.end(r2)
            r9.end(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.targetEnterExit(androidx.compose.animation.core.Transition, kotlin.jvm.functions.Function1, java.lang.Object, androidx.compose.runtime.Composer):androidx.compose.animation.EnterExitState");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e  */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.text.SpannableString toAccessibilitySpannableString(androidx.compose.ui.text.AnnotatedString r16, androidx.compose.ui.unit.Density r17) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.toAccessibilitySpannableString(androidx.compose.ui.text.AnnotatedString, androidx.compose.ui.unit.Density):android.text.SpannableString");
    }

    public static final String toDebugString(Continuation continuation) {
        Object failure;
        if (continuation instanceof DispatchedContinuation) {
            return continuation.toString();
        }
        try {
            failure = continuation + '@' + getHexAddress(continuation);
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (Result.m547exceptionOrNullimpl(failure) != null) {
            failure = continuation.getClass().getName() + '@' + getHexAddress(continuation);
        }
        return (String) failure;
    }

    public static final ExtractedText toExtractedText(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        String str = annotatedString.text;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = textFieldValue.selection;
        extractedText.selectionStart = TextRange.m430getMinimpl(j);
        extractedText.selectionEnd = TextRange.m429getMaximpl(j);
        extractedText.flags = !StringsKt__StringsKt.contains$default(annotatedString.text, '\n') ? 1 : 0;
        return extractedText;
    }

    /* JADX INFO: renamed from: triStateToggleable-O2vRcR0, reason: not valid java name */
    public static final Modifier m662triStateToggleableO2vRcR0(ToggleableState toggleableState, MutableInteractionSourceImpl mutableInteractionSourceImpl, PlatformRipple platformRipple, boolean z, Role role, Function0 function0) {
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        return InspectableValueKt.inspectableWrapper(companion, ResultKt.semantics(ActualKt.m168clickableO2vRcR0$default(companion, mutableInteractionSourceImpl, platformRipple, z, role, function0), false, new MagnifierKt$magnifier$4.AnonymousClass3(19, toggleableState)));
    }

    public static final int updateChangedFlags(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static Modifier verticalScroll$default(Modifier modifier, final ScrollState scrollState) {
        final DefaultFlingBehavior defaultFlingBehavior = null;
        final boolean z = false;
        final boolean z2 = true;
        return composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new Function3() { // from class: androidx.compose.foundation.ScrollKt$scroll$2
            public final /* synthetic */ boolean $isVertical = true;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj2);
                composerImpl.startReplaceableGroup(1478351300);
                OverscrollEffect overscrollEffect = _UtilKt.overscrollEffect(composerImpl);
                composerImpl.startReplaceableGroup(773894976);
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot = composerImpl.nextSlot();
                if (objNextSlot == Alignment.Companion.Empty) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
                    composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
                    objNextSlot = compositionScopedCoroutineScopeCanceller;
                }
                composerImpl.end(false);
                final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot).coroutineScope;
                composerImpl.end(false);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                final boolean z3 = z;
                final boolean z4 = this.$isVertical;
                final boolean z5 = z2;
                final ScrollState scrollState2 = scrollState;
                Modifier modifierSemantics = ResultKt.semantics(companion, false, new Function1() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1

                    /* JADX INFO: renamed from: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1, reason: invalid class name */
                    public final class AnonymousClass1 extends Lambda implements Function2 {
                        public final /* synthetic */ CoroutineScope $coroutineScope;
                        public final /* synthetic */ boolean $isVertical;
                        public final /* synthetic */ int $r8$classId = 0;
                        public final /* synthetic */ Object $state;

                        /* JADX INFO: renamed from: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1, reason: invalid class name and collision with other inner class name */
                        public final class C00021 extends SuspendLambda implements Function2 {
                            public final /* synthetic */ boolean $isVertical;
                            public final /* synthetic */ ScrollState $state;
                            public final /* synthetic */ float $x;
                            public final /* synthetic */ float $y;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C00021(boolean z, ScrollState scrollState, float f, float f2, Continuation continuation) {
                                super(2, continuation);
                                this.$isVertical = z;
                                this.$state = scrollState;
                                this.$y = f;
                                this.$x = f2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new C00021(this.$isVertical, this.$state, this.$y, this.$x, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((C00021) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i = this.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    boolean z = this.$isVertical;
                                    ScrollState scrollState = this.$state;
                                    if (z) {
                                        this.label = 1;
                                        if (_UtilKt.animateScrollBy(scrollState, this.$y, Okio.spring$default(0.0f, null, 7), this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        this.label = 2;
                                        if (_UtilKt.animateScrollBy(scrollState, this.$x, Okio.spring$default(0.0f, null, 7), this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    }
                                } else {
                                    if (i != 1 && i != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(CoroutineScope coroutineScope, boolean z, ScrollState scrollState) {
                            super(2);
                            this.$coroutineScope = coroutineScope;
                            this.$isVertical = z;
                            this.$state = scrollState;
                        }

                        public final Boolean invoke(float f, float f2) {
                            CoroutineScope coroutineScope = this.$coroutineScope;
                            int i = this.$r8$classId;
                            Object obj = this.$state;
                            switch (i) {
                                case 0:
                                    Sui.launch$default(coroutineScope, null, 0, new C00021(this.$isVertical, (ScrollState) obj, f2, f, null), 3);
                                    break;
                                default:
                                    if (this.$isVertical) {
                                        f = f2;
                                    }
                                    Sui.launch$default(coroutineScope, null, 0, new LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1((LazyLayoutSemanticState) obj, f, null), 3);
                                    break;
                            }
                            return Boolean.TRUE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(boolean z, CoroutineScope coroutineScope, LazyLayoutSemanticState lazyLayoutSemanticState) {
                            super(2);
                            this.$isVertical = z;
                            this.$coroutineScope = coroutineScope;
                            this.$state = lazyLayoutSemanticState;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            switch (this.$r8$classId) {
                            }
                            return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj4;
                        ScrollState scrollState3 = scrollState2;
                        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(new ScrollState$canScrollForward$2(scrollState3, 1), new ScrollState$canScrollForward$2(scrollState3, 2), z3);
                        boolean z6 = z4;
                        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                        if (z6) {
                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.VerticalScrollAxisRange;
                            KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[7];
                            semanticsPropertyKey.setValue(semanticsPropertyReceiver, scrollAxisRange);
                        } else {
                            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.HorizontalScrollAxisRange;
                            KProperty kProperty2 = SemanticsPropertiesKt.$$delegatedProperties[6];
                            semanticsPropertyKey2.setValue(semanticsPropertyReceiver, scrollAxisRange);
                        }
                        if (z5) {
                            SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) semanticsPropertyReceiver;
                            semanticsConfiguration.set(SemanticsActions.ScrollBy, new AccessibilityAction(null, new AnonymousClass1((CoroutineScope) coroutineScope, z6, scrollState3)));
                        }
                        return Unit.INSTANCE;
                    }
                });
                Orientation orientation = Orientation.Vertical;
                boolean z6 = this.$isVertical;
                Orientation orientation2 = z6 ? orientation : Orientation.Horizontal;
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                boolean z7 = z;
                boolean z8 = !z7;
                boolean z9 = (!(layoutDirection == LayoutDirection.Rtl) || orientation2 == orientation) ? z8 : !z8;
                ScrollState scrollState3 = scrollState;
                Modifier modifierThen = modifierSemantics.then(orientation2 == orientation ? ClipScrollableContainerKt.VerticalScrollableClipModifier : ClipScrollableContainerKt.HorizontalScrollableClipModifier).then(overscrollEffect.getEffectModifier()).then(ScrollableKt.scrollable(companion, scrollState3, orientation2, overscrollEffect, z2, z9, defaultFlingBehavior, scrollState3.internalInteractionSource)).then(new ScrollingLayoutModifier(scrollState3, z7, z6));
                composerImpl.end(false);
                return modifierThen;
            }
        });
    }

    public static final Object withFrameNanos(Function1 function1, Continuation continuation) {
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) continuation.getContext().get(Alignment.Companion.$$INSTANCE);
        if (monotonicFrameClock != null) {
            return monotonicFrameClock.withFrameNanos(function1, continuation);
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public abstract boolean contains$ui_release(ModifierLocal modifierLocal);

    public abstract Object get$ui_release(ProvidableModifierLocal providableModifierLocal);

    public static final long getSp(int i) {
        return pack(i, 4294967296L);
    }

    public static final MutableState produceState(Comparable comparable, Function2 function2, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, 10454275, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = mutableStateOf$default(comparable);
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objM0m;
        UnsignedKt.LaunchedEffect(Unit.INSTANCE, new SnapshotStateKt__ProduceStateKt$produceState$1(function2, mutableState, null), composerImpl);
        composerImpl.end(false);
        return mutableState;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AnimatedVisibility(androidx.compose.foundation.layout.ColumnScope r17, boolean r18, androidx.compose.ui.Modifier r19, androidx.compose.animation.EnterTransitionImpl r20, androidx.compose.animation.ExitTransitionImpl r21, java.lang.String r22, kotlin.jvm.functions.Function3 r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.AnimatedVisibility(androidx.compose.foundation.layout.ColumnScope, boolean, androidx.compose.ui.Modifier, androidx.compose.animation.EnterTransitionImpl, androidx.compose.animation.ExitTransitionImpl, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AnimatedVisibility(androidx.compose.foundation.layout.RowScope r17, boolean r18, androidx.compose.ui.Modifier r19, androidx.compose.animation.EnterTransitionImpl r20, androidx.compose.animation.ExitTransitionImpl r21, java.lang.String r22, kotlin.jvm.functions.Function3 r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.AnimatedVisibility(androidx.compose.foundation.layout.RowScope, boolean, androidx.compose.ui.Modifier, androidx.compose.animation.EnterTransitionImpl, androidx.compose.animation.ExitTransitionImpl, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AnimatedVisibility(boolean r16, androidx.compose.ui.Modifier r17, androidx.compose.animation.EnterTransitionImpl r18, androidx.compose.animation.ExitTransitionImpl r19, java.lang.String r20, kotlin.jvm.functions.Function3 r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio._UtilKt.AnimatedVisibility(boolean, androidx.compose.ui.Modifier, androidx.compose.animation.EnterTransitionImpl, androidx.compose.animation.ExitTransitionImpl, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }
}
