package androidx.compose.foundation.text;

import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class KeyboardActions {
    public static final KeyboardActions Default = new KeyboardActions();
    public final Function1 onDone = null;
    public final Function1 onGo = null;
    public final Function1 onNext = null;
    public final Function1 onPrevious = null;
    public final Function1 onSearch = null;
    public final Function1 onSend = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyboardActions)) {
            return false;
        }
        KeyboardActions keyboardActions = (KeyboardActions) obj;
        return UnsignedKt.areEqual(this.onDone, keyboardActions.onDone) && UnsignedKt.areEqual(this.onGo, keyboardActions.onGo) && UnsignedKt.areEqual(this.onNext, keyboardActions.onNext) && UnsignedKt.areEqual(this.onPrevious, keyboardActions.onPrevious) && UnsignedKt.areEqual(this.onSearch, keyboardActions.onSearch) && UnsignedKt.areEqual(this.onSend, keyboardActions.onSend);
    }

    public final int hashCode() {
        Function1 function1 = this.onDone;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function12 = this.onGo;
        int iHashCode2 = (iHashCode + (function12 != null ? function12.hashCode() : 0)) * 31;
        Function1 function13 = this.onNext;
        int iHashCode3 = (iHashCode2 + (function13 != null ? function13.hashCode() : 0)) * 31;
        Function1 function14 = this.onPrevious;
        int iHashCode4 = (iHashCode3 + (function14 != null ? function14.hashCode() : 0)) * 31;
        Function1 function15 = this.onSearch;
        int iHashCode5 = (iHashCode4 + (function15 != null ? function15.hashCode() : 0)) * 31;
        Function1 function16 = this.onSend;
        return iHashCode5 + (function16 != null ? function16.hashCode() : 0);
    }
}
