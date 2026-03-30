package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f4956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4957c;

    class a implements Parcelable.Creator<UrlLinkFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame createFromParcel(Parcel in2) {
            return new UrlLinkFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame[] newArray(int size) {
            return new UrlLinkFrame[size];
        }
    }

    public UrlLinkFrame(String id2, @Nullable String description, String url) {
        super(id2);
        this.f4956b = description;
        this.f4957c = url;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f4943a.equals(urlLinkFrame.f4943a) && s0.c(this.f4956b, urlLinkFrame.f4956b) && s0.c(this.f4957c, urlLinkFrame.f4957c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f4943a.hashCode()) * 31;
        String str = this.f4956b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4957c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f4943a;
        String str2 = this.f4957c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(": url=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4943a);
        dest.writeString(this.f4956b);
        dest.writeString(this.f4957c);
    }

    UrlLinkFrame(Parcel in2) {
        super((String) s0.j(in2.readString()));
        this.f4956b = in2.readString();
        this.f4957c = (String) s0.j(in2.readString());
    }
}
