package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4938d;

    class a implements Parcelable.Creator<CommentFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommentFrame createFromParcel(Parcel in2) {
            return new CommentFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommentFrame[] newArray(int size) {
            return new CommentFrame[size];
        }
    }

    public CommentFrame(String language, String description, String text) {
        super("COMM");
        this.f4936b = language;
        this.f4937c = description;
        this.f4938d = text;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return s0.c(this.f4937c, commentFrame.f4937c) && s0.c(this.f4936b, commentFrame.f4936b) && s0.c(this.f4938d, commentFrame.f4938d);
    }

    public int hashCode() {
        String str = this.f4936b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4937c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4938d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f4943a;
        String str2 = this.f4936b;
        String str3 = this.f4937c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": language=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4943a);
        dest.writeString(this.f4936b);
        dest.writeString(this.f4938d);
    }

    CommentFrame(Parcel in2) {
        super("COMM");
        this.f4936b = (String) s0.j(in2.readString());
        this.f4937c = (String) s0.j(in2.readString());
        this.f4938d = (String) s0.j(in2.readString());
    }
}
