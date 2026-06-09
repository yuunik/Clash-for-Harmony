package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScopeImpl;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$4;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$1;
import com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class VerticalScrollLayoutModifier$measure$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $height;
    public final /* synthetic */ Object $placeable;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $this_measure;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalScrollLayoutModifier$measure$1(SnapshotStateList snapshotStateList, Function3 function3, int i, Function3 function32) {
        super(1);
        this.$r8$classId = 2;
        this.$this_measure = snapshotStateList;
        this.this$0 = function3;
        this.$height = i;
        this.$placeable = function32;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$invoke$$inlined$itemsIndexed$default$3, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 1:
                invoke((Placeable.PlacementScope) obj);
                break;
            default:
                LazyListScopeImpl lazyListScopeImpl = (LazyListScopeImpl) obj;
                final SnapshotStateList snapshotStateList = (SnapshotStateList) this.$this_measure;
                UniqueListKt$UniqueList$3$3$1$1$1 uniqueListKt$UniqueList$3$3$1$1$1 = new Function2() { // from class: com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj2).intValue();
                        return obj3;
                    }
                };
                final Function3 function3 = (Function3) this.this$0;
                int size = snapshotStateList.size();
                MainActivity.AnonymousClass2.AnonymousClass1 anonymousClass1 = new MainActivity.AnonymousClass2.AnonymousClass1(uniqueListKt$UniqueList$3$3$1$1$1, 14, snapshotStateList);
                RootMeasurePolicy$measure$4 rootMeasurePolicy$measure$4 = new RootMeasurePolicy$measure$4(11, snapshotStateList);
                final int i = this.$height;
                ComposableLambdaImpl composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(new Function4() { // from class: com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$invoke$$inlined$itemsIndexed$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
                    /* JADX WARN: Type inference failed for: r11v0, types: [com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$2$1, kotlin.jvm.internal.Lambda] */
                    @Override // kotlin.jvm.functions.Function4
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20, java.lang.Object r21, java.lang.Object r22) {
                        /*
                            r18 = this;
                            r0 = r18
                            r1 = r19
                            androidx.compose.foundation.lazy.LazyItemScopeImpl r1 = (androidx.compose.foundation.lazy.LazyItemScopeImpl) r1
                            r2 = r20
                            java.lang.Number r2 = (java.lang.Number) r2
                            int r5 = r2.intValue()
                            r15 = r21
                            androidx.compose.runtime.Composer r15 = (androidx.compose.runtime.Composer) r15
                            r2 = r22
                            java.lang.Number r2 = (java.lang.Number) r2
                            int r2 = r2.intValue()
                            r3 = r2 & 14
                            r4 = 4
                            r6 = 2
                            if (r3 != 0) goto L2e
                            r3 = r15
                            androidx.compose.runtime.ComposerImpl r3 = (androidx.compose.runtime.ComposerImpl) r3
                            boolean r3 = r3.changed(r1)
                            if (r3 == 0) goto L2b
                            r3 = r4
                            goto L2c
                        L2b:
                            r3 = r6
                        L2c:
                            r3 = r3 | r2
                            goto L2f
                        L2e:
                            r3 = r2
                        L2f:
                            r2 = r2 & 112(0x70, float:1.57E-43)
                            if (r2 != 0) goto L42
                            r2 = r15
                            androidx.compose.runtime.ComposerImpl r2 = (androidx.compose.runtime.ComposerImpl) r2
                            boolean r2 = r2.changed(r5)
                            if (r2 == 0) goto L3f
                            r2 = 32
                            goto L41
                        L3f:
                            r2 = 16
                        L41:
                            r3 = r3 | r2
                        L42:
                            r2 = r3 & 731(0x2db, float:1.024E-42)
                            r7 = 146(0x92, float:2.05E-43)
                            if (r2 != r7) goto L56
                            r2 = r15
                            androidx.compose.runtime.ComposerImpl r2 = (androidx.compose.runtime.ComposerImpl) r2
                            boolean r7 = r2.getSkipping()
                            if (r7 != 0) goto L52
                            goto L56
                        L52:
                            r2.skipToGroupEnd()
                            goto La2
                        L56:
                            java.util.List r2 = r1
                            java.lang.Object r8 = r2.get(r5)
                            r2 = r3 & 14
                            r3 = r3 & 112(0x70, float:1.57E-43)
                            r2 = r2 | r3
                            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.lazy.LazyItemScopeImpl.animateItemPlacement$default(r1)
                            androidx.compose.foundation.layout.FillModifier r3 = androidx.compose.foundation.layout.SizeKt.FillWholeMaxWidth
                            androidx.compose.ui.Modifier r1 = r1.then(r3)
                            float r3 = (float) r4
                            androidx.compose.ui.Modifier r1 = rikka.sui.Sui.m677padding3ABfNKs(r1, r3)
                            androidx.compose.runtime.StaticProvidableCompositionLocal r3 = androidx.compose.material3.ShapesKt.LocalShapes
                            r4 = r15
                            androidx.compose.runtime.ComposerImpl r4 = (androidx.compose.runtime.ComposerImpl) r4
                            java.lang.Object r3 = r4.consume(r3)
                            androidx.compose.material3.Shapes r3 = (androidx.compose.material3.Shapes) r3
                            androidx.compose.foundation.shape.CornerBasedShape r10 = r3.small
                            float r12 = (float) r6
                            r13 = 0
                            com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$2$1 r11 = new com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$2$1
                            androidx.compose.runtime.snapshots.SnapshotStateList r4 = r2
                            kotlin.jvm.functions.Function3 r7 = r3
                            int r9 = r4
                            r3 = r11
                            r6 = r2
                            r3.<init>()
                            r2 = -1375784901(0xffffffffadff303b, float:-2.9011562E-11)
                            androidx.compose.runtime.internal.ComposableLambdaImpl r14 = okio.Okio.composableLambda(r15, r2, r11)
                            r16 = 12607488(0xc06000, float:1.7666854E-38)
                            r17 = 108(0x6c, float:1.51E-43)
                            r8 = 0
                            r2 = 0
                            r6 = r1
                            r7 = r10
                            r10 = r2
                            androidx.compose.material3.SurfaceKt.m150SurfaceT9BRK9s(r6, r7, r8, r10, r12, r13, r14, r15, r16, r17)
                        La2:
                            kotlin.Unit r1 = kotlin.Unit.INSTANCE
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$invoke$$inlined$itemsIndexed$default$3.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                }, true, -1091073711);
                lazyListScopeImpl.getClass();
                lazyListScopeImpl._intervals.addInterval(size, new LazyListIntervalContent(anonymousClass1, rootMeasurePolicy$measure$4, composableLambdaImplComposableLambdaInstance));
                LazyListScopeImpl.item$default(lazyListScopeImpl, UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1.class, Okio.composableLambdaInstance(new ComposerImpl.AnonymousClass2(i, 3, snapshotStateList, (Function3) this.$placeable), true, 781137430), 2);
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VerticalScrollLayoutModifier$measure$1(MeasureScope measureScope, LayoutModifier layoutModifier, Placeable placeable, int i, int i2) {
        super(1);
        this.$r8$classId = i2;
        this.$this_measure = measureScope;
        this.this$0 = layoutModifier;
        this.$placeable = placeable;
        this.$height = i;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        int i = this.$r8$classId;
        int i2 = this.$height;
        Object obj = this.$placeable;
        Object obj2 = this.this$0;
        Object obj3 = this.$this_measure;
        switch (i) {
            case 0:
                MeasureScope measureScope = (MeasureScope) obj3;
                VerticalScrollLayoutModifier verticalScrollLayoutModifier = (VerticalScrollLayoutModifier) obj2;
                int i3 = verticalScrollLayoutModifier.cursorOffset;
                TransformedText transformedText = verticalScrollLayoutModifier.transformedText;
                TextLayoutResultProxy textLayoutResultProxy = (TextLayoutResultProxy) verticalScrollLayoutModifier.textLayoutResultProvider.invoke();
                Placeable placeable = (Placeable) obj;
                Rect rectAccess$getCursorRectInScroller = _UtilKt.access$getCursorRectInScroller(measureScope, i3, transformedText, textLayoutResultProxy != null ? textLayoutResultProxy.value : null, false, placeable.width);
                Orientation orientation = Orientation.Vertical;
                int i4 = placeable.height;
                TextFieldScrollerPosition textFieldScrollerPosition = verticalScrollLayoutModifier.scrollerPosition;
                textFieldScrollerPosition.update(orientation, rectAccess$getCursorRectInScroller, i2, i4);
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, ResultKt.roundToInt(-textFieldScrollerPosition.getOffset()));
                break;
            default:
                MeasureScope measureScope2 = (MeasureScope) obj3;
                HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) obj2;
                int i5 = horizontalScrollLayoutModifier.cursorOffset;
                TransformedText transformedText2 = horizontalScrollLayoutModifier.transformedText;
                TextLayoutResultProxy textLayoutResultProxy2 = (TextLayoutResultProxy) horizontalScrollLayoutModifier.textLayoutResultProvider.invoke();
                Placeable placeable2 = (Placeable) obj;
                Rect rectAccess$getCursorRectInScroller2 = _UtilKt.access$getCursorRectInScroller(measureScope2, i5, transformedText2, textLayoutResultProxy2 != null ? textLayoutResultProxy2.value : null, measureScope2.getLayoutDirection() == LayoutDirection.Rtl, placeable2.width);
                Orientation orientation2 = Orientation.Horizontal;
                int i6 = placeable2.width;
                TextFieldScrollerPosition textFieldScrollerPosition2 = horizontalScrollLayoutModifier.scrollerPosition;
                textFieldScrollerPosition2.update(orientation2, rectAccess$getCursorRectInScroller2, i2, i6);
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, ResultKt.roundToInt(-textFieldScrollerPosition2.getOffset()), 0);
                break;
        }
    }
}
