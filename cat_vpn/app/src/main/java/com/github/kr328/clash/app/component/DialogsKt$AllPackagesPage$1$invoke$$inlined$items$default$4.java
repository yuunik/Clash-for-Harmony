package com.github.kr328.clash.app.component;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class DialogsKt$AllPackagesPage$1$invoke$$inlined$items$default$4 extends Lambda implements Function4 {
    public final /* synthetic */ Function1 $addPackage$inlined;
    public final /* synthetic */ Context $context$inlined;
    public final /* synthetic */ PaddingValuesImpl $horizontalPaddings$inlined;
    public final /* synthetic */ long $iconSize$inlined;
    public final /* synthetic */ List $items;
    public final /* synthetic */ Set $packages$inlined;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 $removePackage$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DialogsKt$AllPackagesPage$1$invoke$$inlined$items$default$4(List list, Set set, Context context, long j, PaddingValuesImpl paddingValuesImpl, Function1 function1, Function1 function12, int i) {
        super(4);
        this.$r8$classId = i;
        this.$items = list;
        this.$packages$inlined = set;
        this.$context$inlined = context;
        this.$iconSize$inlined = j;
        this.$horizontalPaddings$inlined = paddingValuesImpl;
        this.$removePackage$inlined = function1;
        this.$addPackage$inlined = function12;
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((LazyItemScopeImpl) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                break;
            default:
                invoke((LazyItemScopeImpl) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(LazyItemScopeImpl lazyItemScopeImpl, int i, Composer composer, int i2) {
        int i3;
        int i4;
        int i5 = this.$r8$classId;
        PaddingValuesImpl paddingValuesImpl = this.$horizontalPaddings$inlined;
        List list = this.$items;
        switch (i5) {
            case 0:
                if ((i2 & 14) == 0) {
                    i4 = (((ComposerImpl) composer).changed(lazyItemScopeImpl) ? 4 : 2) | i2;
                } else {
                    i4 = i2;
                }
                if ((i2 & 112) == 0) {
                    i4 |= ((ComposerImpl) composer).changed(i) ? 32 : 16;
                }
                if ((i4 & 731) == 146) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                final AppInfo appInfo = (AppInfo) list.get(i);
                final Set set = this.$packages$inlined;
                final Function1 function1 = this.$removePackage$inlined;
                final Function1 function12 = this.$addPackage$inlined;
                final int i6 = 0;
                DialogsKt.m521access$PackageEntrynJ1p8Q0(new Function0() { // from class: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Object invoke() {
                        Unit unit = Unit.INSTANCE;
                        switch (i6) {
                            case 0:
                                m522invoke();
                                break;
                            default:
                                m522invoke();
                                break;
                        }
                        return unit;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m522invoke() {
                        int i7 = i6;
                        Function1 function13 = function1;
                        Function1 function14 = function12;
                        Set set2 = set;
                        AppInfo appInfo2 = appInfo;
                        switch (i7) {
                            case 0:
                                if (!set2.contains(appInfo2.getPackageName())) {
                                    function13 = function14;
                                }
                                function13.invoke(appInfo2.getPackageName());
                                break;
                            default:
                                if (!set2.contains(appInfo2.getPackageName())) {
                                    function13 = function14;
                                }
                                function13.invoke(appInfo2.getPackageName());
                                break;
                        }
                    }
                }, set.contains(appInfo.getPackageName()), this.$context$inlined, appInfo, this.$iconSize$inlined, Sui.m678paddingVpY3zN4(Sui.padding(LazyItemScopeImpl.animateItemPlacement$default(lazyItemScopeImpl), paddingValuesImpl), 20, 8), composer, (((i4 & 14) << 6) & 7168) | 512, 0);
                break;
            default:
                if ((i2 & 14) == 0) {
                    i3 = (((ComposerImpl) composer).changed(lazyItemScopeImpl) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 112) == 0) {
                    i3 |= ((ComposerImpl) composer).changed(i) ? 32 : 16;
                }
                if ((i3 & 731) == 146) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                final AppInfo appInfo2 = (AppInfo) list.get(i);
                final Set set2 = this.$packages$inlined;
                final Function1 function13 = this.$removePackage$inlined;
                final Function1 function14 = this.$addPackage$inlined;
                final int i7 = 1;
                DialogsKt.m521access$PackageEntrynJ1p8Q0(new Function0() { // from class: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Object invoke() {
                        Unit unit = Unit.INSTANCE;
                        switch (i7) {
                            case 0:
                                m522invoke();
                                break;
                            default:
                                m522invoke();
                                break;
                        }
                        return unit;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m522invoke() {
                        int i72 = i7;
                        Function1 function132 = function13;
                        Function1 function142 = function14;
                        Set set22 = set2;
                        AppInfo appInfo22 = appInfo2;
                        switch (i72) {
                            case 0:
                                if (!set22.contains(appInfo22.getPackageName())) {
                                    function132 = function142;
                                }
                                function132.invoke(appInfo22.getPackageName());
                                break;
                            default:
                                if (!set22.contains(appInfo22.getPackageName())) {
                                    function132 = function142;
                                }
                                function132.invoke(appInfo22.getPackageName());
                                break;
                        }
                    }
                }, set2.contains(appInfo2.getPackageName()), this.$context$inlined, appInfo2, this.$iconSize$inlined, Sui.m678paddingVpY3zN4(Sui.padding(LazyItemScopeImpl.animateItemPlacement$default(lazyItemScopeImpl), paddingValuesImpl), 20, 8), composer, (((i3 & 14) << 6) & 7168) | 512, 0);
                break;
        }
    }
}
