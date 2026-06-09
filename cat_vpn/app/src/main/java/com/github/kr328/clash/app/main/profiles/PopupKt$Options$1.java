package com.github.kr328.clash.app.main.profiles;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.component.PagerKt$Pager$1;
import com.github.kr328.clash.app.shell.ContentViewer;
import com.github.kr328.clash.app.shell.FilePicker;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class PopupKt$Options$1 extends Lambda implements Function2 {
    public final /* synthetic */ Object $model;
    public final /* synthetic */ Object $onCancel;
    public final /* synthetic */ Object $onEdit;
    public final /* synthetic */ Object $profile;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PopupKt$Options$1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(2);
        this.$r8$classId = i;
        this.$profile = obj;
        this.$onEdit = obj2;
        this.$model = obj3;
        this.$onCancel = obj4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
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
        Object obj = this.$onCancel;
        Object obj2 = this.$model;
        Object obj3 = this.$onEdit;
        Object obj4 = this.$profile;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                Okio.PopupLayout(24582, 14, composer, null, ComposableSingletons$PopupKt.f59lambda1, null, null, Okio.composableLambda(composer, -1294576945, new PagerKt$Pager$1((Profiles.Profile) obj4, (Function1) obj3, (ViewModel) obj2, (Function0) obj)));
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                MutableState mutableState = (MutableState) obj4;
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                composerImpl3.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl3.changed(mutableState);
                Object objNextSlot = composerImpl3.nextSlot();
                if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 13, composerImpl3);
                }
                composerImpl3.end(false);
                com.github.kr328.clash.app.main.profiles.editor.ViewModel viewModel = (com.github.kr328.clash.app.main.profiles.editor.ViewModel) obj3;
                Okio.ProvidersPage((Function0) objNextSlot, (List) viewModel.providers$delegate.getValue(), new VectorPainter$composeVector$1(viewModel, 14, (ContentViewer) obj2), new VectorPainter$composeVector$1(viewModel, 15, (FilePicker) obj), composerImpl3, 64);
                break;
        }
    }
}
