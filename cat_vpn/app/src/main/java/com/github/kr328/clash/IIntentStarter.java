package com.github.kr328.clash;

import android.content.Intent;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public interface IIntentStarter extends IInterface {
    void startActivityForResult(Intent intent, IIntentCallback iIntentCallback);
}
