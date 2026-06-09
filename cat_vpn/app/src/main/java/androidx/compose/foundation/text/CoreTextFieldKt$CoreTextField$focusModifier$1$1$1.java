package androidx.compose.foundation.text;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldKt$CoreTextField$focusModifier$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ BringIntoViewRequester $bringIntoViewRequester;
    public final /* synthetic */ TextLayoutResultProxy $layoutResult;
    public final /* synthetic */ OffsetMapping $offsetMapping;
    public final /* synthetic */ TextFieldState $state;
    public final /* synthetic */ TextFieldValue $value;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(BringIntoViewRequester bringIntoViewRequester, TextFieldValue textFieldValue, TextFieldState textFieldState, TextLayoutResultProxy textLayoutResultProxy, OffsetMapping offsetMapping, Continuation continuation) {
        super(2, continuation);
        this.$bringIntoViewRequester = bringIntoViewRequester;
        this.$value = textFieldValue;
        this.$state = textFieldState;
        this.$layoutResult = textLayoutResultProxy;
        this.$offsetMapping = offsetMapping;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(this.$bringIntoViewRequester, this.$value, this.$state, this.$layoutResult, this.$offsetMapping, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoreTextFieldKt$CoreTextField$focusModifier$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6e
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.text.TextFieldState r7 = r6.$state
            androidx.compose.foundation.text.TextDelegate r7 = r7.textDelegate
            androidx.compose.foundation.text.TextLayoutResultProxy r1 = r6.$layoutResult
            androidx.compose.ui.text.TextLayoutResult r1 = r1.value
            r6.label = r3
            androidx.compose.ui.text.input.TextFieldValue r4 = r6.$value
            long r4 = r4.selection
            int r4 = androidx.compose.ui.text.TextRange.m429getMaximpl(r4)
            androidx.compose.ui.text.input.OffsetMapping r5 = r6.$offsetMapping
            int r4 = r5.originalToTransformed(r4)
            androidx.compose.ui.text.TextLayoutInput r5 = r1.layoutInput
            androidx.compose.ui.text.AnnotatedString r5 = r5.text
            int r5 = r5.length()
            if (r4 >= r5) goto L3d
            goto L41
        L3d:
            if (r4 == 0) goto L46
            int r4 = r4 + (-1)
        L41:
            androidx.compose.ui.geometry.Rect r7 = r1.getBoundingBox(r4)
            goto L5f
        L46:
            androidx.compose.ui.text.TextStyle r1 = r7.style
            java.lang.String r4 = androidx.compose.foundation.text.TextFieldDelegateKt.EmptyTextReplacement
            androidx.compose.ui.unit.Density r5 = r7.density
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r7.fontFamilyResolver
            long r3 = androidx.compose.foundation.text.TextFieldDelegateKt.computeSizeForDefaultText(r1, r5, r7, r4, r3)
            androidx.compose.ui.geometry.Rect r7 = new androidx.compose.ui.geometry.Rect
            int r1 = androidx.compose.ui.unit.IntSize.m468getHeightimpl(r3)
            float r1 = (float) r1
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r3, r3, r4, r1)
        L5f:
            androidx.compose.foundation.relocation.BringIntoViewRequester r1 = r6.$bringIntoViewRequester
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r1 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl) r1
            java.lang.Object r7 = r1.bringIntoView(r7, r6)
            if (r7 != r0) goto L6a
            goto L6b
        L6a:
            r7 = r2
        L6b:
            if (r7 != r0) goto L6e
            return r0
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
