package com.wdullaer.materialdatetimepicker.time;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class Timepoint implements Parcelable, Comparable<Timepoint> {
    public static final Parcelable.Creator<Timepoint> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f73984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73986c;

    public enum TYPE {
        HOUR,
        MINUTE,
        SECOND
    }

    static class a implements Parcelable.Creator<Timepoint> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timepoint createFromParcel(Parcel parcel) {
            return new Timepoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timepoint[] newArray(int i11) {
            return new Timepoint[i11];
        }
    }

    public Timepoint(Timepoint timepoint) {
        this(timepoint.f73984a, timepoint.f73985b, timepoint.f73986c);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull Timepoint timepoint) {
        return hashCode() - timepoint.hashCode();
    }

    @IntRange(from = 0, to = 23)
    public int b() {
        return this.f73984a;
    }

    @IntRange(from = 0, to = 59)
    public int c() {
        return this.f73985b;
    }

    @IntRange(from = 0, to = 59)
    public int d() {
        return this.f73986c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && hashCode() == ((Timepoint) obj).hashCode();
    }

    public boolean f() {
        return this.f73984a < 12;
    }

    public boolean h() {
        return !f();
    }

    public int hashCode() {
        return p();
    }

    public void i() {
        int i11 = this.f73984a;
        if (i11 >= 12) {
            this.f73984a = i11 % 12;
        }
    }

    public void l() {
        int i11 = this.f73984a;
        if (i11 < 12) {
            this.f73984a = (i11 + 12) % 24;
        }
    }

    public int p() {
        return (this.f73984a * 3600) + (this.f73985b * 60) + this.f73986c;
    }

    public String toString() {
        return "" + this.f73984a + "h " + this.f73985b + "m " + this.f73986c + "s";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f73984a);
        parcel.writeInt(this.f73985b);
        parcel.writeInt(this.f73986c);
    }

    public Timepoint(@IntRange(from = 0, to = 23) int i11, @IntRange(from = 0, to = 59) int i12, @IntRange(from = 0, to = 59) int i13) {
        this.f73984a = i11 % 24;
        this.f73985b = i12 % 60;
        this.f73986c = i13 % 60;
    }

    public Timepoint(Parcel parcel) {
        this.f73984a = parcel.readInt();
        this.f73985b = parcel.readInt();
        this.f73986c = parcel.readInt();
    }
}
