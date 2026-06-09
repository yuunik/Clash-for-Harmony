package androidx.compose.ui;

import android.graphics.Matrix;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.DeviceRenderNode;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SaversKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class CombinedModifier implements Modifier {
    public final Modifier inner;
    public final Modifier outer;

    public CombinedModifier(Modifier modifier, Modifier modifier2) {
        this.outer = modifier;
        this.inner = modifier2;
    }

    @Override // androidx.compose.ui.Modifier
    public final boolean all(Function1 function1) {
        return this.outer.all(function1) && this.inner.all(function1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CombinedModifier) {
            CombinedModifier combinedModifier = (CombinedModifier) obj;
            if (UnsignedKt.areEqual(this.outer, combinedModifier.outer) && UnsignedKt.areEqual(this.inner, combinedModifier.inner)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.Modifier
    public final Object foldIn(Object obj, Function2 function2) {
        return this.inner.foldIn(this.outer.foldIn(obj, function2), function2);
    }

    public final int hashCode() {
        return (this.inner.hashCode() * 31) + this.outer.hashCode();
    }

    public final String toString() {
        return "[" + ((String) foldIn("", AnonymousClass1.INSTANCE)) + ']';
    }

    /* JADX INFO: renamed from: androidx.compose.ui.CombinedModifier$toString$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
        public static final AnonymousClass1 INSTANCE$2 = new AnonymousClass1(2);
        public static final AnonymousClass1 INSTANCE$3 = new AnonymousClass1(3);
        public static final AnonymousClass1 INSTANCE$4 = new AnonymousClass1(4);
        public static final AnonymousClass1 INSTANCE$5 = new AnonymousClass1(5);
        public static final AnonymousClass1 INSTANCE$6 = new AnonymousClass1(6);
        public static final AnonymousClass1 INSTANCE$7 = new AnonymousClass1(7);
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);
        public static final AnonymousClass1 INSTANCE$8 = new AnonymousClass1(8);
        public static final AnonymousClass1 INSTANCE$9 = new AnonymousClass1(9);
        public static final AnonymousClass1 INSTANCE$10 = new AnonymousClass1(10);
        public static final AnonymousClass1 INSTANCE$11 = new AnonymousClass1(11);
        public static final AnonymousClass1 INSTANCE$12 = new AnonymousClass1(12);
        public static final AnonymousClass1 INSTANCE$13 = new AnonymousClass1(13);
        public static final AnonymousClass1 INSTANCE$14 = new AnonymousClass1(14);
        public static final AnonymousClass1 INSTANCE$15 = new AnonymousClass1(15);
        public static final AnonymousClass1 INSTANCE$16 = new AnonymousClass1(16);
        public static final AnonymousClass1 INSTANCE$17 = new AnonymousClass1(17);
        public static final AnonymousClass1 INSTANCE$18 = new AnonymousClass1(18);
        public static final AnonymousClass1 INSTANCE$20 = new AnonymousClass1(20);
        public static final AnonymousClass1 INSTANCE$21 = new AnonymousClass1(21);
        public static final AnonymousClass1 INSTANCE$22 = new AnonymousClass1(22);
        public static final AnonymousClass1 INSTANCE$23 = new AnonymousClass1(23);
        public static final AnonymousClass1 INSTANCE$24 = new AnonymousClass1(24);
        public static final AnonymousClass1 INSTANCE$25 = new AnonymousClass1(25);
        public static final AnonymousClass1 INSTANCE$26 = new AnonymousClass1(26);
        public static final AnonymousClass1 INSTANCE$27 = new AnonymousClass1(27);
        public static final AnonymousClass1 INSTANCE$28 = new AnonymousClass1(28);
        public static final AnonymousClass1 INSTANCE$29 = new AnonymousClass1(29);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i) {
            super(2);
            this.$r8$classId = i;
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i) {
            switch (this.$r8$classId) {
                case 1:
                    return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
                case 2:
                    return Integer.valueOf(intrinsicMeasurable.minIntrinsicHeight(i));
                default:
                    return Integer.valueOf(intrinsicMeasurable.minIntrinsicWidth(i));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            String str;
            Function function;
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            switch (i) {
                case 0:
                    String str2 = (String) obj;
                    Modifier.Element element = (Modifier.Element) obj2;
                    if (str2.length() == 0) {
                        return element.toString();
                    }
                    return str2 + ", " + element;
                case 1:
                    return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
                case 2:
                    return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
                case 3:
                    return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
                case 4:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 5:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 6:
                    SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) obj2;
                    SaverKt$Saver$1 saverKt$Saver$1 = SaveableStateHolderImpl.Saver;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(saveableStateHolderImpl.savedStates);
                    for (SaveableStateHolderImpl.RegistryHolder registryHolder : saveableStateHolderImpl.registryHolders.values()) {
                        if (registryHolder.shouldSave) {
                            Map mapPerformSave = registryHolder.registry.performSave();
                            boolean zIsEmpty = mapPerformSave.isEmpty();
                            Object obj3 = registryHolder.key;
                            if (zIsEmpty) {
                                linkedHashMap.remove(obj3);
                            } else {
                                linkedHashMap.put(obj3, mapPerformSave);
                            }
                        }
                    }
                    if (linkedHashMap.isEmpty()) {
                        return null;
                    }
                    return linkedHashMap;
                case 7:
                    return obj2;
                case 8:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 9:
                    Density density = (Density) obj2;
                    LayoutNode layoutNode = (LayoutNode) ((ComposeUiNode) obj);
                    if (!UnsignedKt.areEqual(layoutNode.density, density)) {
                        layoutNode.density = density;
                        layoutNode.invalidateMeasurements$ui_release();
                        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                        if (parent$ui_release != null) {
                            parent$ui_release.invalidateLayer$ui_release();
                        }
                        layoutNode.invalidateLayers$ui_release();
                    }
                    return unit;
                case 10:
                    LayoutDirection layoutDirection = (LayoutDirection) obj2;
                    LayoutNode layoutNode2 = (LayoutNode) ((ComposeUiNode) obj);
                    if (layoutNode2.layoutDirection != layoutDirection) {
                        layoutNode2.layoutDirection = layoutDirection;
                        layoutNode2.invalidateMeasurements$ui_release();
                        LayoutNode parent$ui_release2 = layoutNode2.getParent$ui_release();
                        if (parent$ui_release2 != null) {
                            parent$ui_release2.invalidateLayer$ui_release();
                        }
                        layoutNode2.invalidateLayers$ui_release();
                    }
                    return unit;
                case 11:
                    ((LayoutNode) ((ComposeUiNode) obj)).setMeasurePolicy((MeasurePolicy) obj2);
                    return unit;
                case 12:
                    ((LayoutNode) ((ComposeUiNode) obj)).setModifier((Modifier) obj2);
                    return unit;
                case 13:
                    ((LayoutNode) ((ComposeUiNode) obj)).viewConfiguration = (ViewConfiguration) obj2;
                    return unit;
                case 14:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 15:
                    ((DeviceRenderNode) obj).getMatrix((Matrix) obj2);
                    return unit;
                case 16:
                    ((Matrix) obj2).set(((View) obj).getMatrix());
                    return unit;
                case 17:
                    return invoke((List) obj, (List) obj2);
                case 18:
                    Unit unit2 = (Unit) obj;
                    invoke(unit2);
                    return unit2;
                case 19:
                    Unit unit3 = (Unit) obj;
                    invoke(unit3);
                    return unit3;
                case 20:
                    Unit unit4 = (Unit) obj;
                    invoke(unit4);
                    return unit4;
                case 21:
                    String str3 = (String) obj;
                    switch (i) {
                        case 21:
                            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
                        default:
                            return str3;
                    }
                case 22:
                    Role role = (Role) obj;
                    int i2 = ((Role) obj2).value;
                    return role;
                case 23:
                    String str4 = (String) obj;
                    switch (i) {
                        case 21:
                            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
                        default:
                            return str4;
                    }
                case 24:
                    return invoke((List) obj, (List) obj2);
                case 25:
                    Boolean bool = (Boolean) obj;
                    ((Boolean) obj2).booleanValue();
                    return bool;
                case 26:
                    AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                    AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj2;
                    if (accessibilityAction == null || (str = accessibilityAction.label) == null) {
                        str = accessibilityAction2.label;
                    }
                    if (accessibilityAction == null || (function = accessibilityAction.action) == null) {
                        function = accessibilityAction2.action;
                    }
                    return new AccessibilityAction(str, function);
                case 27:
                    return obj == null ? obj2 : obj;
                case 28:
                    RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                    AnnotatedString annotatedString = (AnnotatedString) obj2;
                    Object[] objArr = new Object[4];
                    SaverKt$Saver$1 saverKt$Saver$12 = SaversKt.AnnotatedStringSaver;
                    objArr[0] = annotatedString.text;
                    List list = EmptyList.INSTANCE;
                    List list2 = annotatedString.spanStylesOrNull;
                    if (list2 == null) {
                        list2 = list;
                    }
                    SaverKt$Saver$1 saverKt$Saver$13 = SaversKt.AnnotationRangeListSaver;
                    objArr[1] = SaversKt.save(list2, saverKt$Saver$13, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1);
                    List list3 = annotatedString.paragraphStylesOrNull;
                    if (list3 != null) {
                        list = list3;
                    }
                    objArr[2] = SaversKt.save(list, saverKt$Saver$13, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1);
                    objArr[3] = SaversKt.save(annotatedString.annotations, saverKt$Saver$13, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1);
                    return Sui.arrayListOf(objArr);
                default:
                    RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$12 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                    List list4 = (List) obj2;
                    ArrayList arrayList = new ArrayList(list4.size());
                    int size = list4.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        arrayList.add(SaversKt.save((AnnotatedString.Range) list4.get(i3), SaversKt.AnnotationRangeSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$12));
                    }
                    return arrayList;
            }
        }

        public final List invoke(List list, List list2) {
            switch (this.$r8$classId) {
                case 17:
                    if (list == null) {
                        return list2;
                    }
                    ArrayList arrayList = new ArrayList(list);
                    arrayList.addAll(list2);
                    return arrayList;
                default:
                    if (list == null) {
                        return list2;
                    }
                    ArrayList arrayList2 = new ArrayList(list);
                    arrayList2.addAll(list2);
                    return arrayList2;
            }
        }

        public final void invoke(Composer composer, int i) {
            switch (this.$r8$classId) {
                case 4:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                            break;
                        }
                    }
                    break;
                case 5:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                            break;
                        }
                    }
                    break;
                case 6:
                case 7:
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                            break;
                        }
                    }
                    break;
                case 8:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl4 = (ComposerImpl) composer;
                        if (composerImpl4.getSkipping()) {
                            composerImpl4.skipToGroupEnd();
                            break;
                        }
                    }
                    break;
            }
        }

        public final void invoke(Unit unit) {
            switch (this.$r8$classId) {
                case 18:
                    return;
                case 19:
                    throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
                default:
                    throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            }
        }
    }
}
