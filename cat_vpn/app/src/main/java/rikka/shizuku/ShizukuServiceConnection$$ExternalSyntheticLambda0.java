package rikka.shizuku;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.text.input.ImmHelper21;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.profileinstaller.ProfileInstallerInitializer$$ExternalSyntheticLambda0;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShizukuServiceConnection$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ShizukuServiceConnection$$ExternalSyntheticLambda0(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 0;
        Object obj = this.f$1;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ShizukuServiceConnection shizukuServiceConnection = (ShizukuServiceConnection) obj2;
                IBinder iBinder = (IBinder) obj;
                Iterator it = shizukuServiceConnection.connections.iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(shizukuServiceConnection.componentName, iBinder);
                }
                break;
            case 1:
                ((InputMethodManager) obj2).showSoftInput(((ImmHelper21) obj).view, 0);
                break;
            default:
                Context context = (Context) obj;
                ((ProfileInstallerInitializer) obj2).getClass();
                (Build.VERSION.SDK_INT >= 28 ? ProfileInstallerInitializer.Handler28Impl.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new ProfileInstallerInitializer$$ExternalSyntheticLambda0(context, i2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
        }
    }
}
