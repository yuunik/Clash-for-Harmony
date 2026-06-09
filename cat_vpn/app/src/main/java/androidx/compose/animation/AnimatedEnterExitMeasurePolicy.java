package androidx.compose.animation;

import androidx.compose.foundation.text.TextController;
import androidx.compose.foundation.text.TextState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$4;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.github.kr328.clash.core.RunKt$runCore$2$1$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt___MapsJvmKt;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import okio.Okio;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class AnimatedEnterExitMeasurePolicy implements MeasurePolicy {
    public final /* synthetic */ int $r8$classId = 0;
    public final Object scope;

    public AnimatedEnterExitMeasurePolicy(AnimatedVisibilityScopeImpl animatedVisibilityScopeImpl) {
        this.scope = animatedVisibilityScopeImpl;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) SequencesKt.maxOrNull(new GeneratorSequence(CollectionsKt___CollectionsKt.asSequence(list), new RunKt$runCore$2$1$1.AnonymousClass2(i, 1)));
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            default:
                return IntSize.m468getHeightimpl(((TextController) this.scope).state.textDelegate.m84layoutNN6EwU(Utf8.Constraints(0, i, 0, Integer.MAX_VALUE), nodeCoordinator.layoutNode.layoutDirection, null).size);
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) SequencesKt.maxOrNull(new GeneratorSequence(CollectionsKt___CollectionsKt.asSequence(list), new RunKt$runCore$2$1$1.AnonymousClass2(i, 2)));
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            default:
                TextController textController = (TextController) this.scope;
                textController.state.textDelegate.layoutIntrinsics(nodeCoordinator.layoutNode.layoutDirection);
                MultiParagraphIntrinsics multiParagraphIntrinsics = textController.state.textDelegate.paragraphIntrinsics;
                if (multiParagraphIntrinsics != null) {
                    return Okio.ceilToIntPx(multiParagraphIntrinsics.getMaxIntrinsicWidth());
                }
                throw new IllegalStateException("layoutIntrinsics must be called first");
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
        ArrayList arrayList;
        Pair pair;
        Object obj;
        Object obj2;
        int i = this.$r8$classId;
        Object obj3 = this.scope;
        int i2 = 1;
        switch (i) {
            case 0:
                ArrayList arrayList2 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Measurable) it.next()).mo333measureBRTryo0(j));
                }
                if (arrayList2.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList2.get(0);
                    int i3 = ((Placeable) obj).width;
                    int lastIndex = Sui.getLastIndex(arrayList2);
                    if (1 <= lastIndex) {
                        int i4 = 1;
                        while (true) {
                            Object obj4 = arrayList2.get(i4);
                            int i5 = ((Placeable) obj4).width;
                            if (i3 < i5) {
                                obj = obj4;
                                i3 = i5;
                            }
                            if (i4 != lastIndex) {
                                i4++;
                            }
                        }
                    }
                }
                Placeable placeable = (Placeable) obj;
                int i6 = placeable != null ? placeable.width : 0;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    int i7 = ((Placeable) obj5).height;
                    int lastIndex2 = Sui.getLastIndex(arrayList2);
                    if (1 <= lastIndex2) {
                        int i8 = 1;
                        while (true) {
                            Object obj6 = arrayList2.get(i8);
                            int i9 = ((Placeable) obj6).height;
                            if (i7 < i9) {
                                obj5 = obj6;
                                i7 = i9;
                            }
                            if (i8 != lastIndex2) {
                                i8++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                Placeable placeable2 = (Placeable) obj2;
                int i10 = placeable2 != null ? placeable2.height : 0;
                ((AnimatedVisibilityScopeImpl) obj3).targetSize.setValue(new IntSize(UnsignedKt.IntSize(i6, i10)));
                return measureScope.layout(i6, i10, EmptyMap.INSTANCE, new RootMeasurePolicy$measure$4(i2, arrayList2));
            default:
                TextController textController = (TextController) obj3;
                textController.state.layoutInvalidation$delegate.getValue();
                TextState textState = textController.state;
                TextLayoutResult textLayoutResult = textState.layoutResult;
                TextLayoutResult textLayoutResultM84layoutNN6EwU = textState.textDelegate.m84layoutNN6EwU(j, measureScope.getLayoutDirection(), textLayoutResult);
                if (!UnsignedKt.areEqual(textLayoutResult, textLayoutResultM84layoutNN6EwU)) {
                    textState.onTextLayout.invoke(textLayoutResultM84layoutNN6EwU);
                    if (textLayoutResult != null) {
                        UnsignedKt.areEqual(textLayoutResult.layoutInput.text, textLayoutResultM84layoutNN6EwU.layoutInput.text);
                    }
                }
                textState.drawScopeInvalidation$delegate.setValue(Unit.INSTANCE);
                textState.layoutResult = textLayoutResultM84layoutNN6EwU;
                int size = list.size();
                ArrayList arrayList3 = textLayoutResultM84layoutNN6EwU.placeholderRects;
                if (!(size >= arrayList3.size())) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                int i11 = 0;
                while (i11 < size2) {
                    Rect rect = (Rect) arrayList3.get(i11);
                    if (rect != null) {
                        Measurable measurable = (Measurable) list.get(i11);
                        float f = rect.right;
                        float f2 = rect.left;
                        arrayList = arrayList3;
                        float f3 = rect.bottom;
                        pair = new Pair(measurable.mo333measureBRTryo0(Utf8.Constraints$default((int) Math.floor(f - f2), (int) Math.floor(f3 - r11), 5)), new IntOffset(ResultKt.IntOffset(ResultKt.roundToInt(f2), ResultKt.roundToInt(rect.top))));
                    } else {
                        arrayList = arrayList3;
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList4.add(pair);
                    }
                    i11++;
                    arrayList3 = arrayList;
                }
                long j2 = textLayoutResultM84layoutNN6EwU.size;
                return measureScope.layout((int) (j2 >> 32), IntSize.m468getHeightimpl(j2), MapsKt___MapsJvmKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(ResultKt.roundToInt(textLayoutResultM84layoutNN6EwU.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(ResultKt.roundToInt(textLayoutResultM84layoutNN6EwU.lastBaseline)))), new RootMeasurePolicy$measure$4(4, arrayList4));
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) SequencesKt.maxOrNull(new GeneratorSequence(CollectionsKt___CollectionsKt.asSequence(list), new RunKt$runCore$2$1$1.AnonymousClass2(i, 3)));
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            default:
                return IntSize.m468getHeightimpl(((TextController) this.scope).state.textDelegate.m84layoutNN6EwU(Utf8.Constraints(0, i, 0, Integer.MAX_VALUE), nodeCoordinator.layoutNode.layoutDirection, null).size);
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) SequencesKt.maxOrNull(new GeneratorSequence(CollectionsKt___CollectionsKt.asSequence(list), new RunKt$runCore$2$1$1.AnonymousClass2(i, 4)));
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            default:
                TextController textController = (TextController) this.scope;
                textController.state.textDelegate.layoutIntrinsics(nodeCoordinator.layoutNode.layoutDirection);
                MultiParagraphIntrinsics multiParagraphIntrinsics = textController.state.textDelegate.paragraphIntrinsics;
                if (multiParagraphIntrinsics != null) {
                    return Okio.ceilToIntPx(multiParagraphIntrinsics.getMinIntrinsicWidth());
                }
                throw new IllegalStateException("layoutIntrinsics must be called first");
        }
    }

    public AnimatedEnterExitMeasurePolicy(TextController textController) {
        this.scope = textController;
    }
}
