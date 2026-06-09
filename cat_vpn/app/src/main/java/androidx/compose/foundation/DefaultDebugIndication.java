package androidx.compose.foundation;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.foundation.interaction.HoverInteractionKt$collectIsHoveredAsState$1$1;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDebugIndication implements Indication {
    public static final DefaultDebugIndication INSTANCE = new DefaultDebugIndication();

    public final class DefaultDebugIndicationInstance implements IndicationInstance {
        public final State isFocused;
        public final State isHovered;
        public final State isPressed;

        public DefaultDebugIndicationInstance(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            this.isPressed = mutableState;
            this.isHovered = mutableState2;
            this.isFocused = mutableState3;
        }

        @Override // androidx.compose.foundation.IndicationInstance
        public final void drawIndication(ContentDrawScope contentDrawScope) {
            long j;
            float f;
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            layoutNodeDrawScope.drawContent();
            if (((Boolean) this.isPressed.getValue()).booleanValue()) {
                j = Color.Black;
                f = 0.3f;
            } else {
                if (!((Boolean) this.isHovered.getValue()).booleanValue() && !((Boolean) this.isFocused.getValue()).booleanValue()) {
                    return;
                }
                j = Color.Black;
                f = 0.1f;
            }
            DrawScope.m316drawRectnJ9OG0$default(contentDrawScope, Matrix.Color(Color.m257getRedimpl(j), Color.m256getGreenimpl(j), Color.m254getBlueimpl(j), f, Color.m255getColorSpaceimpl(j)), 0L, layoutNodeDrawScope.mo321getSizeNHjbRc(), 122);
        }
    }

    @Override // androidx.compose.foundation.Indication
    public final IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1683566979);
        MutableState mutableStateCollectIsPressedAsState = ResultKt.collectIsPressedAsState(interactionSource, composerImpl, 0);
        composerImpl.startReplaceableGroup(1206586544);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objNextSlot == artificialStackFrames) {
            objNextSlot = _UtilKt.mutableStateOf$default(Boolean.FALSE);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot;
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(interactionSource) | composerImpl.changed(mutableState);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new HoverInteractionKt$collectIsHoveredAsState$1$1(interactionSource, mutableState, null);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        UnsignedKt.LaunchedEffect(interactionSource, (Function2) objNextSlot2, composerImpl);
        composerImpl.end(false);
        MutableState mutableStateCollectIsFocusedAsState = Okio.collectIsFocusedAsState(interactionSource, composerImpl, 0);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged2 = composerImpl.changed(interactionSource);
        Object objNextSlot3 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot3 == artificialStackFrames) {
            objNextSlot3 = new DefaultDebugIndicationInstance(mutableStateCollectIsPressedAsState, mutableState, mutableStateCollectIsFocusedAsState);
            composerImpl.updateValue(objNextSlot3);
        }
        composerImpl.end(false);
        DefaultDebugIndicationInstance defaultDebugIndicationInstance = (DefaultDebugIndicationInstance) objNextSlot3;
        composerImpl.end(false);
        return defaultDebugIndicationInstance;
    }
}
