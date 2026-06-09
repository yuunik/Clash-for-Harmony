package androidx.compose.ui.platform;

import androidx.compose.material.ripple.AndroidRippleIndicationInstance;
import androidx.compose.material.ripple.RippleHostView;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ThreadMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.input.pointer.NodeParent;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.text.caches.LruCache;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.core.graphics.Insets;
import com.github.kr328.clash.core.bridge.Dispatcher$Receiver;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import net.lingala.zip4j.crypto.Encrypter;
import net.lingala.zip4j.crypto.engine.ZipCryptoEngine;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.DigitalSignature;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class WeakCache implements Encrypter {
    public final /* synthetic */ int $r8$classId;
    public Object referenceQueue;
    public Object values;

    public WeakCache(int i) {
        this.$r8$classId = i;
        if (i == 2) {
            this.values = new LinkedHashMap();
            this.referenceQueue = new LinkedHashMap();
            return;
        }
        if (i == 3) {
            this.values = new AtomicReference(Sui.emptyThreadMap);
            this.referenceQueue = new Object();
            return;
        }
        if (i == 6) {
            this.values = new Alignment.Companion();
            this.referenceQueue = new LruCache();
        } else if (i == 9) {
            this.values = new LinkedHashMap();
            this.referenceQueue = new AtomicInteger(0);
        } else if (i != 11) {
            this.values = new MutableVector(new Reference[16]);
            this.referenceQueue = new ReferenceQueue();
        } else {
            this.values = new ArrayList();
            this.referenceQueue = new DigitalSignature();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX INFO: renamed from: addHitPath-KNwqfcY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m414addHitPathKNwqfcY(long r13, androidx.compose.ui.node.HitTestResult r15) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.referenceQueue
            androidx.compose.ui.input.pointer.NodeParent r0 = (androidx.compose.ui.input.pointer.NodeParent) r0
            int r1 = r15.size
            r2 = 1
            r3 = 0
            r5 = r2
            r4 = r3
        La:
            if (r4 >= r1) goto L66
            java.lang.Object[] r6 = r15.values
            r6 = r6[r4]
            androidx.compose.ui.node.PointerInputModifierNode r6 = (androidx.compose.ui.node.PointerInputModifierNode) r6
            if (r5 == 0) goto L4e
            androidx.compose.runtime.collection.MutableVector r7 = r0.children
            int r8 = r7.size
            if (r8 <= 0) goto L2f
            java.lang.Object[] r7 = r7.content
            r9 = r3
        L1d:
            r10 = r7[r9]
            r11 = r10
            androidx.compose.ui.input.pointer.Node r11 = (androidx.compose.ui.input.pointer.Node) r11
            androidx.compose.ui.node.PointerInputModifierNode r11 = r11.pointerInputNode
            boolean r11 = kotlin.UnsignedKt.areEqual(r11, r6)
            if (r11 == 0) goto L2b
            goto L30
        L2b:
            int r9 = r9 + 1
            if (r9 < r8) goto L1d
        L2f:
            r10 = 0
        L30:
            androidx.compose.ui.input.pointer.Node r10 = (androidx.compose.ui.input.pointer.Node) r10
            if (r10 == 0) goto L4d
            r10.isIn = r2
            androidx.compose.ui.input.pointer.PointerId r0 = new androidx.compose.ui.input.pointer.PointerId
            r0.<init>(r13)
            androidx.compose.runtime.collection.MutableVector r6 = r10.pointerIds
            boolean r0 = r6.contains(r0)
            if (r0 != 0) goto L4b
            androidx.compose.ui.input.pointer.PointerId r0 = new androidx.compose.ui.input.pointer.PointerId
            r0.<init>(r13)
            r6.add(r0)
        L4b:
            r0 = r10
            goto L63
        L4d:
            r5 = r3
        L4e:
            androidx.compose.ui.input.pointer.Node r7 = new androidx.compose.ui.input.pointer.Node
            r7.<init>(r6)
            androidx.compose.ui.input.pointer.PointerId r6 = new androidx.compose.ui.input.pointer.PointerId
            r6.<init>(r13)
            androidx.compose.runtime.collection.MutableVector r8 = r7.pointerIds
            r8.add(r6)
            androidx.compose.runtime.collection.MutableVector r0 = r0.children
            r0.add(r7)
            r0 = r7
        L63:
            int r4 = r4 + 1
            goto La
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.WeakCache.m414addHitPathKNwqfcY(long, androidx.compose.ui.node.HitTestResult):void");
    }

    public final void clearWeakReferences() {
        Reference referencePoll;
        do {
            referencePoll = ((ReferenceQueue) this.referenceQueue).poll();
            if (referencePoll != null) {
                ((MutableVector) this.values).remove(referencePoll);
            }
        } while (referencePoll != null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object dispatchMessage(com.github.kr328.clash.core.bridge.Message r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.github.kr328.clash.core.bridge.Dispatcher$dispatchMessage$1
            if (r0 == 0) goto L13
            r0 = r9
            com.github.kr328.clash.core.bridge.Dispatcher$dispatchMessage$1 r0 = (com.github.kr328.clash.core.bridge.Dispatcher$dispatchMessage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.github.kr328.clash.core.bridge.Dispatcher$dispatchMessage$1 r0 = new com.github.kr328.clash.core.bridge.Dispatcher$dispatchMessage$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5b
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r7.values
            java.util.Map r9 = (java.util.Map) r9
            monitor-enter(r9)
            java.lang.Object r2 = r7.values     // Catch: java.lang.Throwable -> L66
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L66
            long r4 = r8.callId     // Catch: java.lang.Throwable -> L66
            java.lang.Long r6 = new java.lang.Long     // Catch: java.lang.Throwable -> L66
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L66
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Throwable -> L66
            com.github.kr328.clash.core.bridge.Dispatcher$Receiver r2 = (com.github.kr328.clash.core.bridge.Dispatcher$Receiver) r2     // Catch: java.lang.Throwable -> L66
            r4 = 0
            if (r2 == 0) goto L4e
            kotlinx.coroutines.channels.BufferedChannel r2 = r2.messages     // Catch: java.lang.Throwable -> L66
            goto L4f
        L4e:
            r2 = r4
        L4f:
            monitor-exit(r9)
            if (r2 == 0) goto L5d
            r0.label = r3
            java.lang.Object r8 = r2.send(r8, r0)
            if (r8 != r1) goto L5b
            return r1
        L5b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L5d:
            if (r4 == 0) goto L60
            goto L61
        L60:
            r3 = 0
        L61:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        L66:
            r8 = move-exception
            monitor-exit(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.WeakCache.dispatchMessage(com.github.kr328.clash.core.bridge.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final byte encryptByte(byte b) {
        Object obj = this.values;
        int i = ((ZipCryptoEngine) obj).keys[2] | 2;
        byte b2 = (byte) ((((byte) ((i * (i ^ 1)) >>> 8)) & 255) ^ b);
        ((ZipCryptoEngine) obj).updateKeys(b);
        return b2;
    }

    @Override // net.lingala.zip4j.crypto.Encrypter
    public final int encryptData(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 < 0) {
            throw new ZipException("invalid length specified to decrpyt data");
        }
        for (int i3 = i; i3 < i + i2; i3++) {
            bArr[i3] = encryptByte(bArr[i3]);
        }
        return i2;
    }

    public final Object get() {
        ThreadMap threadMap = (ThreadMap) ((AtomicReference) this.values).get();
        int iFind = threadMap.find(Thread.currentThread().getId());
        if (iFind >= 0) {
            return threadMap.values[iFind];
        }
        return null;
    }

    public final Dispatcher$Receiver newReceiver(long j) {
        Dispatcher$Receiver dispatcher$Receiver = new Dispatcher$Receiver(this, j);
        synchronized (((Map) this.values)) {
            if (((Map) this.values).containsKey(Long.valueOf(j))) {
                throw new IllegalStateException("Call id " + j + " existed");
            }
            ((Map) this.values).put(Long.valueOf(j), dispatcher$Receiver);
        }
        return dispatcher$Receiver;
    }

    public final void remove(AndroidRippleIndicationInstance androidRippleIndicationInstance) {
        RippleHostView rippleHostView = (RippleHostView) ((Map) this.values).get(androidRippleIndicationInstance);
        if (rippleHostView != null) {
        }
        ((Map) this.values).remove(androidRippleIndicationInstance);
    }

    public final void set(Object obj) {
        boolean z;
        long id = Thread.currentThread().getId();
        synchronized (this.referenceQueue) {
            ThreadMap threadMap = (ThreadMap) ((AtomicReference) this.values).get();
            int iFind = threadMap.find(id);
            if (iFind < 0) {
                z = false;
            } else {
                threadMap.values[iFind] = obj;
                z = true;
            }
            if (z) {
                return;
            }
            ((AtomicReference) this.values).set(threadMap.newWith(id, obj));
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 8:
                return "Bounds{lower=" + ((Insets) this.values) + " upper=" + ((Insets) this.referenceQueue) + "}";
            default:
                return super.toString();
        }
    }

    public WeakCache(MutableVector mutableVector, LayoutNode$_foldedChildren$1 layoutNode$_foldedChildren$1) {
        this.$r8$classId = 5;
        this.values = mutableVector;
        this.referenceQueue = layoutNode$_foldedChildren$1;
    }

    public WeakCache(InnerNodeCoordinator innerNodeCoordinator) {
        this.$r8$classId = 4;
        this.values = innerNodeCoordinator;
        this.referenceQueue = new NodeParent();
    }

    public WeakCache(WeakCache weakCache, TextFieldValue textFieldValue) {
        this.$r8$classId = 1;
        this.values = weakCache;
        this.referenceQueue = textFieldValue;
    }

    public /* synthetic */ WeakCache(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.values = obj;
        this.referenceQueue = obj2;
    }

    public WeakCache(char[] cArr, long j) throws ZipException {
        this.$r8$classId = 10;
        ZipCryptoEngine zipCryptoEngine = new ZipCryptoEngine();
        this.values = zipCryptoEngine;
        if (cArr != null && cArr.length > 0) {
            zipCryptoEngine.initKeys(cArr);
            byte[] bArr = new byte[12];
            SecureRandom secureRandom = new SecureRandom();
            for (int i = 0; i < 12; i++) {
                bArr[i] = encryptByte((byte) secureRandom.nextInt(256));
            }
            this.referenceQueue = bArr;
            ((ZipCryptoEngine) this.values).initKeys(cArr);
            byte[] bArr2 = (byte[]) this.referenceQueue;
            bArr2[11] = (byte) (j >>> 24);
            bArr2[10] = (byte) (j >>> 16);
            encryptData(bArr2, 0, bArr2.length);
            return;
        }
        throw new ZipException("input password is null or empty, cannot initialize standard encrypter");
    }
}
