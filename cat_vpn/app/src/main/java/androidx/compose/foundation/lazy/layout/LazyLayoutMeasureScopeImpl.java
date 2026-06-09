package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutMeasureScopeImpl implements MeasureScope {
    public final LazyLayoutItemContentFactory itemContentFactory;
    public final HashMap placeablesCache = new HashMap();
    public final LayoutNodeSubcompositionsState.Scope subcomposeMeasureScope;

    public LazyLayoutMeasureScopeImpl(LazyLayoutItemContentFactory lazyLayoutItemContentFactory, LayoutNodeSubcompositionsState.Scope scope) {
        this.itemContentFactory = lazyLayoutItemContentFactory;
        this.subcomposeMeasureScope = scope;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.subcomposeMeasureScope.density;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.subcomposeMeasureScope.fontScale;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final LayoutDirection getLayoutDirection() {
        return this.subcomposeMeasureScope.layoutDirection;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureScope.AnonymousClass1 layout(int i, int i2, Map map, Function1 function1) {
        return this.subcomposeMeasureScope.layout(i, i2, map, function1);
    }

    /* JADX INFO: renamed from: measure-0kLqBqw, reason: not valid java name */
    public final List m76measure0kLqBqw(long j, int i) {
        HashMap map = this.placeablesCache;
        List list = (List) map.get(Integer.valueOf(i));
        if (list != null) {
            return list;
        }
        LazyLayoutItemContentFactory lazyLayoutItemContentFactory = this.itemContentFactory;
        Object key = ((LazyLayoutItemProvider) lazyLayoutItemContentFactory.itemProvider.invoke()).getKey(i);
        List listSubcompose = this.subcomposeMeasureScope.subcompose(key, lazyLayoutItemContentFactory.getContent(i, key));
        int size = listSubcompose.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((Measurable) listSubcompose.get(i2)).mo333measureBRTryo0(j));
        }
        map.put(Integer.valueOf(i), arrayList);
        return arrayList;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public final int mo30roundToPx0680j_4(float f) {
        return this.subcomposeMeasureScope.mo30roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public final float mo31toDpGaN1DYA(long j) {
        return this.subcomposeMeasureScope.mo31toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo32toDpu2uoSUM(float f) {
        return this.subcomposeMeasureScope.mo32toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public final long mo34toDpSizekrfVVM(long j) {
        return this.subcomposeMeasureScope.mo34toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public final float mo35toPxR2X_6o(long j) {
        return this.subcomposeMeasureScope.mo35toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public final float mo36toPx0680j_4(float f) {
        return this.subcomposeMeasureScope.getDensity() * f;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public final long mo37toSizeXkaWNTQ(long j) {
        return this.subcomposeMeasureScope.mo37toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo33toDpu2uoSUM(int i) {
        return this.subcomposeMeasureScope.mo33toDpu2uoSUM(i);
    }
}
