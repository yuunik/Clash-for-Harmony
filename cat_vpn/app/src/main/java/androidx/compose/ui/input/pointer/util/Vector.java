package androidx.compose.ui.input.pointer.util;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.core.provider.FontsContractCompat$FontInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.Route;

/* JADX INFO: loaded from: classes.dex */
public final class Vector {
    public Object elements;
    public int length;

    public Vector(int i) {
        this.length = i;
        Float[] fArr = new Float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = Float.valueOf(0.0f);
        }
        this.elements = fArr;
    }

    public final boolean hasNext() {
        return this.length < ((List) this.elements).size();
    }

    public final Route next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        List list = (List) this.elements;
        int i = this.length;
        this.length = i + 1;
        return (Route) list.get(i);
    }

    public final float times(Vector vector) {
        int i = this.length;
        float fFloatValue = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            fFloatValue += ((Float[]) vector.elements)[i2].floatValue() * ((Float[]) this.elements)[i2].floatValue();
        }
        return fFloatValue;
    }

    public Vector(int i, FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr) {
        this.length = i;
        this.elements = fontsContractCompat$FontInfoArr;
    }

    public Vector(TrieNode trieNode, int i) {
        this.elements = trieNode;
        this.length = i;
    }

    public Vector(ArrayList arrayList) {
        this.elements = arrayList;
    }
}
