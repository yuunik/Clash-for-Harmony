package com.github.kr328.clash;

import android.content.Intent;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public interface IForwardService extends IInterface {
    void registerStarter(IIntentStarter iIntentStarter);

    void startActivityForResult(Intent intent, IIntentCallback iIntentCallback);

    void unregisterStarter(IIntentStarter iIntentStarter);
}
