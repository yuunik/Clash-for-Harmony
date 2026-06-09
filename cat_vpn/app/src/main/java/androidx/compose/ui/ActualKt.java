package androidx.compose.ui;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import androidx.compose.animation.core.InfiniteTransition$run$1;
import androidx.compose.foundation.BorderKt$border$2;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.ClickableKt$clickable$4;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.ScrollKt$scroll$2$semantics$1;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$VerticalPointerDirectionConfig$1;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
import androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.LazyGridItemProvider;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$2;
import androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$3;
import androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$5;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1;
import androidx.compose.material.ripple.PlatformRipple;
import androidx.compose.material3.NavigationRailKt$NavigationRail$1;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidTextToolbar;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.os.BuildCompat;
import androidx.customview.poolingcontainer.PoolingContainerListenerHolder;
import com.github.kr328.clash.R;
import com.github.kr328.clash.ShizukuService$Companion$withBound$3;
import com.github.kr328.clash.app.api.LocalKt;
import com.github.kr328.clash.app.api.client.Http;
import com.github.kr328.clash.app.component.LayoutKt$SubpageLayout$1$2$1;
import com.github.kr328.clash.app.main.profiles.editor.BasicKt$BasicPage$4;
import com.github.kr328.clash.app.main.settings.CategoriesKt$CategoryLaunching$2;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import com.github.kr328.clash.app.main.settings.preference.ValuesKt;
import com.github.kr328.clash.app.window.insets.InsetsControllerKt;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.i18n.I18nImpl;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ThreadContextElement;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadState;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.CachedNames;
import net.lingala.zip4j.util.RawIO;
import okhttp3.TlsVersion;
import okio.Buffer;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActualKt {
    public static final int ContainerShape = 3;
    public static final int DisabledInputColor = 14;
    public static final int DisabledLabelColor = 14;
    public static final int DisabledLeadingIconColor = 14;
    public static final int DisabledOutlineColor = 14;
    public static final int DisabledSupportingColor = 14;
    public static final int DisabledTrailingIconColor = 14;
    public static final int ErrorFocusCaretColor = 2;
    public static final int ErrorLabelColor = 2;
    public static final int ErrorLeadingIconColor = 15;
    public static final int ErrorOutlineColor = 2;
    public static final int ErrorSupportingColor = 2;
    public static final int ErrorTrailingIconColor = 2;
    public static final int FocusLabelColor = 20;
    public static final int FocusLeadingIconColor = 15;
    public static final int FocusOutlineColor = 20;
    public static final int FocusSupportingColor = 15;
    public static final int FocusTrailingIconColor = 15;
    public static final int InputColor = 14;
    public static final int InputPlaceholderColor = 15;
    public static final int LabelColor = 15;
    public static final int LeadingIconColor = 15;
    public static final Symbol NONE;
    public static final int OutlineColor = 18;
    public static final Symbol PENDING;
    public static final int SupportingColor = 15;
    public static final int TrailingIconColor = 15;
    public static ImageVector _arrowUpward;
    public static ImageVector _errorOutline;
    public static ImageVector _help;
    public static ImageVector _search;
    public static ImageVector _visibility;
    public static RawIO cache;
    public static final float[] M1 = {0.80405736f, 0.026893456f, 0.04586542f, 0.3188387f, 0.9319606f, 0.26299807f, -0.11419419f, 0.05105356f, 0.83999807f};
    public static final float[] InverseM1 = {1.2485008f, -0.032856926f, -0.057883114f, -0.48331892f, 1.1044513f, -0.3194066f, 0.19910365f, -0.07159331f, 1.202023f};
    public static final int Start = 9;
    public static final int End = 6;
    public static final int Left = 10;
    public static final int Right = 5;
    public static final int Vertical = 48;
    public static final int[] EMPTY_INTS = new int[0];
    public static final Object[] EMPTY_OBJECTS = new Object[0];
    public static final TlsVersion.Companion EMPTY_DIAGNOSTICS = new TlsVersion.Companion(25);
    public static final TlsVersion.Companion LOG_DIAGNOSTICS = new TlsVersion.Companion(26);
    public static final RawIO notOnJava9 = new RawIO(null, null, null);
    public static final Symbol NO_THREAD_ELEMENTS = new Symbol("NO_THREAD_ELEMENTS", 0);
    public static final SerialDescriptor[] EMPTY_DESCRIPTOR_ARRAY = new SerialDescriptor[0];

    static {
        int i = 0;
        NONE = new Symbol("NONE", i);
        PENDING = new Symbol("PENDING", i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BasicUniqueListEditor(com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 r30, kotlin.jvm.functions.Function2 r31, kotlin.jvm.functions.Function1 r32, kotlin.jvm.functions.Function1 r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.BasicUniqueListEditor(com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0102  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r9v14, types: [androidx.compose.material3.SurfaceKt$Surface$3, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Button(final kotlin.jvm.functions.Function0 r31, androidx.compose.ui.Modifier r32, boolean r33, androidx.compose.ui.graphics.Shape r34, androidx.compose.material3.ButtonColors r35, androidx.compose.material3.ButtonElevation r36, androidx.compose.foundation.BorderStroke r37, androidx.compose.foundation.layout.PaddingValuesImpl r38, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r39, kotlin.jvm.functions.Function3 r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
        /*
            Method dump skipped, instruction units count: 959
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.Button(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.ui.graphics.Shape, androidx.compose.material3.ButtonColors, androidx.compose.material3.ButtonElevation, androidx.compose.foundation.BorderStroke, androidx.compose.foundation.layout.PaddingValuesImpl, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void Category(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, Function2 function2, Function3 function3, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl;
        ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$12;
        Function3 function32;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(-327952624);
        if ((i & 14) == 0) {
            i2 = (composerImpl2.changed(screenKt$Screen$1$1$scope$1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl2.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImpl2.changedInstance(function3) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && composerImpl2.getSkipping()) {
            composerImpl2.skipToGroupEnd();
            screenKt$Screen$1$1$scope$12 = screenKt$Screen$1$1$scope$1;
            function32 = function3;
            composerImpl = composerImpl2;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM680paddingqDBjuR0$default = Sui.m680paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, 12, 7);
            composerImpl2.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2);
            composerImpl2.startReplaceableGroup(-1323940314);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM680paddingqDBjuR0$default);
            boolean z = composerImpl2.applier instanceof Applier;
            if (!z) {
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
            CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
            _UtilKt.m659setimpl(composerImpl2, measurePolicyColumnMeasurePolicy, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            _UtilKt.m659setimpl(composerImpl2, density, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            _UtilKt.m659setimpl(composerImpl2, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
            Modifier modifierPadding = Sui.padding(Sui.padding(companion, screenKt$Screen$1$1$scope$1.$contentPadding), ValuesKt.PreferencePadding);
            composerImpl2.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl2);
            composerImpl2.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierPadding);
            if (!z) {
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
            SkippableUpdater skippableUpdaterM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl2, density2, anonymousClass12, composerImpl2, layoutDirection2, anonymousClass13, composerImpl2, viewConfiguration2, anonymousClass14, composerImpl2);
            composerImpl = composerImpl2;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, skippableUpdaterM, composerImpl, 2058660585);
            TextKt.ProvideTextStyle(((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelMedium, Okio.composableLambda(composerImpl, 1403067651, new LocalKt.AnonymousClass2(function2, i3, 15)), composerImpl, 48);
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
            composerImpl.end(false);
            screenKt$Screen$1$1$scope$12 = screenKt$Screen$1$1$scope$1;
            function32 = function3;
            function32.invoke(screenKt$Screen$1$1$scope$12, composerImpl, Integer.valueOf((i3 & 14) | ((i3 >> 3) & 112)));
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new NavigationRailKt$NavigationRail$1(screenKt$Screen$1$1$scope$12, function2, function32, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Clickable(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r18, kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function2 r20, kotlin.jvm.functions.Function2 r21, androidx.compose.ui.Modifier r22, boolean r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.Clickable(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ContextMenuArea(TextFieldSelectionManager textFieldSelectionManager, Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1985516685);
        if ((i & 112) == 0) {
            i2 = (composerImpl.changedInstance(function2) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 81) == 16 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            function2.invoke(composerImpl, Integer.valueOf((i2 >> 3) & 14));
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(textFieldSelectionManager, function2, i, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e3 A[LOOP:0: B:167:0x02e1->B:168:0x02e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void LazyGrid(androidx.compose.ui.Modifier r26, final androidx.compose.foundation.lazy.grid.LazyGridState r27, final kotlin.jvm.functions.Function2 r28, androidx.compose.foundation.layout.PaddingValuesImpl r29, boolean r30, final boolean r31, androidx.compose.foundation.gestures.DefaultFlingBehavior r32, final boolean r33, final androidx.compose.foundation.layout.Arrangement.Vertical r34, final androidx.compose.foundation.layout.Arrangement.Horizontal r35, final kotlin.jvm.functions.Function1 r36, androidx.compose.runtime.Composer r37, final int r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 985
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.LazyGrid(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, kotlin.jvm.functions.Function2, androidx.compose.foundation.layout.PaddingValuesImpl, boolean, boolean, androidx.compose.foundation.gestures.DefaultFlingBehavior, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void LazyLayout(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r15, androidx.compose.ui.Modifier r16, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r17, kotlin.jvm.functions.Function2 r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            r1 = r15
            r5 = r20
            r0 = r19
            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
            r2 = 852831187(0x32d52bd3, float:2.4816392E-8)
            r0.startRestartGroup(r2)
            r2 = r21 & 1
            if (r2 == 0) goto L14
            r2 = r5 | 6
            goto L24
        L14:
            r2 = r5 & 14
            if (r2 != 0) goto L23
            boolean r2 = r0.changed(r15)
            if (r2 == 0) goto L20
            r2 = 4
            goto L21
        L20:
            r2 = 2
        L21:
            r2 = r2 | r5
            goto L24
        L23:
            r2 = r5
        L24:
            r3 = r21 & 2
            if (r3 == 0) goto L2b
            r2 = r2 | 48
            goto L3e
        L2b:
            r4 = r5 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L3e
            r4 = r16
            boolean r6 = r0.changed(r4)
            if (r6 == 0) goto L3a
            r6 = 32
            goto L3c
        L3a:
            r6 = 16
        L3c:
            r2 = r2 | r6
            goto L40
        L3e:
            r4 = r16
        L40:
            r6 = r21 & 4
            if (r6 == 0) goto L47
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L5a
        L47:
            r7 = r5 & 896(0x380, float:1.256E-42)
            if (r7 != 0) goto L5a
            r7 = r17
            boolean r8 = r0.changed(r7)
            if (r8 == 0) goto L56
            r8 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r8 = 128(0x80, float:1.8E-43)
        L58:
            r2 = r2 | r8
            goto L5c
        L5a:
            r7 = r17
        L5c:
            r8 = r21 & 8
            if (r8 == 0) goto L63
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L76
        L63:
            r8 = r5 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L76
            r8 = r18
            boolean r9 = r0.changedInstance(r8)
            if (r9 == 0) goto L72
            r9 = 2048(0x800, float:2.87E-42)
            goto L74
        L72:
            r9 = 1024(0x400, float:1.435E-42)
        L74:
            r2 = r2 | r9
            goto L78
        L76:
            r8 = r18
        L78:
            r13 = r2
            r2 = r13 & 5851(0x16db, float:8.199E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r2 != r9) goto L8c
            boolean r2 = r0.getSkipping()
            if (r2 != 0) goto L86
            goto L8c
        L86:
            r0.skipToGroupEnd()
            r2 = r4
            r3 = r7
            goto Lb0
        L8c:
            if (r3 == 0) goto L91
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion.$$INSTANCE
            goto L92
        L91:
            r2 = r4
        L92:
            if (r6 == 0) goto L96
            r3 = 0
            goto L97
        L96:
            r3 = r7
        L97:
            androidx.compose.runtime.MutableState r14 = okio._UtilKt.rememberUpdatedState(r15, r0)
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$1 r4 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$1
            r9 = r4
            r10 = r3
            r11 = r2
            r12 = r18
            r9.<init>(r10, r11, r12, r13, r14)
            r6 = 1342877611(0x500aafab, float:9.307074E9)
            androidx.compose.runtime.internal.ComposableLambdaImpl r4 = okio.Okio.composableLambda(r0, r6, r4)
            r6 = 6
            kotlin.ResultKt.LazySaveableStateHolderProvider(r4, r0, r6)
        Lb0:
            androidx.compose.runtime.RecomposeScopeImpl r9 = r0.endRestartGroup()
            if (r9 != 0) goto Lb7
            goto Lc7
        Lb7:
            com.github.kr328.clash.app.component.PagerKt$Pager$2 r10 = new com.github.kr328.clash.app.component.PagerKt$Pager$2
            r7 = 1
            r0 = r10
            r1 = r15
            r4 = r18
            r5 = r20
            r6 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.block = r10
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.LazyLayout(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final StateFlowImpl MutableStateFlow(Object obj) {
        if (obj == null) {
            obj = Utf8.NULL;
        }
        return new StateFlowImpl(obj);
    }

    public static final long Offset(float f, float f2) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
        int i = Offset.$r8$clinit;
        return jFloatToIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OutlinedButton(kotlin.jvm.functions.Function0 r32, androidx.compose.ui.Modifier r33, boolean r34, androidx.compose.ui.graphics.Shape r35, androidx.compose.material3.ButtonColors r36, androidx.compose.material3.ButtonElevation r37, androidx.compose.foundation.BorderStroke r38, androidx.compose.foundation.layout.PaddingValuesImpl r39, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r40, kotlin.jvm.functions.Function3 r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
        /*
            Method dump skipped, instruction units count: 677
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.OutlinedButton(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.ui.graphics.Shape, androidx.compose.material3.ButtonColors, androidx.compose.material3.ButtonElevation, androidx.compose.foundation.BorderStroke, androidx.compose.foundation.layout.PaddingValuesImpl, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.github.kr328.clash.app.main.settings.preference.PreferenceKt$Preference$1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Preference(final com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r20, final kotlin.jvm.functions.Function2 r21, final kotlin.jvm.functions.Function2 r22, androidx.compose.ui.Modifier r23, boolean r24, kotlin.jvm.functions.Function2 r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.Preference(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void PressedInteractionSourceDisposableEffect(MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, Map map, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1297229208);
        UnsignedKt.DisposableEffect(mutableInteractionSourceImpl, new Http.AnonymousClass3.AnonymousClass2(mutableState, map, mutableInteractionSourceImpl, 2), composerImpl);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new NavigationRailKt$NavigationRail$1(mutableInteractionSourceImpl, mutableState, map, i, 1);
    }

    public static final void Screen(Modifier modifier, Function3 function3, Composer composer, int i, int i2) {
        int i3;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1806808549);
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
            i3 |= composerImpl.changedInstance(function3) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.Companion.$$INSTANCE;
            }
            ScrollState scrollStateRememberScrollState = _UtilKt.rememberScrollState(composerImpl);
            composerImpl.startReplaceableGroup(231394130);
            if (scrollStateRememberScrollState.getValue() > 0) {
                InsetsControllerKt.acquireDrawingUnderInsets(composerImpl, 0);
            }
            composerImpl.end(false);
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = InsetsKt.LocalLayoutInsets;
            PaddingValuesImpl paddingValuesImplAsPaddingValues = ((LayoutInsets) composerImpl.consume(dynamicProvidableCompositionLocal)).withoutVertical().asPaddingValues(composerImpl);
            Modifier modifierPadding = Sui.padding(_UtilKt.verticalScroll$default(modifier, scrollStateRememberScrollState), ((LayoutInsets) composerImpl.consume(dynamicProvidableCompositionLocal)).withoutHorizontal().asPaddingValues(composerImpl));
            composerImpl.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierPadding);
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
            InsetsKt.UseInsets(LayoutInsets.Zero, Okio.composableLambda(composerImpl, 1964119212, new NavigationRailKt$NavigationRail$1(function3, i3, paddingValuesImplAsPaddingValues)), composerImpl, 54);
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new LayoutKt$SubpageLayout$1$2$1(modifier, function3, i, i2);
    }

    public static final void ScrollPositionUpdater(LazyGridItemProvider lazyGridItemProvider, LazyGridState lazyGridState, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(950944068);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(lazyGridItemProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(lazyGridState) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else if (lazyGridItemProvider.getItemCount() > 0) {
            lazyGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyGridItemProvider);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(lazyGridItemProvider, lazyGridState, i, 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Selector(final com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r23, final java.lang.Object r24, final kotlin.jvm.functions.Function1 r25, final kotlin.jvm.functions.Function2 r26, final kotlin.jvm.functions.Function2 r27, androidx.compose.ui.Modifier r28, boolean r29, final kotlin.jvm.functions.Function3 r30, androidx.compose.runtime.Composer r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.Selector(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, java.lang.Object, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.github.kr328.clash.app.main.settings.preference.SwitchKt$Switch$2, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Switch(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r18, final boolean r19, final kotlin.jvm.functions.Function1 r20, kotlin.jvm.functions.Function2 r21, kotlin.jvm.functions.Function2 r22, androidx.compose.ui.Modifier r23, boolean r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.Switch(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TextButton(kotlin.jvm.functions.Function0 r26, androidx.compose.ui.Modifier r27, boolean r28, androidx.compose.ui.graphics.Shape r29, androidx.compose.material3.ButtonColors r30, androidx.compose.material3.ButtonElevation r31, androidx.compose.foundation.BorderStroke r32, androidx.compose.foundation.layout.PaddingValuesImpl r33, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r34, kotlin.jvm.functions.Function3 r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
        /*
            Method dump skipped, instruction units count: 597
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.TextButton(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.ui.graphics.Shape, androidx.compose.material3.ButtonColors, androidx.compose.material3.ButtonElevation, androidx.compose.foundation.BorderStroke, androidx.compose.foundation.layout.PaddingValuesImpl, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TextField(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r25, java.lang.String r26, kotlin.jvm.functions.Function1 r27, kotlin.jvm.functions.Function2 r28, kotlin.jvm.functions.Function2 r29, androidx.compose.ui.Modifier r30, boolean r31, kotlin.jvm.functions.Function1 r32, androidx.compose.ui.text.input.VisualTransformation r33, kotlin.jvm.functions.Function2 r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.TextField(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void TextFieldSelectionHandle(final boolean z, ResolvedTextDirection resolvedTextDirection, final TextFieldSelectionManager textFieldSelectionManager, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1344558920);
        Boolean boolValueOf = Boolean.valueOf(z);
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(boolValueOf) | composerImpl.changed(textFieldSelectionManager);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1
                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void onCancel() {
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                /* JADX INFO: renamed from: onDown-k-4lQ0M */
                public final void mo85onDownk4lQ0M() {
                    boolean z2 = z;
                    Handle handle = z2 ? Handle.SelectionStart : Handle.SelectionEnd;
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.draggingHandle$delegate.setValue(handle);
                    textFieldSelectionManager2.currentDragPosition$delegate.setValue(new Offset(SelectionHandlesKt.m92getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager2.m96getHandlePositiontuRUvjQ$foundation_release(z2))));
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                /* JADX INFO: renamed from: onDrag-k-4lQ0M */
                public final void mo86onDragk4lQ0M(long j) {
                    TextLayoutResultProxy layoutResult;
                    TextLayoutResult textLayoutResult;
                    int iOriginalToTransformed;
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.dragTotalDistance = Offset.m206plusMKHz9U(textFieldSelectionManager2.dragTotalDistance, j);
                    TextFieldState textFieldState = textFieldSelectionManager2.state;
                    if (textFieldState != null && (layoutResult = textFieldState.getLayoutResult()) != null && (textLayoutResult = layoutResult.value) != null) {
                        boolean z2 = z;
                        Offset offset = new Offset(Offset.m206plusMKHz9U(textFieldSelectionManager2.dragBeginPosition, textFieldSelectionManager2.dragTotalDistance));
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldSelectionManager2.currentDragPosition$delegate;
                        parcelableSnapshotMutableState.setValue(offset);
                        if (z2) {
                            iOriginalToTransformed = textLayoutResult.m423getOffsetForPositionk4lQ0M(((Offset) parcelableSnapshotMutableState.getValue()).packedValue);
                        } else {
                            OffsetMapping offsetMapping = textFieldSelectionManager2.offsetMapping;
                            long j2 = textFieldSelectionManager2.getValue$foundation_release().selection;
                            int i2 = TextRange.$r8$clinit;
                            iOriginalToTransformed = offsetMapping.originalToTransformed((int) (j2 >> 32));
                        }
                        TextFieldSelectionManager.access$updateSelection(textFieldSelectionManager2, textFieldSelectionManager2.getValue$foundation_release(), iOriginalToTransformed, z2 ? textFieldSelectionManager2.offsetMapping.originalToTransformed(TextRange.m427getEndimpl(textFieldSelectionManager2.getValue$foundation_release().selection)) : textLayoutResult.m423getOffsetForPositionk4lQ0M(((Offset) parcelableSnapshotMutableState.getValue()).packedValue), z2, Alignment.Companion.Character);
                    }
                    TextFieldState textFieldState2 = textFieldSelectionManager2.state;
                    if (textFieldState2 == null) {
                        return;
                    }
                    textFieldState2.showFloatingToolbar = false;
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                /* JADX INFO: renamed from: onStart-k-4lQ0M */
                public final void mo87onStartk4lQ0M(long j) {
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    boolean z2 = z;
                    long jM92getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m92getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager2.m96getHandlePositiontuRUvjQ$foundation_release(z2));
                    textFieldSelectionManager2.dragBeginPosition = jM92getAdjustedCoordinatesk4lQ0M;
                    textFieldSelectionManager2.currentDragPosition$delegate.setValue(new Offset(jM92getAdjustedCoordinatesk4lQ0M));
                    textFieldSelectionManager2.dragTotalDistance = Offset.Zero;
                    textFieldSelectionManager2.draggingHandle$delegate.setValue(z2 ? Handle.SelectionStart : Handle.SelectionEnd);
                    TextFieldState textFieldState = textFieldSelectionManager2.state;
                    if (textFieldState == null) {
                        return;
                    }
                    textFieldState.showFloatingToolbar = false;
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void onStop() {
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.draggingHandle$delegate.setValue(null);
                    textFieldSelectionManager2.currentDragPosition$delegate.setValue(null);
                    TextFieldState textFieldState = textFieldSelectionManager2.state;
                    if (textFieldState != null) {
                        textFieldState.showFloatingToolbar = true;
                    }
                    TextToolbar textToolbar = textFieldSelectionManager2.textToolbar;
                    if ((textToolbar != null ? ((AndroidTextToolbar) textToolbar).status : 0) == 2) {
                        textFieldSelectionManager2.showSelectionToolbar$foundation_release();
                    }
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void onUp() {
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.draggingHandle$delegate.setValue(null);
                    textFieldSelectionManager2.currentDragPosition$delegate.setValue(null);
                }
            };
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        TextDragObserver textDragObserver = (TextDragObserver) objNextSlot;
        int i2 = i << 3;
        ResultKt.m551SelectionHandle8fL75g(textFieldSelectionManager.m96getHandlePositiontuRUvjQ$foundation_release(z), z, resolvedTextDirection, TextRange.m431getReversedimpl(textFieldSelectionManager.getValue$foundation_release().selection), SuspendingPointerInputFilterKt.pointerInput(Modifier.Companion.$$INSTANCE, textDragObserver, new TextFieldSelectionManagerKt$TextFieldSelectionHandle$1(textDragObserver, null)), null, composerImpl, (i2 & 112) | 196608 | (i2 & 896));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CategoriesKt$CategoryLaunching$2(z, resolvedTextDirection, textFieldSelectionManager, i);
    }

    public static final void UniqueList(final ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, final List list, final Function1 function1, final Function2 function2, final Function2 function22, Modifier modifier, boolean z, final Function3 function3, final Function3 function32, Composer composer, final int i, final int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-807847871);
        Modifier modifier2 = (i2 & 16) != 0 ? Modifier.Companion.$$INSTANCE : modifier;
        boolean z2 = (i2 & 32) != 0 ? true : z;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objNextSlot == artificialStackFrames) {
            objNextSlot = _UtilKt.mutableStateOf$default(Boolean.FALSE);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot;
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(mutableState);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 28, composerImpl);
        }
        composerImpl.end(false);
        int i3 = i >> 3;
        Clickable(screenKt$Screen$1$1$scope$1, (Function0) objNextSlot2, function2, function22, modifier2, z2, composerImpl, (i & 14) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
        if (((Boolean) mutableState.getValue()).booleanValue()) {
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged2 = composerImpl.changed(mutableState);
            Object objNextSlot3 = composerImpl.nextSlot();
            if (zChanged2 || objNextSlot3 == artificialStackFrames) {
                objNextSlot3 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 29, composerImpl);
            }
            composerImpl.end(false);
            ResultKt.LargeDialog((Function0) objNextSlot3, Okio.composableLambda(composerImpl, -1729885233, new BasicKt$BasicPage$4(list, function2, i, function1, mutableState, function32, function3)), composerImpl, 48);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        final Modifier modifier3 = modifier2;
        final boolean z3 = z2;
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                ActualKt.UniqueList(screenKt$Screen$1$1$scope$1, list, function1, function2, function22, modifier3, z3, function3, function32, (Composer) obj, _UtilKt.updateChangedFlags(i | 1), i2);
                return Unit.INSTANCE;
            }
        };
    }

    public static final float access$multiplyColumn(int i, float f, float f2, float f3, float[] fArr) {
        return (f3 * fArr[i + 6]) + (f2 * fArr[i + 3]) + (f * fArr[i]);
    }

    /* JADX INFO: renamed from: access$preTransform-JiSxe2E, reason: not valid java name */
    public static final void m166access$preTransformJiSxe2E(float[] fArr, float[] fArr2) {
        float fM170dotp89u6pk = m170dotp89u6pk(fArr2, 0, fArr, 0);
        float fM170dotp89u6pk2 = m170dotp89u6pk(fArr2, 0, fArr, 1);
        float fM170dotp89u6pk3 = m170dotp89u6pk(fArr2, 0, fArr, 2);
        float fM170dotp89u6pk4 = m170dotp89u6pk(fArr2, 0, fArr, 3);
        float fM170dotp89u6pk5 = m170dotp89u6pk(fArr2, 1, fArr, 0);
        float fM170dotp89u6pk6 = m170dotp89u6pk(fArr2, 1, fArr, 1);
        float fM170dotp89u6pk7 = m170dotp89u6pk(fArr2, 1, fArr, 2);
        float fM170dotp89u6pk8 = m170dotp89u6pk(fArr2, 1, fArr, 3);
        float fM170dotp89u6pk9 = m170dotp89u6pk(fArr2, 2, fArr, 0);
        float fM170dotp89u6pk10 = m170dotp89u6pk(fArr2, 2, fArr, 1);
        float fM170dotp89u6pk11 = m170dotp89u6pk(fArr2, 2, fArr, 2);
        float fM170dotp89u6pk12 = m170dotp89u6pk(fArr2, 2, fArr, 3);
        float fM170dotp89u6pk13 = m170dotp89u6pk(fArr2, 3, fArr, 0);
        float fM170dotp89u6pk14 = m170dotp89u6pk(fArr2, 3, fArr, 1);
        float fM170dotp89u6pk15 = m170dotp89u6pk(fArr2, 3, fArr, 2);
        float fM170dotp89u6pk16 = m170dotp89u6pk(fArr2, 3, fArr, 3);
        fArr[0] = fM170dotp89u6pk;
        fArr[1] = fM170dotp89u6pk2;
        fArr[2] = fM170dotp89u6pk3;
        fArr[3] = fM170dotp89u6pk4;
        fArr[4] = fM170dotp89u6pk5;
        fArr[5] = fM170dotp89u6pk6;
        fArr[6] = fM170dotp89u6pk7;
        fArr[7] = fM170dotp89u6pk8;
        fArr[8] = fM170dotp89u6pk9;
        fArr[9] = fM170dotp89u6pk10;
        fArr[10] = fM170dotp89u6pk11;
        fArr[11] = fM170dotp89u6pk12;
        fArr[12] = fM170dotp89u6pk13;
        fArr[13] = fM170dotp89u6pk14;
        fArr[14] = fM170dotp89u6pk15;
        fArr[15] = fM170dotp89u6pk16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if ((!r8) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        r8 = androidx.compose.ui.input.pointer.PointerEventPass.Final;
        r0.L$0 = r7;
        r0.label = 1;
        r8 = r7.awaitPointerEvent(r8, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r8 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        if (r8 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:26:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object awaitAllPointersUp(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r0 = (androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r0 = new androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r7 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter r8 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.this
            androidx.compose.ui.input.pointer.PointerEvent r8 = r8.currentEvent
            java.util.List r8 = r8.changes
            int r2 = r8.size()
            r5 = r3
        L40:
            if (r5 >= r2) goto L51
            java.lang.Object r6 = r8.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r6 = r6.pressed
            if (r6 == 0) goto L4e
            r8 = r4
            goto L52
        L4e:
            int r5 = r5 + 1
            goto L40
        L51:
            r8 = r3
        L52:
            r8 = r8 ^ r4
            if (r8 != 0) goto L7f
        L55:
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r7.awaitPointerEvent(r8, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.ui.input.pointer.PointerEvent) r8
            java.util.List r8 = r8.changes
            int r2 = r8.size()
            r5 = r3
        L6b:
            if (r5 >= r2) goto L7c
            java.lang.Object r6 = r8.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r6 = r6.pressed
            if (r6 == 0) goto L79
            r8 = r4
            goto L7d
        L79:
            int r5 = r5 + 1
            goto L6b
        L7c:
            r8 = r3
        L7d:
            if (r8 != 0) goto L55
        L7f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.awaitAllPointersUp(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object awaitEachGesture(PointerInputScope pointerInputScope, Function2 function2, Continuation continuation) {
        Object objAwaitPointerEventScope = ((SuspendingPointerInputFilter) pointerInputScope).awaitPointerEventScope(new ForEachGestureKt$awaitEachGesture$2(continuation.getContext(), function2, null), continuation);
        return objAwaitPointerEventScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitPointerEventScope : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: border-xT4_qwU, reason: not valid java name */
    public static final Modifier m167borderxT4_qwU(Modifier modifier, float f, long j, Shape shape) {
        return _UtilKt.composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new BorderKt$border$2(f, shape, new SolidColor(j)));
    }

    public static final Set cachedSerialNames(SerialDescriptor serialDescriptor) {
        if (serialDescriptor instanceof CachedNames) {
            return ((CachedNames) serialDescriptor).getSerialNames();
        }
        HashSet hashSet = new HashSet(serialDescriptor.getElementsCount());
        int elementsCount = serialDescriptor.getElementsCount();
        for (int i = 0; i < elementsCount; i++) {
            hashSet.add(serialDescriptor.getElementName(i));
        }
        return hashSet;
    }

    public static int checkSelfPermission(Context context, String str) {
        if (str != null) {
            return (BuildCompat.isAtLeastT() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : NotificationManagerCompat.Api24Impl.areNotificationsEnabled(new NotificationManagerCompat(context).mNotificationManager) ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    /* JADX INFO: renamed from: clickable-O2vRcR0$default, reason: not valid java name */
    public static Modifier m168clickableO2vRcR0$default(Modifier modifier, MutableInteractionSourceImpl mutableInteractionSourceImpl, PlatformRipple platformRipple, boolean z, Role role, Function0 function0) {
        boolean z2 = InspectableValueKt.isDebugInspectorInfoEnabled;
        return _UtilKt.composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new ClickableKt$clickable$4(function0, z, mutableInteractionSourceImpl, platformRipple, null, role));
    }

    /* JADX INFO: renamed from: clickable-XHw0xAI$default, reason: not valid java name */
    public static Modifier m169clickableXHw0xAI$default(Modifier modifier, final boolean z, final Role role, final Function0 function0, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        final String str = null;
        if ((i & 4) != 0) {
            role = null;
        }
        return _UtilKt.composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new Function3() { // from class: androidx.compose.foundation.ClickableKt$clickable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj2);
                composerImpl.startReplaceableGroup(-756081143);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Indication indication = (Indication) composerImpl.consume(IndicationKt.LocalIndication);
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot = composerImpl.nextSlot();
                if (objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = new MutableInteractionSourceImpl();
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                boolean z2 = z;
                String str2 = str;
                Role role2 = role;
                Function0 function02 = function0;
                Modifier modifierComposed = _UtilKt.composed(companion, SaversKt$ColorSaver$2.INSTANCE$3, new ClickableKt$clickable$4(function02, z2, (MutableInteractionSourceImpl) objNextSlot, indication, str2, role2));
                composerImpl.end(false);
                return modifierComposed;
            }
        });
    }

    public static String closeCodeExceptionMessage(int i) {
        if (i < 1000 || i >= 5000) {
            return UnsignedKt.stringPlus(Integer.valueOf(i), "Code must be in range [1000,5000): ");
        }
        if (!(1004 <= i && i < 1007)) {
            if (!(1015 <= i && i < 3000)) {
                return null;
            }
        }
        return _BOUNDARY$$ExternalSyntheticOutline0.m("Code ", i, " is reserved and may not be used.");
    }

    public static final SerialDescriptor[] compactArray(List list) {
        SerialDescriptor[] serialDescriptorArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? EMPTY_DESCRIPTOR_ARRAY : serialDescriptorArr;
    }

    public static final Object detectDragGesturesAfterLongPressWithObserver(PointerInputScope pointerInputScope, TextDragObserver textDragObserver, Continuation continuation) {
        int i = 1;
        LongPressTextDragObserverKt$detectDragGesturesWithObserver$2 longPressTextDragObserverKt$detectDragGesturesWithObserver$2 = new LongPressTextDragObserverKt$detectDragGesturesWithObserver$2(textDragObserver, i);
        LongPressTextDragObserverKt$detectDragGesturesWithObserver$3 longPressTextDragObserverKt$detectDragGesturesWithObserver$3 = new LongPressTextDragObserverKt$detectDragGesturesWithObserver$3(textDragObserver, i);
        LongPressTextDragObserverKt$detectDragGesturesWithObserver$3 longPressTextDragObserverKt$detectDragGesturesWithObserver$32 = new LongPressTextDragObserverKt$detectDragGesturesWithObserver$3(textDragObserver, 2);
        LongPressTextDragObserverKt$detectDragGesturesWithObserver$5 longPressTextDragObserverKt$detectDragGesturesWithObserver$5 = new LongPressTextDragObserverKt$detectDragGesturesWithObserver$5(textDragObserver, i);
        DragGestureDetectorKt$VerticalPointerDirectionConfig$1 dragGestureDetectorKt$VerticalPointerDirectionConfig$1 = DragGestureDetectorKt.HorizontalPointerDirectionConfig;
        Object objAwaitEachGesture = awaitEachGesture(pointerInputScope, new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(null, longPressTextDragObserverKt$detectDragGesturesWithObserver$3, longPressTextDragObserverKt$detectDragGesturesWithObserver$32, longPressTextDragObserverKt$detectDragGesturesWithObserver$2, longPressTextDragObserverKt$detectDragGesturesWithObserver$5), continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objAwaitEachGesture != coroutineSingletons) {
            objAwaitEachGesture = unit;
        }
        return objAwaitEachGesture == coroutineSingletons ? objAwaitEachGesture : unit;
    }

    /* JADX INFO: renamed from: dot-p89u6pk, reason: not valid java name */
    public static final float m170dotp89u6pk(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3 + 0] * fArr2[0 + i2]);
    }

    public static final long ensureAtLeastOneChar(String str, int i, int i2, boolean z, boolean z2) {
        if (i2 == 0) {
            return UnsignedKt.TextRange(i, i);
        }
        if (i == 0) {
            int iFindFollowingBreak = _UtilKt.findFollowingBreak(str, 0);
            return z ? UnsignedKt.TextRange(iFindFollowingBreak, 0) : UnsignedKt.TextRange(0, iFindFollowingBreak);
        }
        if (i == i2) {
            int iFindPrecedingBreak = _UtilKt.findPrecedingBreak(str, i2);
            return z ? UnsignedKt.TextRange(iFindPrecedingBreak, i2) : UnsignedKt.TextRange(i2, iFindPrecedingBreak);
        }
        if (z) {
            return UnsignedKt.TextRange(!z2 ? _UtilKt.findPrecedingBreak(str, i) : _UtilKt.findFollowingBreak(str, i), i);
        }
        return UnsignedKt.TextRange(i, !z2 ? _UtilKt.findFollowingBreak(str, i) : _UtilKt.findPrecedingBreak(str, i));
    }

    public static final PoolingContainerListenerHolder getPoolingContainerListenerHolder(View view) {
        PoolingContainerListenerHolder poolingContainerListenerHolder = (PoolingContainerListenerHolder) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (poolingContainerListenerHolder != null) {
            return poolingContainerListenerHolder;
        }
        PoolingContainerListenerHolder poolingContainerListenerHolder2 = new PoolingContainerListenerHolder();
        view.setTag(R.id.pooling_container_listener_holder_tag, poolingContainerListenerHolder2);
        return poolingContainerListenerHolder2;
    }

    public static final boolean isSelectionHandleInVisibleBound(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        LayoutCoordinates layoutCoordinates;
        TextFieldState textFieldState = textFieldSelectionManager.state;
        if (textFieldState == null || (layoutCoordinates = textFieldState.layoutCoordinates) == null) {
            return false;
        }
        Rect rectBoundsInWindow = LayoutKt.boundsInWindow(layoutCoordinates);
        long jMo339windowToLocalMKHz9U = layoutCoordinates.mo339windowToLocalMKHz9U(Offset(rectBoundsInWindow.left, rectBoundsInWindow.top));
        long jMo339windowToLocalMKHz9U2 = layoutCoordinates.mo339windowToLocalMKHz9U(Offset(rectBoundsInWindow.right, rectBoundsInWindow.bottom));
        float fM203getXimpl = Offset.m203getXimpl(jMo339windowToLocalMKHz9U);
        float fM204getYimpl = Offset.m204getYimpl(jMo339windowToLocalMKHz9U);
        float fM203getXimpl2 = Offset.m203getXimpl(jMo339windowToLocalMKHz9U2);
        float fM204getYimpl2 = Offset.m204getYimpl(jMo339windowToLocalMKHz9U2);
        long jM96getHandlePositiontuRUvjQ$foundation_release = textFieldSelectionManager.m96getHandlePositiontuRUvjQ$foundation_release(z);
        float fM203getXimpl3 = Offset.m203getXimpl(jM96getHandlePositiontuRUvjQ$foundation_release);
        if (!(fM203getXimpl <= fM203getXimpl3 && fM203getXimpl3 <= fM203getXimpl2)) {
            return false;
        }
        float fM204getYimpl3 = Offset.m204getYimpl(jM96getHandlePositiontuRUvjQ$foundation_release);
        return (fM204getYimpl > fM204getYimpl3 ? 1 : (fM204getYimpl == fM204getYimpl3 ? 0 : -1)) <= 0 && (fM204getYimpl3 > fM204getYimpl2 ? 1 : (fM204getYimpl3 == fM204getYimpl2 ? 0 : -1)) <= 0;
    }

    /* JADX INFO: renamed from: isSpecified-k-4lQ0M, reason: not valid java name */
    public static final boolean m171isSpecifiedk4lQ0M(long j) {
        int i = Offset.$r8$clinit;
        return j != Offset.Unspecified;
    }

    public static final KClass kclass(KType kType) {
        KClassifier classifier = kType.getClassifier();
        if (classifier instanceof KClass) {
            return (KClass) classifier;
        }
        throw new IllegalStateException(("Only KClass supported as classifier, got " + classifier).toString());
    }

    public static final Modifier lazyLayoutSemantics(Modifier modifier, LazyLayoutItemProvider lazyLayoutItemProvider, LazyLayoutSemanticState lazyLayoutSemanticState, Orientation orientation, boolean z, boolean z2, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(290103779);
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
        int i = 3;
        Object[] objArr = {lazyLayoutItemProvider, lazyLayoutSemanticState, orientation, Boolean.valueOf(z)};
        composerImpl.startReplaceableGroup(-568225417);
        boolean zChanged = false;
        for (int i2 = 0; i2 < 4; i2++) {
            zChanged |= composerImpl.changed(objArr[i2]);
        }
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged || objNextSlot2 == artificialStackFrames) {
            boolean z3 = orientation == Orientation.Vertical;
            objNextSlot2 = ResultKt.semantics(Modifier.Companion.$$INSTANCE, false, new LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1(new MagnifierKt$magnifier$4.AnonymousClass3(16, lazyLayoutItemProvider), z3, new ScrollAxisRange(new LayoutNode$_foldedChildren$1(6, lazyLayoutSemanticState), new NodeCoordinator.AnonymousClass1(lazyLayoutSemanticState, i, lazyLayoutItemProvider), z2), z ? new ScrollKt$scroll$2$semantics$1.AnonymousClass1(z3, coroutineScope, lazyLayoutSemanticState) : null, z ? new Http.AnonymousClass3.AnonymousClass2(lazyLayoutItemProvider, coroutineScope, lazyLayoutSemanticState, 5) : null, lazyLayoutSemanticState.collectionInfo()));
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        Modifier modifierThen = modifier.then((Modifier) objNextSlot2);
        composerImpl.end(false);
        return modifierThen;
    }

    public static final SaverKt$Saver$1 listSaver(final ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1, Function1 function1) {
        Function2 function2 = new Function2() { // from class: androidx.compose.runtime.saveable.ListSaverKt$listSaver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                List list = (List) scrollState$Companion$Saver$1.invoke(rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1, obj2);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (obj3 != null && !rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1.$registry.canBeSaved(obj3)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                if (!list.isEmpty()) {
                    return new ArrayList(list);
                }
                return null;
            }
        };
        Utf8.beforeCheckcastToFunctionOfArity(1, function1);
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.AutoSaver;
        return new SaverKt$Saver$1(function2, function1);
    }

    public static void noteProfileWrittenFor(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static final Object rememberSaveable(Object[] objArr, SaverKt$Saver$1 saverKt$Saver$1, Function0 function0, Composer composer, int i) {
        Object objConsumeRestored;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(441892779);
        if ((i & 2) != 0) {
            saverKt$Saver$1 = SaverKt.AutoSaver;
        }
        composerImpl.startReplaceableGroup(1059366469);
        int i2 = composerImpl.compoundKeyHash;
        UnsignedKt.checkRadix(36);
        String string = Integer.toString(i2, 36);
        composerImpl.end(false);
        SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) composerImpl.consume(SaveableStateRegistryKt.LocalSaveableStateRegistry);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        composerImpl.startReplaceableGroup(-568225417);
        boolean zChanged = false;
        for (Object obj : objArrCopyOf) {
            zChanged |= composerImpl.changed(obj);
        }
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (zChanged || objNextSlot == artificialStackFrames) {
            objNextSlot = (saveableStateRegistry == null || (objConsumeRestored = saveableStateRegistry.consumeRestored(string)) == null) ? null : saverKt$Saver$1.restore(objConsumeRestored);
            if (objNextSlot == null) {
                objNextSlot = function0.invoke();
            }
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        if (saveableStateRegistry != null) {
            InfiniteTransition$run$1.AnonymousClass1 anonymousClass1 = new InfiniteTransition$run$1.AnonymousClass1(saveableStateRegistry, string, _UtilKt.rememberUpdatedState(saverKt$Saver$1, composerImpl), _UtilKt.rememberUpdatedState(objNextSlot, composerImpl), 4);
            composerImpl.startReplaceableGroup(1429097729);
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged2 = composerImpl.changed(saveableStateRegistry) | composerImpl.changed(string);
            Object objNextSlot2 = composerImpl.nextSlot();
            if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                composerImpl.updateValue(new DisposableEffectImpl(anonymousClass1));
            }
            composerImpl.end(false);
            composerImpl.end(false);
        }
        composerImpl.end(false);
        return objNextSlot;
    }

    public static final void restoreThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj == NO_THREAD_ELEMENTS) {
            return;
        }
        if (!(obj instanceof ThreadState)) {
            _BOUNDARY$$ExternalSyntheticOutline0.m(coroutineContext.fold(null, CoroutineContext.AnonymousClass1.INSTANCE$15));
            throw null;
        }
        ThreadState threadState = (ThreadState) obj;
        ThreadContextElement[] threadContextElementArr = threadState.elements;
        int length = threadContextElementArr.length - 1;
        if (length < 0) {
            return;
        }
        ThreadContextElement threadContextElement = threadContextElementArr[length];
        Object obj2 = threadState.values[length];
        throw null;
    }

    /* JADX INFO: renamed from: save_profile-impl, reason: not valid java name */
    public static final String m172save_profileimpl(I18nImpl i18nImpl, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 1738779766, 1157296644, i18nImpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = i18nImpl.RES.getString(R.string.i18n_profiles_edit_profile_status_save_profile);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        String str = (String) objNextSlot;
        composerImpl.end(false);
        return str;
    }

    /* JADX INFO: renamed from: selectable-O2vRcR0, reason: not valid java name */
    public static final Modifier m173selectableO2vRcR0(Modifier modifier, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, PlatformRipple platformRipple, boolean z2, Role role, Function0 function0) {
        return InspectableValueKt.inspectableWrapper(modifier, ResultKt.semantics(m168clickableO2vRcR0$default(Modifier.Companion.$$INSTANCE, mutableInteractionSourceImpl, platformRipple, z2, role, function0), false, new ShizukuService$Companion$withBound$3(1, z)));
    }

    /* JADX INFO: renamed from: shrink-Kibmq7A, reason: not valid java name */
    public static final long m174shrinkKibmq7A(float f, long j) {
        return _UtilKt.CornerRadius(Math.max(0.0f, CornerRadius.m198getXimpl(j) - f), Math.max(0.0f, CornerRadius.m199getYimpl(j) - f));
    }

    public static final Object threadContextElements(CoroutineContext coroutineContext) {
        return coroutineContext.fold(0, CoroutineContext.AnonymousClass1.INSTANCE$14);
    }

    public static void toggleMask(Buffer.UnsafeCursor unsafeCursor, byte[] bArr) {
        long j;
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = unsafeCursor.data;
            int i2 = unsafeCursor.start;
            int i3 = unsafeCursor.end;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            j = unsafeCursor.offset;
            if (!(j != unsafeCursor.buffer.size)) {
                throw new IllegalStateException("no more bytes".toString());
            }
        } while (unsafeCursor.seek(j == -1 ? 0L : j + ((long) (unsafeCursor.end - unsafeCursor.start))) != -1);
    }

    public static final Object updateThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = threadContextElements(coroutineContext);
        }
        if (obj == 0) {
            return NO_THREAD_ELEMENTS;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new ThreadState(coroutineContext, ((Number) obj).intValue()), CoroutineContext.AnonymousClass1.INSTANCE$16);
        }
        _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
        throw null;
    }

    public static final void valueToString_impl$lambda$0$appendPlus(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0167  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void writeProfile(android.content.Context r19, androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda1 r20, androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ActualKt.writeProfile(android.content.Context, androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda1, androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback, boolean):void");
    }
}
