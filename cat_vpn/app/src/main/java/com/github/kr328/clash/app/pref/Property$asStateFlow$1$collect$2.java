package com.github.kr328.clash.app.pref;

import android.content.SharedPreferences;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.startup.StartupException;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.Store;
import com.github.kr328.clash.app.pref.Property;
import com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$2$1$listener$1;
import com.github.kr328.clash.app.util.FlowsKt$unwrap$1;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1;
import kotlinx.coroutines.flow.SharingConfig;
import kotlinx.coroutines.flow.StateFlow;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Property$asStateFlow$1$collect$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ FlowCollector $collector;
    public final /* synthetic */ StoreProvider $provider;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FlowsKt$unwrap$1 this$0;
    public final /* synthetic */ Property this$1;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ StoreProvider $provider;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ FlowsKt$unwrap$1 this$0;
        public final /* synthetic */ Property this$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlowsKt$unwrap$1 flowsKt$unwrap$1, StoreProvider storeProvider, Property property, Continuation continuation) {
            super(2, continuation);
            this.this$0 = flowsKt$unwrap$1;
            this.$provider = storeProvider;
            this.this$1 = property;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$provider, this.this$1, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope2 = (ProducerScope) this.L$0;
                Object value = this.this$0.getValue();
                this.L$0 = producerScope2;
                this.label = 1;
                ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope2;
                if (producerCoroutine.send(value, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                producerScope = producerCoroutine;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final Property$asStateFlow$1$collect$2$1$listener$1 property$asStateFlow$1$collect$2$1$listener$1 = new Property$asStateFlow$1$collect$2$1$listener$1(this.this$1, producerScope, this.this$0);
            Store store = (Store) this.$provider;
            store.getClass();
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.github.kr328.clash.Store$$ExternalSyntheticLambda0
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    Property$asStateFlow$1$collect$2$1$listener$1 property$asStateFlow$1$collect$2$1$listener$12 = property$asStateFlow$1$collect$2$1$listener$1;
                    Property property = property$asStateFlow$1$collect$2$1$listener$12.this$0;
                    if (UnsignedKt.areEqual(property.key, str)) {
                        ArrayList arrayList = Logger.providers;
                        FlowsKt$unwrap$1 flowsKt$unwrap$1 = property$asStateFlow$1$collect$2$1$listener$12.this$1;
                        Logger.debug$default("Property", "Value changed", null, new MainActivity.AnonymousClass2.AnonymousClass1(property, 15, flowsKt$unwrap$1), 4);
                        Utf8.trySendBlocking(property$asStateFlow$1$collect$2$1$listener$12.$$this$callbackFlow, flowsKt$unwrap$1.getValue());
                    }
                }
            };
            synchronized (store.listeners) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = (SharedPreferences.OnSharedPreferenceChangeListener) store.listeners.put(property$asStateFlow$1$collect$2$1$listener$1, onSharedPreferenceChangeListener);
                if (onSharedPreferenceChangeListener2 != null) {
                    store.sp.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                }
                store.sp.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
            NodeCoordinator.AnonymousClass1 anonymousClass1 = new NodeCoordinator.AnonymousClass1(this.$provider, 22, property$asStateFlow$1$collect$2$1$listener$1);
            this.L$0 = null;
            this.label = 2;
            if (UnsignedKt.awaitClose(producerScope, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Property$asStateFlow$1$collect$2(FlowCollector flowCollector, FlowsKt$unwrap$1 flowsKt$unwrap$1, StoreProvider storeProvider, Property property, Continuation continuation) {
        super(2, continuation);
        this.$collector = flowCollector;
        this.this$0 = flowsKt$unwrap$1;
        this.$provider = storeProvider;
        this.this$1 = property;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Property$asStateFlow$1$collect$2 property$asStateFlow$1$collect$2 = new Property$asStateFlow$1$collect$2(this.$collector, this.this$0, this.$provider, this.this$1, continuation);
        property$asStateFlow$1$collect$2.L$0 = obj;
        return property$asStateFlow$1$collect$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Property$asStateFlow$1$collect$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CallbackFlowBuilder callbackFlowBuilderCallbackFlow = ResultKt.callbackFlow(new AnonymousClass1(this.this$0, this.$provider, this.this$1, null));
            this.label = 1;
            SharingConfig sharingConfigConfigureSharing$FlowKt__ShareKt = ResultKt.configureSharing$FlowKt__ShareKt(callbackFlowBuilderCallbackFlow, 1);
            CompletableDeferredImpl completableDeferredImpl = new CompletableDeferredImpl(null);
            Sui.launch$default(coroutineScope, (CoroutineContext) sharingConfigConfigureSharing$FlowKt__ShareKt.context, 0, new FlowKt__ShareKt$launchSharingDeferred$1((Flow) sharingConfigConfigureSharing$FlowKt__ShareKt.upstream, completableDeferredImpl, null), 2);
            obj = completableDeferredImpl.await(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new StartupException();
            }
            ResultKt.throwOnFailure(obj);
        }
        this.label = 2;
        if (((StateFlow) obj).collect(this.$collector, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        throw new StartupException();
    }
}
