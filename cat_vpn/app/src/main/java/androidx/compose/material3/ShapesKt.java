package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.DpCornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.startup.StartupException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShapesKt {
    public static final StaticProvidableCompositionLocal LocalShapes = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE);

    public static final Shape toShape(int i, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-612531606);
        Shapes shapes = (Shapes) composerImpl.consume(LocalShapes);
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        CornerBasedShape cornerBasedShape = shapes.large;
        CornerBasedShape cornerBasedShape2 = shapes.extraSmall;
        CornerBasedShape cornerBasedShape3 = shapes.extraLarge;
        Shape pVar = cornerBasedShape;
        switch (i2) {
            case 0:
                pVar = cornerBasedShape3;
                break;
            case 1:
                pVar = top(cornerBasedShape3);
                break;
            case 2:
                pVar = cornerBasedShape2;
                break;
            case 3:
                pVar = top(cornerBasedShape2);
                break;
            case 4:
                pVar = RoundedCornerShapeKt.CircleShape;
                break;
            case 5:
                break;
            case 6:
                float f = (float) 0.0d;
                pVar = CornerBasedShape.copy$default(cornerBasedShape, new DpCornerSize(f), null, new DpCornerSize(f), 6);
                break;
            case 7:
                pVar = top(cornerBasedShape);
                break;
            case 8:
                pVar = shapes.medium;
                break;
            case 9:
                pVar = Matrix.RectangleShape;
                break;
            case 10:
                pVar = shapes.small;
                break;
            default:
                throw new StartupException();
        }
        composerImpl.end(false);
        return pVar;
    }

    public static final RoundedCornerShape top(CornerBasedShape cornerBasedShape) {
        float f = (float) 0.0d;
        return CornerBasedShape.copy$default(cornerBasedShape, null, new DpCornerSize(f), new DpCornerSize(f), 3);
    }
}
