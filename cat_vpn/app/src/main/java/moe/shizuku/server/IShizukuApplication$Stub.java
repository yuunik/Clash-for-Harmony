package moe.shizuku.server;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.compat.ShizukuState$Companion$current$1$$ExternalSyntheticLambda1;
import okio.Utf8;
import rikka.shizuku.Shizuku;

/* JADX INFO: loaded from: classes.dex */
public abstract class IShizukuApplication$Stub extends Binder implements IInterface {
    public IShizukuApplication$Stub() {
        attachInterface(this, "moe.shizuku.server.IShizukuApplication");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Runnable runnable;
        final int i3 = 0;
        final int i4 = 1;
        if (i == 2) {
            parcel.enforceInterface("moe.shizuku.server.IShizukuApplication");
            Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
            Shizuku.serverUid = bundle.getInt("shizuku:attach-reply-uid", -1);
            Shizuku.serverApiVersion = bundle.getInt("shizuku:attach-reply-version", -1);
            bundle.getInt("shizuku:attach-reply-patch-version", -1);
            bundle.getString("shizuku:attach-reply-secontext");
            Shizuku.permissionGranted = bundle.getBoolean("shizuku:attach-reply-permission-granted", false);
            bundle.getBoolean("shizuku:attach-reply-should-show-request-permission-rationale", false);
            Shizuku.scheduleBinderReceivedListeners();
            return true;
        }
        if (i != 3) {
            if (i != 10001) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("moe.shizuku.server.IShizukuApplication");
                return true;
            }
            parcel.enforceInterface("moe.shizuku.server.IShizukuApplication");
            parcel.readInt();
            parcel.readInt();
            parcel.readString();
            parcel.readInt();
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("moe.shizuku.server.IShizukuApplication");
        final int i5 = parcel.readInt();
        final int i6 = (parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null).getBoolean("shizuku:request-permission-reply-allowed", false) ? 0 : -1;
        synchronized (Shizuku.RECEIVED_LISTENERS) {
            for (final Shizuku.ListenerHolder listenerHolder : Shizuku.PERMISSION_LISTENERS) {
                Handler handler = listenerHolder.handler;
                if (handler != null) {
                    runnable = new Runnable(listenerHolder, i5, i6, i3) { // from class: rikka.shizuku.Shizuku$$ExternalSyntheticLambda4
                        public final /* synthetic */ int $r8$classId;
                        public final /* synthetic */ Shizuku.ListenerHolder f$0;

                        {
                            this.$r8$classId = i3;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i7 = this.$r8$classId;
                            Shizuku.ListenerHolder listenerHolder2 = this.f$0;
                            switch (i7) {
                                case 0:
                                    ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda1 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder2.listener;
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda1.getClass();
                                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda1.f$0, MainApp.Companion.getNow());
                                    break;
                                default:
                                    ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda12 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder2.listener;
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda12.getClass();
                                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda12.f$0, MainApp.Companion.getNow());
                                    break;
                            }
                        }
                    };
                } else if (Looper.myLooper() == Looper.getMainLooper()) {
                    ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda1 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder.listener;
                    shizukuState$Companion$current$1$$ExternalSyntheticLambda1.getClass();
                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda1.f$0, MainApp.Companion.getNow());
                } else {
                    handler = Shizuku.MAIN_HANDLER;
                    runnable = new Runnable(listenerHolder, i5, i6, i4) { // from class: rikka.shizuku.Shizuku$$ExternalSyntheticLambda4
                        public final /* synthetic */ int $r8$classId;
                        public final /* synthetic */ Shizuku.ListenerHolder f$0;

                        {
                            this.$r8$classId = i4;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i7 = this.$r8$classId;
                            Shizuku.ListenerHolder listenerHolder2 = this.f$0;
                            switch (i7) {
                                case 0:
                                    ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda12 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder2.listener;
                                    shizukuState$Companion$current$1$$ExternalSyntheticLambda12.getClass();
                                    Utf8.trySendBlocking(shizukuState$Companion$current$1$$ExternalSyntheticLambda12.f$0, MainApp.Companion.getNow());
                                    break;
                                default:
                                    ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda122 = (ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) listenerHolder2.listener;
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
        return true;
    }
}
