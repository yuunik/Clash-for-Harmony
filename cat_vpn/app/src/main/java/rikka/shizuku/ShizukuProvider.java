package rikka.shizuku;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import moe.shizuku.api.BinderContainer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShizukuProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.multiprocess) {
            throw new IllegalStateException("android:multiprocess must be false");
        }
        if (!providerInfo.exported) {
            throw new IllegalStateException("android:exported must be true");
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        IBinder iBinder;
        if (Sui.isSui) {
            Log.w("ShizukuProvider", "Provider called when Sui is available. Are you using Shizuku and Sui at the same time?");
            return new Bundle();
        }
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(BinderContainer.class.getClassLoader());
        Bundle bundle2 = new Bundle();
        str.getClass();
        if (str.equals("sendBinder")) {
            IBinder iBinder2 = Shizuku.binder;
            if (iBinder2 != null && iBinder2.pingBinder()) {
                Log.d("ShizukuProvider", "sendBinder is called when already a living binder");
            } else {
                BinderContainer binderContainer = (BinderContainer) bundle.getParcelable("moe.shizuku.privileged.api.intent.extra.BINDER");
                if (binderContainer != null && (iBinder = binderContainer.binder) != null) {
                    Log.d("ShizukuProvider", "binder received");
                    Shizuku.onBinderReceived(iBinder, getContext().getPackageName());
                }
            }
        } else if (str.equals("getBinder")) {
            IBinder iBinder3 = Shizuku.binder;
            if (iBinder3 == null || !iBinder3.pingBinder()) {
                z = false;
            } else {
                bundle2.putParcelable("moe.shizuku.privileged.api.intent.extra.BINDER", new BinderContainer(iBinder3));
            }
            if (!z) {
                return null;
            }
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        IBinder strongBinder;
        if (!Sui.isSui) {
            String packageName = getContext().getPackageName();
            HashMap map = SystemServiceHelper.SYSTEM_SERVICE_CACHE;
            IBinder iBinder = (IBinder) map.get("activity");
            boolean z = false;
            IBinder iBinder2 = null;
            if (iBinder == null) {
                try {
                    iBinder = (IBinder) SystemServiceHelper.getService.invoke(null, "activity");
                } catch (IllegalAccessException | InvocationTargetException e) {
                    Log.w("SystemServiceHelper", Log.getStackTraceString(e));
                }
                map.put("activity", iBinder);
            }
            if (iBinder != null) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.app.IActivityManager");
                    parcelObtain.writeInt(2);
                    iBinder.transact(1599296841, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    strongBinder = parcelObtain2.readStrongBinder();
                } finally {
                    try {
                    } finally {
                    }
                }
                if (strongBinder != null) {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    iBinder2 = strongBinder;
                }
            }
            if (iBinder2 != null) {
                Shizuku.onBinderReceived(iBinder2, packageName);
                Sui.isSui = true;
                z = true;
            } else {
                Sui.isSui = false;
            }
            Log.d("ShizukuProvider", "Initialize Sui: " + z);
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
