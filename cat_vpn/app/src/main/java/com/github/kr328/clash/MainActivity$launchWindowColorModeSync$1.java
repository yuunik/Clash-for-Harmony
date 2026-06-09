package com.github.kr328.clash;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import okio.Okio;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity$launchWindowColorModeSync$1 extends SuspendLambda implements Function2 {
    public int label;
    public final /* synthetic */ MainActivity this$0;

    /* JADX INFO: renamed from: com.github.kr328.clash.MainActivity$launchWindowColorModeSync$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function3 {
        public /* synthetic */ ColorMode L$0;
        public /* synthetic */ boolean Z$0;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (ColorMode) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                kotlin.ResultKt.throwOnFailure(r7)
                com.github.kr328.clash.app.pref.ColorMode r7 = r6.L$0
                boolean r0 = r6.Z$0
                androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1$2 r1 = new androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1$2
                r2 = 7
                r1.<init>(r7, r0, r2)
                r2 = 4
                java.lang.String r3 = "MainActivity"
                java.lang.String r4 = "Window color mode changed"
                r5 = 0
                com.github.kr328.clash.misc.Logger.debug$default(r3, r4, r5, r1, r2)
                int r7 = r7.ordinal()
                r1 = 1
                if (r7 == 0) goto L29
                if (r7 == r1) goto L2c
                r0 = 2
                if (r7 != r0) goto L23
                goto L2d
            L23:
                androidx.startup.StartupException r7 = new androidx.startup.StartupException
                r7.<init>()
                throw r7
            L29:
                if (r0 == 0) goto L2c
                goto L2d
            L2c:
                r1 = 0
            L2d:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.MainActivity$launchWindowColorModeSync$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.MainActivity$launchWindowColorModeSync$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public /* synthetic */ boolean Z$0;
        public final /* synthetic */ MainActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MainActivity mainActivity, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Resources.Theme theme;
            int i;
            View decorView;
            int systemUiVisibility;
            View decorView2;
            int systemUiVisibility2;
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            MainActivity mainActivity = this.this$0;
            if (z) {
                theme = mainActivity.getTheme();
                i = R.style.AppTheme_Dark;
            } else {
                theme = mainActivity.getTheme();
                i = R.style.AppTheme_Light;
            }
            theme.applyStyle(i, true);
            Window window = mainActivity.getWindow();
            Resources.Theme theme2 = mainActivity.getTheme();
            TypedValue typedValue = new TypedValue();
            theme2.resolveAttribute(android.R.attr.windowBackground, typedValue, true);
            window.setBackgroundDrawable(new ColorDrawable(typedValue.data));
            Window window2 = mainActivity.getWindow();
            Resources.Theme theme3 = mainActivity.getTheme();
            TypedValue typedValue2 = new TypedValue();
            theme3.resolveAttribute(android.R.attr.windowLightStatusBar, typedValue2, true);
            if (typedValue2.data != 0) {
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowInsetsController windowInsetsController = window2.getDecorView().getWindowInsetsController();
                    if (windowInsetsController != null) {
                        windowInsetsController.setSystemBarsAppearance(8, 8);
                    }
                } else {
                    decorView = window2.getDecorView();
                    systemUiVisibility = window2.getDecorView().getSystemUiVisibility() | 8192;
                    decorView.setSystemUiVisibility(systemUiVisibility);
                }
            } else if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController windowInsetsController2 = window2.getDecorView().getWindowInsetsController();
                if (windowInsetsController2 != null) {
                    windowInsetsController2.setSystemBarsAppearance(0, 8);
                }
            } else {
                decorView = window2.getDecorView();
                systemUiVisibility = window2.getDecorView().getSystemUiVisibility() & (-8193);
                decorView.setSystemUiVisibility(systemUiVisibility);
            }
            Window window3 = mainActivity.getWindow();
            Resources.Theme theme4 = mainActivity.getTheme();
            TypedValue typedValue3 = new TypedValue();
            theme4.resolveAttribute(android.R.attr.windowLightStatusBar, typedValue3, true);
            if (typedValue3.data != 0) {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    WindowInsetsController windowInsetsController3 = window3.getDecorView().getWindowInsetsController();
                    if (windowInsetsController3 != null) {
                        windowInsetsController3.setSystemBarsAppearance(16, 16);
                    }
                } else if (i2 >= 26) {
                    decorView2 = window3.getDecorView();
                    systemUiVisibility2 = window3.getDecorView().getSystemUiVisibility() | 16;
                    decorView2.setSystemUiVisibility(systemUiVisibility2);
                }
            } else {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 30) {
                    WindowInsetsController windowInsetsController4 = window3.getDecorView().getWindowInsetsController();
                    if (windowInsetsController4 != null) {
                        windowInsetsController4.setSystemBarsAppearance(0, 16);
                    }
                } else if (i3 >= 26) {
                    decorView2 = window3.getDecorView();
                    systemUiVisibility2 = window3.getDecorView().getSystemUiVisibility() & (-17);
                    decorView2.setSystemUiVisibility(systemUiVisibility2);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$launchWindowColorModeSync$1(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainActivity$launchWindowColorModeSync$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainActivity$launchWindowColorModeSync$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MainActivity mainActivity = this.this$0;
            FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = new FlowKt__ZipKt$combine$$inlined$unsafeFlow$1(Okio.asStateFlow(Utf8.getStore(mainActivity), PropertiesKt.PropColorMode), mainActivity.isNight, new AnonymousClass1(null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(mainActivity, null);
            this.label = 1;
            if (ResultKt.collectLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
