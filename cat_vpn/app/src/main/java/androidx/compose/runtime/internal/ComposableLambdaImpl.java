package androidx.compose.runtime.internal;

import androidx.compose.animation.CrossfadeKt$Crossfade$5$1;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.material3.NavigationRailKt$NavigationRail$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import com.github.kr328.clash.app.main.profiles.ListKt;
import java.util.ArrayList;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class ComposableLambdaImpl implements ComposableLambda {
    public Object _block;
    public final int key;
    public RecomposeScopeImpl scope;
    public ArrayList scopes;
    public final boolean tracked;

    public ComposableLambdaImpl(int i, boolean z) {
        this.key = i;
        this.tracked = z;
    }

    public final Object invoke(Object obj, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        int iBitsForSlot = composerImpl.changed(this) ? Okio.bitsForSlot(2, 1) : Okio.bitsForSlot(1, 1);
        Object obj2 = this._block;
        Utf8.beforeCheckcastToFunctionOfArity(3, obj2);
        Object objInvoke = ((Function3) obj2).invoke(obj, composerImpl, Integer.valueOf(iBitsForSlot | i));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(this, obj, i, 12);
        }
        return objInvoke;
    }

    public final void trackRead(Composer composer) {
        ComposerImpl composerImpl;
        RecomposeScopeImpl currentRecomposeScope$runtime_release;
        if (!this.tracked || (currentRecomposeScope$runtime_release = (composerImpl = (ComposerImpl) composer).getCurrentRecomposeScope$runtime_release()) == null) {
            return;
        }
        composerImpl.getClass();
        currentRecomposeScope$runtime_release.flags |= 1;
        if (Okio.replacableWith(this.scope, currentRecomposeScope$runtime_release)) {
            this.scope = currentRecomposeScope$runtime_release;
            return;
        }
        ArrayList arrayList = this.scopes;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.scopes = arrayList;
        } else {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (Okio.replacableWith((RecomposeScope) arrayList.get(i), currentRecomposeScope$runtime_release)) {
                    arrayList.set(i, currentRecomposeScope$runtime_release);
                    return;
                }
            }
        }
        arrayList.add(currentRecomposeScope$runtime_release);
    }

    public final void update(Lambda lambda) {
        if (UnsignedKt.areEqual(this._block, lambda)) {
            return;
        }
        boolean z = this._block == null;
        this._block = lambda;
        if (z || !this.tracked) {
            return;
        }
        RecomposeScopeImpl recomposeScopeImpl = this.scope;
        if (recomposeScopeImpl != null) {
            CompositionImpl compositionImpl = recomposeScopeImpl.composition;
            if (compositionImpl != null) {
                compositionImpl.invalidate$enumunboxing$(recomposeScopeImpl, null);
            }
            this.scope = null;
        }
        ArrayList arrayList = this.scopes;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) ((RecomposeScope) arrayList.get(i));
                CompositionImpl compositionImpl2 = recomposeScopeImpl2.composition;
                if (compositionImpl2 != null) {
                    compositionImpl2.invalidate$enumunboxing$(recomposeScopeImpl2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iBitsForSlot;
        int iIntValue = ((Number) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj);
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        if (composerImpl.changed(this)) {
            iBitsForSlot = Okio.bitsForSlot(2, 0);
        } else {
            iBitsForSlot = Okio.bitsForSlot(1, 0);
        }
        int i = iIntValue | iBitsForSlot;
        Object obj3 = this._block;
        Utf8.beforeCheckcastToFunctionOfArity(2, obj3);
        Object objInvoke = ((Function2) obj3).invoke(composerImpl, Integer.valueOf(i));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            Utf8.beforeCheckcastToFunctionOfArity(2, this);
            recomposeScopeImplEndRestartGroup.block = this;
        }
        return objInvoke;
    }

    public final Object invoke(Object obj, Object obj2, Composer composer, int i) {
        int iBitsForSlot;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        if (composerImpl.changed(this)) {
            iBitsForSlot = Okio.bitsForSlot(2, 2);
        } else {
            iBitsForSlot = Okio.bitsForSlot(1, 2);
        }
        Object obj3 = this._block;
        Utf8.beforeCheckcastToFunctionOfArity(4, obj3);
        Object objInvoke = ((Function4) obj3).invoke(obj, obj2, composerImpl, Integer.valueOf(iBitsForSlot | i));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new NavigationRailKt$NavigationRail$1(this, obj, obj2, i, 7);
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(obj, (Composer) obj2, ((Number) obj3).intValue());
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Composer composer, int i) {
        int iBitsForSlot;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        if (composerImpl.changed(this)) {
            iBitsForSlot = Okio.bitsForSlot(2, 3);
        } else {
            iBitsForSlot = Okio.bitsForSlot(1, 3);
        }
        Object obj4 = this._block;
        Utf8.beforeCheckcastToFunctionOfArity(5, obj4);
        Object objInvoke = ((Function5) obj4).invoke(obj, obj2, obj3, composerImpl, Integer.valueOf(iBitsForSlot | i));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CrossfadeKt$Crossfade$5$1(this, obj, obj2, obj3, i);
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke(obj, obj2, (Composer) obj3, ((Number) obj4).intValue());
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, int i) {
        int iBitsForSlot;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(this.key);
        trackRead(composerImpl);
        if (composerImpl.changed(this)) {
            iBitsForSlot = Okio.bitsForSlot(2, 4);
        } else {
            iBitsForSlot = Okio.bitsForSlot(1, 4);
        }
        Object obj5 = this._block;
        Utf8.beforeCheckcastToFunctionOfArity(6, obj5);
        Object objInvoke = ((Function6) obj5).invoke(obj, obj2, obj3, obj4, composerImpl, Integer.valueOf(i | iBitsForSlot));
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ListKt.AnonymousClass2(this, obj, obj2, obj3, obj4, i, 1);
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return invoke(obj, obj2, obj3, (Composer) obj4, ((Number) obj5).intValue());
    }

    @Override // kotlin.jvm.functions.Function6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Integer num) {
        return invoke(obj, obj2, obj3, obj4, (Composer) obj5, num.intValue());
    }
}
