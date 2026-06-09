package androidx.compose.ui.platform;

import android.content.Context;
import android.view.Choreographer;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.vm.ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
final class WrappedComposition implements Composition, LifecycleEventObserver {
    public Lifecycle addedToLifecycle;
    public boolean disposed;
    public Function2 lastContent = ComposableSingletons$Wrapper_androidKt.f7lambda1;
    public final Composition original;
    public final AndroidComposeView owner;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ Object $content;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, int i, Object obj2) {
            super(1);
            this.$r8$classId = i;
            this.this$0 = obj;
            this.$content = obj2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            Object obj2 = this.$content;
            Object obj3 = this.this$0;
            switch (i) {
                case 0:
                    AndroidComposeView.ViewTreeOwners viewTreeOwners = (AndroidComposeView.ViewTreeOwners) obj;
                    WrappedComposition wrappedComposition = (WrappedComposition) obj3;
                    if (!wrappedComposition.disposed) {
                        LifecycleRegistry lifecycle = viewTreeOwners.lifecycleOwner.getLifecycle();
                        Function2 function2 = (Function2) obj2;
                        wrappedComposition.lastContent = function2;
                        if (wrappedComposition.addedToLifecycle == null) {
                            wrappedComposition.addedToLifecycle = lifecycle;
                            lifecycle.addObserver(wrappedComposition);
                        } else {
                            int i2 = 0;
                            if (lifecycle.state.compareTo(Lifecycle.State.CREATED) >= 0) {
                                wrappedComposition.original.setContent(Okio.composableLambdaInstance(new C00131(wrappedComposition, function2, i2), true, -2000640158));
                            }
                        }
                    }
                    return unit;
                case 1:
                    Context context = (Context) obj3;
                    AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 = (AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) obj2;
                    context.getApplicationContext().registerComponentCallbacks(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1);
                    return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(context, 8, androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1);
                case 2:
                    invoke((Throwable) obj);
                    return unit;
                default:
                    invoke((Throwable) obj);
                    return unit;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00131 extends Lambda implements Function2 {
            public final /* synthetic */ Function2 $content;
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ WrappedComposition this$0;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C00141 extends SuspendLambda implements Function2 {
                public int label;
                public final /* synthetic */ WrappedComposition this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00141(WrappedComposition wrappedComposition, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = wrappedComposition;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00141(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00141) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    Unit unit = Unit.INSTANCE;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        AndroidComposeView androidComposeView = this.this$0.owner;
                        this.label = 1;
                        Object objBoundsUpdatesEventLoop = androidComposeView.accessibilityDelegate.boundsUpdatesEventLoop(this);
                        if (objBoundsUpdatesEventLoop != coroutineSingletons) {
                            objBoundsUpdatesEventLoop = unit;
                        }
                        if (objBoundsUpdatesEventLoop == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ C00131(WrappedComposition wrappedComposition, Function2 function2, int i) {
                super(2);
                this.$r8$classId = i;
                this.this$0 = wrappedComposition;
                this.$content = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                Unit unit = Unit.INSTANCE;
                switch (this.$r8$classId) {
                    case 0:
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
                Function2 function2 = this.$content;
                WrappedComposition wrappedComposition = this.this$0;
                switch (i2) {
                    case 0:
                        if ((i & 11) == 2) {
                            ComposerImpl composerImpl = (ComposerImpl) composer;
                            if (composerImpl.getSkipping()) {
                                composerImpl.skipToGroupEnd();
                            }
                        }
                        Object tag = wrappedComposition.owner.getTag(R.id.inspection_slot_table_set);
                        int i3 = 1;
                        Set set = (tag instanceof Set) && (!(tag instanceof KMappedMarker) || (tag instanceof KMutableSet)) ? (Set) tag : null;
                        AndroidComposeView androidComposeView = wrappedComposition.owner;
                        if (set == null) {
                            Object parent = androidComposeView.getParent();
                            View view = parent instanceof View ? (View) parent : null;
                            Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                            set = (tag2 instanceof Set) && (!(tag2 instanceof KMappedMarker) || (tag2 instanceof KMutableSet)) ? (Set) tag2 : null;
                        }
                        if (set != null) {
                            ComposerImpl composerImpl2 = (ComposerImpl) composer;
                            set.add(composerImpl2.slotTable);
                            composerImpl2.forceRecomposeScopes = true;
                        }
                        UnsignedKt.LaunchedEffect(androidComposeView, new C00141(wrappedComposition, null), composer);
                        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{InspectionTablesKt.LocalInspectionTables.provides(set)}, Okio.composableLambda(composer, -1193460702, new C00131(wrappedComposition, function2, i3)), composer, 56);
                        break;
                    default:
                        if ((i & 11) == 2) {
                            ComposerImpl composerImpl3 = (ComposerImpl) composer;
                            if (composerImpl3.getSkipping()) {
                                composerImpl3.skipToGroupEnd();
                            }
                        }
                        AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(wrappedComposition.owner, function2, composer, 8);
                        break;
                }
            }
        }

        public final void invoke(Throwable th) {
            switch (this.$r8$classId) {
                case 2:
                    AndroidUiDispatcher androidUiDispatcher = (AndroidUiDispatcher) this.this$0;
                    Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) this.$content;
                    synchronized (androidUiDispatcher.lock) {
                        androidUiDispatcher.toRunOnFrame.remove(frameCallback);
                    }
                    return;
                default:
                    ((AndroidUiFrameClock) this.this$0).choreographer.removeFrameCallback((Choreographer.FrameCallback) this.$content);
                    return;
            }
        }
    }

    public WrappedComposition(AndroidComposeView androidComposeView, CompositionImpl compositionImpl) {
        this.owner = androidComposeView;
        this.original = compositionImpl;
    }

    @Override // androidx.compose.runtime.Composition
    public final void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.owner.getView().setTag(R.id.wrapped_composition_tag, null);
            Lifecycle lifecycle = this.addedToLifecycle;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
        }
        this.original.dispose();
    }

    @Override // androidx.compose.runtime.Composition
    public final boolean getHasInvalidations() {
        return this.original.getHasInvalidations();
    }

    @Override // androidx.compose.runtime.Composition
    public final boolean isDisposed() {
        return this.original.isDisposed();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dispose();
        } else {
            if (event != Lifecycle.Event.ON_CREATE || this.disposed) {
                return;
            }
            setContent(this.lastContent);
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final void setContent(Function2 function2) {
        this.owner.setOnViewTreeOwnersAvailable(new AnonymousClass1(this, 0, function2));
    }
}
