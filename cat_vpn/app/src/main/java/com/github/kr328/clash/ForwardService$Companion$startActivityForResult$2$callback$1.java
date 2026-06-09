package com.github.kr328.clash;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import kotlin.Pair;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class ForwardService$Companion$startActivityForResult$2$callback$1 extends Binder implements IIntentCallback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final /* synthetic */ CancellableContinuation $ctx;

    public ForwardService$Companion$startActivityForResult$2$callback$1(CancellableContinuationImpl cancellableContinuationImpl) {
        this.$ctx = cancellableContinuationImpl;
        attachInterface(this, "com.github.kr328.clash.IIntentCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // com.github.kr328.clash.IIntentCallback
    public final void onResult(Intent intent, int i) {
        CancellableContinuation cancellableContinuation = this.$ctx;
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(new Pair(Integer.valueOf(i), intent));
        }
    }

    @Override // android.os.Binder
    /* JADX INFO: renamed from: onTransact$com$github$kr328$clash$IIntentCallback$Stub, reason: merged with bridge method [inline-methods] */
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.github.kr328.clash.IIntentCallback");
            return true;
        }
        parcel.enforceInterface("com.github.kr328.clash.IIntentCallback");
        onResult(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
