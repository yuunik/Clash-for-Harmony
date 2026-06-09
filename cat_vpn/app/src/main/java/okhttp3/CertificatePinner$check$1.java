package okhttp3;

import androidx.compose.foundation.gestures.ContentInViewModifier;
import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.grid.LazyGridScopeImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.foundation.relocation.BringIntoViewResponderModifier;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Proxies$Type;
import com.github.kr328.clash.app.main.overview.ListenersKt$Listener$8$2$1$1;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.main.profiles.creator.CreateFieldsKt$CreateFilePicker$1$1$1;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel$select$1;
import com.github.kr328.clash.app.shell.Clipboard;
import com.github.kr328.clash.app.shell.FilePicker;
import com.github.kr328.clash.compat.ShizukuState$Companion$current$1$$ExternalSyntheticLambda0;
import com.github.kr328.clash.compat.ShizukuState$Companion$current$1$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;
import okio.Utf8;
import okio._UtilKt;
import rikka.shizuku.Shizuku;
import rikka.shizuku.Shizuku$$ExternalSyntheticLambda3;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class CertificatePinner$check$1 extends Lambda implements Function0 {
    public final /* synthetic */ Object $hostname;
    public final /* synthetic */ Object $peerCertificates;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CertificatePinner$check$1(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = obj;
        this.$peerCertificates = obj2;
        this.$hostname = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        Object obj = this.$hostname;
        Object obj2 = this.this$0;
        Object obj3 = this.$peerCertificates;
        switch (i) {
            case 1:
                long j = ((Offset) ((Function1) ((State) obj3).getValue()).invoke((Density) obj2)).packedValue;
                MutableState mutableState = (MutableState) obj;
                return new Offset((ActualKt.m171isSpecifiedk4lQ0M(((Offset) mutableState.getValue()).packedValue) && ActualKt.m171isSpecifiedk4lQ0M(j)) ? Offset.m206plusMKHz9U(((Offset) mutableState.getValue()).packedValue, j) : Offset.Unspecified);
            case 2:
                LazyGridScopeImpl lazyGridScopeImpl = new LazyGridScopeImpl();
                ((Function1) ((State) obj2).getValue()).invoke(lazyGridScopeImpl);
                return new LazyGridItemProviderImpl(lazyGridScopeImpl.intervals, false, (LazyGridState) obj3, (IntRange) ((State) obj).getValue());
            case 3:
                int iIntValue = ((Number) ((Function0) obj2).invoke()).intValue();
                int iIntValue2 = ((Number) ((Function0) obj3).invoke()).intValue();
                int iIntValue3 = ((Number) ((Function0) obj).invoke()).intValue();
                int i2 = (iIntValue / iIntValue2) * iIntValue2;
                return Utf8.until(Math.max(i2 - iIntValue3, 0), i2 + iIntValue2 + iIntValue3);
            case 4:
                BringIntoViewResponderModifier bringIntoViewResponderModifier = (BringIntoViewResponderModifier) obj2;
                Rect rectAccess$bringChildIntoView$localRect = BringIntoViewResponderModifier.access$bringChildIntoView$localRect(bringIntoViewResponderModifier, (LayoutCoordinates) obj3, (Function0) obj);
                if (rectAccess$bringChildIntoView$localRect == null) {
                    return null;
                }
                BringIntoViewResponder bringIntoViewResponder = bringIntoViewResponderModifier.responder;
                if (bringIntoViewResponder == null) {
                    UnsignedKt.throwUninitializedPropertyAccessException("responder");
                    throw null;
                }
                ContentInViewModifier contentInViewModifier = (ContentInViewModifier) bringIntoViewResponder;
                if (!(!IntSize.m467equalsimpl0(contentInViewModifier.viewportSize, 0L))) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
                }
                long jM20relocationOffsetBMxPBkI = contentInViewModifier.m20relocationOffsetBMxPBkI(contentInViewModifier.viewportSize, rectAccess$bringChildIntoView$localRect);
                return rectAccess$bringChildIntoView$localRect.m210translatek4lQ0M(ActualKt.Offset(-Offset.m203getXimpl(jM20relocationOffsetBMxPBkI), -Offset.m204getYimpl(jM20relocationOffsetBMxPBkI)));
            case 5:
                m587invoke();
                return unit;
            case 6:
                return ((Saver) ((State) obj2).getValue()).save(new RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1((SaveableStateRegistry) obj), ((State) obj3).getValue());
            case 7:
                m587invoke();
                return unit;
            case 8:
                m587invoke();
                return unit;
            case 9:
                m587invoke();
                return unit;
            case 10:
                m587invoke();
                return unit;
            case 11:
                m587invoke();
                return unit;
            case 12:
                m587invoke();
                return unit;
            case 13:
                m587invoke();
                return unit;
            case 14:
                m587invoke();
                return unit;
            case 15:
                m587invoke();
                return unit;
            default:
                return invoke$4();
        }
    }

    public final List invoke$4() {
        return ((CertificatePinner) this.this$0).certificateChainCleaner.clean(((Address) this.$hostname).url.host, ((Handshake) this.$peerCertificates).peerCertificates());
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m587invoke() {
        Object obj;
        ComposerImpl composerImpl;
        int i = 0;
        switch (this.$r8$classId) {
            case 5:
                Function2 function2 = (Function2) this.this$0;
                Object obj2 = this.$peerCertificates;
                if (function2 != null) {
                    composerImpl = (ComposerImpl) obj2;
                    composerImpl.startGroup(200, Utf8.invocation);
                } else {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    composerImpl2.getClass();
                    if (composerImpl2.providersInvalid && (obj = this.$hostname) != null && !UnsignedKt.areEqual(obj, Alignment.Companion.Empty)) {
                        composerImpl2.startGroup(200, Utf8.invocation);
                        Utf8.beforeCheckcastToFunctionOfArity(2, obj);
                        composerImpl = composerImpl2;
                        function2 = (Function2) obj;
                    } else {
                        if (composerImpl2.invalidations.isEmpty()) {
                            composerImpl2.groupNodeCount = composerImpl2.reader.skipGroup() + composerImpl2.groupNodeCount;
                            return;
                        }
                        SlotReader slotReader = composerImpl2.reader;
                        int groupKey = slotReader.getGroupKey();
                        int i2 = slotReader.currentGroup;
                        Object objObjectKey = i2 < slotReader.currentEnd ? slotReader.objectKey(slotReader.groups, i2) : null;
                        Object groupAux = slotReader.getGroupAux();
                        composerImpl2.updateCompoundKeyWhenWeEnterGroup(objObjectKey, groupKey, groupAux);
                        composerImpl2.startReaderGroup(null, _UtilKt.access$isNode(slotReader.groups, slotReader.currentGroup));
                        composerImpl2.recomposeToGroupEnd();
                        slotReader.endGroup();
                        composerImpl2.updateCompoundKeyWhenWeExitGroup(objObjectKey, groupKey, groupAux);
                        return;
                    }
                }
                Utf8.beforeCheckcastToFunctionOfArity(2, function2);
                function2.invoke(composerImpl, 1);
                ((ComposerImpl) obj2).end(false);
                return;
            case 6:
            default:
                ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 shizukuState$Companion$current$1$$ExternalSyntheticLambda0 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda0) this.this$0;
                ArrayList arrayList = Shizuku.RECEIVED_LISTENERS;
                synchronized (arrayList) {
                    arrayList.removeIf(new Shizuku$$ExternalSyntheticLambda3(0, shizukuState$Companion$current$1$$ExternalSyntheticLambda0));
                    break;
                }
                ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda1 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) this.$peerCertificates;
                synchronized (arrayList) {
                    Shizuku.DEAD_LISTENERS.removeIf(new Shizuku$$ExternalSyntheticLambda3(2, shizukuState$Companion$current$1$$ExternalSyntheticLambda1));
                    break;
                }
                ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda12 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) this.$hostname;
                synchronized (arrayList) {
                    Shizuku.PERMISSION_LISTENERS.removeIf(new Shizuku$$ExternalSyntheticLambda3(3, shizukuState$Companion$current$1$$ExternalSyntheticLambda12));
                    break;
                }
                return;
            case 7:
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = (LayoutNodeLayoutDelegate.LookaheadPassDelegate) this.this$0;
                MutableVector mutableVector = LayoutNodeLayoutDelegate.this.layoutNode.get_children$ui_release();
                int i3 = mutableVector.size;
                if (i3 > 0) {
                    Object[] objArr = mutableVector.content;
                    int i4 = 0;
                    do {
                        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = ((LayoutNode) objArr[i4]).layoutDelegate.lookaheadPassDelegate;
                        lookaheadPassDelegate2.isPreviouslyPlaced = lookaheadPassDelegate2.isPlaced;
                        lookaheadPassDelegate2.isPlaced = false;
                        i4++;
                    } while (i4 < i3);
                }
                MutableVector mutableVector2 = ((LayoutNodeLayoutDelegate) this.$peerCertificates).layoutNode.get_children$ui_release();
                int i5 = mutableVector2.size;
                if (i5 > 0) {
                    Object[] objArr2 = mutableVector2.content;
                    int i6 = 0;
                    do {
                        LayoutNode layoutNode = (LayoutNode) objArr2[i6];
                        if (layoutNode.measuredByParentInLookahead == 2) {
                            layoutNode.measuredByParentInLookahead = 3;
                        }
                        i6++;
                    } while (i6 < i5);
                }
                lookaheadPassDelegate.forEachChildAlignmentLinesOwner(FocusProperties$exit$1.INSTANCE$25);
                ((LookaheadDelegate) this.$hostname).getMeasureResult$ui_release().placeChildren();
                lookaheadPassDelegate.forEachChildAlignmentLinesOwner(FocusProperties$exit$1.INSTANCE$26);
                MutableVector mutableVector3 = LayoutNodeLayoutDelegate.this.layoutNode.get_children$ui_release();
                int i7 = mutableVector3.size;
                if (i7 > 0) {
                    Object[] objArr3 = mutableVector3.content;
                    do {
                        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate3 = ((LayoutNode) objArr3[i]).layoutDelegate.lookaheadPassDelegate;
                        if (!lookaheadPassDelegate3.isPlaced) {
                            lookaheadPassDelegate3.markSubtreeNotPlaced();
                        }
                        i++;
                    } while (i < i7);
                    return;
                }
                return;
            case 8:
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = (LayoutNodeLayoutDelegate) this.this$0;
                LayoutNode layoutNode2 = layoutNodeLayoutDelegate.layoutNode;
                layoutNode2.nextChildPlaceOrder = 0;
                MutableVector mutableVector4 = layoutNode2.get_children$ui_release();
                int i8 = mutableVector4.size;
                if (i8 > 0) {
                    Object[] objArr4 = mutableVector4.content;
                    int i9 = 0;
                    do {
                        LayoutNode layoutNode3 = (LayoutNode) objArr4[i9];
                        layoutNode3.previousPlaceOrder = layoutNode3.placeOrder;
                        layoutNode3.placeOrder = Integer.MAX_VALUE;
                        if (layoutNode3.measuredByParent == 2) {
                            layoutNode3.measuredByParent = 3;
                        }
                        i9++;
                    } while (i9 < i8);
                }
                LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = (LayoutNodeLayoutDelegate.MeasurePassDelegate) this.$peerCertificates;
                measurePassDelegate.forEachChildAlignmentLinesOwner(AndroidComposeView$semanticsModifier$1.INSTANCE$1);
                ((LayoutNode) this.$hostname).nodes.innerCoordinator.getMeasureResult$ui_release().placeChildren();
                LayoutNode layoutNode4 = layoutNodeLayoutDelegate.layoutNode;
                MutableVector mutableVector5 = layoutNode4.get_children$ui_release();
                int i10 = mutableVector5.size;
                if (i10 > 0) {
                    Object[] objArr5 = mutableVector5.content;
                    do {
                        LayoutNode layoutNode5 = (LayoutNode) objArr5[i];
                        if (layoutNode5.previousPlaceOrder != layoutNode5.placeOrder) {
                            layoutNode4.onZSortedChildrenInvalidated$ui_release();
                            layoutNode4.invalidateLayer$ui_release();
                            if (layoutNode5.placeOrder == Integer.MAX_VALUE) {
                                layoutNode5.markSubtreeAsNotPlaced();
                            }
                        }
                        i++;
                    } while (i < i10);
                }
                measurePassDelegate.forEachChildAlignmentLinesOwner(AndroidComposeView$semanticsModifier$1.INSTANCE$2);
                return;
            case 9:
                AbstractComposeView abstractComposeView = (AbstractComposeView) this.this$0;
                abstractComposeView.removeOnAttachStateChangeListener((AndroidComposeViewAccessibilityDelegateCompat.AnonymousClass1) this.$peerCertificates);
                ActualKt.getPoolingContainerListenerHolder(abstractComposeView).listeners.remove((Alignment.Companion) this.$hostname);
                return;
            case 10:
                ViewModel viewModel = (ViewModel) this.this$0;
                Sui.launch$default(viewModel, null, 0, new ListenersKt$Listener$8$2$1$1((Clipboard) this.$peerCertificates, (Listeners$Listener) this.$hostname, viewModel, null), 3);
                return;
            case 11:
                Sui.launch$default((CoroutineScope) this.this$0, null, 0, new CreateFieldsKt$CreateFilePicker$1$1$1((FilePicker) this.$peerCertificates, (Function1) this.$hostname, null), 3);
                return;
            case 12:
                UIViewModel uIViewModel = (UIViewModel) this.this$0;
                DataViewModel.Group group = (DataViewModel.Group) this.$peerCertificates;
                DataViewModel.Proxy proxy = (DataViewModel.Proxy) this.$hostname;
                uIViewModel.getClass();
                if (group.type == Proxies$Type.Selector) {
                    Sui.launch$default(uIViewModel, null, 0, new UIViewModel$select$1(uIViewModel, group, proxy, null), 3);
                    return;
                }
                return;
            case 13:
                ((Function1) this.this$0).invoke(this.$peerCertificates);
                ((MutableState) this.$hostname).setValue(Boolean.FALSE);
                return;
            case 14:
                ((Function1) this.this$0).invoke(((SnapshotStateList) this.$peerCertificates).getReadable$runtime_release().list);
                ((MutableState) this.$hostname).setValue(Boolean.FALSE);
                return;
        }
    }
}
