package com.github.kr328.clash;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;

/* JADX INFO: loaded from: classes.dex */
public final class ForwardService extends Service {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final RemoteCallbackList starters = new RemoteCallbackList();
    public final ForwardService$binder$1 binder = new ForwardService$binder$1(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.binder;
    }
}
