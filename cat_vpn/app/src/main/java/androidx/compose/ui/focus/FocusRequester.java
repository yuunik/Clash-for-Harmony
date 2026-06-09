package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;

/* JADX INFO: loaded from: classes.dex */
public final class FocusRequester {
    public final MutableVector focusRequesterNodes = new MutableVector(new FocusRequesterModifierNode[16]);
    public static final FocusRequester Default = new FocusRequester();
    public static final FocusRequester Cancel = new FocusRequester();

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0042, code lost:
    
        rikka.sui.Sui.access$addLayoutNodeChildren(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0042, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean findFocusTarget$ui_release(kotlin.jvm.functions.Function1 r9) {
        /*
            r8 = this;
            androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.Default
            boolean r0 = kotlin.UnsignedKt.areEqual(r8, r0)
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r0 == 0) goto La3
            androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.Cancel
            boolean r0 = kotlin.UnsignedKt.areEqual(r8, r0)
            r0 = r0 ^ r1
            if (r0 == 0) goto L99
            androidx.compose.runtime.collection.MutableVector r0 = r8.focusRequesterNodes
            boolean r2 = r0.isNotEmpty()
            if (r2 == 0) goto L8d
            int r2 = r0.size
            r3 = 0
            if (r2 <= 0) goto L8c
            java.lang.Object[] r0 = r0.content
            r4 = r3
        L25:
            r5 = r0[r3]
            androidx.compose.ui.focus.FocusRequesterModifierNode r5 = (androidx.compose.ui.focus.FocusRequesterModifierNode) r5
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            androidx.compose.ui.Modifier$Node r5 = r5.node
            boolean r6 = r5.isAttached
            if (r6 == 0) goto L80
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r6.<init>(r7)
            androidx.compose.ui.Modifier$Node r7 = r5.child
            if (r7 != 0) goto L3f
            goto L57
        L3f:
            r6.add(r7)
        L42:
            boolean r5 = r6.isNotEmpty()
            if (r5 == 0) goto L7a
            int r5 = r6.size
            int r5 = r5 - r1
            java.lang.Object r5 = r6.removeAt(r5)
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            int r7 = r5.aggregateChildKindSet
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 != 0) goto L5b
        L57:
            rikka.sui.Sui.access$addLayoutNodeChildren(r6, r5)
            goto L42
        L5b:
            if (r5 == 0) goto L42
            int r7 = r5.kindSet
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L77
            boolean r7 = r5 instanceof androidx.compose.ui.focus.FocusTargetModifierNode
            if (r7 == 0) goto L42
            androidx.compose.ui.focus.FocusTargetModifierNode r5 = (androidx.compose.ui.focus.FocusTargetModifierNode) r5
            java.lang.Object r5 = r9.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L42
            r4 = r1
            goto L7a
        L77:
            androidx.compose.ui.Modifier$Node r5 = r5.child
            goto L5b
        L7a:
            int r3 = r3 + 1
            if (r3 < r2) goto L25
            r3 = r4
            goto L8c
        L80:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L8c:
            return r3
        L8d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L99:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = r2.toString()
            r9.<init>(r0)
            throw r9
        La3:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = r2.toString()
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusRequester.findFocusTarget$ui_release(kotlin.jvm.functions.Function1):boolean");
    }
}
