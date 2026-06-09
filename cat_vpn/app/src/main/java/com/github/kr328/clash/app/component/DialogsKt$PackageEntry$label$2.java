package com.github.kr328.clash.app.component;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProduceStateScopeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class DialogsKt$PackageEntry$label$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AppInfo $appInfo;
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogsKt$PackageEntry$label$2(AppInfo appInfo, Context context, Continuation continuation) {
        super(2, continuation);
        this.$appInfo = appInfo;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DialogsKt$PackageEntry$label$2 dialogsKt$PackageEntry$label$2 = new DialogsKt$PackageEntry$label$2(this.$appInfo, this.$context, continuation);
        dialogsKt$PackageEntry$label$2.L$0 = obj;
        return dialogsKt$PackageEntry$label$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DialogsKt$PackageEntry$label$2 dialogsKt$PackageEntry$label$2 = (DialogsKt$PackageEntry$label$2) create((ProduceStateScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        dialogsKt$PackageEntry$label$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        ((ProduceStateScopeImpl) ((ProduceStateScope) this.L$0)).setValue(this.$appInfo.loadLabel(this.$context));
        return Unit.INSTANCE;
    }
}
