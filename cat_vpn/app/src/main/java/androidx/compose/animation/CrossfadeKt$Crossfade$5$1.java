package androidx.compose.animation;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class CrossfadeKt$Crossfade$5$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Object $animationSpec;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $stateForContent;
    public final /* synthetic */ Object $this_Crossfade;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$5$1(ComposableLambdaImpl composableLambdaImpl, Object obj, Object obj2, Object obj3, int i) {
        super(2);
        this.$r8$classId = 1;
        this.$this_Crossfade = composableLambdaImpl;
        this.$stateForContent = obj;
        this.$animationSpec = obj2;
        this.$content = obj3;
        this.$$dirty = i;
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
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 4:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 5:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$5$1(ProxyListLayoutState proxyListLayoutState, UIViewModel uIViewModel, LayoutHints layoutHints, int i, PaddingValuesImpl paddingValuesImpl) {
        super(2);
        this.$r8$classId = 5;
        this.$this_Crossfade = proxyListLayoutState;
        this.$animationSpec = uIViewModel;
        this.$stateForContent = layoutHints;
        this.$$dirty = i;
        this.$content = paddingValuesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CrossfadeKt$Crossfade$5$1(Object obj, int i, Object obj2, Object obj3, Function function, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$this_Crossfade = obj;
        this.$$dirty = i;
        this.$animationSpec = obj2;
        this.$stateForContent = obj3;
        this.$content = function;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CrossfadeKt$Crossfade$5$1(Function0 function0, Object obj, Object obj2, Object obj3, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$this_Crossfade = function0;
        this.$animationSpec = obj;
        this.$stateForContent = obj2;
        this.$content = obj3;
        this.$$dirty = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$5$1(Function3 function3, int i, Object obj, Function1 function1, MutableState mutableState) {
        super(2);
        this.$r8$classId = 6;
        this.$content = function3;
        this.$$dirty = i;
        this.$stateForContent = obj;
        this.$this_Crossfade = function1;
        this.$animationSpec = mutableState;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.CrossfadeKt$Crossfade$5$1.invoke(androidx.compose.runtime.Composer, int):void");
    }
}
