package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.ComposerImpl$recordInsert$1;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class IndicationKt {
    public static final StaticProvidableCompositionLocal LocalIndication = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$2);

    public static final Modifier indication(Modifier modifier, InteractionSource interactionSource, Indication indication) {
        boolean z = InspectableValueKt.isDebugInspectorInfoEnabled;
        return _UtilKt.composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new ComposerImpl$recordInsert$1(indication, 2, interactionSource));
    }
}
