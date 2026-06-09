package androidx.compose.ui.platform;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.MagnifierKt$magnifier$4$2$1;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1;
import androidx.compose.material3.NavigationRailKt$NavigationRail$1;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.WrappedComposition;
import androidx.compose.ui.res.ImageVectorCache;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.LocalKt$LocalAPI$1;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidCompositionLocals_androidKt {
    public static final DynamicProvidableCompositionLocal LocalConfiguration = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE, ShapesKt$LocalShapes$1.INSTANCE$29);
    public static final StaticProvidableCompositionLocal LocalContext = new StaticProvidableCompositionLocal(LocalKt$LocalAPI$1.INSTANCE$1);
    public static final StaticProvidableCompositionLocal LocalImageVectorCache = new StaticProvidableCompositionLocal(LocalKt$LocalAPI$1.INSTANCE$2);
    public static final StaticProvidableCompositionLocal LocalLifecycleOwner = new StaticProvidableCompositionLocal(LocalKt$LocalAPI$1.INSTANCE$3);
    public static final StaticProvidableCompositionLocal LocalSavedStateRegistryOwner = new StaticProvidableCompositionLocal(LocalKt$LocalAPI$1.INSTANCE$4);
    public static final StaticProvidableCompositionLocal LocalView = new StaticProvidableCompositionLocal(LocalKt$LocalAPI$1.INSTANCE$5);

    public static final void ProvideAndroidCompositionLocals(AndroidComposeView androidComposeView, Function2 function2, Composer composer, int i) {
        boolean z;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1396852028);
        Context context = androidComposeView.getContext();
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objNextSlot == artificialStackFrames) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = new ParcelableSnapshotMutableState(context.getResources().getConfiguration(), NeverEqualPolicy.INSTANCE);
            composerImpl.updateValue(parcelableSnapshotMutableState);
            objNextSlot = parcelableSnapshotMutableState;
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot;
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(mutableState);
        Object objNextSlot2 = composerImpl.nextSlot();
        int i2 = 1;
        if (zChanged || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new MagnifierKt$magnifier$4$2$1(mutableState, i2);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        androidComposeView.setConfigurationChangeObserver((Function1) objNextSlot2);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot3 = composerImpl.nextSlot();
        if (objNextSlot3 == artificialStackFrames) {
            objNextSlot3 = new AndroidUriHandler();
            composerImpl.updateValue(objNextSlot3);
        }
        composerImpl.end(false);
        AndroidUriHandler androidUriHandler = (AndroidUriHandler) objNextSlot3;
        AndroidComposeView.ViewTreeOwners viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (viewTreeOwners == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot4 = composerImpl.nextSlot();
        SavedStateRegistryOwner savedStateRegistryOwner = viewTreeOwners.savedStateRegistryOwner;
        if (objNextSlot4 == artificialStackFrames) {
            View view = (View) androidComposeView.getParent();
            Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
            LinkedHashMap linkedHashMap = null;
            String strValueOf = tag instanceof String ? (String) tag : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(view.getId());
            }
            String strConcat = "SaveableStateRegistry:".concat(strValueOf);
            SavedStateRegistry savedStateRegistry = ((ComponentActivity) savedStateRegistryOwner).mSavedStateRegistryController.savedStateRegistry;
            Bundle bundleConsumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey(strConcat);
            if (bundleConsumeRestoredStateForKey != null) {
                linkedHashMap = new LinkedHashMap();
                for (String str : bundleConsumeRestoredStateForKey.keySet()) {
                    linkedHashMap.put(str, bundleConsumeRestoredStateForKey.getParcelableArrayList(str));
                }
            }
            SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$2;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = SaveableStateRegistryKt.LocalSaveableStateRegistry;
            SaveableStateRegistryImpl saveableStateRegistryImpl = new SaveableStateRegistryImpl(linkedHashMap, saversKt$ColorSaver$2);
            try {
                savedStateRegistry.registerSavedStateProvider(strConcat, new Recreator.SavedStateProvider(saveableStateRegistryImpl));
                z = true;
            } catch (IllegalArgumentException unused) {
                z = false;
            }
            DisposableSaveableStateRegistry disposableSaveableStateRegistry = new DisposableSaveableStateRegistry(saveableStateRegistryImpl, new CoreTextFieldKt$CoreTextField$semanticsModifier$1.AnonymousClass4(z, savedStateRegistry, strConcat));
            composerImpl.updateValue(disposableSaveableStateRegistry);
            objNextSlot4 = disposableSaveableStateRegistry;
        }
        composerImpl.end(false);
        DisposableSaveableStateRegistry disposableSaveableStateRegistry2 = (DisposableSaveableStateRegistry) objNextSlot4;
        UnsignedKt.DisposableEffect(Unit.INSTANCE, new Clash.AnonymousClass1.C00151.C00161(3, disposableSaveableStateRegistry2), composerImpl);
        Configuration configuration = (Configuration) mutableState.getValue();
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -485908294, -492369756);
        if (objM0m == artificialStackFrames) {
            objM0m = new ImageVectorCache();
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        final ImageVectorCache imageVectorCache = (ImageVectorCache) objM0m;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot5 = composerImpl.nextSlot();
        Object obj = objNextSlot5;
        if (objNextSlot5 == artificialStackFrames) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            composerImpl.updateValue(configuration2);
            obj = configuration2;
        }
        composerImpl.end(false);
        final Configuration configuration3 = (Configuration) obj;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot6 = composerImpl.nextSlot();
        if (objNextSlot6 == artificialStackFrames) {
            objNextSlot6 = new ComponentCallbacks2() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration configuration4) {
                    Configuration configuration5 = configuration3;
                    configuration5.updateFrom(configuration4);
                    Iterator it = imageVectorCache.map.entrySet().iterator();
                    while (it.hasNext()) {
                        _BOUNDARY$$ExternalSyntheticOutline0.m(((WeakReference) ((Map.Entry) it.next()).getValue()).get());
                        it.remove();
                    }
                    configuration5.setTo(configuration4);
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                    imageVectorCache.map.clear();
                }

                @Override // android.content.ComponentCallbacks2
                public final void onTrimMemory(int i3) {
                    imageVectorCache.map.clear();
                }
            };
            composerImpl.updateValue(objNextSlot6);
        }
        composerImpl.end(false);
        UnsignedKt.DisposableEffect(imageVectorCache, new WrappedComposition.AnonymousClass1(context, 1, (AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) objNextSlot6), composerImpl);
        composerImpl.end(false);
        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{LocalConfiguration.provides((Configuration) mutableState.getValue()), LocalContext.provides(context), LocalLifecycleOwner.provides(viewTreeOwners.lifecycleOwner), LocalSavedStateRegistryOwner.provides(savedStateRegistryOwner), SaveableStateRegistryKt.LocalSaveableStateRegistry.provides(disposableSaveableStateRegistry2), LocalView.provides(androidComposeView.getView()), LocalImageVectorCache.provides(imageVectorCache)}, Okio.composableLambda(composerImpl, 1471621628, new NavigationRailKt$NavigationRail$1(androidComposeView, androidUriHandler, function2, i, 9)), composerImpl, 56);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(androidComposeView, function2, i, 13);
    }

    public static final void access$noLocalProvidedFor(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
