package androidx.compose.runtime;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt$pointerInput$2$2$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl$apply$operation$1 extends Lambda implements Function3 {
    public final /* synthetic */ Function2 $block;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerImpl$apply$operation$1(Object obj, Function2 function2) {
        super(3);
        this.$value = obj;
        this.$block = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Function2 function2 = this.$block;
        Object obj4 = this.$value;
        switch (i) {
            case 0:
                function2.invoke(((Applier) obj).getCurrent(), obj4);
                return Unit.INSTANCE;
            default:
                ((Number) obj3).intValue();
                ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj2);
                composerImpl.startReplaceableGroup(-906157935);
                Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl.changed(density);
                Object objNextSlot = composerImpl.nextSlot();
                if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = new SuspendingPointerInputFilter(viewConfiguration, density);
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                SuspendingPointerInputFilter suspendingPointerInputFilter = (SuspendingPointerInputFilter) objNextSlot;
                UnsignedKt.LaunchedEffect(suspendingPointerInputFilter, obj4, new SuspendingPointerInputFilterKt$pointerInput$2$2$1(suspendingPointerInputFilter, function2, null), composerImpl);
                composerImpl.end(false);
                return suspendingPointerInputFilter;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerImpl$apply$operation$1(Function2 function2, Object obj) {
        super(3);
        this.$block = function2;
        this.$value = obj;
    }
}
