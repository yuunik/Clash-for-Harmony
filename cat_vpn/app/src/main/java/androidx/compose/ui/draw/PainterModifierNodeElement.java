package androidx.compose.ui.draw;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.UnsignedKt;
import rikka.sui.Sui;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class PainterModifierNodeElement extends ModifierNodeElement {
    public final Alignment alignment;
    public final float alpha;
    public final ColorFilter colorFilter;
    public final ContentScale contentScale;
    public final Painter painter;
    public final boolean sizeToIntrinsics;

    public PainterModifierNodeElement(Painter painter, boolean z, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.painter = painter;
        this.sizeToIntrinsics = z;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f;
        this.colorFilter = colorFilter;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new PainterModifierNode(this.painter, this.sizeToIntrinsics, this.alignment, this.contentScale, this.alpha, this.colorFilter);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterModifierNodeElement)) {
            return false;
        }
        PainterModifierNodeElement painterModifierNodeElement = (PainterModifierNodeElement) obj;
        return UnsignedKt.areEqual(this.painter, painterModifierNodeElement.painter) && this.sizeToIntrinsics == painterModifierNodeElement.sizeToIntrinsics && UnsignedKt.areEqual(this.alignment, painterModifierNodeElement.alignment) && UnsignedKt.areEqual(this.contentScale, painterModifierNodeElement.contentScale) && Float.compare(this.alpha, painterModifierNodeElement.alpha) == 0 && UnsignedKt.areEqual(this.colorFilter, painterModifierNodeElement.colorFilter);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final boolean getAutoInvalidate() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    public final int hashCode() {
        int iHashCode = this.painter.hashCode() * 31;
        boolean z = this.sizeToIntrinsics;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iM = _BOUNDARY$$ExternalSyntheticOutline0.m(this.alpha, (this.contentScale.hashCode() + ((this.alignment.hashCode() + ((iHashCode + r1) * 31)) * 31)) * 31, 31);
        ColorFilter colorFilter = this.colorFilter;
        return iM + (colorFilter == null ? 0 : colorFilter.hashCode());
    }

    public final String toString() {
        return "PainterModifierNodeElement(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node update(Modifier.Node node) {
        PainterModifierNode painterModifierNode = (PainterModifierNode) node;
        boolean z = painterModifierNode.sizeToIntrinsics;
        Painter painter = this.painter;
        boolean z2 = this.sizeToIntrinsics;
        boolean z3 = z != z2 || (z2 && !Size.m211equalsimpl0(painterModifierNode.painter.mo322getIntrinsicSizeNHjbRc(), painter.mo322getIntrinsicSizeNHjbRc()));
        painterModifierNode.painter = painter;
        painterModifierNode.sizeToIntrinsics = z2;
        painterModifierNode.alignment = this.alignment;
        painterModifierNode.contentScale = this.contentScale;
        painterModifierNode.alpha = this.alpha;
        painterModifierNode.colorFilter = this.colorFilter;
        if (z3) {
            Sui.requireLayoutNode(painterModifierNode).invalidateMeasurements$ui_release();
        }
        Sui.invalidateDraw(painterModifierNode);
        return painterModifierNode;
    }
}
