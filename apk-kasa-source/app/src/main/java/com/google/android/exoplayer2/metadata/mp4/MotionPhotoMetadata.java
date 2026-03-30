package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4966e;

    class a implements Parcelable.Creator<MotionPhotoMetadata> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel in2) {
            return new MotionPhotoMetadata(in2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int size) {
            return new MotionPhotoMetadata[size];
        }
    }

    /* synthetic */ MotionPhotoMetadata(Parcel parcel, a aVar) {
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
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f4962a == motionPhotoMetadata.f4962a && this.f4963b == motionPhotoMetadata.f4963b && this.f4964c == motionPhotoMetadata.f4964c && this.f4965d == motionPhotoMetadata.f4965d && this.f4966e == motionPhotoMetadata.f4966e;
    }

    public int hashCode() {
        return ((((((((527 + Longs.e(this.f4962a)) * 31) + Longs.e(this.f4963b)) * 31) + Longs.e(this.f4964c)) * 31) + Longs.e(this.f4965d)) * 31) + Longs.e(this.f4966e);
    }

    public String toString() {
        long j11 = this.f4962a;
        long j12 = this.f4963b;
        long j13 = this.f4964c;
        long j14 = this.f4965d;
        long j15 = this.f4966e;
        StringBuilder sb2 = new StringBuilder(BR.viewChangeEventSubject);
        sb2.append("Motion photo metadata: photoStartPosition=");
        sb2.append(j11);
        sb2.append(", photoSize=");
        sb2.append(j12);
        sb2.append(", photoPresentationTimestampUs=");
        sb2.append(j13);
        sb2.append(", videoStartPosition=");
        sb2.append(j14);
        sb2.append(", videoSize=");
        sb2.append(j15);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f4962a);
        dest.writeLong(this.f4963b);
        dest.writeLong(this.f4964c);
        dest.writeLong(this.f4965d);
        dest.writeLong(this.f4966e);
    }

    public MotionPhotoMetadata(long photoStartPosition, long photoSize, long photoPresentationTimestampUs, long videoStartPosition, long videoSize) {
        this.f4962a = photoStartPosition;
        this.f4963b = photoSize;
        this.f4964c = photoPresentationTimestampUs;
        this.f4965d = videoStartPosition;
        this.f4966e = videoSize;
    }

    private MotionPhotoMetadata(Parcel in2) {
        this.f4962a = in2.readLong();
        this.f4963b = in2.readLong();
        this.f4964c = in2.readLong();
        this.f4965d = in2.readLong();
        this.f4966e = in2.readLong();
    }
}
