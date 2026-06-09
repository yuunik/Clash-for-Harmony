package androidx.compose.runtime;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.os.Trace;
import android.util.SparseArray;
import androidx.compose.foundation.ClipScrollableContainerKt;
import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.MinimumTouchTargetModifier;
import androidx.compose.material3.TouchTargetKt;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt$drawWithCache$2;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.internal.JsonPath;
import okhttp3.ConnectionPool;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl implements Composer {
    public final Set abandonSet;
    public final Applier applier;
    public List changes;
    public int childrenComposing;
    public final ControlledComposition composition;
    public int compositionToken;
    public int compoundKeyHash;
    public ArrayList deferredChanges;
    public final Stack downNodes;
    public boolean forceRecomposeScopes;
    public int groupNodeCount;
    public boolean implicitRootStart;
    public Anchor insertAnchor;
    public final ArrayList insertFixups;
    public SlotTable insertTable;
    public final Stack insertUpFixups;
    public boolean inserting;
    public final Stack invalidateStack;
    public boolean isComposing;
    public final List lateChanges;
    public int[] nodeCountOverrides;
    public HashMap nodeCountVirtualOverrides;
    public boolean nodeExpected;
    public int nodeIndex;
    public final CompositionContext parentContext;
    public Pending pending;
    public int pendingUps;
    public int previousCount;
    public int previousMoveFrom;
    public int previousMoveTo;
    public int previousRemove;
    public PersistentMap providerCache;
    public boolean providersInvalid;
    public SlotReader reader;
    public boolean reusing;
    public final SlotTable slotTable;
    public boolean startedGroup;
    public final IntStack startedGroups;
    public SlotWriter writer;
    public boolean writerHasAProvider;
    public int writersReaderDelta;
    public final Stack pendingStack = new Stack();
    public final IntStack nodeIndexStack = new IntStack();
    public final IntStack groupNodeCountStack = new IntStack();
    public final ArrayList invalidations = new ArrayList();
    public final IntStack entersStack = new IntStack();
    public PersistentMap parentProvider = PersistentHashMap.EMPTY;
    public final ConnectionPool providerUpdates = new ConnectionPool(new SparseArray(10));
    public final IntStack providersInvalidStack = new IntStack();
    public int reusingGroup = -1;

    public final class CompositionContextHolder implements RememberObserver {
        public final CompositionContextImpl ref;

        public CompositionContextHolder(CompositionContextImpl compositionContextImpl) {
            this.ref = compositionContextImpl;
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onAbandoned() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onForgotten() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onRemembered() {
        }
    }

    public final class CompositionContextImpl extends CompositionContext {
        public final boolean collectingParameterInformation;
        public final LinkedHashSet composers = new LinkedHashSet();
        public final ParcelableSnapshotMutableState compositionLocalScope$delegate = _UtilKt.mutableStateOf$default(PersistentHashMap.EMPTY);
        public final int compoundHashKey;
        public HashSet inspectionTables;

        public CompositionContextImpl(int i, boolean z) {
            this.compoundHashKey = i;
            this.collectingParameterInformation = z;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void composeInitial$runtime_release(ControlledComposition controlledComposition, ComposableLambdaImpl composableLambdaImpl) {
            ComposerImpl.this.parentContext.composeInitial$runtime_release(controlledComposition, composableLambdaImpl);
        }

        public final void dispose() {
            LinkedHashSet<ComposerImpl> linkedHashSet = this.composers;
            if (!linkedHashSet.isEmpty()) {
                HashSet hashSet = this.inspectionTables;
                if (hashSet != null) {
                    for (ComposerImpl composerImpl : linkedHashSet) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            ((Set) it.next()).remove(composerImpl.slotTable);
                        }
                    }
                }
                linkedHashSet.clear();
            }
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void doneComposing$runtime_release() {
            ComposerImpl composerImpl = ComposerImpl.this;
            composerImpl.childrenComposing--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingParameterInformation$runtime_release() {
            return this.collectingParameterInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final PersistentMap getCompositionLocalScope$runtime_release() {
            return (PersistentMap) this.compositionLocalScope$delegate.getValue();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final int getCompoundHashKey$runtime_release() {
            return this.compoundHashKey;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final CoroutineContext getEffectCoroutineContext$runtime_release() {
            return ComposerImpl.this.parentContext.getEffectCoroutineContext$runtime_release();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void invalidate$runtime_release(ControlledComposition controlledComposition) {
            ComposerImpl composerImpl = ComposerImpl.this;
            composerImpl.parentContext.invalidate$runtime_release(composerImpl.composition);
            composerImpl.parentContext.invalidate$runtime_release(controlledComposition);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void movableContentStateReleased$runtime_release(MovableContentStateReference movableContentStateReference, MovableContentState movableContentState) {
            ComposerImpl.this.parentContext.movableContentStateReleased$runtime_release(movableContentStateReference, movableContentState);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MovableContentState movableContentStateResolve$runtime_release(MovableContentStateReference movableContentStateReference) {
            return ComposerImpl.this.parentContext.movableContentStateResolve$runtime_release(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void recordInspectionTable$runtime_release(Set set) {
            HashSet hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void registerComposer$runtime_release(ComposerImpl composerImpl) {
            this.composers.add(composerImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void startComposing$runtime_release() {
            ComposerImpl.this.childrenComposing++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposer$runtime_release(Composer composer) {
            HashSet hashSet = this.inspectionTables;
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(((ComposerImpl) composer).slotTable);
                }
            }
            LinkedHashSet linkedHashSet = this.composers;
            Utf8.asMutableCollection(linkedHashSet);
            linkedHashSet.remove(composer);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposition$runtime_release(ControlledComposition controlledComposition) {
            ComposerImpl.this.parentContext.unregisterComposition$runtime_release(controlledComposition);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.ComposerImpl$createNode$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function3 {
        public final /* synthetic */ Object $factory;
        public final /* synthetic */ Object $groupAnchor;
        public final /* synthetic */ int $insertIndex;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(int i, int i2, Object obj, Function function) {
            super(3);
            this.$r8$classId = i2;
            this.$factory = function;
            this.$insertIndex = i;
            this.$groupAnchor = obj;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x01d4  */
        @Override // kotlin.jvm.functions.Function3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r43, java.lang.Object r44, java.lang.Object r45) {
            /*
                Method dump skipped, instruction units count: 546
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.AnonymousClass2.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, int i, int i2) {
            super(3);
            this.$r8$classId = i2;
            this.$factory = obj;
            this.$groupAnchor = obj2;
            this.$insertIndex = i;
        }
    }

    public ComposerImpl(AbstractApplier abstractApplier, CompositionContext compositionContext, SlotTable slotTable, HashSet hashSet, ArrayList arrayList, ArrayList arrayList2, ControlledComposition controlledComposition) {
        this.applier = abstractApplier;
        this.parentContext = compositionContext;
        this.slotTable = slotTable;
        this.abandonSet = hashSet;
        this.changes = arrayList;
        this.lateChanges = arrayList2;
        this.composition = controlledComposition;
        SnapshotKt.currentSnapshot();
        this.invalidateStack = new Stack();
        SlotReader slotReaderOpenReader = slotTable.openReader();
        slotReaderOpenReader.close();
        this.reader = slotReaderOpenReader;
        SlotTable slotTable2 = new SlotTable();
        this.insertTable = slotTable2;
        SlotWriter slotWriterOpenWriter = slotTable2.openWriter();
        slotWriterOpenWriter.close();
        this.writer = slotWriterOpenWriter;
        SlotReader slotReaderOpenReader2 = this.insertTable.openReader();
        try {
            Anchor anchor = slotReaderOpenReader2.anchor(0);
            slotReaderOpenReader2.close();
            this.insertAnchor = anchor;
            this.insertFixups = new ArrayList();
            this.downNodes = new Stack();
            this.implicitRootStart = true;
            this.startedGroups = new IntStack();
            this.insertUpFixups = new Stack();
            this.previousRemove = -1;
            this.previousMoveFrom = -1;
            this.previousMoveTo = -1;
        } catch (Throwable th) {
            slotReaderOpenReader2.close();
            throw th;
        }
    }

    public static final void access$invokeMovableContentLambda(ComposerImpl composerImpl, PersistentMap persistentMap, Object obj) {
        Object obj2 = null;
        composerImpl.m162startBaiHCIY(null, 126665345, null, 0);
        composerImpl.changed(obj);
        int i = composerImpl.compoundKeyHash;
        try {
            composerImpl.compoundKeyHash = 126665345;
            if (composerImpl.inserting) {
                SlotWriter.markGroup$default(composerImpl.writer);
            }
            boolean z = (composerImpl.inserting || UnsignedKt.areEqual(composerImpl.reader.getGroupAux(), persistentMap)) ? false : true;
            if (z) {
                ((SparseArray) composerImpl.providerUpdates.delegate).put(composerImpl.reader.currentGroup, persistentMap);
            }
            composerImpl.m162startBaiHCIY(Utf8.compositionLocalMap, 202, persistentMap, 0);
            boolean z2 = composerImpl.inserting;
            boolean z3 = composerImpl.providersInvalid;
            composerImpl.providersInvalid = z;
            ComposableLambdaImpl composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(new VectorPainter$composeVector$1(obj2, 7, obj), true, 694380496);
            Utf8.beforeCheckcastToFunctionOfArity(2, composableLambdaImplComposableLambdaInstance);
            composableLambdaImplComposableLambdaInstance.invoke(composerImpl, 1);
            composerImpl.providersInvalid = z3;
        } finally {
            composerImpl.end(false);
            composerImpl.compoundKeyHash = i;
            composerImpl.end(false);
        }
    }

    public static final void insertMovableContentGuarded$positionToParentOf(SlotWriter slotWriter, Applier applier, int i) {
        while (true) {
            int i2 = slotWriter.parent;
            if ((i > i2 && i < slotWriter.currentGroupEnd) || (i2 == 0 && i == 0)) {
                return;
            }
            slotWriter.skipToGroupEnd();
            if (slotWriter.isNode(slotWriter.parent)) {
                applier.up();
            }
            slotWriter.endGroup();
        }
    }

    public static final int reportFreeMovableContent$reportGroup(ComposerImpl composerImpl, int i, boolean z, int i2) {
        SlotReader slotReader = composerImpl.reader;
        int[] iArr = slotReader.groups;
        int i3 = i * 5;
        if ((iArr[i3 + 1] & 134217728) != 0) {
            int i4 = iArr[i3];
            Object objObjectKey = slotReader.objectKey(iArr, i);
            if (i4 == 206 && UnsignedKt.areEqual(objObjectKey, Utf8.reference)) {
                Object objGroupGet = composerImpl.reader.groupGet(i, 0);
                CompositionContextHolder compositionContextHolder = objGroupGet instanceof CompositionContextHolder ? (CompositionContextHolder) objGroupGet : null;
                if (compositionContextHolder != null) {
                    for (ComposerImpl composerImpl2 : compositionContextHolder.ref.composers) {
                        SlotTable slotTable = composerImpl2.slotTable;
                        if (slotTable.groupsSize > 0 && _UtilKt.access$containsMark(slotTable.groups, 0)) {
                            ArrayList arrayList = new ArrayList();
                            composerImpl2.deferredChanges = arrayList;
                            SlotReader slotReaderOpenReader = slotTable.openReader();
                            try {
                                composerImpl2.reader = slotReaderOpenReader;
                                List list = composerImpl2.changes;
                                try {
                                    composerImpl2.changes = arrayList;
                                    composerImpl2.reportFreeMovableContent(0);
                                    composerImpl2.realizeUps();
                                    if (composerImpl2.startedGroup) {
                                        composerImpl2.record(C00342.INSTANCE$23);
                                        if (composerImpl2.startedGroup) {
                                            composerImpl2.recordSlotTableOperation(false, C00342.INSTANCE$20);
                                            composerImpl2.startedGroup = false;
                                        }
                                    }
                                    composerImpl2.changes = list;
                                } catch (Throwable th) {
                                    composerImpl2.changes = list;
                                    throw th;
                                }
                            } finally {
                                slotReaderOpenReader.close();
                            }
                        }
                    }
                }
            }
        } else if (_UtilKt.access$containsMark(iArr, i)) {
            int iGroupSize = composerImpl.reader.groupSize(i) + i;
            int iGroupSize2 = i + 1;
            int iReportFreeMovableContent$reportGroup = 0;
            while (iGroupSize2 < iGroupSize) {
                boolean zIsNode = composerImpl.reader.isNode(iGroupSize2);
                if (zIsNode) {
                    composerImpl.realizeMovement();
                    composerImpl.downNodes.push(composerImpl.reader.node(iGroupSize2));
                }
                iReportFreeMovableContent$reportGroup += reportFreeMovableContent$reportGroup(composerImpl, iGroupSize2, zIsNode || z, zIsNode ? 0 : i2 + iReportFreeMovableContent$reportGroup);
                if (zIsNode) {
                    composerImpl.realizeMovement();
                    composerImpl.recordUp();
                }
                iGroupSize2 += composerImpl.reader.groupSize(iGroupSize2);
            }
            return iReportFreeMovableContent$reportGroup;
        }
        return composerImpl.reader.nodeCount(i);
    }

    public static Object resolveCompositionLocal(ProvidableCompositionLocal providableCompositionLocal, PersistentMap persistentMap) {
        if (!((PersistentHashMap) persistentMap).containsKey(providableCompositionLocal)) {
            return providableCompositionLocal.defaultValueHolder.getValue();
        }
        State state = (State) ((PersistentHashMap) persistentMap).get(providableCompositionLocal);
        if (state != null) {
            return state.getValue();
        }
        return null;
    }

    public final void abortRoot() {
        cleanUpCompose();
        this.pendingStack.backing.clear();
        this.nodeIndexStack.tos = 0;
        this.groupNodeCountStack.tos = 0;
        this.entersStack.tos = 0;
        this.providersInvalidStack.tos = 0;
        ((SparseArray) this.providerUpdates.delegate).clear();
        SlotReader slotReader = this.reader;
        if (!slotReader.closed) {
            slotReader.close();
        }
        SlotWriter slotWriter = this.writer;
        if (!slotWriter.closed) {
            slotWriter.close();
        }
        Utf8.runtimeCheck(this.writer.closed);
        SlotTable slotTable = new SlotTable();
        this.insertTable = slotTable;
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        slotWriterOpenWriter.close();
        this.writer = slotWriterOpenWriter;
        this.compoundKeyHash = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
    }

    public final boolean changed(float f) {
        Object objNextSlot = nextSlot();
        if (objNextSlot instanceof Float) {
            if (f == ((Number) objNextSlot).floatValue()) {
                return false;
            }
        }
        updateValue(Float.valueOf(f));
        return true;
    }

    public final boolean changedInstance(Object obj) {
        if (nextSlot() == obj) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final void cleanUpCompose() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.writersReaderDelta = 0;
        this.compoundKeyHash = 0;
        this.nodeExpected = false;
        this.startedGroup = false;
        this.startedGroups.tos = 0;
        this.invalidateStack.backing.clear();
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[PHI: r0
  0x003e: PHI (r0v4 java.lang.Object) = (r0v1 java.lang.Object), (r0v5 java.lang.Object) binds: [B:19:0x003b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int compoundKeyOf(int r6, int r7, int r8) {
        /*
            r5 = this;
            if (r6 != r7) goto L3
            goto L5a
        L3:
            androidx.compose.runtime.SlotReader r0 = r5.reader
            int[] r1 = r0.groups
            int r2 = r6 * 5
            int r3 = r2 + 1
            r3 = r1[r3]
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            r3 = r3 & r4
            r4 = 0
            if (r3 == 0) goto L15
            r3 = 1
            goto L16
        L15:
            r3 = r4
        L16:
            if (r3 == 0) goto L29
            java.lang.Object r0 = r0.objectKey(r1, r6)
            if (r0 == 0) goto L42
            boolean r1 = r0 instanceof java.lang.Enum
            if (r1 == 0) goto L3e
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r4 = r0.ordinal()
            goto L42
        L29:
            r4 = r1[r2]
            r2 = 207(0xcf, float:2.9E-43)
            if (r4 != r2) goto L42
            java.lang.Object r0 = r0.aux(r1, r6)
            if (r0 == 0) goto L42
            _COROUTINE.ArtificialStackFrames r1 = androidx.compose.ui.Alignment.Companion.Empty
            boolean r1 = kotlin.UnsignedKt.areEqual(r0, r1)
            if (r1 == 0) goto L3e
            goto L42
        L3e:
            int r4 = r0.hashCode()
        L42:
            r0 = 126665345(0x78cc281, float:2.1179178E-34)
            if (r4 != r0) goto L49
            r8 = r4
            goto L5a
        L49:
            androidx.compose.runtime.SlotReader r0 = r5.reader
            int r6 = r0.parent(r6)
            int r6 = r5.compoundKeyOf(r6, r7, r8)
            r7 = 3
            int r6 = java.lang.Integer.rotateLeft(r6, r7)
            r8 = r6 ^ r4
        L5a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.compoundKeyOf(int, int, int):int");
    }

    public final Object consume(ProvidableCompositionLocal providableCompositionLocal) {
        return resolveCompositionLocal(providableCompositionLocal, currentCompositionLocalScope());
    }

    public final void createNode(Function0 function0) {
        if (!this.nodeExpected) {
            Utf8.composeRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
            throw null;
        }
        int i = 0;
        this.nodeExpected = false;
        if (!this.inserting) {
            Utf8.composeRuntimeError("createNode() can only be called when inserting".toString());
            throw null;
        }
        int i2 = this.nodeIndexStack.slots[r1.tos - 1];
        SlotWriter slotWriter = this.writer;
        Anchor anchor = slotWriter.anchor(slotWriter.parent);
        this.groupNodeCount++;
        this.insertFixups.add(new AnonymousClass2(function0, anchor, i2, i));
        this.insertUpFixups.push(new AnonymousClass3(i2, i, anchor));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083 A[ADDED_TO_REGION, LOOP:1: B:30:0x0083->B:39:0x00b5, LOOP_START, PHI: r0
  0x0083: PHI (r0v4 int) = (r0v2 int), (r0v5 int) binds: [B:29:0x0081, B:39:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap currentCompositionLocalScope() {
        /*
            r9 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r9.providerCache
            if (r0 == 0) goto L5
            return r0
        L5:
            androidx.compose.runtime.SlotReader r0 = r9.reader
            int r0 = r0.parent
            boolean r1 = r9.inserting
            androidx.compose.runtime.OpaqueKey r2 = okio.Utf8.compositionLocalMap
            r3 = 202(0xca, float:2.83E-43)
            if (r1 == 0) goto L7d
            boolean r1 = r9.writerHasAProvider
            if (r1 == 0) goto L7d
            androidx.compose.runtime.SlotWriter r1 = r9.writer
            int r1 = r1.parent
        L19:
            if (r1 <= 0) goto L7d
            androidx.compose.runtime.SlotWriter r4 = r9.writer
            int[] r5 = r4.groups
            int r4 = r4.groupIndexToAddress(r1)
            int r4 = r4 * 5
            r4 = r5[r4]
            if (r4 != r3) goto L76
            androidx.compose.runtime.SlotWriter r4 = r9.writer
            int r5 = r4.groupIndexToAddress(r1)
            int[] r6 = r4.groups
            int r5 = r5 * 5
            int r7 = r5 + 1
            r7 = r6[r7]
            r8 = 536870912(0x20000000, float:1.0842022E-19)
            r8 = r8 & r7
            if (r8 == 0) goto L3e
            r8 = 1
            goto L3f
        L3e:
            r8 = 0
        L3f:
            if (r8 == 0) goto L51
            java.lang.Object[] r4 = r4.slots
            int r5 = r5 + 4
            r5 = r6[r5]
            int r6 = r7 >> 30
            int r6 = okio._UtilKt.countOneBits(r6)
            int r6 = r6 + r5
            r4 = r4[r6]
            goto L52
        L51:
            r4 = 0
        L52:
            boolean r4 = kotlin.UnsignedKt.areEqual(r4, r2)
            if (r4 == 0) goto L76
            androidx.compose.runtime.SlotWriter r0 = r9.writer
            int r1 = r0.groupIndexToAddress(r1)
            int[] r2 = r0.groups
            boolean r2 = okio._UtilKt.access$hasAux(r2, r1)
            if (r2 == 0) goto L71
            java.lang.Object[] r2 = r0.slots
            int[] r3 = r0.groups
            int r0 = r0.auxIndex(r3, r1)
            r0 = r2[r0]
            goto L73
        L71:
            _COROUTINE.ArtificialStackFrames r0 = androidx.compose.ui.Alignment.Companion.Empty
        L73:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
            goto Lbe
        L76:
            androidx.compose.runtime.SlotWriter r4 = r9.writer
            int r1 = r4.parent(r1)
            goto L19
        L7d:
            androidx.compose.runtime.SlotReader r1 = r9.reader
            int r1 = r1.groupsSize
            if (r1 <= 0) goto Lbc
        L83:
            if (r0 <= 0) goto Lbc
            androidx.compose.runtime.SlotReader r1 = r9.reader
            int r4 = r0 * 5
            int[] r5 = r1.groups
            r4 = r5[r4]
            if (r4 != r3) goto Lb5
            java.lang.Object r1 = r1.objectKey(r5, r0)
            boolean r1 = kotlin.UnsignedKt.areEqual(r1, r2)
            if (r1 == 0) goto Lb5
            okhttp3.ConnectionPool r1 = r9.providerUpdates
            java.lang.Object r1 = r1.delegate
            android.util.SparseArray r1 = (android.util.SparseArray) r1
            java.lang.Object r1 = r1.get(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r1
            if (r1 != 0) goto Lb2
            androidx.compose.runtime.SlotReader r1 = r9.reader
            int[] r2 = r1.groups
            java.lang.Object r0 = r1.aux(r2, r0)
            r1 = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r1
        Lb2:
            r9.providerCache = r1
            goto Lc1
        Lb5:
            androidx.compose.runtime.SlotReader r1 = r9.reader
            int r0 = r1.parent(r0)
            goto L83
        Lbc:
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r9.parentProvider
        Lbe:
            r9.providerCache = r0
            r1 = r0
        Lc1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.currentCompositionLocalScope():androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap");
    }

    public final void dispose$runtime_release() {
        Trace.beginSection("Compose:Composer.dispose");
        try {
            this.parentContext.unregisterComposer$runtime_release(this);
            this.invalidateStack.backing.clear();
            this.invalidations.clear();
            this.changes.clear();
            ((SparseArray) this.providerUpdates.delegate).clear();
            this.applier.clear();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r4.size() <= 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sortWith(r4, new okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r9.nodeIndex = 0;
        r9.isComposing = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        startRoot();
        r10 = nextSlot();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r10 == r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r11 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        updateValue(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        okio._UtilKt.observeDerivedStateRecalculations(new androidx.compose.runtime.ComposerImpl$doCompose$2$3(r9, r2), new androidx.compose.runtime.ComposerImpl$doCompose$2$3(r9, r1), new okhttp3.CertificatePinner$check$1(r11, r9, r10, 5));
        endRoot();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        r9.isComposing = false;
        r4.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        r9.isComposing = false;
        r4.clear();
        abortRoot();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        throw r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void doCompose(kotlinx.serialization.json.internal.JsonPath r10, androidx.compose.runtime.internal.ComposableLambdaImpl r11) {
        /*
            r9 = this;
            boolean r0 = r9.isComposing
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L97
            java.lang.String r0 = "Compose:recompose"
            android.os.Trace.beginSection(r0)
            androidx.compose.runtime.snapshots.Snapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()     // Catch: java.lang.Throwable -> L92
            int r0 = r0.getId()     // Catch: java.lang.Throwable -> L92
            r9.compositionToken = r0     // Catch: java.lang.Throwable -> L92
            okhttp3.ConnectionPool r0 = r9.providerUpdates     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = r0.delegate     // Catch: java.lang.Throwable -> L92
            android.util.SparseArray r0 = (android.util.SparseArray) r0     // Catch: java.lang.Throwable -> L92
            r0.clear()     // Catch: java.lang.Throwable -> L92
            int r0 = r10.currentDepth     // Catch: java.lang.Throwable -> L92
            r2 = 0
            r3 = r2
        L22:
            java.util.ArrayList r4 = r9.invalidations
            if (r3 >= r0) goto L49
            java.lang.Object[] r5 = r10.currentObjectPath     // Catch: java.lang.Throwable -> L92
            r5 = r5[r3]     // Catch: java.lang.Throwable -> L92
            java.lang.Object r6 = r10.indicies     // Catch: java.lang.Throwable -> L92
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L92
            r6 = r6[r3]     // Catch: java.lang.Throwable -> L92
            androidx.compose.runtime.collection.IdentityArraySet r6 = (androidx.compose.runtime.collection.IdentityArraySet) r6     // Catch: java.lang.Throwable -> L92
            androidx.compose.runtime.RecomposeScopeImpl r5 = (androidx.compose.runtime.RecomposeScopeImpl) r5     // Catch: java.lang.Throwable -> L92
            androidx.compose.runtime.Anchor r7 = r5.anchor     // Catch: java.lang.Throwable -> L92
            if (r7 == 0) goto L45
            int r7 = r7.location     // Catch: java.lang.Throwable -> L92
            androidx.compose.runtime.Invalidation r8 = new androidx.compose.runtime.Invalidation     // Catch: java.lang.Throwable -> L92
            r8.<init>(r5, r7, r6)     // Catch: java.lang.Throwable -> L92
            r4.add(r8)     // Catch: java.lang.Throwable -> L92
            int r3 = r3 + 1
            goto L22
        L45:
            android.os.Trace.endSection()
            return
        L49:
            int r10 = r4.size()     // Catch: java.lang.Throwable -> L92
            if (r10 <= r1) goto L57
            okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1 r10 = new okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1     // Catch: java.lang.Throwable -> L92
            r10.<init>(r1)     // Catch: java.lang.Throwable -> L92
            kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sortWith(r4, r10)     // Catch: java.lang.Throwable -> L92
        L57:
            r9.nodeIndex = r2     // Catch: java.lang.Throwable -> L92
            r9.isComposing = r1     // Catch: java.lang.Throwable -> L92
            r9.startRoot()     // Catch: java.lang.Throwable -> L88
            java.lang.Object r10 = r9.nextSlot()     // Catch: java.lang.Throwable -> L88
            if (r10 == r11) goto L69
            if (r11 == 0) goto L69
            r9.updateValue(r11)     // Catch: java.lang.Throwable -> L88
        L69:
            androidx.compose.runtime.ComposerImpl$doCompose$2$3 r0 = new androidx.compose.runtime.ComposerImpl$doCompose$2$3     // Catch: java.lang.Throwable -> L88
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.ComposerImpl$doCompose$2$3 r3 = new androidx.compose.runtime.ComposerImpl$doCompose$2$3     // Catch: java.lang.Throwable -> L88
            r3.<init>(r9)     // Catch: java.lang.Throwable -> L88
            okhttp3.CertificatePinner$check$1 r1 = new okhttp3.CertificatePinner$check$1     // Catch: java.lang.Throwable -> L88
            r5 = 5
            r1.<init>(r11, r9, r10, r5)     // Catch: java.lang.Throwable -> L88
            okio._UtilKt.observeDerivedStateRecalculations(r0, r3, r1)     // Catch: java.lang.Throwable -> L88
            r9.endRoot()     // Catch: java.lang.Throwable -> L88
            r9.isComposing = r2     // Catch: java.lang.Throwable -> L92
            r4.clear()     // Catch: java.lang.Throwable -> L92
            android.os.Trace.endSection()
            return
        L88:
            r10 = move-exception
            r9.isComposing = r2     // Catch: java.lang.Throwable -> L92
            r4.clear()     // Catch: java.lang.Throwable -> L92
            r9.abortRoot()     // Catch: java.lang.Throwable -> L92
            throw r10     // Catch: java.lang.Throwable -> L92
        L92:
            r10 = move-exception
            android.os.Trace.endSection()
            throw r10
        L97:
            java.lang.String r10 = "Reentrant composition is not supported"
            java.lang.String r10 = r10.toString()
            okio.Utf8.composeRuntimeError(r10)
            r10 = 0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.doCompose(kotlinx.serialization.json.internal.JsonPath, androidx.compose.runtime.internal.ComposableLambdaImpl):void");
    }

    public final void doRecordDownsFor(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        doRecordDownsFor(this.reader.parent(i), i2);
        if (this.reader.isNode(i)) {
            this.downNodes.push(this.reader.node(i));
        }
    }

    public final void enableReusing() {
        this.reusing = this.reusingGroup >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r24v0, types: [androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    public final void end(boolean z) {
        Object objAux;
        Object obj;
        int i;
        ?? r7;
        Function3 composerImpl$recordInsert$2;
        HashSet hashSet;
        Pending pending;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.inserting) {
            SlotWriter slotWriter = this.writer;
            int i6 = slotWriter.parent;
            i = slotWriter.groups[slotWriter.groupIndexToAddress(i6) * 5];
            SlotWriter slotWriter2 = this.writer;
            int iGroupIndexToAddress = slotWriter2.groupIndexToAddress(i6);
            int[] iArr = slotWriter2.groups;
            int i7 = iGroupIndexToAddress * 5;
            int i8 = iArr[i7 + 1];
            obj = (536870912 & i8) != 0 ? slotWriter2.slots[_UtilKt.countOneBits(i8 >> 30) + iArr[i7 + 4]] : null;
            SlotWriter slotWriter3 = this.writer;
            int iGroupIndexToAddress2 = slotWriter3.groupIndexToAddress(i6);
            objAux = _UtilKt.access$hasAux(slotWriter3.groups, iGroupIndexToAddress2) ? slotWriter3.slots[slotWriter3.auxIndex(slotWriter3.groups, iGroupIndexToAddress2)] : Alignment.Companion.Empty;
        } else {
            SlotReader slotReader = this.reader;
            int i9 = slotReader.parent;
            int[] iArr2 = slotReader.groups;
            int i10 = iArr2[i9 * 5];
            Object objObjectKey = slotReader.objectKey(iArr2, i9);
            SlotReader slotReader2 = this.reader;
            objAux = slotReader2.aux(slotReader2.groups, i9);
            obj = objObjectKey;
            i = i10;
        }
        updateCompoundKeyWhenWeExitGroup(obj, i, objAux);
        int i11 = this.groupNodeCount;
        Pending pending2 = this.pending;
        ArrayList arrayList2 = this.invalidations;
        if (pending2 != null) {
            List list = pending2.keyInfos;
            if (list.size() > 0) {
                ArrayList arrayList3 = pending2.usedKeys;
                HashSet hashSet2 = new HashSet(arrayList3.size());
                int size = arrayList3.size();
                for (int i12 = 0; i12 < size; i12++) {
                    hashSet2.add(arrayList3.get(i12));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList3.size();
                int size3 = list.size();
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (i13 < size3) {
                    KeyInfo keyInfo = (KeyInfo) list.get(i13);
                    boolean zContains = hashSet2.contains(keyInfo);
                    int i16 = pending2.startIndex;
                    if (zContains) {
                        hashSet = hashSet2;
                        if (!linkedHashSet2.contains(keyInfo)) {
                            if (i14 < size2) {
                                KeyInfo keyInfo2 = (KeyInfo) arrayList3.get(i14);
                                HashMap map = pending2.groupInfos;
                                if (keyInfo2 != keyInfo) {
                                    int iNodePositionOf = pending2.nodePositionOf(keyInfo2);
                                    linkedHashSet2.add(keyInfo2);
                                    if (iNodePositionOf != i15) {
                                        pending = pending2;
                                        GroupInfo groupInfo = (GroupInfo) map.get(Integer.valueOf(keyInfo2.location));
                                        int i17 = groupInfo != null ? groupInfo.nodeCount : keyInfo2.nodes;
                                        arrayList = arrayList3;
                                        int i18 = iNodePositionOf + i16;
                                        int i19 = i16 + i15;
                                        if (i17 > 0) {
                                            linkedHashSet = linkedHashSet2;
                                            int i20 = this.previousCount;
                                            i2 = size2;
                                            if (i20 > 0) {
                                                i3 = size3;
                                                if (this.previousMoveFrom == i18 - i20 && this.previousMoveTo == i19 - i20) {
                                                    this.previousCount = i20 + i17;
                                                }
                                            } else {
                                                i3 = size3;
                                            }
                                            realizeMovement();
                                            this.previousMoveFrom = i18;
                                            this.previousMoveTo = i19;
                                            this.previousCount = i17;
                                        } else {
                                            linkedHashSet = linkedHashSet2;
                                            i2 = size2;
                                            i3 = size3;
                                        }
                                        if (iNodePositionOf > i15) {
                                            for (GroupInfo groupInfo2 : map.values()) {
                                                int i21 = groupInfo2.nodeIndex;
                                                if (iNodePositionOf <= i21 && i21 < iNodePositionOf + i17) {
                                                    i5 = (i21 - iNodePositionOf) + i15;
                                                } else if (i15 <= i21 && i21 < iNodePositionOf) {
                                                    i5 = i21 + i17;
                                                }
                                                groupInfo2.nodeIndex = i5;
                                            }
                                        } else if (i15 > iNodePositionOf) {
                                            for (GroupInfo groupInfo3 : map.values()) {
                                                int i22 = groupInfo3.nodeIndex;
                                                if (iNodePositionOf <= i22 && i22 < iNodePositionOf + i17) {
                                                    i4 = (i22 - iNodePositionOf) + i15;
                                                } else if (iNodePositionOf + 1 <= i22 && i22 < i15) {
                                                    i4 = i22 - i17;
                                                }
                                                groupInfo3.nodeIndex = i4;
                                            }
                                        }
                                    } else {
                                        pending = pending2;
                                        arrayList = arrayList3;
                                        linkedHashSet = linkedHashSet2;
                                        i2 = size2;
                                        i3 = size3;
                                    }
                                } else {
                                    pending = pending2;
                                    arrayList = arrayList3;
                                    linkedHashSet = linkedHashSet2;
                                    i2 = size2;
                                    i3 = size3;
                                    i13++;
                                }
                                i14++;
                                GroupInfo groupInfo4 = (GroupInfo) map.get(Integer.valueOf(keyInfo2.location));
                                i15 += groupInfo4 != null ? groupInfo4.nodeCount : keyInfo2.nodes;
                                hashSet2 = hashSet;
                                pending2 = pending;
                                arrayList3 = arrayList;
                                linkedHashSet2 = linkedHashSet;
                                size2 = i2;
                                size3 = i3;
                            } else {
                                hashSet2 = hashSet;
                            }
                        }
                    } else {
                        recordRemoveNode(pending2.nodePositionOf(keyInfo) + i16, keyInfo.nodes);
                        int i23 = keyInfo.location;
                        pending2.updateNodeCount(i23, 0);
                        SlotReader slotReader3 = this.reader;
                        hashSet = hashSet2;
                        this.writersReaderDelta = i23 - (slotReader3.currentGroup - this.writersReaderDelta);
                        slotReader3.reposition(i23);
                        recordDelete();
                        this.reader.skipGroup();
                        Utf8.access$removeRange(i23, this.reader.groupSize(i23) + i23, arrayList2);
                    }
                    i13++;
                    hashSet2 = hashSet;
                }
                realizeMovement();
                if (list.size() > 0) {
                    SlotReader slotReader4 = this.reader;
                    this.writersReaderDelta = slotReader4.currentEnd - (slotReader4.currentGroup - this.writersReaderDelta);
                    slotReader4.skipToGroupEnd();
                }
            }
        }
        int i24 = this.nodeIndex;
        while (true) {
            SlotReader slotReader5 = this.reader;
            if ((slotReader5.emptyCount > 0) || slotReader5.currentGroup == slotReader5.currentEnd) {
                break;
            }
            int i25 = slotReader5.currentGroup;
            recordDelete();
            recordRemoveNode(i24, this.reader.skipGroup());
            Utf8.access$removeRange(i25, this.reader.currentGroup, arrayList2);
        }
        boolean z2 = this.inserting;
        if (z2) {
            ArrayList arrayList4 = this.insertFixups;
            if (z) {
                arrayList4.add(this.insertUpFixups.pop());
                i11 = 1;
            }
            SlotReader slotReader6 = this.reader;
            int i26 = slotReader6.emptyCount;
            if (!(i26 > 0)) {
                throw new IllegalArgumentException("Unbalanced begin/end empty".toString());
            }
            slotReader6.emptyCount = i26 - 1;
            SlotWriter slotWriter4 = this.writer;
            int i27 = slotWriter4.parent;
            slotWriter4.endGroup();
            if (!(this.reader.emptyCount > 0)) {
                int i28 = (-2) - i27;
                this.writer.endInsert();
                this.writer.close();
                Anchor anchor = this.insertAnchor;
                if (arrayList4.isEmpty()) {
                    r7 = 0;
                    composerImpl$recordInsert$2 = new ComposerImpl$recordInsert$1(this.insertTable, 0 == true ? 1 : 0, anchor);
                } else {
                    r7 = 0;
                    ArrayList arrayList5 = new ArrayList(arrayList4);
                    arrayList4.clear();
                    realizeUps();
                    realizeDowns$1();
                    composerImpl$recordInsert$2 = new ComposerImpl$recordInsert$2(this.insertTable, anchor, arrayList5, 0 == true ? 1 : 0);
                }
                recordSlotEditingOperation(composerImpl$recordInsert$2);
                this.inserting = r7;
                if ((this.slotTable.groupsSize == 0 ? 1 : r7) == 0) {
                    updateNodeCount(i28, r7);
                    updateNodeCountOverrides(i28, i11);
                }
            }
        } else {
            if (z) {
                recordUp();
            }
            int i29 = this.reader.parent;
            IntStack intStack = this.startedGroups;
            int i30 = intStack.tos;
            if (!((i30 > 0 ? intStack.slots[i30 + (-1)] : -1) <= i29)) {
                Utf8.composeRuntimeError("Missed recording an endGroup".toString());
                throw null;
            }
            if ((i30 > 0 ? intStack.slots[i30 - 1] : -1) == i29) {
                intStack.pop();
                recordSlotTableOperation(false, C00342.INSTANCE$20);
            }
            int i31 = this.reader.parent;
            if (i11 != updatedNodeCount(i31)) {
                updateNodeCountOverrides(i31, i11);
            }
            if (z) {
                i11 = 1;
            }
            this.reader.endGroup();
            realizeMovement();
        }
        Pending pending3 = (Pending) this.pendingStack.pop();
        if (pending3 != null && !z2) {
            pending3.groupIndex++;
        }
        this.pending = pending3;
        this.nodeIndex = this.nodeIndexStack.pop() + i11;
        this.groupNodeCount = this.groupNodeCountStack.pop() + i11;
    }

    public final void endDefaults() {
        end(false);
        RecomposeScopeImpl currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        if (currentRecomposeScope$runtime_release != null) {
            int i = currentRecomposeScope$runtime_release.flags;
            if ((i & 1) != 0) {
                currentRecomposeScope$runtime_release.flags = i | 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.RecomposeScopeImpl endRestartGroup() {
        /*
            r9 = this;
            androidx.compose.runtime.Stack r0 = r9.invalidateStack
            java.util.ArrayList r1 = r0.backing
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == 0) goto L14
            java.lang.Object r0 = r0.pop()
            androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
            goto L15
        L14:
            r0 = r3
        L15:
            if (r0 != 0) goto L18
            goto L1e
        L18:
            int r1 = r0.flags
            r1 = r1 & (-9)
            r0.flags = r1
        L1e:
            r1 = 0
            if (r0 == 0) goto L60
            int r4 = r9.compositionToken
            androidx.compose.runtime.collection.IdentityArrayIntMap r5 = r0.trackedInstances
            if (r5 == 0) goto L54
            int r6 = r0.flags
            r6 = r6 & 16
            if (r6 == 0) goto L2f
            r6 = r2
            goto L30
        L2f:
            r6 = r1
        L30:
            if (r6 != 0) goto L54
            int r6 = r5.size
            r7 = r1
        L35:
            if (r7 >= r6) goto L4b
            java.lang.Object[] r8 = r5.keys
            r8 = r8[r7]
            int[] r8 = r5.values
            r8 = r8[r7]
            if (r8 == r4) goto L43
            r8 = r2
            goto L44
        L43:
            r8 = r1
        L44:
            if (r8 == 0) goto L48
            r6 = r2
            goto L4c
        L48:
            int r7 = r7 + 1
            goto L35
        L4b:
            r6 = r1
        L4c:
            if (r6 == 0) goto L54
            androidx.compose.runtime.RecomposeScopeImpl$end$1$2 r6 = new androidx.compose.runtime.RecomposeScopeImpl$end$1$2
            r6.<init>(r0, r4, r5, r1)
            goto L55
        L54:
            r6 = r3
        L55:
            if (r6 == 0) goto L60
            androidx.compose.runtime.ComposerImpl$recordInsert$1 r4 = new androidx.compose.runtime.ComposerImpl$recordInsert$1
            r5 = 5
            r4.<init>(r6, r5, r9)
            r9.record(r4)
        L60:
            if (r0 == 0) goto L9a
            int r4 = r0.flags
            r5 = r4 & 16
            if (r5 == 0) goto L6a
            r5 = r2
            goto L6b
        L6a:
            r5 = r1
        L6b:
            if (r5 != 0) goto L9a
            r4 = r4 & r2
            if (r4 == 0) goto L71
            goto L72
        L71:
            r2 = r1
        L72:
            if (r2 != 0) goto L78
            boolean r2 = r9.forceRecomposeScopes
            if (r2 == 0) goto L9a
        L78:
            androidx.compose.runtime.Anchor r2 = r0.anchor
            if (r2 != 0) goto L93
            boolean r2 = r9.inserting
            if (r2 == 0) goto L89
            androidx.compose.runtime.SlotWriter r2 = r9.writer
            int r3 = r2.parent
            androidx.compose.runtime.Anchor r2 = r2.anchor(r3)
            goto L91
        L89:
            androidx.compose.runtime.SlotReader r2 = r9.reader
            int r3 = r2.parent
            androidx.compose.runtime.Anchor r2 = r2.anchor(r3)
        L91:
            r0.anchor = r2
        L93:
            int r2 = r0.flags
            r2 = r2 & (-5)
            r0.flags = r2
            r3 = r0
        L9a:
            r9.end(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.endRestartGroup():androidx.compose.runtime.RecomposeScopeImpl");
    }

    public final void endRoot() {
        end(false);
        this.parentContext.doneComposing$runtime_release();
        end(false);
        if (this.startedGroup) {
            recordSlotTableOperation(false, C00342.INSTANCE$20);
            this.startedGroup = false;
        }
        realizeUps();
        if (!this.pendingStack.backing.isEmpty()) {
            Utf8.composeRuntimeError("Start/end imbalance".toString());
            throw null;
        }
        if (!(this.startedGroups.tos == 0)) {
            Utf8.composeRuntimeError("Missed recording an endGroup()".toString());
            throw null;
        }
        cleanUpCompose();
        this.reader.close();
    }

    public final void enterGroup(boolean z, Pending pending) {
        this.pendingStack.push(this.pending);
        this.pending = pending;
        this.nodeIndexStack.push(this.nodeIndex);
        if (z) {
            this.nodeIndex = 0;
        }
        this.groupNodeCountStack.push(this.groupNodeCount);
        this.groupNodeCount = 0;
    }

    public final RecomposeScopeImpl getCurrentRecomposeScope$runtime_release() {
        if (this.childrenComposing == 0) {
            Stack stack = this.invalidateStack;
            if (!stack.backing.isEmpty()) {
                return (RecomposeScopeImpl) stack.backing.get(r0.size() - 1);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean getDefaultsInvalid() {
        /*
            r3 = this;
            boolean r0 = r3.providersInvalid
            r1 = 1
            if (r0 != 0) goto L1e
            androidx.compose.runtime.RecomposeScopeImpl r0 = r3.getCurrentRecomposeScope$runtime_release()
            r2 = 0
            if (r0 == 0) goto L19
            int r0 = r0.flags
            r0 = r0 & 4
            if (r0 == 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            if (r0 != r1) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r2
        L1a:
            if (r0 == 0) goto L1d
            goto L1e
        L1d:
            r1 = r2
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.getDefaultsInvalid():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean getSkipping() {
        /*
            r3 = this;
            boolean r0 = r3.inserting
            r1 = 0
            if (r0 != 0) goto L25
            boolean r0 = r3.reusing
            if (r0 != 0) goto L25
            boolean r0 = r3.providersInvalid
            if (r0 != 0) goto L25
            androidx.compose.runtime.RecomposeScopeImpl r0 = r3.getCurrentRecomposeScope$runtime_release()
            r2 = 1
            if (r0 == 0) goto L21
            int r0 = r0.flags
            r0 = r0 & 8
            if (r0 == 0) goto L1c
            r0 = r2
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 != 0) goto L21
            r0 = r2
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 == 0) goto L25
            r1 = r2
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.getSkipping():boolean");
    }

    public final void insertMovableContentGuarded(ArrayList arrayList) {
        List list = this.lateChanges;
        List list2 = this.changes;
        try {
            this.changes = list;
            record(C00342.INSTANCE$22);
            if (arrayList.size() <= 0) {
                record(C00342.INSTANCE$19);
                this.writersReaderDelta = 0;
                return;
            }
            Pair pair = (Pair) arrayList.get(0);
            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) pair.first;
            movableContentStateReference.getClass();
            movableContentStateReference.getClass();
            throw null;
        } finally {
            this.changes = list2;
        }
    }

    public final Object nextSlot() {
        Object obj;
        int i;
        boolean z = this.inserting;
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (z) {
            if (!this.nodeExpected) {
                return artificialStackFrames;
            }
            Utf8.composeRuntimeError("A call to createNode(), emitNode() or useNode() expected".toString());
            throw null;
        }
        SlotReader slotReader = this.reader;
        if (slotReader.emptyCount > 0 || (i = slotReader.currentSlot) >= slotReader.currentSlotEnd) {
            obj = artificialStackFrames;
        } else {
            slotReader.currentSlot = i + 1;
            obj = slotReader.slots[i];
        }
        return this.reusing ? artificialStackFrames : obj;
    }

    public final void realizeDowns$1() {
        Stack stack = this.downNodes;
        if (!stack.backing.isEmpty()) {
            ArrayList arrayList = stack.backing;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = arrayList.get(i2);
            }
            record(new ComposerImpl$realizeDowns$1(i, objArr));
            arrayList.clear();
        }
    }

    public final void realizeMovement() {
        Function3 function3;
        final int i = this.previousCount;
        this.previousCount = 0;
        if (i > 0) {
            final int i2 = this.previousRemove;
            if (i2 >= 0) {
                this.previousRemove = -1;
                function3 = new Function3() { // from class: androidx.compose.runtime.ComposerImpl.realizeMovement.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        ((Applier) obj).remove(i2, i);
                        return Unit.INSTANCE;
                    }
                };
            } else {
                final int i3 = this.previousMoveFrom;
                this.previousMoveFrom = -1;
                final int i4 = this.previousMoveTo;
                this.previousMoveTo = -1;
                function3 = new Function3() { // from class: androidx.compose.runtime.ComposerImpl.realizeMovement.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        ((Applier) obj).move(i3, i4, i);
                        return Unit.INSTANCE;
                    }
                };
            }
            recordApplierOperation(function3);
        }
    }

    public final void realizeOperationLocation(boolean z) {
        int i = z ? this.reader.parent : this.reader.currentGroup;
        int i2 = i - this.writersReaderDelta;
        int i3 = 1;
        if (!(i2 >= 0)) {
            Utf8.composeRuntimeError("Tried to seek backward".toString());
            throw null;
        }
        if (i2 > 0) {
            record(new ComposerImpl$start$2(i2, i3));
            this.writersReaderDelta = i;
        }
    }

    public final void realizeUps() {
        int i = this.pendingUps;
        if (i > 0) {
            this.pendingUps = 0;
            record(new ComposerImpl$start$2(i, 2));
        }
    }

    public final boolean recompose$runtime_release(JsonPath jsonPath) {
        if (!this.changes.isEmpty()) {
            Utf8.composeRuntimeError("Expected applyChanges() to have been called".toString());
            throw null;
        }
        if (!(jsonPath.currentDepth > 0) && !(!this.invalidations.isEmpty())) {
            return false;
        }
        doCompose(jsonPath, null);
        return !this.changes.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0073 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #1 {all -> 0x007e, blocks: (B:3:0x000a, B:6:0x0019, B:8:0x002b, B:10:0x0030, B:12:0x003d, B:11:0x003a, B:15:0x0044, B:17:0x004a, B:19:0x004f, B:22:0x0057, B:24:0x0061, B:26:0x0067, B:27:0x006c, B:28:0x006d, B:30:0x0073, B:23:0x005d), top: B:38:0x000a, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object recomposeMovableContent(androidx.compose.runtime.ControlledComposition r15, androidx.compose.runtime.ControlledComposition r16, java.lang.Integer r17, java.util.List r18, kotlin.jvm.functions.Function0 r19) {
        /*
            r14 = this;
            r1 = r14
            r0 = r16
            boolean r2 = r1.implicitRootStart
            boolean r3 = r1.isComposing
            int r4 = r1.nodeIndex
            r5 = 0
            r1.implicitRootStart = r5     // Catch: java.lang.Throwable -> L7e
            r6 = 1
            r1.isComposing = r6     // Catch: java.lang.Throwable -> L7e
            r1.nodeIndex = r5     // Catch: java.lang.Throwable -> L7e
            int r6 = r18.size()     // Catch: java.lang.Throwable -> L7e
            r7 = r5
        L16:
            r8 = 0
            if (r7 >= r6) goto L40
            r9 = r18
            java.lang.Object r10 = r9.get(r7)     // Catch: java.lang.Throwable -> L7e
            kotlin.Pair r10 = (kotlin.Pair) r10     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r11 = r10.first     // Catch: java.lang.Throwable -> L7e
            androidx.compose.runtime.RecomposeScopeImpl r11 = (androidx.compose.runtime.RecomposeScopeImpl) r11     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r10 = r10.second     // Catch: java.lang.Throwable -> L7e
            androidx.compose.runtime.collection.IdentityArraySet r10 = (androidx.compose.runtime.collection.IdentityArraySet) r10     // Catch: java.lang.Throwable -> L7e
            if (r10 == 0) goto L3a
            int r8 = r10.size     // Catch: java.lang.Throwable -> L7e
            r12 = r5
        L2e:
            if (r12 >= r8) goto L3d
            java.lang.Object r13 = r10.get(r12)     // Catch: java.lang.Throwable -> L7e
            r14.tryImminentInvalidation$runtime_release(r11, r13)     // Catch: java.lang.Throwable -> L7e
            int r12 = r12 + 1
            goto L2e
        L3a:
            r14.tryImminentInvalidation$runtime_release(r11, r8)     // Catch: java.lang.Throwable -> L7e
        L3d:
            int r7 = r7 + 1
            goto L16
        L40:
            if (r15 == 0) goto L73
            if (r17 == 0) goto L49
            int r6 = r17.intValue()     // Catch: java.lang.Throwable -> L7e
            goto L4a
        L49:
            r6 = -1
        L4a:
            r7 = r15
            androidx.compose.runtime.CompositionImpl r7 = (androidx.compose.runtime.CompositionImpl) r7     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L6d
            boolean r9 = kotlin.UnsignedKt.areEqual(r0, r7)     // Catch: java.lang.Throwable -> L7e
            if (r9 != 0) goto L6d
            if (r6 < 0) goto L6d
            androidx.compose.runtime.CompositionImpl r0 = (androidx.compose.runtime.CompositionImpl) r0     // Catch: java.lang.Throwable -> L7e
            r7.invalidationDelegate = r0     // Catch: java.lang.Throwable -> L7e
            r7.invalidationDelegateGroup = r6     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r0 = r19.invoke()     // Catch: java.lang.Throwable -> L66
            r7.invalidationDelegate = r8     // Catch: java.lang.Throwable -> L7e
            r7.invalidationDelegateGroup = r5     // Catch: java.lang.Throwable -> L7e
            goto L71
        L66:
            r0 = move-exception
            r6 = r0
            r7.invalidationDelegate = r8     // Catch: java.lang.Throwable -> L7e
            r7.invalidationDelegateGroup = r5     // Catch: java.lang.Throwable -> L7e
            throw r6     // Catch: java.lang.Throwable -> L7e
        L6d:
            java.lang.Object r0 = r19.invoke()     // Catch: java.lang.Throwable -> L7e
        L71:
            if (r0 != 0) goto L77
        L73:
            java.lang.Object r0 = r19.invoke()     // Catch: java.lang.Throwable -> L7e
        L77:
            r1.implicitRootStart = r2
            r1.isComposing = r3
            r1.nodeIndex = r4
            return r0
        L7e:
            r0 = move-exception
            r1.implicitRootStart = r2
            r1.isComposing = r3
            r1.nodeIndex = r4
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.recomposeMovableContent(androidx.compose.runtime.ControlledComposition, androidx.compose.runtime.ControlledComposition, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void recomposeToGroupEnd() {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.recomposeToGroupEnd():void");
    }

    public final void record(Function3 function3) {
        this.changes.add(function3);
    }

    public final void recordApplierOperation(Function3 function3) {
        realizeUps();
        realizeDowns$1();
        record(function3);
    }

    public final void recordDelete() {
        reportFreeMovableContent(this.reader.currentGroup);
        OpaqueKey opaqueKey = Utf8.invocation;
        recordSlotEditingOperation(C00342.INSTANCE$21);
        int i = this.writersReaderDelta;
        SlotReader slotReader = this.reader;
        this.writersReaderDelta = _UtilKt.access$groupSize(slotReader.groups, slotReader.currentGroup) + i;
    }

    public final void recordRemoveNode(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                Utf8.composeRuntimeError(("Invalid remove index " + i).toString());
                throw null;
            }
            if (this.previousRemove == i) {
                this.previousCount += i2;
                return;
            }
            realizeMovement();
            this.previousRemove = i;
            this.previousCount = i2;
        }
    }

    public final void recordSlotEditingOperation(Function3 function3) {
        realizeOperationLocation(false);
        SlotReader slotReader = this.reader;
        if (slotReader.groupsSize > 0) {
            int i = slotReader.parent;
            IntStack intStack = this.startedGroups;
            int i2 = intStack.tos;
            if ((i2 > 0 ? intStack.slots[i2 - 1] : -2) != i) {
                if (!this.startedGroup && this.implicitRootStart) {
                    recordSlotTableOperation(false, C00342.INSTANCE$24);
                    this.startedGroup = true;
                }
                if (i > 0) {
                    Anchor anchor = slotReader.anchor(i);
                    intStack.push(i);
                    recordSlotTableOperation(false, new ComposerImpl$realizeDowns$1(2, anchor));
                }
            }
        }
        record(function3);
    }

    public final void recordSlotTableOperation(boolean z, Function3 function3) {
        realizeOperationLocation(z);
        record(function3);
    }

    public final void recordUp() {
        Stack stack = this.downNodes;
        if (!stack.backing.isEmpty()) {
            stack.pop();
        } else {
            this.pendingUps++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void recordUpsAndDowns(int r7, int r8, int r9) {
        /*
            r6 = this;
            androidx.compose.runtime.SlotReader r0 = r6.reader
            if (r7 != r8) goto L5
            goto L1a
        L5:
            if (r7 == r9) goto L6a
            if (r8 != r9) goto Lb
            goto L6a
        Lb:
            int r1 = r0.parent(r7)
            if (r1 != r8) goto L14
            r9 = r8
            goto L6a
        L14:
            int r1 = r0.parent(r8)
            if (r1 != r7) goto L1c
        L1a:
            r9 = r7
            goto L6a
        L1c:
            int r1 = r0.parent(r7)
            int r2 = r0.parent(r8)
            if (r1 != r2) goto L2b
            int r9 = r0.parent(r7)
            goto L6a
        L2b:
            r1 = 0
            r2 = r7
            r3 = r1
        L2e:
            if (r2 <= 0) goto L39
            if (r2 == r9) goto L39
            int r2 = r0.parent(r2)
            int r3 = r3 + 1
            goto L2e
        L39:
            r2 = r8
            r4 = r1
        L3b:
            if (r2 <= 0) goto L46
            if (r2 == r9) goto L46
            int r2 = r0.parent(r2)
            int r4 = r4 + 1
            goto L3b
        L46:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4a:
            if (r2 >= r9) goto L53
            int r5 = r0.parent(r5)
            int r2 = r2 + 1
            goto L4a
        L53:
            int r4 = r4 - r3
            r9 = r8
        L55:
            if (r1 >= r4) goto L5e
            int r9 = r0.parent(r9)
            int r1 = r1 + 1
            goto L55
        L5e:
            if (r5 == r9) goto L69
            int r5 = r0.parent(r5)
            int r9 = r0.parent(r9)
            goto L5e
        L69:
            r9 = r5
        L6a:
            if (r7 <= 0) goto L7c
            if (r7 == r9) goto L7c
            boolean r1 = r0.isNode(r7)
            if (r1 == 0) goto L77
            r6.recordUp()
        L77:
            int r7 = r0.parent(r7)
            goto L6a
        L7c:
            r6.doRecordDownsFor(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.recordUpsAndDowns(int, int, int):void");
    }

    public final void reportFreeMovableContent(int i) {
        reportFreeMovableContent$reportGroup(this, i, false, 0);
        realizeMovement();
    }

    public final void skipReaderToGroupEnd() {
        SlotReader slotReader = this.reader;
        int i = slotReader.parent;
        this.groupNodeCount = i >= 0 ? _UtilKt.access$nodeCount(slotReader.groups, i) : 0;
        this.reader.skipToGroupEnd();
    }

    public final void skipToGroupEnd() {
        if (!(this.groupNodeCount == 0)) {
            Utf8.composeRuntimeError("No nodes can be emitted before calling skipAndEndGroup".toString());
            throw null;
        }
        RecomposeScopeImpl currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        if (currentRecomposeScope$runtime_release != null) {
            currentRecomposeScope$runtime_release.flags |= 16;
        }
        if (this.invalidations.isEmpty()) {
            skipReaderToGroupEnd();
        } else {
            recomposeToGroupEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0153 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: start-BaiHCIY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m162startBaiHCIY(java.lang.Object r19, int r20, java.lang.Object r21, int r22) {
        /*
            Method dump skipped, instruction units count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m162startBaiHCIY(java.lang.Object, int, java.lang.Object, int):void");
    }

    public final void startDefaults() {
        m162startBaiHCIY(null, -127, null, 0);
    }

    public final void startGroup(int i, OpaqueKey opaqueKey) {
        m162startBaiHCIY(opaqueKey, i, null, 0);
    }

    public final void startReaderGroup(Object obj, boolean z) {
        if (!z) {
            if (obj != null && this.reader.getGroupAux() != obj) {
                recordSlotTableOperation(false, new C00331(2, obj));
            }
            this.reader.startGroup();
            return;
        }
        SlotReader slotReader = this.reader;
        if (slotReader.emptyCount <= 0) {
            if (!_UtilKt.access$isNode(slotReader.groups, slotReader.currentGroup)) {
                throw new IllegalArgumentException("Expected a node group".toString());
            }
            slotReader.startGroup();
        }
    }

    public final void startReplaceableGroup(int i) {
        m162startBaiHCIY(null, i, null, 0);
    }

    public final ComposerImpl startRestartGroup(int i) {
        Object obj;
        RecomposeScopeImpl recomposeScopeImpl;
        int i2;
        m162startBaiHCIY(null, i, null, 0);
        boolean z = this.inserting;
        Stack stack = this.invalidateStack;
        ControlledComposition controlledComposition = this.composition;
        if (z) {
            recomposeScopeImpl = new RecomposeScopeImpl((CompositionImpl) controlledComposition);
            stack.push(recomposeScopeImpl);
            updateValue(recomposeScopeImpl);
        } else {
            ArrayList arrayList = this.invalidations;
            int iFindLocation = Utf8.findLocation(this.reader.parent, arrayList);
            Invalidation invalidation = iFindLocation >= 0 ? (Invalidation) arrayList.remove(iFindLocation) : null;
            SlotReader slotReader = this.reader;
            int i3 = slotReader.emptyCount;
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            if (i3 > 0 || (i2 = slotReader.currentSlot) >= slotReader.currentSlotEnd) {
                obj = artificialStackFrames;
            } else {
                slotReader.currentSlot = i2 + 1;
                obj = slotReader.slots[i2];
            }
            if (UnsignedKt.areEqual(obj, artificialStackFrames)) {
                recomposeScopeImpl = new RecomposeScopeImpl((CompositionImpl) controlledComposition);
                updateValue(recomposeScopeImpl);
            } else {
                recomposeScopeImpl = (RecomposeScopeImpl) obj;
            }
            recomposeScopeImpl.flags = invalidation != null ? recomposeScopeImpl.flags | 8 : recomposeScopeImpl.flags & (-9);
            stack.push(recomposeScopeImpl);
        }
        recomposeScopeImpl.currentToken = this.compositionToken;
        recomposeScopeImpl.flags &= -17;
        return this;
    }

    public final void startReusableGroup(Object obj) {
        if (this.reader.getGroupKey() == 207 && !UnsignedKt.areEqual(this.reader.getGroupAux(), obj) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.currentGroup;
            this.reusing = true;
        }
        m162startBaiHCIY(null, 207, obj, 0);
    }

    public final void startReusableNode() {
        m162startBaiHCIY(null, 125, null, 2);
        this.nodeExpected = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void startRoot() {
        SlotTable slotTable = this.slotTable;
        this.reader = slotTable.openReader();
        m162startBaiHCIY(null, 100, null, 0);
        CompositionContext compositionContext = this.parentContext;
        compositionContext.startComposing$runtime_release();
        this.parentProvider = compositionContext.getCompositionLocalScope$runtime_release();
        this.providersInvalidStack.push(this.providersInvalid ? 1 : 0);
        this.providersInvalid = changed(this.parentProvider);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = compositionContext.getCollectingParameterInformation$runtime_release();
        }
        Set set = (Set) resolveCompositionLocal(InspectionTablesKt.LocalInspectionTables, this.parentProvider);
        if (set != null) {
            set.add(slotTable);
            compositionContext.recordInspectionTable$runtime_release(set);
        }
        m162startBaiHCIY(null, compositionContext.getCompoundHashKey$runtime_release(), null, 0);
    }

    public final boolean tryImminentInvalidation$runtime_release(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        Anchor anchor = recomposeScopeImpl.anchor;
        if (anchor == null) {
            return false;
        }
        int iAnchorIndex = this.slotTable.anchorIndex(anchor);
        if (!this.isComposing || iAnchorIndex < this.reader.currentGroup) {
            return false;
        }
        ArrayList arrayList = this.invalidations;
        int iFindLocation = Utf8.findLocation(iAnchorIndex, arrayList);
        IdentityArraySet identityArraySet = null;
        if (iFindLocation < 0) {
            int i = -(iFindLocation + 1);
            if (obj != null) {
                identityArraySet = new IdentityArraySet();
                identityArraySet.add(obj);
            }
            arrayList.add(i, new Invalidation(recomposeScopeImpl, iAnchorIndex, identityArraySet));
        } else {
            Invalidation invalidation = (Invalidation) arrayList.get(iFindLocation);
            if (obj == null) {
                invalidation.instances = null;
            } else {
                IdentityArraySet identityArraySet2 = invalidation.instances;
                if (identityArraySet2 != null) {
                    identityArraySet2.add(obj);
                }
            }
        }
        return true;
    }

    public final void updateCompoundKeyWhenWeEnterGroup(Object obj, int i, Object obj2) {
        int iOrdinal;
        if (obj != null) {
            iOrdinal = obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode();
        } else {
            if (obj2 == null || i != 207 || UnsignedKt.areEqual(obj2, Alignment.Companion.Empty)) {
                updateCompoundKeyWhenWeEnterGroupKeyHash(i);
                return;
            }
            iOrdinal = obj2.hashCode();
        }
        updateCompoundKeyWhenWeEnterGroupKeyHash(iOrdinal);
    }

    public final void updateCompoundKeyWhenWeEnterGroupKeyHash(int i) {
        this.compoundKeyHash = i ^ Integer.rotateLeft(this.compoundKeyHash, 3);
    }

    public final void updateCompoundKeyWhenWeExitGroup(Object obj, int i, Object obj2) {
        int iOrdinal;
        if (obj != null) {
            iOrdinal = obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode();
        } else {
            if (obj2 == null || i != 207 || UnsignedKt.areEqual(obj2, Alignment.Companion.Empty)) {
                updateCompoundKeyWhenWeExitGroupKeyHash(i);
                return;
            }
            iOrdinal = obj2.hashCode();
        }
        updateCompoundKeyWhenWeExitGroupKeyHash(iOrdinal);
    }

    public final void updateCompoundKeyWhenWeExitGroupKeyHash(int i) {
        this.compoundKeyHash = Integer.rotateRight(Integer.hashCode(i) ^ this.compoundKeyHash, 3);
    }

    public final void updateNodeCount(int i, int i2) {
        if (updatedNodeCount(i) != i2) {
            if (i < 0) {
                HashMap map = this.nodeCountVirtualOverrides;
                if (map == null) {
                    map = new HashMap();
                    this.nodeCountVirtualOverrides = map;
                }
                map.put(Integer.valueOf(i), Integer.valueOf(i2));
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                int i3 = this.reader.groupsSize;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.nodeCountOverrides = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void updateNodeCountOverrides(int i, int i2) {
        int iUpdatedNodeCount = updatedNodeCount(i);
        if (iUpdatedNodeCount != i2) {
            int i3 = i2 - iUpdatedNodeCount;
            Stack stack = this.pendingStack;
            int size = stack.backing.size() - 1;
            while (i != -1) {
                int iUpdatedNodeCount2 = updatedNodeCount(i) + i3;
                updateNodeCount(i, iUpdatedNodeCount2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        Pending pending = (Pending) stack.backing.get(i4);
                        if (pending != null && pending.updateNodeCount(i, iUpdatedNodeCount2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.reader.parent;
                } else if (this.reader.isNode(i)) {
                    return;
                } else {
                    i = this.reader.parent(i);
                }
            }
        }
    }

    public final PersistentHashMap updateProviderMapGroup(PersistentMap persistentMap, PersistentMap persistentMap2) {
        PersistentHashMap persistentHashMap = (PersistentHashMap) persistentMap;
        persistentHashMap.getClass();
        PersistentHashMapBuilder persistentHashMapBuilder = new PersistentHashMapBuilder(persistentHashMap);
        persistentHashMapBuilder.putAll(persistentMap2);
        PersistentHashMap persistentHashMapBuild = persistentHashMapBuilder.build();
        startGroup(204, Utf8.providerMaps);
        changed(persistentHashMapBuild);
        changed(persistentMap2);
        end(false);
        return persistentHashMapBuild;
    }

    public final void updateValue(Object obj) {
        boolean z = this.inserting;
        Set set = this.abandonSet;
        if (z) {
            this.writer.update(obj);
            if (obj instanceof RememberObserver) {
                record(new C00331(0, obj));
                set.add(obj);
                return;
            }
            return;
        }
        SlotReader slotReader = this.reader;
        int iAccess$slotAnchor = slotReader.currentSlot - _UtilKt.access$slotAnchor(slotReader.groups, slotReader.parent);
        int i = 1;
        int i2 = iAccess$slotAnchor - 1;
        if (obj instanceof RememberObserver) {
            set.add(obj);
        }
        recordSlotTableOperation(true, new AnonymousClass3(i2, i, obj));
    }

    public final int updatedNodeCount(int i) {
        int i2;
        Integer num;
        if (i >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.reader.nodeCount(i) : i2;
        }
        HashMap map = this.nodeCountVirtualOverrides;
        if (map == null || (num = (Integer) map.get(Integer.valueOf(i))) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void useNode() {
        if (!this.nodeExpected) {
            Utf8.composeRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
            throw null;
        }
        this.nodeExpected = false;
        if (!(!this.inserting)) {
            Utf8.composeRuntimeError("useNode() called while inserting".toString());
            throw null;
        }
        SlotReader slotReader = this.reader;
        Object objNode = slotReader.node(slotReader.parent);
        this.downNodes.push(objNode);
        if (this.reusing && (objNode instanceof ComposeNodeLifecycleCallback)) {
            recordApplierOperation(C00342.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.ComposerImpl$createNode$3, reason: invalid class name */
    public final class AnonymousClass3 extends Lambda implements Function3 {
        public final /* synthetic */ Object $groupAnchor;
        public final /* synthetic */ int $insertIndex;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(int i, int i2, Object obj) {
            super(3);
            this.$r8$classId = i2;
            this.$groupAnchor = obj;
            this.$insertIndex = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                    break;
                default:
                    invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                    break;
            }
            return unit;
        }

        public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
            RecomposeScopeImpl recomposeScopeImpl;
            CompositionImpl compositionImpl;
            int i = this.$r8$classId;
            int i2 = this.$insertIndex;
            Object obj = this.$groupAnchor;
            switch (i) {
                case 0:
                    Object objNode = slotWriter.node(slotWriter.anchorIndex((Anchor) obj));
                    applier.up();
                    applier.insertBottomUp(i2, objNode);
                    break;
                default:
                    if (obj instanceof RememberObserver) {
                        rememberEventDispatcher.remembering((RememberObserver) obj);
                    }
                    Object obj2 = slotWriter.set(i2, obj);
                    if (!(obj2 instanceof RememberObserver)) {
                        if ((obj2 instanceof RecomposeScopeImpl) && (compositionImpl = (recomposeScopeImpl = (RecomposeScopeImpl) obj2).composition) != null) {
                            recomposeScopeImpl.composition = null;
                            recomposeScopeImpl.trackedInstances = null;
                            recomposeScopeImpl.trackedDependencies = null;
                            compositionImpl.pendingInvalidScopes = true;
                            break;
                        }
                    } else {
                        rememberEventDispatcher.forgetting((RememberObserver) obj2);
                        break;
                    }
                    break;
            }
        }
    }

    public final boolean changed(int i) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Integer) && i == ((Number) objNextSlot).intValue()) {
            return false;
        }
        updateValue(Integer.valueOf(i));
        return true;
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.ComposerImpl$updateValue$1, reason: invalid class name and case insensitive filesystem */
    public final class C00331 extends Lambda implements Function3 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C00331(int i, Object obj) {
            super(3);
            this.$r8$classId = i;
            this.$value = obj;
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                    break;
                case 1:
                    invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                    break;
                default:
                    invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                    break;
            }
            return unit;
        }

        public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
            int i = this.$r8$classId;
            Object obj = this.$value;
            switch (i) {
                case 0:
                    rememberEventDispatcher.remembering((RememberObserver) obj);
                    break;
                case 1:
                    ComposeNodeLifecycleCallback composeNodeLifecycleCallback = (ComposeNodeLifecycleCallback) obj;
                    ArrayList arrayList = rememberEventDispatcher.deactivating;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        rememberEventDispatcher.deactivating = arrayList;
                    }
                    arrayList.add(composeNodeLifecycleCallback);
                    break;
                default:
                    slotWriter.updateAux(obj);
                    break;
            }
        }
    }

    public final boolean changed(long j) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Long) && j == ((Number) objNextSlot).longValue()) {
            return false;
        }
        updateValue(Long.valueOf(j));
        return true;
    }

    public final boolean changed(Object obj) {
        if (UnsignedKt.areEqual(nextSlot(), obj)) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final boolean changed(boolean z) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Boolean) && z == ((Boolean) objNextSlot).booleanValue()) {
            return false;
        }
        updateValue(Boolean.valueOf(z));
        return true;
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.ComposerImpl$useNode$2, reason: invalid class name and case insensitive filesystem */
    public final class C00342 extends Lambda implements Function3 {
        public final /* synthetic */ int $r8$classId;
        public static final C00342 INSTANCE$1 = new C00342(1);
        public static final C00342 INSTANCE$2 = new C00342(2);
        public static final C00342 INSTANCE$3 = new C00342(3);
        public static final C00342 INSTANCE$4 = new C00342(4);
        public static final C00342 INSTANCE$5 = new C00342(5);
        public static final C00342 INSTANCE$6 = new C00342(6);
        public static final C00342 INSTANCE$7 = new C00342(7);
        public static final C00342 INSTANCE$8 = new C00342(8);
        public static final C00342 INSTANCE$9 = new C00342(9);
        public static final C00342 INSTANCE$10 = new C00342(10);
        public static final C00342 INSTANCE$11 = new C00342(11);
        public static final C00342 INSTANCE$12 = new C00342(12);
        public static final C00342 INSTANCE$13 = new C00342(13);
        public static final C00342 INSTANCE$14 = new C00342(14);
        public static final C00342 INSTANCE$15 = new C00342(15);
        public static final C00342 INSTANCE$16 = new C00342(16);
        public static final C00342 INSTANCE$17 = new C00342(17);
        public static final C00342 INSTANCE$18 = new C00342(18);
        public static final C00342 INSTANCE$19 = new C00342(19);
        public static final C00342 INSTANCE = new C00342(0);
        public static final C00342 INSTANCE$20 = new C00342(20);
        public static final C00342 INSTANCE$21 = new C00342(21);
        public static final C00342 INSTANCE$22 = new C00342(22);
        public static final C00342 INSTANCE$23 = new C00342(23);
        public static final C00342 INSTANCE$24 = new C00342(24);
        public static final C00342 INSTANCE$25 = new C00342(25);
        public static final C00342 INSTANCE$26 = new C00342(26);
        public static final C00342 INSTANCE$27 = new C00342(27);
        public static final C00342 INSTANCE$28 = new C00342(28);
        public static final C00342 INSTANCE$29 = new C00342(29);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C00342(int i) {
            super(3);
            this.$r8$classId = i;
        }

        public final Modifier invoke(Modifier modifier, Composer composer) {
            Modifier minimumTouchTargetModifier = Modifier.Companion.$$INSTANCE;
            int i = 0;
            switch (this.$r8$classId) {
                case 11:
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    composerImpl.startReplaceableGroup(-2126899193);
                    long j = ((TextSelectionColors) composerImpl.consume(TextSelectionColorsKt.LocalTextSelectionColors)).handleColor;
                    Color color = new Color(j);
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged = composerImpl.changed(color);
                    Object objNextSlot = composerImpl.nextSlot();
                    if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                        objNextSlot = new CoreTextFieldKt$TextFieldCursorHandle$2$1(j, 1);
                        composerImpl.updateValue(objNextSlot);
                    }
                    composerImpl.end(false);
                    Modifier modifierThen = modifier.then(_UtilKt.composed(minimumTouchTargetModifier, SaversKt$ColorSaver$2.INSTANCE$3, new DrawModifierKt$drawWithCache$2(i, (Function1) objNextSlot)));
                    composerImpl.end(false);
                    return modifierThen;
                default:
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    composerImpl2.startReplaceableGroup(-1937671640);
                    if (((Boolean) composerImpl2.consume(TouchTargetKt.LocalMinimumTouchTargetEnforcement)).booleanValue()) {
                        minimumTouchTargetModifier = new MinimumTouchTargetModifier(((ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration)).mo355getMinimumTouchTargetSizeMYxV2XQ());
                    }
                    composerImpl2.end(false);
                    return minimumTouchTargetModifier;
            }
        }

        public final void invoke$1(Composer composer, int i) {
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            switch (this.$r8$classId) {
                case 26:
                    if ((i & 81) == 16) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    I18nImpl t = TextKt.getT(composer);
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -586915619, 1157296644, t);
                    Object objNextSlot = composerImpl2.nextSlot();
                    if (zM || objNextSlot == artificialStackFrames) {
                        objNextSlot = t.RES.getString(R.string.i18n_startup_core_status_reset_launch_mode);
                        composerImpl2.updateValue(objNextSlot);
                    }
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
                case 27:
                    if ((i & 81) == 16) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        }
                    }
                    I18nImpl t2 = TextKt.getT(composer);
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    boolean zM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl4, 1466136456, 1157296644, t2);
                    Object objNextSlot2 = composerImpl4.nextSlot();
                    if (zM2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = t2.RES.getString(R.string.i18n_startup_core_status_open_bug_report);
                        composerImpl4.updateValue(objNextSlot2);
                    }
                    composerImpl4.end(false);
                    composerImpl4.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
                default:
                    if ((i & 81) == 16) {
                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                        if (composerImpl5.getSkipping()) {
                            composerImpl5.skipToGroupEnd();
                        }
                    }
                    I18nImpl t3 = TextKt.getT(composer);
                    ComposerImpl composerImpl6 = (ComposerImpl) composer;
                    boolean zM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, -756822373, 1157296644, t3);
                    Object objNextSlot3 = composerImpl6.nextSlot();
                    if (zM3 || objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = t3.RES.getString(R.string.i18n_components_popups_cancel);
                        composerImpl6.updateValue(objNextSlot3);
                    }
                    composerImpl6.end(false);
                    composerImpl6.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
            }
        }

        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
        public final MeasureResult m163invoke3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
            EmptyMap emptyMap = EmptyMap.INSTANCE;
            switch (this.$r8$classId) {
                case 1:
                    final Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(j);
                    final int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(ClipScrollableContainerKt.MaxSupportedElevation * 2);
                    final int i = 0;
                    return measureScope.layout(placeableMo333measureBRTryo0.getMeasuredWidth() - iMo30roundToPx0680j_4, placeableMo333measureBRTryo0.getMeasuredHeight() - iMo30roundToPx0680j_4, emptyMap, new Function1() { // from class: androidx.compose.foundation.AndroidOverscrollKt$StretchOverscrollNonClippingLayer$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i) {
                                case 0:
                                    invoke((Placeable.PlacementScope) obj);
                                    break;
                                default:
                                    invoke((Placeable.PlacementScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(Placeable.PlacementScope placementScope) {
                            Placeable placeable = placeableMo333measureBRTryo0;
                            int i2 = i;
                            int i3 = iMo30roundToPx0680j_4;
                            switch (i2) {
                                case 0:
                                    int i4 = (-i3) / 2;
                                    Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, i4 - ((placeable.width - placeable.getMeasuredWidth()) / 2), i4 - ((placeable.height - placeable.getMeasuredHeight()) / 2), null, 12);
                                    break;
                                default:
                                    int i5 = i3 / 2;
                                    Placeable.PlacementScope.place$default(placementScope, placeable, i5, i5);
                                    break;
                            }
                        }
                    });
                default:
                    final Placeable placeableMo333measureBRTryo02 = measurable.mo333measureBRTryo0(j);
                    final int iMo30roundToPx0680j_42 = measureScope.mo30roundToPx0680j_4(ClipScrollableContainerKt.MaxSupportedElevation * 2);
                    final int i2 = 1;
                    return measureScope.layout(placeableMo333measureBRTryo02.width + iMo30roundToPx0680j_42, placeableMo333measureBRTryo02.height + iMo30roundToPx0680j_42, emptyMap, new Function1() { // from class: androidx.compose.foundation.AndroidOverscrollKt$StretchOverscrollNonClippingLayer$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            Unit unit = Unit.INSTANCE;
                            switch (i2) {
                                case 0:
                                    invoke((Placeable.PlacementScope) obj);
                                    break;
                                default:
                                    invoke((Placeable.PlacementScope) obj);
                                    break;
                            }
                            return unit;
                        }

                        public final void invoke(Placeable.PlacementScope placementScope) {
                            Placeable placeable = placeableMo333measureBRTryo02;
                            int i22 = i2;
                            int i3 = iMo30roundToPx0680j_42;
                            switch (i22) {
                                case 0:
                                    int i4 = (-i3) / 2;
                                    Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, i4 - ((placeable.width - placeable.getMeasuredWidth()) / 2), i4 - ((placeable.height - placeable.getMeasuredHeight()) / 2), null, 12);
                                    break;
                                default:
                                    int i5 = i3 / 2;
                                    Placeable.PlacementScope.place$default(placementScope, placeable, i5, i5);
                                    break;
                            }
                        }
                    });
            }
        }

        public final Integer invoke(int i, int i2, List list) {
            switch (this.$r8$classId) {
                case 3:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$2, ScrollState$Companion$Saver$1.INSTANCE$3, i, i2, 1, 2));
                case 4:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$4, ScrollState$Companion$Saver$1.INSTANCE$5, i, i2, 1, 1));
                case 5:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$6, ScrollState$Companion$Saver$1.INSTANCE$7, i, i2, 1, 2));
                case 6:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$8, ScrollState$Companion$Saver$1.INSTANCE$9, i, i2, 1, 1));
                case 7:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$10, ScrollState$Companion$Saver$1.INSTANCE$11, i, i2, 2, 2));
                case 8:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$12, ScrollState$Companion$Saver$1.INSTANCE$13, i, i2, 2, 1));
                case 9:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$14, ScrollState$Companion$Saver$1.INSTANCE$15, i, i2, 2, 2));
                default:
                    return Integer.valueOf(Sui.access$intrinsicSize(list, ScrollState$Companion$Saver$1.INSTANCE$16, ScrollState$Companion$Saver$1.INSTANCE$17, i, i2, 2, 1));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01fa  */
        @Override // kotlin.jvm.functions.Function3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22, java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 984
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.C00342.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
            switch (this.$r8$classId) {
                case 0:
                    LayoutNode layoutNode = (LayoutNode) ((ComposeNodeLifecycleCallback) applier.getCurrent());
                    if (layoutNode.deactivated) {
                        layoutNode.deactivated = false;
                    } else {
                        layoutNode.resetModifierState();
                    }
                    layoutNode.nodes.attach();
                    return;
                case 19:
                    ComposerImpl.insertMovableContentGuarded$positionToParentOf(slotWriter, applier, 0);
                    slotWriter.endGroup();
                    return;
                case 20:
                    slotWriter.endGroup();
                    return;
                case 21:
                    Utf8.removeCurrentGroup(slotWriter, rememberEventDispatcher);
                    return;
                case 22:
                    if (!(slotWriter.insertCount == 0)) {
                        Utf8.composeRuntimeError("Cannot reset when inserting".toString());
                        throw null;
                    }
                    slotWriter.recalculateMarks();
                    slotWriter.currentGroup = 0;
                    slotWriter.currentGroupEnd = (slotWriter.groups.length / 5) - slotWriter.groupGapLen;
                    slotWriter.currentSlot = 0;
                    slotWriter.currentSlotEnd = 0;
                    slotWriter.nodeCount = 0;
                    return;
                case 23:
                    slotWriter.skipToGroupEnd();
                    return;
                default:
                    slotWriter.ensureStarted(0);
                    return;
            }
        }

        public final void invoke(Function2 function2, Composer composer, int i) {
            switch (this.$r8$classId) {
                case 12:
                    if ((i & 14) == 0) {
                        i |= ((ComposerImpl) composer).changedInstance(function2) ? 4 : 2;
                    }
                    if ((i & 91) == 18) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i & 14));
                    break;
                case 13:
                    if ((i & 14) == 0) {
                        i |= ((ComposerImpl) composer).changedInstance(function2) ? 4 : 2;
                    }
                    if ((i & 91) == 18) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i & 14));
                    break;
                case 14:
                    if ((i & 14) == 0) {
                        i |= ((ComposerImpl) composer).changedInstance(function2) ? 4 : 2;
                    }
                    if ((i & 91) == 18) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i & 14));
                    break;
                case 15:
                    if ((i & 14) == 0) {
                        i |= ((ComposerImpl) composer).changedInstance(function2) ? 4 : 2;
                    }
                    if ((i & 91) == 18) {
                        ComposerImpl composerImpl4 = (ComposerImpl) composer;
                        if (composerImpl4.getSkipping()) {
                            composerImpl4.skipToGroupEnd();
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i & 14));
                    break;
                default:
                    if ((i & 14) == 0) {
                        i |= ((ComposerImpl) composer).changedInstance(function2) ? 4 : 2;
                    }
                    if ((i & 91) == 18) {
                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                        if (composerImpl5.getSkipping()) {
                            composerImpl5.skipToGroupEnd();
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i & 14));
                    break;
            }
        }
    }
}
