package androidx.compose.material3.tokens;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CheckboxTokens {
    public static final int SelectedContainerColor;
    public static final int SelectedDisabledContainerColor;
    public static final int SelectedIconColor;
    public static final float StateLayerSize;
    public static final int UnselectedDisabledOutlineColor;
    public static final int UnselectedOutlineColor;

    static {
        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
        SelectedContainerColor = 20;
        SelectedDisabledContainerColor = 14;
        SelectedIconColor = 10;
        StateLayerSize = (float) 40.0d;
        UnselectedDisabledOutlineColor = 14;
        UnselectedOutlineColor = 15;
    }
}
