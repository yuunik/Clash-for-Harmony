package com.github.kr328.clash.app.main.profiles;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import androidx.compose.material3.SnackbarHostState;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$delete$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ UUID $id;
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$delete$1(ViewModel viewModel, UUID uuid, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
        this.$id = uuid;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewModel$delete$1(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewModel$delete$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        ViewModel viewModel = this.this$0;
        int i2 = 0;
        try {
        } catch (Exception e) {
            ViewModelContext viewModelContext = viewModel.context;
            SnackbarHostState snackbarHostState = viewModelContext.toast;
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown";
            }
            FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
            Resources resources = viewModelContext.texts.RES;
            String str = (String) formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_profiles_status_errors_delete), new Object[]{message});
            this.label = 2;
            if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = Logger.providers;
            UUID uuid = this.$id;
            Logger.debug$default("Profiles", "delete", null, new AnonymousClass1(uuid, i2), 4);
            Profiles profiles = viewModel.context.api.profiles;
            this.label = 1;
            if (profiles.delete(uuid, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.profiles.ViewModel$delete$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ UUID $id;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(UUID uuid, int i) {
            super(1);
            this.$r8$classId = i;
            this.$id = uuid;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            UUID uuid = this.$id;
            switch (i) {
                case 0:
                    invoke((Logger$log$builder$1) obj);
                    return unit;
                case 1:
                    invoke((Logger$log$builder$1) obj);
                    return unit;
                case 2:
                    invoke((Logger$log$builder$1) obj);
                    return unit;
                case 3:
                    return new com.github.kr328.clash.app.main.profiles.editor.ViewModel((ViewModelContext) obj, uuid);
                default:
                    return Boolean.valueOf(UnsignedKt.areEqual((UUID) ((Pair) obj).first, uuid));
            }
        }

        public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
            int i = this.$r8$classId;
            UUID uuid = this.$id;
            switch (i) {
                case 0:
                    logger$log$builder$1.value(uuid, "id");
                    break;
                case 1:
                    logger$log$builder$1.value(uuid, "id");
                    break;
                default:
                    logger$log$builder$1.value(uuid, "id");
                    break;
            }
        }
    }
}
