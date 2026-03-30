package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4910b;

    class a implements Parcelable.Creator<VorbisComment> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel in2) {
            return new VorbisComment(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int size) {
            return new VorbisComment[size];
        }
    }

    public VorbisComment(String key, String value) {
        this.f4909a = key;
        this.f4910b = value;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || VorbisComment.class != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.f4909a.equals(vorbisComment.f4909a) && this.f4910b.equals(vorbisComment.f4910b);
    }

    public int hashCode() {
        return ((527 + this.f4909a.hashCode()) * 31) + this.f4910b.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void n(y0.b builder) {
        String str = this.f4909a;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                builder.K(this.f4910b);
                break;
            case "TITLE":
                builder.V(this.f4910b);
                break;
            case "DESCRIPTION":
                builder.O(this.f4910b);
                break;
            case "ALBUMARTIST":
                builder.J(this.f4910b);
                break;
            case "ARTIST":
                builder.L(this.f4910b);
                break;
        }
    }

    public String toString() {
        String str = this.f4909a;
        String str2 = this.f4910b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
        sb2.append("VC: ");
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4909a);
        dest.writeString(this.f4910b);
    }

    VorbisComment(Parcel in2) {
        this.f4909a = (String) s0.j(in2.readString());
        this.f4910b = (String) s0.j(in2.readString());
    }
}
