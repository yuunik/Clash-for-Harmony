package androidx.compose.ui.platform;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillValue;
import androidx.activity.ComponentActivity;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ReferentialEqualityPolicy;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot$Companion$registerApplyObserver$2;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt$materialize$result$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.autofill.AndroidAutofill;
import androidx.compose.ui.autofill.Autofill;
import androidx.compose.ui.autofill.AutofillApi23Helper;
import androidx.compose.ui.autofill.AutofillApi26Helper;
import androidx.compose.ui.autofill.AutofillCallback;
import androidx.compose.ui.autofill.AutofillTree;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusModifierKt;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.Api26Bitmap$$ExternalSyntheticApiModelOutline0;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.InputModeManagerImpl;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyInputInputModifierNodeImpl;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.OnKeyEventElement;
import androidx.compose.ui.input.pointer.MotionEventAdapter;
import androidx.compose.ui.input.pointer.PointerIconService;
import androidx.compose.ui.input.pointer.PointerInputEvent;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.ui.input.pointer.PositionCalculator;
import androidx.compose.ui.input.rotary.OnRotaryScrollEventElement;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryInputModifierNodeImpl;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.layout.RootMeasurePolicy;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.MeasureAndLayoutDelegate;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.node.RootForTest;
import androidx.compose.ui.node.TreeSet;
import androidx.compose.ui.semantics.SemanticsModifierCore;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.text.font.Font$ResourceLoader;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.AndroidTextInputServicePlugin;
import androidx.compose.ui.text.input.PlatformTextInputAdapter;
import androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl;
import androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl.AdapterWithRefCount;
import androidx.compose.ui.text.input.TextInputForTests;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.emoji2.text.EmojiProcessor;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.internal.JsonPath;
import okhttp3.ConnectionPool;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements Owner, RootForTest, PositionCalculator, DefaultLifecycleObserver {
    public static Method getBooleanMethod;
    public static Class systemPropertiesClass;
    public AndroidViewsHandler _androidViewsHandler;
    public final AndroidAutofill _autofill;
    public final InputModeManagerImpl _inputModeManager;
    public final WindowInfoImpl _windowInfo;
    public final AndroidComposeViewAccessibilityDelegateCompat accessibilityDelegate;
    public final AndroidAccessibilityManager accessibilityManager;
    public final AutofillTree autofillTree;
    public final ConnectionPool canvasHolder;
    public final AndroidClipboardManager clipboardManager;
    public Function1 configurationChangeObserver;
    public int currentFontWeightAdjustment;
    public DensityImpl density;
    public final ArrayList dirtyLayers;
    public final MutableVector endApplyChangesListeners;
    public final FocusOwnerImpl focusOwner;
    public final ParcelableSnapshotMutableState fontFamilyResolver$delegate;
    public final Alignment.Companion fontLoader;
    public boolean forceUseMatrixCache;
    public final AndroidComposeView$$ExternalSyntheticLambda1 globalLayoutListener;
    public long globalPosition;
    public final PlatformHapticFeedback hapticFeedBack;
    public boolean hoverExitReceived;
    public boolean isDrawingContent;
    public boolean isRenderNodeCompatible;
    public boolean keyboardModifiersRequireUpdate;
    public long lastDownPointerPosition;
    public long lastMatrixRecalculationAnimationTime;
    public final WeakCache layerCache;
    public final ParcelableSnapshotMutableState layoutDirection$delegate;
    public final CalculateMatrixToWindow matrixToWindow;
    public final MeasureAndLayoutDelegate measureAndLayoutDelegate;
    public final ModifierLocalManager modifierLocalManager;
    public final MotionEventAdapter motionEventAdapter;
    public boolean observationClearRequested;
    public Constraints onMeasureConstraints;
    public Function1 onViewTreeOwnersAvailable;
    public final PlatformTextInputPluginRegistryImpl platformTextInputPluginRegistry;
    public final AndroidComposeView$pointerIconService$1 pointerIconService;
    public final EmojiProcessor pointerInputEventProcessor;
    public ArrayList postponedDirtyLayers;
    public MotionEvent previousMotionEvent;
    public long relayoutTime;
    public final LayoutNode$_foldedChildren$1 resendMotionEventOnLayout;
    public final ComponentActivity.AnonymousClass1 resendMotionEventRunnable;
    public final LayoutNode root;
    public final AndroidComposeView rootForTest;
    public final AndroidComposeView$$ExternalSyntheticLambda2 scrollChangedListener;
    public final SemanticsOwner semanticsOwner;
    public final ComponentActivity$$ExternalSyntheticLambda0 sendHoverExitEvent;
    public final LayoutNodeDrawScope sharedDrawScope;
    public boolean showLayoutBounds;
    public final OwnerSnapshotObserver snapshotObserver;
    public final boolean superclassInitComplete;
    public final TextInputService textInputService;
    public final AndroidTextToolbar textToolbar;
    public final int[] tmpPositionArray;
    public final AndroidComposeView$$ExternalSyntheticLambda3 touchModeChangeListener;
    public final AndroidViewConfiguration viewConfiguration;
    public DrawChildContainer viewLayersContainer;
    public final float[] viewToWindowMatrix;
    public final ParcelableSnapshotMutableState viewTreeOwners$delegate;
    public boolean wasMeasuredWithMultipleConstraints;
    public long windowPosition;
    public final float[] windowToViewMatrix;

    public final class ViewTreeOwners {
        public final LifecycleOwner lifecycleOwner;
        public final SavedStateRegistryOwner savedStateRegistryOwner;

        public ViewTreeOwners(LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner) {
            this.lifecycleOwner = lifecycleOwner;
            this.savedStateRegistryOwner = savedStateRegistryOwner;
        }
    }

    static {
        new Alignment.Companion();
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.ui.platform.AndroidComposeView$focusOwner$1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.platform.AndroidComposeView$focusOwner$1] */
    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda1] */
    /* JADX WARN: Type inference failed for: r6v17, types: [androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda2] */
    /* JADX WARN: Type inference failed for: r6v18, types: [androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda3] */
    public AndroidComposeView(Context context) {
        super(context);
        this.lastDownPointerPosition = Offset.Unspecified;
        this.superclassInitComplete = true;
        this.sharedDrawScope = new LayoutNodeDrawScope();
        this.density = ResultKt.Density(context);
        final int i = 0;
        SemanticsModifierCore semanticsModifierCore = new SemanticsModifierCore(false, false, AndroidComposeView$semanticsModifier$1.INSTANCE, SaversKt$ColorSaver$2.INSTANCE$3);
        this.focusOwner = new FocusOwnerImpl(new Function1(this) { // from class: androidx.compose.ui.platform.AndroidComposeView$focusOwner$1
            public final /* synthetic */ AndroidComposeView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FocusDirection focusDirection;
                Unit unit = Unit.INSTANCE;
                int i2 = i;
                AndroidComposeView androidComposeView = this.this$0;
                switch (i2) {
                    case 0:
                        invoke((Function0) obj);
                        return unit;
                    case 1:
                        int i3 = ((InputMode) obj).value;
                        if (i3 == 1) {
                            zRequestFocusFromTouch = androidComposeView.isInTouchMode();
                        } else {
                            if (!(i3 == 2)) {
                                zRequestFocusFromTouch = false;
                            } else if (androidComposeView.isInTouchMode()) {
                                zRequestFocusFromTouch = androidComposeView.requestFocusFromTouch();
                            }
                        }
                        return Boolean.valueOf(zRequestFocusFromTouch);
                    case 2:
                        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
                        androidComposeView.getClass();
                        long jM613getKeyZmokQxo = Okio.m613getKeyZmokQxo(keyEvent);
                        if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Tab)) {
                            focusDirection = new FocusDirection(keyEvent.isShiftPressed() ? 2 : 1);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionRight)) {
                            focusDirection = new FocusDirection(4);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionLeft)) {
                            focusDirection = new FocusDirection(3);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionUp)) {
                            focusDirection = new FocusDirection(5);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionDown)) {
                            focusDirection = new FocusDirection(6);
                        } else {
                            if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionCenter) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Enter) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.NumPadEnter)) {
                                focusDirection = new FocusDirection(7);
                            } else {
                                focusDirection = Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Back) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Escape) ? new FocusDirection(8) : null;
                            }
                        }
                        if (focusDirection != null) {
                            if (Okio.m614getTypeZmokQxo(keyEvent) == 2) {
                                return Boolean.valueOf(((FocusOwnerImpl) androidComposeView.getFocusOwner()).m195moveFocus3ESFkO8(focusDirection.value));
                            }
                        }
                        return Boolean.FALSE;
                    default:
                        invoke((Function0) obj);
                        return unit;
                }
            }

            public final void invoke(Function0 function0) {
                int i2 = i;
                AndroidComposeView androidComposeView = this.this$0;
                switch (i2) {
                    case 0:
                        MutableVector mutableVector = androidComposeView.endApplyChangesListeners;
                        if (!mutableVector.contains(function0)) {
                            mutableVector.add(function0);
                        }
                        break;
                    default:
                        Handler handler = androidComposeView.getHandler();
                        if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                            Handler handler2 = androidComposeView.getHandler();
                            if (handler2 != null) {
                                handler2.post(new ComponentActivity$$ExternalSyntheticLambda0(5, function0));
                            }
                        } else {
                            function0.invoke();
                        }
                        break;
                }
            }
        });
        this._windowInfo = new WindowInfoImpl();
        OnKeyEventElement onKeyEventElement = new OnKeyEventElement(new Function1(this) { // from class: androidx.compose.ui.platform.AndroidComposeView$focusOwner$1
            public final /* synthetic */ AndroidComposeView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FocusDirection focusDirection;
                Unit unit = Unit.INSTANCE;
                int i2 = i;
                AndroidComposeView androidComposeView = this.this$0;
                switch (i2) {
                    case 0:
                        invoke((Function0) obj);
                        return unit;
                    case 1:
                        int i3 = ((InputMode) obj).value;
                        if (i3 == 1) {
                            zRequestFocusFromTouch = androidComposeView.isInTouchMode();
                        } else {
                            if (!(i3 == 2)) {
                                zRequestFocusFromTouch = false;
                            } else if (androidComposeView.isInTouchMode()) {
                                zRequestFocusFromTouch = androidComposeView.requestFocusFromTouch();
                            }
                        }
                        return Boolean.valueOf(zRequestFocusFromTouch);
                    case 2:
                        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
                        androidComposeView.getClass();
                        long jM613getKeyZmokQxo = Okio.m613getKeyZmokQxo(keyEvent);
                        if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Tab)) {
                            focusDirection = new FocusDirection(keyEvent.isShiftPressed() ? 2 : 1);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionRight)) {
                            focusDirection = new FocusDirection(4);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionLeft)) {
                            focusDirection = new FocusDirection(3);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionUp)) {
                            focusDirection = new FocusDirection(5);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionDown)) {
                            focusDirection = new FocusDirection(6);
                        } else {
                            if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionCenter) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Enter) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.NumPadEnter)) {
                                focusDirection = new FocusDirection(7);
                            } else {
                                focusDirection = Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Back) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Escape) ? new FocusDirection(8) : null;
                            }
                        }
                        if (focusDirection != null) {
                            if (Okio.m614getTypeZmokQxo(keyEvent) == 2) {
                                return Boolean.valueOf(((FocusOwnerImpl) androidComposeView.getFocusOwner()).m195moveFocus3ESFkO8(focusDirection.value));
                            }
                        }
                        return Boolean.FALSE;
                    default:
                        invoke((Function0) obj);
                        return unit;
                }
            }

            public final void invoke(Function0 function0) {
                int i2 = i;
                AndroidComposeView androidComposeView = this.this$0;
                switch (i2) {
                    case 0:
                        MutableVector mutableVector = androidComposeView.endApplyChangesListeners;
                        if (!mutableVector.contains(function0)) {
                            mutableVector.add(function0);
                        }
                        break;
                    default:
                        Handler handler = androidComposeView.getHandler();
                        if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                            Handler handler2 = androidComposeView.getHandler();
                            if (handler2 != null) {
                                handler2.post(new ComponentActivity$$ExternalSyntheticLambda0(5, function0));
                            }
                        } else {
                            function0.invoke();
                        }
                        break;
                }
            }
        });
        OnRotaryScrollEventElement onRotaryScrollEventElement = new OnRotaryScrollEventElement();
        int i2 = 4;
        this.canvasHolder = new ConnectionPool(4, (Object) null);
        final int i3 = 3;
        LayoutNode layoutNode = new LayoutNode(false, 3);
        layoutNode.setMeasurePolicy(RootMeasurePolicy.INSTANCE);
        Density density = getDensity();
        if (!UnsignedKt.areEqual(layoutNode.density, density)) {
            layoutNode.density = density;
            layoutNode.invalidateMeasurements$ui_release();
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            if (parent$ui_release != null) {
                parent$ui_release.invalidateLayer$ui_release();
            }
            layoutNode.invalidateLayers$ui_release();
        }
        layoutNode.setModifier(semanticsModifierCore.then(onRotaryScrollEventElement).then(((FocusOwnerImpl) getFocusOwner()).modifier).then(onKeyEventElement));
        this.root = layoutNode;
        this.rootForTest = this;
        this.semanticsOwner = new SemanticsOwner(getRoot());
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.accessibilityDelegate = androidComposeViewAccessibilityDelegateCompat;
        this.autofillTree = new AutofillTree();
        this.dirtyLayers = new ArrayList();
        this.motionEventAdapter = new MotionEventAdapter();
        this.pointerInputEventProcessor = new EmojiProcessor(getRoot());
        this.configurationChangeObserver = AndroidComposeView$semanticsModifier$1.INSTANCE$14;
        int i4 = Build.VERSION.SDK_INT;
        this._autofill = i4 >= 26 ? new AndroidAutofill(this, getAutofillTree()) : null;
        this.clipboardManager = new AndroidClipboardManager(context);
        this.accessibilityManager = new AndroidAccessibilityManager(context);
        this.snapshotObserver = new OwnerSnapshotObserver(new Function1(this) { // from class: androidx.compose.ui.platform.AndroidComposeView$focusOwner$1
            public final /* synthetic */ AndroidComposeView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FocusDirection focusDirection;
                Unit unit = Unit.INSTANCE;
                int i22 = i3;
                AndroidComposeView androidComposeView = this.this$0;
                switch (i22) {
                    case 0:
                        invoke((Function0) obj);
                        return unit;
                    case 1:
                        int i32 = ((InputMode) obj).value;
                        if (i32 == 1) {
                            zRequestFocusFromTouch = androidComposeView.isInTouchMode();
                        } else {
                            if (!(i32 == 2)) {
                                zRequestFocusFromTouch = false;
                            } else if (androidComposeView.isInTouchMode()) {
                                zRequestFocusFromTouch = androidComposeView.requestFocusFromTouch();
                            }
                        }
                        return Boolean.valueOf(zRequestFocusFromTouch);
                    case 2:
                        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
                        androidComposeView.getClass();
                        long jM613getKeyZmokQxo = Okio.m613getKeyZmokQxo(keyEvent);
                        if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Tab)) {
                            focusDirection = new FocusDirection(keyEvent.isShiftPressed() ? 2 : 1);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionRight)) {
                            focusDirection = new FocusDirection(4);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionLeft)) {
                            focusDirection = new FocusDirection(3);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionUp)) {
                            focusDirection = new FocusDirection(5);
                        } else if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionDown)) {
                            focusDirection = new FocusDirection(6);
                        } else {
                            if (Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.DirectionCenter) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Enter) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.NumPadEnter)) {
                                focusDirection = new FocusDirection(7);
                            } else {
                                focusDirection = Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Back) ? true : Key.m325equalsimpl0(jM613getKeyZmokQxo, Key.Escape) ? new FocusDirection(8) : null;
                            }
                        }
                        if (focusDirection != null) {
                            if (Okio.m614getTypeZmokQxo(keyEvent) == 2) {
                                return Boolean.valueOf(((FocusOwnerImpl) androidComposeView.getFocusOwner()).m195moveFocus3ESFkO8(focusDirection.value));
                            }
                        }
                        return Boolean.FALSE;
                    default:
                        invoke((Function0) obj);
                        return unit;
                }
            }

            public final void invoke(Function0 function0) {
                int i22 = i3;
                AndroidComposeView androidComposeView = this.this$0;
                switch (i22) {
                    case 0:
                        MutableVector mutableVector = androidComposeView.endApplyChangesListeners;
                        if (!mutableVector.contains(function0)) {
                            mutableVector.add(function0);
                        }
                        break;
                    default:
                        Handler handler = androidComposeView.getHandler();
                        if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                            Handler handler2 = androidComposeView.getHandler();
                            if (handler2 != null) {
                                handler2.post(new ComponentActivity$$ExternalSyntheticLambda0(5, function0));
                            }
                        } else {
                            function0.invoke();
                        }
                        break;
                }
            }
        });
        this.measureAndLayoutDelegate = new MeasureAndLayoutDelegate(getRoot());
        this.viewConfiguration = new AndroidViewConfiguration(android.view.ViewConfiguration.get(context));
        this.globalPosition = ResultKt.IntOffset(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.tmpPositionArray = new int[]{0, 0};
        this.viewToWindowMatrix = Matrix.m263constructorimpl$default();
        this.windowToViewMatrix = Matrix.m263constructorimpl$default();
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.windowPosition = Offset.Infinite;
        this.isRenderNodeCompatible = true;
        this.viewTreeOwners$delegate = _UtilKt.mutableStateOf$default(null);
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Class cls = AndroidComposeView.systemPropertiesClass;
                this.f$0.updatePositionCacheAndDispatch();
            }
        };
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                Class cls = AndroidComposeView.systemPropertiesClass;
                this.f$0.updatePositionCacheAndDispatch();
            }
        };
        this.touchModeChangeListener = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda3
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                Class cls = AndroidComposeView.systemPropertiesClass;
                int i5 = z ? 1 : 2;
                InputModeManagerImpl inputModeManagerImpl = this.f$0._inputModeManager;
                inputModeManagerImpl.getClass();
                inputModeManagerImpl.inputMode$delegate.setValue(new InputMode(i5));
            }
        };
        this.platformTextInputPluginRegistry = new PlatformTextInputPluginRegistryImpl(new ComposedModifierKt$materialize$result$1(9, this));
        PlatformTextInputPluginRegistryImpl platformTextInputPluginRegistry = getPlatformTextInputPluginRegistry();
        AndroidTextInputServicePlugin androidTextInputServicePlugin = AndroidTextInputServicePlugin.INSTANCE;
        SnapshotStateMap snapshotStateMap = platformTextInputPluginRegistry.adaptersByPlugin;
        PlatformTextInputPluginRegistryImpl.AdapterWithRefCount adapterWithRefCount = (PlatformTextInputPluginRegistryImpl.AdapterWithRefCount) snapshotStateMap.get(androidTextInputServicePlugin);
        if (adapterWithRefCount == null) {
            PlatformTextInputPluginRegistryImpl.AdapterWithRefCount adapterWithRefCount2 = platformTextInputPluginRegistry.new AdapterWithRefCount((PlatformTextInputAdapter) platformTextInputPluginRegistry.factory.invoke(androidTextInputServicePlugin, new PlatformTextInputPluginRegistryImpl.AdapterInput(platformTextInputPluginRegistry)));
            snapshotStateMap.put(androidTextInputServicePlugin, adapterWithRefCount2);
            adapterWithRefCount = adapterWithRefCount2;
        }
        adapterWithRefCount.refCount$delegate.setValue(Integer.valueOf(adapterWithRefCount.getRefCount() + 1));
        this.textInputService = ((AndroidTextInputServicePlugin.Adapter) adapterWithRefCount.adapter).service;
        this.fontLoader = new Alignment.Companion();
        this.fontFamilyResolver$delegate = new ParcelableSnapshotMutableState(Okio.createFontFamilyResolver(context), ReferentialEqualityPolicy.INSTANCE);
        this.currentFontWeightAdjustment = i4 >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        if (layoutDirection != 0 && layoutDirection == 1) {
            layoutDirection2 = LayoutDirection.Rtl;
        }
        this.layoutDirection$delegate = _UtilKt.mutableStateOf$default(layoutDirection2);
        this.hapticFeedBack = new PlatformHapticFeedback(this);
        this._inputModeManager = new InputModeManagerImpl(isInTouchMode() ? 1 : 2);
        this.modifierLocalManager = new ModifierLocalManager(this);
        this.textToolbar = new AndroidTextToolbar(this);
        this.layerCache = new WeakCache(0);
        this.endApplyChangesListeners = new MutableVector(new Function0[16]);
        this.resendMotionEventRunnable = new ComponentActivity.AnonymousClass1(this, 1);
        this.sendHoverExitEvent = new ComponentActivity$$ExternalSyntheticLambda0(i2, this);
        this.resendMotionEventOnLayout = new LayoutNode$_foldedChildren$1(21, this);
        this.matrixToWindow = i4 >= 29 ? new CalculateMatrixToWindowApi29() : new CalculateMatrixToWindowApi21();
        setWillNotDraw(false);
        setFocusable(true);
        if (i4 >= 26) {
            AndroidComposeViewVerificationHelperMethodsO.INSTANCE.focusable(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        int i5 = ViewCompat.$r8$clinit;
        setAccessibilityDelegate(androidComposeViewAccessibilityDelegateCompat.mBridge);
        getRoot().attach$ui_release(this);
        if (i4 >= 29) {
            AndroidComposeViewForceDarkModeQ.INSTANCE.disallowForceDark(this);
        }
        this.pointerIconService = new AndroidComposeView$pointerIconService$1(this);
    }

    public static void clearChildInvalidObservations(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).onEndApplyChanges();
            } else if (childAt instanceof ViewGroup) {
                clearChildInvalidObservations((ViewGroup) childAt);
            }
        }
    }

    public static Pair convertMeasureSpec(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return new Pair(0, Integer.valueOf(size));
        }
        if (mode == 0) {
            return new Pair(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return new Pair(Integer.valueOf(size), Integer.valueOf(size));
        }
        throw new IllegalStateException();
    }

    public static View findViewByAccessibilityIdRootedAtCurrentView(View view, int i) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", new Class[0]);
        declaredMethod.setAccessible(true);
        if (UnsignedKt.areEqual(declaredMethod.invoke(view, new Object[0]), Integer.valueOf(i))) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewFindViewByAccessibilityIdRootedAtCurrentView = findViewByAccessibilityIdRootedAtCurrentView(viewGroup.getChildAt(i2), i);
            if (viewFindViewByAccessibilityIdRootedAtCurrentView != null) {
                return viewFindViewByAccessibilityIdRootedAtCurrentView;
            }
        }
        return null;
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static void invalidateLayers(LayoutNode layoutNode) {
        layoutNode.invalidateLayers$ui_release();
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            do {
                invalidateLayers((LayoutNode) objArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    public static boolean isBadMotionEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        if (!((Float.isInfinite(x) || Float.isNaN(x)) ? false : true)) {
            return true;
        }
        float y = motionEvent.getY();
        if (!((Float.isInfinite(y) || Float.isNaN(y)) ? false : true)) {
            return true;
        }
        float rawX = motionEvent.getRawX();
        if (!((Float.isInfinite(rawX) || Float.isNaN(rawX)) ? false : true)) {
            return true;
        }
        float rawY = motionEvent.getRawY();
        return !(!Float.isInfinite(rawY) && !Float.isNaN(rawY));
    }

    private void setFontFamilyResolver(FontFamily.Resolver resolver) {
        this.fontFamilyResolver$delegate.setValue(resolver);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection$delegate.setValue(layoutDirection);
    }

    private final void setViewTreeOwners(ViewTreeOwners viewTreeOwners) {
        this.viewTreeOwners$delegate.setValue(viewTreeOwners);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        AndroidAutofill androidAutofill;
        if (!(Build.VERSION.SDK_INT >= 26) || (androidAutofill = this._autofill) == null) {
            return;
        }
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValueM237m = Api26Bitmap$$ExternalSyntheticApiModelOutline0.m237m(sparseArray.get(iKeyAt));
            AutofillApi26Helper autofillApi26Helper = AutofillApi26Helper.INSTANCE;
            if (autofillApi26Helper.isText(autofillValueM237m)) {
                autofillApi26Helper.textValue(autofillValueM237m).toString();
                _BOUNDARY$$ExternalSyntheticOutline0.m(androidAutofill.autofillTree.children.get(Integer.valueOf(iKeyAt)));
            } else {
                if (autofillApi26Helper.isDate(autofillValueM237m)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (autofillApi26Helper.isList(autofillValueM237m)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (autofillApi26Helper.isToggle(autofillValueM237m)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.accessibilityDelegate.m391canScroll0AR0LA0$ui_release(false, i, this.lastDownPointerPosition);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.accessibilityDelegate.m391canScroll0AR0LA0$ui_release(true, i, this.lastDownPointerPosition);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            invalidateLayers(getRoot());
        }
        measureAndLayout(true);
        this.isDrawingContent = true;
        ConnectionPool connectionPool = this.canvasHolder;
        AndroidCanvas androidCanvas = (AndroidCanvas) connectionPool.delegate;
        Canvas canvas2 = androidCanvas.internalCanvas;
        androidCanvas.internalCanvas = canvas;
        getRoot().draw$ui_release(androidCanvas);
        ((AndroidCanvas) connectionPool.delegate).internalCanvas = canvas2;
        ArrayList arrayList = this.dirtyLayers;
        if (true ^ arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((OwnedLayer) arrayList.get(i)).updateDisplayList();
            }
        }
        if (ViewLayer.shouldUseDispatchDraw) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        arrayList.clear();
        this.isDrawingContent = false;
        ArrayList arrayList2 = this.postponedDirtyLayers;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        float legacyScrollFactor;
        RotaryInputModifierNode rotaryInputModifierNode;
        int size;
        if (motionEvent.getActionMasked() == 8) {
            if (motionEvent.isFromSource(4194304)) {
                android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(getContext());
                float f = -motionEvent.getAxisValue(26);
                Context context = getContext();
                int i = Build.VERSION.SDK_INT;
                if (i >= 26) {
                    Method method = ViewConfigurationCompat.sGetScaledScrollFactorMethod;
                    legacyScrollFactor = ViewConfigurationCompat.Api26Impl.getScaledVerticalScrollFactor(viewConfiguration);
                } else {
                    legacyScrollFactor = ViewConfigurationCompat.getLegacyScrollFactor(viewConfiguration, context);
                }
                RotaryScrollEvent rotaryScrollEvent = new RotaryScrollEvent(legacyScrollFactor * f, f * (i >= 26 ? ViewConfigurationCompat.Api26Impl.getScaledHorizontalScrollFactor(viewConfiguration) : ViewConfigurationCompat.getLegacyScrollFactor(viewConfiguration, getContext())), motionEvent.getEventTime());
                FocusTargetModifierNode focusTargetModifierNodeFindActiveFocusNode = FocusModifierKt.findActiveFocusNode(((FocusOwnerImpl) getFocusOwner()).rootFocusNode);
                if (focusTargetModifierNodeFindActiveFocusNode != null) {
                    Object objNearestAncestor = Sui.nearestAncestor(focusTargetModifierNodeFindActiveFocusNode, 16384);
                    if (!(objNearestAncestor instanceof RotaryInputModifierNode)) {
                        objNearestAncestor = null;
                    }
                    rotaryInputModifierNode = (RotaryInputModifierNode) objNearestAncestor;
                } else {
                    rotaryInputModifierNode = null;
                }
                if (rotaryInputModifierNode != null) {
                    ArrayList arrayListAncestors = Sui.ancestors(rotaryInputModifierNode, 16384);
                    ArrayList arrayList = arrayListAncestors instanceof List ? arrayListAncestors : null;
                    if (arrayList != null && arrayList.size() - 1 >= 0) {
                        while (true) {
                            int i2 = size - 1;
                            Function1 function1 = ((RotaryInputModifierNodeImpl) ((RotaryInputModifierNode) arrayList.get(size))).onPreEvent;
                            if (function1 != null ? ((Boolean) function1.invoke(rotaryScrollEvent)).booleanValue() : false) {
                                return true;
                            }
                            if (i2 < 0) {
                                break;
                            }
                            size = i2;
                        }
                    }
                    RotaryInputModifierNodeImpl rotaryInputModifierNodeImpl = (RotaryInputModifierNodeImpl) rotaryInputModifierNode;
                    Function1 function12 = rotaryInputModifierNodeImpl.onPreEvent;
                    if (function12 != null ? ((Boolean) function12.invoke(rotaryScrollEvent)).booleanValue() : false) {
                        return true;
                    }
                    Function1 function13 = rotaryInputModifierNodeImpl.onEvent;
                    if (function13 != null ? ((Boolean) function13.invoke(rotaryScrollEvent)).booleanValue() : false) {
                        return true;
                    }
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            Function1 function14 = ((RotaryInputModifierNodeImpl) ((RotaryInputModifierNode) arrayList.get(i3))).onEvent;
                            if (function14 != null ? ((Boolean) function14.invoke(rotaryScrollEvent)).booleanValue() : false) {
                                return true;
                            }
                        }
                    }
                }
            } else if (!isBadMotionEvent(motionEvent) && isAttachedToWindow()) {
                if ((m386handleMotionEvent8iAsVTc(motionEvent) & 1) != 0) {
                    return true;
                }
            }
            return false;
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L54;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Object obj;
        int size;
        if (!isFocused()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int metaState = keyEvent.getMetaState();
        this._windowInfo.getClass();
        WindowInfoImpl.GlobalKeyboardModifiers.setValue(new PointerKeyboardModifiers(metaState));
        FocusTargetModifierNode focusTargetModifierNodeFindActiveFocusNode = FocusModifierKt.findActiveFocusNode(((FocusOwnerImpl) getFocusOwner()).rootFocusNode);
        if (focusTargetModifierNodeFindActiveFocusNode == null) {
            throw new IllegalStateException("Event can't be processed because we do not have an active focus target.".toString());
        }
        Modifier.Node node = focusTargetModifierNodeFindActiveFocusNode.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((node.aggregateChildKindSet & 9216) != 0) {
            obj = null;
            while (true) {
                node = node.child;
                if (node == null) {
                    break;
                }
                int i = node.kindSet;
                if ((i & 9216) != 0) {
                    if ((i & 1024) != 0) {
                        break;
                    }
                    if (!(node instanceof KeyInputModifierNode)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    obj = node;
                }
            }
        } else {
            obj = null;
        }
        KeyInputModifierNode keyInputModifierNode = (KeyInputModifierNode) obj;
        if (keyInputModifierNode == null) {
            Modifier.Node nodeNearestAncestor = Sui.nearestAncestor(focusTargetModifierNodeFindActiveFocusNode, 8192);
            if (!(nodeNearestAncestor instanceof KeyInputModifierNode)) {
                nodeNearestAncestor = null;
            }
            keyInputModifierNode = (KeyInputModifierNode) nodeNearestAncestor;
        }
        if (keyInputModifierNode != null) {
            ArrayList arrayListAncestors = Sui.ancestors(keyInputModifierNode, 8192);
            ArrayList arrayList = arrayListAncestors instanceof List ? arrayListAncestors : null;
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i2 = size - 1;
                    Function1 function1 = ((KeyInputInputModifierNodeImpl) ((KeyInputModifierNode) arrayList.get(size))).onPreEvent;
                    if (function1 != null ? ((Boolean) function1.invoke(new androidx.compose.ui.input.key.KeyEvent(keyEvent))).booleanValue() : false) {
                        return true;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    size = i2;
                }
            }
            KeyInputInputModifierNodeImpl keyInputInputModifierNodeImpl = (KeyInputInputModifierNodeImpl) keyInputModifierNode;
            Function1 function12 = keyInputInputModifierNodeImpl.onPreEvent;
            if (function12 != null ? ((Boolean) function12.invoke(new androidx.compose.ui.input.key.KeyEvent(keyEvent))).booleanValue() : false) {
                return true;
            }
            Function1 function13 = keyInputInputModifierNodeImpl.onEvent;
            if (function13 != null ? ((Boolean) function13.invoke(new androidx.compose.ui.input.key.KeyEvent(keyEvent))).booleanValue() : false) {
                return true;
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Function1 function14 = ((KeyInputInputModifierNodeImpl) ((KeyInputModifierNode) arrayList.get(i3))).onEvent;
                    if (function14 != null ? ((Boolean) function14.invoke(new androidx.compose.ui.input.key.KeyEvent(keyEvent))).booleanValue() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.hoverExitReceived
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L34
            androidx.activity.ComponentActivity$$ExternalSyntheticLambda0 r0 = r6.sendHoverExitEvent
            r6.removeCallbacks(r0)
            android.view.MotionEvent r3 = r6.previousMotionEvent
            int r4 = r7.getActionMasked()
            if (r4 != 0) goto L31
            int r4 = r3.getSource()
            int r5 = r7.getSource()
            if (r4 != r5) goto L2a
            int r3 = r3.getToolType(r2)
            int r4 = r7.getToolType(r2)
            if (r3 == r4) goto L28
            goto L2a
        L28:
            r3 = r2
            goto L2b
        L2a:
            r3 = r1
        L2b:
            if (r3 == 0) goto L2e
            goto L31
        L2e:
            r6.hoverExitReceived = r2
            goto L34
        L31:
            r0.run()
        L34:
            boolean r0 = isBadMotionEvent(r7)
            if (r0 != 0) goto L69
            boolean r0 = r6.isAttachedToWindow()
            if (r0 != 0) goto L41
            goto L69
        L41:
            int r0 = r7.getActionMasked()
            r3 = 2
            if (r0 != r3) goto L4f
            boolean r0 = r6.isPositionChanged(r7)
            if (r0 != 0) goto L4f
            return r2
        L4f:
            int r7 = r6.m386handleMotionEvent8iAsVTc(r7)
            r0 = r7 & 2
            if (r0 == 0) goto L59
            r0 = r1
            goto L5a
        L59:
            r0 = r2
        L5a:
            if (r0 == 0) goto L63
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L63:
            r7 = r7 & r1
            if (r7 == 0) goto L67
            goto L68
        L67:
            r1 = r2
        L68:
            return r1
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        r7 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View findViewByAccessibilityIdTraversal(int r7) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NoSuchMethodException -> L31
            r1 = 29
            if (r0 < r1) goto L2c
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.String r1 = "findViewByAccessibilityIdTraversal"
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L31
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L31
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L31
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r3)     // Catch: java.lang.NoSuchMethodException -> L31
            r0.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L31
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.NoSuchMethodException -> L31
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.NoSuchMethodException -> L31
            r1[r5] = r7     // Catch: java.lang.NoSuchMethodException -> L31
            java.lang.Object r7 = r0.invoke(r6, r1)     // Catch: java.lang.NoSuchMethodException -> L31
            boolean r0 = r7 instanceof android.view.View     // Catch: java.lang.NoSuchMethodException -> L31
            if (r0 == 0) goto L31
            android.view.View r7 = (android.view.View) r7     // Catch: java.lang.NoSuchMethodException -> L31
            goto L32
        L2c:
            android.view.View r7 = findViewByAccessibilityIdRootedAtCurrentView(r6, r7)     // Catch: java.lang.NoSuchMethodException -> L31
            goto L32
        L31:
            r7 = 0
        L32:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.findViewByAccessibilityIdTraversal(int):android.view.View");
    }

    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this._androidViewsHandler == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this._androidViewsHandler = androidViewsHandler;
            addView(androidViewsHandler);
        }
        return this._androidViewsHandler;
    }

    @Override // androidx.compose.ui.node.Owner
    public Autofill getAutofill() {
        return this._autofill;
    }

    @Override // androidx.compose.ui.node.Owner
    public AutofillTree getAutofillTree() {
        return this.autofillTree;
    }

    @Override // androidx.compose.ui.node.Owner
    public AndroidClipboardManager getClipboardManager() {
        return this.clipboardManager;
    }

    public final Function1 getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    @Override // androidx.compose.ui.node.Owner
    public Density getDensity() {
        return this.density;
    }

    @Override // androidx.compose.ui.node.Owner
    public FocusOwner getFocusOwner() {
        return this.focusOwner;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        FocusTargetModifierNode focusTargetModifierNodeFindActiveFocusNode = FocusModifierKt.findActiveFocusNode(((FocusOwnerImpl) getFocusOwner()).rootFocusNode);
        Unit unit = null;
        androidx.compose.ui.geometry.Rect rectFocusRect = focusTargetModifierNodeFindActiveFocusNode != null ? FocusModifierKt.focusRect(focusTargetModifierNodeFindActiveFocusNode) : null;
        if (rectFocusRect != null) {
            rect.left = ResultKt.roundToInt(rectFocusRect.left);
            rect.top = ResultKt.roundToInt(rectFocusRect.top);
            rect.right = ResultKt.roundToInt(rectFocusRect.right);
            rect.bottom = ResultKt.roundToInt(rectFocusRect.bottom);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public FontFamily.Resolver getFontFamilyResolver() {
        return (FontFamily.Resolver) this.fontFamilyResolver$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.Owner
    public Font$ResourceLoader getFontLoader() {
        return this.fontLoader;
    }

    @Override // androidx.compose.ui.node.Owner
    public HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return !((TreeSet) this.measureAndLayoutDelegate.relayoutNodes.spareList).isEmpty();
    }

    @Override // androidx.compose.ui.node.Owner
    public InputModeManager getInputModeManager() {
        return this._inputModeManager;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, androidx.compose.ui.node.Owner
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.layoutDirection$delegate.getValue();
    }

    public long getMeasureIteration() {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        if (measureAndLayoutDelegate.duringMeasureLayout) {
            return measureAndLayoutDelegate.measureIteration;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass".toString());
    }

    @Override // androidx.compose.ui.node.Owner
    public ModifierLocalManager getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public PointerIconService getPointerIconService() {
        return this.pointerIconService;
    }

    public LayoutNode getRoot() {
        return this.root;
    }

    public RootForTest getRootForTest() {
        return this.rootForTest;
    }

    public SemanticsOwner getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // androidx.compose.ui.node.Owner
    public LayoutNodeDrawScope getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // androidx.compose.ui.node.Owner
    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // androidx.compose.ui.node.Owner
    public OwnerSnapshotObserver getSnapshotObserver() {
        return this.snapshotObserver;
    }

    public TextInputForTests getTextInputForTests() {
        if (getPlatformTextInputPluginRegistry().getFocusedAdapter() == null) {
            return null;
        }
        throw new IllegalStateException("Text input service wrapper not set up! Did you use ComposeTestRule?".toString());
    }

    @Override // androidx.compose.ui.node.Owner
    public TextInputService getTextInputService() {
        return this.textInputService;
    }

    @Override // androidx.compose.ui.node.Owner
    public TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    public View getView() {
        return this;
    }

    @Override // androidx.compose.ui.node.Owner
    public ViewConfiguration getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final ViewTreeOwners getViewTreeOwners() {
        return (ViewTreeOwners) this.viewTreeOwners$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.Owner
    public WindowInfo getWindowInfo() {
        return this._windowInfo;
    }

    /* JADX INFO: renamed from: handleMotionEvent-8iAsVTc, reason: not valid java name */
    public final int m386handleMotionEvent8iAsVTc(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.viewToWindowMatrix;
        removeCallbacks(this.resendMotionEventRunnable);
        try {
            this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
            this.matrixToWindow.mo397calculateMatrixToWindowEL8BTi8(this, fArr);
            UnsignedKt.m566invertToJiSxe2E(fArr, this.windowToViewMatrix);
            long jM269mapMKHz9U = Matrix.m269mapMKHz9U(fArr, ActualKt.Offset(motionEvent.getX(), motionEvent.getY()));
            this.windowPosition = ActualKt.Offset(motionEvent.getRawX() - Offset.m203getXimpl(jM269mapMKHz9U), motionEvent.getRawY() - Offset.m204getYimpl(jM269mapMKHz9U));
            boolean z = true;
            this.forceUseMatrixCache = true;
            measureAndLayout(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.previousMotionEvent;
                boolean z2 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            this.pointerInputEventProcessor.processCancel();
                        } else if (motionEvent2.getActionMasked() != 10 && z2) {
                            sendSimulatedEvent(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                if (motionEvent.getToolType(0) != 3) {
                    z = false;
                }
                if (!z2 && z && actionMasked2 != 3 && actionMasked2 != 9 && isInBounds(motionEvent)) {
                    sendSimulatedEvent(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
                int iM389sendMotionEvent8iAsVTc = m389sendMotionEvent8iAsVTc(motionEvent);
                Trace.endSection();
                AndroidComposeViewVerificationHelperMethodsN.INSTANCE.setPointerIcon(this, null);
                return iM389sendMotionEvent8iAsVTc;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } finally {
            this.forceUseMatrixCache = false;
        }
    }

    public final void invalidateLayoutNodeMeasurement(LayoutNode layoutNode) {
        int i = 0;
        this.measureAndLayoutDelegate.requestRemeasure(layoutNode, false);
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i2 = mutableVector.size;
        if (i2 > 0) {
            Object[] objArr = mutableVector.content;
            do {
                invalidateLayoutNodeMeasurement((LayoutNode) objArr[i]);
                i++;
            } while (i < i2);
        }
    }

    public final boolean isInBounds(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (0.0f <= x && x <= ((float) getWidth())) {
            if (0.0f <= y && y <= ((float) getHeight())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isPositionChanged(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (motionEvent.getPointerCount() != 1 || (motionEvent2 = this.previousMotionEvent) == null) {
            return true;
        }
        if (motionEvent.getRawX() == motionEvent2.getRawX()) {
            return !((motionEvent.getRawY() > motionEvent2.getRawY() ? 1 : (motionEvent.getRawY() == motionEvent2.getRawY() ? 0 : -1)) == 0);
        }
        return true;
    }

    /* JADX INFO: renamed from: localToScreen-MK-Hz9U, reason: not valid java name */
    public final long m387localToScreenMKHz9U(long j) {
        recalculateWindowPosition();
        long jM269mapMKHz9U = Matrix.m269mapMKHz9U(this.viewToWindowMatrix, j);
        return ActualKt.Offset(Offset.m203getXimpl(this.windowPosition) + Offset.m203getXimpl(jM269mapMKHz9U), Offset.m204getYimpl(this.windowPosition) + Offset.m204getYimpl(jM269mapMKHz9U));
    }

    public final void measureAndLayout(boolean z) {
        LayoutNode$_foldedChildren$1 layoutNode$_foldedChildren$1;
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        if (z) {
            try {
                layoutNode$_foldedChildren$1 = this.resendMotionEventOnLayout;
            } finally {
                Trace.endSection();
            }
        } else {
            layoutNode$_foldedChildren$1 = null;
        }
        if (measureAndLayoutDelegate.measureAndLayout(layoutNode$_foldedChildren$1)) {
            requestLayout();
        }
        measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
    }

    public final void notifyLayerIsDirty$ui_release(OwnedLayer ownedLayer, boolean z) {
        ArrayList arrayList = this.dirtyLayers;
        if (!z) {
            if (this.isDrawingContent) {
                return;
            }
            arrayList.remove(ownedLayer);
            ArrayList arrayList2 = this.postponedDirtyLayers;
            if (arrayList2 != null) {
                arrayList2.remove(ownedLayer);
                return;
            }
            return;
        }
        if (!this.isDrawingContent) {
            arrayList.add(ownedLayer);
            return;
        }
        ArrayList arrayList3 = this.postponedDirtyLayers;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.postponedDirtyLayers = arrayList3;
        }
        arrayList3.add(ownedLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        LifecycleOwner lifecycleOwner;
        LifecycleRegistry lifecycle;
        LifecycleOwner lifecycleOwner2;
        AndroidAutofill androidAutofill;
        super.onAttachedToWindow();
        invalidateLayoutNodeMeasurement(getRoot());
        invalidateLayers(getRoot());
        SnapshotStateObserver snapshotStateObserver = getSnapshotObserver().observer;
        ComposedModifierKt$materialize$result$1 composedModifierKt$materialize$result$1 = snapshotStateObserver.applyObserver;
        WeakCache weakCache = SnapshotKt.threadSnapshot;
        SnapshotKt.advanceGlobalSnapshot(FocusProperties$exit$1.INSTANCE$12);
        synchronized (SnapshotKt.lock) {
            SnapshotKt.applyObservers.add(composedModifierKt$materialize$result$1);
        }
        int i = 0;
        snapshotStateObserver.applyUnsubscribe = new Snapshot$Companion$registerApplyObserver$2(composedModifierKt$materialize$result$1, i);
        if ((Build.VERSION.SDK_INT >= 26) && (androidAutofill = this._autofill) != null) {
            AutofillCallback.INSTANCE.register(androidAutofill);
        }
        LifecycleOwner lifecycleOwner3 = _UtilKt.get(this);
        SavedStateRegistryOwner savedStateRegistryOwner = Utf8.get(this);
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (lifecycleOwner3 != null && savedStateRegistryOwner != null && (lifecycleOwner3 != (lifecycleOwner2 = viewTreeOwners.lifecycleOwner) || savedStateRegistryOwner != lifecycleOwner2))) {
            i = 1;
        }
        if (i != 0) {
            if (lifecycleOwner3 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (savedStateRegistryOwner == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycleOwner = viewTreeOwners.lifecycleOwner) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            lifecycleOwner3.getLifecycle().addObserver(this);
            ViewTreeOwners viewTreeOwners2 = new ViewTreeOwners(lifecycleOwner3, savedStateRegistryOwner);
            setViewTreeOwners(viewTreeOwners2);
            Function1 function1 = this.onViewTreeOwnersAvailable;
            if (function1 != null) {
                function1.invoke(viewTreeOwners2);
            }
            this.onViewTreeOwnersAvailable = null;
        }
        InputModeManagerImpl inputModeManagerImpl = this._inputModeManager;
        int i2 = isInTouchMode() ? 1 : 2;
        inputModeManagerImpl.getClass();
        inputModeManagerImpl.inputMode$delegate.setValue(new InputMode(i2));
        getViewTreeOwners().lifecycleOwner.getLifecycle().addObserver(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().addOnTouchModeChangeListener(this.touchModeChangeListener);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        return getPlatformTextInputPluginRegistry().getFocusedAdapter() != null;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.density = ResultKt.Density(getContext());
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration.fontWeightAdjustment : 0) != this.currentFontWeightAdjustment) {
            this.currentFontWeightAdjustment = i >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(Okio.createFontFamilyResolver(getContext()));
        }
        this.configurationChangeObserver.invoke(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0218  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r18) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AndroidAutofill androidAutofill;
        LifecycleOwner lifecycleOwner;
        LifecycleRegistry lifecycle;
        super.onDetachedFromWindow();
        OwnerSnapshotObserver snapshotObserver = getSnapshotObserver();
        Snapshot$Companion$registerApplyObserver$2 snapshot$Companion$registerApplyObserver$2 = snapshotObserver.observer.applyUnsubscribe;
        if (snapshot$Companion$registerApplyObserver$2 != null) {
            snapshot$Companion$registerApplyObserver$2.dispose();
        }
        SnapshotStateObserver snapshotStateObserver = snapshotObserver.observer;
        synchronized (snapshotStateObserver.observedScopeMaps) {
            MutableVector mutableVector = snapshotStateObserver.observedScopeMaps;
            int i = mutableVector.size;
            if (i > 0) {
                Object[] objArr = mutableVector.content;
                int i2 = 0;
                do {
                    SnapshotStateObserver.ObservedScopeMap observedScopeMap = (SnapshotStateObserver.ObservedScopeMap) objArr[i2];
                    observedScopeMap.valueToScopes.clear();
                    JsonPath jsonPath = observedScopeMap.scopeToValues;
                    jsonPath.currentDepth = 0;
                    Object[] objArr2 = jsonPath.currentObjectPath;
                    Arrays.fill(objArr2, 0, objArr2.length, (Object) null);
                    Object[] objArr3 = (Object[]) jsonPath.indicies;
                    Arrays.fill(objArr3, 0, objArr3.length, (Object) null);
                    observedScopeMap.dependencyToDerivedStates.clear();
                    observedScopeMap.recordedDerivedStateValues.clear();
                    i2++;
                } while (i2 < i);
            }
        }
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (lifecycleOwner = viewTreeOwners.lifecycleOwner) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        if ((Build.VERSION.SDK_INT >= 26) && (androidAutofill = this._autofill) != null) {
            AutofillCallback.INSTANCE.unregister(androidAutofill);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.touchModeChangeListener);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void onEndApplyChanges() {
        if (this.observationClearRequested) {
            SnapshotStateObserver snapshotStateObserver = getSnapshotObserver().observer;
            synchronized (snapshotStateObserver.observedScopeMaps) {
                MutableVector mutableVector = snapshotStateObserver.observedScopeMaps;
                int i = mutableVector.size;
                if (i > 0) {
                    Object[] objArr = mutableVector.content;
                    int i2 = 0;
                    do {
                        ((SnapshotStateObserver.ObservedScopeMap) objArr[i2]).removeScopeIf();
                        i2++;
                    } while (i2 < i);
                }
            }
            this.observationClearRequested = false;
        }
        AndroidViewsHandler androidViewsHandler = this._androidViewsHandler;
        if (androidViewsHandler != null) {
            clearChildInvalidObservations(androidViewsHandler);
        }
        while (this.endApplyChangesListeners.isNotEmpty()) {
            int i3 = this.endApplyChangesListeners.size;
            for (int i4 = 0; i4 < i3; i4++) {
                Object[] objArr2 = this.endApplyChangesListeners.content;
                Function0 function0 = (Function0) objArr2[i4];
                objArr2[i4] = null;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.endApplyChangesListeners.removeRange(0, i3);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        Log.d("Compose Focus", "Owner FocusChanged(" + z + ')');
        if (!z) {
            FocusModifierKt.clearFocus(((FocusOwnerImpl) getFocusOwner()).rootFocusNode, true, true);
            return;
        }
        FocusTargetModifierNode focusTargetModifierNode = ((FocusOwnerImpl) getFocusOwner()).rootFocusNode;
        if (focusTargetModifierNode.focusStateImpl == FocusStateImpl.Inactive) {
            focusTargetModifierNode.focusStateImpl = FocusStateImpl.Active;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.measureAndLayoutDelegate.measureAndLayout(this.resendMotionEventOnLayout);
        this.onMeasureConstraints = null;
        updatePositionCacheAndDispatch();
        if (this._androidViewsHandler != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void onLayoutChange(LayoutNode layoutNode) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.accessibilityDelegate;
        androidComposeViewAccessibilityDelegateCompat.currentSemanticsNodesInvalidated = true;
        if (androidComposeViewAccessibilityDelegateCompat.isEnabled$ui_release()) {
            androidComposeViewAccessibilityDelegateCompat.notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                invalidateLayoutNodeMeasurement(getRoot());
            }
            Pair pairConvertMeasureSpec = convertMeasureSpec(i);
            int iIntValue = ((Number) pairConvertMeasureSpec.first).intValue();
            int iIntValue2 = ((Number) pairConvertMeasureSpec.second).intValue();
            Pair pairConvertMeasureSpec2 = convertMeasureSpec(i2);
            long jConstraints = Utf8.Constraints(iIntValue, iIntValue2, ((Number) pairConvertMeasureSpec2.first).intValue(), ((Number) pairConvertMeasureSpec2.second).intValue());
            Constraints constraints = this.onMeasureConstraints;
            if (constraints == null) {
                this.onMeasureConstraints = new Constraints(jConstraints);
                this.wasMeasuredWithMultipleConstraints = false;
            } else if (!Constraints.m445equalsimpl0(constraints.value, jConstraints)) {
                this.wasMeasuredWithMultipleConstraints = true;
            }
            measureAndLayoutDelegate.m367updateRootConstraintsBRTryo0(jConstraints);
            measureAndLayoutDelegate.measureOnly();
            setMeasuredDimension(getRoot().layoutDelegate.measurePassDelegate.width, getRoot().layoutDelegate.measurePassDelegate.height);
            if (this._androidViewsHandler != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().layoutDelegate.measurePassDelegate.width, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().layoutDelegate.measurePassDelegate.height, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        AndroidAutofill androidAutofill;
        if (!(Build.VERSION.SDK_INT >= 26) || viewStructure == null || (androidAutofill = this._autofill) == null) {
            return;
        }
        AutofillApi23Helper autofillApi23Helper = AutofillApi23Helper.INSTANCE;
        AutofillTree autofillTree = androidAutofill.autofillTree;
        int iAddChildCount = autofillApi23Helper.addChildCount(viewStructure, autofillTree.children.size());
        for (Map.Entry entry : autofillTree.children.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            _BOUNDARY$$ExternalSyntheticOutline0.m(entry.getValue());
            ViewStructure viewStructureNewChild = autofillApi23Helper.newChild(viewStructure, iAddChildCount);
            if (viewStructureNewChild != null) {
                AutofillApi26Helper autofillApi26Helper = AutofillApi26Helper.INSTANCE;
                autofillApi26Helper.setAutofillId(viewStructureNewChild, autofillApi26Helper.getAutofillId(viewStructure), iIntValue);
                autofillApi23Helper.setId(viewStructureNewChild, iIntValue, androidAutofill.view.getContext().getPackageName(), null, null);
                autofillApi26Helper.setAutofillType(viewStructureNewChild, 1);
                throw null;
            }
            iAddChildCount++;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume$1() {
        setShowLayoutBounds(Alignment.Companion.access$getIsShowingLayoutBounds());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.superclassInitComplete) {
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            if (i != 0 && i == 1) {
                layoutDirection = LayoutDirection.Rtl;
            }
            setLayoutDirection(layoutDirection);
            ((FocusOwnerImpl) getFocusOwner()).layoutDirection = layoutDirection;
        }
    }

    public final void onSemanticsChange() {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.accessibilityDelegate;
        androidComposeViewAccessibilityDelegateCompat.currentSemanticsNodesInvalidated = true;
        if (!androidComposeViewAccessibilityDelegateCompat.isEnabled$ui_release() || androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges) {
            return;
        }
        androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges = true;
        androidComposeViewAccessibilityDelegateCompat.handler.post(androidComposeViewAccessibilityDelegateCompat.semanticsChangeChecker);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zAccess$getIsShowingLayoutBounds;
        this._windowInfo._isWindowFocused.setValue(Boolean.valueOf(z));
        this.keyboardModifiersRequireUpdate = true;
        super.onWindowFocusChanged(z);
        if (!z || getShowLayoutBounds() == (zAccess$getIsShowingLayoutBounds = Alignment.Companion.access$getIsShowingLayoutBounds())) {
            return;
        }
        setShowLayoutBounds(zAccess$getIsShowingLayoutBounds);
        invalidateLayers(getRoot());
    }

    public final void recalculateWindowPosition() {
        if (this.forceUseMatrixCache) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            CalculateMatrixToWindow calculateMatrixToWindow = this.matrixToWindow;
            float[] fArr = this.viewToWindowMatrix;
            calculateMatrixToWindow.mo397calculateMatrixToWindowEL8BTi8(this, fArr);
            UnsignedKt.m566invertToJiSxe2E(fArr, this.windowToViewMatrix);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.tmpPositionArray;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.windowPosition = ActualKt.Offset(f - iArr[0], f2 - iArr[1]);
        }
    }

    public final void recycle$ui_release(OwnedLayer ownedLayer) {
        if (this.viewLayersContainer != null) {
            PopupLayout.AnonymousClass2 anonymousClass2 = ViewLayer.OutlineProvider;
        }
        WeakCache weakCache = this.layerCache;
        weakCache.clearWeakReferences();
        ((MutableVector) weakCache.values).add(new WeakReference(ownedLayer, (ReferenceQueue) weakCache.referenceQueue));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void scheduleMeasureAndLayout(androidx.compose.ui.node.LayoutNode r6) {
        /*
            r5 = this;
            boolean r0 = r5.isLayoutRequested()
            if (r0 != 0) goto L63
            boolean r0 = r5.isAttachedToWindow()
            if (r0 == 0) goto L63
            if (r6 == 0) goto L4f
        Le:
            if (r6 == 0) goto L45
            int r0 = r6.measuredByParent
            r1 = 1
            if (r0 != r1) goto L45
            boolean r0 = r5.wasMeasuredWithMultipleConstraints
            if (r0 != 0) goto L3e
            androidx.compose.ui.node.LayoutNode r0 = r6.getParent$ui_release()
            r2 = 0
            if (r0 == 0) goto L39
            androidx.compose.ui.node.NodeChain r0 = r0.nodes
            androidx.compose.ui.node.InnerNodeCoordinator r0 = r0.innerCoordinator
            long r3 = r0.measurementConstraints
            boolean r0 = androidx.compose.ui.unit.Constraints.m449getHasFixedWidthimpl(r3)
            if (r0 == 0) goto L34
            boolean r0 = androidx.compose.ui.unit.Constraints.m448getHasFixedHeightimpl(r3)
            if (r0 == 0) goto L34
            r0 = r1
            goto L35
        L34:
            r0 = r2
        L35:
            if (r0 != 0) goto L39
            r0 = r1
            goto L3a
        L39:
            r0 = r2
        L3a:
            if (r0 == 0) goto L3d
            goto L3e
        L3d:
            r1 = r2
        L3e:
            if (r1 == 0) goto L45
            androidx.compose.ui.node.LayoutNode r6 = r6.getParent$ui_release()
            goto Le
        L45:
            androidx.compose.ui.node.LayoutNode r0 = r5.getRoot()
            if (r6 != r0) goto L4f
            r5.requestLayout()
            return
        L4f:
            int r6 = r5.getWidth()
            if (r6 == 0) goto L60
            int r6 = r5.getHeight()
            if (r6 != 0) goto L5c
            goto L60
        L5c:
            r5.invalidate()
            goto L63
        L60:
            r5.requestLayout()
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.scheduleMeasureAndLayout(androidx.compose.ui.node.LayoutNode):void");
    }

    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U, reason: not valid java name */
    public final long m388screenToLocalMKHz9U(long j) {
        recalculateWindowPosition();
        return Matrix.m269mapMKHz9U(this.windowToViewMatrix, ActualKt.Offset(Offset.m203getXimpl(j) - Offset.m203getXimpl(this.windowPosition), Offset.m204getYimpl(j) - Offset.m204getYimpl(this.windowPosition)));
    }

    /* JADX INFO: renamed from: sendMotionEvent-8iAsVTc, reason: not valid java name */
    public final int m389sendMotionEvent8iAsVTc(MotionEvent motionEvent) {
        Object objPrevious;
        if (this.keyboardModifiersRequireUpdate) {
            this.keyboardModifiersRequireUpdate = false;
            int metaState = motionEvent.getMetaState();
            this._windowInfo.getClass();
            WindowInfoImpl.GlobalKeyboardModifiers.setValue(new PointerKeyboardModifiers(metaState));
        }
        MotionEventAdapter motionEventAdapter = this.motionEventAdapter;
        PointerInputEvent pointerInputEventConvertToPointerInputEvent$ui_release = motionEventAdapter.convertToPointerInputEvent$ui_release(motionEvent, this);
        EmojiProcessor emojiProcessor = this.pointerInputEventProcessor;
        if (pointerInputEventConvertToPointerInputEvent$ui_release == null) {
            emojiProcessor.processCancel();
            return 0;
        }
        List list = pointerInputEventConvertToPointerInputEvent$ui_release.pointers;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((PointerInputEventData) objPrevious).down) {
                break;
            }
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) objPrevious;
        if (pointerInputEventData != null) {
            this.lastDownPointerPosition = pointerInputEventData.position;
        }
        int iM506processBIzXfog = emojiProcessor.m506processBIzXfog(pointerInputEventConvertToPointerInputEvent$ui_release, this, isInBounds(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 5) {
            if (!((iM506processBIzXfog & 1) != 0)) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                motionEventAdapter.canHover.delete(pointerId);
                motionEventAdapter.motionEventToComposePointerIdMap.delete(pointerId);
            }
        }
        return iM506processBIzXfog;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void sendSimulatedEvent(android.view.MotionEvent r19, int r20, long r21, boolean r23) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.sendSimulatedEvent(android.view.MotionEvent, int, long, boolean):void");
    }

    public final void setConfigurationChangeObserver(Function1 function1) {
        this.configurationChangeObserver = function1;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.lastMatrixRecalculationAnimationTime = j;
    }

    public final void setOnViewTreeOwnersAvailable(Function1 function1) {
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            function1.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.onViewTreeOwnersAvailable = function1;
    }

    @Override // androidx.compose.ui.node.Owner
    public void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void updatePositionCacheAndDispatch() {
        int[] iArr = this.tmpPositionArray;
        getLocationOnScreen(iArr);
        long j = this.globalPosition;
        int i = (int) (j >> 32);
        int iM464getYimpl = IntOffset.m464getYimpl(j);
        boolean z = false;
        int i2 = iArr[0];
        if (i != i2 || iM464getYimpl != iArr[1]) {
            this.globalPosition = ResultKt.IntOffset(i2, iArr[1]);
            if (i != Integer.MAX_VALUE && iM464getYimpl != Integer.MAX_VALUE) {
                getRoot().layoutDelegate.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
                z = true;
            }
        }
        this.measureAndLayoutDelegate.dispatchOnPositionedCallbacks(z);
    }

    @Override // androidx.compose.ui.node.Owner
    public AndroidAccessibilityManager getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public PlatformTextInputPluginRegistryImpl getPlatformTextInputPluginRegistry() {
        return this.platformTextInputPluginRegistry;
    }
}
