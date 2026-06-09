package com.github.kr328.clash.app.main.proxy.vm;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.lifecycle.LifecycleOwner;
import com.github.kr328.clash.app.api.API;
import com.github.kr328.clash.app.api.Proxies$Type;
import com.github.kr328.clash.app.main.proxy.vm.ReloadAction;
import com.github.kr328.clash.app.util.LifecycleImplKt$repeatOnVisible$2;
import com.github.kr328.clash.app.vm.BaseViewModel;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class DataViewModel extends BaseViewModel {
    public final ParcelableSnapshotMutableState groups$delegate;
    public final ParcelableSnapshotMutableState providers$delegate;
    public final BufferedChannel reload;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.proxy.vm.DataViewModel$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public DataViewModel L$0;
        public ReceiveChannel L$1;
        public BufferedChannel.BufferedChannelIterator L$2;
        public API L$3;
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DataViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x007e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0089 A[Catch: all -> 0x005d, TryCatch #1 {all -> 0x005d, blocks: (B:9:0x001d, B:29:0x0070, B:33:0x0081, B:35:0x0089, B:37:0x00a3, B:40:0x00cf, B:43:0x00e4, B:44:0x00f9, B:46:0x00fd, B:50:0x0123, B:16:0x0034, B:19:0x0046, B:22:0x0054, B:27:0x0067), top: B:61:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00e3 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x012e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x012a -> B:29:0x0070). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 316
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.proxy.vm.DataViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public int label;

        /* JADX INFO: renamed from: com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function1 {
            public Ref$ObjectRef L$0;
            public Ref$ObjectRef L$1;
            public int label;
            public final /* synthetic */ DataViewModel this$0;

            /* JADX INFO: renamed from: com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C00211 implements FlowCollector {
                public final /* synthetic */ Ref$ObjectRef $nowStatus;
                public final /* synthetic */ DataViewModel this$0;

                public C00211(DataViewModel dataViewModel, Ref$ObjectRef ref$ObjectRef) {
                    this.this$0 = dataViewModel;
                    this.$nowStatus = ref$ObjectRef;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(com.github.kr328.clash.app.api.Events.Event r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1$emit$1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1$emit$1 r0 = (com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1$emit$1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1$emit$1 r0 = new com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1$emit$1
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1 r5 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L58
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        boolean r6 = r5 instanceof com.github.kr328.clash.app.api.Events.Event.Executor
                        com.github.kr328.clash.app.main.proxy.vm.DataViewModel r2 = r4.this$0
                        if (r6 == 0) goto L74
                        com.github.kr328.clash.app.api.Events$Event$Executor r5 = (com.github.kr328.clash.app.api.Events.Event.Executor) r5
                        com.github.kr328.clash.app.api.Events$Event$Executor$Type r5 = r5.type
                        com.github.kr328.clash.app.api.Events$Event$Executor$Type r6 = com.github.kr328.clash.app.api.Events.Event.Executor.Type.StatusChanged
                        if (r5 == r6) goto L46
                        com.github.kr328.clash.app.api.Events$Event$Executor$Type r6 = com.github.kr328.clash.app.api.Events.Event.Executor.Type.GeneralChanged
                        if (r5 != r6) goto L97
                    L46:
                        com.github.kr328.clash.app.vm.ViewModelContext r5 = r2.context
                        com.github.kr328.clash.app.api.API r5 = r5.api
                        com.github.kr328.clash.app.api.General r5 = r5.executor
                        r0.L$0 = r4
                        r0.label = r3
                        java.lang.Object r6 = r5.status(r0)
                        if (r6 != r1) goto L57
                        return r1
                    L57:
                        r5 = r4
                    L58:
                        com.github.kr328.clash.app.api.Executor$Status r6 = (com.github.kr328.clash.app.api.Executor$Status) r6
                        java.util.UUID r0 = r6.profileId
                        kotlin.jvm.internal.Ref$ObjectRef r1 = r5.$nowStatus
                        java.lang.Object r1 = r1.element
                        com.github.kr328.clash.app.api.Executor$Status r1 = (com.github.kr328.clash.app.api.Executor$Status) r1
                        java.util.UUID r1 = r1.profileId
                        boolean r0 = kotlin.UnsignedKt.areEqual(r0, r1)
                        if (r0 != 0) goto L6f
                        com.github.kr328.clash.app.main.proxy.vm.DataViewModel r0 = r5.this$0
                        r0.reload()
                    L6f:
                        kotlin.jvm.internal.Ref$ObjectRef r5 = r5.$nowStatus
                        r5.element = r6
                        goto L97
                    L74:
                        boolean r6 = r5 instanceof com.github.kr328.clash.app.api.Events.Event.Profile
                        if (r6 == 0) goto L97
                        com.github.kr328.clash.app.api.Events$Event$Profile r5 = (com.github.kr328.clash.app.api.Events.Event.Profile) r5
                        com.github.kr328.clash.app.api.Events$Event$Profile$Type r6 = r5.type
                        com.github.kr328.clash.app.api.Events$Event$Profile$Type r0 = com.github.kr328.clash.app.api.Events.Event.Profile.Type.Modified
                        if (r6 == r0) goto L84
                        com.github.kr328.clash.app.api.Events$Event$Profile$Type r0 = com.github.kr328.clash.app.api.Events.Event.Profile.Type.Removed
                        if (r6 != r0) goto L97
                    L84:
                        kotlin.jvm.internal.Ref$ObjectRef r6 = r4.$nowStatus
                        java.lang.Object r6 = r6.element
                        com.github.kr328.clash.app.api.Executor$Status r6 = (com.github.kr328.clash.app.api.Executor$Status) r6
                        java.util.UUID r6 = r6.profileId
                        java.util.UUID r5 = r5.uuid
                        boolean r5 = kotlin.UnsignedKt.areEqual(r5, r6)
                        if (r5 == 0) goto L97
                        r2.reload()
                    L97:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.proxy.vm.DataViewModel.AnonymousClass2.AnonymousClass1.C00211.emit(com.github.kr328.clash.app.api.Events$Event, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DataViewModel dataViewModel, Continuation continuation) {
                super(1, continuation);
                this.this$0 = dataViewModel;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return new AnonymousClass1(this.this$0, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x006e A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r6.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    com.github.kr328.clash.app.main.proxy.vm.DataViewModel r5 = r6.this$0
                    if (r1 == 0) goto L29
                    if (r1 == r4) goto L25
                    if (r1 == r3) goto L1d
                    if (r1 != r2) goto L15
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L6f
                L15:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1d:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r6.L$1
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r6.L$0
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L52
                L25:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L39
                L29:
                    kotlin.ResultKt.throwOnFailure(r7)
                    kotlinx.coroutines.channels.BufferedChannel r7 = r5.reload
                    com.github.kr328.clash.app.main.proxy.vm.ReloadAction$All r1 = com.github.kr328.clash.app.main.proxy.vm.ReloadAction.All.INSTANCE
                    r6.label = r4
                    java.lang.Object r7 = r7.send(r1, r6)
                    if (r7 != r0) goto L39
                    return r0
                L39:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                    r1.<init>()
                    com.github.kr328.clash.app.vm.ViewModelContext r7 = r5.context
                    com.github.kr328.clash.app.api.API r7 = r7.api
                    com.github.kr328.clash.app.api.General r7 = r7.executor
                    r6.L$0 = r1
                    r6.L$1 = r1
                    r6.label = r3
                    java.lang.Object r7 = r7.status(r6)
                    if (r7 != r0) goto L51
                    return r0
                L51:
                    r3 = r1
                L52:
                    r1.element = r7
                    com.github.kr328.clash.app.vm.ViewModelContext r7 = r5.context
                    com.github.kr328.clash.app.api.API r7 = r7.api
                    com.github.kr328.clash.app.api.Events r7 = r7.events
                    kotlinx.coroutines.flow.ReadonlySharedFlow r7 = r7.events
                    com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1 r1 = new com.github.kr328.clash.app.main.proxy.vm.DataViewModel$2$1$1
                    r1.<init>(r5, r3)
                    r3 = 0
                    r6.L$0 = r3
                    r6.L$1 = r3
                    r6.label = r2
                    java.lang.Object r7 = r7.collect(r1, r6)
                    if (r7 != r0) goto L6f
                    return r0
                L6f:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.proxy.vm.DataViewModel.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DataViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DataViewModel dataViewModel = DataViewModel.this;
                LifecycleOwner lifecycleOwner = dataViewModel.context.lifecycle;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(dataViewModel, null);
                this.label = 1;
                Object objRepeatOnLifecycle = Utf8.repeatOnLifecycle(lifecycleOwner, new LifecycleImplKt$repeatOnVisible$2(anonymousClass1, null), this);
                if (objRepeatOnLifecycle != coroutineSingletons) {
                    objRepeatOnLifecycle = unit;
                }
                if (objRepeatOnLifecycle == coroutineSingletons) {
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

    public final class Group {
        public List cachedProxies;
        public List cachedProxiesIds;
        public final String name;
        public final ParcelableSnapshotMutableState now$delegate;
        public final List providers;
        public final Proxies$Type type;

        public Group(String str, Proxies$Type proxies$Type, List list) {
            this.name = str;
            this.type = proxies$Type;
            this.providers = list;
            EmptyList emptyList = EmptyList.INSTANCE;
            this.cachedProxiesIds = emptyList;
            this.cachedProxies = emptyList;
            this.now$delegate = _UtilKt.mutableStateOf$default(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Group)) {
                return false;
            }
            Group group = (Group) obj;
            return UnsignedKt.areEqual(this.name, group.name) && this.type == group.type && UnsignedKt.areEqual(this.providers, group.providers);
        }

        public final List getProxies() {
            List list = this.providers;
            boolean z = false;
            Iterable intRange = new IntRange(0, list.size() - 1);
            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                IntProgressionIterator it = intRange.iterator();
                while (true) {
                    if (!it.hasNext) {
                        break;
                    }
                    int iNextInt = it.nextInt();
                    Provider provider = (Provider) CollectionsKt___CollectionsKt.getOrNull(iNextInt, list);
                    int iIdentityHashCode = System.identityHashCode(provider != null ? (List) provider.proxies$delegate.getValue() : null);
                    Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(iNextInt, this.cachedProxiesIds);
                    if (num == null || iIdentityHashCode != num.intValue()) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                return this.cachedProxies;
            }
            ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(System.identityHashCode((List) ((Provider) it2.next()).proxies$delegate.getValue())));
            }
            this.cachedProxiesIds = arrayList;
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                CollectionsKt__ReversedViewsKt.addAll((List) ((Provider) it3.next()).proxies$delegate.getValue(), arrayList2);
            }
            this.cachedProxies = arrayList2;
            return arrayList2;
        }

        public final int hashCode() {
            return this.providers.hashCode() + ((this.type.hashCode() + (this.name.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "Group(name=" + this.name + ", type=" + this.type + ", providers=" + this.providers + ")";
        }
    }

    public final class Provider {
        public final String name;
        public final ParcelableSnapshotMutableState proxies$delegate = new ParcelableSnapshotMutableState(EmptyList.INSTANCE, NeverEqualPolicy.INSTANCE);

        public Provider(String str) {
            this.name = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Provider) && UnsignedKt.areEqual(this.name, ((Provider) obj).name);
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final String toString() {
            return _BOUNDARY$$ExternalSyntheticOutline0.m(new StringBuilder("Provider(name="), this.name, ")");
        }
    }

    public final class Proxy {
        public final Delay delay;
        public final String name;
        public final Provider provider;
        public final Proxies$Type type;

        public final class Delay {
            public final int max;
            public final int mean;

            public Delay(int i, int i2) {
                this.max = i;
                this.mean = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Delay)) {
                    return false;
                }
                Delay delay = (Delay) obj;
                return this.max == delay.max && this.mean == delay.mean;
            }

            public final int hashCode() {
                return Integer.hashCode(this.mean) + (Integer.hashCode(this.max) * 31);
            }

            public final String toString() {
                return "Delay(max=" + UInt.m559toStringimpl(this.max) + ", mean=" + UInt.m559toStringimpl(this.mean) + ")";
            }
        }

        public Proxy(String str, Proxies$Type proxies$Type, Delay delay, Provider provider) {
            this.name = str;
            this.type = proxies$Type;
            this.delay = delay;
            this.provider = provider;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Proxy)) {
                return false;
            }
            Proxy proxy = (Proxy) obj;
            return UnsignedKt.areEqual(this.name, proxy.name) && this.type == proxy.type && UnsignedKt.areEqual(this.delay, proxy.delay) && UnsignedKt.areEqual(this.provider, proxy.provider);
        }

        public final int hashCode() {
            int iHashCode = (this.type.hashCode() + (this.name.hashCode() * 31)) * 31;
            Delay delay = this.delay;
            return this.provider.hashCode() + ((iHashCode + (delay == null ? 0 : delay.hashCode())) * 31);
        }

        public final String toString() {
            return "Proxy(name=" + this.name + ", type=" + this.type + ", delay=" + this.delay + ", provider=" + this.provider + ")";
        }
    }

    public DataViewModel(ViewModelContext viewModelContext) {
        super(viewModelContext);
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE;
        this.providers$delegate = new ParcelableSnapshotMutableState(emptyMap, neverEqualPolicy);
        this.groups$delegate = new ParcelableSnapshotMutableState(EmptyList.INSTANCE, neverEqualPolicy);
        this.reload = UnsignedKt.Channel$default(-2, null, 6);
        Sui.launch$default(this, null, 0, new AnonymousClass1(null), 3);
        Sui.launch$default(this, null, 0, new AnonymousClass2(null), 3);
    }

    public final void reload() {
        Logger.debug$default("Proxy", "Reload whole groups", null, null, 12);
        this.reload.mo581trySendJP2dKIU(ReloadAction.All.INSTANCE);
    }
}
