package androidx.compose.ui.text;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt$ShaderBrush$1;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class MultiParagraph {
    public final boolean didExceedMaxLines;
    public final float height;
    public final MultiParagraphIntrinsics intrinsics;
    public final int lineCount;
    public final int maxLines;
    public final ArrayList paragraphInfoList;
    public final ArrayList placeholderRects;
    public final float width;

    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j, int i, boolean z) {
        boolean z2;
        int iM450getMaxHeightimpl;
        this.intrinsics = multiParagraphIntrinsics;
        this.maxLines = i;
        if (!(Constraints.m453getMinWidthimpl(j) == 0 && Constraints.m452getMinHeightimpl(j) == 0)) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = multiParagraphIntrinsics.infoList;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        while (i2 < size) {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) arrayList2.get(i2);
            ParagraphIntrinsics paragraphIntrinsics = paragraphIntrinsicInfo.intrinsics;
            int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
            if (Constraints.m446getHasBoundedHeightimpl(j)) {
                iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j) - ((int) Math.ceil(f));
                if (iM450getMaxHeightimpl < 0) {
                    iM450getMaxHeightimpl = 0;
                }
            } else {
                iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
            }
            AndroidParagraph androidParagraph = new AndroidParagraph((AndroidParagraphIntrinsics) paragraphIntrinsics, this.maxLines - i3, z, Utf8.Constraints$default(iM451getMaxWidthimpl, iM450getMaxHeightimpl, 5));
            float height = androidParagraph.getHeight() + f;
            TextLayout textLayout = androidParagraph.layout;
            int i4 = i3 + textLayout.lineCount;
            arrayList.add(new ParagraphInfo(androidParagraph, paragraphIntrinsicInfo.startIndex, paragraphIntrinsicInfo.endIndex, i3, i4, f, height));
            if (textLayout.didExceedMaxLines) {
                i3 = i4;
            } else {
                i3 = i4;
                if (i3 != this.maxLines || i2 == Sui.getLastIndex(this.intrinsics.infoList)) {
                    i2++;
                    f = height;
                }
            }
            f = height;
            z2 = true;
            break;
        }
        z2 = false;
        this.height = f;
        this.lineCount = i3;
        this.didExceedMaxLines = z2;
        this.paragraphInfoList = arrayList;
        this.width = Constraints.m451getMaxWidthimpl(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i5);
            List list = paragraphInfo.paragraph.placeholderRects;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i6 = 0; i6 < size3; i6++) {
                Rect rect = (Rect) list.get(i6);
                arrayList4.add(rect != null ? rect.m210translatek4lQ0M(ActualKt.Offset(0.0f, paragraphInfo.top)) : null);
            }
            CollectionsKt__ReversedViewsKt.addAll(arrayList4, arrayList3);
        }
        if (arrayList3.size() < this.intrinsics.placeholders.size()) {
            int size4 = this.intrinsics.placeholders.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i7 = 0; i7 < size4; i7++) {
                arrayList5.add(null);
            }
            arrayList3 = CollectionsKt___CollectionsKt.plus((Collection) arrayList5, (Collection) arrayList3);
        }
        this.placeholderRects = arrayList3;
    }

    /* JADX INFO: renamed from: paint-LG529CI$default, reason: not valid java name */
    public static void m419paintLG529CI$default(MultiParagraph multiParagraph, Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        multiParagraph.getClass();
        canvas.save();
        ArrayList arrayList = multiParagraph.paragraphInfoList;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i);
            AndroidParagraph androidParagraph = paragraphInfo.paragraph;
            AndroidParagraphIntrinsics androidParagraphIntrinsics = androidParagraph.paragraphIntrinsics;
            AndroidTextPaint androidTextPaint = androidParagraphIntrinsics.textPaint;
            AndroidPaint androidPaint = androidTextPaint.composePaint;
            int i2 = androidPaint._blendMode;
            if (j != Color.Unspecified) {
                androidPaint.m229setColor8_81llA(j);
                androidPaint.setShader(null);
            }
            androidTextPaint.setShadow(shadow);
            androidTextPaint.setTextDecoration(textDecoration);
            androidTextPaint.setDrawStyle(drawStyle);
            androidTextPaint.composePaint.m228setBlendModes9anfk8(3);
            androidParagraph.paint(canvas);
            androidParagraphIntrinsics.textPaint.composePaint.m228setBlendModes9anfk8(i2);
            canvas.translate(0.0f, paragraphInfo.paragraph.getHeight());
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: paint-hn5TExg$default, reason: not valid java name */
    public static void m420painthn5TExg$default(MultiParagraph multiParagraph, Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        multiParagraph.getClass();
        canvas.save();
        ArrayList arrayList = multiParagraph.paragraphInfoList;
        if (arrayList.size() <= 1 || (brush instanceof SolidColor)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i);
                paragraphInfo.paragraph.m417painthn5TExg(canvas, brush, f, shadow, textDecoration, drawStyle, 3);
                canvas.translate(0.0f, paragraphInfo.paragraph.getHeight());
            }
        } else if (brush instanceof BrushKt$ShaderBrush$1) {
            int size2 = arrayList.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i2 = 0; i2 < size2; i2++) {
                ParagraphInfo paragraphInfo2 = (ParagraphInfo) arrayList.get(i2);
                height += paragraphInfo2.paragraph.getHeight();
                fMax = Math.max(fMax, paragraphInfo2.paragraph.getWidth());
            }
            _UtilKt.Size(fMax, height);
            Matrix matrix = new Matrix();
            Shader shader = ((BrushKt$ShaderBrush$1) brush).$shader;
            shader.getLocalMatrix(matrix);
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                ParagraphInfo paragraphInfo3 = (ParagraphInfo) arrayList.get(i3);
                paragraphInfo3.paragraph.m417painthn5TExg(canvas, new BrushKt$ShaderBrush$1(shader), f, shadow, textDecoration, drawStyle, 3);
                AndroidParagraph androidParagraph = paragraphInfo3.paragraph;
                canvas.translate(0.0f, androidParagraph.getHeight());
                matrix.setTranslate(0.0f, -androidParagraph.getHeight());
                shader.setLocalMatrix(matrix);
            }
        }
        canvas.restore();
    }

    public final void requireIndexInRangeInclusiveEnd(int i) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.intrinsics;
        boolean z = false;
        if (i >= 0 && i <= multiParagraphIntrinsics.annotatedString.text.length()) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("offset(", i, ") is out of bounds [0, ");
        sbM1m.append(multiParagraphIntrinsics.annotatedString.length());
        sbM1m.append(']');
        throw new IllegalArgumentException(sbM1m.toString().toString());
    }

    public final void requireLineIndexInRange(int i) {
        int i2 = this.lineCount;
        boolean z = false;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        throw new IllegalArgumentException(("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')').toString());
    }
}
