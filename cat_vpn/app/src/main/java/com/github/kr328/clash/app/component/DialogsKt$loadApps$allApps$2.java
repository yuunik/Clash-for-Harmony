package com.github.kr328.clash.app.component;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProduceStateScopeImpl;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.app.component.AppInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class DialogsKt$loadApps$allApps$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Set $packages;
    public final /* synthetic */ Context $this_loadApps;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.component.DialogsKt$loadApps$allApps$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Set $packages;
        public final /* synthetic */ Context $this_loadApps;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Set set, Continuation continuation) {
            super(2, continuation);
            this.$this_loadApps = context;
            this.$packages = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_loadApps, this.$packages, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set set;
            ResultKt.throwOnFailure(obj);
            Context context = this.$this_loadApps;
            PackageManager packageManager = context.getPackageManager();
            List<ApplicationInfo> installedApplications = Build.VERSION.SDK_INT >= 33 ? packageManager.getInstalledApplications(PackageManager.ApplicationInfoFlags.of(0L)) : packageManager.getInstalledApplications(0);
            ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(installedApplications, 10));
            Iterator<T> it = installedApplications.iterator();
            while (it.hasNext()) {
                arrayList.add(new AppInfo.Installed((ApplicationInfo) it.next()));
            }
            ArrayList arrayList2 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((AppInfo.Installed) it2.next()).applicationInfo.packageName);
            }
            Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList2);
            boolean zIsEmpty = set2.isEmpty();
            Set set3 = this.$packages;
            if (zIsEmpty) {
                set = CollectionsKt___CollectionsKt.toSet(set3);
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj2 : set3) {
                    if (!set2.contains(obj2)) {
                        linkedHashSet.add(obj2);
                    }
                }
                set = linkedHashSet;
            }
            ArrayList arrayList3 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(set, 10));
            Iterator it3 = set.iterator();
            while (it3.hasNext()) {
                arrayList3.add(new AppInfo.Uninstalled((String) it3.next()));
            }
            ArrayList arrayListPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Collection) arrayList);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : arrayListPlus) {
                if (true ^ UnsignedKt.areEqual(((AppInfo) obj3).getPackageName(), context.getPackageName())) {
                    arrayList4.add(obj3);
                }
            }
            return CollectionsKt___CollectionsKt.sortedWith(arrayList4, UnsignedKt.compareBy(new Clash.AnonymousClass1.C00151.C00161(18, set3), new Clash.AnonymousClass1.C00151.C00161(19, context), new Function1() { // from class: com.github.kr328.clash.app.component.DialogsKt.loadApps.allApps.2.1.4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return ((AppInfo) obj4).getPackageName();
                }
            }));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogsKt$loadApps$allApps$2(Context context, Set set, Continuation continuation) {
        super(2, continuation);
        this.$this_loadApps = context;
        this.$packages = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DialogsKt$loadApps$allApps$2 dialogsKt$loadApps$allApps$2 = new DialogsKt$loadApps$allApps$2(this.$this_loadApps, this.$packages, continuation);
        dialogsKt$loadApps$allApps$2.L$0 = obj;
        return dialogsKt$loadApps$allApps$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DialogsKt$loadApps$allApps$2) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ProduceStateScope produceStateScope;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_loadApps, this.$packages, null);
            this.L$0 = produceStateScope2;
            this.label = 1;
            Object objWithContext = Sui.withContext(defaultIoScheduler, anonymousClass1, this);
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
            produceStateScope = produceStateScope2;
            obj = objWithContext;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ((ProduceStateScopeImpl) produceStateScope).setValue(obj);
        return Unit.INSTANCE;
    }
}
