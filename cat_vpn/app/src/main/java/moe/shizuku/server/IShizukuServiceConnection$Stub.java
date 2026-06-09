package moe.shizuku.server;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda0;
import rikka.shizuku.ShizukuServiceConnection;
import rikka.shizuku.ShizukuServiceConnection$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
public abstract class IShizukuServiceConnection$Stub extends Binder implements IInterface {
    public IShizukuServiceConnection$Stub() {
        attachInterface(this, "moe.shizuku.server.IShizukuServiceConnection");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface("moe.shizuku.server.IShizukuServiceConnection");
            IBinder strongBinder = parcel.readStrongBinder();
            final ShizukuServiceConnection shizukuServiceConnection = (ShizukuServiceConnection) this;
            ShizukuServiceConnection.MAIN_HANDLER.post(new ShizukuServiceConnection$$ExternalSyntheticLambda0(shizukuServiceConnection, 0, strongBinder));
            try {
                strongBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: rikka.shizuku.ShizukuServiceConnection$$ExternalSyntheticLambda1
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        ShizukuServiceConnection shizukuServiceConnection2 = shizukuServiceConnection;
                        if (shizukuServiceConnection2.dead) {
                            return;
                        }
                        shizukuServiceConnection2.dead = true;
                        ShizukuServiceConnection.MAIN_HANDLER.post(new ComponentActivity$$ExternalSyntheticLambda0(10, shizukuServiceConnection2));
                    }
                }, 0);
            } catch (RemoteException unused) {
            }
            return true;
        }
        if (i != 2) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("moe.shizuku.server.IShizukuServiceConnection");
            return true;
        }
        parcel.enforceInterface("moe.shizuku.server.IShizukuServiceConnection");
        ShizukuServiceConnection shizukuServiceConnection2 = (ShizukuServiceConnection) this;
        if (!shizukuServiceConnection2.dead) {
            shizukuServiceConnection2.dead = true;
            ShizukuServiceConnection.MAIN_HANDLER.post(new ComponentActivity$$ExternalSyntheticLambda0(10, shizukuServiceConnection2));
        }
        return true;
    }
}
