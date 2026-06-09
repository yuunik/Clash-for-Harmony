package androidx.compose.foundation;

import androidx.compose.foundation.interaction.DragInteraction$Cancel;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction$Cancel;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class FocusableKt$focusable$2$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ MutableState $focusedInteraction;
    public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FocusableKt$focusable$2$1$1(MutableState mutableState, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i) {
        super(1);
        this.$r8$classId = i;
        this.$focusedInteraction = mutableState;
        this.$interactionSource = mutableInteractionSourceImpl;
    }

    public final DisposableEffectResult invoke() {
        int i = this.$r8$classId;
        final MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
        final MutableState mutableState = this.$focusedInteraction;
        switch (i) {
            case 0:
                final int i2 = 0;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.FocusableKt$focusable$2$1$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        int i3 = i2;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                        MutableState mutableState2 = mutableState;
                        switch (i3) {
                            case 0:
                                FocusInteraction$Focus focusInteraction$Focus = (FocusInteraction$Focus) mutableState2.getValue();
                                if (focusInteraction$Focus != null) {
                                    FocusInteraction$Unfocus focusInteraction$Unfocus = new FocusInteraction$Unfocus(focusInteraction$Focus);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(focusInteraction$Unfocus);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 1:
                                HoverInteraction$Enter hoverInteraction$Enter = (HoverInteraction$Enter) mutableState2.getValue();
                                if (hoverInteraction$Enter != null) {
                                    mutableInteractionSourceImpl2.tryEmit(new HoverInteraction$Exit(hoverInteraction$Enter));
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 2:
                                DragInteraction$Start dragInteraction$Start = (DragInteraction$Start) mutableState2.getValue();
                                if (dragInteraction$Start != null) {
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(new DragInteraction$Cancel(dragInteraction$Start));
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            default:
                                PressInteraction$Press pressInteraction$Press = (PressInteraction$Press) mutableState2.getValue();
                                if (pressInteraction$Press != null) {
                                    PressInteraction$Cancel pressInteraction$Cancel = new PressInteraction$Cancel(pressInteraction$Press);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(pressInteraction$Cancel);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                        }
                    }
                };
            case 1:
                final int i3 = 1;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.FocusableKt$focusable$2$1$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        int i32 = i3;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                        MutableState mutableState2 = mutableState;
                        switch (i32) {
                            case 0:
                                FocusInteraction$Focus focusInteraction$Focus = (FocusInteraction$Focus) mutableState2.getValue();
                                if (focusInteraction$Focus != null) {
                                    FocusInteraction$Unfocus focusInteraction$Unfocus = new FocusInteraction$Unfocus(focusInteraction$Focus);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(focusInteraction$Unfocus);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 1:
                                HoverInteraction$Enter hoverInteraction$Enter = (HoverInteraction$Enter) mutableState2.getValue();
                                if (hoverInteraction$Enter != null) {
                                    mutableInteractionSourceImpl2.tryEmit(new HoverInteraction$Exit(hoverInteraction$Enter));
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 2:
                                DragInteraction$Start dragInteraction$Start = (DragInteraction$Start) mutableState2.getValue();
                                if (dragInteraction$Start != null) {
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(new DragInteraction$Cancel(dragInteraction$Start));
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            default:
                                PressInteraction$Press pressInteraction$Press = (PressInteraction$Press) mutableState2.getValue();
                                if (pressInteraction$Press != null) {
                                    PressInteraction$Cancel pressInteraction$Cancel = new PressInteraction$Cancel(pressInteraction$Press);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(pressInteraction$Cancel);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                        }
                    }
                };
            case 2:
                final int i4 = 2;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.FocusableKt$focusable$2$1$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        int i32 = i4;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                        MutableState mutableState2 = mutableState;
                        switch (i32) {
                            case 0:
                                FocusInteraction$Focus focusInteraction$Focus = (FocusInteraction$Focus) mutableState2.getValue();
                                if (focusInteraction$Focus != null) {
                                    FocusInteraction$Unfocus focusInteraction$Unfocus = new FocusInteraction$Unfocus(focusInteraction$Focus);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(focusInteraction$Unfocus);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 1:
                                HoverInteraction$Enter hoverInteraction$Enter = (HoverInteraction$Enter) mutableState2.getValue();
                                if (hoverInteraction$Enter != null) {
                                    mutableInteractionSourceImpl2.tryEmit(new HoverInteraction$Exit(hoverInteraction$Enter));
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 2:
                                DragInteraction$Start dragInteraction$Start = (DragInteraction$Start) mutableState2.getValue();
                                if (dragInteraction$Start != null) {
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(new DragInteraction$Cancel(dragInteraction$Start));
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            default:
                                PressInteraction$Press pressInteraction$Press = (PressInteraction$Press) mutableState2.getValue();
                                if (pressInteraction$Press != null) {
                                    PressInteraction$Cancel pressInteraction$Cancel = new PressInteraction$Cancel(pressInteraction$Press);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(pressInteraction$Cancel);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                        }
                    }
                };
            default:
                final int i5 = 3;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.FocusableKt$focusable$2$1$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        int i32 = i5;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                        MutableState mutableState2 = mutableState;
                        switch (i32) {
                            case 0:
                                FocusInteraction$Focus focusInteraction$Focus = (FocusInteraction$Focus) mutableState2.getValue();
                                if (focusInteraction$Focus != null) {
                                    FocusInteraction$Unfocus focusInteraction$Unfocus = new FocusInteraction$Unfocus(focusInteraction$Focus);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(focusInteraction$Unfocus);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 1:
                                HoverInteraction$Enter hoverInteraction$Enter = (HoverInteraction$Enter) mutableState2.getValue();
                                if (hoverInteraction$Enter != null) {
                                    mutableInteractionSourceImpl2.tryEmit(new HoverInteraction$Exit(hoverInteraction$Enter));
                                    mutableState2.setValue(null);
                                }
                                break;
                            case 2:
                                DragInteraction$Start dragInteraction$Start = (DragInteraction$Start) mutableState2.getValue();
                                if (dragInteraction$Start != null) {
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(new DragInteraction$Cancel(dragInteraction$Start));
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                            default:
                                PressInteraction$Press pressInteraction$Press = (PressInteraction$Press) mutableState2.getValue();
                                if (pressInteraction$Press != null) {
                                    PressInteraction$Cancel pressInteraction$Cancel = new PressInteraction$Cancel(pressInteraction$Press);
                                    if (mutableInteractionSourceImpl2 != null) {
                                        mutableInteractionSourceImpl2.tryEmit(pressInteraction$Cancel);
                                    }
                                    mutableState2.setValue(null);
                                }
                                break;
                        }
                    }
                };
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                break;
        }
        return invoke();
    }
}
