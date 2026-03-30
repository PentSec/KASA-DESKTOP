package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f4942e;

    class a implements Parcelable.Creator<GeobFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel in2) {
            return new GeobFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int size) {
            return new GeobFrame[size];
        }
    }

    public GeobFrame(String mimeType, String filename, String description, byte[] data) {
        super("GEOB");
        this.f4939b = mimeType;
        this.f4940c = filename;
        this.f4941d = description;
        this.f4942e = data;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return s0.c(this.f4939b, geobFrame.f4939b) && s0.c(this.f4940c, geobFrame.f4940c) && s0.c(this.f4941d, geobFrame.f4941d) && Arrays.equals(this.f4942e, geobFrame.f4942e);
    }

    public int hashCode() {
        String str = this.f4939b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4940c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4941d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f4942e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f4943a;
        String str2 = this.f4939b;
        String str3 = this.f4940c;
        String str4 = this.f4941d;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb2.append(str);
        sb2.append(": mimeType=");
        sb2.append(str2);
        sb2.append(", filename=");
        sb2.append(str3);
        sb2.append(", description=");
        sb2.append(str4);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4939b);
        dest.writeString(this.f4940c);
        dest.writeString(this.f4941d);
        dest.writeByteArray(this.f4942e);
    }

    GeobFrame(Parcel in2) {
        super("GEOB");
        this.f4939b = (String) s0.j(in2.readString());
        this.f4940c = (String) s0.j(in2.readString());
        this.f4941d = (String) s0.j(in2.readString());
        this.f4942e = (byte[]) s0.j(in2.createByteArray());
    }
}
