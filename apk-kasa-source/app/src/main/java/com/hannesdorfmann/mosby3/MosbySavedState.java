package com.hannesdorfmann.mosby3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.customview.view.AbsSavedState;

/* JADX INFO: loaded from: classes2.dex */
public class MosbySavedState extends AbsSavedState {
    public static final Parcelable.Creator<MosbySavedState> CREATOR = ParcelableCompat.newCreator(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f9592a;

    static class a implements ParcelableCompatCreatorCallbacks<MosbySavedState> {
        a() {
        }

        @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MosbySavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (classLoader == null) {
                classLoader = MosbySavedState.class.getClassLoader();
            }
            return new MosbySavedState(parcel, classLoader);
        }

        @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MosbySavedState[] newArray(int i11) {
            return new MosbySavedState[i11];
        }
    }

    public MosbySavedState(Parcelable parcelable, String str) {
        super(parcelable);
        this.f9592a = str;
    }

    public String a() {
        return this.f9592a;
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.f9592a);
    }

    protected MosbySavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9592a = parcel.readString();
    }
}
