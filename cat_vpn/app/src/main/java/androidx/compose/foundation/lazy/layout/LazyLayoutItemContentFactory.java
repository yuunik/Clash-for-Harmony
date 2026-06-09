package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import java.util.LinkedHashMap;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemContentFactory {
    public final Function0 itemProvider;
    public final LinkedHashMap lambdasCache = new LinkedHashMap();
    public final SaveableStateHolder saveableStateHolder;

    public final class CachedItemContent {
        public Function2 _content;
        public final Object key;
        public final ParcelableSnapshotMutableState lastKnownIndex$delegate;
        public final Object type;

        public CachedItemContent(int i, Object obj, Object obj2) {
            this.key = obj;
            this.type = obj2;
            this.lastKnownIndex$delegate = _UtilKt.mutableStateOf$default(Integer.valueOf(i));
        }

        public final Function2 getContent() {
            Function2 function2 = this._content;
            if (function2 != null) {
                return function2;
            }
            ComposableLambdaImpl composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(new VectorPainter$composeVector$1(LazyLayoutItemContentFactory.this, 3, this), true, 1403994769);
            this._content = composableLambdaImplComposableLambdaInstance;
            return composableLambdaImplComposableLambdaInstance;
        }
    }

    public LazyLayoutItemContentFactory(SaveableStateHolder saveableStateHolder, MagnifierKt$magnifier$4$4$1.AnonymousClass1 anonymousClass1) {
        this.saveableStateHolder = saveableStateHolder;
        this.itemProvider = anonymousClass1;
    }

    public final Function2 getContent(int i, Object obj) {
        LinkedHashMap linkedHashMap = this.lambdasCache;
        CachedItemContent cachedItemContent = (CachedItemContent) linkedHashMap.get(obj);
        Object contentType = ((LazyLayoutItemProvider) this.itemProvider.invoke()).getContentType(i);
        if (cachedItemContent == null || ((Number) cachedItemContent.lastKnownIndex$delegate.getValue()).intValue() != i || !UnsignedKt.areEqual(cachedItemContent.type, contentType)) {
            cachedItemContent = new CachedItemContent(i, obj, contentType);
            linkedHashMap.put(obj, cachedItemContent);
        }
        return cachedItemContent.getContent();
    }

    public final Object getContentType(Object obj) {
        CachedItemContent cachedItemContent = (CachedItemContent) this.lambdasCache.get(obj);
        if (cachedItemContent != null) {
            return cachedItemContent.type;
        }
        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) this.itemProvider.invoke();
        Integer num = (Integer) lazyLayoutItemProvider.getKeyToIndexMap().get(obj);
        if (num != null) {
            return lazyLayoutItemProvider.getContentType(num.intValue());
        }
        return null;
    }
}
