package androidx.compose.ui.node;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.Clickable_androidKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.DataIndex;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.ItemIndex;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.android.LayoutHelper;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.selection.WordBoundary;
import androidx.compose.ui.text.input.InputMethodManagerImpl;
import androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.window.PopupLayout;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.SavedStateHandlesVM;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.lifecycle.viewmodel.ViewModelInitializer;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutNode$_foldedChildren$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LayoutNode$_foldedChildren$1(int i, Object obj) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CreationExtras creationExtras;
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        Object obj = this.this$0;
        switch (i) {
            case 0:
                m356invoke();
                return unit;
            case 1:
                return m357invoke$1();
            case 2:
                return invoke$1();
            case 3:
                m356invoke();
                return unit;
            case 4:
                return invoke$4();
            case 5:
                return invoke$4();
            case 6:
                return m357invoke$1();
            case 7:
                return new LazySaveableStateHolder((SaveableStateRegistry) obj, EmptyMap.INSTANCE);
            case 8:
                return ((TextFieldState) obj).getLayoutResult();
            case 9:
                return new TextFieldScrollerPosition((Orientation) obj, 0.0f);
            case 10:
                m356invoke();
                return unit;
            case 11:
                m356invoke();
                return unit;
            case 12:
                m356invoke();
                return unit;
            case 13:
                m356invoke();
                return unit;
            case 14:
                m356invoke();
                return unit;
            case 15:
                m356invoke();
                return unit;
            case 16:
                switch (i) {
                    case 16:
                        return ((NestedScrollDispatcher) obj).originNestedScrollScope;
                    default:
                        return ((NestedScrollModifierLocal) obj).getNestedCoroutineScope();
                }
            case 17:
                switch (i) {
                    case 16:
                        return ((NestedScrollDispatcher) obj).originNestedScrollScope;
                    default:
                        return ((NestedScrollModifierLocal) obj).getNestedCoroutineScope();
                }
            case 18:
                m356invoke();
                return unit;
            case 19:
                m356invoke();
                return unit;
            case 20:
                m356invoke();
                return unit;
            case 21:
                m356invoke();
                return unit;
            case 22:
                m356invoke();
                return unit;
            case 23:
                AndroidParagraph androidParagraph = (AndroidParagraph) obj;
                return new WordBoundary(androidParagraph.paragraphIntrinsics.textPaint.getTextLocale(), androidParagraph.layout.getText());
            case 24:
                return new LayoutHelper(((TextLayout) obj).layout);
            case 25:
                return (InputMethodManager) ((InputMethodManagerImpl) obj).view.getContext().getSystemService("input_method");
            case 26:
                return invoke$1();
            case 27:
                return new BaseInputConnection(((TextInputServiceAndroid) obj).view, false);
            case 28:
                return invoke$1();
            default:
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ViewModelInitializer(UnsignedKt.getJavaClass(Reflection.getOrCreateKotlinClass(SavedStateHandlesVM.class))));
                ViewModelInitializer[] viewModelInitializerArr = (ViewModelInitializer[]) arrayList.toArray(new ViewModelInitializer[0]);
                ViewModelInitializer[] viewModelInitializerArr2 = (ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length);
                ViewModelStore viewModelStore = ((ComponentActivity) viewModelStoreOwner).getViewModelStore();
                if (viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory) {
                    ComponentActivity componentActivity = (ComponentActivity) ((HasDefaultViewModelProviderFactory) viewModelStoreOwner);
                    MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(CreationExtras.Empty.INSTANCE);
                    if (componentActivity.getApplication() != null) {
                        mutableCreationExtras.set(Alignment.Companion.INSTANCE$6, componentActivity.getApplication());
                    }
                    mutableCreationExtras.set(Sui.SAVED_STATE_REGISTRY_OWNER_KEY, componentActivity);
                    mutableCreationExtras.set(Sui.VIEW_MODEL_STORE_OWNER_KEY, componentActivity);
                    creationExtras = mutableCreationExtras;
                    if (componentActivity.getIntent() != null) {
                        creationExtras = mutableCreationExtras;
                        if (componentActivity.getIntent().getExtras() != null) {
                            mutableCreationExtras.set(Sui.DEFAULT_ARGS_KEY, componentActivity.getIntent().getExtras());
                            creationExtras = mutableCreationExtras;
                        }
                    }
                } else {
                    creationExtras = CreationExtras.Empty.INSTANCE;
                }
                SavedStateHandlesVM savedStateHandlesVM = (SavedStateHandlesVM) viewModelStore.map.get("androidx.lifecycle.internal.SavedStateHandlesVM");
                if (SavedStateHandlesVM.class.isInstance(savedStateHandlesVM)) {
                    return savedStateHandlesVM;
                }
                MutableCreationExtras mutableCreationExtras2 = new MutableCreationExtras(creationExtras);
                mutableCreationExtras2.set(Alignment.Companion.INSTANCE$7, "androidx.lifecycle.internal.SavedStateHandlesVM");
                try {
                    SavedStateHandlesVM savedStateHandlesVM2 = null;
                    for (ViewModelInitializer viewModelInitializer : viewModelInitializerArr2) {
                        if (UnsignedKt.areEqual(viewModelInitializer.clazz, SavedStateHandlesVM.class)) {
                            Object objInvoke = viewModelInitializer.initializer.invoke(mutableCreationExtras2);
                            savedStateHandlesVM2 = objInvoke instanceof SavedStateHandlesVM ? (SavedStateHandlesVM) objInvoke : null;
                        }
                    }
                    if (savedStateHandlesVM2 == null) {
                        throw new IllegalArgumentException("No initializer set for given class ".concat(SavedStateHandlesVM.class.getName()));
                    }
                    return savedStateHandlesVM2;
                } catch (AbstractMethodError unused) {
                    throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewGroup] */
    public final Boolean invoke$1() {
        int i = this.$r8$classId;
        Object obj = this.this$0;
        switch (i) {
            case 2:
                ?? r3 = (View) obj;
                int i2 = Clickable_androidKt.$r8$clinit;
                do {
                    ViewParent parent = r3.getParent();
                    if (parent == null || !(parent instanceof ViewGroup)) {
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    r3 = (ViewGroup) parent;
                } while (!r3.shouldDelayChildPressedState());
                return Boolean.valueOf(z);
            case 26:
                PlatformTextInputPluginRegistryImpl.AdapterWithRefCount adapterWithRefCount = (PlatformTextInputPluginRegistryImpl.AdapterWithRefCount) obj;
                adapterWithRefCount.refCount$delegate.setValue(Integer.valueOf(adapterWithRefCount.getRefCount() - 1));
                if (adapterWithRefCount.getRefCount() >= 0) {
                    if (adapterWithRefCount.getRefCount() == 0) {
                        PlatformTextInputPluginRegistryImpl.this.getClass();
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                throw new IllegalStateException(("AdapterWithRefCount.decrementRefCount called too many times (refCount=" + adapterWithRefCount.getRefCount() + ')').toString());
            default:
                PopupLayout popupLayout = (PopupLayout) obj;
                return Boolean.valueOf((popupLayout.getParentLayoutCoordinates() == null || popupLayout.m482getPopupContentSizebOM6tXw() == null) ? false : true);
        }
    }

    public final Integer invoke$4() {
        int i = this.$r8$classId;
        Object obj = this.this$0;
        switch (i) {
            case 4:
                return Integer.valueOf(((DataIndex) ((LazyListState) obj).scrollPosition.index$delegate.getValue()).value);
            default:
                return Integer.valueOf(((ItemIndex) ((LazyGridState) obj).scrollPosition.index$delegate.getValue()).value);
        }
    }

    /* JADX INFO: renamed from: invoke$1, reason: collision with other method in class */
    public final Float m357invoke$1() {
        int i = this.$r8$classId;
        Object obj = this.this$0;
        switch (i) {
            case 1:
                return Float.valueOf(Okio.getDurationScale(((CoroutineScope) obj).getCoroutineContext()));
            default:
                return Float.valueOf(((LazyLayoutSemanticState) obj).getCurrentPosition());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x012e, code lost:
    
        rikka.sui.Sui.access$addLayoutNodeChildren(r8, r7);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x034c  */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m356invoke() {
        /*
            Method dump skipped, instruction units count: 952
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNode$_foldedChildren$1.m356invoke():void");
    }
}
