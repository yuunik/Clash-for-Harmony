package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.ComposerImpl$apply$operation$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class SuspendingPointerInputFilterKt {
    public static final PointerEvent EmptyPointerEvent = new PointerEvent(EmptyList.INSTANCE, null);

    public static final Modifier pointerInput(Modifier modifier, Object obj, Function2 function2) {
        boolean z = InspectableValueKt.isDebugInspectorInfoEnabled;
        return _UtilKt.composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new ComposerImpl$apply$operation$1(obj, function2));
    }
}
