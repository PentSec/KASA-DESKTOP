package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.y0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4907g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f4908i;

    class a implements Parcelable.Creator<PictureFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel in2) {
            return new PictureFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int size) {
            return new PictureFrame[size];
        }
    }

    public PictureFrame(int pictureType, String mimeType, String description, int width, int height, int depth, int colors, byte[] pictureData) {
        this.f4901a = pictureType;
        this.f4902b = mimeType;
        this.f4903c = description;
        this.f4904d = width;
        this.f4905e = height;
        this.f4906f = depth;
        this.f4907g = colors;
        this.f4908i = pictureData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f4901a == pictureFrame.f4901a && this.f4902b.equals(pictureFrame.f4902b) && this.f4903c.equals(pictureFrame.f4903c) && this.f4904d == pictureFrame.f4904d && this.f4905e == pictureFrame.f4905e && this.f4906f == pictureFrame.f4906f && this.f4907g == pictureFrame.f4907g && Arrays.equals(this.f4908i, pictureFrame.f4908i);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f4901a) * 31) + this.f4902b.hashCode()) * 31) + this.f4903c.hashCode()) * 31) + this.f4904d) * 31) + this.f4905e) * 31) + this.f4906f) * 31) + this.f4907g) * 31) + Arrays.hashCode(this.f4908i);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void n(y0.b builder) {
        builder.G(this.f4908i, this.f4901a);
    }

    public String toString() {
        String str = this.f4902b;
        String str2 = this.f4903c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(str2).length());
        sb2.append("Picture: mimeType=");
        sb2.append(str);
        sb2.append(", description=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f4901a);
        dest.writeString(this.f4902b);
        dest.writeString(this.f4903c);
        dest.writeInt(this.f4904d);
        dest.writeInt(this.f4905e);
        dest.writeInt(this.f4906f);
        dest.writeInt(this.f4907g);
        dest.writeByteArray(this.f4908i);
    }

    PictureFrame(Parcel in2) {
        this.f4901a = in2.readInt();
        this.f4902b = (String) s0.j(in2.readString());
        this.f4903c = (String) s0.j(in2.readString());
        this.f4904d = in2.readInt();
        this.f4905e = in2.readInt();
        this.f4906f = in2.readInt();
        this.f4907g = in2.readInt();
        this.f4908i = (byte[]) s0.j(in2.createByteArray());
    }
}
