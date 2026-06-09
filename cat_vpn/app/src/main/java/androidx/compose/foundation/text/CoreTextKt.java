package androidx.compose.foundation.text;

import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$4;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function3;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CoreTextKt {
    public static final Pair EmptyInlineContent;

    static {
        EmptyList emptyList = EmptyList.INSTANCE;
        EmptyInlineContent = new Pair(emptyList, emptyList);
    }

    public static final void InlineChildren(AnnotatedString annotatedString, List list, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-110905764);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            AnnotatedString.Range range = (AnnotatedString.Range) list.get(i2);
            Function3 function3 = (Function3) range.item;
            CoreTextKt$InlineChildren$1$2 coreTextKt$InlineChildren$1$2 = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextKt$InlineChildren$1$2
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list2, long j) {
                    ArrayList arrayList = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        arrayList.add(((Measurable) list2.get(i3)).mo333measureBRTryo0(j));
                    }
                    return measureScope.layout(Constraints.m451getMaxWidthimpl(j), Constraints.m450getMaxHeightimpl(j), EmptyMap.INSTANCE, new RootMeasurePolicy$measure$4(3, arrayList));
                }
            };
            composerImpl.startReplaceableGroup(-1323940314);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
            if (!(composerImpl.applier instanceof Applier)) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl.useNode();
            }
            _UtilKt.m659setimpl(composerImpl, coreTextKt$InlineChildren$1$2, ComposeUiNode.Companion.SetMeasurePolicy);
            _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _UtilKt.m659setimpl(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
            composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composerImpl), (Object) composerImpl, (Object) 0);
            composerImpl.startReplaceableGroup(2058660585);
            function3.invoke(annotatedString.subSequence(range.start, range.end).text, composerImpl, 0);
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new BasicTextKt$BasicText$4(annotatedString, list, i, 1);
    }

    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA, reason: not valid java name */
    public static final TextDelegate m82updateTextDelegaterm0N8CA(TextDelegate textDelegate, AnnotatedString annotatedString, TextStyle textStyle, Density density, FontFamily.Resolver resolver, boolean z, int i, int i2, int i3, List list) {
        if (!UnsignedKt.areEqual(textDelegate.text, annotatedString) || !UnsignedKt.areEqual(textDelegate.style, textStyle) || textDelegate.softWrap != z) {
            return new TextDelegate(annotatedString, textStyle, i2, i3, z, i, density, resolver, list);
        }
        if (!(textDelegate.overflow == i)) {
            return new TextDelegate(annotatedString, textStyle, i2, i3, z, i, density, resolver, list);
        }
        if (textDelegate.maxLines != i2) {
            return new TextDelegate(annotatedString, textStyle, i2, i3, z, i, density, resolver, list);
        }
        if (textDelegate.minLines == i3 && UnsignedKt.areEqual(textDelegate.density, density)) {
            if (UnsignedKt.areEqual(textDelegate.placeholders, list) && textDelegate.fontFamilyResolver == resolver) {
                return textDelegate;
            }
            return new TextDelegate(annotatedString, textStyle, i2, i3, z, i, density, resolver, list);
        }
        return new TextDelegate(annotatedString, textStyle, i2, i3, z, i, density, resolver, list);
    }
}
