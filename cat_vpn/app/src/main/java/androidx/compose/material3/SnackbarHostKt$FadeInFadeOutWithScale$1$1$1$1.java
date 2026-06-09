package androidx.compose.material3;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ SnackbarHostState.SnackbarDataImpl $key;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1(SnackbarHostState.SnackbarDataImpl snackbarDataImpl, int i) {
        super(1);
        this.$r8$classId = i;
        this.$key = snackbarDataImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SnackbarHostState.SnackbarDataImpl snackbarDataImpl = this.$key;
        switch (i) {
            case 0:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.LiveRegion;
                KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[3];
                semanticsPropertyKey.setValue(semanticsPropertyReceiver, new LiveRegionMode());
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) semanticsPropertyReceiver;
                semanticsConfiguration.set(SemanticsActions.Dismiss, new AccessibilityAction(null, new SnackbarKt$Snackbar$actionComposable$1$1$1(snackbarDataImpl, 1)));
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(UnsignedKt.areEqual(((FadeInFadeOutAnimationItem) obj).key, snackbarDataImpl));
        }
    }
}
