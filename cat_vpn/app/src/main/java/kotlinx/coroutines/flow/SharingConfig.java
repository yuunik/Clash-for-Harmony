package kotlinx.coroutines.flow;

import androidx.compose.runtime.collection.IdentityArraySet;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.FilesKt__UtilsKt;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class SharingConfig {
    public Object context;
    public int extraBufferCapacity;
    public Serializable onBufferOverflow;
    public Object upstream;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable, java.lang.Object[]] */
    public SharingConfig() {
        int[] iArr = new int[50];
        for (int i = 0; i < 50; i++) {
            iArr[i] = i;
        }
        this.upstream = iArr;
        this.onBufferOverflow = new Object[50];
        this.context = new IdentityArraySet[50];
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Serializable, java.lang.Object[]] */
    public final void add(Object obj, Object obj2) {
        int iFind;
        IdentityArraySet identityArraySetScopeSetAt;
        if (this.extraBufferCapacity > 0) {
            iFind = find(obj);
            if (iFind >= 0) {
                identityArraySetScopeSetAt = scopeSetAt(iFind);
            }
            identityArraySetScopeSetAt.add(obj2);
        }
        iFind = -1;
        int i = -(iFind + 1);
        int i2 = this.extraBufferCapacity;
        int[] iArr = (int[]) this.upstream;
        if (i2 < iArr.length) {
            int i3 = iArr[i2];
            ((Object[]) this.onBufferOverflow)[i3] = obj;
            IdentityArraySet[] identityArraySetArr = (IdentityArraySet[]) this.context;
            IdentityArraySet identityArraySet = identityArraySetArr[i3];
            if (identityArraySet == null) {
                identityArraySet = new IdentityArraySet();
                identityArraySetArr[i3] = identityArraySet;
            }
            identityArraySetScopeSetAt = identityArraySet;
            if (i < i2) {
                System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
            }
            ((int[]) this.upstream)[i] = i3;
            this.extraBufferCapacity++;
        } else {
            int length = iArr.length * 2;
            IdentityArraySet[] identityArraySetArr2 = (IdentityArraySet[]) Arrays.copyOf((IdentityArraySet[]) this.context, length);
            this.context = identityArraySetArr2;
            IdentityArraySet identityArraySet2 = new IdentityArraySet();
            identityArraySetArr2[i2] = identityArraySet2;
            ?? CopyOf = Arrays.copyOf((Object[]) this.onBufferOverflow, length);
            this.onBufferOverflow = CopyOf;
            CopyOf[i2] = obj;
            int[] iArr2 = new int[length];
            int i4 = this.extraBufferCapacity;
            while (true) {
                i4++;
                if (i4 >= length) {
                    break;
                } else {
                    iArr2[i4] = i4;
                }
            }
            int i5 = this.extraBufferCapacity;
            if (i < i5) {
                System.arraycopy((int[]) this.upstream, i, iArr2, i + 1, i5 - i);
            }
            iArr2[i] = i2;
            if (i > 0) {
                FilesKt__UtilsKt.copyInto$default((int[]) this.upstream, iArr2, i, 6);
            }
            this.upstream = iArr2;
            this.extraBufferCapacity++;
            identityArraySetScopeSetAt = identityArraySet2;
        }
        identityArraySetScopeSetAt.add(obj2);
    }

    public final void clear() {
        int length = ((IdentityArraySet[]) this.context).length;
        for (int i = 0; i < length; i++) {
            IdentityArraySet identityArraySet = ((IdentityArraySet[]) this.context)[i];
            if (identityArraySet != null) {
                identityArraySet.clear();
            }
            ((int[]) this.upstream)[i] = i;
            ((Object[]) this.onBufferOverflow)[i] = null;
        }
        this.extraBufferCapacity = 0;
    }

    public final boolean contains(Object obj) {
        return find(obj) >= 0;
    }

    public final void doMacUpdate() {
        byte[] byteArray = ((ByteArrayOutputStream) this.context).toByteArray();
        int i = 0;
        int length = byteArray.length - 0;
        while (i < length) {
            int i2 = i + 16;
            ((Mac) this.upstream).update(byteArray, i, i2 <= length ? 16 : length - i);
            i = i2;
        }
        ((ByteArrayOutputStream) this.context).reset();
    }

    public final int find(Object obj) {
        int iIdentityHashCode = System.identityHashCode(obj);
        int i = this.extraBufferCapacity - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            Object obj2 = ((Object[]) this.onBufferOverflow)[((int[]) this.upstream)[i3]];
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i2 = i3 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj2) {
                        return i3;
                    }
                    for (int i4 = i3 - 1; -1 < i4; i4--) {
                        Object obj3 = ((Object[]) this.onBufferOverflow)[((int[]) this.upstream)[i4]];
                        if (obj3 == obj) {
                            return i4;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    int i5 = i3 + 1;
                    int i6 = this.extraBufferCapacity;
                    while (true) {
                        if (i5 >= i6) {
                            i5 = this.extraBufferCapacity;
                            break;
                        }
                        Object obj4 = ((Object[]) this.onBufferOverflow)[((int[]) this.upstream)[i5]];
                        if (obj4 == obj) {
                            return i5;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                        i5++;
                    }
                    return -(i5 + 1);
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public final boolean remove(Object obj, Object obj2) {
        int i;
        IdentityArraySet identityArraySet;
        int iFind = find(obj);
        if (iFind < 0 || (identityArraySet = ((IdentityArraySet[]) this.context)[(i = ((int[]) this.upstream)[iFind])]) == null) {
            return false;
        }
        boolean zRemove = identityArraySet.remove(obj2);
        if (identityArraySet.size == 0) {
            int i2 = iFind + 1;
            int i3 = this.extraBufferCapacity;
            if (i2 < i3) {
                int[] iArr = (int[]) this.upstream;
                System.arraycopy(iArr, i2, iArr, iFind, i3 - i2);
            }
            int[] iArr2 = (int[]) this.upstream;
            int i4 = this.extraBufferCapacity - 1;
            iArr2[i4] = i;
            ((Object[]) this.onBufferOverflow)[i] = null;
            this.extraBufferCapacity = i4;
        }
        return zRemove;
    }

    public final void removeScope(Object obj) {
        int i = this.extraBufferCapacity;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = ((int[]) this.upstream)[i3];
            IdentityArraySet identityArraySet = ((IdentityArraySet[]) this.context)[i4];
            identityArraySet.remove(obj);
            if (identityArraySet.size > 0) {
                if (i2 != i3) {
                    Object obj2 = this.upstream;
                    int i5 = ((int[]) obj2)[i2];
                    ((int[]) obj2)[i2] = i4;
                    ((int[]) obj2)[i3] = i5;
                }
                i2++;
            }
        }
        int i6 = this.extraBufferCapacity;
        for (int i7 = i2; i7 < i6; i7++) {
            ((Object[]) this.onBufferOverflow)[((int[]) this.upstream)[i7]] = null;
        }
        this.extraBufferCapacity = i2;
    }

    public final IdentityArraySet scopeSetAt(int i) {
        return ((IdentityArraySet[]) this.context)[((int[]) this.upstream)[i]];
    }

    public SharingConfig(int i, CoroutineContext coroutineContext, BufferOverflow bufferOverflow, Flow flow) {
        this.upstream = flow;
        this.extraBufferCapacity = i;
        this.onBufferOverflow = bufferOverflow;
        this.context = coroutineContext;
    }

    public SharingConfig(String str) {
        this.onBufferOverflow = str;
        this.context = new ByteArrayOutputStream(4096);
        try {
            Mac mac = Mac.getInstance(str);
            this.upstream = mac;
            this.extraBufferCapacity = mac.getMacLength();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
