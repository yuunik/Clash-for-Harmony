package com.github.kr328.clash.app.api.client;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocket$openRaw$3$listener$1 {
    public final /* synthetic */ CoroutineScope $$this$withContext;
    public final /* synthetic */ Channel $receiver;

    public WebSocket$openRaw$3$listener$1(CoroutineScope coroutineScope, BufferedChannel bufferedChannel) {
        this.$$this$withContext = coroutineScope;
        this.$receiver = bufferedChannel;
    }
}
