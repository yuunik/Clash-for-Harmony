package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.IntRange;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLazyLayoutItemsProvider implements LazyLayoutItemProvider {
    public final IntervalList intervals;
    public final Function4 itemContentProvider;
    public final Map keyToIndexMap;

    public DefaultLazyLayoutItemsProvider(MutableIntervalList mutableIntervalList, ComposableLambdaImpl composableLambdaImpl, IntRange intRange) {
        Map map;
        this.itemContentProvider = composableLambdaImpl;
        this.intervals = mutableIntervalList;
        final int i = intRange.first;
        if (!(i >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        final int iMin = Math.min(intRange.last, mutableIntervalList.size - 1);
        if (iMin < i) {
            map = EmptyMap.INSTANCE;
        } else {
            final HashMap map2 = new HashMap();
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.DefaultLazyLayoutItemsProvider$generateKeyToIndexMap$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    IntervalList.Interval interval = (IntervalList.Interval) obj;
                    LazyLayoutIntervalContent lazyLayoutIntervalContent = (LazyLayoutIntervalContent) interval.value;
                    if (lazyLayoutIntervalContent.getKey() != null) {
                        Function1 key = lazyLayoutIntervalContent.getKey();
                        if (key == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        int i2 = i;
                        int i3 = interval.startIndex;
                        int iMax = Math.max(i2, i3);
                        int iMin2 = Math.min(iMin, (interval.size + i3) - 1);
                        if (iMax <= iMin2) {
                            while (true) {
                                ((HashMap) map2).put(key.invoke(Integer.valueOf(iMax - i3)), Integer.valueOf(iMax));
                                if (iMax == iMin2) {
                                    break;
                                }
                                iMax++;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            mutableIntervalList.checkIndexBounds(i);
            mutableIntervalList.checkIndexBounds(iMin);
            if (!(iMin >= i)) {
                throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ')').toString());
            }
            MutableVector mutableVector = mutableIntervalList.intervals;
            int iAccess$binarySearch = _UtilKt.access$binarySearch(i, mutableVector);
            int i2 = ((IntervalList.Interval) mutableVector.content[iAccess$binarySearch]).startIndex;
            while (i2 <= iMin) {
                IntervalList.Interval interval = (IntervalList.Interval) mutableVector.content[iAccess$binarySearch];
                function1.invoke(interval);
                i2 += interval.size;
                iAccess$binarySearch++;
            }
            map = map2;
        }
        this.keyToIndexMap = map;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final void Item(int i, Composer composer, int i2) {
        int i3;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1877726744);
        if ((i2 & 14) == 0) {
            i3 = (composerImpl.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= composerImpl.changed(this) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            this.itemContentProvider.invoke(((MutableIntervalList) this.intervals).get(i), Integer.valueOf(i), composerImpl, Integer.valueOf((i3 << 3) & 112));
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new LazyListItemProviderImpl.C00301(this, i, i2, 3);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object getContentType(int i) {
        IntervalList.Interval interval = ((MutableIntervalList) this.intervals).get(i);
        return ((LazyLayoutIntervalContent) interval.value).getType().invoke(Integer.valueOf(i - interval.startIndex));
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int getItemCount() {
        return ((MutableIntervalList) this.intervals).size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object getKey(int i) {
        Object objInvoke;
        IntervalList.Interval interval = ((MutableIntervalList) this.intervals).get(i);
        int i2 = i - interval.startIndex;
        Function1 key = ((LazyLayoutIntervalContent) interval.value).getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(i2))) == null) ? new DefaultLazyKey(i) : objInvoke;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Map getKeyToIndexMap() {
        return this.keyToIndexMap;
    }
}
