package com.github.kr328.clash.app.component;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScopeImpl;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationRailKt$NavigationRail$1;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.R;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.Sessions$ProviderDescriptor;
import com.github.kr328.clash.app.component.PagerKt$Pager$1;
import com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProvidersPage$2$shorted$1$1;
import com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProvidersPage$2$shorted$1$2;
import com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProvidersPage$2$shorted$1$3;
import com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProvidersPage$2$shorted$1$4;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.navigation.BackHandlerKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.Handshake;
import okhttp3.TlsVersion;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class DialogsKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long AppIconSize;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.component.DialogsKt$loadApps$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ State $allApps$delegate;
        public final /* synthetic */ String $filterKeyword;
        public final /* synthetic */ boolean $includeSystemApps;
        public final /* synthetic */ Context $this_loadApps;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX INFO: renamed from: com.github.kr328.clash.app.component.DialogsKt$loadApps$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00171 extends SuspendLambda implements Function2 {
            public final /* synthetic */ ProduceStateScope $$this$produceState;
            public final /* synthetic */ State $allApps$delegate;
            public final /* synthetic */ String $filterKeyword;
            public final /* synthetic */ boolean $includeSystemApps;
            public final /* synthetic */ Context $this_loadApps;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00171(ProduceStateScope produceStateScope, State state, String str, Context context, boolean z, Continuation continuation) {
                super(2, continuation);
                this.$$this$produceState = produceStateScope;
                this.$allApps$delegate = state;
                this.$filterKeyword = str;
                this.$this_loadApps = context;
                this.$includeSystemApps = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00171(this.$$this$produceState, this.$allApps$delegate, this.$filterKeyword, this.$this_loadApps, this.$includeSystemApps, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C00171 c00171 = (C00171) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c00171.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                int i = DialogsKt.$r8$clinit;
                List list = (List) this.$allApps$delegate.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    AppInfo appInfo = (AppInfo) next;
                    String packageName = appInfo.getPackageName();
                    String str = this.$filterKeyword;
                    if (StringsKt__StringsKt.contains(packageName, str, true) || StringsKt__StringsKt.contains(appInfo.loadLabel(this.$this_loadApps), str, true)) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (this.$includeSystemApps || !((AppInfo) obj2).isSystemApp()) {
                        arrayList2.add(obj2);
                    }
                }
                ((ProduceStateScopeImpl) this.$$this$produceState).setValue(arrayList2);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(State state, String str, Context context, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$allApps$delegate = state;
            this.$filterKeyword = str;
            this.$this_loadApps = context;
            this.$includeSystemApps = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$allApps$delegate, this.$filterKeyword, this.$this_loadApps, this.$includeSystemApps, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                C00171 c00171 = new C00171(produceStateScope, this.$allApps$delegate, this.$filterKeyword, this.$this_loadApps, this.$includeSystemApps, null);
                this.label = 1;
                if (Sui.withContext(defaultScheduler, c00171, this) == coroutineSingletons) {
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

    static {
        float f = 28;
        int i = Dp.$r8$clinit;
        AppIconSize = _UtilKt.m646DpSizeYgX7TsA(f, f);
    }

    public static final void AccessControlPackagesDialog(Function0 function0, Set set, Function1 function1, Function1 function12, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(149876358);
        ResultKt.LargeDialog(function0, Okio.composableLambda(composerImpl, 293189597, new NavigationRailKt$NavigationRail$1(set, function1, function12, i, 11)), composerImpl, (i & 14) | 48);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new DialogsKt$AllPackagesPage$2(function0, set, function1, function12, i, 1);
    }

    public static final boolean AllPackagesPage$lambda$8(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    public static final void access$AllPackagesPage(final Function0 function0, final Set set, final Function1 function1, final Function1 function12, Composer composer, final int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1704701291);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        if (objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = _UtilKt.mutableStateOf$default(Boolean.TRUE);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        final MutableState mutableState = (MutableState) objNextSlot;
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = InsetsKt.LocalLayoutInsets;
        PaddingValuesImpl paddingValuesImplAsPaddingValues = ((LayoutInsets) composerImpl.consume(dynamicProvidableCompositionLocal)).withoutHorizontal().asPaddingValues(composerImpl);
        final PaddingValuesImpl paddingValuesImplAsPaddingValues2 = ((LayoutInsets) composerImpl.consume(dynamicProvidableCompositionLocal)).withoutVertical().asPaddingValues(composerImpl);
        final Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
        final MutableState mutableStateLoadApps = loadApps(context, set, "", AllPackagesPage$lambda$8(mutableState), composerImpl);
        final long jMo37toSizeXkaWNTQ = ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).mo37toSizeXkaWNTQ(AppIconSize);
        Okio.LazyColumn(null, null, paddingValuesImplAsPaddingValues, false, null, null, null, false, new Function1() { // from class: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1

            /* JADX INFO: renamed from: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1$1, reason: invalid class name */
            public final class AnonymousClass1 extends Lambda implements Function3 {
                public final /* synthetic */ int $$dirty;
                public final /* synthetic */ Object $horizontalPaddings;
                public final /* synthetic */ Object $includeSystemApps$delegate;
                public final /* synthetic */ Object $onSearchRequest;
                public final /* synthetic */ int $r8$classId;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(MutableState mutableState, VisualTransformation visualTransformation, int i, Function2 function2) {
                    super(3);
                    this.$r8$classId = 4;
                    this.$includeSystemApps$delegate = mutableState;
                    this.$horizontalPaddings = visualTransformation;
                    this.$$dirty = i;
                    this.$onSearchRequest = function2;
                }

                public static final void invoke$lambda$3$ActionButton(ImageVector imageVector, String str, Function0 function0, Composer composer) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    composerImpl.startReplaceableGroup(545501573);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                    Arrangement$Center$1 arrangement$Center$1 = Arrangement.Center;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    float f = 40;
                    Modifier modifierM55defaultMinSizeVpY3zN4 = SizeKt.m55defaultMinSizeVpY3zN4(Sui.m678paddingVpY3zN4(ActualKt.m169clickableXHw0xAI$default(ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape), false, null, function0, 7), 10, 5), f, f);
                    composerImpl.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Center$1, horizontal, composerImpl);
                    composerImpl.startReplaceableGroup(-1323940314);
                    Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                    ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM55defaultMinSizeVpY3zN4);
                    if (!(composerImpl.applier instanceof Applier)) {
                        _UtilKt.invalidApplier();
                        throw null;
                    }
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl.useNode();
                    }
                    composerImpl.reusing = false;
                    _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
                    IconKt.m137Iconww6aTOc(imageVector, str, SizeKt.m58size3ABfNKs(companion, 24), 0L, composerImpl, 384, 8);
                    Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 2), composerImpl, 6);
                    TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl, 0, 0, 32766);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
                    composerImpl.end(false);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x036c  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x03f6  */
                @Override // kotlin.jvm.functions.Function3
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invoke(java.lang.Object r47, java.lang.Object r48, java.lang.Object r49) {
                    /*
                        Method dump skipped, instruction units count: 1068
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1.AnonymousClass1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }

                public final void invoke$2(Composer composer, int i) {
                    ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                    int i2 = this.$r8$classId;
                    int i3 = this.$$dirty;
                    Object obj = this.$includeSystemApps$delegate;
                    Object obj2 = this.$onSearchRequest;
                    Object obj3 = this.$horizontalPaddings;
                    switch (i2) {
                        case 2:
                            if ((i & 81) == 16) {
                                ComposerImpl composerImpl = (ComposerImpl) composer;
                                if (composerImpl.getSkipping()) {
                                    composerImpl.skipToGroupEnd();
                                    return;
                                }
                            }
                            List list = (List) obj3;
                            ComposerImpl composerImpl2 = (ComposerImpl) composer;
                            composerImpl2.startReplaceableGroup(1157296644);
                            boolean zChanged = composerImpl2.changed(list);
                            Object objNextSlot = composerImpl2.nextSlot();
                            if (zChanged || objNextSlot == artificialStackFrames) {
                                objNextSlot = CollectionsKt___CollectionsKt.sortedWith(list, UnsignedKt.compareBy(ProvidersKt$ProvidersPage$2$shorted$1$1.INSTANCE, ProvidersKt$ProvidersPage$2$shorted$1$2.INSTANCE, ProvidersKt$ProvidersPage$2$shorted$1$3.INSTANCE, ProvidersKt$ProvidersPage$2$shorted$1$4.INSTANCE));
                                composerImpl2.updateValue(objNextSlot);
                            }
                            composerImpl2.end(false);
                            final List list2 = (List) objNextSlot;
                            composerImpl2.startReplaceableGroup(-492369756);
                            Object objNextSlot2 = composerImpl2.nextSlot();
                            if (objNextSlot2 == artificialStackFrames) {
                                objNextSlot2 = _UtilKt.mutableStateOf$default(null);
                                composerImpl2.updateValue(objNextSlot2);
                            }
                            composerImpl2.end(false);
                            final MutableState mutableState = (MutableState) objNextSlot2;
                            final Function2 function2 = (Function2) obj2;
                            final Function2 function22 = (Function2) obj;
                            final int i4 = this.$$dirty;
                            Okio.LazyColumn(null, null, null, false, null, null, null, false, 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01c6: INVOKE 
                                  (null androidx.compose.ui.Modifier)
                                  (null androidx.compose.foundation.lazy.LazyListState)
                                  (null androidx.compose.foundation.layout.PaddingValuesImpl)
                                  false
                                  (null androidx.compose.foundation.layout.Arrangement$Vertical)
                                  (null androidx.compose.ui.Alignment$Horizontal)
                                  (null androidx.compose.foundation.gestures.DefaultFlingBehavior)
                                  false
                                  (wrap:kotlin.jvm.functions.Function1:0x01bb: CONSTRUCTOR 
                                  (r9v9 'list2' java.util.List A[DONT_INLINE])
                                  (r10v3 'function2' kotlin.jvm.functions.Function2 A[DONT_INLINE])
                                  (r11v7 'function22' kotlin.jvm.functions.Function2 A[DONT_INLINE])
                                  (r12v3 'mutableState' androidx.compose.runtime.MutableState A[DONT_INLINE])
                                  (r13v1 'i4' int A[DONT_INLINE])
                                 A[MD:(java.util.List, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.MutableState, int):void (m), WRAPPED] (LINE:444) call: com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProvidersPage$2$1.<init>(java.util.List, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.MutableState, int):void type: CONSTRUCTOR)
                                  (r3v6 'composerImpl2' androidx.compose.runtime.ComposerImpl)
                                  (0 int)
                                  (255 int)
                                 STATIC call: okio.Okio.LazyColumn(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.PaddingValuesImpl, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Horizontal, androidx.compose.foundation.gestures.DefaultFlingBehavior, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void A[MD:(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.PaddingValuesImpl, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Horizontal, androidx.compose.foundation.gestures.DefaultFlingBehavior, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void (m)] (LINE:455) in method: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1.1.invoke$2(androidx.compose.runtime.Composer, int):void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProvidersPage$2$1, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 92 more
                                */
                            /*
                                Method dump skipped, instruction units count: 574
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1.AnonymousClass1.invoke$2(androidx.compose.runtime.Composer, int):void");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, int i, Object obj3, int i2) {
                            super(3);
                            this.$r8$classId = i2;
                            this.$horizontalPaddings = obj;
                            this.$onSearchRequest = obj2;
                            this.$$dirty = i;
                            this.$includeSystemApps$delegate = obj3;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, int i, int i2) {
                            super(3);
                            this.$r8$classId = i2;
                            this.$horizontalPaddings = obj;
                            this.$onSearchRequest = obj2;
                            this.$includeSystemApps$delegate = obj3;
                            this.$$dirty = i;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(Function3 function3, int i, SnapshotStateList snapshotStateList, MutableState mutableState) {
                            super(3);
                            this.$r8$classId = 5;
                            this.$horizontalPaddings = function3;
                            this.$$dirty = i;
                            this.$onSearchRequest = snapshotStateList;
                            this.$includeSystemApps$delegate = mutableState;
                        }

                        public final void invoke(Composer composer) {
                            int i = this.$r8$classId;
                            Object obj = this.$includeSystemApps$delegate;
                            Object obj2 = this.$onSearchRequest;
                            Object obj3 = this.$horizontalPaddings;
                            switch (i) {
                                case 1:
                                    Arrangement$Center$1 arrangement$Center$1 = Arrangement.Center;
                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                    FillModifier fillModifier = SizeKt.FillWholeMaxWidth;
                                    final Function2 function2 = (Function2) obj3;
                                    final Sessions$ProviderDescriptor sessions$ProviderDescriptor = (Sessions$ProviderDescriptor) obj2;
                                    final Function2 function22 = (Function2) obj;
                                    ComposerImpl composerImpl = (ComposerImpl) composer;
                                    composerImpl.startReplaceableGroup(693286680);
                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$Center$1, Alignment.Companion.Top, composerImpl);
                                    composerImpl.startReplaceableGroup(-1323940314);
                                    Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                                    ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
                                    ComposeUiNode.Companion.getClass();
                                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                                    ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(fillModifier);
                                    if (composerImpl.applier instanceof Applier) {
                                        composerImpl.startReusableNode();
                                        if (composerImpl.inserting) {
                                            composerImpl.createNode(shapesKt$LocalShapes$1);
                                        } else {
                                            composerImpl.useNode();
                                        }
                                        final int i2 = 0;
                                        composerImpl.reusing = false;
                                        _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
                                        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                                        composableLambdaImplMaterializerOf.invoke((Object) _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), (Object) composerImpl, (Object) 0);
                                        composerImpl.startReplaceableGroup(2058660585);
                                        ImageVector fileOpen = Utf8.getFileOpen();
                                        I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 2108066619, 1157296644);
                                        boolean zChanged = composerImpl.changed(i18nImplM);
                                        Object objNextSlot = composerImpl.nextSlot();
                                        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                                        if (zChanged || objNextSlot == artificialStackFrames) {
                                            objNextSlot = i18nImplM.RES.getString(R.string.i18n_profiles_edit_profile_open);
                                            composerImpl.updateValue(objNextSlot);
                                        }
                                        composerImpl.end(false);
                                        String str = (String) objNextSlot;
                                        composerImpl.end(false);
                                        composerImpl.startReplaceableGroup(511388516);
                                        boolean zChanged2 = composerImpl.changed(function2) | composerImpl.changed(sessions$ProviderDescriptor);
                                        Object objNextSlot2 = composerImpl.nextSlot();
                                        if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                                            objNextSlot2 = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00d7: CONSTRUCTOR (r14v2 'objNextSlot2' java.lang.Object) = 
                                                  (r6v2 'function2' kotlin.jvm.functions.Function2 A[DONT_INLINE])
                                                  (r5v2 'sessions$ProviderDescriptor' com.github.kr328.clash.app.api.Sessions$ProviderDescriptor A[DONT_INLINE])
                                                  (r12v2 'i2' int A[DONT_INLINE])
                                                 A[MD:(kotlin.jvm.functions.Function2, com.github.kr328.clash.app.api.Sessions$ProviderDescriptor, int):void (m)] (LINE:176) call: com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProviderController$1$2$1$1$1$1.<init>(kotlin.jvm.functions.Function2, com.github.kr328.clash.app.api.Sessions$ProviderDescriptor, int):void type: CONSTRUCTOR in method: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1.1.invoke(androidx.compose.runtime.Composer):void, file: classes.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                                	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.github.kr328.clash.app.main.profiles.editor.ProvidersKt$ProviderController$1$2$1$1$1$1, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 106 more
                                                */
                                            /*
                                                Method dump skipped, instruction units count: 558
                                                To view this dump change 'Code comments level' option to 'DEBUG'
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1.AnonymousClass1.invoke(androidx.compose.runtime.Composer):void");
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        LazyListScopeImpl lazyListScopeImpl = (LazyListScopeImpl) obj;
                                        LazyListScopeImpl.item$default(lazyListScopeImpl, null, Okio.composableLambdaInstance(new AnonymousClass1(paddingValuesImplAsPaddingValues2, function0, i, mutableState, 0), true, 1556711977), 3);
                                        List list = (List) mutableStateLoadApps.getValue();
                                        AnonymousClass2 anonymousClass2 = new Function1() { // from class: com.github.kr328.clash.app.component.DialogsKt$AllPackagesPage$1.2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return ((AppInfo) obj2).getPackageName();
                                            }
                                        };
                                        Set set2 = set;
                                        Context context2 = context;
                                        long j = jMo37toSizeXkaWNTQ;
                                        PaddingValuesImpl paddingValuesImpl = paddingValuesImplAsPaddingValues2;
                                        Function1 function13 = function12;
                                        Function1 function14 = function1;
                                        VpnService$createTun$1$1 vpnService$createTun$1$1 = VpnService$createTun$1$1.INSTANCE$12;
                                        lazyListScopeImpl._intervals.addInterval(list.size(), new LazyListIntervalContent(new DialogsKt$AllPackagesPage$1$invoke$$inlined$items$default$2(anonymousClass2, list, 0), new DialogsKt$AllPackagesPage$1$invoke$$inlined$items$default$2(vpnService$createTun$1$1, list, 1), Okio.composableLambdaInstance(new DialogsKt$AllPackagesPage$1$invoke$$inlined$items$default$4(list, set2, context2, j, paddingValuesImpl, function13, function14, 0), true, -632812321)));
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl, 0, 251);
                                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
                                if (recomposeScopeImplEndRestartGroup == null) {
                                    return;
                                }
                                recomposeScopeImplEndRestartGroup.block = new DialogsKt$AllPackagesPage$2(function0, set, function1, function12, i, 0);
                            }

                            public static final void access$FilteredPackagesPage(Function0 function0, Set set, Function1 function1, Function1 function12, Composer composer, int i) {
                                ComposerImpl composerImpl = (ComposerImpl) composer;
                                composerImpl.startRestartGroup(5797415);
                                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = InsetsKt.LocalLayoutInsets;
                                BackHandlerKt.OnBackPressedHandler(function0, Okio.composableLambda(composerImpl, -114376309, new PagerKt$Pager$1.AnonymousClass1(((LayoutInsets) composerImpl.consume(dynamicProvidableCompositionLocal)).withoutHorizontal().asPaddingValues(composerImpl), ((LayoutInsets) composerImpl.consume(dynamicProvidableCompositionLocal)).withoutVertical().asPaddingValues(composerImpl), set, function12, function1, 1)), composerImpl, (i & 14) | 48);
                                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
                                if (recomposeScopeImplEndRestartGroup == null) {
                                    return;
                                }
                                recomposeScopeImplEndRestartGroup.block = new DialogsKt$AllPackagesPage$2(function0, set, function1, function12, i, 2);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v13 */
                            /* JADX WARN: Type inference failed for: r5v5 */
                            /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
                            /* JADX INFO: renamed from: access$PackageEntry-nJ1p8Q0, reason: not valid java name */
                            public static final void m521access$PackageEntrynJ1p8Q0(final Function0 function0, final boolean z, final Context context, final AppInfo appInfo, final long j, Modifier modifier, Composer composer, final int i, final int i2) {
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal;
                                CombinedModifier.AnonymousClass1 anonymousClass1;
                                CombinedModifier.AnonymousClass1 anonymousClass12;
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal2;
                                Object obj;
                                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1;
                                Modifier modifier2;
                                CombinedModifier.AnonymousClass1 anonymousClass13;
                                ?? r5;
                                int i3;
                                ComposerImpl composerImpl = (ComposerImpl) composer;
                                composerImpl.startRestartGroup(-325136120);
                                int i4 = i2 & 32;
                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                Modifier modifier3 = i4 != 0 ? companion : modifier;
                                MutableState mutableStateProduceState = _UtilKt.produceState(null, appInfo, new DialogsKt$PackageEntry$icon$2(appInfo, context, j, null), composerImpl);
                                MutableState mutableStateProduceState2 = _UtilKt.produceState("", appInfo, new DialogsKt$PackageEntry$label$2(appInfo, context, null), composerImpl);
                                FillModifier fillModifier = SizeKt.FillWholeMaxWidth;
                                composerImpl.startReplaceableGroup(1157296644);
                                boolean zChanged = composerImpl.changed(function0);
                                Object objNextSlot = composerImpl.nextSlot();
                                Object obj2 = Alignment.Companion.Empty;
                                int i5 = 6;
                                if (zChanged || objNextSlot == obj2) {
                                    objNextSlot = new Handshake.AnonymousClass2(function0, i5);
                                    composerImpl.updateValue(objNextSlot);
                                }
                                composerImpl.end(false);
                                Modifier modifierThen = ActualKt.m169clickableXHw0xAI$default(fillModifier, false, null, (Function0) objNextSlot, 7).then(modifier3);
                                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                                composerImpl.startReplaceableGroup(693286680);
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl);
                                composerImpl.startReplaceableGroup(-1323940314);
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalDensity;
                                Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal3);
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = CompositionLocalsKt.LocalLayoutDirection;
                                LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal4);
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal5 = CompositionLocalsKt.LocalViewConfiguration;
                                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal5);
                                ComposeUiNode.Companion.getClass();
                                Modifier modifier4 = modifier3;
                                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierThen);
                                boolean z2 = composerImpl.applier instanceof Applier;
                                if (!z2) {
                                    _UtilKt.invalidApplier();
                                    throw null;
                                }
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(shapesKt$LocalShapes$12);
                                } else {
                                    composerImpl.useNode();
                                }
                                composerImpl.reusing = false;
                                CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetMeasurePolicy;
                                _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass14);
                                CombinedModifier.AnonymousClass1 anonymousClass15 = ComposeUiNode.Companion.SetDensity;
                                _UtilKt.m659setimpl(composerImpl, density, anonymousClass15);
                                CombinedModifier.AnonymousClass1 anonymousClass16 = ComposeUiNode.Companion.SetLayoutDirection;
                                _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass16);
                                CombinedModifier.AnonymousClass1 anonymousClass17 = ComposeUiNode.Companion.SetViewConfiguration;
                                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass17, composerImpl), composerImpl, 2058660585);
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                Bitmap bitmap = (Bitmap) mutableStateProduceState.getValue();
                                long j2 = AppIconSize;
                                if (bitmap != null) {
                                    composerImpl.startReplaceableGroup(-991099974);
                                    AndroidImageBitmap androidImageBitmap = new AndroidImageBitmap(bitmap);
                                    String str = (String) mutableStateProduceState2.getValue();
                                    Modifier modifierM59sizeVpY3zN4 = SizeKt.m59sizeVpY3zN4(companion, DpSize.m460getWidthD9Ej5fM(j2), DpSize.m459getHeightD9Ej5fM(j2));
                                    composerImpl.startReplaceableGroup(-1396260732);
                                    BiasAlignment biasAlignment = Alignment.Companion.Center;
                                    TlsVersion.Companion companion2 = Alignment.Companion.Fit;
                                    composerImpl.startReplaceableGroup(1157296644);
                                    boolean zChanged2 = composerImpl.changed(androidImageBitmap);
                                    Object objNextSlot2 = composerImpl.nextSlot();
                                    Object obj3 = objNextSlot2;
                                    if (zChanged2 || objNextSlot2 == obj2) {
                                        BitmapPainter bitmapPainter = new BitmapPainter(androidImageBitmap, IntOffset.Zero, UnsignedKt.IntSize(androidImageBitmap.getWidth(), androidImageBitmap.getHeight()));
                                        bitmapPainter.filterQuality = 1;
                                        composerImpl.updateValue(bitmapPainter);
                                        obj3 = bitmapPainter;
                                    }
                                    composerImpl.end(false);
                                    anonymousClass1 = anonymousClass16;
                                    anonymousClass13 = anonymousClass17;
                                    staticProvidableCompositionLocal = staticProvidableCompositionLocal5;
                                    anonymousClass12 = anonymousClass14;
                                    staticProvidableCompositionLocal2 = staticProvidableCompositionLocal4;
                                    obj = obj2;
                                    shapesKt$LocalShapes$1 = shapesKt$LocalShapes$12;
                                    modifier2 = modifier4;
                                    ResultKt.Image((BitmapPainter) obj3, str, modifierM59sizeVpY3zN4, biasAlignment, companion2, 1.0f, null, composerImpl, 392, 0);
                                    r5 = 0;
                                    composerImpl.end(false);
                                    composerImpl.end(false);
                                    i3 = 6;
                                    companion = companion;
                                } else {
                                    staticProvidableCompositionLocal = staticProvidableCompositionLocal5;
                                    anonymousClass1 = anonymousClass16;
                                    anonymousClass12 = anonymousClass14;
                                    staticProvidableCompositionLocal2 = staticProvidableCompositionLocal4;
                                    obj = obj2;
                                    shapesKt$LocalShapes$1 = shapesKt$LocalShapes$12;
                                    modifier2 = modifier4;
                                    anonymousClass13 = anonymousClass17;
                                    r5 = 0;
                                    composerImpl.startReplaceableGroup(-991099810);
                                    Sui.Spacer(SizeKt.m59sizeVpY3zN4(companion, DpSize.m460getWidthD9Ej5fM(j2), DpSize.m459getHeightD9Ej5fM(j2)), composerImpl, 6);
                                    composerImpl.end(false);
                                    i3 = 6;
                                }
                                float f = 15;
                                Sui.Spacer(SizeKt.m60width3ABfNKs(companion, f), composerImpl, i3);
                                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion);
                                composerImpl.startReplaceableGroup(-483455358);
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
                                composerImpl.startReplaceableGroup(-1323940314);
                                Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal3);
                                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
                                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal);
                                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierWeight$default);
                                if (!z2) {
                                    _UtilKt.invalidApplier();
                                    throw null;
                                }
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(shapesKt$LocalShapes$1);
                                } else {
                                    composerImpl.useNode();
                                }
                                composerImpl.reusing = r5;
                                int i6 = i3;
                                Modifier.Companion companion3 = companion;
                                composableLambdaImplMaterializerOf2.invoke(_BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyColumnMeasurePolicy, anonymousClass12, composerImpl, density2, anonymousClass15, composerImpl, layoutDirection2, anonymousClass1, composerImpl, viewConfiguration2, anonymousClass13, composerImpl), composerImpl, Integer.valueOf((int) r5));
                                composerImpl.startReplaceableGroup(2058660585);
                                String str2 = (String) mutableStateProduceState2.getValue();
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal6 = TypographyKt.LocalTypography;
                                TextKt.m161TextfLXpl1I(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(staticProvidableCompositionLocal6)).bodyLarge, composerImpl, 0, 0, 32766);
                                Sui.Spacer(SizeKt.m57height3ABfNKs(companion3, 2), composerImpl, i6);
                                TextKt.m161TextfLXpl1I(appInfo.getPackageName(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(staticProvidableCompositionLocal6)).bodySmall, composerImpl, 0, 0, 32766);
                                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, (boolean) r5, true, (boolean) r5, (boolean) r5);
                                Sui.Spacer(SizeKt.m60width3ABfNKs(companion3, f), composerImpl, i6);
                                Boolean boolValueOf = Boolean.valueOf(z);
                                int i7 = (i >> 3) & 14;
                                composerImpl.startReplaceableGroup(511388516);
                                boolean zChanged3 = composerImpl.changed(boolValueOf) | composerImpl.changed(function0);
                                Object objNextSlot3 = composerImpl.nextSlot();
                                if (zChanged3 || objNextSlot3 == obj) {
                                    objNextSlot3 = new ClickableKt$clickable$4$gesture$1$1.AnonymousClass2(z, function0, 8);
                                    composerImpl.updateValue(objNextSlot3);
                                }
                                composerImpl.end(r5);
                                CheckboxKt.Checkbox(z, (Function1) objNextSlot3, null, false, null, null, composerImpl, i7, 60);
                                composerImpl.end(r5);
                                composerImpl.end(true);
                                composerImpl.end(r5);
                                composerImpl.end(r5);
                                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
                                if (recomposeScopeImplEndRestartGroup == null) {
                                    return;
                                }
                                final Modifier modifier5 = modifier2;
                                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.github.kr328.clash.app.component.DialogsKt$PackageEntry$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        ((Number) obj5).intValue();
                                        DialogsKt.m521access$PackageEntrynJ1p8Q0(function0, z, context, appInfo, j, modifier5, (Composer) obj4, _UtilKt.updateChangedFlags(i | 1), i2);
                                        return Unit.INSTANCE;
                                    }
                                };
                            }

                            public static final MutableState loadApps(Context context, Set set, String str, boolean z, Composer composer) {
                                ComposerImpl composerImpl = (ComposerImpl) composer;
                                composerImpl.startReplaceableGroup(-1161690639);
                                EmptyList emptyList = EmptyList.INSTANCE;
                                MutableState mutableStateProduceState = _UtilKt.produceState(emptyList, context, new DialogsKt$loadApps$allApps$2(context, set, null), composerImpl);
                                Object[] objArr = {context, Integer.valueOf(System.identityHashCode((List) mutableStateProduceState.getValue())), str, Boolean.valueOf(z)};
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(mutableStateProduceState, str, context, z, null);
                                Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, 490154582, -492369756);
                                if (objM0m == Alignment.Companion.Empty) {
                                    objM0m = _UtilKt.mutableStateOf$default(emptyList);
                                    composerImpl.updateValue(objM0m);
                                }
                                composerImpl.end(false);
                                MutableState mutableState = (MutableState) objM0m;
                                UnsignedKt.LaunchedEffect(Arrays.copyOf(objArr, 4), (Function2) new SnapshotStateKt__ProduceStateKt$produceState$5(anonymousClass1, mutableState, null), (Composer) composerImpl);
                                composerImpl.end(false);
                                composerImpl.end(false);
                                return mutableState;
                            }
                        }
