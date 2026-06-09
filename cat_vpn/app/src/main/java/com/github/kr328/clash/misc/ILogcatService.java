package com.github.kr328.clash.misc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface ILogcatService extends IInterface {

    public abstract class Stub extends Binder implements ILogcatService {
        public static final /* synthetic */ int $r8$clinit = 0;

        public final class Proxy implements ILogcatService {
            public final IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.github.kr328.clash.misc.ILogcatService
            public final int runCommand(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.github.kr328.clash.misc.ILogcatService");
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = Stub.$r8$clinit;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.github.kr328.clash.misc.ILogcatService");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 2) {
                parcel.enforceInterface("com.github.kr328.clash.misc.ILogcatService");
                int iRunCommand = ((CommandService) this).runCommand(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iRunCommand);
                return true;
            }
            if (i == 16777115) {
                parcel.enforceInterface("com.github.kr328.clash.misc.ILogcatService");
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.github.kr328.clash.misc.ILogcatService");
            return true;
        }
    }

    int runCommand(String str);
}
