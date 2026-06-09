package com.github.kr328.clash.app.window.overlays;

import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ProvidedValue;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.snackbar.SnackbarKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class PopupKt$Popup$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Function2 $content;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SnackbarHostState $snackbarHost;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PopupKt$Popup$1(SnackbarHostState snackbarHostState, Function2 function2, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$snackbarHost = snackbarHostState;
        this.$content = function2;
        this.$$dirty = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = 1;
        SnackbarHostState snackbarHostState = this.$snackbarHost;
        int i4 = this.$$dirty;
        Function2 function2 = this.$content;
        int i5 = 2;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                float f = 2;
                SurfaceKt.m150SurfaceT9BRK9s(null, ((Shapes) ((ComposerImpl) composer).consume(ShapesKt.LocalShapes)).small, 0L, 0L, f, f, Okio.composableLambda(composer, -374932999, new PopupKt$Popup$1(snackbarHostState, function2, i4, i5)), composer, 12804096, 77);
                break;
            case 1:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                _UtilKt.CompositionLocalProvider(new ProvidedValue[]{SnackbarKt.LocalSnackbarHost.provides(snackbarHostState)}, Okio.composableLambda(composer, -1380140024, new PopupKt$Popup$1$1$1$1(function2, i4, 0)), composer, 56);
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                InsetsKt.UseInsets(LayoutInsets.Zero, Okio.composableLambda(composer, -966875320, new PopupKt$Popup$1(snackbarHostState, function2, i4, i3)), composer, 54);
                break;
        }
    }
}
