package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;

/* JADX INFO: loaded from: classes.dex */
public interface RowScope {
    static Modifier weight$default(RowScope rowScope, Modifier modifier) {
        ((RowScopeInstance) rowScope).getClass();
        if (((double) 1.0f) > 0.0d) {
            return modifier.then(new LayoutWeightImpl(true));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
