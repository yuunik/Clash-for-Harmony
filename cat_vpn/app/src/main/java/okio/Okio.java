package okio;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.collection.ArraySet;
import androidx.compose.animation.CrossfadeKt$Crossfade$4$1;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.Animation;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.ComplexDouble;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState;
import androidx.compose.animation.core.InfiniteTransitionKt$animateValue$1;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.SuspendAnimationKt$animate$3;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.Transition.DeferredAnimation;
import androidx.compose.animation.core.Transition.TransitionAnimationState;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.Background;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.MagnifierKt$magnifier$4$2$1;
import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.DragEvent$DragDelta;
import androidx.compose.foundation.gestures.DragEvent$DragStarted;
import androidx.compose.foundation.gestures.DraggableKt$draggable$9;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.FocusInteractionKt$collectIsFocusedAsState$1$1;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxChildData;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListItemProvider;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.CheckboxKt$Checkbox$2$1;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationRailKt$NavigationRail$1;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$recordInsert$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.ReferentialEqualityPolicy;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.font.AndroidFontResolveInterceptor;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupLayout;
import androidx.emoji2.text.MetadataRepo;
import androidx.profileinstaller.DexProfileData;
import androidx.profileinstaller.WritableFileSection;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.MainActivity$onCreate$2$2$1;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.AppKt$App$2;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.Sessions$CreateSessionSpec;
import com.github.kr328.clash.app.api.Sessions$ProviderDescriptor;
import com.github.kr328.clash.app.api.client.Http;
import com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1;
import com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1;
import com.github.kr328.clash.app.main.overview.GeneralKt;
import com.github.kr328.clash.app.main.overview.OverviewKt$OverviewBody$model$2;
import com.github.kr328.clash.app.main.overview.TrafficsKt$Traffics$1;
import com.github.kr328.clash.app.main.profiles.ComposableSingletons$ProfilesKt;
import com.github.kr328.clash.app.main.profiles.ListKt;
import com.github.kr328.clash.app.main.profiles.ProfilesKt$ProfilesBody$13$1;
import com.github.kr328.clash.app.main.profiles.ProfilesKt$ProfilesBody$6;
import com.github.kr328.clash.app.main.profiles.ProfilesKt$ProfilesBody$model$2;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateState;
import com.github.kr328.clash.app.main.profiles.editor.ComposableSingletons$AutoUpdateKt;
import com.github.kr328.clash.app.main.profiles.editor.ComposableSingletons$ProvidersKt;
import com.github.kr328.clash.app.main.proxy.ComposableSingletons$ProxyKt;
import com.github.kr328.clash.app.main.proxy.ProxyKt$GroupList$2;
import com.github.kr328.clash.app.main.proxy.ProxyKt$GroupListLayout$1$1$1;
import com.github.kr328.clash.app.main.proxy.ProxyKt$GroupListLayout$1$2$2$2;
import com.github.kr328.clash.app.main.proxy.ProxyKt$GroupListLayout$2;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHolder;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHolder$animateHeight$1;
import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UrlTestKey$Provider;
import com.github.kr328.clash.app.main.proxy.vm.UrlTestKey$Proxy;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$2;
import com.github.kr328.clash.app.main.settings.CategoriesKt$CategoryLaunching$2;
import com.github.kr328.clash.app.main.settings.ComposableSingletons$NetworkKt;
import com.github.kr328.clash.app.main.settings.ViewModel;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.pref.Property;
import com.github.kr328.clash.app.pref.StoreProvider;
import com.github.kr328.clash.app.shell.FilePicker;
import com.github.kr328.clash.app.util.FlowsKt$unwrap$1;
import com.github.kr328.clash.app.util.MutableStateSet;
import com.github.kr328.clash.app.util.TaskState;
import com.github.kr328.clash.app.window.insets.InsetsControllerKt;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.layout.AppLayout;
import com.github.kr328.clash.app.window.layout.AppLayoutKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.SystemPropsKt__SystemPropsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import okhttp3.CertificatePinner;
import okhttp3.CertificatePinner$check$1;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class Okio {
    public static final int ContainerShape = 5;
    public static final int DisabledLabelTextColor = 14;
    public static final int LabelTextColor = 20;
    public static ImageVector _checkCircle;
    public static ImageVector _extension;
    public static ImageVector _helpOutline;
    public static ImageVector _settings;
    public static ImageVector _visibilityOff;
    public static Canvas canvas;
    public static CanvasDrawScope canvasDrawScope;
    public static AndroidImageBitmap imageBitmap;
    public static final Class[] AcceptableClasses = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final byte[] MAGIC_PROF = {112, 114, 111, 0};
    public static final byte[] MAGIC_PROFM = {112, 114, 109, 0};
    public static final Object[] EMPTY = new Object[0];
    public static final Continuation[] EMPTY_RESUMES = new Continuation[0];
    public static final KSerializer[] EMPTY_SERIALIZER_ARRAY = new KSerializer[0];

    public static Animatable Animatable$default(float f) {
        return new Animatable(Float.valueOf(f), VectorConvertersKt.FloatToVector, Float.valueOf(0.01f), 8, 0);
    }

    public static final void AutoUpdatePage(Function0 function0, Function1 function1, AutoUpdateExpr autoUpdateExpr, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(2016075203);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changed(autoUpdateExpr) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged = composerImpl.changed(autoUpdateExpr);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new AutoUpdateState(autoUpdateExpr);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            AutoUpdateState autoUpdateState = (AutoUpdateState) objNextSlot;
            SubpageLayout(25014, 8, composerImpl, null, ComposableSingletons$AutoUpdateKt.f72lambda1, composableLambda(composerImpl, 2118862736, new CanvasKt$Canvas$1(i2, 21, autoUpdateState, function1)), composableLambda(composerImpl, -490204625, new PopupsKt$ErrorPopup$1.AnonymousClass1(function0, i2, 5)), composableLambda(composerImpl, 1238186614, new LayoutKt.AnonymousClass1(8, autoUpdateState)));
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new NavigationRailKt$NavigationRail$1(function0, function1, autoUpdateExpr, i, 13);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* JADX INFO: renamed from: BasicText-4YKlhWE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m601BasicText4YKlhWE(final androidx.compose.ui.text.AnnotatedString r24, androidx.compose.ui.Modifier r25, androidx.compose.ui.text.TextStyle r26, kotlin.jvm.functions.Function1 r27, int r28, boolean r29, int r30, java.util.Map r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.m601BasicText4YKlhWE(androidx.compose.ui.text.AnnotatedString, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function1, int, boolean, int, java.util.Map, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    /* JADX INFO: renamed from: BasicText-BpD7jsM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m603BasicTextBpD7jsM(final java.lang.String r21, androidx.compose.ui.Modifier r22, androidx.compose.ui.text.TextStyle r23, kotlin.jvm.functions.Function1 r24, int r25, boolean r26, int r27, androidx.compose.runtime.Composer r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.m603BasicTextBpD7jsM(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function1, int, boolean, int, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    /* JADX INFO: renamed from: BasicText-VhcvRP8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m604BasicTextVhcvRP8(final androidx.compose.ui.text.AnnotatedString r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.text.TextStyle r28, kotlin.jvm.functions.Function1 r29, int r30, boolean r31, int r32, int r33, java.util.Map r34, androidx.compose.runtime.Composer r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.m604BasicTextVhcvRP8(androidx.compose.ui.text.AnnotatedString, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function1, int, boolean, int, int, java.util.Map, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Categories(com.github.kr328.clash.app.main.settings.Category r31, kotlin.jvm.functions.Function1 r32, com.github.kr328.clash.app.pref.LaunchMode r33, androidx.compose.ui.Modifier r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instruction units count: 2222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.Categories(com.github.kr328.clash.app.main.settings.Category, kotlin.jvm.functions.Function1, com.github.kr328.clash.app.pref.LaunchMode, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void CategoryItem(int i, Composer composer, ImageVector imageVector, String str, Function0 function0, boolean z) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(903471566);
        int i3 = 2;
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(imageVector) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changed(str) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            CategoryRow(function0, z, false, null, composableLambda(composerImpl, -1844656631, new ComposerImpl.AnonymousClass2(imageVector, str, i2, i3)), composerImpl, (i2 & 14) | 24960 | ((i2 >> 6) & 112), 8);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CheckboxKt.AnonymousClass2(function0, imageVector, str, z, i, 2);
    }

    public static final void CategoryLaunching(Function0 function0, boolean z, LaunchMode launchMode, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-320850509);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changed(launchMode) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            CategoryRow(function0, z, true, null, composableLambda(composerImpl, 498807640, new LayoutKt.AnonymousClass1(10, launchMode)), composerImpl, (i2 & 14) | 24960 | (i2 & 112), 8);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CategoriesKt$CategoryLaunching$2(function0, z, launchMode, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CategoryRow(kotlin.jvm.functions.Function0 r18, boolean r19, boolean r20, androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function3 r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.CategoryRow(kotlin.jvm.functions.Function0, boolean, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Crossfade(androidx.compose.animation.core.Transition r20, androidx.compose.ui.Modifier r21, androidx.compose.animation.core.FiniteAnimationSpec r22, kotlin.jvm.functions.Function1 r23, kotlin.jvm.functions.Function3 r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 699
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.Crossfade(androidx.compose.animation.core.Transition, androidx.compose.ui.Modifier, androidx.compose.animation.core.FiniteAnimationSpec, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void LazyColumn(androidx.compose.ui.Modifier r30, androidx.compose.foundation.lazy.LazyListState r31, androidx.compose.foundation.layout.PaddingValuesImpl r32, boolean r33, androidx.compose.foundation.layout.Arrangement.Vertical r34, androidx.compose.ui.Alignment.Horizontal r35, androidx.compose.foundation.gestures.DefaultFlingBehavior r36, boolean r37, final kotlin.jvm.functions.Function1 r38, androidx.compose.runtime.Composer r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.LazyColumn(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.PaddingValuesImpl, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Horizontal, androidx.compose.foundation.gestures.DefaultFlingBehavior, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0324 A[LOOP:0: B:187:0x0320->B:189:0x0324, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03fc A[LOOP:1: B:213:0x03fa->B:214:0x03fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x040d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void LazyList(final androidx.compose.ui.Modifier r32, final androidx.compose.foundation.lazy.LazyListState r33, final androidx.compose.foundation.layout.PaddingValuesImpl r34, final boolean r35, final boolean r36, final androidx.compose.foundation.gestures.DefaultFlingBehavior r37, final boolean r38, int r39, androidx.compose.ui.Alignment.Horizontal r40, androidx.compose.foundation.layout.Arrangement.Vertical r41, androidx.compose.ui.Alignment.Vertical r42, androidx.compose.foundation.layout.Arrangement.Horizontal r43, final kotlin.jvm.functions.Function1 r44, androidx.compose.runtime.Composer r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instruction units count: 1184
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.LazyList(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.PaddingValuesImpl, boolean, boolean, androidx.compose.foundation.gestures.DefaultFlingBehavior, boolean, int, androidx.compose.ui.Alignment$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void MainPageLayout(kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function2 r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instruction units count: 979
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.MainPageLayout(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public static final void NetworkProperties(ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1737397325);
        ActualKt.Screen(null, composableLambda(composerImpl, 404622337, new AppKt$AppProperties$1(viewModel, 6)), composerImpl, 48, 1);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$AppProperties$2(viewModel, i, 5);
    }

    public static final void OverviewBody(Composer composer, int i) {
        boolean z;
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-2122132620);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MutableState mutableStateCreateViewModel = Utf8.createViewModel(OverviewKt$OverviewBody$model$2.INSTANCE, composerImpl);
            ScrollState scrollStateRememberScrollState = _UtilKt.rememberScrollState(composerImpl);
            composerImpl.startReplaceableGroup(629725218);
            if (scrollStateRememberScrollState.getValue() > 0) {
                InsetsControllerKt.acquireDrawingUnderInsets(composerImpl, 0);
            }
            composerImpl.end(false);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierVerticalScroll$default = _UtilKt.verticalScroll$default(SizeKt.FillWholeMaxSize, scrollStateRememberScrollState);
            LayoutInsets layoutInsets = LayoutInsets.Zero;
            Modifier modifierPadding = Sui.padding(modifierVerticalScroll$default, MainApp.Companion.getCurrent(composerImpl).asPaddingValues(composerImpl));
            composerImpl.startReplaceableGroup(-483455358);
            Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierPadding);
            boolean z2 = composerImpl.applier instanceof Applier;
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
            CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
            _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            _UtilKt.m659setimpl(composerImpl, density, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), composerImpl, 2058660585);
            int iOrdinal = ((AppLayout) composerImpl.consume(AppLayoutKt.LocalAppLayout)).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                composerImpl.startReplaceableGroup(-1208485867);
                ResultKt.AppBanner(composerImpl, 0);
                float f = 10;
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
                ResultKt.RunningStatus((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
                Traffics((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
                GeneralKt.General((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
                ResultKt.Listeners((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
                _UtilKt.Statistics((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
            } else if (iOrdinal != 2) {
                composerImpl.startReplaceableGroup(-1208484511);
            } else {
                composerImpl.startReplaceableGroup(-1208485324);
                composerImpl.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion);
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
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion);
                composerImpl.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                Density density3 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection3 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf3 = LayoutKt.materializerOf(modifierWeight$default);
                if (!z2) {
                    _UtilKt.invalidApplier();
                    throw null;
                }
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    shapesKt$LocalShapes$1 = shapesKt$LocalShapes$12;
                    composerImpl.createNode(shapesKt$LocalShapes$1);
                } else {
                    shapesKt$LocalShapes$1 = shapesKt$LocalShapes$12;
                    composerImpl.useNode();
                }
                composerImpl.reusing = false;
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$13 = shapesKt$LocalShapes$1;
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf3, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyColumnMeasurePolicy2, anonymousClass1, composerImpl, density3, anonymousClass12, composerImpl, layoutDirection3, anonymousClass13, composerImpl, viewConfiguration3, anonymousClass14, composerImpl), composerImpl, 2058660585);
                ResultKt.AppBanner(composerImpl, 0);
                float f2 = 10;
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f2), composerImpl, 6);
                ResultKt.RunningStatus((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f2), composerImpl, 6);
                Traffics((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f2), composerImpl, 6);
                _UtilKt.Statistics((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                composerImpl.end(false);
                composerImpl.end(true);
                composerImpl.end(false);
                composerImpl.end(false);
                Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 15), composerImpl, 6);
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, companion);
                composerImpl.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                Density density4 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection4 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration4 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf4 = LayoutKt.materializerOf(modifierWeight$default2);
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
                composableLambdaImplMaterializerOf4.invoke((Object) _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyColumnMeasurePolicy3, anonymousClass1, composerImpl, density4, anonymousClass12, composerImpl, layoutDirection4, anonymousClass13, composerImpl, viewConfiguration4, anonymousClass14, composerImpl), (Object) composerImpl, (Object) 0);
                composerImpl.startReplaceableGroup(2058660585);
                GeneralKt.General((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f2), composerImpl, 6);
                ResultKt.Listeners((com.github.kr328.clash.app.main.overview.ViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
                composerImpl.end(false);
                composerImpl.end(true);
                composerImpl.end(false);
                composerImpl.end(false);
                composerImpl.end(false);
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, true, false, false, false);
                z = false;
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z, true, z, z);
            }
            z = false;
            composerImpl.end(false);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z, true, z, z);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Popup-60JtlcE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m605Popup60JtlcE(kotlin.jvm.functions.Function0 r19, long r20, androidx.compose.ui.Alignment r22, kotlin.jvm.functions.Function2 r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.m605Popup60JtlcE(kotlin.jvm.functions.Function0, long, androidx.compose.ui.Alignment, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void PopupLayout(int r29, int r30, androidx.compose.runtime.Composer r31, androidx.compose.ui.Modifier r32, kotlin.jvm.functions.Function2 r33, kotlin.jvm.functions.Function2 r34, kotlin.jvm.functions.Function2 r35, kotlin.jvm.functions.Function3 r36) {
        /*
            Method dump skipped, instruction units count: 832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.PopupLayout(int, int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3):void");
    }

    public static final void ProfilesBody(Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1999160701);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MutableState mutableStateCreateViewModel = Utf8.createViewModel(ProfilesKt$ProfilesBody$model$2.INSTANCE, composerImpl);
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            if (objNextSlot == artificialStackFrames) {
                objNextSlot = _UtilKt.mutableStateOf$default(Boolean.FALSE);
                composerImpl.updateValue(objNextSlot);
            }
            int i2 = 0;
            composerImpl.end(false);
            MutableState mutableState = (MutableState) objNextSlot;
            composerImpl.startReplaceableGroup(1203281149);
            int i3 = 8;
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl.changed(mutableState);
                Object objNextSlot2 = composerImpl.nextSlot();
                if (zChanged || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 7, composerImpl);
                }
                composerImpl.end(false);
                Function0 function0 = (Function0) objNextSlot2;
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged2 = composerImpl.changed(mutableStateCreateViewModel);
                Object objNextSlot3 = composerImpl.nextSlot();
                if (zChanged2 || objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = new MagnifierKt$magnifier$4$4$1(mutableStateCreateViewModel, i3);
                    composerImpl.updateValue(objNextSlot3);
                }
                composerImpl.end(false);
                ResultKt.ProfileCreator(function0, (Function1) objNextSlot3, composerImpl, 0);
            }
            composerImpl.end(false);
            TaskState taskState = (TaskState) collectAsStateOnVisible(((com.github.kr328.clash.app.main.profiles.ViewModel) mutableStateCreateViewModel.getValue()).sessionsTask.state, composerImpl).getValue();
            int i4 = 9;
            if (taskState instanceof TaskState.Executed) {
                composerImpl.startReplaceableGroup(1203281401);
                composerImpl.startReplaceableGroup(1618982084);
                boolean zChanged3 = composerImpl.changed(mutableState) | composerImpl.changed(taskState) | composerImpl.changed(mutableStateCreateViewModel);
                Object objNextSlot4 = composerImpl.nextSlot();
                if (zChanged3 || objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = new Http.AnonymousClass3.AnonymousClass2(mutableState, taskState, mutableStateCreateViewModel, 12);
                    composerImpl.updateValue(objNextSlot4);
                }
                composerImpl.end(false);
                UnsignedKt.DisposableEffect(taskState, (Function1) objNextSlot4, composerImpl);
                TaskState.Executed executed = (TaskState.Executed) taskState;
                if (!(executed.result instanceof Result.Failure)) {
                    composerImpl.startReplaceableGroup(1203281752);
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged4 = composerImpl.changed(mutableStateCreateViewModel);
                    Object objNextSlot5 = composerImpl.nextSlot();
                    if (zChanged4 || objNextSlot5 == artificialStackFrames) {
                        objNextSlot5 = new MagnifierKt$magnifier$4$4$1.AnonymousClass1(mutableStateCreateViewModel, i3);
                        composerImpl.updateValue(objNextSlot5);
                    }
                    composerImpl.end(false);
                    Object obj = executed.result;
                    ResultKt.throwOnFailure(obj);
                    ResultKt.ProfileEditor((Function0) objNextSlot5, (UUID) obj, composerImpl, 64);
                } else {
                    composerImpl.startReplaceableGroup(1203281957);
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged5 = composerImpl.changed(mutableStateCreateViewModel);
                    Object objNextSlot6 = composerImpl.nextSlot();
                    if (zChanged5 || objNextSlot6 == artificialStackFrames) {
                        objNextSlot6 = new MagnifierKt$magnifier$4$4$1.AnonymousClass1(mutableStateCreateViewModel, i4);
                        composerImpl.updateValue(objNextSlot6);
                    }
                    composerImpl.end(false);
                    _UtilKt.ErrorPopup((Function0) objNextSlot6, composableLambda(composerImpl, -728387819, new ProfilesKt$ProfilesBody$6(taskState, i2)), composerImpl, 48);
                }
                composerImpl.end(false);
            } else if (taskState instanceof TaskState.Executing) {
                composerImpl.startReplaceableGroup(1203282447);
                if (((Sessions$CreateSessionSpec) ((TaskState.Executing) taskState).request).url != null) {
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged6 = composerImpl.changed(mutableStateCreateViewModel);
                    Object objNextSlot7 = composerImpl.nextSlot();
                    if (zChanged6 || objNextSlot7 == artificialStackFrames) {
                        objNextSlot7 = new MagnifierKt$magnifier$4$4$1.AnonymousClass1(mutableStateCreateViewModel, 10);
                        composerImpl.updateValue(objNextSlot7);
                    }
                    composerImpl.end(false);
                    _UtilKt.ProgressPopup((Function0) objNextSlot7, ComposableSingletons$ProfilesKt.f60lambda1, ComposableSingletons$ProfilesKt.f61lambda2, ComposableSingletons$ProfilesKt.f62lambda3, composerImpl, 3504, 0);
                }
            } else {
                composerImpl.startReplaceableGroup((taskState instanceof TaskState.Initialize) || taskState == null ? 1203282963 : 1203282973);
            }
            composerImpl.end(false);
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot8 = composerImpl.nextSlot();
            if (objNextSlot8 == artificialStackFrames) {
                objNextSlot8 = _UtilKt.mutableStateOf$default(null);
                composerImpl.updateValue(objNextSlot8);
            }
            composerImpl.end(false);
            MutableState mutableState2 = (MutableState) objNextSlot8;
            composerImpl.startReplaceableGroup(1203283051);
            if (((Profiles.Profile) mutableState2.getValue()) != null) {
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged7 = composerImpl.changed(mutableState2);
                Object objNextSlot9 = composerImpl.nextSlot();
                if (zChanged7 || objNextSlot9 == artificialStackFrames) {
                    objNextSlot9 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState2, 9, composerImpl);
                }
                composerImpl.end(false);
                Function0 function02 = (Function0) objNextSlot9;
                composerImpl.startReplaceableGroup(511388516);
                boolean zChanged8 = composerImpl.changed(mutableStateCreateViewModel) | composerImpl.changed(mutableState2);
                Object objNextSlot10 = composerImpl.nextSlot();
                if (zChanged8 || objNextSlot10 == artificialStackFrames) {
                    objNextSlot10 = new MainActivity.AnonymousClass2.AnonymousClass1(mutableStateCreateViewModel, 7, mutableState2);
                    composerImpl.updateValue(objNextSlot10);
                }
                composerImpl.end(false);
                _UtilKt.Options(function02, (Function1) objNextSlot10, (com.github.kr328.clash.app.main.profiles.ViewModel) mutableStateCreateViewModel.getValue(), (Profiles.Profile) mutableState2.getValue(), composerImpl, 4608);
            }
            composerImpl.end(false);
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged9 = composerImpl.changed(mutableStateCreateViewModel);
            Object objNextSlot11 = composerImpl.nextSlot();
            if (zChanged9 || objNextSlot11 == artificialStackFrames) {
                objNextSlot11 = new MagnifierKt$magnifier$4$4$1(mutableStateCreateViewModel, 7);
                composerImpl.updateValue(objNextSlot11);
            }
            composerImpl.end(false);
            Function1 function1 = (Function1) objNextSlot11;
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged10 = composerImpl.changed(mutableState2);
            Object objNextSlot12 = composerImpl.nextSlot();
            if (zChanged10 || objNextSlot12 == artificialStackFrames) {
                objNextSlot12 = new MagnifierKt$magnifier$4$2$1(mutableState2, 3);
                composerImpl.updateValue(objNextSlot12);
            }
            composerImpl.end(false);
            Function1 function12 = (Function1) objNextSlot12;
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged11 = composerImpl.changed(mutableState);
            Object objNextSlot13 = composerImpl.nextSlot();
            if (zChanged11 || objNextSlot13 == artificialStackFrames) {
                objNextSlot13 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 8, composerImpl);
            }
            composerImpl.end(false);
            int i5 = 2;
            ListKt.Profiles(function1, function12, (Function0) objNextSlot13, (List) ResultKt.collectAsStateOnVisible(((com.github.kr328.clash.app.main.profiles.ViewModel) mutableStateCreateViewModel.getValue()).profiles, null, null, composerImpl, 2).getValue(), (UUID) ResultKt.collectAsStateOnVisible(((com.github.kr328.clash.app.main.profiles.ViewModel) mutableStateCreateViewModel.getValue()).activeId, null, null, composerImpl, 2).getValue(), composerImpl, 36864);
            TaskState taskState2 = (TaskState) collectAsStateOnVisible(((com.github.kr328.clash.app.main.profiles.ViewModel) mutableStateCreateViewModel.getValue()).updater.state, composerImpl).getValue();
            if (taskState2 instanceof TaskState.Executed) {
                composerImpl.startReplaceableGroup(1203283715);
                int i6 = 1;
                if (!(((TaskState.Executed) taskState2).result instanceof Result.Failure)) {
                    composerImpl.startReplaceableGroup(1203283757);
                    Unit unit = Unit.INSTANCE;
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged12 = composerImpl.changed(mutableStateCreateViewModel);
                    Object objNextSlot14 = composerImpl.nextSlot();
                    if (zChanged12 || objNextSlot14 == artificialStackFrames) {
                        objNextSlot14 = new ProfilesKt$ProfilesBody$13$1(mutableStateCreateViewModel, null);
                        composerImpl.updateValue(objNextSlot14);
                    }
                    composerImpl.end(false);
                    UnsignedKt.LaunchedEffect(unit, (Function2) objNextSlot14, composerImpl);
                } else {
                    composerImpl.startReplaceableGroup(1203283877);
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged13 = composerImpl.changed(mutableStateCreateViewModel);
                    Object objNextSlot15 = composerImpl.nextSlot();
                    if (zChanged13 || objNextSlot15 == artificialStackFrames) {
                        objNextSlot15 = new MagnifierKt$magnifier$4$4$1.AnonymousClass1(mutableStateCreateViewModel, 6);
                        composerImpl.updateValue(objNextSlot15);
                    }
                    composerImpl.end(false);
                    _UtilKt.ErrorPopup((Function0) objNextSlot15, composableLambda(composerImpl, -1226937474, new ProfilesKt$ProfilesBody$6(taskState2, i6)), composerImpl, 48);
                }
                composerImpl.end(false);
            } else {
                boolean z = true;
                if (taskState2 instanceof TaskState.Executing) {
                    composerImpl.startReplaceableGroup(1203284301);
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged14 = composerImpl.changed(mutableStateCreateViewModel);
                    Object objNextSlot16 = composerImpl.nextSlot();
                    if (zChanged14 || objNextSlot16 == artificialStackFrames) {
                        objNextSlot16 = new MagnifierKt$magnifier$4$4$1.AnonymousClass1(mutableStateCreateViewModel, 7);
                        composerImpl.updateValue(objNextSlot16);
                    }
                    composerImpl.end(false);
                    _UtilKt.ProgressPopup((Function0) objNextSlot16, ComposableSingletons$ProfilesKt.f63lambda4, composableLambda(composerImpl, 1661320025, new ProfilesKt$ProfilesBody$6(taskState2, i5)), ComposableSingletons$ProfilesKt.f64lambda5, composerImpl, 3504, 0);
                } else {
                    if (!(taskState2 instanceof TaskState.Initialize) && taskState2 != null) {
                        z = false;
                    }
                    composerImpl.startReplaceableGroup(z ? 1203284762 : 1203284772);
                }
            }
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 5);
    }

    public static final void ProvidersPage(Function0 function0, List list, Function2 function2, Function2 function22, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1442125861);
        SubpageLayout(24630, 12, composerImpl, null, ComposableSingletons$ProvidersKt.f81lambda1, composableLambda(composerImpl, -1462791886, new PopupsKt$ErrorPopup$1.AnonymousClass1(function0, i, 7)), null, composableLambda(composerImpl, -2116221544, new DialogsKt$AllPackagesPage$1.AnonymousClass1(list, function2, function22, i, 2)));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CrossfadeKt$Crossfade$5$1(function0, list, function2, function22, i, 4);
    }

    public static final void ProxyBody(DataViewModel dataViewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-904013259);
        MutableState mutableStateCreateViewModel = Utf8.createViewModel(new Clash.AnonymousClass1.C00151.C00161(23, dataViewModel), composerImpl);
        int i2 = 8;
        if (((UIViewModel) mutableStateCreateViewModel.getValue()).getGroups().isEmpty()) {
            composerImpl.startReplaceableGroup(-1188188900);
            FillModifier fillModifier = SizeKt.FillWholeMaxSize;
            MeasurePolicy measurePolicyM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 733328855, Alignment.Companion.Center, false, composerImpl, -1323940314);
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
            _UtilKt.m659setimpl(composerImpl, measurePolicyM, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
            ResultKt.Warning(null, ComposableSingletons$ProxyKt.f87lambda3, composerImpl, 48, 1);
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
            composerImpl.end(false);
        } else {
            composerImpl.startReplaceableGroup(-1188188714);
            ProxyFrame((UIViewModel) mutableStateCreateViewModel.getValue(), composerImpl, 8);
        }
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupLayout.AnonymousClass4(i, i2, dataViewModel);
    }

    public static final void ProxyFrame(UIViewModel uIViewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1052701484);
        LayoutInsets layoutInsets = (LayoutInsets) composerImpl.consume(InsetsKt.LocalLayoutInsets);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(layoutInsets);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            float f = 5;
            objNextSlot = new PaddingValuesImpl(layoutInsets.start + f, layoutInsets.top + f, layoutInsets.end + f + 28, layoutInsets.bottom + f);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        PaddingValuesImpl paddingValuesImpl = (PaddingValuesImpl) objNextSlot;
        _UtilKt.m649MeasuredLayoutHintsRfXq3Jk(SizeKt.FillWholeMaxSize, 0.0f, paddingValuesImpl, ComposableSingletons$ProxyKt.f85lambda1, ComposableSingletons$ProxyKt.f86lambda2, composableLambda(composerImpl, -7550484, new ComposerImpl$recordInsert$1(uIViewModel, 14, paddingValuesImpl)), composerImpl, 224262, 2);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupLayout.AnonymousClass4(i, 9, uIViewModel);
    }

    public static final void ScrollPositionUpdater(LazyListItemProvider lazyListItemProvider, LazyListState lazyListState, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(3173830);
        int i3 = 4;
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(lazyListItemProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(lazyListState) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else if (lazyListItemProvider.getItemCount() > 0) {
            lazyListState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyListItemProvider);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(lazyListItemProvider, lazyListState, i, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SubpageLayout(int r31, int r32, androidx.compose.runtime.Composer r33, androidx.compose.ui.Modifier r34, kotlin.jvm.functions.Function2 r35, kotlin.jvm.functions.Function2 r36, kotlin.jvm.functions.Function2 r37, kotlin.jvm.functions.Function3 r38) {
        /*
            Method dump skipped, instruction units count: 999
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.SubpageLayout(int, int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3):void");
    }

    public static final void Traffics(com.github.kr328.clash.app.main.overview.ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-94330634);
        _UtilKt.m650OutlineBlockdjqsMU(null, 0.0f, 0.0f, composableLambda(composerImpl, -2005222031, new TrafficsKt$Traffics$1(viewModel, 0)), composerImpl, 3072, 7);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new GeneralKt.AnonymousClass2(viewModel, i, 4);
    }

    public static final void access$GroupList(UIViewModel uIViewModel, ProxyListLayoutState proxyListLayoutState, LayoutHints layoutHints, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1328881149);
        SurfaceKt.m150SurfaceT9BRK9s(Sui.m677padding3ABfNKs(Modifier.Companion.$$INSTANCE, 10), ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).medium, 0L, 0L, 0.0f, 5, composableLambda(composerImpl, 594151902, new MainActivity$onCreate$2$2$1(uIViewModel, proxyListLayoutState, layoutHints, 3)), composerImpl, 12779526, 92);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ProxyKt$GroupList$2(uIViewModel, proxyListLayoutState, layoutHints, i, 0);
    }

    public static final void access$GroupListLayout(UIViewModel uIViewModel, boolean z, Function1 function1, ProxyListLayoutState proxyListLayoutState, LayoutHints layoutHints, Function2 function2, Composer composer, int i) {
        boolean z2;
        Modifier modifierPointerInput;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(962619434);
        composerImpl.startReplaceableGroup(733328855);
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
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
        boolean z3 = composerImpl.applier instanceof Applier;
        if (!z3) {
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyRememberBoxMeasurePolicy, anonymousClass1);
        CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
        _UtilKt.m659setimpl(composerImpl, density, anonymousClass12);
        CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
        _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
        CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl, composableLambdaImplMaterializerOf, composerImpl, 0, 2058660585);
        function2.invoke(composerImpl, Integer.valueOf((i >> 15) & 14));
        Modifier modifierM680paddingqDBjuR0$default = Sui.m680paddingqDBjuR0$default(Sui.padding(new BoxChildData(Alignment.Companion.CenterEnd).then(SizeKt.FillWholeMaxSize), ((LayoutInsets) composerImpl.consume(InsetsKt.LocalLayoutInsets)).asPaddingValues(composerImpl)), 0.0f, 0.0f, 2, 0.0f, 11);
        composerImpl.startReplaceableGroup(-552267889);
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (z) {
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged = composerImpl.changed(function1);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == artificialStackFrames) {
                objNextSlot = new ProxyKt$GroupListLayout$1$1$1(function1, null);
                composerImpl.updateValue(objNextSlot);
            }
            z2 = false;
            composerImpl.end(false);
            modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit, (Function2) objNextSlot);
        } else {
            z2 = false;
            modifierPointerInput = companion;
        }
        composerImpl.end(z2);
        Modifier modifierThen = modifierM680paddingqDBjuR0$default.then(modifierPointerInput);
        Arrangement$End$1 arrangement$End$1 = Arrangement.End;
        composerImpl.startReplaceableGroup(693286680);
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, Alignment.Companion.Top, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierThen);
        if (!z3) {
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass1);
        _UtilKt.m659setimpl(composerImpl, density2, anonymousClass12);
        _UtilKt.m659setimpl(composerImpl, layoutDirection2, anonymousClass13);
        _UtilKt.m659setimpl(composerImpl, viewConfiguration2, anonymousClass14);
        composerImpl.enableReusing();
        composableLambdaImplMaterializerOf2.invoke((Object) new SkippableUpdater(composerImpl), (Object) composerImpl, (Object) 0);
        composerImpl.startReplaceableGroup(2058660585);
        _UtilKt.AnimatedVisibility(RowScopeInstance.INSTANCE, z, (Modifier) null, (EnterTransitionImpl) null, (ExitTransitionImpl) null, (String) null, composableLambda(composerImpl, -1646282900, new DialogsKt$AllPackagesPage$1.AnonymousClass1(uIViewModel, proxyListLayoutState, layoutHints, i, 3)), composerImpl, (i & 112) | 1572870, 30);
        BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
        composerImpl.startReplaceableGroup(-483455358);
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density3 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        LayoutDirection layoutDirection3 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposableLambdaImpl composableLambdaImplMaterializerOf3 = LayoutKt.materializerOf(companion);
        if (!z3) {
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, anonymousClass1);
        _UtilKt.m659setimpl(composerImpl, density3, anonymousClass12);
        _UtilKt.m659setimpl(composerImpl, layoutDirection3, anonymousClass13);
        _UtilKt.m659setimpl(composerImpl, viewConfiguration3, anonymousClass14);
        composerImpl.enableReusing();
        composableLambdaImplMaterializerOf3.invoke((Object) new SkippableUpdater(composerImpl), (Object) composerImpl, (Object) 0);
        composerImpl.startReplaceableGroup(2058660585);
        ImageVector imageVectorBuild = ResultKt._filterList;
        if (imageVectorBuild == null) {
            ImageVector.Builder builder = new ImageVector.Builder("Outlined.FilterList", 24.0f, 24.0f, 24.0f, 24.0f);
            int i2 = VectorKt.$r8$clinit;
            SolidColor solidColor = new SolidColor(Color.Black);
            CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
            builder2.moveTo(10.0f, 18.0f);
            builder2.horizontalLineToRelative(4.0f);
            builder2.verticalLineToRelative(-2.0f);
            builder2.horizontalLineToRelative(-4.0f);
            builder2.verticalLineToRelative(2.0f);
            builder2.close();
            builder2.moveTo(3.0f, 6.0f);
            builder2.verticalLineToRelative(2.0f);
            builder2.horizontalLineToRelative(18.0f);
            builder2.lineTo(21.0f, 6.0f);
            builder2.lineTo(3.0f, 6.0f);
            builder2.close();
            builder2.moveTo(6.0f, 13.0f);
            builder2.horizontalLineToRelative(12.0f);
            builder2.verticalLineToRelative(-2.0f);
            builder2.lineTo(6.0f, 11.0f);
            builder2.verticalLineToRelative(2.0f);
            builder2.close();
            ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
            imageVectorBuild = builder.build();
            ResultKt._filterList = imageVectorBuild;
        }
        long jM124getPrimary0d7_KjU = ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU();
        Modifier modifierClip = ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape);
        Boolean boolValueOf = Boolean.valueOf(z);
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged2 = composerImpl.changed(boolValueOf) | composerImpl.changed(function1);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new CheckboxKt$Checkbox$2$1(function1, z, 2);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        float f = 5;
        IconKt.m137Iconww6aTOc(imageVectorBuild, (String) null, SizeKt.m58size3ABfNKs(Sui.m677padding3ABfNKs(ActualKt.m169clickableXHw0xAI$default(modifierClip, false, null, (Function0) objNextSlot2, 7), f), 24), jM124getPrimary0d7_KjU, composerImpl, 48, 0);
        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, f), composerImpl, 6);
        Utf8.m628Scrollbar7zSek6w(proxyListLayoutState.getOffset(), new ProxyKt$GroupListLayout$1$2$2$2(proxyListLayoutState, 0), ((Number) proxyListLayoutState.maxOffsetState.getValue()).floatValue(), SizeKt.m60width3ABfNKs(SizeKt.FillWholeMaxHeight, 15), 0L, 0L, 0.0f, null, composerImpl, 3072, 240);
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ProxyKt$GroupListLayout$2(uIViewModel, z, function1, proxyListLayoutState, layoutHints, function2, i);
    }

    public static final void access$NameServerList(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, List list, Function1 function1, Function2 function2, Function2 function22, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-2065635799);
        ActualKt.UniqueList(screenKt$Screen$1$1$scope$1, list, function1, function2, function22, null, false, ComposableSingletons$NetworkKt.f158lambda2, ComposableSingletons$NetworkKt.f169lambda3, composerImpl, (i & 14) | 113246272 | (i & 896) | (i & 7168) | (57344 & i), 48);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ListKt.AnonymousClass2(screenKt$Screen$1$1$scope$1, list, function1, function2, function22, i);
    }

    public static final com.github.kr328.clash.app.main.profiles.ViewModel access$ProfilesBody$lambda$0(State state) {
        return (com.github.kr328.clash.app.main.profiles.ViewModel) state.getValue();
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProviderController$1, kotlin.jvm.internal.Lambda] */
    public static final void access$ProviderController(final Function2 function2, final Function2 function22, final Function1 function1, final Sessions$ProviderDescriptor sessions$ProviderDescriptor, Modifier modifier, final boolean z, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-858935843);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changedInstance(function22) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImpl.changed(sessions$ProviderDescriptor) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImpl.changed(modifier) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerImpl.changed(z) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final int i3 = i2;
            SurfaceKt.m150SurfaceT9BRK9s(modifier, ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).medium, 0L, 0L, 3, 0, composableLambda(composerImpl, -770393800, new Function2() { // from class: com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProviderController$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invoke(java.lang.Object r35, java.lang.Object r36) {
                    /*
                        Method dump skipped, instruction units count: 966
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProviderController$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }), composerImpl, ((i2 >> 12) & 14) | 12804096, 76);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ProxyKt$GroupListLayout$2(function2, function22, function1, sessions$ProviderDescriptor, modifier, z, i);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.github.kr328.clash.app.main.proxy.ProxyKt$ProxyList$3, kotlin.jvm.internal.Lambda] */
    public static final void access$ProxyList(final UIViewModel uIViewModel, ProxyListLayoutState proxyListLayoutState, LayoutHints layoutHints, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1502268494);
        Integer numValueOf = Integer.valueOf(System.identityHashCode(uIViewModel.getGroups()));
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(numValueOf);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        Object obj = objNextSlot;
        if (zChanged || objNextSlot == artificialStackFrames) {
            List<DataViewModel.Group> groups = uIViewModel.getGroups();
            ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(groups, 10));
            for (DataViewModel.Group group : groups) {
                arrayList.add(new LayoutHolder(group, uIViewModel.isVisible(group), layoutHints));
            }
            composerImpl.updateValue(arrayList);
            obj = arrayList;
        }
        composerImpl.end(false);
        List<LayoutHolder> list = (List) obj;
        composerImpl.startReplaceableGroup(-1179124890);
        for (LayoutHolder layoutHolder : list) {
            boolean zIsVisible = uIViewModel.isVisible(layoutHolder.getGroup());
            composerImpl.startReplaceableGroup(-25724892);
            UnsignedKt.LaunchedEffect(layoutHints, Boolean.valueOf(zIsVisible), Integer.valueOf(System.identityHashCode(layoutHolder.getGroup().getProxies())), new LayoutHolder$animateHeight$1(layoutHolder, layoutHints, zIsVisible, null), composerImpl);
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged2 = composerImpl.changed(layoutHolder);
            Object objNextSlot2 = composerImpl.nextSlot();
            if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                objNextSlot2 = layoutHolder.animatableHeight.internalState;
                composerImpl.updateValue(objNextSlot2);
            }
            composerImpl.end(false);
            composerImpl.end(false);
        }
        composerImpl.end(false);
        InfiniteTransition infiniteTransitionRememberInfiniteTransition = rememberInfiniteTransition(null, composerImpl, 1);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
        long jM124getPrimary0d7_KjU = ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m124getPrimary0d7_KjU();
        long j = Color.Transparent;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final InfiniteTransition.TransitionAnimationState transitionAnimationStateM552animateColorDTcfvLk = ResultKt.m552animateColorDTcfvLk(infiniteTransitionRememberInfiniteTransition, jM124getPrimary0d7_KjU, j, m617infiniteRepeatable9IiC70o$default(tween$default((int) timeUnit.toMillis(1L), null, 6), 2, 4), composerImpl);
        final InfiniteTransition.TransitionAnimationState transitionAnimationStateM552animateColorDTcfvLk2 = ResultKt.m552animateColorDTcfvLk(infiniteTransitionRememberInfiniteTransition, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m118getOnSecondary0d7_KjU(), j, m617infiniteRepeatable9IiC70o$default(tween$default((int) timeUnit.toMillis(1L), null, 6), 2, 4), composerImpl);
        ResultKt.ProxyListLayout(proxyListLayoutState, list, layoutHints, composableLambda(composerImpl, -894364189, new LayoutKt.AnonymousClass1(9, uIViewModel)), composableLambda(composerImpl, -1235348444, new Function4() { // from class: com.github.kr328.clash.app.main.proxy.ProxyKt$ProxyList$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                long jM124getPrimary0d7_KjU2;
                DataViewModel.Group group2 = (DataViewModel.Group) obj2;
                DataViewModel.Proxy proxy = (DataViewModel.Proxy) obj3;
                Composer composer2 = (Composer) obj4;
                int iIntValue = ((Number) obj5).intValue();
                String str = (String) group2.now$delegate.getValue();
                String str2 = proxy.name;
                boolean zAreEqual = UnsignedKt.areEqual(str, str2);
                UIViewModel uIViewModel2 = uIViewModel;
                MutableStateSet mutableStateSet = uIViewModel2.urlTesting;
                DataViewModel.Provider provider = proxy.provider;
                boolean z = mutableStateSet.contains(new UrlTestKey$Provider(provider.name)) || mutableStateSet.contains(new UrlTestKey$Proxy(provider.name, str2));
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (zAreEqual) {
                    composerImpl2.startReplaceableGroup(-1241814905);
                    jM124getPrimary0d7_KjU2 = z ? ((Color) transitionAnimationStateM552animateColorDTcfvLk2.getValue()).value : ((ColorScheme) composerImpl2.consume(ColorSchemeKt.LocalColorScheme)).m118getOnSecondary0d7_KjU();
                } else {
                    composerImpl2.startReplaceableGroup(-1241814706);
                    jM124getPrimary0d7_KjU2 = z ? ((Color) transitionAnimationStateM552animateColorDTcfvLk.getValue()).value : ((ColorScheme) composerImpl2.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU();
                }
                composerImpl2.end(false);
                _UtilKt.m648Item533V2PY(new CertificatePinner$check$1(uIViewModel2, group2, proxy, 12), new NodeCoordinator.AnonymousClass1(uIViewModel2, 20, proxy), group2, proxy, zAreEqual, jM124getPrimary0d7_KjU2, composer2, ((iIntValue << 6) & 7168) | 512);
                return Unit.INSTANCE;
            }
        }), composerImpl, (i & 896) | 27720);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new ProxyKt$GroupList$2(uIViewModel, proxyListLayoutState, layoutHints, i, 1);
    }

    public static final void access$ProxyStickerHeader(UIViewModel uIViewModel, int i, Composer composer, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-926320524);
        DataViewModel.Group group = (DataViewModel.Group) CollectionsKt___CollectionsKt.getOrNull(i, uIViewModel.getGroups());
        if (group != null) {
            SurfaceKt.m150SurfaceT9BRK9s(null, ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).medium, ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m125getPrimaryContainer0d7_KjU(), 0L, 0.0f, 5, composableLambda(composerImpl, -445958358, new VectorPainter$composeVector$1(group, 16, uIViewModel)), composerImpl, 12779520, 89);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new LazyListItemProviderImpl.C00301(uIViewModel, i, i2, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x02da -> B:105:0x02e5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x020b -> B:105:0x02e5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0271 -> B:89:0x0276). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.Serializable access$awaitDownAndSlop(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine r18, androidx.compose.runtime.State r19, androidx.compose.runtime.State r20, androidx.compose.ui.input.pointer.util.VelocityTracker r21, androidx.compose.foundation.gestures.Orientation r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.access$awaitDownAndSlop(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.ui.input.pointer.util.VelocityTracker, androidx.compose.foundation.gestures.Orientation, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2] */
    /* JADX INFO: renamed from: access$awaitDrag-Su4bsnU, reason: not valid java name */
    public static final Object m606access$awaitDragSu4bsnU(SuspendingPointerInputFilter.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, PointerInputChange pointerInputChange, long j, final VelocityTracker velocityTracker, final Channel channel, final boolean z, Orientation orientation, DraggableKt$draggable$9.AnonymousClass3.AnonymousClass1.C00051 c00051) {
        float fSignum = Math.signum(Offset.m203getXimpl(pointerInputChange.position));
        long j2 = pointerInputChange.position;
        channel.mo581trySendJP2dKIU(new DragEvent$DragStarted(Offset.m205minusMKHz9U(j2, ActualKt.Offset(Offset.m203getXimpl(j) * fSignum, Offset.m204getYimpl(j) * Math.signum(Offset.m204getYimpl(j2))))));
        if (z) {
            j = Offset.m207timestuRUvjQ(-1.0f, j);
        }
        channel.mo581trySendJP2dKIU(new DragEvent$DragDelta(j));
        return m621onDragOrUpAxegvzg(pointerEventHandlerCoroutine, orientation, pointerInputChange.id, new Function1() { // from class: androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
                UnsignedKt.addPointerInputChange((VelocityTracker) velocityTracker, pointerInputChange2);
                if (!Utf8.changedToUpIgnoreConsumed(pointerInputChange2)) {
                    long jPositionChangeInternal = Utf8.positionChangeInternal(pointerInputChange2, false);
                    pointerInputChange2.consume();
                    SendChannel sendChannel = (SendChannel) channel;
                    if (z) {
                        jPositionChangeInternal = Offset.m207timestuRUvjQ(-1.0f, jPositionChangeInternal);
                    }
                    sendChannel.mo581trySendJP2dKIU(new DragEvent$DragDelta(jPositionChangeInternal));
                }
                return Unit.INSTANCE;
            }
        }, c00051);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object animate(final androidx.compose.animation.core.AnimationState r27, final androidx.compose.animation.core.Animation r28, long r29, final kotlin.jvm.functions.Function1 r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.animate(androidx.compose.animation.core.AnimationState, androidx.compose.animation.core.Animation, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final InfiniteTransition.TransitionAnimationState animateFloat(InfiniteTransition infiniteTransition, float f, InfiniteRepeatableSpec infiniteRepeatableSpec, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(469472752);
        composerImpl.startReplaceableGroup(-644770905);
        InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateValue = animateValue(infiniteTransition, Float.valueOf(0.0f), Float.valueOf(f), VectorConvertersKt.FloatToVector, infiniteRepeatableSpec, "FloatAnimation", composerImpl);
        composerImpl.end(false);
        composerImpl.end(false);
        return transitionAnimationStateAnimateValue;
    }

    public static final InfiniteTransition.TransitionAnimationState animateValue(InfiniteTransition infiniteTransition, Object obj, Object obj2, TwoWayConverterImpl twoWayConverterImpl, InfiniteRepeatableSpec infiniteRepeatableSpec, String str, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -1062847727, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = infiniteTransition.new TransitionAnimationState(obj, obj2, twoWayConverterImpl, infiniteRepeatableSpec);
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) objM0m;
        UnsignedKt.SideEffect(new InfiniteTransitionKt$animateValue$1(obj, transitionAnimationState, obj2, infiniteRepeatableSpec), composerImpl);
        UnsignedKt.DisposableEffect(transitionAnimationState, new SuspendAnimationKt$animate$3(infiniteTransition, 1, transitionAnimationState), composerImpl);
        composerImpl.end(false);
        return transitionAnimationState;
    }

    /* JADX INFO: renamed from: app-impl, reason: not valid java name */
    public static final String m607appimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 62425274, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_categories_items_app);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final FlowsKt$unwrap$1 asStateFlow(StoreProvider storeProvider, Property.EnumProperty enumProperty) {
        return new FlowsKt$unwrap$1(enumProperty, 1, storeProvider);
    }

    /* JADX INFO: renamed from: background-bw27NRU, reason: not valid java name */
    public static final Modifier m608backgroundbw27NRU(Modifier modifier, long j, Shape shape) {
        return modifier.then(new Background(new Color(j), shape));
    }

    /* JADX INFO: renamed from: background-bw27NRU$default, reason: not valid java name */
    public static /* synthetic */ Modifier m609backgroundbw27NRU$default(Modifier modifier, long j) {
        return m608backgroundbw27NRU(modifier, j, Matrix.RectangleShape);
    }

    public static final int binarySearch(int[] iArr, int i) {
        int length = iArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            int i4 = iArr[i3];
            if (i > i4) {
                i2 = i3 + 1;
            } else {
                if (i >= i4) {
                    return i3;
                }
                length = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int bitsForSlot(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final boolean canBeSavedToBundle(Object obj) {
        if (obj instanceof SnapshotMutableStateImpl) {
            SnapshotMutableStateImpl snapshotMutableStateImpl = (SnapshotMutableStateImpl) obj;
            SnapshotMutationPolicy snapshotMutationPolicy = snapshotMutableStateImpl.policy;
            if (snapshotMutationPolicy != NeverEqualPolicy.INSTANCE && snapshotMutationPolicy != StructuralEqualityPolicy.INSTANCE && snapshotMutationPolicy != ReferentialEqualityPolicy.INSTANCE) {
                return false;
            }
            Object value = snapshotMutableStateImpl.getValue();
            if (value == null) {
                return true;
            }
            return canBeSavedToBundle(value);
        }
        if ((obj instanceof Function) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = AcceptableClasses;
        for (int i = 0; i < 7; i++) {
            if (clsArr[i].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final int ceilToIntPx(float f) {
        return ResultKt.roundToInt((float) Math.ceil(f));
    }

    /* JADX INFO: renamed from: checkScrollableContainerConstraints-K40F9xA, reason: not valid java name */
    public static final void m610checkScrollableContainerConstraintsK40F9xA(long j, Orientation orientation) {
        if (orientation == Orientation.Vertical) {
            if (!(Constraints.m450getMaxHeightimpl(j) != Integer.MAX_VALUE)) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else {
            if (!(Constraints.m451getMaxWidthimpl(j) != Integer.MAX_VALUE)) {
                throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        }
    }

    public static final MutableState collectAsStateOnVisible(StateFlow stateFlow, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1535843599);
        MutableState mutableStateCollectAsStateOnVisible = ResultKt.collectAsStateOnVisible(stateFlow, stateFlow.getValue(), EmptyCoroutineContext.INSTANCE, composerImpl, 0);
        composerImpl.end(false);
        return mutableStateCollectAsStateOnVisible;
    }

    public static final MutableState collectIsFocusedAsState(InteractionSource interactionSource, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -1805515472, -492369756);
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
            objNextSlot = new FocusInteractionKt$collectIsFocusedAsState$1$1(interactionSource, mutableState, null);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        UnsignedKt.LaunchedEffect(interactionSource, (Function2) objNextSlot, composerImpl);
        composerImpl.end(false);
        return mutableState;
    }

    public static List combineLists(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null) {
            return arrayList2;
        }
        if (arrayList2 == null) {
            return arrayList;
        }
        ArraySet arraySet = new ArraySet(arrayList2.size() + arrayList.size());
        arraySet.addAll(arrayList);
        arraySet.addAll(arrayList2);
        return new ArrayList(arraySet);
    }

    public static final ComplexDouble complexSqrt(double d) {
        return d < 0.0d ? new ComplexDouble(0.0d, Math.sqrt(Math.abs(d))) : new ComplexDouble(Math.sqrt(d), 0.0d);
    }

    public static final ComposableLambdaImpl composableLambda(Composer composer, int i, Lambda lambda) {
        ComposableLambdaImpl composableLambdaImpl;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(i);
        Object objNextSlot = composerImpl.nextSlot();
        if (objNextSlot == Alignment.Companion.Empty) {
            composableLambdaImpl = new ComposableLambdaImpl(i, true);
            composerImpl.updateValue(composableLambdaImpl);
        } else {
            composableLambdaImpl = (ComposableLambdaImpl) objNextSlot;
        }
        composableLambdaImpl.update(lambda);
        composerImpl.end(false);
        return composableLambdaImpl;
    }

    public static final ComposableLambdaImpl composableLambdaInstance(Lambda lambda, boolean z, int i) {
        ComposableLambdaImpl composableLambdaImpl = new ComposableLambdaImpl(i, z);
        composableLambdaImpl.update(lambda);
        return composableLambdaImpl;
    }

    public static final AnimationVector copy(AnimationVector animationVector) {
        AnimationVector animationVectorNewVector$animation_core_release = animationVector.newVector$animation_core_release();
        int size$animation_core_release = animationVectorNewVector$animation_core_release.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            animationVectorNewVector$animation_core_release.set$animation_core_release(animationVector.get$animation_core_release(i), i);
        }
        return animationVectorNewVector$animation_core_release;
    }

    public static byte[] createCompressibleBody(DexProfileData[] dexProfileDataArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            length += (((((dexProfileData.numMethodIds * 2) + 8) - 1) & (-8)) / 8) + (dexProfileData.classSetSize * 2) + generateDexKey(dexProfileData.apkName, dexProfileData.dexName, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + dexProfileData.hotMethodRegionSize;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, Utf8.V009_O_MR1)) {
            int length2 = dexProfileDataArr.length;
            while (i < length2) {
                DexProfileData dexProfileData2 = dexProfileDataArr[i];
                writeLineHeader(byteArrayOutputStream, dexProfileData2, generateDexKey(dexProfileData2.apkName, dexProfileData2.dexName, bArr));
                writeMethodsWithInlineCaches(byteArrayOutputStream, dexProfileData2);
                writeClasses(byteArrayOutputStream, dexProfileData2);
                writeMethodBitmap(byteArrayOutputStream, dexProfileData2);
                i++;
            }
        } else {
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                writeLineHeader(byteArrayOutputStream, dexProfileData3, generateDexKey(dexProfileData3.apkName, dexProfileData3.dexName, bArr));
            }
            int length3 = dexProfileDataArr.length;
            while (i < length3) {
                DexProfileData dexProfileData4 = dexProfileDataArr[i];
                writeMethodsWithInlineCaches(byteArrayOutputStream, dexProfileData4);
                writeClasses(byteArrayOutputStream, dexProfileData4);
                writeMethodBitmap(byteArrayOutputStream, dexProfileData4);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static final Transition.DeferredAnimation createDeferredAnimation(Transition transition, TwoWayConverterImpl twoWayConverterImpl, String str, Composer composer) {
        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1714122528);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(transition);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = transition.new DeferredAnimation(twoWayConverterImpl, str);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        Transition.DeferredAnimation deferredAnimation = (Transition.DeferredAnimation) objNextSlot;
        UnsignedKt.DisposableEffect(deferredAnimation, new SuspendAnimationKt$animate$3(transition, 3, deferredAnimation), composerImpl);
        if (transition.isSeeking() && (deferredAnimationData = (Transition.DeferredAnimation.DeferredAnimationData) deferredAnimation.data$delegate.getValue()) != null) {
            Function1 function1 = deferredAnimationData.targetValueByState;
            Transition transition2 = Transition.this;
            deferredAnimationData.animation.updateInitialAndTargetValue$animation_core_release(function1.invoke(transition2.getSegment().initialState), deferredAnimationData.targetValueByState.invoke(transition2.getSegment().targetState), (FiniteAnimationSpec) deferredAnimationData.transitionSpec.invoke(transition2.getSegment()));
        }
        composerImpl.end(false);
        return deferredAnimation;
    }

    public static final FontFamilyResolverImpl createFontFamilyResolver(Context context) {
        return new FontFamilyResolverImpl(new Alignment.Companion(context), new AndroidFontResolveInterceptor(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0));
    }

    public static final Transition.TransitionAnimationState createTransitionAnimation(Transition transition, Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec, TwoWayConverterImpl twoWayConverterImpl, String str, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-304821198);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(transition);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (zChanged || objNextSlot == artificialStackFrames) {
            objNextSlot = transition.new TransitionAnimationState(obj, ((AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj2)).newVector$animation_core_release(), twoWayConverterImpl);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        Transition.TransitionAnimationState transitionAnimationState = (Transition.TransitionAnimationState) objNextSlot;
        if (transition.isSeeking()) {
            transitionAnimationState.updateInitialAndTargetValue$animation_core_release(obj, obj2, finiteAnimationSpec);
        } else {
            transitionAnimationState.updateTargetValue$animation_core_release(obj2, finiteAnimationSpec);
        }
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged2 = composerImpl.changed(transition) | composerImpl.changed(transitionAnimationState);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new SuspendAnimationKt$animate$3(transition, 4, transitionAnimationState);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        UnsignedKt.DisposableEffect(transitionAnimationState, (Function1) objNextSlot2, composerImpl);
        composerImpl.end(false);
        return transitionAnimationState;
    }

    /* JADX INFO: renamed from: disabled-impl, reason: not valid java name */
    public static final String m611disabledimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 2060356320, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_overview_listeners_field_values_disabled);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final void doAnimationFrameWithScale(AnimationScope animationScope, long j, float f, Animation animation, AnimationState animationState, Function1 function1) {
        long durationNanos = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) == 0 ? animation.getDurationNanos() : (long) ((j - animationScope.startTimeNanos) / f);
        animationScope.lastFrameTimeNanos = j;
        animationScope.value$delegate.setValue(animation.getValueFromNanos(durationNanos));
        animationScope.velocityVector = animation.getVelocityVectorFromNanos(durationNanos);
        if (animation.isFinishedFromNanos(durationNanos)) {
            animationScope.finishedTimeNanos = animationScope.lastFrameTimeNanos;
            animationScope.isRunning$delegate.setValue(Boolean.FALSE);
        }
        updateState(animationScope, animationState);
        function1.invoke(animationScope);
    }

    public static String fastJoinToString$default(List list) {
        CharSequence charSequenceValueOf;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ",");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                charSequenceValueOf = (CharSequence) obj;
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                charSequenceValueOf = String.valueOf(obj);
            }
            sb.append(charSequenceValueOf);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final int findIndexByKey(LazyLayoutItemProvider lazyLayoutItemProvider, Object obj, int i) {
        Integer num;
        return obj == null ? i : ((i >= lazyLayoutItemProvider.getItemCount() || !UnsignedKt.areEqual(obj, lazyLayoutItemProvider.getKey(i))) && (num = (Integer) lazyLayoutItemProvider.getKeyToIndexMap().get(obj)) != null) ? num.intValue() : i;
    }

    public static String generateDexKey(String str, String str2, byte[] bArr) {
        byte[] bArr2 = Utf8.V001_N;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = Utf8.V005_O;
        String str3 = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                str2 = str2.replace("!", ":");
            }
            return str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                str2 = str2.replace("!", ":");
            }
            return str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    /* JADX INFO: renamed from: getAndroidTypefaceStyle-FO1MlWM, reason: not valid java name */
    public static final int m612getAndroidTypefaceStyleFO1MlWM(FontWeight fontWeight, int i) {
        boolean z = UnsignedKt.compare(fontWeight.weight, FontWeight.W600.weight) >= 0;
        boolean z2 = i == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final float getDurationScale(CoroutineContext coroutineContext) {
        int i = MotionDurationScale.$r8$clinit;
        MotionDurationScale motionDurationScale = (MotionDurationScale) coroutineContext.get(Alignment.Companion.$$INSTANCE$1);
        float scaleFactor = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
        if (scaleFactor >= 0.0f) {
            return scaleFactor;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final ImageVector getExtension() {
        ImageVector imageVector = _extension;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Extension", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(10.5f, 4.5f);
        builder2.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        builder2.verticalLineToRelative(2.0f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.verticalLineToRelative(6.0f);
        builder2.horizontalLineToRelative(2.0f);
        builder2.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        builder2.reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f);
        builder2.horizontalLineToRelative(-2.0f);
        builder2.verticalLineToRelative(6.0f);
        builder2.horizontalLineToRelative(-2.12f);
        builder2.curveToRelative(-0.68f, -1.75f, -2.39f, -3.0f, -4.38f, -3.0f);
        builder2.reflectiveCurveToRelative(-3.7f, 1.25f, -4.38f, 3.0f);
        builder2.horizontalLineTo(4.0f);
        builder2.verticalLineToRelative(-2.12f);
        builder2.curveToRelative(1.75f, -0.68f, 3.0f, -2.39f, 3.0f, -4.38f);
        builder2.curveToRelative(0.0f, -1.99f, -1.24f, -3.7f, -2.99f, -4.38f);
        builder2.lineTo(4.0f, 7.0f);
        builder2.horizontalLineToRelative(6.0f);
        builder2.verticalLineTo(5.0f);
        builder2.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        builder2.pins.add(new PathNode.RelativeMoveTo(0.0f, -2.0f));
        builder2.curveTo(9.12f, 2.5f, 8.0f, 3.62f, 8.0f, 5.0f);
        builder2.horizontalLineTo(4.0f);
        builder2.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        builder2.verticalLineToRelative(3.8f);
        builder2.horizontalLineToRelative(0.29f);
        builder2.curveToRelative(1.49f, 0.0f, 2.7f, 1.21f, 2.7f, 2.7f);
        builder2.reflectiveCurveToRelative(-1.21f, 2.7f, -2.7f, 2.7f);
        builder2.horizontalLineTo(2.0f);
        builder2.verticalLineTo(20.0f);
        builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        builder2.horizontalLineToRelative(3.8f);
        builder2.verticalLineToRelative(-0.3f);
        builder2.curveToRelative(0.0f, -1.49f, 1.21f, -2.7f, 2.7f, -2.7f);
        builder2.reflectiveCurveToRelative(2.7f, 1.21f, 2.7f, 2.7f);
        builder2.verticalLineToRelative(0.3f);
        builder2.horizontalLineTo(17.0f);
        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        builder2.verticalLineToRelative(-4.0f);
        builder2.curveToRelative(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        builder2.reflectiveCurveTo(20.38f, 11.0f, 19.0f, 11.0f);
        builder2.verticalLineTo(7.0f);
        builder2.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        builder2.horizontalLineToRelative(-4.0f);
        builder2.curveToRelative(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _extension = imageVectorBuild;
        return imageVectorBuild;
    }

    public static final ImageVector getHelpOutline() {
        ImageVector imageVector = _helpOutline;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.HelpOutline", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(11.0f, 18.0f);
        builder2.horizontalLineToRelative(2.0f);
        builder2.verticalLineToRelative(-2.0f);
        builder2.horizontalLineToRelative(-2.0f);
        builder2.verticalLineToRelative(2.0f);
        builder2.close();
        builder2.moveTo(12.0f, 2.0f);
        builder2.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        builder2.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        builder2.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        builder2.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        builder2.close();
        builder2.moveTo(12.0f, 20.0f);
        builder2.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        builder2.reflectiveCurveToRelative(3.59f, -8.0f, 8.0f, -8.0f);
        builder2.reflectiveCurveToRelative(8.0f, 3.59f, 8.0f, 8.0f);
        builder2.reflectiveCurveToRelative(-3.59f, 8.0f, -8.0f, 8.0f);
        builder2.close();
        builder2.moveTo(12.0f, 6.0f);
        builder2.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        builder2.horizontalLineToRelative(2.0f);
        builder2.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        builder2.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        builder2.curveToRelative(0.0f, 2.0f, -3.0f, 1.75f, -3.0f, 5.0f);
        builder2.horizontalLineToRelative(2.0f);
        builder2.curveToRelative(0.0f, -2.25f, 3.0f, -2.5f, 3.0f, -5.0f);
        builder2.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _helpOutline = imageVectorBuild;
        return imageVectorBuild;
    }

    /* JADX INFO: renamed from: getKey-ZmokQxo, reason: not valid java name */
    public static final long m613getKeyZmokQxo(KeyEvent keyEvent) {
        return UnsignedKt.Key(keyEvent.getKeyCode());
    }

    public static ArrayList getPeople(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return arrayList2;
        }
        _BOUNDARY$$ExternalSyntheticOutline0.m(it.next());
        throw null;
    }

    /* JADX INFO: renamed from: getType-ZmokQxo, reason: not valid java name */
    public static final int m614getTypeZmokQxo(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final ImageVector getVisibilityOff() {
        ImageVector imageVector = _visibilityOff;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
        builder2.moveTo(12.0f, 6.0f);
        builder2.curveToRelative(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        builder2.curveToRelative(-0.59f, 1.22f, -1.42f, 2.27f, -2.41f, 3.12f);
        builder2.lineToRelative(1.41f, 1.41f);
        builder2.curveToRelative(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        builder2.curveTo(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        builder2.curveToRelative(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        builder2.lineToRelative(1.65f, 1.65f);
        builder2.curveTo(10.66f, 6.09f, 11.32f, 6.0f, 12.0f, 6.0f);
        builder2.close();
        builder2.moveTo(10.93f, 7.14f);
        builder2.lineTo(13.0f, 9.21f);
        builder2.curveToRelative(0.57f, 0.25f, 1.03f, 0.71f, 1.28f, 1.28f);
        builder2.lineToRelative(2.07f, 2.07f);
        builder2.curveToRelative(0.08f, -0.34f, 0.14f, -0.7f, 0.14f, -1.07f);
        builder2.curveTo(16.5f, 9.01f, 14.48f, 7.0f, 12.0f, 7.0f);
        builder2.curveToRelative(-0.37f, 0.0f, -0.72f, 0.05f, -1.07f, 0.14f);
        builder2.close();
        builder2.moveTo(2.01f, 3.87f);
        builder2.lineToRelative(2.68f, 2.68f);
        builder2.curveTo(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        builder2.curveTo(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        builder2.curveToRelative(1.52f, 0.0f, 2.98f, -0.29f, 4.32f, -0.82f);
        builder2.lineToRelative(3.42f, 3.42f);
        builder2.lineToRelative(1.41f, -1.41f);
        builder2.lineTo(3.42f, 2.45f);
        builder2.lineTo(2.01f, 3.87f);
        builder2.close();
        builder2.moveTo(9.51f, 11.37f);
        builder2.lineToRelative(2.61f, 2.61f);
        builder2.curveToRelative(-0.04f, 0.01f, -0.08f, 0.02f, -0.12f, 0.02f);
        builder2.curveToRelative(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        builder2.curveToRelative(0.0f, -0.05f, 0.01f, -0.08f, 0.01f, -0.13f);
        builder2.close();
        builder2.moveTo(6.11f, 7.97f);
        builder2.lineToRelative(1.75f, 1.75f);
        builder2.curveToRelative(-0.23f, 0.55f, -0.36f, 1.15f, -0.36f, 1.78f);
        builder2.curveToRelative(0.0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f);
        builder2.curveToRelative(0.63f, 0.0f, 1.23f, -0.13f, 1.77f, -0.36f);
        builder2.lineToRelative(0.98f, 0.98f);
        builder2.curveToRelative(-0.88f, 0.24f, -1.8f, 0.38f, -2.75f, 0.38f);
        builder2.curveToRelative(-3.79f, 0.0f, -7.17f, -2.13f, -8.82f, -5.5f);
        builder2.curveToRelative(0.7f, -1.43f, 1.72f, -2.61f, 2.93f, -3.53f);
        builder2.close();
        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
        ImageVector imageVectorBuild = builder.build();
        _visibilityOff = imageVectorBuild;
        return imageVectorBuild;
    }

    /* JADX INFO: renamed from: help-impl, reason: not valid java name */
    public static final String m615helpimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1730617014, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_categories_items_help);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: inbounds-impl, reason: not valid java name */
    public static final String m616inboundsimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -409330545, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_categories_items_inbounds);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: infiniteRepeatable-9IiC70o$default, reason: not valid java name */
    public static InfiniteRepeatableSpec m617infiniteRepeatable9IiC70o$default(DurationBasedAnimationSpec durationBasedAnimationSpec, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return new InfiniteRepeatableSpec(durationBasedAnimationSpec, i, (i2 & 4) != 0 ? 0 : 0L);
    }

    public static final void initializeShizukuActivityManagerCompat() throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        int i = Build.VERSION.SDK_INT;
        Field declaredField = i >= 26 ? ActivityManager.class.getDeclaredField("IActivityManagerSingleton") : Class.forName("android.app.ActivityManagerNative").getDeclaredField("gDefault");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(null);
        final Object objInvoke = obj.getClass().getMethod("get", new Class[0]).invoke(obj, new Object[0]);
        Field declaredField2 = obj.getClass().getSuperclass().getDeclaredField("mInstance");
        declaredField2.setAccessible(true);
        final Method method = i >= 29 ? objInvoke.getClass().getMethod("getContentProviderExternal", String.class, Integer.TYPE, IBinder.class, String.class) : objInvoke.getClass().getMethod("getContentProviderExternal", String.class, Integer.TYPE, IBinder.class);
        declaredField2.set(obj, Proxy.newProxyInstance(ActivityManager.class.getClassLoader(), new Class[]{Class.forName("android.app.IActivityManager")}, new InvocationHandler() { // from class: com.github.kr328.clash.compat.ShizukuKt$$ExternalSyntheticLambda0
            /* JADX WARN: Removed duplicated region for block: B:29:0x0060 A[Catch: Exception -> 0x00a6, InvocationTargetException -> 0x00ba, TryCatch #2 {InvocationTargetException -> 0x00ba, Exception -> 0x00a6, blocks: (B:3:0x0003, B:5:0x0009, B:12:0x001e, B:15:0x0028, B:16:0x002c, B:19:0x0035, B:22:0x0041, B:24:0x0045, B:26:0x004b, B:28:0x0051, B:29:0x0060, B:30:0x006a, B:32:0x006d, B:34:0x0073, B:36:0x0079, B:37:0x0086, B:38:0x0090, B:41:0x0099, B:42:0x009c), top: B:51:0x0003 }] */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0086 A[Catch: Exception -> 0x00a6, InvocationTargetException -> 0x00ba, TryCatch #2 {InvocationTargetException -> 0x00ba, Exception -> 0x00a6, blocks: (B:3:0x0003, B:5:0x0009, B:12:0x001e, B:15:0x0028, B:16:0x002c, B:19:0x0035, B:22:0x0041, B:24:0x0045, B:26:0x004b, B:28:0x0051, B:29:0x0060, B:30:0x006a, B:32:0x006d, B:34:0x0073, B:36:0x0079, B:37:0x0086, B:38:0x0090, B:41:0x0099, B:42:0x009c), top: B:51:0x0003 }] */
            @Override // java.lang.reflect.InvocationHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r11, java.lang.reflect.Method r12, java.lang.Object[] r13) throws java.lang.Throwable {
                /*
                    r10 = this;
                    java.lang.Object r11 = r2
                    r0 = 0
                    java.lang.String r1 = r12.getName()     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r1 == 0) goto L9c
                    int r2 = r1.hashCode()     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r3 = 315178086(0x12c93c66, float:1.2699773E-27)
                    if (r2 == r3) goto L90
                    r3 = 972810068(0x39fbe754, float:4.8046804E-4)
                    if (r2 == r3) goto L2c
                    r3 = 1447459959(0x56467c77, float:5.455947E13)
                    if (r2 == r3) goto L1e
                    goto L9c
                L1e:
                    java.lang.String r2 = "refContentProvider"
                    boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r1 != 0) goto L28
                    goto L9c
                L28:
                    java.lang.Boolean r11 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    goto Lb9
                L2c:
                    java.lang.String r2 = "getContentProvider"
                    boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r1 != 0) goto L35
                    goto L9c
                L35:
                    int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.reflect.Method r2 = r1
                    r3 = 29
                    r4 = 0
                    r5 = 1
                    r6 = 2
                    r7 = 3
                    if (r1 < r3) goto L6a
                    int r1 = r13.length     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r3 = 4
                    if (r1 < r3) goto L60
                    r1 = r13[r6]     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    boolean r8 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r8 == 0) goto L60
                    r8 = r13[r7]     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    boolean r9 = r8 instanceof java.lang.Integer     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r9 == 0) goto L60
                    java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r3[r4] = r1     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r3[r5] = r8     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r3[r6] = r0     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r3[r7] = r1     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object r11 = r2.invoke(r11, r3)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    goto Lb9
                L60:
                    int r1 = r13.length     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r13, r1)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object r11 = r12.invoke(r11, r1)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    goto Lb9
                L6a:
                    int r1 = r13.length     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r1 < r7) goto L86
                    r1 = r13[r5]     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    boolean r3 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r3 == 0) goto L86
                    r3 = r13[r6]     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    boolean r8 = r3 instanceof java.lang.Integer     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r8 == 0) goto L86
                    java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r7[r4] = r1     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r7[r5] = r3     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    r7[r6] = r0     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object r11 = r2.invoke(r11, r7)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    goto Lb9
                L86:
                    int r1 = r13.length     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r13, r1)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object r11 = r12.invoke(r11, r1)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    goto Lb9
                L90:
                    java.lang.String r2 = "removeContentProvider"
                    boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    if (r1 != 0) goto L99
                    goto L9c
                L99:
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    goto Lb9
                L9c:
                    int r1 = r13.length     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object[] r1 = java.util.Arrays.copyOf(r13, r1)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    java.lang.Object r11 = r12.invoke(r11, r1)     // Catch: java.lang.Exception -> La6 java.lang.reflect.InvocationTargetException -> Lba
                    goto Lb9
                La6:
                    r1 = move-exception
                    java.lang.String r2 = "Proxy getContentProviderExternal failed"
                    r3 = 8
                    java.lang.String r4 = "ShizukuCompat"
                    com.github.kr328.clash.misc.Logger.warn$default(r4, r2, r1, r0, r3)
                    int r0 = r13.length
                    java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r0)
                    java.lang.Object r11 = r12.invoke(r11, r13)
                Lb9:
                    return r11
                Lba:
                    r11 = move-exception
                    java.lang.Throwable r11 = r11.getTargetException()
                    throw r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.compat.ShizukuKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
            }
        }));
    }

    public static final boolean isAndroidGetsocknameError(AssertionError assertionError) {
        Logger logger = Okio__JvmOkioKt.logger;
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? StringsKt__StringsKt.contains(message, "getsockname failed", false) : false;
    }

    public static int methodFlagBitmapIndex(int i, int i2, int i3) {
        if (i == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw new IllegalStateException(_BOUNDARY$$ExternalSyntheticOutline0.m("Unexpected flag: ", i));
    }

    /* JADX INFO: renamed from: name-impl$6, reason: not valid java name */
    public static final String m618nameimpl$6(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1870751666, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_launching_shizuku_name);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: network-impl, reason: not valid java name */
    public static final String m619networkimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1493045305, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_categories_items_network);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: new_profile-impl, reason: not valid java name */
    public static final String m620new_profileimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -532044494, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_new_profile);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ff, code lost:
    
        if ((!r15) != false) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:51:0x00e9, B:40:0x00c4], limit reached: 74 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0089 -> B:28:0x008f). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: onDragOrUp-Axegvzg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m621onDragOrUpAxegvzg(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine r18, androidx.compose.foundation.gestures.Orientation r19, long r20, androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.m621onDragOrUpAxegvzg(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine, androidx.compose.foundation.gestures.Orientation, long, androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: plus-FjFbRPM, reason: not valid java name */
    public static final Object m622plusFjFbRPM(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX INFO: renamed from: profiles-impl, reason: not valid java name */
    public static final String m623profilesimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1589179487, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_settings_categories_items_profiles);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static int[] readClasses(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int uInt16 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            uInt16 += ResultKt.readUInt16(byteArrayInputStream);
            iArr[i2] = uInt16;
        }
        return iArr;
    }

    public static DexProfileData[] readMeta(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, DexProfileData[] dexProfileDataArr) throws IOException {
        byte[] bArr3 = Utf8.METADATA_V001_N;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, Utf8.METADATA_V002)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int uInt16 = ResultKt.readUInt16(fileInputStream);
            byte[] compressed = ResultKt.readCompressed(fileInputStream, (int) ResultKt.readUInt(fileInputStream, 4), (int) ResultKt.readUInt(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(compressed);
            try {
                DexProfileData[] metadataV002Body = readMetadataV002Body(byteArrayInputStream, bArr2, uInt16, dexProfileDataArr);
                byteArrayInputStream.close();
                return metadataV002Body;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(Utf8.V015_S, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int uInt = (int) ResultKt.readUInt(fileInputStream, 1);
        byte[] compressed2 = ResultKt.readCompressed(fileInputStream, (int) ResultKt.readUInt(fileInputStream, 4), (int) ResultKt.readUInt(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(compressed2);
        try {
            DexProfileData[] metadataForNBody = readMetadataForNBody(byteArrayInputStream2, uInt, dexProfileDataArr);
            byteArrayInputStream2.close();
            return metadataForNBody;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static DexProfileData[] readMetadataForNBody(ByteArrayInputStream byteArrayInputStream, int i, DexProfileData[] dexProfileDataArr) {
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i != dexProfileDataArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int uInt16 = ResultKt.readUInt16(byteArrayInputStream);
            iArr[i2] = ResultKt.readUInt16(byteArrayInputStream);
            strArr[i2] = new String(ResultKt.read(byteArrayInputStream, uInt16), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            DexProfileData dexProfileData = dexProfileDataArr[i3];
            if (!dexProfileData.dexName.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            dexProfileData.classSetSize = i4;
            dexProfileData.classes = readClasses(byteArrayInputStream, i4);
        }
        return dexProfileDataArr;
    }

    public static DexProfileData[] readMetadataV002Body(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, DexProfileData[] dexProfileDataArr) {
        DexProfileData dexProfileData;
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i != dexProfileDataArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            ResultKt.readUInt16(byteArrayInputStream);
            String str = new String(ResultKt.read(byteArrayInputStream, ResultKt.readUInt16(byteArrayInputStream)), StandardCharsets.UTF_8);
            long uInt = ResultKt.readUInt(byteArrayInputStream, 4);
            int uInt16 = ResultKt.readUInt16(byteArrayInputStream);
            if (dexProfileDataArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i3 = 0; i3 < dexProfileDataArr.length; i3++) {
                    if (dexProfileDataArr[i3].dexName.equals(strSubstring)) {
                        dexProfileData = dexProfileDataArr[i3];
                        break;
                    }
                }
                dexProfileData = null;
            } else {
                dexProfileData = null;
            }
            if (dexProfileData == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            dexProfileData.mTypeIdCount = uInt;
            int[] classes = readClasses(byteArrayInputStream, uInt16);
            if (Arrays.equals(bArr, Utf8.V001_N)) {
                dexProfileData.classSetSize = uInt16;
                dexProfileData.classes = classes;
            }
        }
        return dexProfileDataArr;
    }

    public static DexProfileData[] readProfile(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, Utf8.V010_P)) {
            throw new IllegalStateException("Unsupported version");
        }
        int uInt = (int) ResultKt.readUInt(fileInputStream, 1);
        byte[] compressed = ResultKt.readCompressed(fileInputStream, (int) ResultKt.readUInt(fileInputStream, 4), (int) ResultKt.readUInt(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(compressed);
        try {
            DexProfileData[] uncompressedBody = readUncompressedBody(byteArrayInputStream, str, uInt);
            byteArrayInputStream.close();
            return uncompressedBody;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static DexProfileData[] readUncompressedBody(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        DexProfileData[] dexProfileDataArr = new DexProfileData[i];
        for (int i2 = 0; i2 < i; i2++) {
            int uInt16 = ResultKt.readUInt16(byteArrayInputStream);
            int uInt162 = ResultKt.readUInt16(byteArrayInputStream);
            dexProfileDataArr[i2] = new DexProfileData(str, new String(ResultKt.read(byteArrayInputStream, uInt16), StandardCharsets.UTF_8), ResultKt.readUInt(byteArrayInputStream, 4), uInt162, (int) ResultKt.readUInt(byteArrayInputStream, 4), (int) ResultKt.readUInt(byteArrayInputStream, 4), new int[uInt162], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            DexProfileData dexProfileData = dexProfileDataArr[i3];
            int iAvailable = byteArrayInputStream.available() - dexProfileData.hotMethodRegionSize;
            int uInt163 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = dexProfileData.methods;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                uInt163 += ResultKt.readUInt16(byteArrayInputStream);
                treeMap.put(Integer.valueOf(uInt163), 1);
                for (int uInt164 = ResultKt.readUInt16(byteArrayInputStream); uInt164 > 0; uInt164--) {
                    ResultKt.readUInt16(byteArrayInputStream);
                    int uInt = (int) ResultKt.readUInt(byteArrayInputStream, 1);
                    if (uInt != 6 && uInt != 7) {
                        while (uInt > 0) {
                            ResultKt.readUInt(byteArrayInputStream, 1);
                            for (int uInt2 = (int) ResultKt.readUInt(byteArrayInputStream, 1); uInt2 > 0; uInt2--) {
                                ResultKt.readUInt16(byteArrayInputStream);
                            }
                            uInt--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            dexProfileData.classes = readClasses(byteArrayInputStream, dexProfileData.classSetSize);
            int i4 = dexProfileData.numMethodIds;
            BitSet bitSetValueOf = BitSet.valueOf(ResultKt.read(byteArrayInputStream, ((((i4 * 2) + 8) - 1) & (-8)) / 8));
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = bitSetValueOf.get(methodFlagBitmapIndex(2, i5, i4)) ? 2 : 0;
                if (bitSetValueOf.get(methodFlagBitmapIndex(4, i5, i4))) {
                    i6 |= 4;
                }
                if (i6 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i5));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i5), Integer.valueOf(i6 | num.intValue()));
                }
            }
        }
        return dexProfileDataArr;
    }

    public static final FilePicker rememberFilePicker(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1562655041);
        Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(context);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = new FilePicker(context);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        FilePicker filePicker = (FilePicker) objNextSlot;
        composerImpl.end(false);
        return filePicker;
    }

    public static final InfiniteTransition rememberInfiniteTransition(String str, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, 1013651573, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = new InfiniteTransition();
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        InfiniteTransition infiniteTransition = (InfiniteTransition) objM0m;
        infiniteTransition.run$animation_core_release(composerImpl, 8);
        composerImpl.end(false);
        return infiniteTransition;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean replacableWith(androidx.compose.runtime.RecomposeScope r4, androidx.compose.runtime.RecomposeScopeImpl r5) {
        /*
            r0 = 1
            if (r4 == 0) goto L32
            boolean r1 = r4 instanceof androidx.compose.runtime.RecomposeScopeImpl
            r2 = 0
            if (r1 == 0) goto L31
            r1 = r4
            androidx.compose.runtime.RecomposeScopeImpl r1 = (androidx.compose.runtime.RecomposeScopeImpl) r1
            androidx.compose.runtime.CompositionImpl r3 = r1.composition
            if (r3 == 0) goto L1d
            androidx.compose.runtime.Anchor r3 = r1.anchor
            if (r3 == 0) goto L18
            boolean r3 = r3.getValid()
            goto L19
        L18:
            r3 = r2
        L19:
            if (r3 == 0) goto L1d
            r3 = r0
            goto L1e
        L1d:
            r3 = r2
        L1e:
            if (r3 == 0) goto L32
            boolean r4 = kotlin.UnsignedKt.areEqual(r4, r5)
            if (r4 != 0) goto L32
            androidx.compose.runtime.Anchor r4 = r1.anchor
            androidx.compose.runtime.Anchor r5 = r5.anchor
            boolean r4 = kotlin.UnsignedKt.areEqual(r4, r5)
            if (r4 == 0) goto L31
            goto L32
        L31:
            r0 = r2
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.replacableWith(androidx.compose.runtime.RecomposeScope, androidx.compose.runtime.RecomposeScopeImpl):boolean");
    }

    public static final int segment(SegmentedByteString segmentedByteString, int i) {
        int i2;
        int i3 = i + 1;
        int length = segmentedByteString.segments.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 <= length) {
                i2 = (i4 + length) >>> 1;
                int i5 = segmentedByteString.directory[i2];
                if (i5 >= i3) {
                    if (i5 <= i3) {
                        break;
                    }
                    length = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = (-i4) - 1;
                break;
            }
        }
        return i2 >= 0 ? i2 : ~i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlinx.serialization.KSerializer serializerByKTypeImpl$SerializersKt__SerializersKt(kotlin.UInt.Companion r5, kotlin.reflect.KType r6, boolean r7) {
        /*
            kotlin.reflect.KClass r0 = androidx.compose.ui.ActualKt.kclass(r6)
            boolean r1 = r6.isMarkedNullable()
            java.util.List r2 = r6.getArguments()
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.sequences.SequencesKt___SequencesJvmKt.collectionSizeOrDefault(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L1b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L47
            java.lang.Object r4 = r2.next()
            kotlin.reflect.KTypeProjection r4 = (kotlin.reflect.KTypeProjection) r4
            kotlin.reflect.KType r4 = r4.type
            if (r4 == 0) goto L2f
            r3.add(r4)
            goto L1b
        L2f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Star projections in type arguments are not allowed, but had "
            r5.<init>(r7)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L47:
            boolean r6 = r3.isEmpty()
            r2 = 0
            if (r6 == 0) goto L62
            if (r1 != 0) goto L5b
            kotlinx.serialization.internal.ClassValueCache r6 = kotlinx.serialization.SerializersCacheKt.SERIALIZERS_CACHE
            kotlinx.serialization.KSerializer r6 = r6.get(r0)
            if (r6 == 0) goto L59
            goto L7d
        L59:
            r6 = r2
            goto L7d
        L5b:
            kotlinx.serialization.internal.ClassValueCache r6 = kotlinx.serialization.SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE
            kotlinx.serialization.KSerializer r6 = r6.get(r0)
            goto L7d
        L62:
            if (r1 != 0) goto L67
            kotlinx.serialization.internal.ClassValueParametrizedCache r6 = kotlinx.serialization.SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE
            goto L69
        L67:
            kotlinx.serialization.internal.ClassValueParametrizedCache r6 = kotlinx.serialization.SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE
        L69:
            java.lang.Object r6 = r6.m586getgIAlus(r0, r3)
            if (r7 == 0) goto L75
            boolean r4 = r6 instanceof kotlin.Result.Failure
            if (r4 == 0) goto L7b
            r6 = r2
            goto L7b
        L75:
            java.lang.Throwable r4 = kotlin.Result.m547exceptionOrNullimpl(r6)
            if (r4 != 0) goto Lab
        L7b:
            kotlinx.serialization.KSerializer r6 = (kotlinx.serialization.KSerializer) r6
        L7d:
            if (r6 == 0) goto L80
            return r6
        L80:
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto L8a
            r5.getClass()
            goto La0
        L8a:
            java.util.ArrayList r6 = kotlin.UnsignedKt.serializersForParameters(r5, r3, r7)
            if (r6 != 0) goto L91
            return r2
        L91:
            okhttp3.Handshake$Companion$handshake$1 r7 = new okhttp3.Handshake$Companion$handshake$1
            r4 = 3
            r7.<init>(r4, r3)
            kotlinx.serialization.KSerializer r6 = kotlin.UnsignedKt.parametrizedSerializerOrNull(r0, r6, r7)
            if (r6 != 0) goto La1
            r5.getClass()
        La0:
            r6 = r2
        La1:
            if (r6 == 0) goto Lab
            if (r1 == 0) goto Laa
            kotlinx.serialization.KSerializer r2 = rikka.sui.Sui.getNullable(r6)
            goto Lab
        Laa:
            r2 = r6
        Lab:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.serializerByKTypeImpl$SerializersKt__SerializersKt(kotlin.UInt$Companion, kotlin.reflect.KType, boolean):kotlinx.serialization.KSerializer");
    }

    public static SpringSpec spring$default(float f, Object obj, int i) {
        float f2 = (i & 1) != 0 ? 1.0f : 0.0f;
        if ((i & 2) != 0) {
            f = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new SpringSpec(f2, f, obj);
    }

    public static final Object startUndispatchedOrReturn(ScopeCoroutine scopeCoroutine, ScopeCoroutine scopeCoroutine2, Function2 function2) throws Throwable {
        Object completedExceptionally;
        Object objMakeCompletingOnce$kotlinx_coroutines_core;
        try {
            Utf8.beforeCheckcastToFunctionOfArity(2, function2);
            completedExceptionally = function2.invoke(scopeCoroutine2, scopeCoroutine);
        } catch (Throwable th) {
            completedExceptionally = new CompletedExceptionally(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (completedExceptionally == coroutineSingletons || (objMakeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(completedExceptionally)) == ResultKt.COMPLETING_WAITING_CHILDREN) {
            return coroutineSingletons;
        }
        if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) objMakeCompletingOnce$kotlinx_coroutines_core).cause;
        }
        return ResultKt.unboxState(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    public static final long systemProp(String str, long j, long j2, long j3) {
        String property;
        int i = SystemPropsKt__SystemPropsKt.AVAILABLE_PROCESSORS;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(property);
        if (longOrNull == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = longOrNull.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int systemProp$default(String str, int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return (int) systemProp(str, i, i2, i3);
    }

    public static final void throwMissingFieldException(int i, int i2, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        StringBuilder sb;
        String str;
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(pluginGeneratedSerialDescriptor.names[i4]);
            }
            i3 >>>= 1;
        }
        String str2 = pluginGeneratedSerialDescriptor.serialName;
        if (arrayList.size() == 1) {
            sb = new StringBuilder("Field '");
            sb.append((String) arrayList.get(0));
            sb.append("' is required for type with serial name '");
            sb.append(str2);
            str = "', but it was missing";
        } else {
            sb = new StringBuilder("Fields ");
            sb.append(arrayList);
            sb.append(" are required for type with serial name '");
            sb.append(str2);
            str = "', but they were missing";
        }
        sb.append(str);
        throw new MissingFieldException(arrayList, sb.toString(), null);
    }

    public static final Object[] toArray(Collection collection) {
        int size = collection.size();
        Object[] objArr = EMPTY;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i2);
            }
            i = i2;
        }
    }

    public static boolean transcodeAndWriteBody(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = Utf8.V015_S;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = Utf8.V010_P;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrCreateCompressibleBody = createCompressibleBody(dexProfileDataArr, bArr3);
                ResultKt.writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
                ResultKt.writeUInt(byteArrayOutputStream, bArrCreateCompressibleBody.length, 4);
                byte[] bArrCompress = ResultKt.compress(bArrCreateCompressibleBody);
                ResultKt.writeUInt(byteArrayOutputStream, bArrCompress.length, 4);
                byteArrayOutputStream.write(bArrCompress);
                return true;
            }
            byte[] bArr4 = Utf8.V005_O;
            if (Arrays.equals(bArr, bArr4)) {
                ResultKt.writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
                for (DexProfileData dexProfileData : dexProfileDataArr) {
                    int size = dexProfileData.methods.size() * 4;
                    String strGenerateDexKey = generateDexKey(dexProfileData.apkName, dexProfileData.dexName, bArr4);
                    ResultKt.writeUInt16(byteArrayOutputStream, strGenerateDexKey.getBytes(StandardCharsets.UTF_8).length);
                    ResultKt.writeUInt16(byteArrayOutputStream, dexProfileData.classes.length);
                    ResultKt.writeUInt(byteArrayOutputStream, size, 4);
                    ResultKt.writeUInt(byteArrayOutputStream, dexProfileData.dexChecksum, 4);
                    byteArrayOutputStream.write(strGenerateDexKey.getBytes(StandardCharsets.UTF_8));
                    Iterator it = dexProfileData.methods.keySet().iterator();
                    while (it.hasNext()) {
                        ResultKt.writeUInt16(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        ResultKt.writeUInt16(byteArrayOutputStream, 0);
                    }
                    for (int i2 : dexProfileData.classes) {
                        ResultKt.writeUInt16(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = Utf8.V009_O_MR1;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrCreateCompressibleBody2 = createCompressibleBody(dexProfileDataArr, bArr5);
                ResultKt.writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
                ResultKt.writeUInt(byteArrayOutputStream, bArrCreateCompressibleBody2.length, 4);
                byte[] bArrCompress2 = ResultKt.compress(bArrCreateCompressibleBody2);
                ResultKt.writeUInt(byteArrayOutputStream, bArrCompress2.length, 4);
                byteArrayOutputStream.write(bArrCompress2);
                return true;
            }
            byte[] bArr6 = Utf8.V001_N;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            ResultKt.writeUInt16(byteArrayOutputStream, dexProfileDataArr.length);
            for (DexProfileData dexProfileData2 : dexProfileDataArr) {
                String strGenerateDexKey2 = generateDexKey(dexProfileData2.apkName, dexProfileData2.dexName, bArr6);
                ResultKt.writeUInt16(byteArrayOutputStream, strGenerateDexKey2.getBytes(StandardCharsets.UTF_8).length);
                TreeMap treeMap = dexProfileData2.methods;
                ResultKt.writeUInt16(byteArrayOutputStream, treeMap.size());
                ResultKt.writeUInt16(byteArrayOutputStream, dexProfileData2.classes.length);
                ResultKt.writeUInt(byteArrayOutputStream, dexProfileData2.dexChecksum, 4);
                byteArrayOutputStream.write(strGenerateDexKey2.getBytes(StandardCharsets.UTF_8));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    ResultKt.writeUInt16(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : dexProfileData2.classes) {
                    ResultKt.writeUInt16(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            ResultKt.writeUInt16(byteArrayOutputStream2, dexProfileDataArr.length);
            int i4 = 2;
            int i5 = 2;
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                ResultKt.writeUInt(byteArrayOutputStream2, dexProfileData3.dexChecksum, 4);
                ResultKt.writeUInt(byteArrayOutputStream2, dexProfileData3.mTypeIdCount, 4);
                ResultKt.writeUInt(byteArrayOutputStream2, dexProfileData3.numMethodIds, 4);
                String strGenerateDexKey3 = generateDexKey(dexProfileData3.apkName, dexProfileData3.dexName, bArr2);
                int length2 = strGenerateDexKey3.getBytes(StandardCharsets.UTF_8).length;
                ResultKt.writeUInt16(byteArrayOutputStream2, length2);
                i5 = i5 + 4 + 4 + 4 + 2 + (length2 * 1);
                byteArrayOutputStream2.write(strGenerateDexKey3.getBytes(StandardCharsets.UTF_8));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            WritableFileSection writableFileSection = new WritableFileSection(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(writableFileSection);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            for (int i7 = 0; i7 < dexProfileDataArr.length; i7++) {
                try {
                    DexProfileData dexProfileData4 = dexProfileDataArr[i7];
                    ResultKt.writeUInt16(byteArrayOutputStream3, i7);
                    ResultKt.writeUInt16(byteArrayOutputStream3, dexProfileData4.classSetSize);
                    i6 = i6 + 2 + 2 + (dexProfileData4.classSetSize * 2);
                    writeClasses(byteArrayOutputStream3, dexProfileData4);
                } finally {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i6 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray2.length);
            }
            WritableFileSection writableFileSection2 = new WritableFileSection(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(writableFileSection2);
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i8 = 0;
            int i9 = 0;
            while (i8 < dexProfileDataArr.length) {
                try {
                    DexProfileData dexProfileData5 = dexProfileDataArr[i8];
                    Iterator it3 = dexProfileData5.methods.entrySet().iterator();
                    int iIntValue = i;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        writeMethodBitmap(byteArrayOutputStream4, dexProfileData5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            writeMethodsWithInlineCaches(byteArrayOutputStream4, dexProfileData5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            ResultKt.writeUInt16(byteArrayOutputStream2, i8);
                            int length3 = byteArray3.length + i4 + byteArray4.length;
                            int i10 = i9 + 2 + 4;
                            ArrayList arrayList4 = arrayList3;
                            ResultKt.writeUInt(byteArrayOutputStream2, length3, 4);
                            ResultKt.writeUInt16(byteArrayOutputStream2, iIntValue);
                            byteArrayOutputStream2.write(byteArray3);
                            byteArrayOutputStream2.write(byteArray4);
                            i9 = i10 + length3;
                            i8++;
                            arrayList3 = arrayList4;
                            i = 0;
                            i4 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream2.toByteArray();
            if (i9 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray5.length);
            }
            WritableFileSection writableFileSection3 = new WritableFileSection(4, byteArray5, true);
            byteArrayOutputStream2.close();
            arrayList2.add(writableFileSection3);
            long j = 4;
            long size2 = j + j + 4 + ((long) (arrayList2.size() * 16));
            ResultKt.writeUInt(byteArrayOutputStream, arrayList2.size(), 4);
            int i11 = 0;
            while (i11 < arrayList2.size()) {
                WritableFileSection writableFileSection4 = (WritableFileSection) arrayList2.get(i11);
                ResultKt.writeUInt(byteArrayOutputStream, KVariance$EnumUnboxingLocalUtility.getMValue(writableFileSection4.mType), 4);
                ResultKt.writeUInt(byteArrayOutputStream, size2, 4);
                boolean z = writableFileSection4.mNeedsCompression;
                byte[] bArr7 = writableFileSection4.mContents;
                if (z) {
                    long length4 = bArr7.length;
                    byte[] bArrCompress3 = ResultKt.compress(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrCompress3);
                    ResultKt.writeUInt(byteArrayOutputStream, bArrCompress3.length, 4);
                    ResultKt.writeUInt(byteArrayOutputStream, length4, 4);
                    length = bArrCompress3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    ResultKt.writeUInt(byteArrayOutputStream, bArr7.length, 4);
                    ResultKt.writeUInt(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i11++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i12));
            }
            return true;
        } finally {
            try {
                byteArrayOutputStream2.close();
                throw th;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }

    public static TweenSpec tween$default(int i, Easing easing, int i2) {
        if ((i2 & 1) != 0) {
            i = 300;
        }
        if ((i2 & 4) != 0) {
            easing = EasingKt.FastOutSlowInEasing;
        }
        return new TweenSpec(i, 0, easing);
    }

    /* JADX INFO: renamed from: type_local_note-impl, reason: not valid java name */
    public static final String m624type_local_noteimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1817921208, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_create_profile_type_local_note);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: type_remote_note-impl, reason: not valid java name */
    public static final String m625type_remote_noteimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 301926449, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_create_profile_type_remote_note);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    public static final void updateState(AnimationScope animationScope, AnimationState animationState) {
        animationState.value$delegate.setValue(animationScope.getValue());
        AnimationVector animationVector = animationState.velocityVector;
        AnimationVector animationVector2 = animationScope.velocityVector;
        int size$animation_core_release = animationVector.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            animationVector.set$animation_core_release(animationVector2.get$animation_core_release(i), i);
        }
        animationState.finishedTimeNanos = animationScope.finishedTimeNanos;
        animationState.lastFrameTimeNanos = animationScope.lastFrameTimeNanos;
        animationState.isRunning = ((Boolean) animationScope.isRunning$delegate.getValue()).booleanValue();
    }

    public static final Transition updateTransition(Object obj, String str, Composer composer, int i, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(2029166765);
        if ((i2 & 2) != 0) {
            str = null;
        }
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        Object obj2 = Alignment.Companion.Empty;
        if (objNextSlot == obj2) {
            objNextSlot = new Transition(new MutableTransitionState(obj), str);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        Transition transition = (Transition) objNextSlot;
        transition.animateTo$animation_core_release(obj, composerImpl, (i & 14) | (i & 8) | 48);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(transition);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged || objNextSlot2 == obj2) {
            objNextSlot2 = new CrossfadeKt$Crossfade$4$1(transition, 1);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        UnsignedKt.DisposableEffect(transition, (Function1) objNextSlot2, composerImpl);
        composerImpl.end(false);
        return transition;
    }

    public static void writeClasses(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData) {
        int iIntValue = 0;
        for (int i : dexProfileData.classes) {
            Integer numValueOf = Integer.valueOf(i);
            ResultKt.writeUInt16(byteArrayOutputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    public static void writeLineHeader(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData, String str) throws IOException {
        ResultKt.writeUInt16(byteArrayOutputStream, str.getBytes(StandardCharsets.UTF_8).length);
        ResultKt.writeUInt16(byteArrayOutputStream, dexProfileData.classSetSize);
        ResultKt.writeUInt(byteArrayOutputStream, dexProfileData.hotMethodRegionSize, 4);
        ResultKt.writeUInt(byteArrayOutputStream, dexProfileData.dexChecksum, 4);
        ResultKt.writeUInt(byteArrayOutputStream, dexProfileData.numMethodIds, 4);
        byteArrayOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    public static void writeMethodBitmap(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData) throws IOException {
        byte[] bArr = new byte[((((dexProfileData.numMethodIds * 2) + 8) - 1) & (-8)) / 8];
        for (Map.Entry entry : dexProfileData.methods.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i = iIntValue2 & 2;
            int i2 = dexProfileData.numMethodIds;
            if (i != 0) {
                int iMethodFlagBitmapIndex = methodFlagBitmapIndex(2, iIntValue, i2);
                int i3 = iMethodFlagBitmapIndex / 8;
                bArr[i3] = (byte) ((1 << (iMethodFlagBitmapIndex % 8)) | bArr[i3]);
            }
            if ((iIntValue2 & 4) != 0) {
                int iMethodFlagBitmapIndex2 = methodFlagBitmapIndex(4, iIntValue, i2);
                int i4 = iMethodFlagBitmapIndex2 / 8;
                bArr[i4] = (byte) ((1 << (iMethodFlagBitmapIndex2 % 8)) | bArr[i4]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void writeMethodsWithInlineCaches(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData) {
        int i = 0;
        for (Map.Entry entry : dexProfileData.methods.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ResultKt.writeUInt16(byteArrayOutputStream, iIntValue - i);
                ResultKt.writeUInt16(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    public abstract void onFailed(Throwable th);

    public abstract void onLoaded(MetadataRepo metadataRepo);

    public static final Object[] toArray(Collection collection, Object[] objArr) {
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Object[] objArrCopyOf = size <= objArr.length ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                if (objArrCopyOf != objArr) {
                    return Arrays.copyOf(objArrCopyOf, i2);
                }
                objArr[i2] = null;
                return objArr;
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* JADX INFO: renamed from: BasicText-4YKlhWE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m602BasicText4YKlhWE(final java.lang.String r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.text.TextStyle r28, kotlin.jvm.functions.Function1 r29, int r30, boolean r31, int r32, int r33, androidx.compose.runtime.Composer r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.m602BasicText4YKlhWE(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function1, int, boolean, int, int, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Crossfade(java.lang.Object r16, androidx.compose.ui.Modifier r17, androidx.compose.animation.core.FiniteAnimationSpec r18, java.lang.String r19, kotlin.jvm.functions.Function3 r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Okio.Crossfade(java.lang.Object, androidx.compose.ui.Modifier, androidx.compose.animation.core.FiniteAnimationSpec, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }
}
