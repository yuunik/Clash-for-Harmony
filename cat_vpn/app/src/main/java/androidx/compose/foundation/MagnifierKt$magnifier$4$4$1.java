package androidx.compose.foundation;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.component.PagerKt$Pager$1$pagerScope$1;
import com.github.kr328.clash.app.main.ComposableSingletons$MainPageKt;
import com.github.kr328.clash.app.main.Destination;
import com.github.kr328.clash.app.main.MainPageKt$MainPage$2$1$1$1$1;
import com.github.kr328.clash.app.main.profiles.ViewModel;
import com.github.kr328.clash.app.main.profiles.ViewModel$newSession$1;
import com.github.kr328.clash.app.main.profiles.ViewModel$select$1;
import com.github.kr328.clash.app.main.profiles.creator.CreateSpec;
import com.github.kr328.clash.app.main.settings.Category;
import com.github.kr328.clash.app.main.settings.ComposableSingletons$SettingsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Dispatchers;
import okio.Okio;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierKt$magnifier$4$4$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ State $sourceCenterInRoot$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MagnifierKt$magnifier$4$4$1(State state, int i) {
        super(1);
        this.$r8$classId = i;
        this.$sourceCenterInRoot$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = 0;
        int i2 = this.$r8$classId;
        State state = this.$sourceCenterInRoot$delegate;
        switch (i2) {
            case 0:
                ((SemanticsConfiguration) ((SemanticsPropertyReceiver) obj)).set(MagnifierKt.MagnifierPositionInRoot, new AnonymousClass1(state, i));
                break;
            case 1:
                invoke((ReusableGraphicsLayerScope) obj);
                break;
            case 2:
                invoke((ReusableGraphicsLayerScope) obj);
                break;
            case 3:
                break;
            case 4:
                ((Function1) state.getValue()).invoke(new Offset(((Offset) obj).packedValue));
                break;
            case 5:
                break;
            case 6:
                invoke((PagerKt$Pager$1$pagerScope$1) obj);
                break;
            case 7:
                ViewModel viewModelAccess$ProfilesBody$lambda$0 = Okio.access$ProfilesBody$lambda$0(state);
                viewModelAccess$ProfilesBody$lambda$0.getClass();
                Sui.launch$default(viewModelAccess$ProfilesBody$lambda$0, null, 0, new ViewModel$select$1(viewModelAccess$ProfilesBody$lambda$0, ((Profiles.Profile) obj).id, null), 3);
                break;
            case 8:
                ViewModel viewModelAccess$ProfilesBody$lambda$02 = Okio.access$ProfilesBody$lambda$0(state);
                viewModelAccess$ProfilesBody$lambda$02.getClass();
                Sui.launch$default(viewModelAccess$ProfilesBody$lambda$02, Dispatchers.IO, 0, new ViewModel$newSession$1((CreateSpec) obj, viewModelAccess$ProfilesBody$lambda$02, null), 2);
                break;
            default:
                invoke((PagerKt$Pager$1$pagerScope$1) obj);
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.MagnifierKt$magnifier$4$4$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ State $sourceCenterInRoot$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(State state, int i) {
            super(0);
            this.$r8$classId = i;
            this.$sourceCenterInRoot$delegate = state;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    m16invoke();
                    break;
                case 7:
                    m16invoke();
                    break;
                case 8:
                    m16invoke();
                    break;
                case 9:
                    m16invoke();
                    break;
                case 10:
                    m16invoke();
                    break;
                case 11:
                    m16invoke();
                    break;
                default:
                    m16invoke();
                    break;
            }
            return unit;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Boolean invoke$1() {
            /*
                r2 = this;
                int r0 = r2.$r8$classId
                androidx.compose.runtime.State r1 = r2.$sourceCenterInRoot$delegate
                switch(r0) {
                    case 1: goto L8;
                    default: goto L7;
                }
            L7:
                goto L19
            L8:
                java.lang.Object r0 = r1.getValue()
                androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
                long r0 = r0.packedValue
                boolean r0 = androidx.compose.ui.ActualKt.m171isSpecifiedk4lQ0M(r0)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
            L19:
                java.lang.Object r0 = r1.getValue()
                androidx.compose.foundation.gestures.ScrollingLogic r0 = (androidx.compose.foundation.gestures.ScrollingLogic) r0
                androidx.compose.foundation.gestures.ScrollableState r1 = r0.scrollableState
                boolean r1 = r1.isScrollInProgress()
                if (r1 != 0) goto L42
                androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r0.isNestedFlinging
                java.lang.Object r1 = r1.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L42
                r1 = 0
                androidx.compose.foundation.OverscrollEffect r0 = r0.overscrollEffect
                if (r0 == 0) goto L3f
                boolean r0 = r0.isInProgress()
                goto L40
            L3f:
                r0 = r1
            L40:
                if (r0 == 0) goto L43
            L42:
                r1 = 1
            L43:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.MagnifierKt$magnifier$4$4$1.AnonymousClass1.invoke$1():java.lang.Boolean");
        }

        /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
        public final long m15invokeF1C5BW0() {
            int i = this.$r8$classId;
            State state = this.$sourceCenterInRoot$delegate;
            switch (i) {
                case 0:
                    break;
                case 4:
                    break;
                default:
                    AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                    break;
            }
            return ((Offset) state.getValue()).packedValue;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m16invoke() {
            int i = this.$r8$classId;
            State state = this.$sourceCenterInRoot$delegate;
            switch (i) {
                case 6:
                    Okio.access$ProfilesBody$lambda$0(state).updater.reset();
                    break;
                case 7:
                    Okio.access$ProfilesBody$lambda$0(state).updater.reset();
                    break;
                case 8:
                    Okio.access$ProfilesBody$lambda$0(state).sessionsTask.reset();
                    break;
                case 9:
                    Okio.access$ProfilesBody$lambda$0(state).sessionsTask.reset();
                    break;
                case 10:
                    Okio.access$ProfilesBody$lambda$0(state).sessionsTask.reset();
                    break;
                case 11:
                    ((com.github.kr328.clash.app.main.profiles.editor.ViewModel) state.getValue()).tasks.reset();
                    break;
                default:
                    ((com.github.kr328.clash.app.main.profiles.editor.ViewModel) state.getValue()).tasks.reset();
                    break;
            }
        }
    }

    public final void invoke(ReusableGraphicsLayerScope reusableGraphicsLayerScope) {
        int i = this.$r8$classId;
        State state = this.$sourceCenterInRoot$delegate;
        switch (i) {
            case 1:
                reusableGraphicsLayerScope.alpha = ((Number) state.getValue()).floatValue();
                break;
            default:
                TwoWayConverterImpl twoWayConverterImpl = EnterExitTransitionKt.TransformOriginVectorConverter;
                reusableGraphicsLayerScope.alpha = ((Number) state.getValue()).floatValue();
                break;
        }
    }

    public final void invoke(PagerKt$Pager$1$pagerScope$1 pagerKt$Pager$1$pagerScope$1) {
        List list;
        MainPageKt$MainPage$2$1$1$1$1 mainPageKt$MainPage$2$1$1$1$1;
        int i;
        ComposableLambdaImpl composableLambdaImplComposableLambdaInstance;
        int i2 = this.$r8$classId;
        State state = this.$sourceCenterInRoot$delegate;
        switch (i2) {
            case 6:
                pagerKt$Pager$1$pagerScope$1.$pagesArray.add(ComposableSingletons$MainPageKt.f28lambda1);
                ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$MainPageKt.f29lambda2;
                List list2 = pagerKt$Pager$1$pagerScope$1.$pagesArray;
                list2.add(composableLambdaImpl);
                list2.add(Okio.composableLambdaInstance(new MainPageKt$MainPage$2$1$1$1$1(state, 0), true, -656784112));
                list2.add(ComposableSingletons$MainPageKt.f30lambda3);
                break;
            default:
                switch (Category.Companion.$r8$classId) {
                    case 10:
                        list = Destination.available;
                        break;
                    default:
                        list = Category.available;
                        break;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    switch (((Category) it.next()).ordinal()) {
                        case 1:
                            mainPageKt$MainPage$2$1$1$1$1 = new MainPageKt$MainPage$2$1$1$1$1(state, 10);
                            i = -1907212983;
                            composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(mainPageKt$MainPage$2$1$1$1$1, true, i);
                            pagerKt$Pager$1$pagerScope$1.$pagesArray.add(composableLambdaImplComposableLambdaInstance);
                            break;
                        case 2:
                            mainPageKt$MainPage$2$1$1$1$1 = new MainPageKt$MainPage$2$1$1$1$1(state, 11);
                            i = -1598622656;
                            composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(mainPageKt$MainPage$2$1$1$1$1, true, i);
                            pagerKt$Pager$1$pagerScope$1.$pagesArray.add(composableLambdaImplComposableLambdaInstance);
                            break;
                        case 3:
                            mainPageKt$MainPage$2$1$1$1$1 = new MainPageKt$MainPage$2$1$1$1$1(state, 12);
                            i = 1288133889;
                            composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(mainPageKt$MainPage$2$1$1$1$1, true, i);
                            pagerKt$Pager$1$pagerScope$1.$pagesArray.add(composableLambdaImplComposableLambdaInstance);
                            break;
                        case 4:
                            mainPageKt$MainPage$2$1$1$1$1 = new MainPageKt$MainPage$2$1$1$1$1(state, 13);
                            i = -120076862;
                            composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(mainPageKt$MainPage$2$1$1$1$1, true, i);
                            pagerKt$Pager$1$pagerScope$1.$pagesArray.add(composableLambdaImplComposableLambdaInstance);
                            break;
                        case 5:
                            mainPageKt$MainPage$2$1$1$1$1 = new MainPageKt$MainPage$2$1$1$1$1(state, 14);
                            i = -1528287613;
                            composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(mainPageKt$MainPage$2$1$1$1$1, true, i);
                            pagerKt$Pager$1$pagerScope$1.$pagesArray.add(composableLambdaImplComposableLambdaInstance);
                            break;
                        case 6:
                            composableLambdaImplComposableLambdaInstance = ComposableSingletons$SettingsKt.f189lambda2;
                            pagerKt$Pager$1$pagerScope$1.$pagesArray.add(composableLambdaImplComposableLambdaInstance);
                            break;
                    }
                }
                break;
        }
    }
}
