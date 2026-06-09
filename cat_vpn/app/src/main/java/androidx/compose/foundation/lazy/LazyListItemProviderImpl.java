package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.layout.DefaultDelegatingLazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.DefaultLazyLayoutItemsProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListItemProviderImpl implements LazyListItemProvider, LazyLayoutItemProvider {
    public final /* synthetic */ DefaultLazyLayoutItemsProvider $$delegate_0;
    public final LazyItemScopeImpl itemScope;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.foundation.lazy.LazyListItemProviderImpl$1, kotlin.jvm.internal.Lambda] */
    public LazyListItemProviderImpl(MutableIntervalList mutableIntervalList, IntRange intRange, final LazyItemScopeImpl lazyItemScopeImpl, final LazyListState lazyListState) {
        this.itemScope = lazyItemScopeImpl;
        this.$$delegate_0 = new DefaultLazyLayoutItemsProvider(mutableIntervalList, Okio.composableLambdaInstance(new Function4() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderImpl.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) {
                /*
                    r6 = this;
                    androidx.compose.foundation.lazy.layout.IntervalList$Interval r7 = (androidx.compose.foundation.lazy.layout.IntervalList.Interval) r7
                    java.lang.Number r8 = (java.lang.Number) r8
                    int r1 = r8.intValue()
                    r4 = r9
                    androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
                    java.lang.Number r10 = (java.lang.Number) r10
                    int r8 = r10.intValue()
                    r9 = r8 & 14
                    if (r9 != 0) goto L23
                    r9 = r4
                    androidx.compose.runtime.ComposerImpl r9 = (androidx.compose.runtime.ComposerImpl) r9
                    boolean r9 = r9.changed(r7)
                    if (r9 == 0) goto L20
                    r9 = 4
                    goto L21
                L20:
                    r9 = 2
                L21:
                    r9 = r9 | r8
                    goto L24
                L23:
                    r9 = r8
                L24:
                    r8 = r8 & 112(0x70, float:1.57E-43)
                    if (r8 != 0) goto L37
                    r8 = r4
                    androidx.compose.runtime.ComposerImpl r8 = (androidx.compose.runtime.ComposerImpl) r8
                    boolean r8 = r8.changed(r1)
                    if (r8 == 0) goto L34
                    r8 = 32
                    goto L36
                L34:
                    r8 = 16
                L36:
                    r9 = r9 | r8
                L37:
                    r8 = r9 & 731(0x2db, float:1.024E-42)
                    r10 = 146(0x92, float:2.05E-43)
                    if (r8 != r10) goto L4b
                    r8 = r4
                    androidx.compose.runtime.ComposerImpl r8 = (androidx.compose.runtime.ComposerImpl) r8
                    boolean r10 = r8.getSkipping()
                    if (r10 != 0) goto L47
                    goto L4b
                L47:
                    r8.skipToGroupEnd()
                    goto L7c
                L4b:
                    int r8 = r7.startIndex
                    int r8 = r1 - r8
                    java.lang.Object r10 = r7.value
                    androidx.compose.foundation.lazy.LazyListIntervalContent r10 = (androidx.compose.foundation.lazy.LazyListIntervalContent) r10
                    kotlin.jvm.functions.Function1 r10 = r10.key
                    if (r10 == 0) goto L60
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
                    java.lang.Object r10 = r10.invoke(r0)
                    goto L61
                L60:
                    r10 = 0
                L61:
                    r0 = r10
                    androidx.compose.foundation.lazy.LazyListState r10 = r1
                    androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r2 = r10.pinnedItems
                    androidx.compose.foundation.CanvasKt$Canvas$1 r10 = new androidx.compose.foundation.CanvasKt$Canvas$1
                    androidx.compose.foundation.lazy.LazyItemScopeImpl r3 = r2
                    r5 = 3
                    r10.<init>(r7, r3, r8, r5)
                    r7 = 1210565839(0x4827c4cf, float:171795.23)
                    androidx.compose.runtime.internal.ComposableLambdaImpl r3 = okio.Okio.composableLambda(r4, r7, r10)
                    r7 = r9 & 112(0x70, float:1.57E-43)
                    r5 = r7 | 3592(0xe08, float:5.033E-42)
                    okio._UtilKt.LazyLayoutPinnableItem(r0, r1, r2, r3, r4, r5)
                L7c:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListItemProviderImpl.AnonymousClass1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }, true, 2070454083), intRange);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final void Item(int i, Composer composer, int i2) {
        int i3;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1645068522);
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
            this.$$delegate_0.Item(i, composerImpl, i3 & 14);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new C00301(this, i, i2, 0);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object getContentType(int i) {
        return this.$$delegate_0.getContentType(i);
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    public final List getHeaderIndexes() {
        return EmptyList.INSTANCE;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int getItemCount() {
        return this.$$delegate_0.getItemCount();
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    public final LazyItemScopeImpl getItemScope() {
        return this.itemScope;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object getKey(int i) {
        return this.$$delegate_0.getKey(i);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Map getKeyToIndexMap() {
        return this.$$delegate_0.keyToIndexMap;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$1, reason: invalid class name and case insensitive filesystem */
    public final class C00301 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ int $index;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $tmp0_rcvr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C00301(Object obj, int i, int i2, int i3) {
            super(2);
            this.$r8$classId = i3;
            this.$tmp0_rcvr = obj;
            this.$index = i;
            this.$$changed = i2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 1:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 2:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 3:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            int i3 = this.$index;
            int i4 = this.$$changed;
            Object obj = this.$tmp0_rcvr;
            switch (i2) {
                case 0:
                    ((LazyListItemProviderImpl) obj).Item(i3, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                case 1:
                    ((LazyGridItemProviderImpl) obj).Item(i3, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                case 2:
                    ((DefaultDelegatingLazyLayoutItemProvider) obj).Item(i3, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                case 3:
                    ((DefaultLazyLayoutItemsProvider) obj).Item(i3, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
                default:
                    Okio.access$ProxyStickerHeader((UIViewModel) obj, i3, composer, _UtilKt.updateChangedFlags(i4 | 1));
                    break;
            }
        }
    }
}
