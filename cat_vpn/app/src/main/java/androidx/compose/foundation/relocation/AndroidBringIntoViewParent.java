package androidx.compose.foundation.relocation;

import android.view.View;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidBringIntoViewParent implements BringIntoViewParent {
    public final View view;

    public AndroidBringIntoViewParent(View view) {
        this.view = view;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewParent
    public final Object bringChildIntoView(LayoutCoordinates layoutCoordinates, Function0 function0, Continuation continuation) {
        long jMo337localToRootMKHz9U = layoutCoordinates.mo337localToRootMKHz9U(Offset.Zero);
        Rect rect = (Rect) function0.invoke();
        Unit unit = Unit.INSTANCE;
        if (rect != null) {
            Rect rectM210translatek4lQ0M = rect.m210translatek4lQ0M(jMo337localToRootMKHz9U);
            this.view.requestRectangleOnScreen(new android.graphics.Rect((int) rectM210translatek4lQ0M.left, (int) rectM210translatek4lQ0M.top, (int) rectM210translatek4lQ0M.right, (int) rectM210translatek4lQ0M.bottom), false);
        }
        return unit;
    }
}
