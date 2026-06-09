package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface LazyLayoutItemProvider {
    void Item(int i, Composer composer, int i2);

    Object getContentType(int i);

    int getItemCount();

    Object getKey(int i);

    Map getKeyToIndexMap();
}
