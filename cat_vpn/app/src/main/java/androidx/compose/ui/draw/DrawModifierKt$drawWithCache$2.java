package androidx.compose.ui.draw;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.FocusedBoundsObserverModifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class DrawModifierKt$drawWithCache$2 extends Lambda implements Function3 {
    public final /* synthetic */ Function1 $onBuildDrawCache;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DrawModifierKt$drawWithCache$2(int i, Function1 function1) {
        super(3);
        this.$r8$classId = i;
        this.$onBuildDrawCache = function1;
    }

    public final Modifier invoke(Modifier modifier, Composer composer) {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        int i = this.$r8$classId;
        Function1 function1 = this.$onBuildDrawCache;
        switch (i) {
            case 0:
                ComposerImpl composerImpl = (ComposerImpl) composer;
                Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -1689569019, -492369756);
                if (objM0m == artificialStackFrames) {
                    objM0m = new CacheDrawScope();
                    composerImpl.updateValue(objM0m);
                }
                composerImpl.end(false);
                Modifier modifierThen = modifier.then(new DrawContentCacheModifier((CacheDrawScope) objM0m, function1));
                composerImpl.end(false);
                return modifierThen;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(1176407768);
                composerImpl2.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl2.changed(function1);
                Object objNextSlot = composerImpl2.nextSlot();
                if (zChanged || objNextSlot == artificialStackFrames) {
                    objNextSlot = new FocusedBoundsObserverModifier(function1);
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                FocusedBoundsObserverModifier focusedBoundsObserverModifier = (FocusedBoundsObserverModifier) objNextSlot;
                composerImpl2.end(false);
                return focusedBoundsObserverModifier;
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ((Number) obj3).intValue();
                break;
            default:
                ((Number) obj3).intValue();
                break;
        }
        return invoke((Modifier) obj, (Composer) obj2);
    }
}
