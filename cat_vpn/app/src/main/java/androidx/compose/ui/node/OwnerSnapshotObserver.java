package androidx.compose.ui.node;

import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.platform.AndroidComposeView$focusOwner$1;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;

/* JADX INFO: loaded from: classes.dex */
public final class OwnerSnapshotObserver {
    public final SnapshotStateObserver observer;
    public final AndroidComposeView$semanticsModifier$1 onCommitAffectingLookaheadMeasure = AndroidComposeView$semanticsModifier$1.INSTANCE$12;
    public final AndroidComposeView$semanticsModifier$1 onCommitAffectingMeasure = AndroidComposeView$semanticsModifier$1.INSTANCE$13;
    public final AndroidComposeView$semanticsModifier$1 onCommitAffectingLayout = AndroidComposeView$semanticsModifier$1.INSTANCE$8;
    public final AndroidComposeView$semanticsModifier$1 onCommitAffectingLayoutModifier = AndroidComposeView$semanticsModifier$1.INSTANCE$9;
    public final AndroidComposeView$semanticsModifier$1 onCommitAffectingLayoutModifierInLookahead = AndroidComposeView$semanticsModifier$1.INSTANCE$10;
    public final AndroidComposeView$semanticsModifier$1 onCommitAffectingLookaheadLayout = AndroidComposeView$semanticsModifier$1.INSTANCE$11;

    public OwnerSnapshotObserver(AndroidComposeView$focusOwner$1 androidComposeView$focusOwner$1) {
        this.observer = new SnapshotStateObserver(androidComposeView$focusOwner$1);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0028 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000d, B:7:0x0010, B:16:0x0024, B:18:0x0028, B:13:0x001f), top: B:33:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void observeReads$ui_release(androidx.compose.ui.node.OwnerScope r11, kotlin.jvm.functions.Function1 r12, kotlin.jvm.functions.Function0 r13) {
        /*
            r10 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r10.observer
            androidx.compose.runtime.collection.MutableVector r1 = r0.observedScopeMaps
            monitor-enter(r1)
            androidx.compose.runtime.collection.MutableVector r2 = r0.observedScopeMaps     // Catch: java.lang.Throwable -> L81
            int r3 = r2.size     // Catch: java.lang.Throwable -> L81
            r4 = 1
            r5 = 0
            if (r3 <= 0) goto L23
            java.lang.Object[] r6 = r2.content     // Catch: java.lang.Throwable -> L81
            r7 = r5
        L10:
            r8 = r6[r7]     // Catch: java.lang.Throwable -> L81
            r9 = r8
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r9 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r9     // Catch: java.lang.Throwable -> L81
            kotlin.jvm.functions.Function1 r9 = r9.onChanged     // Catch: java.lang.Throwable -> L81
            if (r9 != r12) goto L1b
            r9 = r4
            goto L1c
        L1b:
            r9 = r5
        L1c:
            if (r9 == 0) goto L1f
            goto L24
        L1f:
            int r7 = r7 + 1
            if (r7 < r3) goto L10
        L23:
            r8 = 0
        L24:
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r8 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r8     // Catch: java.lang.Throwable -> L81
            if (r8 != 0) goto L33
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r8 = new androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap     // Catch: java.lang.Throwable -> L81
            okio.Utf8.beforeCheckcastToFunctionOfArity(r4, r12)     // Catch: java.lang.Throwable -> L81
            r8.<init>(r12)     // Catch: java.lang.Throwable -> L81
            r2.add(r8)     // Catch: java.lang.Throwable -> L81
        L33:
            monitor-exit(r1)
            boolean r12 = r0.isPaused
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r1 = r0.currentMap
            r0.isPaused = r5     // Catch: java.lang.Throwable -> L7b
            r0.currentMap = r8     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r2 = r8.currentScope     // Catch: java.lang.Throwable -> L7b
            androidx.compose.runtime.collection.IdentityArrayIntMap r3 = r8.currentScopeReads     // Catch: java.lang.Throwable -> L7b
            int r4 = r8.currentToken     // Catch: java.lang.Throwable -> L7b
            r8.currentScope = r11     // Catch: java.lang.Throwable -> L7b
            kotlinx.serialization.json.internal.JsonPath r5 = r8.scopeToValues     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r11 = r5.get(r11)     // Catch: java.lang.Throwable -> L7b
            androidx.compose.runtime.collection.IdentityArrayIntMap r11 = (androidx.compose.runtime.collection.IdentityArrayIntMap) r11     // Catch: java.lang.Throwable -> L7b
            r8.currentScopeReads = r11     // Catch: java.lang.Throwable -> L7b
            int r11 = r8.currentToken     // Catch: java.lang.Throwable -> L7b
            r5 = -1
            if (r11 != r5) goto L5d
            androidx.compose.runtime.snapshots.Snapshot r11 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()     // Catch: java.lang.Throwable -> L7b
            int r11 = r11.getId()     // Catch: java.lang.Throwable -> L7b
            r8.currentToken = r11     // Catch: java.lang.Throwable -> L7b
        L5d:
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1 r11 = r8.derivedStateEnterObserver     // Catch: java.lang.Throwable -> L7b
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateExitObserver$1 r5 = r8.derivedStateExitObserver     // Catch: java.lang.Throwable -> L7b
            androidx.compose.ui.node.NodeCoordinator$invoke$1 r6 = new androidx.compose.ui.node.NodeCoordinator$invoke$1     // Catch: java.lang.Throwable -> L7b
            r7 = 10
            r6.<init>(r0, r7, r13)     // Catch: java.lang.Throwable -> L7b
            okio._UtilKt.observeDerivedStateRecalculations(r11, r5, r6)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r11 = r8.currentScope     // Catch: java.lang.Throwable -> L7b
            androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.access$clearObsoleteStateReads(r8, r11)     // Catch: java.lang.Throwable -> L7b
            r8.currentScope = r2     // Catch: java.lang.Throwable -> L7b
            r8.currentScopeReads = r3     // Catch: java.lang.Throwable -> L7b
            r8.currentToken = r4     // Catch: java.lang.Throwable -> L7b
            r0.currentMap = r1
            r0.isPaused = r12
            return
        L7b:
            r11 = move-exception
            r0.currentMap = r1
            r0.isPaused = r12
            throw r11
        L81:
            r11 = move-exception
            monitor-exit(r1)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.OwnerSnapshotObserver.observeReads$ui_release(androidx.compose.ui.node.OwnerScope, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):void");
    }
}
