package com.github.kr328.clash.app.main.profiles.editor;

import androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.text.input.VisualTransformation;
import com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1;
import com.github.kr328.clash.app.main.MainPageKt;
import com.github.kr328.clash.app.shell.ContentViewer;
import com.github.kr328.clash.app.shell.FilePicker;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class EditPageKt$EditPage$1$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Object $basicState;
    public final /* synthetic */ Object $filePicker;
    public final /* synthetic */ Object $fileViewer;
    public final /* synthetic */ Object $model;
    public final /* synthetic */ Object $onCloseRequest;
    public final /* synthetic */ MutableState $page$delegate;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object $updateExpr$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPageKt$EditPage$1$1(String str, int i, Function2 function2, Function1 function1, Function1 function12, MutableState mutableState, VisualTransformation visualTransformation, Function2 function22) {
        super(2);
        this.$onCloseRequest = str;
        this.$$dirty = i;
        this.$basicState = function2;
        this.$model = function1;
        this.$fileViewer = function12;
        this.$page$delegate = mutableState;
        this.$filePicker = visualTransformation;
        this.$updateExpr$delegate = function22;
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
    public EditPageKt$EditPage$1$1(Function0 function0, BasicState basicState, ViewModel viewModel, int i, ContentViewer contentViewer, FilePicker filePicker, MutableState mutableState, MutableState mutableState2) {
        super(2);
        this.$onCloseRequest = function0;
        this.$basicState = basicState;
        this.$model = viewModel;
        this.$$dirty = i;
        this.$fileViewer = contentViewer;
        this.$filePicker = filePicker;
        this.$page$delegate = mutableState;
        this.$updateExpr$delegate = mutableState2;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.github.kr328.clash.app.main.settings.preference.TextFieldKt$TextField$4$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$dirty;
        Object obj = this.$updateExpr$delegate;
        Object obj2 = this.$filePicker;
        Object obj3 = this.$fileViewer;
        Object obj4 = this.$basicState;
        Object obj5 = this.$model;
        Object obj6 = this.$onCloseRequest;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                ViewModel viewModel = (ViewModel) obj5;
                BasicState basicState = (BasicState) obj4;
                MutableState mutableState = (MutableState) obj;
                Utf8.BasicPage((Function0) obj6, new CheckboxKt$CheckboxImpl$1$1(viewModel, basicState, (ContentViewer) obj3, (FilePicker) obj2, this.$page$delegate, mutableState, 3), basicState, (AutoUpdateExpr) mutableState.getValue(), viewModel.getAttributes(), (List) viewModel.providers$delegate.getValue(), composer, (i3 & 14) | 295296);
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                String str = (String) obj6;
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                composerImpl3.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl3.changed(str);
                Object objNextSlot = composerImpl3.nextSlot();
                if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = _UtilKt.mutableStateOf$default(str);
                    composerImpl3.updateValue(objNextSlot);
                }
                composerImpl3.end(false);
                final MutableState mutableState2 = (MutableState) objNextSlot;
                Function2 function2 = (Function2) obj4;
                final Function1 function1 = (Function1) obj5;
                final Function1 function12 = (Function1) obj3;
                final MutableState mutableState3 = this.$page$delegate;
                Okio.PopupLayout(((i3 >> 9) & 14) | 28032, 2, composerImpl3, null, function2, Okio.composableLambda(composerImpl3, -1005737790, new Function2() { // from class: com.github.kr328.clash.app.main.settings.preference.TextFieldKt$TextField$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r24, java.lang.Object r25) {
                        /*
                            r23 = this;
                            r0 = r23
                            r1 = r24
                            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
                            r2 = r25
                            java.lang.Number r2 = (java.lang.Number) r2
                            int r2 = r2.intValue()
                            r2 = r2 & 11
                            r3 = 2
                            if (r2 != r3) goto L21
                            r2 = r1
                            androidx.compose.runtime.ComposerImpl r2 = (androidx.compose.runtime.ComposerImpl) r2
                            boolean r4 = r2.getSkipping()
                            if (r4 != 0) goto L1d
                            goto L21
                        L1d:
                            r2.skipToGroupEnd()
                            goto L8a
                        L21:
                            r2 = 4
                            java.lang.Object[] r4 = new java.lang.Object[r2]
                            r5 = 0
                            kotlin.jvm.functions.Function1 r6 = r3
                            r4[r5] = r6
                            r7 = 1
                            androidx.compose.runtime.MutableState r8 = r1
                            r4[r7] = r8
                            kotlin.jvm.functions.Function1 r7 = r4
                            r4[r3] = r7
                            r3 = 3
                            androidx.compose.runtime.MutableState r9 = r2
                            r4[r3] = r9
                            androidx.compose.runtime.ComposerImpl r1 = (androidx.compose.runtime.ComposerImpl) r1
                            r3 = -568225417(0xffffffffde219177, float:-2.9105543E18)
                            r1.startReplaceableGroup(r3)
                            r3 = r5
                            r10 = r3
                        L41:
                            if (r3 >= r2) goto L4d
                            r11 = r4[r3]
                            boolean r11 = r1.changed(r11)
                            r10 = r10 | r11
                            int r3 = r3 + 1
                            goto L41
                        L4d:
                            java.lang.Object r2 = r1.nextSlot()
                            if (r10 != 0) goto L57
                            _COROUTINE.ArtificialStackFrames r3 = androidx.compose.ui.Alignment.Companion.Empty
                            if (r2 != r3) goto L5f
                        L57:
                            com.github.kr328.clash.app.main.settings.preference.TextFieldKt$TextField$4$1$1$1 r2 = new com.github.kr328.clash.app.main.settings.preference.TextFieldKt$TextField$4$1$1$1
                            r2.<init>(r8, r9, r6, r7)
                            r1.updateValue(r2)
                        L5f:
                            r1.end(r5)
                            r10 = r2
                            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
                            r11 = 0
                            java.lang.Object r2 = r8.getValue()
                            java.lang.String r2 = (java.lang.String) r2
                            java.lang.Object r2 = r6.invoke(r2)
                            java.lang.Boolean r2 = (java.lang.Boolean) r2
                            boolean r12 = r2.booleanValue()
                            r13 = 0
                            r14 = 0
                            r15 = 0
                            r16 = 0
                            r17 = 0
                            r18 = 0
                            androidx.compose.runtime.internal.ComposableLambdaImpl r19 = com.github.kr328.clash.app.main.settings.preference.ComposableSingletons$TextFieldKt.f192lambda2
                            r21 = 805306368(0x30000000, float:4.656613E-10)
                            r22 = 506(0x1fa, float:7.09E-43)
                            r20 = r1
                            androidx.compose.ui.ActualKt.TextButton(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                        L8a:
                            kotlin.Unit r1 = kotlin.Unit.INSTANCE
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.preference.TextFieldKt$TextField$4$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                }), Okio.composableLambda(composerImpl3, 332754465, new MainPageKt.AnonymousClass1(mutableState3, 3)), Okio.composableLambda(composerImpl3, -597901879, new DialogsKt$AllPackagesPage$1.AnonymousClass1(mutableState2, (VisualTransformation) obj2, i3, (Function2) obj)));
                break;
        }
    }
}
