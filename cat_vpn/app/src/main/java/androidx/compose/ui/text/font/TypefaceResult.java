package androidx.compose.ui.text.font;

import androidx.compose.runtime.State;

/* JADX INFO: loaded from: classes.dex */
public interface TypefaceResult extends State {

    public final class Immutable implements TypefaceResult {
        public final boolean cacheable;
        public final Object value;

        public Immutable(Object obj, boolean z) {
            this.value = obj;
            this.cacheable = z;
        }

        @Override // androidx.compose.runtime.State
        public final Object getValue() {
            return this.value;
        }
    }
}
