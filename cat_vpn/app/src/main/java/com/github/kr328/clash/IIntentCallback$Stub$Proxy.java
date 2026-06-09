package com.github.kr328.clash;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class IIntentCallback$Stub$Proxy implements IIntentCallback {
    public final IBinder mRemote;

    public IIntentCallback$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.github.kr328.clash.IIntentCallback
    public final void onResult(Intent intent, int i) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.github.kr328.clash.IIntentCallback");
            parcelObtain.writeInt(i);
            if (intent != null) {
                parcelObtain.writeInt(1);
                intent.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i2 = ForwardService$Companion$startActivityForResult$2$callback$1.$r8$clinit;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
