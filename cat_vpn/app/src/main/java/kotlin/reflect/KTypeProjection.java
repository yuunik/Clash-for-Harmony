package kotlin.reflect;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.startup.StartupException;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.TypeReference;

/* JADX INFO: loaded from: classes.dex */
public final class KTypeProjection {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final KType type;
    public final int variance;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationEndReason$EnumUnboxingLocalUtility.values(3).length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        new KTypeProjection(0, null);
    }

    public KTypeProjection(int i, TypeReference typeReference) {
        String str;
        this.variance = i;
        this.type = typeReference;
        if ((i == 0) == (typeReference == null)) {
            return;
        }
        if (i == 0) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + KVariance$EnumUnboxingLocalUtility.stringValueOf(i) + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KTypeProjection)) {
            return false;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) obj;
        return this.variance == kTypeProjection.variance && UnsignedKt.areEqual(this.type, kTypeProjection.type);
    }

    public final int hashCode() {
        int i = this.variance;
        int iOrdinal = (i == 0 ? 0 : AnimationEndReason$EnumUnboxingLocalUtility.ordinal(i)) * 31;
        KType kType = this.type;
        return iOrdinal + (kType != null ? kType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb;
        int i = this.variance;
        int i2 = i == 0 ? -1 : WhenMappings.$EnumSwitchMapping$0[AnimationEndReason$EnumUnboxingLocalUtility.ordinal(i)];
        if (i2 == -1) {
            return "*";
        }
        KType kType = this.type;
        if (i2 == 1) {
            return String.valueOf(kType);
        }
        if (i2 == 2) {
            sb = new StringBuilder("in ");
        } else {
            if (i2 != 3) {
                throw new StartupException();
            }
            sb = new StringBuilder("out ");
        }
        sb.append(kType);
        return sb.toString();
    }
}
