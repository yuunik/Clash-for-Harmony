package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.collection.IdentityArrayIntMap;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.ComposedModifierKt$materialize$result$1;
import androidx.compose.ui.platform.AndroidComposeView$focusOwner$1;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.SharingConfig;
import kotlinx.serialization.json.internal.JsonPath;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateObserver {
    public Snapshot$Companion$registerApplyObserver$2 applyUnsubscribe;
    public ObservedScopeMap currentMap;
    public boolean isPaused;
    public final Function1 onChangedExecutor;
    public boolean sendingNotifications;
    public final AtomicReference pendingChanges = new AtomicReference(null);
    public final ComposedModifierKt$materialize$result$1 applyObserver = new ComposedModifierKt$materialize$result$1(7, this);
    public final MagnifierKt$magnifier$4.AnonymousClass3 readObserver = new MagnifierKt$magnifier$4.AnonymousClass3(23, this);
    public final MutableVector observedScopeMaps = new MutableVector(new ObservedScopeMap[16]);

    public final class ObservedScopeMap {
        public Object currentScope;
        public IdentityArrayIntMap currentScopeReads;
        public int deriveStateScopeCount;
        public final SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1 derivedStateEnterObserver;
        public final SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1 derivedStateExitObserver;
        public final Function1 onChanged;
        public int currentToken = -1;
        public final SharingConfig valueToScopes = new SharingConfig();
        public final JsonPath scopeToValues = new JsonPath((Object) null);
        public final IdentityArraySet invalidated = new IdentityArraySet();
        public final SharingConfig dependencyToDerivedStates = new SharingConfig();
        public final HashMap recordedDerivedStateValues = new HashMap();

        /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1] */
        /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1] */
        public ObservedScopeMap(Function1 function1) {
            this.onChanged = function1;
            final int i = 1;
            this.derivedStateEnterObserver = new Function1(this) { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1
                public final /* synthetic */ SnapshotStateObserver.ObservedScopeMap this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit = Unit.INSTANCE;
                    SnapshotStateObserver.ObservedScopeMap observedScopeMap = this.this$0;
                    int i2 = i;
                    switch (i2) {
                        case 0:
                            switch (i2) {
                                case 0:
                                    observedScopeMap.deriveStateScopeCount--;
                                    break;
                                default:
                                    observedScopeMap.deriveStateScopeCount++;
                                    break;
                            }
                            break;
                        default:
                            switch (i2) {
                                case 0:
                                    observedScopeMap.deriveStateScopeCount--;
                                    break;
                                default:
                                    observedScopeMap.deriveStateScopeCount++;
                                    break;
                            }
                            break;
                    }
                    return unit;
                }
            };
            final int i2 = 0;
            this.derivedStateExitObserver = new Function1(this) { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1
                public final /* synthetic */ SnapshotStateObserver.ObservedScopeMap this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit = Unit.INSTANCE;
                    SnapshotStateObserver.ObservedScopeMap observedScopeMap = this.this$0;
                    int i22 = i2;
                    switch (i22) {
                        case 0:
                            switch (i22) {
                                case 0:
                                    observedScopeMap.deriveStateScopeCount--;
                                    break;
                                default:
                                    observedScopeMap.deriveStateScopeCount++;
                                    break;
                            }
                            break;
                        default:
                            switch (i22) {
                                case 0:
                                    observedScopeMap.deriveStateScopeCount--;
                                    break;
                                default:
                                    observedScopeMap.deriveStateScopeCount++;
                                    break;
                            }
                            break;
                    }
                    return unit;
                }
            };
        }

        public static final void access$clearObsoleteStateReads(ObservedScopeMap observedScopeMap, Object obj) {
            IdentityArrayIntMap identityArrayIntMap = observedScopeMap.currentScopeReads;
            if (identityArrayIntMap != null) {
                int i = identityArrayIntMap.size;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj2 = identityArrayIntMap.keys[i3];
                    int i4 = identityArrayIntMap.values[i3];
                    boolean z = i4 != observedScopeMap.currentToken;
                    if (z) {
                        SharingConfig sharingConfig = observedScopeMap.valueToScopes;
                        sharingConfig.remove(obj2, obj);
                        if ((obj2 instanceof DerivedSnapshotState) && !sharingConfig.contains(obj2)) {
                            observedScopeMap.dependencyToDerivedStates.removeScope(obj2);
                            observedScopeMap.recordedDerivedStateValues.remove(obj2);
                        }
                    }
                    if (!z) {
                        if (i2 != i3) {
                            identityArrayIntMap.keys[i2] = obj2;
                            identityArrayIntMap.values[i2] = i4;
                        }
                        i2++;
                    }
                }
                int i5 = identityArrayIntMap.size;
                for (int i6 = i2; i6 < i5; i6++) {
                    identityArrayIntMap.keys[i6] = null;
                }
                identityArrayIntMap.size = i2;
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final boolean recordInvalidation(Set set) {
            int iFind;
            int iFind2;
            boolean z = false;
            for (Object obj : set) {
                SharingConfig sharingConfig = this.dependencyToDerivedStates;
                boolean zContains = sharingConfig.contains(obj);
                IdentityArraySet identityArraySet = this.invalidated;
                SharingConfig sharingConfig2 = this.valueToScopes;
                if (zContains && (iFind = sharingConfig.find(obj)) >= 0) {
                    IdentityArraySet identityArraySetScopeSetAt = sharingConfig.scopeSetAt(iFind);
                    int i = identityArraySetScopeSetAt.size;
                    for (int i2 = 0; i2 < i; i2++) {
                        DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) identityArraySetScopeSetAt.get(i2);
                        if (!UnsignedKt.areEqual(derivedSnapshotState.getCurrentValue(), this.recordedDerivedStateValues.get(derivedSnapshotState)) && (iFind2 = sharingConfig2.find(derivedSnapshotState)) >= 0) {
                            IdentityArraySet identityArraySetScopeSetAt2 = sharingConfig2.scopeSetAt(iFind2);
                            int i3 = identityArraySetScopeSetAt2.size;
                            int i4 = 0;
                            while (i4 < i3) {
                                identityArraySet.add(identityArraySetScopeSetAt2.get(i4));
                                i4++;
                                z = true;
                            }
                        }
                    }
                }
                int iFind3 = sharingConfig2.find(obj);
                if (iFind3 >= 0) {
                    IdentityArraySet identityArraySetScopeSetAt3 = sharingConfig2.scopeSetAt(iFind3);
                    int i5 = identityArraySetScopeSetAt3.size;
                    int i6 = 0;
                    while (i6 < i5) {
                        identityArraySet.add(identityArraySetScopeSetAt3.get(i6));
                        i6++;
                        z = true;
                    }
                }
            }
            return z;
        }

        public final void recordRead(Object obj) {
            if (this.deriveStateScopeCount > 0) {
                return;
            }
            Object obj2 = this.currentScope;
            IdentityArrayIntMap identityArrayIntMap = this.currentScopeReads;
            if (identityArrayIntMap == null) {
                identityArrayIntMap = new IdentityArrayIntMap();
                this.currentScopeReads = identityArrayIntMap;
                this.scopeToValues.set(obj2, identityArrayIntMap);
            }
            int iAdd = identityArrayIntMap.add(this.currentToken, obj);
            if ((obj instanceof DerivedSnapshotState) && iAdd != this.currentToken) {
                DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) obj;
                for (Object obj3 : derivedSnapshotState.getDependencies()) {
                    if (obj3 == null) {
                        break;
                    }
                    this.dependencyToDerivedStates.add(obj3, obj);
                }
                this.recordedDerivedStateValues.put(obj, derivedSnapshotState.getCurrentValue());
            }
            if (iAdd == -1) {
                this.valueToScopes.add(obj, obj2);
            }
        }

        public final void removeScopeIf() {
            AndroidComposeView$semanticsModifier$1 androidComposeView$semanticsModifier$1 = AndroidComposeView$semanticsModifier$1.INSTANCE$7;
            JsonPath jsonPath = this.scopeToValues;
            int i = jsonPath.currentDepth;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = jsonPath.currentObjectPath[i3];
                IdentityArrayIntMap identityArrayIntMap = (IdentityArrayIntMap) ((Object[]) jsonPath.indicies)[i3];
                Boolean bool = (Boolean) androidComposeView$semanticsModifier$1.invoke(obj);
                if (bool.booleanValue()) {
                    int i4 = identityArrayIntMap.size;
                    for (int i5 = 0; i5 < i4; i5++) {
                        Object obj2 = identityArrayIntMap.keys[i5];
                        int i6 = identityArrayIntMap.values[i5];
                        SharingConfig sharingConfig = this.valueToScopes;
                        sharingConfig.remove(obj2, obj);
                        if ((obj2 instanceof DerivedSnapshotState) && !sharingConfig.contains(obj2)) {
                            this.dependencyToDerivedStates.removeScope(obj2);
                            this.recordedDerivedStateValues.remove(obj2);
                        }
                    }
                }
                if (!bool.booleanValue()) {
                    if (i2 != i3) {
                        jsonPath.currentObjectPath[i2] = obj;
                        Object[] objArr = (Object[]) jsonPath.indicies;
                        objArr[i2] = objArr[i3];
                    }
                    i2++;
                }
            }
            int i7 = jsonPath.currentDepth;
            if (i7 > i2) {
                for (int i8 = i2; i8 < i7; i8++) {
                    jsonPath.currentObjectPath[i8] = null;
                    ((Object[]) jsonPath.indicies)[i8] = null;
                }
                jsonPath.currentDepth = i2;
            }
        }
    }

    public SnapshotStateObserver(AndroidComposeView$focusOwner$1 androidComposeView$focusOwner$1) {
        this.onChangedExecutor = androidComposeView$focusOwner$1;
    }

    public static final boolean access$drainChanges(SnapshotStateObserver snapshotStateObserver) {
        boolean z;
        Set set;
        boolean z2;
        synchronized (snapshotStateObserver.observedScopeMaps) {
            z = snapshotStateObserver.sendingNotifications;
        }
        if (z) {
            return false;
        }
        boolean z3 = false;
        while (true) {
            AtomicReference atomicReference = snapshotStateObserver.pendingChanges;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        Utf8.composeRuntimeError("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        z2 = true;
                        break;
                    }
                    if (atomicReference.get() != obj) {
                        z2 = false;
                        break;
                    }
                }
                if (z2) {
                    set2 = set;
                } else {
                    continue;
                }
            }
            if (set2 == null) {
                return z3;
            }
            synchronized (snapshotStateObserver.observedScopeMaps) {
                MutableVector mutableVector = snapshotStateObserver.observedScopeMaps;
                int i = mutableVector.size;
                if (i > 0) {
                    Object[] objArr = mutableVector.content;
                    int i2 = 0;
                    do {
                        z3 = ((ObservedScopeMap) objArr[i2]).recordInvalidation(set2) || z3;
                        i2++;
                    } while (i2 < i);
                }
            }
        }
    }
}
