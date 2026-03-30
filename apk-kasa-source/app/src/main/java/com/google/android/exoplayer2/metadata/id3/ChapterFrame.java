package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Id3Frame[] f4930g;

    class a implements Parcelable.Creator<ChapterFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel in2) {
            return new ChapterFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int size) {
            return new ChapterFrame[size];
        }
    }

    public ChapterFrame(String chapterId, int startTimeMs, int endTimeMs, long startOffset, long endOffset, Id3Frame[] subFrames) {
        super("CHAP");
        this.f4925b = chapterId;
        this.f4926c = startTimeMs;
        this.f4927d = endTimeMs;
        this.f4928e = startOffset;
        this.f4929f = endOffset;
        this.f4930g = subFrames;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f4926c == chapterFrame.f4926c && this.f4927d == chapterFrame.f4927d && this.f4928e == chapterFrame.f4928e && this.f4929f == chapterFrame.f4929f && s0.c(this.f4925b, chapterFrame.f4925b) && Arrays.equals(this.f4930g, chapterFrame.f4930g);
    }

    public int hashCode() {
        int i11 = (((((((527 + this.f4926c) * 31) + this.f4927d) * 31) + ((int) this.f4928e)) * 31) + ((int) this.f4929f)) * 31;
        String str = this.f4925b;
        return i11 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4925b);
        dest.writeInt(this.f4926c);
        dest.writeInt(this.f4927d);
        dest.writeLong(this.f4928e);
        dest.writeLong(this.f4929f);
        dest.writeInt(this.f4930g.length);
        for (Id3Frame id3Frame : this.f4930g) {
            dest.writeParcelable(id3Frame, 0);
        }
    }

    ChapterFrame(Parcel in2) {
        super("CHAP");
        this.f4925b = (String) s0.j(in2.readString());
        this.f4926c = in2.readInt();
        this.f4927d = in2.readInt();
        this.f4928e = in2.readLong();
        this.f4929f = in2.readLong();
        int i11 = in2.readInt();
        this.f4930g = new Id3Frame[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f4930g[i12] = (Id3Frame) in2.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
