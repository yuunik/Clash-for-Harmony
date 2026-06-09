package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.emoji2.text.EmojiProcessor;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public abstract class RippleIndicationInstance implements IndicationInstance {
    public final EmojiProcessor stateLayer;

    public RippleIndicationInstance(MutableState mutableState, boolean z) {
        this.stateLayer = new EmojiProcessor(mutableState, z);
    }

    public abstract void addRipple(PressInteraction$Press pressInteraction$Press, CoroutineScope coroutineScope);

    /* JADX INFO: renamed from: drawStateLayer-H2RKhps, reason: not valid java name */
    public final void m102drawStateLayerH2RKhps(float f, long j, DrawScope drawScope) {
        EmojiProcessor emojiProcessor = this.stateLayer;
        emojiProcessor.getClass();
        float fM98getRippleEndRadiuscSwnlzA = Float.isNaN(f) ? RippleAnimationKt.m98getRippleEndRadiuscSwnlzA(drawScope, emojiProcessor.mUseEmojiAsDefaultStyle, drawScope.mo321getSizeNHjbRc()) : drawScope.mo36toPx0680j_4(f);
        float fFloatValue = ((Number) ((Animatable) emojiProcessor.mMetadataRepo).getValue()).floatValue();
        if (fFloatValue > 0.0f) {
            long jColor = Matrix.Color(Color.m257getRedimpl(j), Color.m256getGreenimpl(j), Color.m254getBlueimpl(j), fFloatValue, Color.m255getColorSpaceimpl(j));
            if (!emojiProcessor.mUseEmojiAsDefaultStyle) {
                drawScope.mo293drawCircleVaOC9Bg(jColor, (120 & 2) != 0 ? Size.m213getMinDimensionimpl(drawScope.mo321getSizeNHjbRc()) / 2.0f : fM98getRippleEndRadiuscSwnlzA, (120 & 4) != 0 ? drawScope.mo320getCenterF1C5BW0() : 0L, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? Fill.INSTANCE : null, null, (120 & 64) != 0 ? 3 : 0);
                return;
            }
            float fM214getWidthimpl = Size.m214getWidthimpl(drawScope.mo321getSizeNHjbRc());
            float fM212getHeightimpl = Size.m212getHeightimpl(drawScope.mo321getSizeNHjbRc());
            CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
            long jM304getSizeNHjbRc = drawContext.m304getSizeNHjbRc();
            drawContext.getCanvas().save();
            drawContext.transform.m306clipRectN_I0leg(0.0f, 0.0f, fM214getWidthimpl, fM212getHeightimpl, 1);
            drawScope.mo293drawCircleVaOC9Bg(jColor, (120 & 2) != 0 ? Size.m213getMinDimensionimpl(drawScope.mo321getSizeNHjbRc()) / 2.0f : fM98getRippleEndRadiuscSwnlzA, (120 & 4) != 0 ? drawScope.mo320getCenterF1C5BW0() : 0L, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? Fill.INSTANCE : null, null, (120 & 64) != 0 ? 3 : 0);
            drawContext.getCanvas().restore();
            drawContext.m305setSizeuvyYCjk(jM304getSizeNHjbRc);
        }
    }

    public abstract void removeRipple(PressInteraction$Press pressInteraction$Press);
}
