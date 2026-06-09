package com.github.kr328.clash;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class IForwardService$Stub$Proxy implements IForwardService {
    public final IBinder mRemote;

    public IForwardService$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.github.kr328.clash.IForwardService
    public final void registerStarter(IIntentStarter iIntentStarter) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.github.kr328.clash.IForwardService");
            parcelObtain.writeStrongBinder(iIntentStarter != null ? iIntentStarter.asBinder() : null);
            if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = ForwardService$binder$1.$r8$clinit;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.github.kr328.clash.IForwardService
    public final void startActivityForResult(Intent intent, IIntentCallback iIntentCallback) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.github.kr328.clash.IForwardService");
            if (intent != null) {
                parcelObtain.writeInt(1);
                intent.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeStrongBinder(iIntentCallback != null ? iIntentCallback.asBinder() : null);
            if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i = ForwardService$binder$1.$r8$clinit;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.github.kr328.clash.IForwardService
    public final void unregisterStarter(IIntentStarter iIntentStarter) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.github.kr328.clash.IForwardService");
            parcelObtain.writeStrongBinder(iIntentStarter != null ? iIntentStarter.asBinder() : null);
            if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i = ForwardService$binder$1.$r8$clinit;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
