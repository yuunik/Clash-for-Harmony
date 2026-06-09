package com.github.kr328.clash.core;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.core.content.ContextCompat$Api23Impl;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.Notifier;
import com.github.kr328.clash.ShizukuProvider;
import com.github.kr328.clash.VpnService;
import com.github.kr328.clash.core.AndroidChannel;
import com.github.kr328.clash.core.bridge.Channel;
import com.github.kr328.clash.events.BasicEvents$events$1;
import com.github.kr328.clash.events.ShizukuEvents$events$1;
import com.github.kr328.clash.util.PackageFinder;
import java.lang.reflect.InvocationTargetException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.ChannelFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidPlatform extends UnsignedKt {
    public static final int NotificationId = 1129271877;
    public final AlarmManager alarm;
    public final ConnectivityManager connectivity;
    public final Context context;
    public final PackageFinder finder;
    public final Notifier notifier;

    public final class Basic extends AndroidPlatform {
        public final CallbackFlowBuilder events;

        public Basic(Context context, Notifier notifier) {
            super(context, notifier);
            this.events = ResultKt.callbackFlow(new BasicEvents$events$1(null));
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlin.UnsignedKt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object createVpn(com.github.kr328.clash.core.CoreState r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.github.kr328.clash.core.AndroidPlatform$Basic$createVpn$1
                if (r0 == 0) goto L13
                r0 = r7
                com.github.kr328.clash.core.AndroidPlatform$Basic$createVpn$1 r0 = (com.github.kr328.clash.core.AndroidPlatform$Basic$createVpn$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.github.kr328.clash.core.AndroidPlatform$Basic$createVpn$1 r0 = new com.github.kr328.clash.core.AndroidPlatform$Basic$createVpn$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                kotlin.ResultKt.throwOnFailure(r7)
                goto L49
            L27:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L2f:
                kotlin.ResultKt.throwOnFailure(r7)
                int r7 = com.github.kr328.clash.VpnService.NotificationId
                r0.label = r3
                kotlinx.coroutines.scheduling.DefaultScheduler r7 = kotlinx.coroutines.Dispatchers.Default
                kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.internal.MainDispatcherLoader.dispatcher
                com.github.kr328.clash.VpnService$Companion$create$2 r2 = new com.github.kr328.clash.VpnService$Companion$create$2
                r3 = 0
                android.content.Context r4 = r5.context
                r2.<init>(r4, r6, r3)
                java.lang.Object r7 = rikka.sui.Sui.withContext(r7, r2, r0)
                if (r7 != r1) goto L49
                return r1
            L49:
                android.os.ParcelFileDescriptor r7 = (android.os.ParcelFileDescriptor) r7
                com.github.kr328.clash.core.AndroidChannel$AndroidFileDescriptor r6 = new com.github.kr328.clash.core.AndroidChannel$AndroidFileDescriptor
                r6.<init>(r7)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.AndroidPlatform.Basic.createVpn(com.github.kr328.clash.core.CoreState, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.github.kr328.clash.core.AndroidPlatform
        public final Flow getEvents() {
            return this.events;
        }

        @Override // kotlin.UnsignedKt
        public final boolean isVpnWithSystemProxySupported() {
            return Build.VERSION.SDK_INT >= 29;
        }

        @Override // kotlin.UnsignedKt
        public final Object markSocket(Channel.FileDescriptor fileDescriptor) {
            int i = VpnService.NotificationId;
            AndroidChannel.AndroidFileDescriptor androidFileDescriptor = (AndroidChannel.AndroidFileDescriptor) fileDescriptor;
            Function1 function1 = (Function1) VpnService.socketMarker.get();
            if (function1 != null) {
                function1.invoke(androidFileDescriptor.fd);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.UnsignedKt
        public final Object releaseVpn() {
            MainApp mainApp = MainApp.app;
            this.context.stopService(new Intent(MainApp.Companion.getCurrent(), (Class<?>) VpnService.class));
            return Unit.INSTANCE;
        }
    }

    public final class Shizuku extends AndroidPlatform {
        public final ConnectivityManager connectivity;
        public final ChannelFlowBuilder events;

        public Shizuku(Context context, Notifier notifier) {
            super(context, notifier);
            this.events = ResultKt.channelFlow(new ShizukuEvents$events$1(context, null));
            this.connectivity = (ConnectivityManager) ContextCompat$Api23Impl.getSystemService(context, ConnectivityManager.class);
        }

        @Override // kotlin.UnsignedKt
        public final Object createAppSocket(int i, int i2, int i3) {
            int i4 = ShizukuProvider.$r8$clinit;
            Context context = this.context;
            Bundle bundleCall = context.getContentResolver().call(Uri.parse("content://" + context.getPackageName() + ".shizuku"), "createSocket", (String) null, Utf8.bundleOf(new Pair("family", Integer.valueOf(i)), new Pair("type", Integer.valueOf(i2)), new Pair("protocol", Integer.valueOf(i3))));
            if (bundleCall != null) {
                return new AndroidChannel.AndroidFileDescriptor((ParcelFileDescriptor) (Build.VERSION.SDK_INT >= 33 ? bundleCall.getParcelable("fd", ParcelFileDescriptor.class) : (ParcelFileDescriptor) bundleCall.getParcelable("fd")));
            }
            throw new IllegalArgumentException("ShizukuProvider not available");
        }

        @Override // com.github.kr328.clash.core.AndroidPlatform
        public final Flow getEvents() {
            return this.events;
        }

        @Override // kotlin.UnsignedKt
        public final Object setSystemProxy(CoreState coreState) throws IllegalAccessException, InvocationTargetException {
            ConnectivityManager connectivityManager = this.connectivity;
            if (connectivityManager == null) {
                throw new IllegalArgumentException("ConnectivityManager not available");
            }
            connectivityManager.getClass().getMethod("setGlobalProxy", ProxyInfo.class).invoke(connectivityManager, UnsignedKt.toProxyInfo(coreState));
            return Unit.INSTANCE;
        }
    }

    public AndroidPlatform(Context context, Notifier notifier) {
        this.context = context;
        this.notifier = notifier;
        this.alarm = (AlarmManager) ContextCompat$Api23Impl.getSystemService(context, AlarmManager.class);
        this.connectivity = (ConnectivityManager) ContextCompat$Api23Impl.getSystemService(context, ConnectivityManager.class);
        this.finder = new PackageFinder(context);
    }

    public abstract Flow getEvents();
}
