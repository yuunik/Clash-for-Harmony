package com.github.kr328.clash.util;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class ContentsKt$subscribe$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $notifyForDescendants;
    public final /* synthetic */ ContentResolver $this_subscribe;
    public final /* synthetic */ Uri $uri;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentsKt$subscribe$1(ContentResolver contentResolver, Uri uri, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$this_subscribe = contentResolver;
        this.$uri = uri;
        this.$notifyForDescendants = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ContentsKt$subscribe$1 contentsKt$subscribe$1 = new ContentsKt$subscribe$1(this.$this_subscribe, this.$uri, this.$notifyForDescendants, continuation);
        contentsKt$subscribe$1.L$0 = obj;
        return contentsKt$subscribe$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContentsKt$subscribe$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Handler handler = ContentsKt.subscriberHandler;
            final Uri uri = this.$uri;
            ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.github.kr328.clash.util.ContentsKt$subscribe$1$observer$1
                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    Utf8.trySendBlocking(producerScope, uri);
                }
            };
            ContentResolver contentResolver = this.$this_subscribe;
            contentResolver.registerContentObserver(uri, this.$notifyForDescendants, contentObserver);
            Utf8.trySendBlocking(producerScope, uri);
            NodeCoordinator.AnonymousClass1 anonymousClass1 = new NodeCoordinator.AnonymousClass1(contentResolver, 26, contentObserver);
            this.label = 1;
            if (UnsignedKt.awaitClose(producerScope, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
