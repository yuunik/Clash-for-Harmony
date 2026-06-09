package androidx.compose.runtime;

import androidx.compose.runtime.CompositionImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt$pointerInput$4$2$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl$recordInsert$2 extends Lambda implements Function3 {
    public final /* synthetic */ Object $anchor;
    public final /* synthetic */ Object $fixups;
    public final /* synthetic */ Object $insertTable;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposerImpl$recordInsert$2(Object obj, Object obj2, Object obj3, int i) {
        super(3);
        this.$r8$classId = i;
        this.$insertTable = obj;
        this.$anchor = obj2;
        this.$fixups = obj3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.$anchor;
        Object obj5 = this.$insertTable;
        int i = this.$r8$classId;
        Object obj6 = this.$fixups;
        switch (i) {
            case 0:
                Applier applier = (Applier) obj;
                SlotWriter slotWriter = (SlotWriter) obj2;
                CompositionImpl.RememberEventDispatcher rememberEventDispatcher = (CompositionImpl.RememberEventDispatcher) obj3;
                SlotTable slotTable = (SlotTable) obj5;
                List list = (List) obj6;
                SlotWriter slotWriterOpenWriter = slotTable.openWriter();
                try {
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((Function3) list.get(i2)).invoke(applier, slotWriterOpenWriter, rememberEventDispatcher);
                    }
                    slotWriterOpenWriter.close();
                    slotWriter.beginInsert();
                    Anchor anchor = (Anchor) obj4;
                    anchor.getClass();
                    slotWriter.moveFrom(slotTable, slotTable.anchorIndex(anchor));
                    slotWriter.endInsert();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    slotWriterOpenWriter.close();
                    throw th;
                }
            default:
                ((Number) obj3).intValue();
                ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj2);
                composerImpl.startReplaceableGroup(1175567217);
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
                UnsignedKt.LaunchedEffect(suspendingPointerInputFilter, obj5, obj4, new SuspendingPointerInputFilterKt$pointerInput$4$2$1(suspendingPointerInputFilter, (Function2) obj6, null), composerImpl);
                composerImpl.end(false);
                return suspendingPointerInputFilter;
        }
    }
}
