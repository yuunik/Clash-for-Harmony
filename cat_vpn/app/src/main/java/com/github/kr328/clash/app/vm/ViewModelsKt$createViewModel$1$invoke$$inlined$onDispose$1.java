package com.github.kr328.clash.app.vm;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.relocation.BringIntoViewRequesterModifier;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1;
import androidx.core.view.ViewCompat;
import com.github.kr328.clash.app.api.API;
import com.github.kr328.clash.app.main.profiles.SessionsKt;
import com.github.kr328.clash.app.main.profiles.SessionsKt$releaseSession$1;
import com.github.kr328.clash.app.util.TaskState;
import com.github.kr328.clash.app.window.insets.InsetsController;
import com.github.kr328.clash.app.window.navigation.OnBackPressedHandlerNode;
import com.github.kr328.clash.app.window.overlays.OverlayState;
import com.github.kr328.clash.app.window.overlays.OverlaysHostState;
import java.util.ListIterator;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.builders.ListBuilder;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ Object $coroutineScope$inlined;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $ret$inlined;

    public /* synthetic */ ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.$ret$inlined = obj;
        this.$coroutineScope$inlined = obj2;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        Object next;
        Transition.TransitionAnimationState transitionAnimationState;
        int i = this.$r8$classId;
        Object obj = this.$coroutineScope$inlined;
        Object obj2 = this.$ret$inlined;
        switch (i) {
            case 0:
                ((BaseViewModel) obj2).getClass();
                UnsignedKt.cancel$default((CoroutineScope) obj);
                break;
            case 1:
                ((InfiniteTransition) obj2)._animations.remove((InfiniteTransition.TransitionAnimationState) obj);
                break;
            case 2:
                ((Transition) obj2)._transitions.remove((Transition) obj);
                break;
            case 3:
                Transition transition = (Transition) obj2;
                transition.getClass();
                Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData = (Transition.DeferredAnimation.DeferredAnimationData) ((Transition.DeferredAnimation) obj).data$delegate.getValue();
                if (deferredAnimationData != null && (transitionAnimationState = deferredAnimationData.animation) != null) {
                    transition._animations.remove(transitionAnimationState);
                    break;
                }
                break;
            case 4:
                ((Transition) obj2)._animations.remove((Transition.TransitionAnimationState) obj);
                break;
            case 5:
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj2;
                View view = (View) obj;
                int i2 = windowInsetsHolder.accessCount - 1;
                windowInsetsHolder.accessCount = i2;
                if (i2 == 0) {
                    int i3 = ViewCompat.$r8$clinit;
                    ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, null);
                    ViewCompat.setWindowInsetsAnimationCallback(view, null);
                    view.removeOnAttachStateChangeListener(windowInsetsHolder.insetsListener);
                }
                break;
            case 6:
                ((LazySaveableStateHolder) obj2).previouslyComposedKeys.add(obj);
                break;
            case 7:
                ((BringIntoViewRequesterImpl) ((BringIntoViewRequester) obj2)).modifiers.remove((BringIntoViewRequesterModifier) obj);
                break;
            case 8:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) obj);
                break;
            case 9:
                TaskState.Executed executed = (TaskState.Executed) ((TaskState) obj2);
                if (!(executed.result instanceof Result.Failure)) {
                    API api = Okio.access$ProfilesBody$lambda$0((State) obj).context.api;
                    Object obj3 = executed.result;
                    ResultKt.throwOnFailure(obj3);
                    Sui.launch$default(SessionsKt.SessionsReleaseScope, null, 0, new SessionsKt$releaseSession$1(api, (UUID) obj3, null), 3);
                }
                break;
            case 10:
                ((InsetsController) obj2).drawingUnderInsets.remove((UUID) obj);
                break;
            case 11:
                ((OnBackPressedHandlerNode) obj2).children.remove((OnBackPressedHandlerNode) obj);
                break;
            default:
                UUID uuid = (UUID) obj;
                ListIterator listIterator = ((OverlaysHostState) obj2).overlays.listIterator();
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (itr.hasNext()) {
                        next = itr.next();
                        if (UnsignedKt.areEqual(((Pair) next).first, uuid)) {
                        }
                    } else {
                        next = null;
                    }
                }
                Pair pair = (Pair) next;
                OverlayState overlayState = pair != null ? (OverlayState) pair.second : null;
                if (overlayState != null) {
                    overlayState.removing$delegate.setValue(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
