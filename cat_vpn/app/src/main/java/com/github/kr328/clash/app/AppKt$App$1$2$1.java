package com.github.kr328.clash.app;

import androidx.compose.runtime.MutableState;
import com.github.kr328.clash.app.component.DialogsKt;
import com.github.kr328.clash.app.main.profiles.creator.CreationState;
import com.github.kr328.clash.app.main.profiles.editor.Page;
import com.github.kr328.clash.app.main.settings.Category;
import com.github.kr328.clash.app.main.settings.Manging;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class AppKt$App$1$2$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState $showBugReport$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppKt$App$1$2$1(MutableState mutableState, int i) {
        super(0);
        this.$r8$classId = i;
        this.$showBugReport$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m518invoke();
                break;
            case 1:
                m518invoke();
                break;
            case 2:
                m518invoke();
                break;
            case 3:
                m518invoke();
                break;
            case 4:
                m518invoke();
                break;
            case 5:
                m518invoke();
                break;
            case 6:
                m518invoke();
                break;
            case 7:
                m518invoke();
                break;
            case 8:
                m518invoke();
                break;
            case 9:
                m518invoke();
                break;
            case 10:
                m518invoke();
                break;
            case 11:
                m518invoke();
                break;
            case 12:
                m518invoke();
                break;
            case 13:
                m518invoke();
                break;
            case 14:
                m518invoke();
                break;
            case 15:
                m518invoke();
                break;
            case 16:
                m518invoke();
                break;
            case 17:
                m518invoke();
                break;
            case 18:
                m518invoke();
                break;
            case 19:
                m518invoke();
                break;
            case 20:
                m518invoke();
                break;
            case 21:
                m518invoke();
                break;
            case 22:
                m518invoke();
                break;
            case 23:
                m518invoke();
                break;
            case 24:
                m518invoke();
                break;
            case 25:
                m518invoke();
                break;
            case 26:
                m518invoke();
                break;
            case 27:
                m518invoke();
                break;
            case 28:
                m518invoke();
                break;
            default:
                m518invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m518invoke() {
        Manging manging = Manging.None;
        Page page = Page.Basic;
        int i = this.$r8$classId;
        MutableState mutableState = this.$showBugReport$delegate;
        switch (i) {
            case 0:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 1:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 2:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 3:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 4:
                mutableState.setValue(Boolean.valueOf(!DialogsKt.AllPackagesPage$lambda$8(mutableState)));
                break;
            case 5:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 6:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 7:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 8:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 9:
                mutableState.setValue(null);
                break;
            case 10:
                mutableState.setValue(new CreationState.File());
                break;
            case 11:
                mutableState.setValue(new CreationState.HTTP());
                break;
            case 12:
                mutableState.setValue(page);
                break;
            case 13:
                mutableState.setValue(page);
                break;
            case 14:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 15:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 16:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 17:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 18:
                mutableState.setValue(Manging.RunAs);
                break;
            case 19:
                mutableState.setValue(Manging.Shizuku);
                break;
            case 20:
                mutableState.setValue(manging);
                break;
            case 21:
                mutableState.setValue(manging);
                break;
            case 22:
                mutableState.setValue(Category.None);
                break;
            case 23:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 24:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 25:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 26:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 27:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 28:
                mutableState.setValue(Boolean.TRUE);
                break;
            default:
                mutableState.setValue(Boolean.FALSE);
                break;
        }
    }
}
