package com.github.kr328.clash.app.window.overlays;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Alignment;
import com.github.kr328.clash.app.text.TextKt$LocalI18n$1;
import com.github.kr328.clash.app.window.insets.InsetsControllerKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class OverlaysHostKt {
    public static final StaticProvidableCompositionLocal LocalOverlaysHostsState = new StaticProvidableCompositionLocal(TextKt$LocalI18n$1.INSTANCE$8);

    /* JADX INFO: renamed from: com.github.kr328.clash.app.window.overlays.OverlaysHostKt$OverlaysHost$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ int $$dirty;
        public final /* synthetic */ Function2 $block;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ OverlaysHostState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(OverlaysHostState overlaysHostState, Function2 function2, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$state = overlaysHostState;
            this.$block = function2;
            this.$$dirty = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
        @Override // kotlin.jvm.functions.Function2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 262
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.window.overlays.OverlaysHostKt.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /* JADX INFO: renamed from: Overlay-4pNj0vI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m542Overlay4pNj0vI(final kotlin.jvm.functions.Function0 r22, com.github.kr328.clash.app.window.overlays.OverlayType r23, androidx.compose.animation.EnterTransitionImpl r24, androidx.compose.animation.ExitTransitionImpl r25, androidx.compose.ui.Alignment r26, long r27, final kotlin.jvm.functions.Function2 r29, androidx.compose.runtime.Composer r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.window.overlays.OverlaysHostKt.m542Overlay4pNj0vI(kotlin.jvm.functions.Function0, com.github.kr328.clash.app.window.overlays.OverlayType, androidx.compose.animation.EnterTransitionImpl, androidx.compose.animation.ExitTransitionImpl, androidx.compose.ui.Alignment, long, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void OverlaysHost(Function2 function2, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(768153989);
        int i3 = 2;
        if ((i & 14) == 0) {
            i2 = (composerImpl.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            if (objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new OverlaysHostState();
                composerImpl.updateValue(objNextSlot);
            }
            int i4 = 0;
            composerImpl.end(false);
            OverlaysHostState overlaysHostState = (OverlaysHostState) objNextSlot;
            composerImpl.startReplaceableGroup(1868581102);
            if (!overlaysHostState.overlays.isEmpty()) {
                InsetsControllerKt.acquireDrawingUnderInsets(composerImpl, 0);
            }
            composerImpl.end(false);
            _UtilKt.CompositionLocalProvider(new ProvidedValue[]{LocalOverlaysHostsState.provides(overlaysHostState)}, Okio.composableLambda(composerImpl, 404889157, new AnonymousClass1(overlaysHostState, function2, i2, i4)), composerImpl, 56);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupKt$Popup$1$1$1$1(function2, i, i3);
    }
}
