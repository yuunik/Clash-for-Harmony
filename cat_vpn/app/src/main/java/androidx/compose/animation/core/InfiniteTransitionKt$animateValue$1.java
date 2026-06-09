package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.LazyListScopeImpl;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.State;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.main.settings.ViewModel;
import com.github.kr328.clash.app.util.MutableStateSet;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final class InfiniteTransitionKt$animateValue$1 extends Lambda implements Function0 {
    public final /* synthetic */ Object $animationSpec;
    public final /* synthetic */ Object $initialValue;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $targetValue;
    public final /* synthetic */ Object $transitionAnimation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteTransitionKt$animateValue$1(Object obj, InfiniteTransition.TransitionAnimationState transitionAnimationState, Object obj2, InfiniteRepeatableSpec infiniteRepeatableSpec) {
        super(0);
        this.$r8$classId = 0;
        this.$initialValue = obj;
        this.$transitionAnimation = transitionAnimationState;
        this.$targetValue = obj2;
        this.$animationSpec = infiniteRepeatableSpec;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m6invoke();
                return unit;
            case 1:
                LazyListScopeImpl lazyListScopeImpl = new LazyListScopeImpl();
                ((Function1) ((State) this.$initialValue).getValue()).invoke(lazyListScopeImpl);
                return new LazyListItemProviderImpl(lazyListScopeImpl.intervals, (IntRange) ((State) this.$targetValue).getValue(), (LazyItemScopeImpl) this.$transitionAnimation, (LazyListState) this.$animationSpec);
            case 2:
                m6invoke();
                return unit;
            default:
                m6invoke();
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InfiniteTransitionKt$animateValue$1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.$r8$classId = i;
        this.$initialValue = obj;
        this.$targetValue = obj2;
        this.$transitionAnimation = obj3;
        this.$animationSpec = obj4;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m6invoke() {
        int i = this.$r8$classId;
        Object obj = this.$targetValue;
        Object obj2 = this.$animationSpec;
        Object obj3 = this.$initialValue;
        Object obj4 = this.$transitionAnimation;
        switch (i) {
            case 0:
                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) obj4;
                if (UnsignedKt.areEqual(obj3, transitionAnimationState.initialValue) && UnsignedKt.areEqual(obj, transitionAnimationState.targetValue)) {
                    return;
                }
                transitionAnimationState.initialValue = obj3;
                transitionAnimationState.targetValue = obj;
                transitionAnimationState.animation = new TargetBasedAnimation((InfiniteRepeatableSpec) obj2, transitionAnimationState.typeConverter, obj3, obj);
                InfiniteTransition.this.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
                transitionAnimationState.isFinished = false;
                transitionAnimationState.startOnTheNextFrame = true;
                return;
            case 1:
            default:
                Listeners$Listener.Config.VPN vpn = (Listeners$Listener.Config.VPN) ((Listeners$Listener.Config) obj);
                Listeners$Listener.Config.VPN.AccessControlConfig accessControlConfig = vpn.accessControl;
                List list = CollectionsKt___CollectionsKt.toList((MutableStateSet) obj4);
                Listeners$Listener.Config.VPN.AccessControlConfig.Mode mode = accessControlConfig.mode;
                Listeners$Listener.Config.VPN.AccessControlConfig.Companion companion = Listeners$Listener.Config.VPN.AccessControlConfig.Companion;
                accessControlConfig.getClass();
                ((ViewModel) obj3).setListenerConfig(Listeners$Listener.Config.VPN.copy$default(vpn, false, null, null, new Listeners$Listener.Config.VPN.AccessControlConfig(mode, list), 7));
                ((MutableState) obj2).setValue(Boolean.FALSE);
                return;
            case 2:
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                List list2 = (List) obj;
                SlotReader slotReader = (SlotReader) obj4;
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) obj2;
                List list3 = composerImpl.changes;
                try {
                    composerImpl.changes = list2;
                    SlotReader slotReader2 = composerImpl.reader;
                    int[] iArr = composerImpl.nodeCountOverrides;
                    composerImpl.nodeCountOverrides = null;
                    try {
                        composerImpl.reader = slotReader;
                        movableContentStateReference.getClass();
                        movableContentStateReference.getClass();
                        movableContentStateReference.getClass();
                        ComposerImpl.access$invokeMovableContentLambda(composerImpl, null, null);
                        return;
                    } finally {
                        composerImpl.reader = slotReader2;
                        composerImpl.nodeCountOverrides = iArr;
                    }
                } finally {
                    composerImpl.changes = list3;
                }
        }
    }
}
