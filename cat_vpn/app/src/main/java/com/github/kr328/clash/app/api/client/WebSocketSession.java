package com.github.kr328.clash.app.api.client;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes.dex */
public interface WebSocketSession extends CoroutineScope {

    public final class Impl implements WebSocketSession, CoroutineScope {
        public final /* synthetic */ CoroutineScope $$delegate_0;
        public final ReceiveChannel receiver;
        public final SendChannel sender;

        public Impl(CoroutineScope coroutineScope, BufferedChannel bufferedChannel, BufferedChannel bufferedChannel2) {
            this.sender = bufferedChannel;
            this.receiver = bufferedChannel2;
            this.$$delegate_0 = coroutineScope;
        }

        @Override // kotlinx.coroutines.CoroutineScope
        public final CoroutineContext getCoroutineContext() {
            return this.$$delegate_0.getCoroutineContext();
        }
    }
}
