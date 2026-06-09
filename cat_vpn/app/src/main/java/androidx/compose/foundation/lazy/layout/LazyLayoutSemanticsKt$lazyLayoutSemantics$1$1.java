package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.ScrollKt$scroll$2$semantics$1;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.github.kr328.clash.app.api.client.Http;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Handshake;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $accessibilityScrollState;
    public final /* synthetic */ Object $collectionInfo;
    public final /* synthetic */ Object $indexForKeyMapping;
    public final /* synthetic */ boolean $isVertical;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $scrollByAction;
    public final /* synthetic */ Object $scrollToIndexAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1(MagnifierKt$magnifier$4.AnonymousClass3 anonymousClass3, boolean z, ScrollAxisRange scrollAxisRange, ScrollKt$scroll$2$semantics$1.AnonymousClass1 anonymousClass1, Http.AnonymousClass3.AnonymousClass2 anonymousClass2, CollectionInfo collectionInfo) {
        super(1);
        this.$r8$classId = 0;
        this.$indexForKeyMapping = anonymousClass3;
        this.$isVertical = z;
        this.$accessibilityScrollState = scrollAxisRange;
        this.$scrollByAction = anonymousClass1;
        this.$scrollToIndexAction = anonymousClass2;
        this.$collectionInfo = collectionInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1(Role role, String str, boolean z, Function0 function0) {
        super(1);
        this.$r8$classId = 2;
        this.$indexForKeyMapping = role;
        this.$scrollToIndexAction = str;
        this.$accessibilityScrollState = null;
        this.$scrollByAction = null;
        this.$isVertical = z;
        this.$collectionInfo = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1(boolean z, Map map, MutableState mutableState, CoroutineScope coroutineScope, Function0 function0, MutableInteractionSourceImpl mutableInteractionSourceImpl) {
        super(1);
        this.$r8$classId = 3;
        this.$isVertical = z;
        this.$indexForKeyMapping = map;
        this.$scrollToIndexAction = mutableState;
        this.$accessibilityScrollState = coroutineScope;
        this.$scrollByAction = function0;
        this.$collectionInfo = mutableInteractionSourceImpl;
    }

    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        int i = this.$r8$classId;
        Object obj = this.$collectionInfo;
        Object obj2 = this.$scrollToIndexAction;
        Object obj3 = this.$scrollByAction;
        Object obj4 = this.$accessibilityScrollState;
        boolean z = this.$isVertical;
        Object obj5 = this.$indexForKeyMapping;
        switch (i) {
            case 0:
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) semanticsPropertyReceiver;
                semanticsConfiguration.set(SemanticsProperties.IndexForKey, (Function1) obj5);
                ScrollAxisRange scrollAxisRange = (ScrollAxisRange) obj4;
                if (z) {
                    SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.VerticalScrollAxisRange;
                    KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[7];
                    semanticsPropertyKey.setValue(semanticsPropertyReceiver, scrollAxisRange);
                } else {
                    SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.HorizontalScrollAxisRange;
                    KProperty kProperty2 = SemanticsPropertiesKt.$$delegatedProperties[6];
                    semanticsPropertyKey2.setValue(semanticsPropertyReceiver, scrollAxisRange);
                }
                Function2 function2 = (Function2) obj3;
                if (function2 != null) {
                    semanticsConfiguration.set(SemanticsActions.ScrollBy, new AccessibilityAction(null, function2));
                }
                Function1 function1 = (Function1) obj2;
                if (function1 != null) {
                    semanticsConfiguration.set(SemanticsActions.ScrollToIndex, new AccessibilityAction(null, function1));
                }
                SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.CollectionInfo;
                KProperty kProperty3 = SemanticsPropertiesKt.$$delegatedProperties[14];
                semanticsPropertyKey3.setValue(semanticsPropertyReceiver, (CollectionInfo) obj);
                break;
            default:
                Role role = (Role) obj5;
                if (role != null) {
                    SemanticsPropertiesKt.m416setRolekuIjeqM(semanticsPropertyReceiver, role.value);
                }
                Handshake.AnonymousClass2 anonymousClass2 = new Handshake.AnonymousClass2((Function0) obj, 1);
                KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsConfiguration semanticsConfiguration2 = (SemanticsConfiguration) semanticsPropertyReceiver;
                semanticsConfiguration2.set(SemanticsActions.OnClick, new AccessibilityAction((String) obj2, anonymousClass2));
                Function0 function0 = (Function0) obj4;
                if (function0 != null) {
                    semanticsConfiguration2.set(SemanticsActions.OnLongClick, new AccessibilityAction((String) obj3, new Handshake.AnonymousClass2(function0, 2)));
                }
                if (!z) {
                    semanticsConfiguration2.set(SemanticsProperties.Disabled, Unit.INSTANCE);
                }
                break;
        }
    }
}
