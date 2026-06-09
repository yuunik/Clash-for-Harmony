package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidEdgeEffectOverscrollEffect implements OverscrollEffect {
    public final List allEffects;
    public final EdgeEffect bottomEffect;
    public final EdgeEffect bottomEffectNegation;
    public long containerSize;
    public final Modifier effectModifier;
    public final boolean invalidationEnabled;
    public final EdgeEffect leftEffect;
    public final EdgeEffect leftEffectNegation;
    public final OverscrollConfiguration overscrollConfig;
    public PointerId pointerId;
    public Offset pointerPosition;
    public final ParcelableSnapshotMutableState redrawSignal;
    public final EdgeEffect rightEffect;
    public final EdgeEffect rightEffectNegation;
    public boolean scrollCycleInProgress;
    public final EdgeEffect topEffect;
    public final EdgeEffect topEffectNegation;

    public AndroidEdgeEffectOverscrollEffect(Context context, OverscrollConfiguration overscrollConfiguration) {
        this.overscrollConfig = overscrollConfiguration;
        EdgeEffect edgeEffectCreate = Utf8.create(context);
        this.topEffect = edgeEffectCreate;
        EdgeEffect edgeEffectCreate2 = Utf8.create(context);
        this.bottomEffect = edgeEffectCreate2;
        EdgeEffect edgeEffectCreate3 = Utf8.create(context);
        this.leftEffect = edgeEffectCreate3;
        EdgeEffect edgeEffectCreate4 = Utf8.create(context);
        this.rightEffect = edgeEffectCreate4;
        List listListOf = Sui.listOf(edgeEffectCreate3, edgeEffectCreate, edgeEffectCreate4, edgeEffectCreate2);
        this.allEffects = listListOf;
        this.topEffectNegation = Utf8.create(context);
        this.bottomEffectNegation = Utf8.create(context);
        this.leftEffectNegation = Utf8.create(context);
        this.rightEffectNegation = Utf8.create(context);
        int size = listListOf.size();
        for (int i = 0; i < size; i++) {
            ((EdgeEffect) listListOf.get(i)).setColor(Matrix.m274toArgb8_81llA(this.overscrollConfig.glowColor));
        }
        Unit unit = Unit.INSTANCE;
        this.redrawSignal = new ParcelableSnapshotMutableState(unit, NeverEqualPolicy.INSTANCE);
        this.invalidationEnabled = true;
        this.containerSize = Size.Zero;
        this.effectModifier = LayoutKt.onSizeChanged(SuspendingPointerInputFilterKt.pointerInput(AndroidOverscrollKt.StretchOverscrollNonClippingLayer, unit, new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null)), new Function1() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$onNewSize$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j = ((IntSize) obj).packedValue;
                long jM567toSizeozmzZPI = UnsignedKt.m567toSizeozmzZPI(j);
                AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.this$0;
                boolean z = !Size.m211equalsimpl0(jM567toSizeozmzZPI, androidEdgeEffectOverscrollEffect.containerSize);
                androidEdgeEffectOverscrollEffect.containerSize = UnsignedKt.m567toSizeozmzZPI(j);
                if (z) {
                    int i2 = (int) (j >> 32);
                    androidEdgeEffectOverscrollEffect.topEffect.setSize(i2, IntSize.m468getHeightimpl(j));
                    androidEdgeEffectOverscrollEffect.bottomEffect.setSize(i2, IntSize.m468getHeightimpl(j));
                    androidEdgeEffectOverscrollEffect.leftEffect.setSize(IntSize.m468getHeightimpl(j), i2);
                    androidEdgeEffectOverscrollEffect.rightEffect.setSize(IntSize.m468getHeightimpl(j), i2);
                    androidEdgeEffectOverscrollEffect.topEffectNegation.setSize(i2, IntSize.m468getHeightimpl(j));
                    androidEdgeEffectOverscrollEffect.bottomEffectNegation.setSize(i2, IntSize.m468getHeightimpl(j));
                    androidEdgeEffectOverscrollEffect.leftEffectNegation.setSize(IntSize.m468getHeightimpl(j), i2);
                    androidEdgeEffectOverscrollEffect.rightEffectNegation.setSize(IntSize.m468getHeightimpl(j), i2);
                }
                if (z) {
                    androidEdgeEffectOverscrollEffect.invalidateOverscroll();
                    androidEdgeEffectOverscrollEffect.animateToRelease();
                }
                return Unit.INSTANCE;
            }
        }).then(new DrawOverscrollModifier(this));
    }

    public final void animateToRelease() {
        List list = this.allEffects;
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i);
            edgeEffect.onRelease();
            z = edgeEffect.isFinished() || z;
        }
        if (z) {
            invalidateOverscroll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a5 A[PHI: r4 r6
  0x01a5: PHI (r4v31 int) = (r4v30 int), (r4v30 int), (r4v44 int), (r4v44 int) binds: [B:115:0x019c, B:118:0x01a3, B:107:0x017d, B:110:0x0184] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r6v2 android.widget.EdgeEffect) = 
  (r6v1 android.widget.EdgeEffect)
  (r6v1 android.widget.EdgeEffect)
  (r6v6 android.widget.EdgeEffect)
  (r6v6 android.widget.EdgeEffect)
 binds: [B:115:0x019c, B:118:0x01a3, B:107:0x017d, B:110:0x0184] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e4 A[PHI: r4 r6
  0x01e4: PHI (r4v39 int) = (r4v38 int), (r4v38 int), (r4v42 int), (r4v42 int) binds: [B:131:0x01db, B:134:0x01e2, B:123:0x01bc, B:126:0x01c3] A[DONT_GENERATE, DONT_INLINE]
  0x01e4: PHI (r6v4 android.widget.EdgeEffect) = 
  (r6v3 android.widget.EdgeEffect)
  (r6v3 android.widget.EdgeEffect)
  (r6v5 android.widget.EdgeEffect)
  (r6v5 android.widget.EdgeEffect)
 binds: [B:131:0x01db, B:134:0x01e2, B:123:0x01bc, B:126:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3 A[PHI: r14 r15
  0x00c3: PHI (r14v2 android.widget.EdgeEffect) = 
  (r14v1 android.widget.EdgeEffect)
  (r14v1 android.widget.EdgeEffect)
  (r14v12 android.widget.EdgeEffect)
  (r14v12 android.widget.EdgeEffect)
 binds: [B:51:0x00ba, B:54:0x00c1, B:34:0x008a, B:37:0x0091] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r15v10 int) = (r15v7 int), (r15v7 int), (r15v20 int), (r15v20 int) binds: [B:51:0x00ba, B:54:0x00c1, B:34:0x008a, B:37:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012d A[PHI: r7 r15
  0x012d: PHI (r7v13 int) = (r7v10 int), (r7v10 int), (r7v17 int), (r7v17 int) binds: [B:87:0x0124, B:90:0x012b, B:70:0x00f4, B:73:0x00fb] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r15v12 android.widget.EdgeEffect) = 
  (r15v11 android.widget.EdgeEffect)
  (r15v11 android.widget.EdgeEffect)
  (r15v13 android.widget.EdgeEffect)
  (r15v13 android.widget.EdgeEffect)
 binds: [B:87:0x0124, B:90:0x012b, B:70:0x00f4, B:73:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0145  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo9applyToFlingBMRW4eQ(long r19, androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.mo9applyToFlingBMRW4eQ(long, androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0105  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long mo10applyToScrollRhakbz0(long r24, int r26, androidx.compose.runtime.RecomposeScopeImpl$end$1$2 r27) {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.mo10applyToScrollRhakbz0(long, int, androidx.compose.runtime.RecomposeScopeImpl$end$1$2):long");
    }

    public final boolean drawBottom(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-Size.m214getWidthimpl(this.containerSize), (-Size.m212getHeightimpl(this.containerSize)) + drawScope.mo36toPx0680j_4(this.overscrollConfig.drawPadding.bottom));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean drawLeft(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-Size.m212getHeightimpl(this.containerSize), drawScope.mo36toPx0680j_4(this.overscrollConfig.drawPadding.m53calculateLeftPaddingu2uoSUM(drawScope.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean drawRight(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iRoundToInt = ResultKt.roundToInt(Size.m214getWidthimpl(this.containerSize));
        float fM54calculateRightPaddingu2uoSUM = this.overscrollConfig.drawPadding.m54calculateRightPaddingu2uoSUM(drawScope.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, drawScope.mo36toPx0680j_4(fM54calculateRightPaddingu2uoSUM) + (-iRoundToInt));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final Modifier getEffectModifier() {
        return this.effectModifier;
    }

    public final void invalidateOverscroll() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(Unit.INSTANCE);
        }
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        List list = this.allEffects;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!((Build.VERSION.SDK_INT >= 31 ? Api31Impl.INSTANCE.getDistance((EdgeEffect) list.get(i)) : 0.0f) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: pullBottom-0a9Yr6o, reason: not valid java name */
    public final float m11pullBottom0a9Yr6o(long j, long j2) {
        float fM203getXimpl = Offset.m203getXimpl(j2) / Size.m214getWidthimpl(this.containerSize);
        float fOnPullDistance = -(Offset.m204getYimpl(j) / Size.m212getHeightimpl(this.containerSize));
        float f = 1 - fM203getXimpl;
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        EdgeEffect edgeEffect = this.bottomEffect;
        if (i >= 31) {
            fOnPullDistance = api31Impl.onPullDistance(edgeEffect, fOnPullDistance, f);
        } else {
            edgeEffect.onPull(fOnPullDistance, f);
        }
        return !((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect) : 0.0f) == 0.0f) ? Offset.m204getYimpl(j) : Size.m212getHeightimpl(this.containerSize) * (-fOnPullDistance);
    }

    /* JADX INFO: renamed from: pullLeft-0a9Yr6o, reason: not valid java name */
    public final float m12pullLeft0a9Yr6o(long j, long j2) {
        float fM204getYimpl = Offset.m204getYimpl(j2) / Size.m212getHeightimpl(this.containerSize);
        float fM203getXimpl = Offset.m203getXimpl(j) / Size.m214getWidthimpl(this.containerSize);
        float f = 1 - fM204getYimpl;
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        EdgeEffect edgeEffect = this.leftEffect;
        if (i >= 31) {
            fM203getXimpl = api31Impl.onPullDistance(edgeEffect, fM203getXimpl, f);
        } else {
            edgeEffect.onPull(fM203getXimpl, f);
        }
        return !((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect) : 0.0f) == 0.0f) ? Offset.m203getXimpl(j) : Size.m214getWidthimpl(this.containerSize) * fM203getXimpl;
    }

    /* JADX INFO: renamed from: pullRight-0a9Yr6o, reason: not valid java name */
    public final float m13pullRight0a9Yr6o(long j, long j2) {
        float fM204getYimpl = Offset.m204getYimpl(j2) / Size.m212getHeightimpl(this.containerSize);
        float fOnPullDistance = -(Offset.m203getXimpl(j) / Size.m214getWidthimpl(this.containerSize));
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        EdgeEffect edgeEffect = this.rightEffect;
        if (i >= 31) {
            fOnPullDistance = api31Impl.onPullDistance(edgeEffect, fOnPullDistance, fM204getYimpl);
        } else {
            edgeEffect.onPull(fOnPullDistance, fM204getYimpl);
        }
        return !(((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect) : 0.0f) > 0.0f ? 1 : ((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect) : 0.0f) == 0.0f ? 0 : -1)) == 0) ? Offset.m203getXimpl(j) : Size.m214getWidthimpl(this.containerSize) * (-fOnPullDistance);
    }

    /* JADX INFO: renamed from: pullTop-0a9Yr6o, reason: not valid java name */
    public final float m14pullTop0a9Yr6o(long j, long j2) {
        float fM203getXimpl = Offset.m203getXimpl(j2) / Size.m214getWidthimpl(this.containerSize);
        float fM204getYimpl = Offset.m204getYimpl(j) / Size.m212getHeightimpl(this.containerSize);
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        EdgeEffect edgeEffect = this.topEffect;
        if (i >= 31) {
            fM204getYimpl = api31Impl.onPullDistance(edgeEffect, fM204getYimpl, fM203getXimpl);
        } else {
            edgeEffect.onPull(fM204getYimpl, fM203getXimpl);
        }
        return !(((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect) : 0.0f) > 0.0f ? 1 : ((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect) : 0.0f) == 0.0f ? 0 : -1)) == 0) ? Offset.m204getYimpl(j) : Size.m212getHeightimpl(this.containerSize) * fM204getYimpl;
    }
}
