package com.github.kr328.clash.app.main.profiles.editor;

import com.github.kr328.clash.app.main.profiles.editor.FileID;
import com.github.kr328.clash.app.shell.ContentViewer;
import com.github.kr328.clash.app.shell.ShellFile;
import com.github.kr328.clash.misc.Logger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class EditPageKt$EditPage$1$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ContentViewer $fileViewer;
    public final /* synthetic */ ViewModel $model;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPageKt$EditPage$1$1$1$1(ViewModel viewModel, ContentViewer contentViewer, Continuation continuation) {
        super(2, continuation);
        this.$model = viewModel;
        this.$fileViewer = contentViewer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditPageKt$EditPage$1$1$1$1(this.$model, this.$fileViewer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditPageKt$EditPage$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Continuation continuation = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ViewModel viewModel = this.$model;
                FileID.Config config = FileID.Config.INSTANCE;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fileViewer, continuation, 0);
                this.label = 1;
                if (viewModel.viewFileAtTemp(config, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            Logger.warn$default("Editor", "Unable to open configuration", e, null, 8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.profiles.editor.EditPageKt$EditPage$1$1$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function3 {
        public final /* synthetic */ ContentViewer $fileViewer;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ShellFile L$0;
        public /* synthetic */ boolean Z$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(ContentViewer contentViewer, Continuation continuation, int i) {
            super(3, continuation);
            this.$r8$classId = i;
            this.$fileViewer = contentViewer;
        }

        public final Object invoke(ShellFile shellFile, boolean z, Continuation continuation) {
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            ContentViewer contentViewer = this.$fileViewer;
            switch (i) {
                case 0:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(contentViewer, continuation, 0);
                    anonymousClass1.L$0 = shellFile;
                    anonymousClass1.Z$0 = z;
                    return anonymousClass1.invokeSuspend(unit);
                default:
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(contentViewer, continuation, 1);
                    anonymousClass12.L$0 = shellFile;
                    anonymousClass12.Z$0 = z;
                    return anonymousClass12.invokeSuspend(unit);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.$r8$classId;
            ContentViewer contentViewer = this.$fileViewer;
            switch (i) {
                case 0:
                    int i2 = this.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ShellFile shellFile = this.L$0;
                        boolean z = this.Z$0;
                        this.label = 1;
                        obj = contentViewer.view(shellFile, z, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                default:
                    int i3 = this.label;
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ShellFile shellFile2 = this.L$0;
                        boolean z2 = this.Z$0;
                        this.label = 1;
                        obj = contentViewer.view(shellFile2, z2, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            switch (this.$r8$classId) {
            }
            return invoke((ShellFile) obj, ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }
    }
}
