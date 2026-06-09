package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.github.kr328.clash.MainActivity$onCreate$2$1$onBackPressedCallback$1;
import com.github.kr328.clash.NotifierReceiver$$ExternalSyntheticApiModelOutline0;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public boolean backInvokedCallbackRegistered;
    public final Runnable fallbackOnBackPressed;
    public OnBackInvokedDispatcher invokedDispatcher;
    public final OnBackInvokedCallback onBackInvokedCallback;
    public final ArrayDeque onBackPressedCallbacks = new ArrayDeque();

    public final class Api33Impl {
        public static final Api33Impl INSTANCE = new Api33Impl();

        public final OnBackInvokedCallback createOnBackInvokedCallback(final Function0 function0) {
            return new OnBackInvokedCallback() { // from class: androidx.activity.OnBackPressedDispatcher$Api33Impl$$ExternalSyntheticLambda4
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    function0.invoke();
                }
            };
        }

        public final void registerOnBackInvokedCallback(Object obj, int i, Object obj2) {
            NotifierReceiver$$ExternalSyntheticApiModelOutline0.m514m(obj).registerOnBackInvokedCallback(i, NotifierReceiver$$ExternalSyntheticApiModelOutline0.m(obj2));
        }

        public final void unregisterOnBackInvokedCallback(Object obj, Object obj2) {
            NotifierReceiver$$ExternalSyntheticApiModelOutline0.m514m(obj).unregisterOnBackInvokedCallback(NotifierReceiver$$ExternalSyntheticApiModelOutline0.m(obj2));
        }
    }

    final class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {
        @Override // androidx.activity.Cancellable
        public final void cancel() {
            throw null;
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                throw null;
            }
            if (event != Lifecycle.Event.ON_STOP && event == Lifecycle.Event.ON_DESTROY) {
                throw null;
            }
        }
    }

    public final class OnBackPressedCancellable implements Cancellable {
        public final MainActivity$onCreate$2$1$onBackPressedCallback$1 onBackPressedCallback;

        public OnBackPressedCancellable(MainActivity$onCreate$2$1$onBackPressedCallback$1 mainActivity$onCreate$2$1$onBackPressedCallback$1) {
            this.onBackPressedCallback = mainActivity$onCreate$2$1$onBackPressedCallback$1;
        }

        @Override // androidx.activity.Cancellable
        public final void cancel() {
            OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
            ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
            MainActivity$onCreate$2$1$onBackPressedCallback$1 mainActivity$onCreate$2$1$onBackPressedCallback$1 = this.onBackPressedCallback;
            arrayDeque.remove(mainActivity$onCreate$2$1$onBackPressedCallback$1);
            mainActivity$onCreate$2$1$onBackPressedCallback$1.cancellables.remove(this);
            if (Build.VERSION.SDK_INT >= 33) {
                onBackPressedDispatcher.updateBackInvokedCallbackState$activity_release();
            }
        }
    }

    public OnBackPressedDispatcher(ComponentActivity.AnonymousClass1 anonymousClass1) {
        this.fallbackOnBackPressed = anonymousClass1;
        if (Build.VERSION.SDK_INT >= 33) {
            final int i = 0;
            new Function0(this) { // from class: androidx.activity.OnBackPressedDispatcher.1
                public final /* synthetic */ OnBackPressedDispatcher this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit = Unit.INSTANCE;
                    OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                    int i2 = i;
                    switch (i2) {
                        case 0:
                            switch (i2) {
                                case 0:
                                    onBackPressedDispatcher.updateBackInvokedCallbackState$activity_release();
                                    break;
                                default:
                                    onBackPressedDispatcher.onBackPressed();
                                    break;
                            }
                            break;
                        default:
                            switch (i2) {
                                case 0:
                                    onBackPressedDispatcher.updateBackInvokedCallbackState$activity_release();
                                    break;
                                default:
                                    onBackPressedDispatcher.onBackPressed();
                                    break;
                            }
                            break;
                    }
                    return unit;
                }
            };
            final int i2 = 1;
            this.onBackInvokedCallback = Api33Impl.INSTANCE.createOnBackInvokedCallback(new Function0(this) { // from class: androidx.activity.OnBackPressedDispatcher.1
                public final /* synthetic */ OnBackPressedDispatcher this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit = Unit.INSTANCE;
                    OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                    int i22 = i2;
                    switch (i22) {
                        case 0:
                            switch (i22) {
                                case 0:
                                    onBackPressedDispatcher.updateBackInvokedCallbackState$activity_release();
                                    break;
                                default:
                                    onBackPressedDispatcher.onBackPressed();
                                    break;
                            }
                            break;
                        default:
                            switch (i22) {
                                case 0:
                                    onBackPressedDispatcher.updateBackInvokedCallbackState$activity_release();
                                    break;
                                default:
                                    onBackPressedDispatcher.onBackPressed();
                                    break;
                            }
                            break;
                    }
                    return unit;
                }
            });
        }
    }

    public final void onBackPressed() {
        Object objPrevious;
        ArrayDeque arrayDeque = this.onBackPressedCallbacks;
        ListIterator listIterator = arrayDeque.listIterator(arrayDeque.getSize());
        if (listIterator.hasPrevious()) {
            objPrevious = listIterator.previous();
            ((MainActivity$onCreate$2$1$onBackPressedCallback$1) objPrevious).getClass();
        } else {
            objPrevious = null;
        }
        MainActivity$onCreate$2$1$onBackPressedCallback$1 mainActivity$onCreate$2$1$onBackPressedCallback$1 = (MainActivity$onCreate$2$1$onBackPressedCallback$1) objPrevious;
        if (mainActivity$onCreate$2$1$onBackPressedCallback$1 != null) {
            mainActivity$onCreate$2$1$onBackPressedCallback$1.$onBackPressedHandler.dispatch();
            return;
        }
        Runnable runnable = this.fallbackOnBackPressed;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateBackInvokedCallbackState$activity_release() {
        /*
            r7 = this;
            kotlin.collections.ArrayDeque r0 = r7.onBackPressedCallbacks
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Lf
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lf
            goto L24
        Lf:
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r0 = r0.next()
            com.github.kr328.clash.MainActivity$onCreate$2$1$onBackPressedCallback$1 r0 = (com.github.kr328.clash.MainActivity$onCreate$2$1$onBackPressedCallback$1) r0
            r0.getClass()
            r0 = r2
            goto L25
        L24:
            r0 = r3
        L25:
            android.window.OnBackInvokedDispatcher r1 = r7.invokedDispatcher
            if (r1 == 0) goto L46
            android.window.OnBackInvokedCallback r4 = r7.onBackInvokedCallback
            if (r4 == 0) goto L46
            androidx.activity.OnBackPressedDispatcher$Api33Impl r5 = androidx.activity.OnBackPressedDispatcher.Api33Impl.INSTANCE
            if (r0 == 0) goto L3b
            boolean r6 = r7.backInvokedCallbackRegistered
            if (r6 != 0) goto L3b
            r5.registerOnBackInvokedCallback(r1, r3, r4)
            r7.backInvokedCallbackRegistered = r2
            goto L46
        L3b:
            if (r0 != 0) goto L46
            boolean r0 = r7.backInvokedCallbackRegistered
            if (r0 == 0) goto L46
            r5.unregisterOnBackInvokedCallback(r1, r4)
            r7.backInvokedCallbackRegistered = r3
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.OnBackPressedDispatcher.updateBackInvokedCallbackState$activity_release():void");
    }
}
