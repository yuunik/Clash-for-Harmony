package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.CompositionKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class VectorPainter extends Painter {
    public Composition composition;
    public float currentAlpha;
    public ColorFilter currentColorFilter;
    public final ParcelableSnapshotMutableState isDirty$delegate;
    public final VectorComponent vector;
    public final ParcelableSnapshotMutableState size$delegate = _UtilKt.mutableStateOf$default(new Size(Size.Zero));
    public final ParcelableSnapshotMutableState autoMirror$delegate = _UtilKt.mutableStateOf$default(Boolean.FALSE);

    public VectorPainter() {
        VectorComponent vectorComponent = new VectorComponent();
        vectorComponent.invalidateCallback = new LayoutNode$_foldedChildren$1(15, this);
        this.vector = vectorComponent;
        this.isDirty$delegate = _UtilKt.mutableStateOf$default(Boolean.TRUE);
        this.currentAlpha = 1.0f;
    }

    public final void RenderVector$ui_release(final String str, final float f, final float f2, final Function4 function4, Composer composer, final int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1264894527);
        VectorComponent vectorComponent = this.vector;
        GroupComponent groupComponent = vectorComponent.root;
        groupComponent.name = str;
        groupComponent.invalidate();
        if (!(vectorComponent.viewportWidth == f)) {
            vectorComponent.viewportWidth = f;
            vectorComponent.isDirty = true;
            vectorComponent.invalidateCallback.invoke();
        }
        if (!(vectorComponent.viewportHeight == f2)) {
            vectorComponent.viewportHeight = f2;
            vectorComponent.isDirty = true;
            vectorComponent.invalidateCallback.invoke();
        }
        ComposerImpl.CompositionContextImpl compositionContextImplRememberCompositionContext = _UtilKt.rememberCompositionContext(composerImpl);
        Composition compositionImpl = this.composition;
        if (compositionImpl == null || compositionImpl.isDisposed()) {
            VectorApplier vectorApplier = new VectorApplier(vectorComponent.root);
            Object obj = CompositionKt.PendingApplyNoModifications;
            compositionImpl = new CompositionImpl(compositionContextImplRememberCompositionContext, vectorApplier);
        }
        this.composition = compositionImpl;
        compositionImpl.setContent(Okio.composableLambdaInstance(new VectorPainter$composeVector$1(function4, 0, this), true, -1916507005));
        UnsignedKt.DisposableEffect(compositionImpl, new MagnifierKt$magnifier$4.AnonymousClass3(27, compositionImpl), composerImpl);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$RenderVector$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                this.$tmp0_rcvr.RenderVector$ui_release(str, f, f2, function4, (Composer) obj2, _UtilKt.updateChangedFlags(i | 1));
                return Unit.INSTANCE;
            }
        };
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void applyAlpha(float f) {
        this.currentAlpha = f;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void applyColorFilter(ColorFilter colorFilter) {
        this.currentColorFilter = colorFilter;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public final long mo322getIntrinsicSizeNHjbRc() {
        return ((Size) this.size$delegate.getValue()).packedValue;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(DrawScope drawScope) {
        ColorFilter colorFilter = this.currentColorFilter;
        VectorComponent vectorComponent = this.vector;
        if (colorFilter == null) {
            colorFilter = (ColorFilter) vectorComponent.intrinsicColorFilter$delegate.getValue();
        }
        if (((Boolean) this.autoMirror$delegate.getValue()).booleanValue() && drawScope.getLayoutDirection() == LayoutDirection.Rtl) {
            long jMo320getCenterF1C5BW0 = drawScope.mo320getCenterF1C5BW0();
            CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
            long jM304getSizeNHjbRc = drawContext.m304getSizeNHjbRc();
            drawContext.getCanvas().save();
            drawContext.transform.m307scale0AR0LA0(jMo320getCenterF1C5BW0);
            vectorComponent.draw(drawScope, this.currentAlpha, colorFilter);
            drawContext.getCanvas().restore();
            drawContext.m305setSizeuvyYCjk(jM304getSizeNHjbRc);
        } else {
            vectorComponent.draw(drawScope, this.currentAlpha, colorFilter);
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.isDirty$delegate;
        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
            parcelableSnapshotMutableState.setValue(Boolean.FALSE);
        }
    }
}
