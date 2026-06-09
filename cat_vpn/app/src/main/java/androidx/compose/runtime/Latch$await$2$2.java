package androidx.compose.runtime;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.compose.foundation.FocusableKt$focusable$2;
import androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue;
import androidx.compose.foundation.gestures.ContentInViewModifier;
import androidx.compose.foundation.layout.InsetsListener;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyListPositionedItem;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.relocation.BringIntoViewRequesterModifier;
import androidx.compose.foundation.text.TextController;
import androidx.compose.foundation.text.TextController$coreModifiers$1;
import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SimpleGraphicsLayerModifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.core.view.ViewCompat;
import com.github.kr328.clash.app.vm.ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes.dex */
public final class Latch$await$2$2 extends Lambda implements Function1 {
    public final /* synthetic */ Object $co;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Latch$await$2$2(Object obj, int i, Object obj2) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = obj;
        this.$co = obj2;
    }

    public final DisposableEffectResult invoke() {
        int i = this.$r8$classId;
        Object obj = this.$co;
        Object obj2 = this.this$0;
        switch (i) {
            case 9:
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) obj2;
                View view = (View) obj;
                if (windowInsetsHolder.accessCount == 0) {
                    int i2 = ViewCompat.$r8$clinit;
                    InsetsListener insetsListener = windowInsetsHolder.insetsListener;
                    ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, insetsListener);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(insetsListener);
                    ViewCompat.setWindowInsetsAnimationCallback(view, insetsListener);
                }
                windowInsetsHolder.accessCount++;
                return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(windowInsetsHolder, 5, view);
            case 12:
                LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) obj2;
                lazySaveableStateHolder.previouslyComposedKeys.remove(obj);
                return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(lazySaveableStateHolder, 6, obj);
            default:
                BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) obj2;
                BringIntoViewRequesterModifier bringIntoViewRequesterModifier = (BringIntoViewRequesterModifier) obj;
                ((BringIntoViewRequesterImpl) bringIntoViewRequester).modifiers.add(bringIntoViewRequesterModifier);
                return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(bringIntoViewRequester, 7, bringIntoViewRequesterModifier);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean m164invokeZmokQxo(android.view.KeyEvent r9) {
        /*
            r8 = this;
            int r0 = r8.$r8$classId
            java.lang.Object r1 = r8.$co
            r2 = 1
            r3 = 4
            r4 = 0
            java.lang.Object r5 = r8.this$0
            switch(r0) {
                case 15: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L3a
        Ld:
            androidx.compose.foundation.text.TextFieldState r5 = (androidx.compose.foundation.text.TextFieldState) r5
            androidx.compose.foundation.text.HandleState r0 = r5.getHandleState()
            androidx.compose.foundation.text.HandleState r5 = androidx.compose.foundation.text.HandleState.Selection
            if (r0 != r5) goto L34
            int r0 = r9.getKeyCode()
            if (r0 != r3) goto L2a
            int r9 = okio.Okio.m614getTypeZmokQxo(r9)
            if (r9 != r2) goto L25
            r9 = r2
            goto L26
        L25:
            r9 = r4
        L26:
            if (r9 == 0) goto L2a
            r9 = r2
            goto L2b
        L2a:
            r9 = r4
        L2b:
            if (r9 == 0) goto L34
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r1 = (androidx.compose.foundation.text.selection.TextFieldSelectionManager) r1
            r9 = 0
            r1.m95deselect_kEHs6E$foundation_release(r9)
            goto L35
        L34:
            r2 = r4
        L35:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r2)
            return r9
        L3a:
            android.view.InputDevice r0 = r9.getDevice()
            if (r0 != 0) goto L41
            goto L5a
        L41:
            int r6 = r0.getKeyboardType()
            r7 = 2
            if (r6 != r7) goto L4f
            boolean r0 = r0.isVirtual()
            if (r0 == 0) goto L4f
            goto L5a
        L4f:
            int r0 = okio.Okio.m614getTypeZmokQxo(r9)
            if (r0 != r7) goto L57
            r0 = r2
            goto L58
        L57:
            r0 = r4
        L58:
            if (r0 != 0) goto L5d
        L5a:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            goto L98
        L5d:
            long r6 = okio.Okio.m613getKeyZmokQxo(r9)
            r9 = 32
            long r6 = r6 >> r9
            int r9 = (int) r6
            switch(r9) {
                case 19: goto L8b;
                case 20: goto L87;
                case 21: goto L83;
                case 22: goto L80;
                case 23: goto L6a;
                default: goto L68;
            }
        L68:
            r2 = r4
            goto L94
        L6a:
            androidx.compose.foundation.text.TextFieldState r1 = (androidx.compose.foundation.text.TextFieldState) r1
            androidx.compose.ui.text.input.TextInputSession r9 = r1.inputSession
            if (r9 == 0) goto L94
            boolean r0 = r9.isOpen()
            if (r0 == 0) goto L94
            androidx.compose.ui.text.input.PlatformTextInputService r9 = r9.platformTextInputService
            androidx.compose.ui.text.input.TextInputServiceAndroid r9 = (androidx.compose.ui.text.input.TextInputServiceAndroid) r9
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.ShowKeyboard
            r9.sendInputCommand(r0)
            goto L94
        L80:
            androidx.compose.ui.focus.FocusOwner r5 = (androidx.compose.ui.focus.FocusOwner) r5
            goto L8e
        L83:
            androidx.compose.ui.focus.FocusOwner r5 = (androidx.compose.ui.focus.FocusOwner) r5
            r3 = 3
            goto L8e
        L87:
            androidx.compose.ui.focus.FocusOwner r5 = (androidx.compose.ui.focus.FocusOwner) r5
            r3 = 6
            goto L8e
        L8b:
            androidx.compose.ui.focus.FocusOwner r5 = (androidx.compose.ui.focus.FocusOwner) r5
            r3 = 5
        L8e:
            androidx.compose.ui.focus.FocusOwnerImpl r5 = (androidx.compose.ui.focus.FocusOwnerImpl) r5
            boolean r2 = r5.m195moveFocus3ESFkO8(r3)
        L94:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r2)
        L98:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Latch$await$2$2.m164invokeZmokQxo(android.view.KeyEvent):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010c  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Latch$await$2$2.invoke(java.lang.Object):java.lang.Object");
    }

    public final void invoke(ContentDrawScope contentDrawScope) {
        int i = this.$r8$classId;
        Object obj = this.this$0;
        switch (i) {
            case 2:
                ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                throw null;
            default:
                ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                DrawScope.m313drawPathGBMwjPU$default(contentDrawScope, (Path) obj, (Brush) this.$co, 0.0f, null, 60);
                return;
        }
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        int i = this.$r8$classId;
        Object obj = this.$co;
        Object obj2 = this.this$0;
        switch (i) {
            case 10:
                List list = (List) obj2;
                LazyListPositionedItem lazyListPositionedItem = (LazyListPositionedItem) obj;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    LazyListPositionedItem lazyListPositionedItem2 = (LazyListPositionedItem) list.get(i2);
                    if (lazyListPositionedItem2 != lazyListPositionedItem) {
                        lazyListPositionedItem2.place(placementScope);
                    }
                }
                if (lazyListPositionedItem != null) {
                    lazyListPositionedItem.place(placementScope);
                }
                break;
            case 22:
                Placeable.PlacementScope.placeWithLayer$default(placementScope, (Placeable) obj2, 0, 0, ((BlockGraphicsLayerModifier) obj).layerBlock, 4);
                break;
            default:
                Placeable.PlacementScope.placeWithLayer$default(placementScope, (Placeable) obj2, 0, 0, ((SimpleGraphicsLayerModifier) obj).layerBlock, 4);
                break;
        }
    }

    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        int i = this.$r8$classId;
        Object obj = this.$co;
        Object obj2 = this.this$0;
        switch (i) {
            case 4:
                MutableState mutableState = (MutableState) obj2;
                boolean zInvoke$lambda$2 = FocusableKt$focusable$2.invoke$lambda$2(mutableState);
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Focused;
                KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[4];
                semanticsPropertyKey.setValue(semanticsPropertyReceiver, Boolean.valueOf(zInvoke$lambda$2));
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) semanticsPropertyReceiver;
                semanticsConfiguration.set(SemanticsActions.RequestFocus, new AccessibilityAction(null, new NodeCoordinator.AnonymousClass1((FocusRequester) obj, 2, mutableState)));
                break;
            default:
                KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsConfiguration semanticsConfiguration2 = (SemanticsConfiguration) semanticsPropertyReceiver;
                semanticsConfiguration2.set(SemanticsProperties.Text, Collections.singletonList((AnnotatedString) obj2));
                semanticsConfiguration2.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, new TextController$coreModifiers$1((TextController) obj, 1)));
                break;
        }
    }

    public final void invoke(Throwable th) {
        Throwable th2 = null;
        switch (this.$r8$classId) {
            case 0:
                Latch latch = (Latch) this.this$0;
                Object obj = latch.lock;
                CancellableContinuation cancellableContinuation = (CancellableContinuation) this.$co;
                synchronized (obj) {
                    ((List) latch.awaiters).remove(cancellableContinuation);
                }
                return;
            case 6:
                ((BringIntoViewRequestPriorityQueue) this.this$0).requests.remove((ContentInViewModifier.Request) this.$co);
                return;
            case 19:
                BroadcastFrameClock broadcastFrameClock = (BroadcastFrameClock) this.this$0;
                Object obj2 = broadcastFrameClock.lock;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.$co;
                synchronized (obj2) {
                    List list = broadcastFrameClock.awaiters;
                    Object obj3 = ref$ObjectRef.element;
                    if (obj3 == null) {
                        UnsignedKt.throwUninitializedPropertyAccessException("awaiter");
                        throw null;
                    }
                    list.remove((BroadcastFrameClock.FrameAwaiter) obj3);
                }
                return;
            default:
                Recomposer recomposer = (Recomposer) this.this$0;
                Object obj4 = recomposer.stateLock;
                Throwable th3 = (Throwable) this.$co;
                synchronized (obj4) {
                    if (th3 == null) {
                        recomposer.closeCause = th2;
                        recomposer._state.setValue(Recomposer.State.ShutDown);
                    } else {
                        if (th != null) {
                            if (!(!(th instanceof CancellationException))) {
                                th = null;
                            }
                            if (th != null) {
                                UnsignedKt.addSuppressed(th3, th);
                            }
                        }
                        th2 = th3;
                        recomposer.closeCause = th2;
                        recomposer._state.setValue(Recomposer.State.ShutDown);
                    }
                }
                return;
        }
    }
}
