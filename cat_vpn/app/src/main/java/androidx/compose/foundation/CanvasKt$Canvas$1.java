package androidx.compose.foundation;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListItemProvider;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridItemProvider;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.AndroidCursorHandle_androidKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Constraints;
import com.github.kr328.clash.app.api.LocalKt;
import com.github.kr328.clash.app.api.client.Client;
import com.github.kr328.clash.app.component.ComposableSingletons$DialogsKt;
import com.github.kr328.clash.app.component.DialogsKt;
import com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1;
import com.github.kr328.clash.app.main.profiles.creator.ComposableSingletons$CreatePageKt;
import com.github.kr328.clash.app.main.profiles.creator.CreationState;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateState;
import com.github.kr328.clash.app.main.profiles.editor.ComposableSingletons$AutoUpdateKt;
import com.github.kr328.clash.app.main.profiles.editor.ViewModel;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHolder;
import com.github.kr328.clash.app.shell.ShellFile;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.navigation.BackHandlerKt;
import com.github.kr328.clash.app.window.navigation.OnBackPressedHandlerNode;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasKt$Canvas$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ Object $onDraw;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CanvasKt$Canvas$1(int i, int i2, Object obj, Function function) {
        super(2);
        this.$r8$classId = i2;
        this.$onDraw = function;
        this.$modifier = obj;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 2:
                LayoutNodeSubcompositionsState.Scope scope = (LayoutNodeSubcompositionsState.Scope) obj;
                long j = ((Constraints) obj2).value;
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
            case 7:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 8:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 9:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 10:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 11:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 12:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 13:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 14:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 15:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 16:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 17:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 18:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 19:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 20:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 21:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 22:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 23:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 24:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 25:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 26:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CanvasKt$Canvas$1(Object obj, int i, Object obj2, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$modifier = obj;
        this.$$changed = i;
        this.$onDraw = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CanvasKt$Canvas$1(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$modifier = obj;
        this.$onDraw = obj2;
        this.$$changed = i;
    }

    public final void invoke(Composer composer, int i) {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        int i2 = this.$r8$classId;
        int i3 = 15;
        int i4 = this.$$changed;
        Object obj = this.$onDraw;
        Object obj2 = this.$modifier;
        switch (i2) {
            case 0:
                ResultKt.Canvas((Modifier) obj2, (Function1) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 1:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                ((Function3) obj2).invoke((BoxWithConstraintsScopeImpl) obj, composer, Integer.valueOf((i4 >> 6) & 112));
                break;
            case 2:
            default:
                BackHandlerKt.UseRootBackPressedHandler((OnBackPressedHandlerNode) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 3:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                ((LazyListIntervalContent) ((IntervalList.Interval) obj2).value).item.invoke((LazyItemScopeImpl) obj, Integer.valueOf(i4), composer, 0);
                break;
            case 4:
                Okio.ScrollPositionUpdater((LazyListItemProvider) obj2, (LazyListState) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 5:
                ActualKt.ScrollPositionUpdater((LazyGridItemProvider) obj2, (LazyGridState) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 6:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) obj2;
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                composerImpl4.startReplaceableGroup(15454635);
                SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) ActualKt.rememberSaveable(new Object[0], SaveableStateHolderImpl.Saver, new Function0() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderKt$rememberSaveableStateHolder$1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new SaveableStateHolderImpl(new LinkedHashMap());
                    }
                }, composerImpl4, 4);
                saveableStateHolderImpl.parentSaveableStateRegistry = (SaveableStateRegistry) composerImpl4.consume(SaveableStateRegistryKt.LocalSaveableStateRegistry);
                composerImpl4.end(false);
                lazySaveableStateHolder.wrappedHolder$delegate.setValue(saveableStateHolderImpl);
                ((Function3) obj).invoke(lazySaveableStateHolder, composer, Integer.valueOf(((i4 << 3) & 112) | 8));
                break;
            case 7:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                    }
                }
                Function2 function2 = (Function2) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) composer;
                if (function2 == null) {
                    composerImpl6.startReplaceableGroup(1275643833);
                    AndroidCursorHandle_androidKt.DefaultCursorHandle((Modifier) obj2, composer, (i4 >> 3) & 14);
                } else {
                    composerImpl6.startReplaceableGroup(1275643903);
                    function2.invoke(composer, Integer.valueOf((i4 >> 6) & 14));
                }
                composerImpl6.end(false);
                break;
            case 8:
                ActualKt.ContextMenuArea((TextFieldSelectionManager) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 9:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                    }
                }
                TextKt.ProvideTextStyle(((Typography) obj2).bodyLarge, (Function2) obj, composer, (i4 >> 6) & 112);
                break;
            case 10:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                    }
                }
                ((Function3) obj2).invoke((SnackbarHostState.SnackbarDataImpl) obj, composer, Integer.valueOf((i4 >> 3) & 112));
                break;
            case 11:
                ProvidedValue[] providedValueArr = (ProvidedValue[]) obj2;
                _UtilKt.CompositionLocalProvider((ProvidedValue[]) Arrays.copyOf(providedValueArr, providedValueArr.length), (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 12:
                ((ComposableLambdaImpl) obj2).invoke(obj, composer, i4 | 1);
                break;
            case 13:
                AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals((AndroidComposeView) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 14:
                LocalKt.WithAPI((Client) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 15:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    if (composerImpl9.getSkipping()) {
                        composerImpl9.skipToGroupEnd();
                    }
                }
                _UtilKt.AnimatedVisibility((RowScope) obj2, DialogsKt.AllPackagesPage$lambda$8((MutableState) obj), (Modifier) null, (EnterTransitionImpl) null, (ExitTransitionImpl) null, (String) null, ComposableSingletons$DialogsKt.f17lambda3, composer, (i4 & 14) | 1572864, 30);
                break;
            case 16:
                Okio.MainPageLayout((Function2) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 17:
                _UtilKt.access$StatisticLine((String) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 18:
                Utf8.CreateFilePicker((ShellFile) obj2, (Function1) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 19:
                Utf8.CreateUrlInput((String) obj2, (Function1) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 20:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl10 = (ComposerImpl) composer;
                    if (composerImpl10.getSkipping()) {
                        composerImpl10.skipToGroupEnd();
                    }
                }
                MutableState mutableState = (MutableState) obj2;
                Function1 function1 = (Function1) obj;
                ComposerImpl composerImpl11 = (ComposerImpl) composer;
                composerImpl11.startReplaceableGroup(511388516);
                boolean zChanged = composerImpl11.changed(mutableState) | composerImpl11.changed(function1);
                Object objNextSlot = composerImpl11.nextSlot();
                if (zChanged || objNextSlot == artificialStackFrames) {
                    objNextSlot = new NodeCoordinator.AnonymousClass1(mutableState, i3, function1);
                    composerImpl11.updateValue(objNextSlot);
                }
                composerImpl11.end(false);
                ActualKt.OutlinedButton((Function0) objNextSlot, null, ((CreationState) mutableState.getValue()).getSubmittable(), null, null, null, null, null, null, ComposableSingletons$CreatePageKt.f67lambda2, composerImpl11, 805306368, 506);
                break;
            case 21:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl12 = (ComposerImpl) composer;
                    if (composerImpl12.getSkipping()) {
                        composerImpl12.skipToGroupEnd();
                    }
                }
                Function1 function12 = (Function1) obj;
                AutoUpdateState autoUpdateState = (AutoUpdateState) obj2;
                ComposerImpl composerImpl13 = (ComposerImpl) composer;
                composerImpl13.startReplaceableGroup(511388516);
                boolean zChanged2 = composerImpl13.changed(function12) | composerImpl13.changed(autoUpdateState);
                Object objNextSlot2 = composerImpl13.nextSlot();
                if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = new NodeCoordinator.AnonymousClass1(function12, 16, autoUpdateState);
                    composerImpl13.updateValue(objNextSlot2);
                }
                composerImpl13.end(false);
                ActualKt.TextButton((Function0) objNextSlot2, null, autoUpdateState.getMode().validPattern.nativePattern.matcher((String) autoUpdateState.innerExpr$delegate.getValue()).matches(), null, null, null, null, null, null, ComposableSingletons$AutoUpdateKt.f73lambda2, composerImpl13, 805306368, 506);
                break;
            case 22:
                _UtilKt.EditPage((Function0) obj2, (ViewModel) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
            case 23:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl14 = (ComposerImpl) composer;
                    if (composerImpl14.getSkipping()) {
                        composerImpl14.skipToGroupEnd();
                    }
                }
                ((Function3) obj2).invoke((LayoutHints) obj, composer, Integer.valueOf((i4 >> 12) & 112));
                break;
            case 24:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl15 = (ComposerImpl) composer;
                    if (composerImpl15.getSkipping()) {
                        composerImpl15.skipToGroupEnd();
                    }
                }
                ((Function3) obj2).invoke(((LayoutHolder) obj).getGroup(), composer, Integer.valueOf(((i4 >> 6) & 112) | 8));
                break;
            case 25:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl16 = (ComposerImpl) composer;
                    if (composerImpl16.getSkipping()) {
                        composerImpl16.skipToGroupEnd();
                    }
                }
                ComposerImpl composerImpl17 = (ComposerImpl) composer;
                composerImpl17.startReplaceableGroup(-492369756);
                Object objNextSlot3 = composerImpl17.nextSlot();
                if (objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = _UtilKt.mutableStateOf$default(Boolean.FALSE);
                    composerImpl17.updateValue(objNextSlot3);
                }
                composerImpl17.end(false);
                MutableState mutableState2 = (MutableState) objNextSlot3;
                Okio.Crossfade(Boolean.valueOf(((Boolean) mutableState2.getValue()).booleanValue()), ResultKt.animateContentSize$default(Sui.m678paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 15, 8), null, 3), (FiniteAnimationSpec) null, (String) null, Okio.composableLambda(composerImpl17, 114579410, new DialogsKt$AllPackagesPage$1.AnonymousClass1((Function3) obj2, i4, (SnapshotStateList) obj, mutableState2)), composerImpl17, 24576, 12);
                break;
            case 26:
                InsetsKt.UseInsets((Function1) obj, (Function2) obj2, composer, _UtilKt.updateChangedFlags(i4 | 1));
                break;
        }
    }
}
