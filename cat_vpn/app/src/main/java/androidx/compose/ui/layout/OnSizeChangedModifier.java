package androidx.compose.ui.layout;

import androidx.compose.ui.unit.IntSize;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class OnSizeChangedModifier extends Utf8 implements OnRemeasuredModifier {
    public final Function1 onSizeChanged;
    public long previousSize = UnsignedKt.IntSize(Integer.MIN_VALUE, Integer.MIN_VALUE);

    public OnSizeChangedModifier(Function1 function1) {
        this.onSizeChanged = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnSizeChangedModifier)) {
            return false;
        }
        return UnsignedKt.areEqual(this.onSizeChanged, ((OnSizeChangedModifier) obj).onSizeChanged);
    }

    public final int hashCode() {
        return this.onSizeChanged.hashCode();
    }

    @Override // androidx.compose.ui.layout.OnRemeasuredModifier
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public final void mo19onRemeasuredozmzZPI(long j) {
        if (IntSize.m467equalsimpl0(this.previousSize, j)) {
            return;
        }
        this.onSizeChanged.invoke(new IntSize(j));
        this.previousSize = j;
    }
}
