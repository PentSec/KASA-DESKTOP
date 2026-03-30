package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TrackGroupArray implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TrackGroup[] f5270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TrackGroupArray f5268d = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new a();

    class a implements Parcelable.Creator<TrackGroupArray> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrackGroupArray createFromParcel(Parcel in2) {
            return new TrackGroupArray(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TrackGroupArray[] newArray(int size) {
            return new TrackGroupArray[size];
        }
    }

    public TrackGroupArray(TrackGroup... trackGroups) {
        this.f5270b = trackGroups;
        this.f5269a = trackGroups.length;
    }

    public TrackGroup a(int index) {
        return this.f5270b[index];
    }

    public int b(TrackGroup group) {
        for (int i11 = 0; i11 < this.f5269a; i11++) {
            if (this.f5270b[i11] == group) {
                return i11;
            }
        }
        return -1;
    }

    public boolean c() {
        return this.f5269a == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroupArray.class != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.f5269a == trackGroupArray.f5269a && Arrays.equals(this.f5270b, trackGroupArray.f5270b);
    }

    public int hashCode() {
        if (this.f5271c == 0) {
            this.f5271c = Arrays.hashCode(this.f5270b);
        }
        return this.f5271c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f5269a);
        for (int i11 = 0; i11 < this.f5269a; i11++) {
            dest.writeParcelable(this.f5270b[i11], 0);
        }
    }

    TrackGroupArray(Parcel in2) {
        int i11 = in2.readInt();
        this.f5269a = i11;
        this.f5270b = new TrackGroup[i11];
        for (int i12 = 0; i12 < this.f5269a; i12++) {
            this.f5270b[i12] = (TrackGroup) in2.readParcelable(TrackGroup.class.getClassLoader());
        }
    }
}
