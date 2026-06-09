package com.github.kr328.clash.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.kr328.clash.app.core.CoreManager;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes.dex */
public final class ParcelStage implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    public final CoreManager.Stage stage;

    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new ParcelStage((CoreManager.Stage) Json.Default.decodeFromString(CoreManager.Stage.Companion.serializer(), parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ParcelStage[i];
        }
    }

    static {
        CoreManager.Stage.Companion companion = CoreManager.Stage.Companion;
    }

    public ParcelStage(CoreManager.Stage stage) {
        this.stage = stage;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(Json.Default.encodeToString(CoreManager.Stage.Companion.serializer(), this.stage));
    }
}
