package com.github.kr328.clash.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.github.kr328.clash.ShizukuService;
import com.github.kr328.clash.core.IShizukuCallback;

/* JADX INFO: loaded from: classes.dex */
public interface IShizukuService extends IInterface {

    public abstract class Stub extends Binder implements IShizukuService {
        public static final /* synthetic */ int $r8$clinit = 0;

        public final class Proxy implements IShizukuService {
            public final IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.github.kr328.clash.core.IShizukuService
            public final void destroy() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.github.kr328.clash.core.IShizukuService");
                    if (!this.mRemote.transact(16777115, parcelObtain, parcelObtain2, 0)) {
                        int i = Stub.$r8$clinit;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.github.kr328.clash.core.IShizukuService
            public final void registerCallback(IShizukuCallback iShizukuCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.github.kr328.clash.core.IShizukuService");
                    parcelObtain.writeStrongBinder(iShizukuCallback != null ? iShizukuCallback.asBinder() : null);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = Stub.$r8$clinit;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.github.kr328.clash.core.IShizukuService
            public final void toggleTimeZoneChanged() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.github.kr328.clash.core.IShizukuService");
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0)) {
                        int i = Stub.$r8$clinit;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.github.kr328.clash.core.IShizukuService
            public final void unregisterCallback(IShizukuCallback iShizukuCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.github.kr328.clash.core.IShizukuService");
                    parcelObtain.writeStrongBinder(iShizukuCallback != null ? iShizukuCallback.asBinder() : null);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i = Stub.$r8$clinit;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.github.kr328.clash.core.IShizukuService");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IShizukuCallback proxy = null;
            if (i == 2) {
                parcel.enforceInterface("com.github.kr328.clash.core.IShizukuService");
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.github.kr328.clash.core.IShizukuCallback");
                    proxy = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IShizukuCallback)) ? new IShizukuCallback.Stub.Proxy(strongBinder) : (IShizukuCallback) iInterfaceQueryLocalInterface;
                }
                ((ShizukuService) this).registerCallback(proxy);
            } else if (i == 3) {
                parcel.enforceInterface("com.github.kr328.clash.core.IShizukuService");
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.github.kr328.clash.core.IShizukuCallback");
                    proxy = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IShizukuCallback)) ? new IShizukuCallback.Stub.Proxy(strongBinder2) : (IShizukuCallback) iInterfaceQueryLocalInterface2;
                }
                ((ShizukuService) this).unregisterCallback(proxy);
            } else if (i == 4) {
                parcel.enforceInterface("com.github.kr328.clash.core.IShizukuService");
                ((ShizukuService) this).toggleTimeZoneChanged();
            } else {
                if (i != 16777115) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.github.kr328.clash.core.IShizukuService");
                    return true;
                }
                parcel.enforceInterface("com.github.kr328.clash.core.IShizukuService");
                ((ShizukuService) this).destroy();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void destroy();

    void registerCallback(IShizukuCallback iShizukuCallback);

    void toggleTimeZoneChanged();

    void unregisterCallback(IShizukuCallback iShizukuCallback);
}
