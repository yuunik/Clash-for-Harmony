package androidx.compose.foundation;

import android.widget.EdgeEffect;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.UnsignedKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class DrawOverscrollModifier extends Utf8 implements DrawModifier {
    public final AndroidEdgeEffectOverscrollEffect overscrollEffect;

    public DrawOverscrollModifier(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect) {
        this.overscrollEffect = androidEdgeEffectOverscrollEffect;
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public final void draw(ContentDrawScope contentDrawScope) {
        boolean zDrawLeft;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.overscrollEffect;
        if (Size.m215isEmptyimpl(androidEdgeEffectOverscrollEffect.containerSize)) {
            return;
        }
        Canvas canvas = layoutNodeDrawScope.canvasDrawScope.drawContext.getCanvas();
        androidEdgeEffectOverscrollEffect.redrawSignal.getValue();
        android.graphics.Canvas canvas2 = AndroidCanvas_androidKt.EmptyCanvas;
        android.graphics.Canvas canvas3 = ((AndroidCanvas) canvas).internalCanvas;
        EdgeEffect edgeEffect = androidEdgeEffectOverscrollEffect.leftEffectNegation;
        boolean z = true;
        if (!(Utf8.getDistanceCompat(edgeEffect) == 0.0f)) {
            androidEdgeEffectOverscrollEffect.drawRight(contentDrawScope, edgeEffect, canvas3);
            edgeEffect.finish();
        }
        EdgeEffect edgeEffect2 = androidEdgeEffectOverscrollEffect.leftEffect;
        if (edgeEffect2.isFinished()) {
            zDrawLeft = false;
        } else {
            zDrawLeft = androidEdgeEffectOverscrollEffect.drawLeft(contentDrawScope, edgeEffect2, canvas3);
            Utf8.onPullDistanceCompat(edgeEffect, Utf8.getDistanceCompat(edgeEffect2));
        }
        EdgeEffect edgeEffect3 = androidEdgeEffectOverscrollEffect.topEffectNegation;
        if (!(Utf8.getDistanceCompat(edgeEffect3) == 0.0f)) {
            androidEdgeEffectOverscrollEffect.drawBottom(contentDrawScope, edgeEffect3, canvas3);
            edgeEffect3.finish();
        }
        EdgeEffect edgeEffect4 = androidEdgeEffectOverscrollEffect.topEffect;
        boolean zIsFinished = edgeEffect4.isFinished();
        OverscrollConfiguration overscrollConfiguration = androidEdgeEffectOverscrollEffect.overscrollConfig;
        if (!zIsFinished) {
            int iSave = canvas3.save();
            canvas3.translate(0.0f, ((LayoutNodeDrawScope) contentDrawScope).mo36toPx0680j_4(overscrollConfiguration.drawPadding.top));
            boolean zDraw = edgeEffect4.draw(canvas3);
            canvas3.restoreToCount(iSave);
            zDrawLeft = zDraw || zDrawLeft;
            Utf8.onPullDistanceCompat(edgeEffect3, Utf8.getDistanceCompat(edgeEffect4));
        }
        EdgeEffect edgeEffect5 = androidEdgeEffectOverscrollEffect.rightEffectNegation;
        if (!(Utf8.getDistanceCompat(edgeEffect5) == 0.0f)) {
            androidEdgeEffectOverscrollEffect.drawLeft(contentDrawScope, edgeEffect5, canvas3);
            edgeEffect5.finish();
        }
        EdgeEffect edgeEffect6 = androidEdgeEffectOverscrollEffect.rightEffect;
        if (!edgeEffect6.isFinished()) {
            zDrawLeft = androidEdgeEffectOverscrollEffect.drawRight(contentDrawScope, edgeEffect6, canvas3) || zDrawLeft;
            Utf8.onPullDistanceCompat(edgeEffect5, Utf8.getDistanceCompat(edgeEffect6));
        }
        EdgeEffect edgeEffect7 = androidEdgeEffectOverscrollEffect.bottomEffectNegation;
        if (!(Utf8.getDistanceCompat(edgeEffect7) == 0.0f)) {
            int iSave2 = canvas3.save();
            canvas3.translate(0.0f, ((LayoutNodeDrawScope) contentDrawScope).mo36toPx0680j_4(overscrollConfiguration.drawPadding.top));
            edgeEffect7.draw(canvas3);
            canvas3.restoreToCount(iSave2);
            edgeEffect7.finish();
        }
        EdgeEffect edgeEffect8 = androidEdgeEffectOverscrollEffect.bottomEffect;
        if (!edgeEffect8.isFinished()) {
            if (!androidEdgeEffectOverscrollEffect.drawBottom(contentDrawScope, edgeEffect8, canvas3) && !zDrawLeft) {
                z = false;
            }
            Utf8.onPullDistanceCompat(edgeEffect7, Utf8.getDistanceCompat(edgeEffect8));
            zDrawLeft = z;
        }
        if (zDrawLeft) {
            androidEdgeEffectOverscrollEffect.invalidateOverscroll();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawOverscrollModifier)) {
            return false;
        }
        return UnsignedKt.areEqual(this.overscrollEffect, ((DrawOverscrollModifier) obj).overscrollEffect);
    }

    public final int hashCode() {
        return this.overscrollEffect.hashCode();
    }

    public final String toString() {
        return "DrawOverscrollModifier(overscrollEffect=" + this.overscrollEffect + ')';
    }
}
