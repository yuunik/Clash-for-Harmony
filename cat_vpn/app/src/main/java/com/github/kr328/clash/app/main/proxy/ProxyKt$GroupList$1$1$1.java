package com.github.kr328.clash.app.main.proxy;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.IntSize;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.DropSequence;
import kotlin.sequences.DropTakeSequence;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyKt$GroupList$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LayoutHints $hints;
    public final /* synthetic */ int $it;
    public final /* synthetic */ UIViewModel $model;
    public final /* synthetic */ ProxyListLayoutState $state;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyKt$GroupList$1$1$1(ProxyListLayoutState proxyListLayoutState, UIViewModel uIViewModel, LayoutHints layoutHints, int i, Continuation continuation) {
        super(2, continuation);
        this.$state = proxyListLayoutState;
        this.$model = uIViewModel;
        this.$hints = layoutHints;
        this.$it = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ProxyKt$GroupList$1$1$1(this.$state, this.$model, this.$hints, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ProxyKt$GroupList$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        Unit unit = Unit.INSTANCE;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            UIViewModel uIViewModel = this.$model;
            Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(uIViewModel.getGroups());
            int i3 = this.$it;
            if (!(i3 >= 0)) {
                throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Requested element count ", i3, " is less than zero.").toString());
            }
            int i4 = 0;
            for (DataViewModel.Group group : i3 == 0 ? EmptySequence.INSTANCE : sequenceAsSequence instanceof DropTakeSequence ? ((DropTakeSequence) sequenceAsSequence).take(i3) : new DropSequence(sequenceAsSequence, i3, 1)) {
                LayoutHints layoutHints = this.$hints;
                int iM468getHeightimpl = IntSize.m468getHeightimpl(layoutHints.headerSize);
                if (uIViewModel.isVisible(group)) {
                    int iM468getHeightimpl2 = IntSize.m468getHeightimpl(layoutHints.itemSize);
                    int size = group.getProxies().size();
                    int i5 = layoutHints.cells;
                    int i6 = size / i5;
                    if (i5 * i6 != size) {
                        i6++;
                    }
                    i = i6 * iM468getHeightimpl2;
                } else {
                    i = 0;
                }
                i4 += iM468getHeightimpl + i;
            }
            ProxyListLayoutState proxyListLayoutState = this.$state;
            Object objAnimateScrollBy = _UtilKt.animateScrollBy(proxyListLayoutState, proxyListLayoutState.getOffset() - i4, Okio.spring$default(0.0f, null, 7), this);
            if (objAnimateScrollBy != coroutineSingletons) {
                objAnimateScrollBy = unit;
            }
            if (objAnimateScrollBy == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
