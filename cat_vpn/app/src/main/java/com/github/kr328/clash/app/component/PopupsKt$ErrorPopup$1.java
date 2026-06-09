package com.github.kr328.clash.app.component;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.ActualKt;
import com.github.kr328.clash.app.main.profiles.creator.ComposableSingletons$CreatePageKt;
import com.github.kr328.clash.app.main.profiles.editor.ComposableSingletons$AutoUpdateKt;
import com.github.kr328.clash.app.main.profiles.editor.ComposableSingletons$BasicKt;
import com.github.kr328.clash.app.main.profiles.editor.ComposableSingletons$ProvidersKt;
import com.github.kr328.clash.app.window.navigation.BackHandlerKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class PopupsKt$ErrorPopup$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Function2 $message;
    public final /* synthetic */ Function0 $onCloseRequest;
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function3 {
        public final /* synthetic */ int $$dirty;
        public final /* synthetic */ Function2 $message;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Function2 function2, int i, int i2) {
            super(3);
            this.$r8$classId = i2;
            this.$message = function2;
            this.$$dirty = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
        @Override // kotlin.jvm.functions.Function3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19, java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1.AnonymousClass2.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupsKt$ErrorPopup$1(Function0 function0, int i, Function2 function2) {
        super(2);
        this.$r8$classId = 0;
        this.$onCloseRequest = function0;
        this.$$dirty = i;
        this.$message = function2;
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
            case 2:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PopupsKt$ErrorPopup$1(Function0 function0, Function2 function2, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$onCloseRequest = function0;
        this.$message = function2;
        this.$$dirty = i;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        Function2 function2 = this.$message;
        int i3 = this.$$dirty;
        Function0 function0 = this.$onCloseRequest;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                int i4 = 0;
                Okio.PopupLayout(24966, 10, composer, null, ComposableSingletons$PopupsKt.f20lambda2, Okio.composableLambda(composer, 475716839, new AnonymousClass1(function0, i3, i4)), null, Okio.composableLambda(composer, -1334539858, new AnonymousClass2(function2, i3, i4)));
                break;
            case 1:
                _UtilKt.ErrorPopup(function0, function2, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 2:
                BackHandlerKt.OnBackPressedHandler(function0, function2, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                _UtilKt.Dialog(function0, function2, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            default:
                ResultKt.LargeDialog(function0, function2, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ int $$dirty;
        public final /* synthetic */ Function0 $onCloseRequest;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Function0 function0, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$onCloseRequest = function0;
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
                case 2:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 3:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 4:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 5:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 6:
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
            Function0 function0 = this.$onCloseRequest;
            int i3 = this.$$dirty;
            switch (i2) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    ActualKt.TextButton(this.$onCloseRequest, null, false, null, null, null, null, null, null, ComposableSingletons$PopupsKt.f21lambda3, composer, (i3 & 14) | 805306368, 510);
                    break;
                case 1:
                    _UtilKt.BugReportPopup(function0, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                case 2:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        }
                    }
                    if (function0 != null) {
                        ActualKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$PopupsKt.f18lambda1, composer, (i3 & 14) | 805306368, 510);
                    }
                    break;
                case 3:
                    Utf8.ProvidersManager(function0, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                case 4:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        }
                    }
                    ActualKt.TextButton(this.$onCloseRequest, null, false, null, null, null, null, null, null, ComposableSingletons$CreatePageKt.f68lambda3, composer, (i3 & 14) | 805306368, 510);
                    break;
                case 5:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl4 = (ComposerImpl) composer;
                        if (composerImpl4.getSkipping()) {
                            composerImpl4.skipToGroupEnd();
                        }
                    }
                    ActualKt.TextButton(this.$onCloseRequest, null, false, null, null, null, null, null, null, ComposableSingletons$AutoUpdateKt.f74lambda3, composer, (i3 & 14) | 805306368, 510);
                    break;
                case 6:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                        if (composerImpl5.getSkipping()) {
                            composerImpl5.skipToGroupEnd();
                        }
                    }
                    ActualKt.TextButton(this.$onCloseRequest, null, false, null, null, null, null, null, null, ComposableSingletons$BasicKt.f78lambda3, composer, (i3 & 14) | 805306368, 510);
                    break;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl6 = (ComposerImpl) composer;
                        if (composerImpl6.getSkipping()) {
                            composerImpl6.skipToGroupEnd();
                        }
                    }
                    ActualKt.TextButton(this.$onCloseRequest, null, false, null, null, null, null, null, null, ComposableSingletons$ProvidersKt.f82lambda2, composer, (i3 & 14) | 805306368, 510);
                    break;
            }
        }
    }
}
