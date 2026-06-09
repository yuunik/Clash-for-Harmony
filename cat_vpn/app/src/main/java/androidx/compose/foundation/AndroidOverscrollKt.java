package androidx.compose.foundation;

import android.os.Build;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidOverscrollKt {
    public static final Modifier StretchOverscrollNonClippingLayer;

    static {
        Modifier modifierLayout;
        if (Build.VERSION.SDK_INT >= 31) {
            int i = Modifier.$r8$clinit;
            modifierLayout = LayoutKt.layout(LayoutKt.layout(Modifier.Companion.$$INSTANCE, ComposerImpl.C00342.INSTANCE$1), ComposerImpl.C00342.INSTANCE$2);
        } else {
            int i2 = Modifier.$r8$clinit;
            modifierLayout = Modifier.Companion.$$INSTANCE;
        }
        StretchOverscrollNonClippingLayer = modifierLayout;
    }
}
