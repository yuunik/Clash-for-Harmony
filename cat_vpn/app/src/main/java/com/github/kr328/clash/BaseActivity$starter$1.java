package com.github.kr328.clash;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlinx.coroutines.SupervisorJobImpl;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class BaseActivity$starter$1 extends Binder implements IIntentStarter {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final /* synthetic */ BaseActivity this$0;

    public BaseActivity$starter$1(BaseActivity baseActivity) {
        this.this$0 = baseActivity;
        attachInterface(this, "com.github.kr328.clash.IIntentStarter");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    /* JADX INFO: renamed from: onTransact$com$github$kr328$clash$IIntentStarter$Stub, reason: merged with bridge method [inline-methods] */
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.github.kr328.clash.IIntentStarter");
            return true;
        }
        parcel.enforceInterface("com.github.kr328.clash.IIntentStarter");
        IIntentCallback iIntentCallback$Stub$Proxy = null;
        Intent intent = parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null;
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.github.kr328.clash.IIntentCallback");
            iIntentCallback$Stub$Proxy = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IIntentCallback)) ? new IIntentCallback$Stub$Proxy(strongBinder) : (IIntentCallback) iInterfaceQueryLocalInterface;
        }
        startActivityForResult(intent, iIntentCallback$Stub$Proxy);
        parcel2.writeNoException();
        return true;
    }

    @Override // com.github.kr328.clash.IIntentStarter
    public final void startActivityForResult(Intent intent, IIntentCallback iIntentCallback) {
        SupervisorJobImpl supervisorJobImpl = new SupervisorJobImpl(null);
        BaseActivity baseActivity = this.this$0;
        Sui.launch$default(baseActivity, supervisorJobImpl, 0, new BaseActivity$starter$1$startActivityForResult$1(baseActivity, intent, iIntentCallback, null), 2);
    }
}
