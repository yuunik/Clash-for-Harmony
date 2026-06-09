package com.github.kr328.clash.misc;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import rikka.shizuku.Shizuku;

/* JADX INFO: loaded from: classes.dex */
public final class CommandProvider extends ContentProvider {

    /* JADX INFO: renamed from: com.github.kr328.clash.misc.CommandProvider$call$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function1 {
        public final /* synthetic */ String $arg;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(String str, int i) {
            super(1);
            this.$r8$classId = i;
            this.$arg = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            String str = this.$arg;
            int i = this.$r8$classId;
            switch (i) {
                case 0:
                    Logger$log$builder$1 logger$log$builder$1 = (Logger$log$builder$1) obj;
                    switch (i) {
                        case 0:
                            logger$log$builder$1.value(str, "command");
                            break;
                        default:
                            logger$log$builder$1.value(str, "command");
                            break;
                    }
                    break;
                default:
                    Logger$log$builder$1 logger$log$builder$12 = (Logger$log$builder$1) obj;
                    switch (i) {
                        case 0:
                            logger$log$builder$12.value(str, "command");
                            break;
                        default:
                            logger$log$builder$12.value(str, "command");
                            break;
                    }
                    break;
            }
            return unit;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) throws RemoteException {
        boolean z = false;
        z = false;
        if (UnsignedKt.areEqual(str, "isAvailable")) {
            Bundle bundle2 = new Bundle();
            int i = CommandService.$r8$clinit;
            IBinder iBinder = Shizuku.binder;
            if ((iBinder != null && iBinder.pingBinder()) != false && Shizuku.checkSelfPermission() == 0) {
                z = true;
            }
            bundle2.putBoolean("isAvailable", z);
            return bundle2;
        }
        if (!UnsignedKt.areEqual(str, "runCommand")) {
            return super.call(str, str2, bundle);
        }
        Logger.debug$default("Command", "Remote request runCommand", null, new AnonymousClass2(str2, z ? 1 : 0), 4);
        Bundle bundle3 = new Bundle();
        try {
            int i2 = CommandService.$r8$clinit;
            bundle3.putInt("exitCode", UInt.Companion.runCommand(str2));
            return bundle3;
        } catch (Exception e) {
            RemoteException remoteException = new RemoteException("Remote: " + e);
            remoteException.setStackTrace(e.getStackTrace());
            throw remoteException;
        }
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
