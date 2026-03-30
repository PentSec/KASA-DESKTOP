package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.y0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f4918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f4919c;

    class a implements Parcelable.Creator<IcyInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel in2) {
            return new IcyInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int size) {
            return new IcyInfo[size];
        }
    }

    public IcyInfo(byte[] rawMetadata, @Nullable String title, @Nullable String url) {
        this.f4917a = rawMetadata;
        this.f4918b = title;
        this.f4919c = url;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f4917a, ((IcyInfo) obj).f4917a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f4917a);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void n(y0.b builder) {
        String str = this.f4918b;
        if (str != null) {
            builder.V(str);
        }
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f4918b, this.f4919c, Integer.valueOf(this.f4917a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByteArray(this.f4917a);
        dest.writeString(this.f4918b);
        dest.writeString(this.f4919c);
    }

    IcyInfo(Parcel in2) {
        this.f4917a = (byte[]) com.google.android.exoplayer2.util.a.e(in2.createByteArray());
        this.f4918b = in2.readString();
        this.f4919c = in2.readString();
    }
}
