package androidx.compose.ui.node;

import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.ParcelFileDescriptor;
import androidx.compose.foundation.FocusableKt$focusable$2;
import androidx.compose.material3.FadeInFadeOutState;
import androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawContentCacheModifier;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LookaheadLayoutCoordinatesImpl;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.Store;
import com.github.kr328.clash.app.AppKt$App$1$1;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.Providers$Provider;
import com.github.kr328.clash.app.api.Providers$Type;
import com.github.kr328.clash.app.api.Sessions$ProviderDescriptor;
import com.github.kr328.clash.app.main.overview.ProvidersViewModel;
import com.github.kr328.clash.app.main.overview.ProvidersViewModel$update$1;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.main.overview.ViewModel$patchMode$1;
import com.github.kr328.clash.app.main.profiles.creator.CreateSpec;
import com.github.kr328.clash.app.main.profiles.creator.CreationState;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateState;
import com.github.kr328.clash.app.main.profiles.editor.BasicAction;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel.AnonymousClass2;
import com.github.kr328.clash.app.main.proxy.vm.UrlTestKey$Proxy;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1;
import com.github.kr328.clash.app.main.settings.Category;
import com.github.kr328.clash.app.main.settings.ViewModel$installRunAs$1;
import com.github.kr328.clash.app.main.settings.ViewModel$uninstallRunAs$1;
import com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$2$1$listener$1;
import com.github.kr328.clash.app.pref.StoreProvider;
import com.github.kr328.clash.app.shell.ShellFile;
import com.github.kr328.clash.events.NetworkObserver$preferNetwork$1$callback$1;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.util.ContentsKt$subscribe$1$observer$1;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt$generateSequence$1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.SealedClassSerializer$descriptor$2$1;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.EnumDescriptor;
import kotlinx.serialization.internal.EnumSerializer;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class NodeCoordinator extends LookaheadCapablePlaceable implements Measurable, LayoutCoordinates, OwnerScope, Function1 {
    public static final TlsVersion.Companion PointerInputSource;
    public static final TlsVersion.Companion SemanticsSource;
    public static final ReusableGraphicsLayerScope graphicsLayerScope = new ReusableGraphicsLayerScope();
    public static final LayerPositionalProperties tmpLayerPositionalProperties = new LayerPositionalProperties();
    public MeasureResult _measureResult;
    public MutableRect _rectCache;
    public boolean isClipping;
    public boolean lastLayerDrawingWasSkipped;
    public OwnedLayer layer;
    public Function1 layerBlock;
    public Density layerDensity;
    public LayoutDirection layerLayoutDirection;
    public LayerPositionalProperties layerPositionalProperties;
    public final LayoutNode layoutNode;
    public LookaheadDelegate lookaheadDelegate;
    public LinkedHashMap oldAlignmentLines;
    public boolean released;
    public NodeCoordinator wrapped;
    public NodeCoordinator wrappedBy;
    public float zIndex;
    public float lastLayerAlpha = 0.8f;
    public long position = IntOffset.Zero;
    public final LayoutNode$_foldedChildren$1 invalidateParentLayer = new LayoutNode$_foldedChildren$1(20, this);

    public interface HitTestSource {
    }

    static {
        Matrix.m263constructorimpl$default();
        PointerInputSource = new TlsVersion.Companion(1);
        SemanticsSource = new TlsVersion.Companion(0);
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
        this.layerDensity = layoutNode.density;
        this.layerLayoutDirection = layoutNode.layoutDirection;
    }

    public final void ancestorToLocal(NodeCoordinator nodeCoordinator, MutableRect mutableRect, boolean z) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.ancestorToLocal(nodeCoordinator, mutableRect, z);
        }
        long j = this.position;
        int i = IntOffset.$r8$clinit;
        float f = (int) (j >> 32);
        mutableRect.left -= f;
        mutableRect.right -= f;
        float fM464getYimpl = IntOffset.m464getYimpl(j);
        mutableRect.top -= fM464getYimpl;
        mutableRect.bottom -= fM464getYimpl;
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mapBounds(mutableRect, true);
            if (this.isClipping && z) {
                long j2 = this.measuredSize;
                mutableRect.intersect(0.0f, 0.0f, (int) (j2 >> 32), IntSize.m468getHeightimpl(j2));
            }
        }
    }

    /* JADX INFO: renamed from: ancestorToLocal-R5De75A, reason: not valid java name */
    public final long m368ancestorToLocalR5De75A(NodeCoordinator nodeCoordinator, long j) {
        if (nodeCoordinator == this) {
            return j;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        return (nodeCoordinator2 == null || UnsignedKt.areEqual(nodeCoordinator, nodeCoordinator2)) ? m371fromParentPositionMKHz9U(j) : m371fromParentPositionMKHz9U(nodeCoordinator2.m368ancestorToLocalR5De75A(nodeCoordinator, j));
    }

    /* JADX INFO: renamed from: calculateMinimumTouchTargetPadding-E7KxVPU, reason: not valid java name */
    public final long m369calculateMinimumTouchTargetPaddingE7KxVPU(long j) {
        return _UtilKt.Size(Math.max(0.0f, (Size.m214getWidthimpl(j) - getMeasuredWidth()) / 2.0f), Math.max(0.0f, (Size.m212getHeightimpl(j) - getMeasuredHeight()) / 2.0f));
    }

    public abstract LookaheadDelegate createLookaheadDelegate(ConnectionPool connectionPool);

    /* JADX INFO: renamed from: distanceInMinimumTouchTarget-tz77jQw, reason: not valid java name */
    public final float m370distanceInMinimumTouchTargettz77jQw(long j, long j2) {
        if (getMeasuredWidth() >= Size.m214getWidthimpl(j2) && getMeasuredHeight() >= Size.m212getHeightimpl(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jM369calculateMinimumTouchTargetPaddingE7KxVPU = m369calculateMinimumTouchTargetPaddingE7KxVPU(j2);
        float fM214getWidthimpl = Size.m214getWidthimpl(jM369calculateMinimumTouchTargetPaddingE7KxVPU);
        float fM212getHeightimpl = Size.m212getHeightimpl(jM369calculateMinimumTouchTargetPaddingE7KxVPU);
        float fM203getXimpl = Offset.m203getXimpl(j);
        float fMax = Math.max(0.0f, fM203getXimpl < 0.0f ? -fM203getXimpl : fM203getXimpl - getMeasuredWidth());
        float fM204getYimpl = Offset.m204getYimpl(j);
        long jOffset = ActualKt.Offset(fMax, Math.max(0.0f, fM204getYimpl < 0.0f ? -fM204getYimpl : fM204getYimpl - getMeasuredHeight()));
        if ((fM214getWidthimpl > 0.0f || fM212getHeightimpl > 0.0f) && Offset.m203getXimpl(jOffset) <= fM214getWidthimpl && Offset.m204getYimpl(jOffset) <= fM212getHeightimpl) {
            return (Offset.m204getYimpl(jOffset) * Offset.m204getYimpl(jOffset)) + (Offset.m203getXimpl(jOffset) * Offset.m203getXimpl(jOffset));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void draw(Canvas canvas) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.drawLayer(canvas);
            return;
        }
        long j = this.position;
        float f = (int) (j >> 32);
        float fM464getYimpl = IntOffset.m464getYimpl(j);
        canvas.translate(f, fM464getYimpl);
        drawContainedDrawModifiers(canvas);
        canvas.translate(-f, -fM464getYimpl);
    }

    public final void drawBorder(Canvas canvas, AndroidPaint androidPaint) {
        long j = this.measuredSize;
        canvas.drawRect(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, IntSize.m468getHeightimpl(j) - 0.5f, androidPaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.node.LayoutNodeDrawScope] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.ui.node.DrawModifierNode] */
    public final void drawContainedDrawModifiers(Canvas canvas) {
        boolean zM670getIncludeSelfInTraversalH91voCI = Sui.m670getIncludeSelfInTraversalH91voCI(4);
        Modifier.Node tail = getTail();
        if (zM670getIncludeSelfInTraversalH91voCI || (tail = tail.parent) != null) {
            Modifier.Node nodeHeadNode = headNode(zM670getIncludeSelfInTraversalH91voCI);
            while (true) {
                if (nodeHeadNode != null && (nodeHeadNode.aggregateChildKindSet & 4) != 0) {
                    if ((nodeHeadNode.kindSet & 4) == 0) {
                        if (nodeHeadNode == tail) {
                            break;
                        } else {
                            nodeHeadNode = nodeHeadNode.child;
                        }
                    } else {
                        obj = (DrawModifierNode) (nodeHeadNode instanceof DrawModifierNode ? nodeHeadNode : null);
                    }
                } else {
                    break;
                }
            }
        }
        ?? r9 = obj;
        if (r9 == 0) {
            performDraw(canvas);
            return;
        }
        LayoutNode layoutNode = this.layoutNode;
        layoutNode.getClass();
        Sui.requireOwner(layoutNode).getSharedDrawScope().m358drawx_KDEd0$ui_release(canvas, UnsignedKt.m567toSizeozmzZPI(this.measuredSize), this, r9);
    }

    public final NodeCoordinator findCommonAncestor$ui_release(NodeCoordinator nodeCoordinator) {
        LayoutNode layoutNode = this.layoutNode;
        LayoutNode layoutNode2 = nodeCoordinator.layoutNode;
        if (layoutNode2 == layoutNode) {
            Modifier.Node tail = nodeCoordinator.getTail();
            Modifier.Node node = getTail().node;
            if (!node.isAttached) {
                throw new IllegalStateException("Check failed.".toString());
            }
            for (Modifier.Node node2 = node.parent; node2 != null; node2 = node2.parent) {
                if ((node2.kindSet & 2) != 0 && node2 == tail) {
                    return nodeCoordinator;
                }
            }
            return this;
        }
        LayoutNode parent$ui_release = layoutNode2;
        while (parent$ui_release.depth > layoutNode.depth) {
            parent$ui_release = parent$ui_release.getParent$ui_release();
        }
        LayoutNode parent$ui_release2 = layoutNode;
        while (parent$ui_release2.depth > parent$ui_release.depth) {
            parent$ui_release2 = parent$ui_release2.getParent$ui_release();
        }
        while (parent$ui_release != parent$ui_release2) {
            parent$ui_release = parent$ui_release.getParent$ui_release();
            parent$ui_release2 = parent$ui_release2.getParent$ui_release();
            if (parent$ui_release == null || parent$ui_release2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        return parent$ui_release2 == layoutNode ? this : parent$ui_release == layoutNode2 ? nodeCoordinator : parent$ui_release.nodes.innerCoordinator;
    }

    /* JADX INFO: renamed from: fromParentPosition-MK-Hz9U, reason: not valid java name */
    public final long m371fromParentPositionMKHz9U(long j) {
        long j2 = this.position;
        float fM203getXimpl = Offset.m203getXimpl(j);
        int i = IntOffset.$r8$clinit;
        long jOffset = ActualKt.Offset(fM203getXimpl - ((int) (j2 >> 32)), Offset.m204getYimpl(j) - IntOffset.m464getYimpl(j2));
        OwnedLayer ownedLayer = this.layer;
        return ownedLayer != null ? ownedLayer.mo382mapOffset8S9VItk(jOffset, true) : jOffset;
    }

    public final AlignmentLinesOwner getAlignmentLinesOwner() {
        return this.layoutNode.layoutDelegate.measurePassDelegate;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable getChild() {
        return this.wrapped;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LayoutCoordinates getCoordinates() {
        return this;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.layoutNode.density.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.layoutNode.density.getFontScale();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final boolean getHasMeasureResult() {
        return this._measureResult != null;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final LayoutDirection getLayoutDirection() {
        return this.layoutNode.layoutDirection;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final MeasureResult getMeasureResult$ui_release() {
        MeasureResult measureResult = this._measureResult;
        if (measureResult != null) {
            return measureResult;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    /* JADX INFO: renamed from: getMinimumTouchTargetSize-NH-jbRc, reason: not valid java name */
    public final long m372getMinimumTouchTargetSizeNHjbRc() {
        return this.layerDensity.mo37toSizeXkaWNTQ(this.layoutNode.viewConfiguration.mo355getMinimumTouchTargetSizeMYxV2XQ());
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable getParent() {
        return this.wrappedBy;
    }

    @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
    public final Object getParentData() {
        Modifier.Node tail = getTail();
        LayoutNode layoutNode = this.layoutNode;
        NodeChain nodeChain = layoutNode.nodes;
        Object objModifyParentData = null;
        if ((nodeChain.head.aggregateChildKindSet & 64) != 0) {
            Density density = layoutNode.density;
            for (Modifier.Node node = nodeChain.tail; node != null; node = node.parent) {
                if (node != tail) {
                    if (((node.kindSet & 64) != 0) && (node instanceof ParentDataModifierNode)) {
                        objModifyParentData = ((ParentDataModifierNode) node).modifyParentData(density, objModifyParentData);
                    }
                }
            }
        }
        return objModifyParentData;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final NodeCoordinator getParentLayoutCoordinates() {
        if (isAttached()) {
            return this.layoutNode.nodes.outerCoordinator.wrappedBy;
        }
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: getPosition-nOcc-ac */
    public final long mo363getPositionnOccac() {
        return this.position;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public final long mo335getSizeYbymL2g() {
        return this.measuredSize;
    }

    public abstract Modifier.Node getTail();

    public final Modifier.Node headNode(boolean z) {
        Modifier.Node tail;
        NodeChain nodeChain = this.layoutNode.nodes;
        if (nodeChain.outerCoordinator == this) {
            return nodeChain.head;
        }
        if (z) {
            NodeCoordinator nodeCoordinator = this.wrappedBy;
            if (nodeCoordinator != null && (tail = nodeCoordinator.getTail()) != null) {
                return tail.child;
            }
        } else {
            NodeCoordinator nodeCoordinator2 = this.wrappedBy;
            if (nodeCoordinator2 != null) {
                return nodeCoordinator2.getTail();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: hit-1hIXUjU, reason: not valid java name */
    public final void m373hit1hIXUjU(final DelegatableNode delegatableNode, final HitTestSource hitTestSource, final long j, final HitTestResult hitTestResult, final boolean z, final boolean z2) {
        if (delegatableNode == null) {
            mo352hitTestChildYqVAtuI(hitTestSource, j, hitTestResult, z, z2);
        } else {
            hitTestResult.hitInMinimumTouchTarget(delegatableNode, -1.0f, z2, new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator$hit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    this.this$0.m373hit1hIXUjU(Sui.m664access$nextUncheckedUntilhw7D004(delegatableNode, ((TlsVersion.Companion) hitTestSource).m596entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, z, z2);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX INFO: renamed from: hitNear-JHbHoSQ, reason: not valid java name */
    public final void m374hitNearJHbHoSQ(final DelegatableNode delegatableNode, final HitTestSource hitTestSource, final long j, final HitTestResult hitTestResult, final boolean z, final boolean z2, final float f) {
        if (delegatableNode == null) {
            mo352hitTestChildYqVAtuI(hitTestSource, j, hitTestResult, z, z2);
        } else {
            hitTestResult.hitInMinimumTouchTarget(delegatableNode, f, z2, new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator$hitNear$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    this.this$0.m374hitNearJHbHoSQ(Sui.m664access$nextUncheckedUntilhw7D004(delegatableNode, ((TlsVersion.Companion) hitTestSource).m596entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, z, z2, f);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f0, code lost:
    
        if (r2 != false) goto L69;
     */
    /* JADX INFO: renamed from: hitTest-YqVAtuI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m375hitTestYqVAtuI(androidx.compose.ui.node.NodeCoordinator.HitTestSource r15, long r16, androidx.compose.ui.node.HitTestResult r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.m375hitTestYqVAtuI(androidx.compose.ui.node.NodeCoordinator$HitTestSource, long, androidx.compose.ui.node.HitTestResult, boolean, boolean):void");
    }

    /* JADX INFO: renamed from: hitTestChild-YqVAtuI */
    public void mo352hitTestChildYqVAtuI(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        NodeCoordinator nodeCoordinator = this.wrapped;
        if (nodeCoordinator != null) {
            nodeCoordinator.m375hitTestYqVAtuI(hitTestSource, nodeCoordinator.m371fromParentPositionMKHz9U(j), hitTestResult, z, z2);
        }
    }

    public final void invalidateLayer() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            nodeCoordinator.invalidateLayer();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Canvas canvas = (Canvas) obj;
        LayoutNode layoutNode = this.layoutNode;
        if (layoutNode.isPlaced) {
            Sui.requireOwner(layoutNode).getSnapshotObserver().observeReads$ui_release(this, AndroidComposeView$semanticsModifier$1.INSTANCE$5, new AnonymousClass1(this, 0, canvas));
            this.lastLayerDrawingWasSkipped = false;
        } else {
            this.lastLayerDrawingWasSkipped = true;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean isAttached() {
        return !this.released && this.layoutNode.isAttached();
    }

    public final boolean isTransparent() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            return nodeCoordinator.isTransparent();
        }
        return false;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean isValidOwnerScope() {
        return this.layer != null && isAttached();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect localBoundingBoxOf(LayoutCoordinates layoutCoordinates, boolean z) {
        NodeCoordinator nodeCoordinator;
        if (!isAttached()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        if (!layoutCoordinates.isAttached()) {
            throw new IllegalStateException(("LayoutCoordinates " + layoutCoordinates + " is not attached!").toString());
        }
        LookaheadLayoutCoordinatesImpl lookaheadLayoutCoordinatesImpl = layoutCoordinates instanceof LookaheadLayoutCoordinatesImpl ? (LookaheadLayoutCoordinatesImpl) layoutCoordinates : null;
        if (lookaheadLayoutCoordinatesImpl == null || (nodeCoordinator = lookaheadLayoutCoordinatesImpl.lookaheadDelegate.coordinator) == null) {
            nodeCoordinator = (NodeCoordinator) layoutCoordinates;
        }
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui_release = findCommonAncestor$ui_release(nodeCoordinator);
        MutableRect mutableRect = this._rectCache;
        if (mutableRect == null) {
            mutableRect = new MutableRect();
            this._rectCache = mutableRect;
        }
        mutableRect.left = 0.0f;
        mutableRect.top = 0.0f;
        mutableRect.right = (int) (layoutCoordinates.mo335getSizeYbymL2g() >> 32);
        mutableRect.bottom = IntSize.m468getHeightimpl(layoutCoordinates.mo335getSizeYbymL2g());
        while (nodeCoordinator != nodeCoordinatorFindCommonAncestor$ui_release) {
            nodeCoordinator.rectInParent$ui_release(mutableRect, z, false);
            if (mutableRect.isEmpty()) {
                return Rect.Zero;
            }
            nodeCoordinator = nodeCoordinator.wrappedBy;
        }
        ancestorToLocal(nodeCoordinatorFindCommonAncestor$ui_release, mutableRect, z);
        return new Rect(mutableRect.left, mutableRect.top, mutableRect.right, mutableRect.bottom);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localPositionOf-R5De75A */
    public final long mo336localPositionOfR5De75A(LayoutCoordinates layoutCoordinates, long j) {
        NodeCoordinator nodeCoordinator;
        LookaheadLayoutCoordinatesImpl lookaheadLayoutCoordinatesImpl = layoutCoordinates instanceof LookaheadLayoutCoordinatesImpl ? (LookaheadLayoutCoordinatesImpl) layoutCoordinates : null;
        if (lookaheadLayoutCoordinatesImpl == null || (nodeCoordinator = lookaheadLayoutCoordinatesImpl.lookaheadDelegate.coordinator) == null) {
            nodeCoordinator = (NodeCoordinator) layoutCoordinates;
        }
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui_release = findCommonAncestor$ui_release(nodeCoordinator);
        while (nodeCoordinator != nodeCoordinatorFindCommonAncestor$ui_release) {
            j = nodeCoordinator.m377toParentPositionMKHz9U(j);
            nodeCoordinator = nodeCoordinator.wrappedBy;
        }
        return m368ancestorToLocalR5De75A(nodeCoordinatorFindCommonAncestor$ui_release, j);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToRoot-MK-Hz9U */
    public final long mo337localToRootMKHz9U(long j) {
        if (!isAttached()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        for (NodeCoordinator nodeCoordinator = this; nodeCoordinator != null; nodeCoordinator = nodeCoordinator.wrappedBy) {
            j = nodeCoordinator.m377toParentPositionMKHz9U(j);
        }
        return j;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToWindow-MK-Hz9U */
    public final long mo338localToWindowMKHz9U(long j) {
        long jMo337localToRootMKHz9U = mo337localToRootMKHz9U(j);
        AndroidComposeView androidComposeView = (AndroidComposeView) Sui.requireOwner(this.layoutNode);
        androidComposeView.recalculateWindowPosition();
        return Matrix.m269mapMKHz9U(androidComposeView.viewToWindowMatrix, jMo337localToRootMKHz9U);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayerBlockUpdated(kotlin.jvm.functions.Function1 r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.onLayerBlockUpdated(kotlin.jvm.functions.Function1, boolean):void");
    }

    public void onLayoutModifierNodeChanged() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasured() {
        /*
            r9 = this;
            r0 = 128(0x80, float:1.8E-43)
            boolean r1 = rikka.sui.Sui.m670getIncludeSelfInTraversalH91voCI(r0)
            androidx.compose.ui.Modifier$Node r2 = r9.headNode(r1)
            r3 = 0
            if (r2 == 0) goto L1b
            androidx.compose.ui.Modifier$Node r2 = r2.node
            int r2 = r2.aggregateChildKindSet
            r2 = r2 & r0
            r4 = 1
            if (r2 == 0) goto L17
            r2 = r4
            goto L18
        L17:
            r2 = r3
        L18:
            if (r2 != r4) goto L1b
            goto L1c
        L1b:
            r4 = r3
        L1c:
            if (r4 == 0) goto L7b
            androidx.compose.ui.platform.WeakCache r2 = androidx.compose.runtime.snapshots.SnapshotKt.threadSnapshot
            java.lang.Object r2 = r2.get()
            androidx.compose.runtime.snapshots.Snapshot r2 = (androidx.compose.runtime.snapshots.Snapshot) r2
            r4 = 0
            androidx.compose.runtime.snapshots.Snapshot r2 = androidx.compose.runtime.snapshots.SnapshotKt.createTransparentSnapshotWithNoParentReadObserver(r2, r4, r3)
            androidx.compose.runtime.snapshots.Snapshot r3 = r2.makeCurrent()     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L36
            androidx.compose.ui.Modifier$Node r4 = r9.getTail()     // Catch: java.lang.Throwable -> L71
            goto L3f
        L36:
            androidx.compose.ui.Modifier$Node r4 = r9.getTail()     // Catch: java.lang.Throwable -> L71
            androidx.compose.ui.Modifier$Node r4 = r4.parent     // Catch: java.lang.Throwable -> L71
            if (r4 != 0) goto L3f
            goto L6a
        L3f:
            androidx.compose.ui.Modifier$Node r1 = r9.headNode(r1)     // Catch: java.lang.Throwable -> L71
        L43:
            if (r1 == 0) goto L6a
            int r5 = r1.aggregateChildKindSet     // Catch: java.lang.Throwable -> L71
            r5 = r5 & r0
            if (r5 == 0) goto L6a
            int r5 = r1.kindSet     // Catch: java.lang.Throwable -> L71
            r5 = r5 & r0
            if (r5 == 0) goto L65
            boolean r5 = r1 instanceof androidx.compose.ui.node.LayoutAwareModifierNode     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L65
            r5 = r1
            androidx.compose.ui.node.LayoutAwareModifierNode r5 = (androidx.compose.ui.node.LayoutAwareModifierNode) r5     // Catch: java.lang.Throwable -> L71
            long r6 = r9.measuredSize     // Catch: java.lang.Throwable -> L71
            androidx.compose.ui.node.BackwardsCompatNode r5 = (androidx.compose.ui.node.BackwardsCompatNode) r5     // Catch: java.lang.Throwable -> L71
            androidx.compose.ui.Modifier$Element r5 = r5.element     // Catch: java.lang.Throwable -> L71
            boolean r8 = r5 instanceof androidx.compose.ui.layout.OnRemeasuredModifier     // Catch: java.lang.Throwable -> L71
            if (r8 == 0) goto L65
            androidx.compose.ui.layout.OnRemeasuredModifier r5 = (androidx.compose.ui.layout.OnRemeasuredModifier) r5     // Catch: java.lang.Throwable -> L71
            r5.mo19onRemeasuredozmzZPI(r6)     // Catch: java.lang.Throwable -> L71
        L65:
            if (r1 == r4) goto L6a
            androidx.compose.ui.Modifier$Node r1 = r1.child     // Catch: java.lang.Throwable -> L71
            goto L43
        L6a:
            androidx.compose.runtime.snapshots.Snapshot.restoreCurrent(r3)     // Catch: java.lang.Throwable -> L76
            r2.dispose()
            goto L7b
        L71:
            r0 = move-exception
            androidx.compose.runtime.snapshots.Snapshot.restoreCurrent(r3)     // Catch: java.lang.Throwable -> L76
            throw r0     // Catch: java.lang.Throwable -> L76
        L76:
            r0 = move-exception
            r2.dispose()
            throw r0
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.onMeasured():void");
    }

    public final void onPlaced$1() {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        boolean zM670getIncludeSelfInTraversalH91voCI = Sui.m670getIncludeSelfInTraversalH91voCI(128);
        if (lookaheadDelegate != null) {
            Modifier.Node tail = getTail();
            if (zM670getIncludeSelfInTraversalH91voCI || (tail = tail.parent) != null) {
                for (Modifier.Node nodeHeadNode = headNode(zM670getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.aggregateChildKindSet & 128) != 0; nodeHeadNode = nodeHeadNode.child) {
                    if ((nodeHeadNode.kindSet & 128) != 0 && (nodeHeadNode instanceof LayoutAwareModifierNode)) {
                    }
                    if (nodeHeadNode == tail) {
                        break;
                    }
                }
            }
        }
        Modifier.Node tail2 = getTail();
        if (!zM670getIncludeSelfInTraversalH91voCI && (tail2 = tail2.parent) == null) {
            return;
        }
        for (Modifier.Node nodeHeadNode2 = headNode(zM670getIncludeSelfInTraversalH91voCI); nodeHeadNode2 != null && (nodeHeadNode2.aggregateChildKindSet & 128) != 0; nodeHeadNode2 = nodeHeadNode2.child) {
            if ((nodeHeadNode2.kindSet & 128) != 0 && (nodeHeadNode2 instanceof LayoutAwareModifierNode)) {
                BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) ((LayoutAwareModifierNode) nodeHeadNode2);
                backwardsCompatNode.lastOnPlacedCoordinates = this;
                Modifier.Element element = backwardsCompatNode.element;
                if (element instanceof OnPlacedModifier) {
                    ((OnPlacedModifier) element).onPlaced(this);
                }
            }
            if (nodeHeadNode2 == tail2) {
                return;
            }
        }
    }

    public abstract void performDraw(Canvas canvas);

    @Override // androidx.compose.ui.layout.Placeable
    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public void mo334placeAtf8xVGno(long j, float f, Function1 function1) {
        onLayerBlockUpdated(function1, false);
        if (!IntOffset.m463equalsimpl0(this.position, j)) {
            this.position = j;
            LayoutNode layoutNode = this.layoutNode;
            layoutNode.layoutDelegate.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.mo383movegyyYBs(j);
            } else {
                NodeCoordinator nodeCoordinator = this.wrappedBy;
                if (nodeCoordinator != null) {
                    nodeCoordinator.invalidateLayer();
                }
            }
            LookaheadCapablePlaceable.invalidateAlignmentLinesFromPositionChange(this);
            Owner owner = layoutNode.owner;
            if (owner != null) {
                ((AndroidComposeView) owner).onLayoutChange(layoutNode);
            }
        }
        this.zIndex = f;
    }

    public final void rectInParent$ui_release(MutableRect mutableRect, boolean z, boolean z2) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            if (this.isClipping) {
                if (z2) {
                    long jM372getMinimumTouchTargetSizeNHjbRc = m372getMinimumTouchTargetSizeNHjbRc();
                    float fM214getWidthimpl = Size.m214getWidthimpl(jM372getMinimumTouchTargetSizeNHjbRc) / 2.0f;
                    float fM212getHeightimpl = Size.m212getHeightimpl(jM372getMinimumTouchTargetSizeNHjbRc) / 2.0f;
                    long j = this.measuredSize;
                    mutableRect.intersect(-fM214getWidthimpl, -fM212getHeightimpl, ((int) (j >> 32)) + fM214getWidthimpl, IntSize.m468getHeightimpl(j) + fM212getHeightimpl);
                } else if (z) {
                    long j2 = this.measuredSize;
                    mutableRect.intersect(0.0f, 0.0f, (int) (j2 >> 32), IntSize.m468getHeightimpl(j2));
                }
                if (mutableRect.isEmpty()) {
                    return;
                }
            }
            ownedLayer.mapBounds(mutableRect, false);
        }
        long j3 = this.position;
        int i = IntOffset.$r8$clinit;
        float f = (int) (j3 >> 32);
        mutableRect.left += f;
        mutableRect.right += f;
        float fM464getYimpl = IntOffset.m464getYimpl(j3);
        mutableRect.top += fM464getYimpl;
        mutableRect.bottom += fM464getYimpl;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void replace$ui_release() {
        mo334placeAtf8xVGno(this.position, this.zIndex, this.layerBlock);
    }

    public final void setMeasureResult$ui_release(MeasureResult measureResult) {
        MeasureResult measureResult2 = this._measureResult;
        if (measureResult != measureResult2) {
            this._measureResult = measureResult;
            if (measureResult2 == null || measureResult.getWidth() != measureResult2.getWidth() || measureResult.getHeight() != measureResult2.getHeight()) {
                int width = measureResult.getWidth();
                int height = measureResult.getHeight();
                OwnedLayer ownedLayer = this.layer;
                if (ownedLayer != null) {
                    ownedLayer.mo384resizeozmzZPI(UnsignedKt.IntSize(width, height));
                } else {
                    NodeCoordinator nodeCoordinator = this.wrappedBy;
                    if (nodeCoordinator != null) {
                        nodeCoordinator.invalidateLayer();
                    }
                }
                LayoutNode layoutNode = this.layoutNode;
                Owner owner = layoutNode.owner;
                if (owner != null) {
                    ((AndroidComposeView) owner).onLayoutChange(layoutNode);
                }
                m343setMeasuredSizeozmzZPI(UnsignedKt.IntSize(width, height));
                UnsignedKt.m567toSizeozmzZPI(this.measuredSize);
                graphicsLayerScope.getClass();
                boolean zM670getIncludeSelfInTraversalH91voCI = Sui.m670getIncludeSelfInTraversalH91voCI(4);
                Modifier.Node tail = getTail();
                if (zM670getIncludeSelfInTraversalH91voCI || (tail = tail.parent) != null) {
                    for (Modifier.Node nodeHeadNode = headNode(zM670getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.aggregateChildKindSet & 4) != 0; nodeHeadNode = nodeHeadNode.child) {
                        if ((nodeHeadNode.kindSet & 4) != 0 && (nodeHeadNode instanceof DrawModifierNode)) {
                            ((DrawModifierNode) nodeHeadNode).onMeasureResultChanged();
                        }
                        if (nodeHeadNode == tail) {
                            break;
                        }
                    }
                }
            }
            LinkedHashMap linkedHashMap = this.oldAlignmentLines;
            if ((!(linkedHashMap == null || linkedHashMap.isEmpty()) || (!measureResult.getAlignmentLines().isEmpty())) && !UnsignedKt.areEqual(measureResult.getAlignmentLines(), this.oldAlignmentLines)) {
                ((LayoutNodeLayoutDelegate.MeasurePassDelegate) getAlignmentLinesOwner()).alignmentLines.onAlignmentsChanged();
                LinkedHashMap linkedHashMap2 = this.oldAlignmentLines;
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                    this.oldAlignmentLines = linkedHashMap2;
                }
                linkedHashMap2.clear();
                linkedHashMap2.putAll(measureResult.getAlignmentLines());
            }
        }
    }

    /* JADX INFO: renamed from: speculativeHit-JHbHoSQ, reason: not valid java name */
    public final void m376speculativeHitJHbHoSQ(DelegatableNode delegatableNode, HitTestSource hitTestSource, long j, HitTestResult hitTestResult, boolean z, boolean z2, float f) {
        if (delegatableNode == null) {
            mo352hitTestChildYqVAtuI(hitTestSource, j, hitTestResult, z, z2);
            return;
        }
        TlsVersion.Companion companion = (TlsVersion.Companion) hitTestSource;
        switch (companion.$r8$classId) {
            case 0:
                break;
            default:
                break;
        }
        m376speculativeHitJHbHoSQ(Sui.m664access$nextUncheckedUntilhw7D004(delegatableNode, companion.m596entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, z, z2, f);
    }

    /* JADX INFO: renamed from: toParentPosition-MK-Hz9U, reason: not valid java name */
    public final long m377toParentPositionMKHz9U(long j) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            j = ownedLayer.mo382mapOffset8S9VItk(j, false);
        }
        long j2 = this.position;
        float fM203getXimpl = Offset.m203getXimpl(j);
        int i = IntOffset.$r8$clinit;
        return ActualKt.Offset(fM203getXimpl + ((int) (j2 >> 32)), Offset.m204getYimpl(j) + IntOffset.m464getYimpl(j2));
    }

    public final void updateLayerParameters() {
        NodeCoordinator nodeCoordinator;
        LayoutNode layoutNode;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope;
        OwnedLayer ownedLayer = this.layer;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope2 = graphicsLayerScope;
        LayoutNode layoutNode2 = this.layoutNode;
        if (ownedLayer != null) {
            Function1 function1 = this.layerBlock;
            if (function1 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            reusableGraphicsLayerScope2.scaleX = 1.0f;
            reusableGraphicsLayerScope2.scaleY = 1.0f;
            reusableGraphicsLayerScope2.alpha = 1.0f;
            reusableGraphicsLayerScope2.translationX = 0.0f;
            reusableGraphicsLayerScope2.translationY = 0.0f;
            reusableGraphicsLayerScope2.shadowElevation = 0.0f;
            long j = GraphicsLayerScopeKt.DefaultShadowColor;
            reusableGraphicsLayerScope2.ambientShadowColor = j;
            reusableGraphicsLayerScope2.spotShadowColor = j;
            reusableGraphicsLayerScope2.rotationX = 0.0f;
            reusableGraphicsLayerScope2.rotationY = 0.0f;
            reusableGraphicsLayerScope2.rotationZ = 0.0f;
            reusableGraphicsLayerScope2.cameraDistance = 8.0f;
            reusableGraphicsLayerScope2.transformOrigin = TransformOrigin.Center;
            reusableGraphicsLayerScope2.shape = Matrix.RectangleShape;
            reusableGraphicsLayerScope2.clip = false;
            reusableGraphicsLayerScope2.compositingStrategy = 0;
            int i = Size.$r8$clinit;
            reusableGraphicsLayerScope2.graphicsDensity = layoutNode2.density;
            UnsignedKt.m567toSizeozmzZPI(this.measuredSize);
            Sui.requireOwner(layoutNode2).getSnapshotObserver().observeReads$ui_release(this, AndroidComposeView$semanticsModifier$1.INSTANCE$6, new C00361(i, function1));
            LayerPositionalProperties layerPositionalProperties = this.layerPositionalProperties;
            if (layerPositionalProperties == null) {
                layerPositionalProperties = new LayerPositionalProperties();
                this.layerPositionalProperties = layerPositionalProperties;
            }
            LayerPositionalProperties layerPositionalProperties2 = layerPositionalProperties;
            float f = reusableGraphicsLayerScope2.scaleX;
            layerPositionalProperties2.scaleX = f;
            float f2 = reusableGraphicsLayerScope2.scaleY;
            layerPositionalProperties2.scaleY = f2;
            float f3 = reusableGraphicsLayerScope2.translationX;
            layerPositionalProperties2.translationX = f3;
            float f4 = reusableGraphicsLayerScope2.translationY;
            layerPositionalProperties2.translationY = f4;
            float f5 = reusableGraphicsLayerScope2.rotationX;
            layerPositionalProperties2.rotationX = f5;
            float f6 = reusableGraphicsLayerScope2.rotationY;
            layerPositionalProperties2.rotationY = f6;
            float f7 = reusableGraphicsLayerScope2.rotationZ;
            layerPositionalProperties2.rotationZ = f7;
            float f8 = reusableGraphicsLayerScope2.cameraDistance;
            layerPositionalProperties2.cameraDistance = f8;
            long j2 = reusableGraphicsLayerScope2.transformOrigin;
            layerPositionalProperties2.transformOrigin = j2;
            reusableGraphicsLayerScope = reusableGraphicsLayerScope2;
            layoutNode = layoutNode2;
            ownedLayer.mo385updateLayerPropertiesdDxrwY(f, f2, reusableGraphicsLayerScope2.alpha, f3, f4, reusableGraphicsLayerScope2.shadowElevation, f5, f6, f7, f8, j2, reusableGraphicsLayerScope2.shape, reusableGraphicsLayerScope2.clip, reusableGraphicsLayerScope2.ambientShadowColor, reusableGraphicsLayerScope2.spotShadowColor, reusableGraphicsLayerScope.compositingStrategy, layoutNode2.layoutDirection, layoutNode2.density);
            nodeCoordinator = this;
            nodeCoordinator.isClipping = reusableGraphicsLayerScope.clip;
        } else {
            nodeCoordinator = this;
            layoutNode = layoutNode2;
            reusableGraphicsLayerScope = reusableGraphicsLayerScope2;
            if ((nodeCoordinator.layerBlock == null ? 1 : 0) == 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        nodeCoordinator.lastLayerAlpha = reusableGraphicsLayerScope.alpha;
        LayoutNode layoutNode3 = layoutNode;
        Owner owner = layoutNode3.owner;
        if (owner != null) {
            ((AndroidComposeView) owner).onLayoutChange(layoutNode3);
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U */
    public final long mo339windowToLocalMKHz9U(long j) {
        if (!isAttached()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutKt.findRootCoordinates(this);
        AndroidComposeView androidComposeView = (AndroidComposeView) Sui.requireOwner(this.layoutNode);
        androidComposeView.recalculateWindowPosition();
        return mo336localPositionOfR5De75A(layoutCoordinatesFindRootCoordinates, Offset.m205minusMKHz9U(Matrix.m269mapMKHz9U(androidComposeView.windowToViewMatrix, j), layoutCoordinatesFindRootCoordinates.mo337localToRootMKHz9U(Offset.Zero)));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX INFO: renamed from: withinLayerBounds-k-4lQ0M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m378withinLayerBoundsk4lQ0M(long r5) {
        /*
            r4 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m203getXimpl(r5)
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L14
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L14
            r0 = r2
            goto L15
        L14:
            r0 = r3
        L15:
            if (r0 == 0) goto L2e
            float r0 = androidx.compose.ui.geometry.Offset.m204getYimpl(r5)
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L29
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r3
        L2a:
            if (r0 == 0) goto L2e
            r0 = r2
            goto L2f
        L2e:
            r0 = r3
        L2f:
            if (r0 != 0) goto L32
            return r3
        L32:
            androidx.compose.ui.node.OwnedLayer r0 = r4.layer
            if (r0 == 0) goto L42
            boolean r1 = r4.isClipping
            if (r1 == 0) goto L42
            boolean r5 = r0.mo381isInLayerk4lQ0M(r5)
            if (r5 == 0) goto L41
            goto L42
        L41:
            r2 = r3
        L42:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.m378withinLayerBoundsk4lQ0M(long):boolean");
    }

    /* JADX INFO: renamed from: androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1, reason: invalid class name and case insensitive filesystem */
    public final class C00361 extends Lambda implements Function0 {
        public final /* synthetic */ Function1 $layerBlock;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C00361(int i, Function1 function1) {
            super(0);
            this.$r8$classId = i;
            this.$layerBlock = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Object invoke() {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    m380invoke();
                    break;
                case 1:
                    m380invoke();
                    break;
                case 2:
                    m380invoke();
                    break;
                case 3:
                    m380invoke();
                    break;
                case 4:
                    m380invoke();
                    break;
                case 5:
                    m380invoke();
                    break;
                case 6:
                    m380invoke();
                    break;
                case 7:
                    m380invoke();
                    break;
                case 8:
                    m380invoke();
                    break;
                case 9:
                    m380invoke();
                    break;
                case 10:
                    m380invoke();
                    break;
                case 11:
                    m380invoke();
                    break;
                default:
                    m380invoke();
                    break;
            }
            return unit;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m380invoke() {
            int i = this.$r8$classId;
            Function1 function1 = this.$layerBlock;
            switch (i) {
                case 0:
                    function1.invoke(NodeCoordinator.graphicsLayerScope);
                    break;
                case 1:
                    function1.invoke(BasicAction.Store);
                    break;
                case 2:
                    function1.invoke(BasicAction.OpenConfig);
                    break;
                case 3:
                    function1.invoke(BasicAction.UploadConfig);
                    break;
                case 4:
                    function1.invoke(BasicAction.UpdateConfig);
                    break;
                case 5:
                    function1.invoke(BasicAction.EditAutoUpdate);
                    break;
                case 6:
                    function1.invoke(BasicAction.ManageProviders);
                    break;
                case 7:
                    function1.invoke(Category.Launching);
                    break;
                case 8:
                    function1.invoke(Category.App);
                    break;
                case 9:
                    function1.invoke(Category.Inbounds);
                    break;
                case 10:
                    function1.invoke(Category.Profiles);
                    break;
                case 11:
                    function1.invoke(Category.Network);
                    break;
                default:
                    function1.invoke(Category.Help);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.node.NodeCoordinator$invoke$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function0 {
        public final /* synthetic */ Object $canvas;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, int i, Object obj2) {
            super(0);
            this.$r8$classId = i;
            this.this$0 = obj;
            this.$canvas = obj2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:115:0x01ce  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke() {
            /*
                Method dump skipped, instruction units count: 610
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.AnonymousClass1.invoke():java.lang.Object");
        }

        public final Boolean invoke$1() {
            int i = this.$r8$classId;
            Object obj = this.$canvas;
            Object obj2 = this.this$0;
            switch (i) {
                case 1:
                    return Boolean.valueOf(((Boolean) ((MutableState) obj2).getValue()).booleanValue() || ((Boolean) ((Function0) obj).invoke()).booleanValue());
                default:
                    ((FocusRequester) obj2).findFocusTarget$ui_release(FocusProperties$exit$1.INSTANCE$18);
                    return Boolean.valueOf(FocusableKt$focusable$2.invoke$lambda$2((MutableState) obj));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [kotlinx.serialization.descriptors.SerialDescriptor] */
        /* JADX WARN: Type inference failed for: r0v3, types: [kotlinx.serialization.descriptors.SerialDescriptor] */
        /* JADX WARN: Type inference failed for: r0v4, types: [kotlinx.serialization.internal.EnumDescriptor, kotlinx.serialization.internal.PluginGeneratedSerialDescriptor] */
        @Override // kotlin.jvm.functions.Function0
        public final SerialDescriptor invoke() {
            int i = this.$r8$classId;
            Object obj = this.$canvas;
            int i2 = 0;
            Object obj2 = this.this$0;
            switch (i) {
                case 27:
                    return Sui.buildSerialDescriptor((String) obj2, PolymorphicKind.OPEN.INSTANCE$1, new SerialDescriptor[0], new SealedClassSerializer$descriptor$2$1((SealedClassSerializer) obj, i2));
                default:
                    EnumSerializer enumSerializer = (EnumSerializer) obj2;
                    ?? enumDescriptor = (SerialDescriptor) enumSerializer.overriddenDescriptor;
                    if (enumDescriptor == 0) {
                        Enum[] enumArr = (Enum[]) enumSerializer.values;
                        enumDescriptor = new EnumDescriptor((String) obj, enumArr.length);
                        for (Enum r0 : enumArr) {
                            enumDescriptor.addElement(r0.name(), false);
                        }
                    }
                    return enumDescriptor;
            }
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m379invoke() {
            RecomposeScopeImpl recomposeScopeImpl;
            CompositionImpl compositionImpl;
            String str;
            Function1 function1;
            Object uRLSpec;
            int i = 8;
            int i2 = 0;
            switch (this.$r8$classId) {
                case 0:
                    ((NodeCoordinator) this.this$0).drawContainedDrawModifiers((Canvas) this.$canvas);
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                default:
                    ((ContentResolver) this.this$0).unregisterContentObserver((ContentsKt$subscribe$1$observer$1) this.$canvas);
                    return;
                case 5:
                    TextFieldValue textFieldValue = (TextFieldValue) this.this$0;
                    long j = textFieldValue.selection;
                    MutableState mutableState = (MutableState) this.$canvas;
                    if (TextRange.m425equalsimpl0(j, ((TextFieldValue) mutableState.getValue()).selection) && UnsignedKt.areEqual(textFieldValue.composition, ((TextFieldValue) mutableState.getValue()).composition)) {
                        return;
                    }
                    mutableState.setValue(textFieldValue);
                    return;
                case 7:
                    SnackbarHostState.SnackbarDataImpl snackbarDataImpl = (SnackbarHostState.SnackbarDataImpl) this.this$0;
                    FadeInFadeOutState fadeInFadeOutState = (FadeInFadeOutState) this.$canvas;
                    if (UnsignedKt.areEqual(snackbarDataImpl, fadeInFadeOutState.current)) {
                        return;
                    }
                    CollectionsKt__ReversedViewsKt.removeAll(fadeInFadeOutState.items, new SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1(snackbarDataImpl, 1));
                    RecomposeScope recomposeScope = fadeInFadeOutState.scope;
                    if (recomposeScope == null || (compositionImpl = (recomposeScopeImpl = (RecomposeScopeImpl) recomposeScope).composition) == null) {
                        return;
                    }
                    compositionImpl.invalidate$enumunboxing$(recomposeScopeImpl, null);
                    return;
                case 8:
                    ComposerImpl composerImpl = (ComposerImpl) this.this$0;
                    MovableContentStateReference movableContentStateReference = (MovableContentStateReference) this.$canvas;
                    movableContentStateReference.getClass();
                    movableContentStateReference.getClass();
                    movableContentStateReference.getClass();
                    ComposerImpl.access$invokeMovableContentLambda(composerImpl, null, null);
                    return;
                case 9:
                    IdentityArraySet identityArraySet = (IdentityArraySet) this.this$0;
                    ControlledComposition controlledComposition = (ControlledComposition) this.$canvas;
                    int i3 = identityArraySet.size;
                    while (i2 < i3) {
                        ((CompositionImpl) controlledComposition).recordWriteOf(identityArraySet.get(i2));
                        i2++;
                    }
                    return;
                case 10:
                    Alignment.Companion.observe(((SnapshotStateObserver) this.this$0).readObserver, (Function0) this.$canvas);
                    return;
                case 11:
                    ((Ref$ObjectRef) this.this$0).element = ((FocusTargetModifierNode) this.$canvas).fetchFocusProperties$ui_release();
                    return;
                case 12:
                    DrawContentCacheModifier drawContentCacheModifier = (DrawContentCacheModifier) ((Modifier.Element) this.this$0);
                    BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) this.$canvas;
                    CacheDrawScope cacheDrawScope = drawContentCacheModifier.cacheDrawScope;
                    cacheDrawScope.cacheParams = backwardsCompatNode;
                    cacheDrawScope.drawResult = null;
                    drawContentCacheModifier.onBuildDrawCache.invoke(cacheDrawScope);
                    if (cacheDrawScope.drawResult == null) {
                        throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?".toString());
                    }
                    return;
                case 13:
                    ProvidersViewModel providersViewModel = (ProvidersViewModel) ((State) this.$canvas).getValue();
                    Providers$Provider providers$Provider = (Providers$Provider) this.this$0;
                    Providers$Type providers$Type = providers$Provider.type;
                    String str2 = providers$Provider.name;
                    providersViewModel.getClass();
                    Sui.launch$default(providersViewModel, null, 0, new ProvidersViewModel$update$1(providersViewModel, providers$Type, str2, null), 3);
                    return;
                case 14:
                    ViewModel viewModel = (ViewModel) this.this$0;
                    General.Config.Mode mode = (General.Config.Mode) this.$canvas;
                    viewModel.getClass();
                    Sui.launch$default(viewModel, null, 0, new ViewModel$patchMode$1(viewModel, mode, null), 3);
                    return;
                case 15:
                    CreationState creationState = (CreationState) ((MutableState) this.this$0).getValue();
                    boolean z = creationState instanceof CreationState.File;
                    Object obj = this.$canvas;
                    if (z) {
                        ShellFile shellFile = (ShellFile) ((CreationState.File) creationState).file$delegate.getValue();
                        if (shellFile == null) {
                            return;
                        }
                        function1 = (Function1) obj;
                        uRLSpec = new CreateSpec.FileSpec(shellFile);
                    } else {
                        if (!(creationState instanceof CreationState.HTTP) || (str = (String) ((CreationState.HTTP) creationState).url$delegate.getValue()) == null) {
                            return;
                        }
                        function1 = (Function1) obj;
                        uRLSpec = new CreateSpec.URLSpec(str);
                    }
                    function1.invoke(uRLSpec);
                    return;
                case 16:
                    Function1 function12 = (Function1) this.this$0;
                    AutoUpdateState autoUpdateState = (AutoUpdateState) this.$canvas;
                    function12.invoke(new AutoUpdateExpr(autoUpdateState.getMode(), (String) autoUpdateState.innerExpr$delegate.getValue()));
                    return;
                case 17:
                    AutoUpdateState autoUpdateState2 = (AutoUpdateState) this.this$0;
                    autoUpdateState2.mode$delegate.setValue((AutoUpdateExpr.Mode) this.$canvas);
                    autoUpdateState2.innerExpr$delegate.setValue("");
                    return;
                case 18:
                    ((Function1) this.this$0).invoke((Sessions$ProviderDescriptor) this.$canvas);
                    return;
                case 19:
                    ((Function1) this.this$0).invoke((DataViewModel.Group) this.$canvas);
                    return;
                case 20:
                    UIViewModel uIViewModel = (UIViewModel) this.this$0;
                    DataViewModel.Proxy proxy = (DataViewModel.Proxy) this.$canvas;
                    uIViewModel.getClass();
                    UrlTestKey$Proxy urlTestKey$Proxy = new UrlTestKey$Proxy(proxy.provider.name, proxy.name);
                    UIViewModel.AnonymousClass1 anonymousClass1HoldUrlTesting = uIViewModel.holdUrlTesting(urlTestKey$Proxy);
                    if (anonymousClass1HoldUrlTesting != null) {
                        Sui.launch$default(uIViewModel, null, 0, uIViewModel.new AnonymousClass2(urlTestKey$Proxy, anonymousClass1HoldUrlTesting, proxy, null), 3);
                        return;
                    }
                    return;
                case 21:
                    boolean zInvoke$lambda$0$1 = AppKt$AppProperties$1.invoke$lambda$0$1((State) this.$canvas);
                    com.github.kr328.clash.app.main.settings.ViewModel viewModel2 = (com.github.kr328.clash.app.main.settings.ViewModel) this.this$0;
                    viewModel2.getClass();
                    if (zInvoke$lambda$0$1) {
                        Sui.launch$default(viewModel2, null, 0, new ViewModel$uninstallRunAs$1(viewModel2, null), 3);
                        return;
                    } else {
                        Sui.launch$default(viewModel2, null, 0, new ViewModel$installRunAs$1(viewModel2, null), 3);
                        return;
                    }
                case 22:
                    StoreProvider storeProvider = (StoreProvider) this.this$0;
                    Property$asStateFlow$1$collect$2$1$listener$1 property$asStateFlow$1$collect$2$1$listener$1 = (Property$asStateFlow$1$collect$2$1$listener$1) this.$canvas;
                    Store store = (Store) storeProvider;
                    synchronized (store.listeners) {
                        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) store.listeners.remove(property$asStateFlow$1$collect$2$1$listener$1);
                        if (onSharedPreferenceChangeListener != null) {
                            store.sp.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                        }
                        break;
                    }
                    return;
                case 23:
                    ((ConnectivityManager) this.this$0).unregisterNetworkCallback((NetworkObserver$preferNetwork$1$callback$1) this.$canvas);
                    return;
                case 24:
                    Reader inputStreamReader = new InputStreamReader(((Process) this.this$0).getInputStream(), Charsets.UTF_8);
                    AppKt$App$1$1 appKt$App$1$1 = new AppKt$App$1$1(i, inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                    Sequence<String> generatorSequence = new GeneratorSequence(appKt$App$1$1, new SequencesKt__SequencesKt$generateSequence$1(appKt$App$1$1, i2));
                    if (!(generatorSequence instanceof ConstrainedOnceSequence)) {
                        generatorSequence = new ConstrainedOnceSequence(generatorSequence);
                    }
                    Channel channel = (Channel) this.$canvas;
                    for (String str3 : generatorSequence) {
                        if (str3.startsWith("[") && str3.endsWith("]")) {
                            List listSplit$default = StringsKt__StringsKt.split$default(StringsKt__StringsKt.removeSurrounding(str3, "[", "]"), new String[]{","}, 0, 6);
                            if (listSplit$default.size() >= 9) {
                                String str4 = (String) listSplit$default.get(listSplit$default.size() - 4);
                                if (UnsignedKt.areEqual(str4, "android.intent.action.SCREEN_ON") || UnsignedKt.areEqual(str4, "android.intent.action.SCREEN_OFF")) {
                                    Utf8.trySendBlocking(channel, Unit.INSTANCE);
                                }
                            }
                        }
                    }
                    return;
                case 25:
                    try {
                        Sui.copyTo$default((ParcelFileDescriptor.AutoCloseInputStream) this.this$0, (OutputStream) this.$canvas);
                        Logger.debug$default("BugReport", "Command redirect exited", null, null, 12);
                        return;
                    } catch (Exception e) {
                        Logger.warn$default("BugReport", "Read shizuku failed", e, null, 8);
                        return;
                    }
            }
        }
    }
}
