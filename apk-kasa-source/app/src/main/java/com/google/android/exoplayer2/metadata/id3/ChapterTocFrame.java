package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f4934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Id3Frame[] f4935f;

    class a implements Parcelable.Creator<ChapterTocFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel in2) {
            return new ChapterTocFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int size) {
            return new ChapterTocFrame[size];
        }
    }

    public ChapterTocFrame(String elementId, boolean isRoot, boolean isOrdered, String[] children, Id3Frame[] subFrames) {
        super("CTOC");
        this.f4931b = elementId;
        this.f4932c = isRoot;
        this.f4933d = isOrdered;
        this.f4934e = children;
        this.f4935f = subFrames;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f4932c == chapterTocFrame.f4932c && this.f4933d == chapterTocFrame.f4933d && s0.c(this.f4931b, chapterTocFrame.f4931b) && Arrays.equals(this.f4934e, chapterTocFrame.f4934e) && Arrays.equals(this.f4935f, chapterTocFrame.f4935f);
    }

    public int hashCode() {
        int i11 = (((527 + (this.f4932c ? 1 : 0)) * 31) + (this.f4933d ? 1 : 0)) * 31;
        String str = this.f4931b;
        return i11 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f4931b);
        parcel.writeByte(this.f4932c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4933d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f4934e);
        parcel.writeInt(this.f4935f.length);
        for (Id3Frame id3Frame : this.f4935f) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    ChapterTocFrame(Parcel in2) {
        super("CTOC");
        this.f4931b = (String) s0.j(in2.readString());
        this.f4932c = in2.readByte() != 0;
        this.f4933d = in2.readByte() != 0;
        this.f4934e = (String[]) s0.j(in2.createStringArray());
        int i11 = in2.readInt();
        this.f4935f = new Id3Frame[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f4935f[i12] = (Id3Frame) in2.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
