package androidx.compose.ui.window;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1;
import com.github.kr328.clash.app.api.LocalKt$LocalAPI$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidPopup_androidKt {
    public static final DynamicProvidableCompositionLocal LocalPopupTestTag = _UtilKt.compositionLocalOf$default(LocalKt$LocalAPI$1.INSTANCE$29);

    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function1 {
        public final /* synthetic */ Object $layoutDirection;
        public final /* synthetic */ Object $onDismissRequest;
        public final /* synthetic */ Object $popupLayout;
        public final /* synthetic */ Object $properties;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $testTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
            super(1);
            this.$r8$classId = i;
            this.$popupLayout = obj;
            this.$onDismissRequest = obj2;
            this.$properties = obj3;
            this.$testTag = obj4;
            this.$layoutDirection = obj5;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            TextLayoutResult textLayoutResult;
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            Object obj2 = this.$layoutDirection;
            Object obj3 = this.$testTag;
            Object obj4 = this.$properties;
            Object obj5 = this.$onDismissRequest;
            Object obj6 = this.$popupLayout;
            switch (i) {
                case 0:
                    PopupLayout popupLayout = (PopupLayout) obj6;
                    popupLayout.windowManager.addView(popupLayout, popupLayout.params);
                    popupLayout.updateParameters((Function0) obj5, (PopupProperties) obj4, (String) obj3, (LayoutDirection) obj2);
                    return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(9, popupLayout);
                case 1:
                    ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                    LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                    layoutNodeDrawScope.drawContent();
                    float fCoerceIn = Utf8.coerceIn(((Number) ((Animatable) obj6).getValue()).floatValue(), 0.0f, 1.0f);
                    if (!(fCoerceIn == 0.0f)) {
                        long j = ((TextFieldValue) obj4).selection;
                        int i2 = TextRange.$r8$clinit;
                        int iOriginalToTransformed = ((OffsetMapping) obj5).originalToTransformed((int) (j >> 32));
                        TextLayoutResultProxy layoutResult = ((TextFieldState) obj3).getLayoutResult();
                        Rect rect = (layoutResult == null || (textLayoutResult = layoutResult.value) == null) ? new Rect(0.0f, 0.0f, 0.0f, 0.0f) : textLayoutResult.getCursorRect(iOriginalToTransformed);
                        float fMo36toPx0680j_4 = layoutNodeDrawScope.mo36toPx0680j_4(TextFieldCursorKt.DefaultCursorThickness);
                        float f = fMo36toPx0680j_4 / 2;
                        float f2 = rect.left + f;
                        float fM214getWidthimpl = Size.m214getWidthimpl(layoutNodeDrawScope.mo321getSizeNHjbRc()) - f;
                        if (f2 > fM214getWidthimpl) {
                            f2 = fM214getWidthimpl;
                        }
                        contentDrawScope.mo296drawLine1RTmtNc((Brush) obj2, ActualKt.Offset(f2, rect.top), ActualKt.Offset(f2, rect.bottom), (496 & 8) != 0 ? 0.0f : fMo36toPx0680j_4, 0, (496 & 64) != 0 ? 1.0f : fCoerceIn, null, (496 & 256) != 0 ? 3 : 0);
                    }
                    return unit;
                default:
                    long j2 = ((Offset) obj).packedValue;
                    IntRect intRect = (IntRect) ((MutableState) obj4).getValue();
                    long jIntOffset = ResultKt.IntOffset((int) Offset.m203getXimpl(j2), (int) Offset.m204getYimpl(j2));
                    intRect.getClass();
                    int i3 = IntOffset.$r8$clinit;
                    int i4 = (int) (jIntOffset >> 32);
                    if (i4 >= intRect.left && i4 < intRect.right && IntOffset.m464getYimpl(jIntOffset) >= intRect.top && IntOffset.m464getYimpl(jIntOffset) < intRect.bottom) {
                        ((Ref$FloatRef) obj6).element = ((Number) ((State) obj3).getValue()).floatValue();
                        ((Ref$FloatRef) obj5).element = 0.0f;
                        ((MutableState) obj2).setValue(Boolean.TRUE);
                    }
                    return unit;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5, reason: invalid class name */
    public final class AnonymousClass5 extends SuspendLambda implements Function2 {
        public final /* synthetic */ PopupLayout $popupLayout;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(PopupLayout popupLayout, Continuation continuation) {
            super(2, continuation);
            this.$popupLayout = popupLayout;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$popupLayout, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Path cross not found for [B:16:0x0053, B:18:0x0057], limit reached: 21 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003e -> B:14:0x0041). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L12
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r9
                goto L41
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1a:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
                r1 = r10
                r10 = r9
            L23:
                boolean r3 = kotlin.UnsignedKt.isActive(r1)
                if (r3 == 0) goto L5b
                androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1 r3 = new kotlin.jvm.functions.Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1
                    static {
                        /*
                            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1 r0 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1) androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1.INSTANCE androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.AndroidPopup_androidKt.AnonymousClass5.AnonymousClass1.<clinit>():void");
                    }

                    {
                        /*
                            r1 = this;
                            r0 = 1
                            r1.<init>(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.AndroidPopup_androidKt.AnonymousClass5.AnonymousClass1.<init>():void");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                        /*
                            r0 = this;
                            java.lang.Number r1 = (java.lang.Number) r1
                            r1.longValue()
                            kotlin.Unit r1 = kotlin.Unit.INSTANCE
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.AndroidPopup_androidKt.AnonymousClass5.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                    }
                }
                r10.L$0 = r1
                r10.label = r2
                kotlin.coroutines.CoroutineContext r4 = r10._context
                androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion.$$INSTANCE$2
                kotlin.coroutines.CoroutineContext$Element r4 = r4.get(r5)
                androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility.m(r4)
                java.lang.Object r3 = okio._UtilKt.withFrameNanos(r3, r10)
                if (r3 != r0) goto L41
                return r0
            L41:
                androidx.compose.ui.window.PopupLayout r3 = r10.$popupLayout
                int[] r4 = r3.locationOnScreen
                r5 = 0
                r6 = r4[r5]
                r7 = r4[r2]
                android.view.View r8 = r3.composeView
                r8.getLocationOnScreen(r4)
                r5 = r4[r5]
                if (r6 != r5) goto L57
                r4 = r4[r2]
                if (r7 == r4) goto L23
            L57:
                r3.updateParentBounds$ui_release()
                goto L23
            L5b:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.AndroidPopup_androidKt.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7, reason: invalid class name */
    public final class AnonymousClass7 extends Lambda implements Function1 {
        public final /* synthetic */ PopupLayout $popupLayout;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass7(PopupLayout popupLayout, int i) {
            super(1);
            this.$r8$classId = i;
            this.$popupLayout = popupLayout;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            PopupLayout popupLayout = this.$popupLayout;
            switch (i) {
                case 0:
                    popupLayout.updateParentLayoutCoordinates(((LayoutCoordinates) obj).getParentLayoutCoordinates());
                    break;
                default:
                    popupLayout.m483setPopupContentSizefhxjrPA(new IntSize(((IntSize) obj).packedValue));
                    popupLayout.updatePosition();
                    break;
            }
            return unit;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Popup(androidx.compose.ui.window.PopupPositionProvider r23, kotlin.jvm.functions.Function0 r24, androidx.compose.ui.window.PopupProperties r25, kotlin.jvm.functions.Function2 r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.AndroidPopup_androidKt.Popup(androidx.compose.ui.window.PopupPositionProvider, kotlin.jvm.functions.Function0, androidx.compose.ui.window.PopupProperties, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }
}
