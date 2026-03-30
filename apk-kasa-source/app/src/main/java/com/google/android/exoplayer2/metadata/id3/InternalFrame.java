package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4946d;

    class a implements Parcelable.Creator<InternalFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InternalFrame createFromParcel(Parcel in2) {
            return new InternalFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InternalFrame[] newArray(int size) {
            return new InternalFrame[size];
        }
    }

    public InternalFrame(String domain, String description, String text) {
        super("----");
        this.f4944b = domain;
        this.f4945c = description;
        this.f4946d = text;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return s0.c(this.f4945c, internalFrame.f4945c) && s0.c(this.f4944b, internalFrame.f4944b) && s0.c(this.f4946d, internalFrame.f4946d);
    }

    public int hashCode() {
        String str = this.f4944b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4945c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4946d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f4943a;
        String str2 = this.f4944b;
        String str3 = this.f4945c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": domain=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4943a);
        dest.writeString(this.f4944b);
        dest.writeString(this.f4946d);
    }

    InternalFrame(Parcel in2) {
        super("----");
        this.f4944b = (String) s0.j(in2.readString());
        this.f4945c = (String) s0.j(in2.readString());
        this.f4946d = (String) s0.j(in2.readString());
    }
}
