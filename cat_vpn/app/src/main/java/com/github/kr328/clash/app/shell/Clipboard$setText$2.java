package com.github.kr328.clash.app.shell;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.github.kr328.clash.app.api.client.Client;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class Clipboard$setText$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $text;
    public final /* synthetic */ Clipboard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Clipboard$setText$2(Clipboard clipboard, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = clipboard;
        this.$text = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Clipboard$setText$2(this.this$0, this.$text, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Clipboard$setText$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit = Unit.INSTANCE;
        String str = this.$text;
        ResultKt.throwOnFailure(obj);
        try {
            ClipboardManager clipboardManager = (ClipboardManager) this.this$0.context.getSystemService(ClipboardManager.class);
            if (clipboardManager == null) {
                return null;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText("text", str));
            return unit;
        } catch (Exception e) {
            ArrayList arrayList = Logger.providers;
            Logger.log(3, "Clipboard", "Set clipboard data failed", e, new Client.AnonymousClass1(str, 9));
            return unit;
        }
    }
}
