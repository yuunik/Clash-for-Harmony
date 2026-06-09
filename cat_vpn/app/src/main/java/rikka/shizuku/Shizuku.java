package rikka.shizuku;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.compat.ShizukuState$Companion$current$1$$ExternalSyntheticLambda0;
import com.github.kr328.clash.compat.ShizukuState$Companion$current$1$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.Objects;
import moe.shizuku.server.IShizukuApplication$Stub;
import moe.shizuku.server.IShizukuService;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class Shizuku {
    public static IBinder binder = null;
    public static boolean permissionGranted = false;
    public static boolean preV11 = false;
    public static int serverApiVersion = -1;
    public static int serverUid = -1;
    public static IShizukuService service;
    public static final AnonymousClass1 SHIZUKU_APPLICATION = new IShizukuApplication$Stub() { // from class: rikka.shizuku.Shizuku.1
    };
    public static final Shizuku$$ExternalSyntheticLambda1 DEATH_RECIPIENT = new IBinder.DeathRecipient() { // from class: rikka.shizuku.Shizuku$$ExternalSyntheticLambda1
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Shizuku.onBinderReceived(null, null);
        }
    };
    public static final ArrayList RECEIVED_LISTENERS = new ArrayList();
    public static final ArrayList DEAD_LISTENERS = new ArrayList();
    public static final ArrayList PERMISSION_LISTENERS = new ArrayList();
    public static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());

    public final class ListenerHolder {
        public final Handler handler = null;
        public final Object listener;

        public ListenerHolder(Object obj) {
            this.listener = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ListenerHolder.class != obj.getClass()) {
                return false;
            }
            ListenerHolder listenerHolder = (ListenerHolder) obj;
            return Objects.equals(this.listener, listenerHolder.listener) && Objects.equals(this.handler, listenerHolder.handler);
        }

        public final int hashCode() {
            return Objects.hash(this.listener, this.handler);
        }
    }

    public final class UserServiceArgs {
        public final ComponentName componentName;
        public String processName;
        public String tag;
        public int versionCode = 1;
        public boolean debuggable = false;
        public boolean daemon = true;

        public UserServiceArgs(ComponentName componentName) {
            this.componentName = componentName;
        }

        public static Bundle access$1100(UserServiceArgs userServiceArgs) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("shizuku:user-service-arg-component", userServiceArgs.componentName);
            bundle.putBoolean("shizuku:user-service-arg-debuggable", userServiceArgs.debuggable);
            bundle.putInt("shizuku:user-service-arg-version-code", userServiceArgs.versionCode);
            bundle.putBoolean("shizuku:user-service-arg-daemon", userServiceArgs.daemon);
            bundle.putBoolean("shizuku:user-service-arg-use-32-bit-app-process", false);
            String str = userServiceArgs.processName;
            Objects.requireNonNull(str, "process name suffix must not be null");
            bundle.putString("shizuku:user-service-arg-process-name", str);
            String str2 = userServiceArgs.tag;
            if (str2 != null) {
                bundle.putString("shizuku:user-service-arg-tag", str2);
            }
            return bundle;
        }
    }

    public static boolean attachApplicationV11(IBinder iBinder, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
            AnonymousClass1 anonymousClass1 = SHIZUKU_APPLICATION;
            anonymousClass1.getClass();
            parcelObtain.writeStrongBinder(anonymousClass1);
            parcelObtain.writeString(str);
            boolean zTransact = iBinder.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return zTransact;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static boolean attachApplicationV13(IBinder iBinder, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("shizuku:attach-api-version", 13);
        bundle.putString("shizuku:attach-package-name", str);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
            AnonymousClass1 anonymousClass1 = SHIZUKU_APPLICATION;
            anonymousClass1.getClass();
            parcelObtain.writeStrongBinder(anonymousClass1);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            boolean zTransact = iBinder.transact(18, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return zTransact;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static int checkSelfPermission() {
        if (permissionGranted) {
            return 0;
        }
        try {
            IShizukuService.Stub.Proxy proxy = (IShizukuService.Stub.Proxy) requireService();
            proxy.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                if (!proxy.mRemote.transact(16, parcelObtain, parcelObtain2, 0)) {
                    int i = IShizukuService.Stub.$r8$clinit;
                }
                parcelObtain2.readException();
                boolean z = parcelObtain2.readInt() != 0;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                permissionGranted = z;
                return z ? 0 : -1;
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    public static void onBinderReceived(IBinder iBinder, String str) {
        Runnable runnable;
        IBinder iBinder2 = binder;
        if (iBinder2 == iBinder) {
            return;
        }
        final int i = 1;
        final int i2 = 0;
        if (iBinder != null) {
            if (iBinder2 != null) {
                iBinder2.unlinkToDeath(DEATH_RECIPIENT, 0);
            }
            binder = iBinder;
            int i3 = IShizukuService.Stub.$r8$clinit;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("moe.shizuku.server.IShizukuService");
            service = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IShizukuService)) ? new IShizukuService.Stub.Proxy(iBinder) : (IShizukuService) iInterfaceQueryLocalInterface;
            try {
                binder.linkToDeath(DEATH_RECIPIENT, 0);
            } catch (Throwable unused) {
                Log.i("ShizukuApplication", "attachApplication");
            }
            try {
                if (!attachApplicationV13(binder, str) && !attachApplicationV11(binder, str)) {
                    preV11 = true;
                }
                Log.i("ShizukuApplication", "attachApplication");
            } catch (Throwable th) {
                Log.w("ShizukuApplication", Log.getStackTraceString(th));
            }
            if (preV11) {
                scheduleBinderReceivedListeners();
                return;
            }
            return;
        }
        binder = null;
        service = null;
        serverUid = -1;
        serverApiVersion = -1;
        synchronized (RECEIVED_LISTENERS) {
            for (ListenerHolder listenerHolder : DEAD_LISTENERS) {
                Handler handler = listenerHolder.handler;
                if (handler != null) {
                    final ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda1 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder.listener;
                    Objects.requireNonNull(shizukuState$Companion$current$1$$ExternalSyntheticLambda1);
                    runnable = new Runnable() { // from class: rikka.shizuku.Shizuku$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i2;
                            ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda12 = shizukuState$Companion$current$1$$ExternalSyntheticLambda1;
                            switch (i4) {
                                case 0:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda12.getClass();
                                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda12.f$0, MainApp.Companion.getNow());
                                    break;
                                default:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda12.getClass();
                                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda12.f$0, MainApp.Companion.getNow());
                                    break;
                            }
                        }
                    };
                } else if (Looper.myLooper() == Looper.getMainLooper()) {
                    ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda12 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder.listener;
                    shizukuState$Companion$current$1$$ExternalSyntheticLambda12.getClass();
                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda12.f$0, MainApp.Companion.getNow());
                } else {
                    handler = MAIN_HANDLER;
                    final ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda13 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder.listener;
                    Objects.requireNonNull(shizukuState$Companion$current$1$$ExternalSyntheticLambda13);
                    runnable = new Runnable() { // from class: rikka.shizuku.Shizuku$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i;
                            ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda122 = shizukuState$Companion$current$1$$ExternalSyntheticLambda13;
                            switch (i4) {
                                case 0:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda122.getClass();
                                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda122.f$0, MainApp.Companion.getNow());
                                    break;
                                default:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda122.getClass();
                                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda122.f$0, MainApp.Companion.getNow());
                                    break;
                            }
                        }
                    };
                }
                handler.post(runnable);
            }
        }
    }

    public static IShizukuService requireService() {
        IShizukuService iShizukuService = service;
        if (iShizukuService != null) {
            return iShizukuService;
        }
        throw new IllegalStateException("binder haven't been received");
    }

    public static void scheduleBinderReceivedListeners() {
        Runnable runnable;
        ArrayList<ListenerHolder> arrayList = RECEIVED_LISTENERS;
        synchronized (arrayList) {
            for (ListenerHolder listenerHolder : arrayList) {
                Handler handler = listenerHolder.handler;
                if (handler != null) {
                    final ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 shizukuState$Companion$current$1$$ExternalSyntheticLambda0 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda0) listenerHolder.listener;
                    Objects.requireNonNull(shizukuState$Companion$current$1$$ExternalSyntheticLambda0);
                    final int i = 0;
                    runnable = new Runnable() { // from class: rikka.shizuku.Shizuku$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = i;
                            ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 shizukuState$Companion$current$1$$ExternalSyntheticLambda02 = shizukuState$Companion$current$1$$ExternalSyntheticLambda0;
                            switch (i2) {
                                case 0:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda02.onBinderReceived();
                                    break;
                                case 1:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda02.onBinderReceived();
                                    break;
                                case 2:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda02.onBinderReceived();
                                    break;
                                default:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda02.onBinderReceived();
                                    break;
                            }
                        }
                    };
                } else if (Looper.myLooper() == Looper.getMainLooper()) {
                    ((ShizukuState$Companion$current$1$$ExternalSyntheticLambda0) listenerHolder.listener).onBinderReceived();
                } else {
                    handler = MAIN_HANDLER;
                    final ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 shizukuState$Companion$current$1$$ExternalSyntheticLambda02 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda0) listenerHolder.listener;
                    Objects.requireNonNull(shizukuState$Companion$current$1$$ExternalSyntheticLambda02);
                    final int i2 = 1;
                    runnable = new Runnable() { // from class: rikka.shizuku.Shizuku$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i22 = i2;
                            ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 shizukuState$Companion$current$1$$ExternalSyntheticLambda022 = shizukuState$Companion$current$1$$ExternalSyntheticLambda02;
                            switch (i22) {
                                case 0:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda022.onBinderReceived();
                                    break;
                                case 1:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda022.onBinderReceived();
                                    break;
                                case 2:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda022.onBinderReceived();
                                    break;
                                default:
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda022.onBinderReceived();
                                    break;
                            }
                        }
                    };
                }
                handler.post(runnable);
            }
        }
    }

    public static void unbindUserService(UserServiceArgs userServiceArgs, boolean z) {
        if (!z) {
            ShizukuServiceConnections.remove(ShizukuServiceConnections.get(userServiceArgs));
            return;
        }
        try {
            IShizukuService iShizukuServiceRequireService = requireService();
            Bundle bundle = new Bundle();
            bundle.putParcelable("shizuku:user-service-arg-component", userServiceArgs.componentName);
            String str = userServiceArgs.tag;
            if (str != null) {
                bundle.putString("shizuku:user-service-arg-tag", str);
            }
            IShizukuService.Stub.Proxy proxy = (IShizukuService.Stub.Proxy) iShizukuServiceRequireService;
            proxy.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                parcelObtain.writeStrongBinder(null);
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                if (!proxy.mRemote.transact(13, parcelObtain, parcelObtain2, 0)) {
                    int i = IShizukuService.Stub.$r8$clinit;
                }
                parcelObtain2.readException();
                parcelObtain2.readInt();
                parcelObtain2.recycle();
                parcelObtain.recycle();
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
