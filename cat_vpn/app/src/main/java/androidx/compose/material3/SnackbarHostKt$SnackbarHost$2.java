package androidx.compose.material3;

import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class SnackbarHostKt$SnackbarHost$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Object $hostState;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function $snackbar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$SnackbarHost$2(Object obj, int i, LazyLayoutPinnedItemList lazyLayoutPinnedItemList, Function2 function2, int i2) {
        super(2);
        this.$r8$classId = 1;
        this.$hostState = obj;
        this.$$changed = i;
        this.$modifier = lazyLayoutPinnedItemList;
        this.$snackbar = function2;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 2:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnackbarHostKt$SnackbarHost$2(Object obj, Modifier modifier, Function function, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$hostState = obj;
        this.$modifier = modifier;
        this.$snackbar = function;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$$changed;
        Object obj = this.$hostState;
        int i3 = this.$r8$classId;
        Function function = this.$snackbar;
        Object obj2 = this.$modifier;
        switch (i3) {
            case 0:
                ResultKt.SnackbarHost((SnackbarHostState) obj, (Modifier) obj2, (Function3) function, composer, i2 | 1, this.$$default);
                break;
            case 1:
                _UtilKt.LazyLayoutPinnableItem(obj, i2, (LazyLayoutPinnedItemList) obj2, (Function2) function, composer, _UtilKt.updateChangedFlags(this.$$default | 1));
                break;
            case 2:
                ResultKt.FadeInFadeOutWithScale((SnackbarHostState.SnackbarDataImpl) obj, (Modifier) obj2, (Function3) function, composer, i2 | 1, this.$$default);
                break;
            default:
                LayoutKt.SubcomposeLayout((SubcomposeLayoutState) obj, (Modifier) obj2, (Function2) function, composer, _UtilKt.updateChangedFlags(i2 | 1), this.$$default);
                break;
        }
    }
}
