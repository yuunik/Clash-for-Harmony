package androidx.compose.ui.semantics;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.app.api.client.Client;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class SemanticsNode {
    public SemanticsNode fakeNodeParent;
    public final int id;
    public boolean isFake;
    public final LayoutNode layoutNode;
    public final boolean mergingEnabled;
    public final SemanticsModifierNode outerSemanticsNode;
    public final SemanticsConfiguration unmergedConfig;

    public /* synthetic */ SemanticsNode(SemanticsModifierNode semanticsModifierNode, boolean z) {
        this(semanticsModifierNode, z, Sui.requireLayoutNode(semanticsModifierNode));
    }

    /* JADX INFO: renamed from: fakeSemanticsNode-ypyhhiA, reason: not valid java name */
    public final SemanticsNode m415fakeSemanticsNodeypyhhiA(Role role, Function1 function1) {
        SemanticsNode semanticsNode = new SemanticsNode(new SemanticsNode$fakeSemanticsNode$fakeNode$1(function1), false, new LayoutNode(this.id + (role != null ? 1000000000 : 2000000000), true));
        semanticsNode.isFake = true;
        semanticsNode.fakeNodeParent = this;
        return semanticsNode;
    }

    public final NodeCoordinator findCoordinatorToGetBounds$ui_release() {
        if (this.isFake) {
            SemanticsNode parent = getParent();
            if (parent != null) {
                return parent.findCoordinatorToGetBounds$ui_release();
            }
            return null;
        }
        SemanticsModifierNode outerMergingSemantics = this.unmergedConfig.isMergingSemanticsOfDescendants ? Utf8.getOuterMergingSemantics(this.layoutNode) : null;
        if (outerMergingSemantics == null) {
            outerMergingSemantics = this.outerSemanticsNode;
        }
        return Sui.m682requireCoordinator64DMado(outerMergingSemantics, 8);
    }

    public final void findOneLayerOfMergingSemanticsNodes(List list) {
        List listUnmergedChildren$ui_release = unmergedChildren$ui_release(false);
        int size = listUnmergedChildren$ui_release.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = (SemanticsNode) listUnmergedChildren$ui_release.get(i);
            if (semanticsNode.isMergingSemanticsOfDescendants()) {
                list.add(semanticsNode);
            } else if (!semanticsNode.unmergedConfig.isClearingSemantics) {
                semanticsNode.findOneLayerOfMergingSemanticsNodes(list);
            }
        }
    }

    public final Rect getBoundsInRoot() {
        Rect rectLocalBoundingBoxOf;
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null && (rectLocalBoundingBoxOf = LayoutKt.findRootCoordinates(nodeCoordinatorFindCoordinatorToGetBounds$ui_release).localBoundingBoxOf(nodeCoordinatorFindCoordinatorToGetBounds$ui_release, true)) != null) {
                return rectLocalBoundingBoxOf;
            }
        }
        return Rect.Zero;
    }

    public final Rect getBoundsInWindow() {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
                return LayoutKt.boundsInWindow(nodeCoordinatorFindCoordinatorToGetBounds$ui_release);
            }
        }
        return Rect.Zero;
    }

    public final List getChildren(boolean z, boolean z2) {
        if (!z && this.unmergedConfig.isClearingSemantics) {
            return EmptyList.INSTANCE;
        }
        if (!isMergingSemanticsOfDescendants()) {
            return unmergedChildren$ui_release(z2);
        }
        ArrayList arrayList = new ArrayList();
        findOneLayerOfMergingSemanticsNodes(arrayList);
        return arrayList;
    }

    public final SemanticsConfiguration getConfig() {
        boolean zIsMergingSemanticsOfDescendants = isMergingSemanticsOfDescendants();
        SemanticsConfiguration semanticsConfiguration = this.unmergedConfig;
        if (!zIsMergingSemanticsOfDescendants) {
            return semanticsConfiguration;
        }
        semanticsConfiguration.getClass();
        SemanticsConfiguration semanticsConfiguration2 = new SemanticsConfiguration();
        semanticsConfiguration2.isMergingSemanticsOfDescendants = semanticsConfiguration.isMergingSemanticsOfDescendants;
        semanticsConfiguration2.isClearingSemantics = semanticsConfiguration.isClearingSemantics;
        semanticsConfiguration2.props.putAll(semanticsConfiguration.props);
        mergeConfig(semanticsConfiguration2);
        return semanticsConfiguration2;
    }

    public final SemanticsNode getParent() {
        LayoutNode parent$ui_release;
        SemanticsNode semanticsNode = this.fakeNodeParent;
        if (semanticsNode != null) {
            return semanticsNode;
        }
        boolean z = this.mergingEnabled;
        LayoutNode parent$ui_release2 = this.layoutNode;
        if (!z) {
            parent$ui_release = null;
            break;
        }
        SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$4;
        parent$ui_release = parent$ui_release2;
        do {
            parent$ui_release = parent$ui_release.getParent$ui_release();
            if (parent$ui_release == null) {
                parent$ui_release = null;
                break;
            }
        } while (!((Boolean) saversKt$ColorSaver$2.invoke((Object) parent$ui_release)).booleanValue());
        if (parent$ui_release == null) {
            SaversKt$ColorSaver$2 saversKt$ColorSaver$22 = SaversKt$ColorSaver$2.INSTANCE$5;
            while (true) {
                parent$ui_release2 = parent$ui_release2.getParent$ui_release();
                if (parent$ui_release2 == null) {
                    parent$ui_release = null;
                    break;
                }
                if (((Boolean) saversKt$ColorSaver$22.invoke((Object) parent$ui_release2)).booleanValue()) {
                    parent$ui_release = parent$ui_release2;
                    break;
                }
            }
        }
        SemanticsModifierNode outerSemantics = parent$ui_release != null ? Utf8.getOuterSemantics(parent$ui_release) : null;
        if (outerSemantics == null) {
            return null;
        }
        return new SemanticsNode(outerSemantics, z);
    }

    public final List getReplacedChildren$ui_release() {
        return getChildren(false, true);
    }

    public final Rect getTouchBoundsInRoot() {
        SemanticsModifierNode outerMergingSemantics;
        if (!this.unmergedConfig.isMergingSemanticsOfDescendants || (outerMergingSemantics = Utf8.getOuterMergingSemantics(this.layoutNode)) == null) {
            outerMergingSemantics = this.outerSemanticsNode;
        }
        boolean z = ((Modifier.Node) outerMergingSemantics).node.isAttached;
        Rect rect = Rect.Zero;
        if (!z) {
            return rect;
        }
        boolean z2 = _UtilKt.getOrNull(outerMergingSemantics.getSemanticsConfiguration(), SemanticsActions.OnClick) != null;
        NodeCoordinator nodeCoordinatorM682requireCoordinator64DMado = Sui.m682requireCoordinator64DMado(outerMergingSemantics, 8);
        if (!z2) {
            return LayoutKt.findRootCoordinates(nodeCoordinatorM682requireCoordinator64DMado).localBoundingBoxOf(nodeCoordinatorM682requireCoordinator64DMado, true);
        }
        if (!nodeCoordinatorM682requireCoordinator64DMado.isAttached()) {
            return rect;
        }
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutKt.findRootCoordinates(nodeCoordinatorM682requireCoordinator64DMado);
        MutableRect mutableRect = nodeCoordinatorM682requireCoordinator64DMado._rectCache;
        if (mutableRect == null) {
            mutableRect = new MutableRect();
            nodeCoordinatorM682requireCoordinator64DMado._rectCache = mutableRect;
        }
        long jM369calculateMinimumTouchTargetPaddingE7KxVPU = nodeCoordinatorM682requireCoordinator64DMado.m369calculateMinimumTouchTargetPaddingE7KxVPU(nodeCoordinatorM682requireCoordinator64DMado.m372getMinimumTouchTargetSizeNHjbRc());
        mutableRect.left = -Size.m214getWidthimpl(jM369calculateMinimumTouchTargetPaddingE7KxVPU);
        mutableRect.top = -Size.m212getHeightimpl(jM369calculateMinimumTouchTargetPaddingE7KxVPU);
        mutableRect.right = Size.m214getWidthimpl(jM369calculateMinimumTouchTargetPaddingE7KxVPU) + nodeCoordinatorM682requireCoordinator64DMado.getMeasuredWidth();
        mutableRect.bottom = Size.m212getHeightimpl(jM369calculateMinimumTouchTargetPaddingE7KxVPU) + nodeCoordinatorM682requireCoordinator64DMado.getMeasuredHeight();
        while (nodeCoordinatorM682requireCoordinator64DMado != layoutCoordinatesFindRootCoordinates) {
            nodeCoordinatorM682requireCoordinator64DMado.rectInParent$ui_release(mutableRect, false, true);
            if (mutableRect.isEmpty()) {
                return rect;
            }
            nodeCoordinatorM682requireCoordinator64DMado = nodeCoordinatorM682requireCoordinator64DMado.wrappedBy;
        }
        return new Rect(mutableRect.left, mutableRect.top, mutableRect.right, mutableRect.bottom);
    }

    public final boolean isMergingSemanticsOfDescendants() {
        return this.mergingEnabled && this.unmergedConfig.isMergingSemanticsOfDescendants;
    }

    public final void mergeConfig(SemanticsConfiguration semanticsConfiguration) {
        if (this.unmergedConfig.isClearingSemantics) {
            return;
        }
        List listUnmergedChildren$ui_release = unmergedChildren$ui_release(false);
        int size = listUnmergedChildren$ui_release.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = (SemanticsNode) listUnmergedChildren$ui_release.get(i);
            if (!semanticsNode.isMergingSemanticsOfDescendants()) {
                for (Map.Entry entry : semanticsNode.unmergedConfig.props.entrySet()) {
                    SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = semanticsConfiguration.props;
                    Object objInvoke = semanticsPropertyKey.mergePolicy.invoke(linkedHashMap.get(semanticsPropertyKey), value);
                    if (objInvoke != null) {
                        linkedHashMap.put(semanticsPropertyKey, objInvoke);
                    }
                }
                semanticsNode.mergeConfig(semanticsConfiguration);
            }
        }
    }

    public final List unmergedChildren$ui_release(boolean z) {
        if (this.isFake) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Utf8.findOneLayerOfSemanticsWrappers(this.layoutNode, arrayList2);
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new SemanticsNode((SemanticsModifierNode) arrayList2.get(i), this.mergingEnabled));
        }
        if (z) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Role;
            SemanticsConfiguration semanticsConfiguration = this.unmergedConfig;
            Role role = (Role) _UtilKt.getOrNull(semanticsConfiguration, semanticsPropertyKey);
            if (role != null && semanticsConfiguration.isMergingSemanticsOfDescendants && (!arrayList.isEmpty())) {
                arrayList.add(m415fakeSemanticsNodeypyhhiA(role, new Clash.AnonymousClass1.C00151.C00161(5, role)));
            }
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.ContentDescription;
            if (semanticsConfiguration.contains(semanticsPropertyKey2) && (!arrayList.isEmpty()) && semanticsConfiguration.isMergingSemanticsOfDescendants) {
                List list = (List) _UtilKt.getOrNull(semanticsConfiguration, semanticsPropertyKey2);
                String str = list != null ? (String) CollectionsKt___CollectionsKt.firstOrNull(list) : null;
                if (str != null) {
                    arrayList.add(0, m415fakeSemanticsNodeypyhhiA(null, new Client.AnonymousClass1(str, 2)));
                }
            }
        }
        return arrayList;
    }

    public SemanticsNode(SemanticsModifierNode semanticsModifierNode, boolean z, LayoutNode layoutNode) {
        this.outerSemanticsNode = semanticsModifierNode;
        this.mergingEnabled = z;
        this.layoutNode = layoutNode;
        this.unmergedConfig = Sui.collapsedSemanticsConfiguration(semanticsModifierNode);
        this.id = layoutNode.semanticsId;
    }
}
