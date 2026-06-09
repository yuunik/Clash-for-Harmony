package com.github.kr328.clash.compat;

import com.github.kr328.clash.MainApp;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 {
    public final /* synthetic */ ProducerScope f$0;

    public final void onBinderReceived() {
        Utf8.trySendBlocking(this.f$0, MainApp.Companion.getNow());
    }
}
