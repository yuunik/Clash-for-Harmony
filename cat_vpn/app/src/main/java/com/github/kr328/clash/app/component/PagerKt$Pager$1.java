package com.github.kr328.clash.app.component;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.main.MainPageKt;
import com.github.kr328.clash.app.main.profiles.ViewModel;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class PagerKt$Pager$1 extends Lambda implements Function3 {
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ Object $orientation;
    public final /* synthetic */ Object $pages;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $state;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.component.PagerKt$Pager$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ Object $offset$delegate;
        public final /* synthetic */ Object $offsetState$delegate;
        public final /* synthetic */ Object $orientation;
        public final /* synthetic */ Object $pagesArray;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Collection collection, Object obj3, Object obj4, int i) {
            super(2);
            this.$r8$classId = i;
            this.$orientation = obj;
            this.$state = obj2;
            this.$pagesArray = collection;
            this.$offsetState$delegate = obj3;
            this.$offset$delegate = obj4;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0287  */
        @Override // kotlin.jvm.functions.Function2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r45, java.lang.Object r46) {
            /*
                Method dump skipped, instruction units count: 876
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.component.PagerKt$Pager$1.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, MutableState mutableState, State state, MutableState mutableState2) {
            super(2);
            this.$r8$classId = 2;
            this.$orientation = ref$FloatRef;
            this.$state = ref$FloatRef2;
            this.$offsetState$delegate = mutableState;
            this.$offset$delegate = state;
            this.$pagesArray = mutableState2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$Pager$1(Profiles.Profile profile, Function1 function1, ViewModel viewModel, Function0 function0) {
        super(3);
        this.$r8$classId = 4;
        this.$state = profile;
        this.$pages = function1;
        this.$modifier = viewModel;
        this.$orientation = function0;
    }

    public static final void invoke$lambda$0$Button(Function0 function0, ImageVector imageVector, String str, long j, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(738382943);
        int i2 = 2;
        int i3 = 0;
        ResultKt.m550LabeledIconButtonvRFhKjU(function0, false, SizeKt.m56defaultMinSizeVpY3zN4$default(Modifier.Companion.$$INSTANCE, 40, 0.0f, 2), (i & 8) != 0 ? ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU() : j, 0L, Okio.composableLambda(composerImpl, 1454564337, new MainPageKt.AnonymousClass1.AnonymousClass2.C00181.C00192(imageVector, str, i3, i2)), Okio.composableLambda(composerImpl, 995928818, new MainPageKt.AnonymousClass1.AnonymousClass2.C00181.AnonymousClass3(i3, i2, str)), composerImpl, 1769904, 16);
        composerImpl.end(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0128  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r31, java.lang.Object r32, java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 1742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.component.PagerKt$Pager$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PagerKt$Pager$1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(3);
        this.$r8$classId = i;
        this.$pages = obj;
        this.$state = obj2;
        this.$modifier = obj3;
        this.$orientation = obj4;
    }
}
