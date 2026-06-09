package androidx.compose.ui.platform;

import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class WrapperVerificationHelperMethods {
    public static final WrapperVerificationHelperMethods INSTANCE = new WrapperVerificationHelperMethods();

    public final Map<Integer, Integer> attributeSourceResourceMap(View view) {
        return view.getAttributeSourceResourceMap();
    }
}
