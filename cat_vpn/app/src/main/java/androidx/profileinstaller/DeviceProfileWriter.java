package androidx.profileinstaller;

import android.content.res.AssetManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceProfileWriter {
    public final String mApkName;
    public final File mCurProfile;
    public final byte[] mDesiredVersion;
    public boolean mDeviceSupportsAotProfile = false;
    public final ProfileInstaller$DiagnosticsCallback mDiagnostics;
    public final Executor mExecutor;
    public DexProfileData[] mProfile;
    public byte[] mTranscodedProfile;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public DeviceProfileWriter(android.content.res.AssetManager r1, androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda1 r2, androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r3, java.lang.String r4, java.io.File r5) {
        /*
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.mDeviceSupportsAotProfile = r1
            r0.mExecutor = r2
            r0.mDiagnostics = r3
            r0.mApkName = r4
            r0.mCurProfile = r5
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 <= r2) goto L15
            goto L28
        L15:
            switch(r1) {
                case 24: goto L25;
                case 25: goto L25;
                case 26: goto L22;
                case 27: goto L1f;
                case 28: goto L1c;
                case 29: goto L1c;
                case 30: goto L1c;
                case 31: goto L19;
                case 32: goto L19;
                case 33: goto L19;
                default: goto L18;
            }
        L18:
            goto L28
        L19:
            byte[] r1 = okio.Utf8.V015_S
            goto L29
        L1c:
            byte[] r1 = okio.Utf8.V010_P
            goto L29
        L1f:
            byte[] r1 = okio.Utf8.V009_O_MR1
            goto L29
        L22:
            byte[] r1 = okio.Utf8.V005_O
            goto L29
        L25:
            byte[] r1 = okio.Utf8.V001_N
            goto L29
        L28:
            r1 = 0
        L29:
            r0.mDesiredVersion = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.<init>(android.content.res.AssetManager, androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda1, androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback, java.lang.String, java.io.File):void");
    }

    public final FileInputStream openStreamFromAssets(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.mDiagnostics.onDiagnosticReceived();
            }
            return null;
        }
    }

    public final void result(int i, Serializable serializable) {
        this.mExecutor.execute(new ProfileInstaller$$ExternalSyntheticLambda0(this, i, serializable, 1));
    }
}
