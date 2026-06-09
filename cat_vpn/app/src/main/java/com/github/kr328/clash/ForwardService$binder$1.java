package com.github.kr328.clash;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ForwardService$binder$1 extends Binder implements IForwardService {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final /* synthetic */ ForwardService this$0;

    public ForwardService$binder$1(ForwardService forwardService) {
        this.this$0 = forwardService;
        attachInterface(this, "com.github.kr328.clash.IForwardService");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    /* JADX INFO: renamed from: onTransact$com$github$kr328$clash$IForwardService$Stub, reason: merged with bridge method [inline-methods] */
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        IIntentStarter iIntentStarter = null;
        IIntentCallback iIntentCallback$Stub$Proxy = null;
        IIntentStarter iIntentStarter2 = null;
        if (i == 1) {
            parcel.enforceInterface("com.github.kr328.clash.IForwardService");
            final IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.github.kr328.clash.IIntentStarter");
                iIntentStarter = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IIntentStarter)) ? new IIntentStarter(strongBinder) { // from class: com.github.kr328.clash.IIntentStarter$Stub$Proxy
                    public final IBinder mRemote;

                    {
                        this.mRemote = strongBinder;
                    }

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.mRemote;
                    }

                    @Override // com.github.kr328.clash.IIntentStarter
                    public final void startActivityForResult(Intent intent, IIntentCallback iIntentCallback) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.github.kr328.clash.IIntentStarter");
                            if (intent != null) {
                                parcelObtain.writeInt(1);
                                intent.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeStrongBinder(iIntentCallback != null ? iIntentCallback.asBinder() : null);
                            if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                                int i3 = BaseActivity$starter$1.$r8$clinit;
                            }
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                } : (IIntentStarter) iInterfaceQueryLocalInterface;
            }
            registerStarter(iIntentStarter);
        } else if (i == 2) {
            parcel.enforceInterface("com.github.kr328.clash.IForwardService");
            final IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.github.kr328.clash.IIntentStarter");
                iIntentStarter2 = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IIntentStarter)) ? new IIntentStarter(strongBinder2) { // from class: com.github.kr328.clash.IIntentStarter$Stub$Proxy
                    public final IBinder mRemote;

                    {
                        this.mRemote = strongBinder2;
                    }

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.mRemote;
                    }

                    @Override // com.github.kr328.clash.IIntentStarter
                    public final void startActivityForResult(Intent intent, IIntentCallback iIntentCallback) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.github.kr328.clash.IIntentStarter");
                            if (intent != null) {
                                parcelObtain.writeInt(1);
                                intent.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeStrongBinder(iIntentCallback != null ? iIntentCallback.asBinder() : null);
                            if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                                int i3 = BaseActivity$starter$1.$r8$clinit;
                            }
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                } : (IIntentStarter) iInterfaceQueryLocalInterface2;
            }
            unregisterStarter(iIntentStarter2);
        } else {
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.github.kr328.clash.IForwardService");
                return true;
            }
            parcel.enforceInterface("com.github.kr328.clash.IForwardService");
            Intent intent = parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null;
            IBinder strongBinder3 = parcel.readStrongBinder();
            if (strongBinder3 != null) {
                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.github.kr328.clash.IIntentCallback");
                iIntentCallback$Stub$Proxy = (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof IIntentCallback)) ? new IIntentCallback$Stub$Proxy(strongBinder3) : (IIntentCallback) iInterfaceQueryLocalInterface3;
            }
            startActivityForResult(intent, iIntentCallback$Stub$Proxy);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.github.kr328.clash.IForwardService
    public final void registerStarter(IIntentStarter iIntentStarter) {
        this.this$0.starters.register(iIntentStarter);
    }

    @Override // com.github.kr328.clash.IForwardService
    public final void startActivityForResult(Intent intent, IIntentCallback iIntentCallback) {
        ForwardService forwardService = this.this$0;
        synchronized (forwardService.starters) {
            try {
                if (forwardService.starters.beginBroadcast() == 0) {
                    throw new RemoteException("No starter available");
                }
                ((IIntentStarter) forwardService.starters.getBroadcastItem(0)).startActivityForResult(intent, iIntentCallback);
            } finally {
                forwardService.starters.finishBroadcast();
            }
        }
    }

    @Override // com.github.kr328.clash.IForwardService
    public final void unregisterStarter(IIntentStarter iIntentStarter) {
        this.this$0.starters.unregister(iIntentStarter);
    }
}
