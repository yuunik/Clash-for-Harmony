package moe.shizuku.server;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import rikka.shizuku.ShizukuServiceConnection;

/* JADX INFO: loaded from: classes.dex */
public interface IShizukuService extends IInterface {

    public abstract class Stub extends Binder implements IShizukuService {
        public static final /* synthetic */ int $r8$clinit = 0;

        public final class Proxy implements IShizukuService {
            public final IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            public final int addUserService(ShizukuServiceConnection shizukuServiceConnection, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                    parcelObtain.writeStrongBinder(shizukuServiceConnection);
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0)) {
                        int i = Stub.$r8$clinit;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.mRemote;
            }
        }
    }
}
