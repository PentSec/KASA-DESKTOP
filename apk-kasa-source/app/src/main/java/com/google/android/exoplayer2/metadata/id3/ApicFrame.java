package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.y0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f4921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f4923e;

    class a implements Parcelable.Creator<ApicFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel in2) {
            return new ApicFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int size) {
            return new ApicFrame[size];
        }
    }

    public ApicFrame(String mimeType, @Nullable String description, int pictureType, byte[] pictureData) {
        super("APIC");
        this.f4920b = mimeType;
        this.f4921c = description;
        this.f4922d = pictureType;
        this.f4923e = pictureData;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f4922d == apicFrame.f4922d && s0.c(this.f4920b, apicFrame.f4920b) && s0.c(this.f4921c, apicFrame.f4921c) && Arrays.equals(this.f4923e, apicFrame.f4923e);
    }

    public int hashCode() {
        int i11 = (527 + this.f4922d) * 31;
        String str = this.f4920b;
        int iHashCode = (i11 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4921c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f4923e);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void n(y0.b builder) {
        builder.G(this.f4923e, this.f4922d);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f4943a;
        String str2 = this.f4920b;
        String str3 = this.f4921c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": mimeType=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4920b);
        dest.writeString(this.f4921c);
        dest.writeInt(this.f4922d);
        dest.writeByteArray(this.f4923e);
    }

    ApicFrame(Parcel in2) {
        super("APIC");
        this.f4920b = (String) s0.j(in2.readString());
        this.f4921c = in2.readString();
        this.f4922d = in2.readInt();
        this.f4923e = (byte[]) s0.j(in2.createByteArray());
    }
}
