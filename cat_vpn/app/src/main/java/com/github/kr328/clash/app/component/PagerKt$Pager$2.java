package com.github.kr328.clash.app.component;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import com.github.kr328.clash.app.main.settings.Category;
import com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1;
import com.github.kr328.clash.app.pref.LaunchMode;
import java.util.List;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class PagerKt$Pager$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ Object $orientation;
    public final /* synthetic */ Function $pages;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$Pager$2(Category category, Function1 function1, LaunchMode launchMode, Modifier modifier, int i, int i2) {
        super(2);
        this.$r8$classId = 6;
        this.$state = category;
        this.$pages = function1;
        this.$orientation = launchMode;
        this.$modifier = modifier;
        this.$$changed = i;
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
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 4:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 5:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 6:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$Pager$2(UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, Function2 function2, Function1 function1, Function1 function12, int i, int i2) {
        super(2);
        this.$r8$classId = 7;
        this.$state = uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1;
        this.$modifier = function2;
        this.$pages = function1;
        this.$orientation = function12;
        this.$$changed = i;
        this.$$default = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PagerKt$Pager$2(Object obj, Object obj2, Object obj3, Function function, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$state = obj;
        this.$modifier = obj2;
        this.$orientation = obj3;
        this.$pages = function;
        this.$$changed = i;
        this.$$default = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$Pager$2(Function1 function1, Function1 function12, List list, Function1 function13, int i, int i2) {
        super(2);
        this.$r8$classId = 5;
        this.$pages = function1;
        this.$state = function12;
        this.$modifier = list;
        this.$orientation = function13;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$$changed;
        int i3 = this.$r8$classId;
        Function function = this.$pages;
        Object obj = this.$orientation;
        Object obj2 = this.$modifier;
        Object obj3 = this.$state;
        switch (i3) {
            case 0:
                ResultKt.Pager((PagerState) obj3, (Modifier) obj2, (Orientation) obj, (Function1) function, composer, _UtilKt.updateChangedFlags(i2 | 1), this.$$default);
                break;
            case 1:
                ActualKt.LazyLayout((LazyLayoutItemProvider) obj3, (Modifier) obj2, (LazyLayoutPrefetchState) obj, (Function2) function, composer, _UtilKt.updateChangedFlags(i2 | 1), this.$$default);
                break;
            case 2:
                ResultKt.MaterialTheme((ColorScheme) obj3, (Shapes) obj2, (Typography) obj, (Function2) function, composer, i2 | 1, this.$$default);
                break;
            case 3:
                AndroidPopup_androidKt.Popup((PopupPositionProvider) obj3, (Function0) obj2, (PopupProperties) obj, (Function2) function, composer, _UtilKt.updateChangedFlags(i2 | 1), this.$$default);
                break;
            case 4:
                _UtilKt.ProgressPopup((Function0) obj3, (Function2) obj2, (Function2) obj, (Function2) function, composer, _UtilKt.updateChangedFlags(i2 | 1), this.$$default);
                break;
            case 5:
                ResultKt.GroupOverview((Function1) function, (Function1) obj3, (List) obj2, (Function1) obj, i2, composer, _UtilKt.updateChangedFlags(this.$$default | 1));
                break;
            case 6:
                Okio.Categories((Category) obj3, (Function1) function, (LaunchMode) obj, (Modifier) obj2, composer, _UtilKt.updateChangedFlags(i2 | 1), this.$$default);
                break;
            default:
                ActualKt.BasicUniqueListEditor((UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1) obj3, (Function2) obj2, (Function1) function, (Function1) obj, composer, _UtilKt.updateChangedFlags(i2 | 1), this.$$default);
                break;
        }
    }
}
