package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.c;

/* JADX INFO: loaded from: classes.dex */
public final class SmtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4973b;

    class a implements Parcelable.Creator<SmtaMetadataEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry createFromParcel(Parcel in2) {
            return new SmtaMetadataEntry(in2, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry[] newArray(int size) {
            return new SmtaMetadataEntry[size];
        }
    }

    /* synthetic */ SmtaMetadataEntry(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SmtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) obj;
        return this.f4972a == smtaMetadataEntry.f4972a && this.f4973b == smtaMetadataEntry.f4973b;
    }

    public int hashCode() {
        return ((527 + c.a(this.f4972a)) * 31) + this.f4973b;
    }

    public String toString() {
        float f11 = this.f4972a;
        int i11 = this.f4973b;
        StringBuilder sb2 = new StringBuilder(73);
        sb2.append("smta: captureFrameRate=");
        sb2.append(f11);
        sb2.append(", svcTemporalLayerCount=");
        sb2.append(i11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeFloat(this.f4972a);
        dest.writeInt(this.f4973b);
    }

    public SmtaMetadataEntry(float captureFrameRate, int svcTemporalLayerCount) {
        this.f4972a = captureFrameRate;
        this.f4973b = svcTemporalLayerCount;
    }

    private SmtaMetadataEntry(Parcel in2) {
        this.f4972a = in2.readFloat();
        this.f4973b = in2.readInt();
    }
}
