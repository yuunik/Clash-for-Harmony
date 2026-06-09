package androidx.compose.ui.graphics.vector;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class ImageVector {
    public final boolean autoMirror;
    public final float defaultHeight;
    public final float defaultWidth;
    public final String name;
    public final VectorGroup root;
    public final int tintBlendMode;
    public final long tintColor;
    public final float viewportHeight;
    public final float viewportWidth;

    public final class Builder {
        public final boolean autoMirror;
        public final float defaultHeight;
        public final float defaultWidth;
        public boolean isConsumed;
        public final String name;
        public final ArrayList nodes;
        public final GroupParams root;
        public final int tintBlendMode;
        public final long tintColor;
        public final float viewportHeight;
        public final float viewportWidth;

        public final class GroupParams {
            public final List children;
            public final List clipPathData;
            public final String name;
            public final float pivotX;
            public final float pivotY;
            public final float rotate;
            public final float scaleX;
            public final float scaleY;
            public final float translationX;
            public final float translationY;

            public GroupParams() {
                int i = VectorKt.$r8$clinit;
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                this.name = "";
                this.rotate = 0.0f;
                this.pivotX = 0.0f;
                this.pivotY = 0.0f;
                this.scaleX = 1.0f;
                this.scaleY = 1.0f;
                this.translationX = 0.0f;
                this.translationY = 0.0f;
                this.clipPathData = emptyList;
                this.children = arrayList;
            }
        }

        public Builder(String str, float f, float f2, float f3, float f4) {
            long j = Color.Unspecified;
            this.name = str;
            this.defaultWidth = f;
            this.defaultHeight = f2;
            this.viewportWidth = f3;
            this.viewportHeight = f4;
            this.tintColor = j;
            this.tintBlendMode = 5;
            this.autoMirror = false;
            ArrayList arrayList = new ArrayList();
            this.nodes = arrayList;
            GroupParams groupParams = new GroupParams();
            this.root = groupParams;
            arrayList.add(groupParams);
        }

        /* JADX INFO: renamed from: addPath-oIyEayM$default, reason: not valid java name */
        public static void m323addPathoIyEayM$default(Builder builder, List list, int i, SolidColor solidColor, float f, int i2, float f2) {
            builder.ensureNotConsumed();
            ((GroupParams) builder.nodes.get(r0.size() - 1)).children.add(new VectorPath("", list, i, solidColor, 1.0f, null, 1.0f, f, 0, i2, f2, 0.0f, 1.0f, 0.0f));
        }

        public final ImageVector build() {
            ensureNotConsumed();
            while (true) {
                ArrayList arrayList = this.nodes;
                if (arrayList.size() <= 1) {
                    String str = this.name;
                    float f = this.defaultWidth;
                    float f2 = this.defaultHeight;
                    float f3 = this.viewportWidth;
                    float f4 = this.viewportHeight;
                    GroupParams groupParams = this.root;
                    ImageVector imageVector = new ImageVector(str, f, f2, f3, f4, new VectorGroup(groupParams.name, groupParams.rotate, groupParams.pivotX, groupParams.pivotY, groupParams.scaleX, groupParams.scaleY, groupParams.translationX, groupParams.translationY, groupParams.clipPathData, groupParams.children), this.tintColor, this.tintBlendMode, this.autoMirror);
                    this.isConsumed = true;
                    return imageVector;
                }
                ensureNotConsumed();
                GroupParams groupParams2 = (GroupParams) arrayList.remove(arrayList.size() - 1);
                ((GroupParams) arrayList.get(arrayList.size() - 1)).children.add(new VectorGroup(groupParams2.name, groupParams2.rotate, groupParams2.pivotX, groupParams2.pivotY, groupParams2.scaleX, groupParams2.scaleY, groupParams2.translationX, groupParams2.translationY, groupParams2.clipPathData, groupParams2.children));
            }
        }

        public final void ensureNotConsumed() {
            if (!(!this.isConsumed)) {
                throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
            }
        }
    }

    public ImageVector(String str, float f, float f2, float f3, float f4, VectorGroup vectorGroup, long j, int i, boolean z) {
        this.name = str;
        this.defaultWidth = f;
        this.defaultHeight = f2;
        this.viewportWidth = f3;
        this.viewportHeight = f4;
        this.root = vectorGroup;
        this.tintColor = j;
        this.tintBlendMode = i;
        this.autoMirror = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageVector)) {
            return false;
        }
        ImageVector imageVector = (ImageVector) obj;
        if (!UnsignedKt.areEqual(this.name, imageVector.name) || !Dp.m455equalsimpl0(this.defaultWidth, imageVector.defaultWidth) || !Dp.m455equalsimpl0(this.defaultHeight, imageVector.defaultHeight)) {
            return false;
        }
        if (!(this.viewportWidth == imageVector.viewportWidth)) {
            return false;
        }
        if ((this.viewportHeight == imageVector.viewportHeight) && UnsignedKt.areEqual(this.root, imageVector.root) && Color.m252equalsimpl0(this.tintColor, imageVector.tintColor)) {
            return (this.tintBlendMode == imageVector.tintBlendMode) && this.autoMirror == imageVector.autoMirror;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.root.hashCode() + _BOUNDARY$$ExternalSyntheticOutline0.m(this.viewportHeight, _BOUNDARY$$ExternalSyntheticOutline0.m(this.viewportWidth, _BOUNDARY$$ExternalSyntheticOutline0.m(this.defaultHeight, _BOUNDARY$$ExternalSyntheticOutline0.m(this.defaultWidth, this.name.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = Color.$r8$clinit;
        return Boolean.hashCode(this.autoMirror) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.tintBlendMode, _BOUNDARY$$ExternalSyntheticOutline0.m(this.tintColor, iHashCode, 31), 31);
    }
}
