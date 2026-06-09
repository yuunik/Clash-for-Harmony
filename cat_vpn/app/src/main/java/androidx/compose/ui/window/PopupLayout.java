package androidx.compose.ui.window;

import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.text.selection.HandlePositionProvider;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ComposableSingletons$SnackbarKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.startup.StartupException;
import com.github.kr328.clash.R;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import com.github.kr328.clash.misc.Logger$warn$1;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class PopupLayout extends AbstractComposeView {
    public final DerivedSnapshotState canCalculatePosition$delegate;
    public final View composeView;
    public final ParcelableSnapshotMutableState content$delegate;
    public final int[] locationOnScreen;
    public Function0 onDismissRequest;
    public final WindowManager.LayoutParams params;
    public IntRect parentBounds;
    public final ParcelableSnapshotMutableState parentLayoutCoordinates$delegate;
    public LayoutDirection parentLayoutDirection;
    public final ParcelableSnapshotMutableState popupContentSize$delegate;
    public final Alignment.Companion popupLayoutHelper;
    public PopupPositionProvider positionProvider;
    public final Rect previousWindowVisibleFrame;
    public PopupProperties properties;
    public boolean shouldCreateCompositionOnAttachedToWindow;
    public String testTag;
    public final WindowManager windowManager;

    /* JADX INFO: renamed from: androidx.compose.ui.window.PopupLayout$2, reason: invalid class name */
    public final class AnonymousClass2 extends ViewOutlineProvider {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            switch (this.$r8$classId) {
                case 0:
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    outline.setAlpha(0.0f);
                    break;
                default:
                    outline.set(((ViewLayer) view).outlineResolver.getOutline());
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupLayout(Function0 function0, PopupProperties popupProperties, String str, View view, Density density, PopupPositionProvider popupPositionProvider, UUID uuid) {
        super(view.getContext(), null, 0);
        Alignment.Companion popupLayoutHelperImpl29 = Build.VERSION.SDK_INT >= 29 ? new PopupLayoutHelperImpl29() : new Alignment.Companion();
        this.onDismissRequest = function0;
        this.properties = popupProperties;
        this.testTag = str;
        this.composeView = view;
        this.popupLayoutHelper = popupLayoutHelperImpl29;
        this.windowManager = (WindowManager) view.getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = (layoutParams.flags & (-8552473)) | 262144;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.params = layoutParams;
        this.positionProvider = popupPositionProvider;
        this.parentLayoutDirection = LayoutDirection.Ltr;
        this.popupContentSize$delegate = _UtilKt.mutableStateOf$default(null);
        this.parentLayoutCoordinates$delegate = _UtilKt.mutableStateOf$default(null);
        this.canCalculatePosition$delegate = _UtilKt.derivedStateOf(new LayoutNode$_foldedChildren$1(28, this));
        this.previousWindowVisibleFrame = new Rect();
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, _UtilKt.get(view));
        setTag(R.id.view_tree_view_model_store_owner, (ViewModelStoreOwner) SequencesKt.firstOrNull(new FilteringSequence(new GeneratorSequence(SequencesKt___SequencesJvmKt.generateSequence(view, VpnService$createTun$1$1.INSTANCE$3), VpnService$createTun$1$1.INSTANCE$4), false, Logger$warn$1.INSTANCE$27)));
        setTag(R.id.view_tree_saved_state_registry_owner, Utf8.get(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(density.mo36toPx0680j_4((float) 8));
        setOutlineProvider(new AnonymousClass2(0));
        this.content$delegate = _UtilKt.mutableStateOf$default(ComposableSingletons$AndroidPopup_androidKt.f8lambda1);
        this.locationOnScreen = new int[2];
    }

    private final Function2 getContent() {
        return (Function2) this.content$delegate.getValue();
    }

    private final int getDisplayHeight() {
        return ResultKt.roundToInt(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return ResultKt.roundToInt(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutCoordinates getParentLayoutCoordinates() {
        return (LayoutCoordinates) this.parentLayoutCoordinates$delegate.getValue();
    }

    private final void setClippingEnabled(boolean z) {
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.flags = z ? layoutParams.flags & (-513) : layoutParams.flags | 512;
        this.popupLayoutHelper.getClass();
        this.windowManager.updateViewLayout(this, layoutParams);
    }

    private final void setIsFocusable(boolean z) {
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.flags = !z ? layoutParams.flags | 8 : layoutParams.flags & (-9);
        this.popupLayoutHelper.getClass();
        this.windowManager.updateViewLayout(this, layoutParams);
    }

    private final void setParentLayoutCoordinates(LayoutCoordinates layoutCoordinates) {
        this.parentLayoutCoordinates$delegate.setValue(layoutCoordinates);
    }

    private final void setSecurePolicy(SecureFlagPolicy secureFlagPolicy) {
        ViewGroup.LayoutParams layoutParams = this.composeView.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        boolean z = true;
        boolean z2 = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        int iOrdinal = secureFlagPolicy.ordinal();
        if (iOrdinal == 0) {
            z = z2;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new StartupException();
            }
            z = false;
        }
        WindowManager.LayoutParams layoutParams3 = this.params;
        int i = layoutParams3.flags;
        layoutParams3.flags = z ? i | 8192 : i & (-8193);
        this.popupLayoutHelper.getClass();
        this.windowManager.updateViewLayout(this, layoutParams3);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void Content(Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-857613600);
        int i2 = 0;
        getContent().invoke(composerImpl, 0);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AnonymousClass4(i, i2, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.properties.dismissOnBackPress) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0 function0 = this.onDismissRequest;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.canCalculatePosition$delegate.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.params;
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final IntSize m482getPopupContentSizebOM6tXw() {
        return (IntSize) this.popupContentSize$delegate.getValue();
    }

    public final PopupPositionProvider getPositionProvider() {
        return this.positionProvider;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void internalOnLayout$ui_release(boolean z, int i, int i2, int i3, int i4) {
        super.internalOnLayout$ui_release(z, i, i2, i3, i4);
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.popupLayoutHelper.getClass();
        this.windowManager.updateViewLayout(this, layoutParams);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void internalOnMeasure$ui_release(int i, int i2) {
        this.properties.getClass();
        super.internalOnMeasure$ui_release(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.properties.dismissOnClickOutside) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z = false;
        if ((motionEvent != null && motionEvent.getAction() == 0) && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            Function0 function0 = this.onDismissRequest;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (motionEvent != null && motionEvent.getAction() == 4) {
            z = true;
        }
        if (!z) {
            return super.onTouchEvent(motionEvent);
        }
        Function0 function02 = this.onDismissRequest;
        if (function02 != null) {
            function02.invoke();
        }
        return true;
    }

    public final void setContent(ComposerImpl.CompositionContextImpl compositionContextImpl, ComposableLambdaImpl composableLambdaImpl) {
        setParentCompositionContext(compositionContextImpl);
        setContent(composableLambdaImpl);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        this.parentLayoutDirection = layoutDirection;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m483setPopupContentSizefhxjrPA(IntSize intSize) {
        this.popupContentSize$delegate.setValue(intSize);
    }

    public final void setPositionProvider(PopupPositionProvider popupPositionProvider) {
        this.positionProvider = popupPositionProvider;
    }

    public final void setTestTag(String str) {
        this.testTag = str;
    }

    public final void updateParameters(Function0 function0, PopupProperties popupProperties, String str, LayoutDirection layoutDirection) {
        int i;
        this.onDismissRequest = function0;
        this.properties = popupProperties;
        this.testTag = str;
        setIsFocusable(popupProperties.focusable);
        setSecurePolicy(popupProperties.securePolicy);
        setClippingEnabled(popupProperties.clippingEnabled);
        int iOrdinal = layoutDirection.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                throw new StartupException();
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    public final void updateParentBounds$ui_release() {
        LayoutCoordinates parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null) {
            return;
        }
        long jMo335getSizeYbymL2g = parentLayoutCoordinates.mo335getSizeYbymL2g();
        long jMo338localToWindowMKHz9U = parentLayoutCoordinates.mo338localToWindowMKHz9U(Offset.Zero);
        IntRect intRectM626IntRectVbeCjmY = Utf8.m626IntRectVbeCjmY(ResultKt.IntOffset(ResultKt.roundToInt(Offset.m203getXimpl(jMo338localToWindowMKHz9U)), ResultKt.roundToInt(Offset.m204getYimpl(jMo338localToWindowMKHz9U))), jMo335getSizeYbymL2g);
        if (UnsignedKt.areEqual(intRectM626IntRectVbeCjmY, this.parentBounds)) {
            return;
        }
        this.parentBounds = intRectM626IntRectVbeCjmY;
        updatePosition();
    }

    public final void updateParentLayoutCoordinates(LayoutCoordinates layoutCoordinates) {
        setParentLayoutCoordinates(layoutCoordinates);
        updateParentBounds$ui_release();
    }

    public final void updatePosition() {
        IntSize intSizeM482getPopupContentSizebOM6tXw;
        int i;
        IntRect intRect = this.parentBounds;
        if (intRect == null || (intSizeM482getPopupContentSizebOM6tXw = m482getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        Alignment.Companion companion = this.popupLayoutHelper;
        companion.getClass();
        View view = this.composeView;
        Rect rect = this.previousWindowVisibleFrame;
        view.getWindowVisibleDisplayFrame(rect);
        long jIntSize = UnsignedKt.IntSize(rect.right - rect.left, rect.bottom - rect.top);
        HandlePositionProvider handlePositionProvider = (HandlePositionProvider) this.positionProvider;
        int iOrdinal = handlePositionProvider.handleReferencePoint.ordinal();
        long j = handlePositionProvider.offset;
        int i2 = intRect.top;
        int i3 = intRect.left;
        if (iOrdinal != 0) {
            long j2 = intSizeM482getPopupContentSizebOM6tXw.packedValue;
            if (iOrdinal == 1) {
                int i4 = IntOffset.$r8$clinit;
                i = (i3 + ((int) (j >> 32))) - ((int) (j2 >> 32));
            } else {
                if (iOrdinal != 2) {
                    throw new StartupException();
                }
                int i5 = IntOffset.$r8$clinit;
                i = (i3 + ((int) (j >> 32))) - (((int) (j2 >> 32)) / 2);
            }
        } else {
            i = i3 + ((int) (j >> 32));
        }
        long jIntOffset = ResultKt.IntOffset(i, IntOffset.m464getYimpl(j) + i2);
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.x = (int) (jIntOffset >> 32);
        layoutParams.y = IntOffset.m464getYimpl(jIntOffset);
        if (this.properties.excludeFromSystemGesture) {
            companion.setGestureExclusionRects(this, (int) (jIntSize >> 32), IntSize.m468getHeightimpl(jIntSize));
        }
        this.windowManager.updateViewLayout(this, layoutParams);
    }

    private final void setContent(Function2 function2) {
        this.content$delegate.setValue(function2);
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.PopupLayout$Content$4, reason: invalid class name */
    public final class AnonymousClass4 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $tmp0_rcvr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass4(int i, int i2, Object obj) {
            super(2);
            this.$r8$classId = i2;
            this.$tmp0_rcvr = obj;
            this.$$changed = i;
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
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            int i3 = 2;
            int i4 = this.$$changed;
            Object obj = this.$tmp0_rcvr;
            switch (i2) {
                case 0:
                    ((PopupLayout) obj).Content(composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                case 1:
                    ((InfiniteTransition) obj).run$animation_core_release(composer, i4 | 1);
                    break;
                case 2:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    ((LazyGridIntervalContent) ((IntervalList.Interval) obj).value).item.invoke(LazyGridItemScopeImpl.INSTANCE, Integer.valueOf(i4), composer, 6);
                    break;
                case 3:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        }
                    }
                    ((LazyLayoutItemProvider) obj).Item(i4, composer, 0);
                    break;
                case 4:
                    _UtilKt.TextFieldCursorHandle((TextFieldSelectionManager) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                case 5:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        }
                    }
                    SnackbarHostState.SnackbarDataImpl snackbarDataImpl = (SnackbarHostState.SnackbarDataImpl) obj;
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    composerImpl4.startReplaceableGroup(1157296644);
                    boolean zChanged = composerImpl4.changed(snackbarDataImpl);
                    Object objNextSlot = composerImpl4.nextSlot();
                    if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                        objNextSlot = new SnackbarKt$Snackbar$actionComposable$1$1$1(snackbarDataImpl, i3);
                        composerImpl4.updateValue(objNextSlot);
                    }
                    composerImpl4.end(false);
                    _UtilKt.IconButton((Function0) objNextSlot, null, false, null, null, ComposableSingletons$SnackbarKt.f5lambda1, composer, 196608, 30);
                    break;
                case 6:
                    ((ComposeView) obj).Content(composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                case 7:
                    ResultKt.access$UserInfoLine((Profiles.Profile.UserInfo) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                case 8:
                    Okio.ProxyBody((DataViewModel) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                default:
                    Okio.ProxyFrame((UIViewModel) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
            }
        }
    }
}
