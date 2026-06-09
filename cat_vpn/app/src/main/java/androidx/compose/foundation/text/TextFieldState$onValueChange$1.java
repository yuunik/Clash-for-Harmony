package androidx.compose.foundation.text;

import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.TextInputSession;
import com.github.kr328.clash.MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.lingala.zip4j.util.RawIO;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldState$onValueChange$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TextFieldState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TextFieldState$onValueChange$1(TextFieldState textFieldState, int i) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = textFieldState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Unit unit;
        TextInputSession textInputSession;
        Unit unit2 = Unit.INSTANCE;
        int i = this.$r8$classId;
        int i2 = 4;
        TextFieldState textFieldState = this.this$0;
        switch (i) {
            case 0:
                TextFieldValue textFieldValue = (TextFieldValue) obj;
                String str = textFieldValue.annotatedString.text;
                AnnotatedString annotatedString = textFieldState.untransformedText;
                if (!UnsignedKt.areEqual(str, annotatedString != null ? annotatedString.text : null)) {
                    textFieldState.handleState$delegate.setValue(HandleState.None);
                }
                textFieldState.onValueChangeOriginal.invoke(textFieldValue);
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) textFieldState.recomposeScope;
                CompositionImpl compositionImpl = recomposeScopeImpl.composition;
                if (compositionImpl != null) {
                    compositionImpl.invalidate$enumunboxing$(recomposeScopeImpl, null);
                }
                return unit2;
            case 1:
                return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(i2, textFieldState);
            case 2:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                if (layoutResult != null) {
                    layoutResult.decorationBoxCoordinates = layoutCoordinates;
                }
                return unit2;
            case 3:
                List list = (List) obj;
                if (textFieldState.getLayoutResult() != null) {
                    list.add(textFieldState.getLayoutResult().value);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                int i3 = ((ImeAction) obj).value;
                RawIO rawIO = textFieldState.keyboardActionRunner;
                rawIO.getClass();
                if (i3 == 7) {
                    function1 = rawIO.getKeyboardActions().onDone;
                } else {
                    if (i3 == 2) {
                        function1 = rawIO.getKeyboardActions().onGo;
                    } else {
                        if (i3 == 6) {
                            function1 = rawIO.getKeyboardActions().onNext;
                        } else {
                            if (i3 == 5) {
                                function1 = rawIO.getKeyboardActions().onPrevious;
                            } else {
                                if (i3 == 3) {
                                    function1 = rawIO.getKeyboardActions().onSearch;
                                } else {
                                    if (i3 == 4) {
                                        function1 = rawIO.getKeyboardActions().onSend;
                                    } else {
                                        if (!((i3 == 1) || i3 == 0)) {
                                            throw new IllegalStateException("invalid ImeAction".toString());
                                        }
                                        function1 = null;
                                    }
                                }
                            }
                        }
                    }
                }
                if (function1 != null) {
                    function1.invoke(rawIO);
                    unit = unit2;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    if (i3 == 6) {
                        FocusOwner focusOwner = (FocusOwner) rawIO.intBuff;
                        if (focusOwner == null) {
                            UnsignedKt.throwUninitializedPropertyAccessException("focusManager");
                            throw null;
                        }
                        ((FocusOwnerImpl) focusOwner).m195moveFocus3ESFkO8(1);
                    } else {
                        if (i3 == 5) {
                            FocusOwner focusOwner2 = (FocusOwner) rawIO.intBuff;
                            if (focusOwner2 == null) {
                                UnsignedKt.throwUninitializedPropertyAccessException("focusManager");
                                throw null;
                            }
                            ((FocusOwnerImpl) focusOwner2).m195moveFocus3ESFkO8(2);
                        } else {
                            if ((i3 == 7) && (textInputSession = (TextInputSession) rawIO.longBuff) != null && textInputSession.isOpen()) {
                                ((TextInputServiceAndroid) textInputSession.platformTextInputService).sendInputCommand(TextInputServiceAndroid.TextInputCommand.HideKeyboard);
                            }
                        }
                    }
                }
                return unit2;
        }
    }
}
