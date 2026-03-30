package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5060c;

    class a implements Parcelable.Creator<StreamKey> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel in2) {
            return new StreamKey(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int size) {
            return new StreamKey[size];
        }
    }

    StreamKey(Parcel in2) {
        this.f5058a = in2.readInt();
        this.f5059b = in2.readInt();
        this.f5060c = in2.readInt();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey o11) {
        int i11 = this.f5058a - o11.f5058a;
        if (i11 != 0) {
            return i11;
        }
        int i12 = this.f5059b - o11.f5059b;
        return i12 == 0 ? this.f5060c - o11.f5060c : i12;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || StreamKey.class != o11.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) o11;
        return this.f5058a == streamKey.f5058a && this.f5059b == streamKey.f5059b && this.f5060c == streamKey.f5060c;
    }

    public int hashCode() {
        return (((this.f5058a * 31) + this.f5059b) * 31) + this.f5060c;
    }

    public String toString() {
        int i11 = this.f5058a;
        int i12 = this.f5059b;
        int i13 = this.f5060c;
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append(i11);
        sb2.append(".");
        sb2.append(i12);
        sb2.append(".");
        sb2.append(i13);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f5058a);
        dest.writeInt(this.f5059b);
        dest.writeInt(this.f5060c);
    }
}
