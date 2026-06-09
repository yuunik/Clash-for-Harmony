package com.github.kr328.clash.app.main.settings;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$recordInsert$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Network$FakeIP;
import com.github.kr328.clash.app.api.Network$Interface;
import com.github.kr328.clash.app.api.Network$Outbound;
import com.github.kr328.clash.app.api.Network$Resolver;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.main.MainPageKt$MainPage$2$1$1$1$1;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.app.shell.AutoStartState;
import com.github.kr328.clash.app.shell.AutoStartState$special$$inlined$map$1;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Dispatchers;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class AppKt$AppProperties$1 extends Lambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewModel $vm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppKt$AppProperties$1(ViewModel viewModel, int i) {
        super(3);
        this.$r8$classId = i;
        this.$vm = viewModel;
    }

    public static final boolean invoke$lambda$0$1(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                break;
            case 1:
                invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                break;
            case 2:
                invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                break;
            case 3:
                invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                break;
            case 4:
                invoke$2((Composer) obj2, ((Number) obj3).intValue());
                break;
            case 5:
                invoke$2((Composer) obj2, ((Number) obj3).intValue());
                break;
            case 6:
                invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                break;
            default:
                invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x069b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke$2(androidx.compose.runtime.Composer r57, int r58) {
        /*
            Method dump skipped, instruction units count: 1756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1.invoke$2(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [kotlin.jvm.internal.Lambda] */
    public final void invoke(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, Composer composer, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ComposerImpl composerImpl;
        ComposableLambdaImpl composableLambdaImpl;
        int i7;
        ?? r13;
        int i8;
        int i9 = this.$r8$classId;
        final int i10 = 0;
        final int i11 = 1;
        final ViewModel viewModel = this.$vm;
        int i12 = 18;
        final int i13 = 2;
        switch (i9) {
            case 0:
                if ((i & 14) == 0) {
                    i3 = i | (((ComposerImpl) composer).changed(screenKt$Screen$1$1$scope$1) ? 4 : 2);
                } else {
                    i3 = i;
                }
                if ((i3 & 91) == 18) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                int i14 = (i3 & 14) | 432;
                ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$AppKt.f88lambda1, Okio.composableLambda(composer, 1862178919, new AppKt$AppProperties$1(viewModel, i11)), composer, i14);
                ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$AppKt.f90lambda3, Okio.composableLambda(composer, 1805836830, new AppKt$AppProperties$1(viewModel, i13)), composer, i14);
                break;
            case 1:
                if ((i & 14) == 0) {
                    i4 = (((ComposerImpl) composer).changed(screenKt$Screen$1$1$scope$1) ? 4 : 2) | i;
                } else {
                    i4 = i;
                }
                if ((i4 & 91) == 18) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                composerImpl4.startReplaceableGroup(1644299942);
                Context context = (Context) composerImpl4.consume(AndroidCompositionLocals_androidKt.LocalContext);
                composerImpl4.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl4.changed(context);
                Object objNextSlot = composerImpl4.nextSlot();
                if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = new AutoStartState(context);
                    composerImpl4.updateValue(objNextSlot);
                }
                composerImpl4.end(false);
                AutoStartState autoStartState = (AutoStartState) objNextSlot;
                composerImpl4.end(false);
                MutableState mutableStateCollectAsStateOnVisible = ResultKt.collectAsStateOnVisible(ResultKt.flowOn(new AutoStartState$special$$inlined$map$1(autoStartState.reloadId, i10, autoStartState), Dispatchers.IO), Boolean.FALSE, null, composer, 2);
                ActualKt.Switch(screenKt$Screen$1$1$scope$1, ((Boolean) mutableStateCollectAsStateOnVisible.getValue()).booleanValue(), new MainActivity.AnonymousClass2.AnonymousClass1(viewModel, 12, autoStartState), ComposableSingletons$AppKt.f89lambda2, Okio.composableLambda(composer, 1936946091, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible, 8)), null, true, composer, (i4 & 14) | 27648, 16);
                break;
            case 2:
                if ((i & 14) == 0) {
                    i5 = i | (((ComposerImpl) composer).changed(screenKt$Screen$1$1$scope$1) ? 4 : 2);
                } else {
                    i5 = i;
                }
                if ((i5 & 91) == 18) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                    }
                }
                MutableState mutableStateCollectAsStateOnVisible2 = Okio.collectAsStateOnVisible(viewModel.colorMode, composer);
                ActualKt.Selector(screenKt$Screen$1$1$scope$1, (ColorMode) mutableStateCollectAsStateOnVisible2.getValue(), new AppKt$AppProperties$1$2$1(viewModel, i10), ComposableSingletons$AppKt.f91lambda4, Okio.composableLambda(composer, -2112190195, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible2, 9)), null, false, ComposableSingletons$AppKt.f92lambda5, composer, (i5 & 14) | 12610560, 48);
                break;
            case 3:
                if ((i & 14) == 0) {
                    i6 = i | (((ComposerImpl) composer).changed(screenKt$Screen$1$1$scope$1) ? 4 : 2);
                } else {
                    i6 = i;
                }
                if ((i6 & 91) == 18) {
                    ComposerImpl composerImpl6 = (ComposerImpl) composer;
                    if (composerImpl6.getSkipping()) {
                        composerImpl6.skipToGroupEnd();
                    }
                }
                for (final Listeners$Listener.Config config : (List) ResultKt.collectAsStateOnVisible(viewModel.listeners, EmptyList.INSTANCE, null, composer, 2).getValue()) {
                    if (config instanceof Listeners$Listener.Config.VPN) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521854477);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f97lambda1;
                        Function3 function3 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i10) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = 1044982152;
                        r13 = function3;
                    } else if (config instanceof Listeners$Listener.Config.DNS) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521864379);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f107lambda19;
                        Function3 function32 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i11) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = 1998751551;
                        r13 = function32;
                    } else if (config instanceof Listeners$Listener.Config.HTTPSocks5) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521866347);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f112lambda23;
                        Function3 function33 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i13) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = 1430779328;
                        r13 = function33;
                    } else if (config instanceof Listeners$Listener.Config.SystemProxy) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521870229);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f118lambda29;
                        final int i15 = 3;
                        Function3 function34 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i15) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = 862807105;
                        r13 = function34;
                    } else if (config instanceof Listeners$Listener.Config.ExternalController) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521872306);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f125lambda35;
                        Function3 function35 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = 294834882;
                        r13 = function35;
                    } else if (config instanceof Listeners$Listener.Config.Redirect) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521873921);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f128lambda38;
                        final int i16 = 5;
                        Function3 function36 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i16) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = -273137341;
                        r13 = function36;
                    } else if (config instanceof Listeners$Listener.Config.TUN) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521874710);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f131lambda40;
                        final int i17 = 6;
                        Function3 function37 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i17) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = -841109564;
                        r13 = function37;
                    } else if (config instanceof Listeners$Listener.Config.TransProxy) {
                        composerImpl = (ComposerImpl) composer;
                        composerImpl.startReplaceableGroup(1521877421);
                        composableLambdaImpl = ComposableSingletons$InboundsKt.f136lambda45;
                        final int i18 = 7;
                        Function3 function38 = new Function3() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit unit = Unit.INSTANCE;
                                switch (i18) {
                                    case 0:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 1:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 2:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 3:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 4:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 5:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    case 6:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                    default:
                                        invoke((ScreenKt$Screen$1$1$scope$1) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        break;
                                }
                                return unit;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:126:0x043c  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r35, androidx.compose.runtime.Composer r36, int r37) {
                                /*
                                    Method dump skipped, instruction units count: 1616
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
                            }
                        };
                        i7 = -1409081787;
                        r13 = function38;
                    } else {
                        ComposerImpl composerImpl7 = (ComposerImpl) composer;
                        composerImpl7.startReplaceableGroup(1521878176);
                        composerImpl7.end(false);
                    }
                    ActualKt.Category(screenKt$Screen$1$1$scope$1, composableLambdaImpl, Okio.composableLambda(composerImpl, i7, r13), composerImpl, (i6 & 14) | 432);
                    composerImpl.end(false);
                }
                break;
            case 4:
            case 5:
            default:
                if ((i & 14) == 0) {
                    i2 = i | (((ComposerImpl) composer).changed(screenKt$Screen$1$1$scope$1) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 91) == 18) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                    }
                }
                Profiles.Config config2 = (Profiles.Config) ResultKt.collectAsStateOnVisible(viewModel.profiles, null, null, composer, 2).getValue();
                if (config2 != null) {
                    ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$ProfileKt.f183lambda1, Okio.composableLambda(composer, -1317526590, new ComposerImpl$recordInsert$1(config2, 20, viewModel)), composer, (i2 & 14) | 432);
                }
                break;
            case 6:
                if ((i & 14) == 0) {
                    i8 = i | (((ComposerImpl) composer).changed(screenKt$Screen$1$1$scope$1) ? 4 : 2);
                } else {
                    i8 = i;
                }
                if ((i8 & 91) == 18) {
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    if (composerImpl9.getSkipping()) {
                        composerImpl9.skipToGroupEnd();
                    }
                }
                Network$Outbound network$Outbound = (Network$Outbound) ResultKt.collectAsStateOnVisible(viewModel.outbound, null, null, composer, 2).getValue();
                ComposerImpl composerImpl10 = (ComposerImpl) composer;
                composerImpl10.startReplaceableGroup(193671574);
                if (network$Outbound != null) {
                    ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$NetworkKt.f177lambda4, Okio.composableLambda(composerImpl10, 129142754, new ComposerImpl$recordInsert$1(network$Outbound, 15, viewModel)), composerImpl10, (i8 & 14) | 432);
                }
                composerImpl10.end(false);
                Network$Resolver network$Resolver = (Network$Resolver) ResultKt.collectAsStateOnVisible(viewModel.resolver, null, null, composerImpl10, 2).getValue();
                composerImpl10.startReplaceableGroup(193672366);
                if (network$Resolver != null) {
                    ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$NetworkKt.f179lambda6, Okio.composableLambda(composerImpl10, -1794938919, new ComposerImpl$recordInsert$1(network$Resolver, 16, viewModel)), composerImpl10, (i8 & 14) | 432);
                }
                composerImpl10.end(false);
                Network$FakeIP network$FakeIP = (Network$FakeIP) ResultKt.collectAsStateOnVisible(viewModel.fakeIP, null, null, composerImpl10, 2).getValue();
                composerImpl10.startReplaceableGroup(193678824);
                if (network$FakeIP != null) {
                    ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$NetworkKt.f159lambda20, Okio.composableLambda(composerImpl10, -1071648486, new ComposerImpl$recordInsert$1(network$FakeIP, 17, viewModel)), composerImpl10, (i8 & 14) | 432);
                }
                composerImpl10.end(false);
                Map map = (Map) ResultKt.collectAsStateOnVisible(viewModel.hosts, null, null, composerImpl10, 2).getValue();
                composerImpl10.startReplaceableGroup(193680998);
                if (map != null) {
                    ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$NetworkKt.f166lambda27, Okio.composableLambda(composerImpl10, -348358053, new ComposerImpl$recordInsert$1(map, i12, viewModel)), composerImpl10, (i8 & 14) | 432);
                }
                composerImpl10.end(false);
                MutableState mutableStateCollectAsState = _UtilKt.collectAsState(viewModel.ifaceSupported, Boolean.FALSE, composerImpl10);
                Network$Interface network$Interface = (Network$Interface) ResultKt.collectAsStateOnVisible(viewModel.iface, null, null, composerImpl10, 2).getValue();
                if (((Boolean) mutableStateCollectAsState.getValue()).booleanValue() && network$Interface != null) {
                    ActualKt.Category(screenKt$Screen$1$1$scope$1, ComposableSingletons$NetworkKt.f174lambda34, Okio.composableLambda(composerImpl10, 374932380, new ComposerImpl$recordInsert$1(network$Interface, 19, viewModel)), composerImpl10, (i8 & 14) | 432);
                    break;
                }
                break;
        }
    }
}
