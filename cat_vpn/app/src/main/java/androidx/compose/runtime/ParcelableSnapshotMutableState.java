package androidx.compose.runtime;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class ParcelableSnapshotMutableState extends SnapshotMutableStateImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableState> CREATOR = new Parcelable.ClassLoaderCreator() { // from class: androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1
        public static ParcelableSnapshotMutableState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            SnapshotMutationPolicy snapshotMutationPolicy;
            if (classLoader == null) {
                classLoader = ParcelableSnapshotMutableState$Companion$CREATOR$1.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i = parcel.readInt();
            if (i == 0) {
                snapshotMutationPolicy = NeverEqualPolicy.INSTANCE;
            } else if (i == 1) {
                snapshotMutationPolicy = StructuralEqualityPolicy.INSTANCE;
            } else {
                if (i != 2) {
                    throw new IllegalStateException(_BOUNDARY$$ExternalSyntheticOutline0.m("Unsupported MutableState policy ", i, " was restored"));
                }
                snapshotMutationPolicy = ReferentialEqualityPolicy.INSTANCE;
            }
            return new ParcelableSnapshotMutableState(value, snapshotMutationPolicy);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ParcelableSnapshotMutableState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, (ClassLoader) null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return createFromParcel(parcel, classLoader);
        }
    };

    public ParcelableSnapshotMutableState(Object obj, SnapshotMutationPolicy snapshotMutationPolicy) {
        super(obj, snapshotMutationPolicy);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE;
        SnapshotMutationPolicy snapshotMutationPolicy = this.policy;
        if (UnsignedKt.areEqual(snapshotMutationPolicy, neverEqualPolicy)) {
            i2 = 0;
        } else if (UnsignedKt.areEqual(snapshotMutationPolicy, StructuralEqualityPolicy.INSTANCE)) {
            i2 = 1;
        } else {
            if (!UnsignedKt.areEqual(snapshotMutationPolicy, ReferentialEqualityPolicy.INSTANCE)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
