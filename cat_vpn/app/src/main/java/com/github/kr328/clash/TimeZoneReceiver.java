package com.github.kr328.clash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlinx.coroutines.channels.BufferedChannel;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class TimeZoneReceiver extends BroadcastReceiver {
    public static final BufferedChannel TimeZoneChangedEvents = UnsignedKt.Channel$default(-1, null, 6);

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == 502473491 && action.equals("android.intent.action.TIMEZONE_CHANGED")) {
            Utf8.trySendBlocking(TimeZoneChangedEvents, Unit.INSTANCE);
        }
    }
}
