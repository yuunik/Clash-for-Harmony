package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import okhttp3.TlsVersion;
import rikka.shizuku.ShizukuServiceConnection$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements Initializer {

    public abstract class Choreographer16Impl {
        public static void postFrameCallback(Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1(runnable, 1));
        }
    }

    public abstract class Handler28Impl {
        public static Handler createAsync(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @Override // androidx.startup.Initializer
    public final Object create(Context context) {
        Choreographer16Impl.postFrameCallback(new ShizukuServiceConnection$$ExternalSyntheticLambda0(this, 2, context.getApplicationContext()));
        return new TlsVersion.Companion(27);
    }

    @Override // androidx.startup.Initializer
    public final List dependencies() {
        return Collections.emptyList();
    }
}
