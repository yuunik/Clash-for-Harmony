package com.github.kr328.clash.app.main.overview;

import android.content.res.Resources;
import androidx.compose.material3.SnackbarHostState;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.Listeners$Type;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.i18n.I18nImpl;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$setListenerEnabled$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Listeners$Type $type;
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$setListenerEnabled$1(ViewModel viewModel, Listeners$Type listeners$Type, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
        this.$type = listeners$Type;
        this.$enabled = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewModel$setListenerEnabled$1(this.this$0, this.$type, this.$enabled, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewModel$setListenerEnabled$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        final int i2 = 0;
        final int i3 = 1;
        ViewModel viewModel = this.this$0;
        final boolean z = this.$enabled;
        final int i4 = 2;
        final Listeners$Type listeners$Type = this.$type;
        try {
            try {
            } catch (Exception e) {
                ArrayList arrayList = Logger.providers;
                Logger.log(3, "Overview", "[Err] Set listener enabled", e, new Function1() { // from class: com.github.kr328.clash.app.main.overview.ViewModel$setListenerEnabled$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        Unit unit = Unit.INSTANCE;
                        switch (i3) {
                            case 0:
                                invoke((Logger$log$builder$1) obj2);
                                break;
                            case 1:
                                invoke((Logger$log$builder$1) obj2);
                                break;
                            default:
                                invoke((Logger$log$builder$1) obj2);
                                break;
                        }
                        return unit;
                    }

                    public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
                        int i5 = i3;
                        boolean z2 = z;
                        Listeners$Type listeners$Type2 = listeners$Type;
                        switch (i5) {
                            case 0:
                                logger$log$builder$1.value(listeners$Type2, "listener");
                                logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                break;
                            case 1:
                                logger$log$builder$1.value(listeners$Type2, "listener");
                                logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                break;
                            default:
                                logger$log$builder$1.value(listeners$Type2, "listener");
                                logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                break;
                        }
                    }
                });
                ViewModelContext viewModelContext = viewModel.context;
                SnackbarHostState snackbarHostState = viewModelContext.toast;
                I18nImpl i18nImpl = viewModelContext.texts;
                String strName = listeners$Type.name();
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown";
                }
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                Resources resources = i18nImpl.RES;
                String str = (String) formatterKt$DefaultFormatter$1.format(resources.getConfiguration().getLocales().get(0), resources.getString(R.string.i18n_overview_errors_start_listener), new Object[]{strName, message});
                this.label = 2;
                if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Logger.debug$default("Overview", "[In] Set listener enabled", null, new Function1() { // from class: com.github.kr328.clash.app.main.overview.ViewModel$setListenerEnabled$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        Unit unit = Unit.INSTANCE;
                        switch (i2) {
                            case 0:
                                invoke((Logger$log$builder$1) obj2);
                                break;
                            case 1:
                                invoke((Logger$log$builder$1) obj2);
                                break;
                            default:
                                invoke((Logger$log$builder$1) obj2);
                                break;
                        }
                        return unit;
                    }

                    public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
                        int i5 = i2;
                        boolean z2 = z;
                        Listeners$Type listeners$Type2 = listeners$Type;
                        switch (i5) {
                            case 0:
                                logger$log$builder$1.value(listeners$Type2, "listener");
                                logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                break;
                            case 1:
                                logger$log$builder$1.value(listeners$Type2, "listener");
                                logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                break;
                            default:
                                logger$log$builder$1.value(listeners$Type2, "listener");
                                logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                break;
                        }
                    }
                }, 4);
                General general = viewModel.context.api.listeners;
                this.label = 1;
                if (general.setEnabled(listeners$Type, z, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Logger.debug$default("Overview", "[Out] Set listener enabled", null, new Function1() { // from class: com.github.kr328.clash.app.main.overview.ViewModel$setListenerEnabled$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            Unit unit = Unit.INSTANCE;
                            switch (i4) {
                                case 0:
                                    invoke((Logger$log$builder$1) obj2);
                                    break;
                                case 1:
                                    invoke((Logger$log$builder$1) obj2);
                                    break;
                                default:
                                    invoke((Logger$log$builder$1) obj2);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
                            int i5 = i4;
                            boolean z2 = z;
                            Listeners$Type listeners$Type2 = listeners$Type;
                            switch (i5) {
                                case 0:
                                    logger$log$builder$1.value(listeners$Type2, "listener");
                                    logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                    break;
                                case 1:
                                    logger$log$builder$1.value(listeners$Type2, "listener");
                                    logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                    break;
                                default:
                                    logger$log$builder$1.value(listeners$Type2, "listener");
                                    logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                                    break;
                            }
                        }
                    }, 4);
                    viewModel.operatingListeners.remove(listeners$Type);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            Logger.debug$default("Overview", "[Out] Set listener enabled", null, new Function1() { // from class: com.github.kr328.clash.app.main.overview.ViewModel$setListenerEnabled$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    Unit unit = Unit.INSTANCE;
                    switch (i4) {
                        case 0:
                            invoke((Logger$log$builder$1) obj2);
                            break;
                        case 1:
                            invoke((Logger$log$builder$1) obj2);
                            break;
                        default:
                            invoke((Logger$log$builder$1) obj2);
                            break;
                    }
                    return unit;
                }

                public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
                    int i5 = i4;
                    boolean z2 = z;
                    Listeners$Type listeners$Type2 = listeners$Type;
                    switch (i5) {
                        case 0:
                            logger$log$builder$1.value(listeners$Type2, "listener");
                            logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                            break;
                        case 1:
                            logger$log$builder$1.value(listeners$Type2, "listener");
                            logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                            break;
                        default:
                            logger$log$builder$1.value(listeners$Type2, "listener");
                            logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                            break;
                    }
                }
            }, 4);
            viewModel.operatingListeners.remove(listeners$Type);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Logger.debug$default("Overview", "[Out] Set listener enabled", null, new Function1() { // from class: com.github.kr328.clash.app.main.overview.ViewModel$setListenerEnabled$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    Unit unit = Unit.INSTANCE;
                    switch (i4) {
                        case 0:
                            invoke((Logger$log$builder$1) obj2);
                            break;
                        case 1:
                            invoke((Logger$log$builder$1) obj2);
                            break;
                        default:
                            invoke((Logger$log$builder$1) obj2);
                            break;
                    }
                    return unit;
                }

                public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
                    int i5 = i4;
                    boolean z2 = z;
                    Listeners$Type listeners$Type2 = listeners$Type;
                    switch (i5) {
                        case 0:
                            logger$log$builder$1.value(listeners$Type2, "listener");
                            logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                            break;
                        case 1:
                            logger$log$builder$1.value(listeners$Type2, "listener");
                            logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                            break;
                        default:
                            logger$log$builder$1.value(listeners$Type2, "listener");
                            logger$log$builder$1.value(Boolean.valueOf(z2), "enabled");
                            break;
                    }
                }
            }, 4);
            viewModel.operatingListeners.remove(listeners$Type);
            throw th;
        }
    }
}
