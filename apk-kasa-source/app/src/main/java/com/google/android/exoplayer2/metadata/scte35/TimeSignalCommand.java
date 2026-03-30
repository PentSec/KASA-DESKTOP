package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.o0;

/* JADX INFO: loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5008b;

    class a implements Parcelable.Creator<TimeSignalCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel in2) {
            return new TimeSignalCommand(in2.readLong(), in2.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int size) {
            return new TimeSignalCommand[size];
        }
    }

    /* synthetic */ TimeSignalCommand(long j11, long j12, a aVar) {
        this(j11, j12);
    }

    static TimeSignalCommand a(d0 sectionData, long ptsAdjustment, o0 timestampAdjuster) {
        long jB = b(sectionData, ptsAdjustment);
        return new TimeSignalCommand(jB, timestampAdjuster.b(jB));
    }

    static long b(d0 sectionData, long ptsAdjustment) {
        long jD = sectionData.D();
        if ((128 & jD) != 0) {
            return 8589934591L & ((((jD & 1) << 32) | sectionData.F()) + ptsAdjustment);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f5007a);
        dest.writeLong(this.f5008b);
    }

    private TimeSignalCommand(long ptsTime, long playbackPositionUs) {
        this.f5007a = ptsTime;
        this.f5008b = playbackPositionUs;
    }
}
