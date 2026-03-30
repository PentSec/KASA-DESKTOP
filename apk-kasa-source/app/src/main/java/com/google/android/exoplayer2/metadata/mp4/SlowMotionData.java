package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.util.s0;
import com.google.common.base.i;
import com.google.common.collect.o;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Segment> f4967a;

    public static final class Segment implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator<Segment> f4968d = new Comparator() { // from class: a3.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SlowMotionData.Segment.b((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
            }
        };
        public static final Parcelable.Creator<Segment> CREATOR = new a();

        class a implements Parcelable.Creator<Segment> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Segment createFromParcel(Parcel in2) {
                return new Segment(in2.readLong(), in2.readLong(), in2.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Segment[] newArray(int size) {
                return new Segment[size];
            }
        }

        public Segment(long startTimeMs, long endTimeMs, int speedDivisor) {
            com.google.android.exoplayer2.util.a.a(startTimeMs < endTimeMs);
            this.f4969a = startTimeMs;
            this.f4970b = endTimeMs;
            this.f4971c = speedDivisor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int b(Segment segment, Segment segment2) {
            return o.k().e(segment.f4969a, segment2.f4969a).e(segment.f4970b, segment2.f4970b).d(segment.f4971c, segment2.f4971c).j();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 == null || Segment.class != o11.getClass()) {
                return false;
            }
            Segment segment = (Segment) o11;
            return this.f4969a == segment.f4969a && this.f4970b == segment.f4970b && this.f4971c == segment.f4971c;
        }

        public int hashCode() {
            return i.b(Long.valueOf(this.f4969a), Long.valueOf(this.f4970b), Integer.valueOf(this.f4971c));
        }

        public String toString() {
            return s0.B("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f4969a), Long.valueOf(this.f4970b), Integer.valueOf(this.f4971c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeLong(this.f4969a);
            dest.writeLong(this.f4970b);
            dest.writeInt(this.f4971c);
        }
    }

    class a implements Parcelable.Creator<SlowMotionData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SlowMotionData createFromParcel(Parcel in2) {
            ArrayList arrayList = new ArrayList();
            in2.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SlowMotionData[] newArray(int size) {
            return new SlowMotionData[size];
        }
    }

    public SlowMotionData(List<Segment> segments) {
        this.f4967a = segments;
        com.google.android.exoplayer2.util.a.a(!a(segments));
    }

    private static boolean a(List<Segment> segments) {
        if (segments.isEmpty()) {
            return false;
        }
        long j11 = segments.get(0).f4970b;
        for (int i11 = 1; i11 < segments.size(); i11++) {
            if (segments.get(i11).f4969a < j11) {
                return true;
            }
            j11 = segments.get(i11).f4970b;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || SlowMotionData.class != o11.getClass()) {
            return false;
        }
        return this.f4967a.equals(((SlowMotionData) o11).f4967a);
    }

    public int hashCode() {
        return this.f4967a.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f4967a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21);
        sb2.append("SlowMotion: segments=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeList(this.f4967a);
    }
}
