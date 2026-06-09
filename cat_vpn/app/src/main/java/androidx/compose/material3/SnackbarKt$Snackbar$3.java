package androidx.compose.material3;

import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.LayoutKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class SnackbarKt$Snackbar$3 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $snackbarData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnackbarKt$Snackbar$3(int i, Object obj) {
        super(2);
        this.$r8$classId = i;
        this.$snackbarData = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        Composer composer2;
        int i2 = this.$r8$classId;
        Object obj = this.$snackbarData;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                TextKt.m161TextfLXpl1I(((SnackbarHostState.SnackbarDataImpl) obj).visuals.message, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            default:
                if ((i & 11) == 2) {
                    composer2 = composer;
                    ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                } else {
                    composer2 = composer;
                }
                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutKt.layoutId("indicatorRipple"), ShapesKt.toShape(NavigationBarTokens.ActiveIndicatorShape, composer2)), (MappedInteractionSource) obj, RippleKt.m103rememberRipple9IZ8Weo(0.0f, composer2, 0, 7)), composer2, 0);
                break;
        }
    }
}
