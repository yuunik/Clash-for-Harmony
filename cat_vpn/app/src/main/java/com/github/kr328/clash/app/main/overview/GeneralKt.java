package com.github.kr328.clash.app.main.overview;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import com.github.kr328.clash.app.api.General;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class GeneralKt {
    public static final List supportedModes = Sui.listOf(General.Config.Mode.Direct, General.Config.Mode.Global, General.Config.Mode.Rule, General.Config.Mode.Script);

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.overview.GeneralKt$General$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ State $general$delegate;
        public final /* synthetic */ ViewModel $model;
        public final /* synthetic */ int $r8$classId = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableState mutableState, ViewModel viewModel) {
            super(2);
            this.$general$delegate = mutableState;
            this.$model = viewModel;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ViewModel viewModel, MutableState mutableState) {
            super(2);
            this.$model = viewModel;
            this.$general$delegate = mutableState;
        }

        /* JADX WARN: Removed duplicated region for block: B:162:0x086e  */
        /* JADX WARN: Removed duplicated region for block: B:168:0x091d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void invoke(androidx.compose.runtime.Composer r67, int r68) {
            /*
                Method dump skipped, instruction units count: 2366
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.overview.GeneralKt.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
        }
    }

    public static final void General(ViewModel viewModel, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1358222224);
        _UtilKt.m647FilledBlockdjqsMU(null, 0.0f, 0.0f, Okio.composableLambda(composerImpl, 147401229, new AnonymousClass1(ResultKt.collectAsStateOnVisible(viewModel.general, null, null, composerImpl, 2), viewModel)), composerImpl, 3072, 7);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AnonymousClass2(viewModel, i, 0);
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.overview.GeneralKt$General$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ ViewModel $model;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(ViewModel viewModel, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$model = viewModel;
            this.$$changed = i;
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

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            ViewModel viewModel = this.$model;
            int i3 = this.$$changed;
            switch (i2) {
                case 0:
                    GeneralKt.General(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                case 1:
                    ResultKt.Listeners(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                case 2:
                    _UtilKt.Statistics(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                case 3:
                    ResultKt.RunningStatus(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                default:
                    Okio.Traffics(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
            }
        }
    }
}
