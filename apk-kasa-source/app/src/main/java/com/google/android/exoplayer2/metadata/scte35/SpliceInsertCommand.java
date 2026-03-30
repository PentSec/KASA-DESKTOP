package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4983g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<b> f4984i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4985k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f4986o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4989r;

    class a implements Parcelable.Creator<SpliceInsertCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel in2) {
            return new SpliceInsertCommand(in2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int size) {
            return new SpliceInsertCommand[size];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4992c;

        /* synthetic */ b(int i11, long j11, long j12, a aVar) {
            this(i11, j11, j12);
        }

        public static b a(Parcel in2) {
            return new b(in2.readInt(), in2.readLong(), in2.readLong());
        }

        public void b(Parcel dest) {
            dest.writeInt(this.f4990a);
            dest.writeLong(this.f4991b);
            dest.writeLong(this.f4992c);
        }

        private b(int componentTag, long componentSplicePts, long componentSplicePlaybackPositionUs) {
            this.f4990a = componentTag;
            this.f4991b = componentSplicePts;
            this.f4992c = componentSplicePlaybackPositionUs;
        }
    }

    /* synthetic */ SpliceInsertCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static SpliceInsertCommand a(d0 sectionData, long ptsAdjustment, o0 timestampAdjuster) {
        List list;
        boolean z11;
        boolean z12;
        long j11;
        boolean z13;
        long j12;
        int iJ;
        int iD;
        int iD2;
        boolean z14;
        boolean z15;
        long jF;
        long jF2 = sectionData.F();
        boolean z16 = (sectionData.D() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z16) {
            list = listEmptyList;
            z11 = false;
            z12 = false;
            j11 = -9223372036854775807L;
            z13 = false;
            j12 = -9223372036854775807L;
            iJ = 0;
            iD = 0;
            iD2 = 0;
            z14 = false;
        } else {
            int iD3 = sectionData.D();
            boolean z17 = (iD3 & 128) != 0;
            boolean z18 = (iD3 & 64) != 0;
            boolean z19 = (iD3 & 32) != 0;
            boolean z21 = (iD3 & 16) != 0;
            long jB = (!z18 || z21) ? -9223372036854775807L : TimeSignalCommand.b(sectionData, ptsAdjustment);
            if (!z18) {
                int iD4 = sectionData.D();
                ArrayList arrayList = new ArrayList(iD4);
                for (int i11 = 0; i11 < iD4; i11++) {
                    int iD5 = sectionData.D();
                    long jB2 = !z21 ? TimeSignalCommand.b(sectionData, ptsAdjustment) : -9223372036854775807L;
                    arrayList.add(new b(iD5, jB2, timestampAdjuster.b(jB2), null));
                }
                listEmptyList = arrayList;
            }
            if (z19) {
                long jD = sectionData.D();
                boolean z22 = (128 & jD) != 0;
                jF = ((((jD & 1) << 32) | sectionData.F()) * 1000) / 90;
                z15 = z22;
            } else {
                z15 = false;
                jF = -9223372036854775807L;
            }
            iJ = sectionData.J();
            z14 = z18;
            iD = sectionData.D();
            iD2 = sectionData.D();
            list = listEmptyList;
            long j13 = jB;
            z13 = z15;
            j12 = jF;
            z12 = z21;
            z11 = z17;
            j11 = j13;
        }
        return new SpliceInsertCommand(jF2, z16, z11, z14, z12, j11, timestampAdjuster.b(j11), list, z13, j12, iJ, iD, iD2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.f4977a);
        parcel.writeByte(this.f4978b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4979c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4980d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4981e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f4982f);
        parcel.writeLong(this.f4983g);
        int size = this.f4984i.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f4984i.get(i12).b(parcel);
        }
        parcel.writeByte(this.f4985k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f4986o);
        parcel.writeInt(this.f4987p);
        parcel.writeInt(this.f4988q);
        parcel.writeInt(this.f4989r);
    }

    private SpliceInsertCommand(long spliceEventId, boolean spliceEventCancelIndicator, boolean outOfNetworkIndicator, boolean programSpliceFlag, boolean spliceImmediateFlag, long programSplicePts, long programSplicePlaybackPositionUs, List<b> componentSpliceList, boolean autoReturn, long breakDurationUs, int uniqueProgramId, int availNum, int availsExpected) {
        this.f4977a = spliceEventId;
        this.f4978b = spliceEventCancelIndicator;
        this.f4979c = outOfNetworkIndicator;
        this.f4980d = programSpliceFlag;
        this.f4981e = spliceImmediateFlag;
        this.f4982f = programSplicePts;
        this.f4983g = programSplicePlaybackPositionUs;
        this.f4984i = Collections.unmodifiableList(componentSpliceList);
        this.f4985k = autoReturn;
        this.f4986o = breakDurationUs;
        this.f4987p = uniqueProgramId;
        this.f4988q = availNum;
        this.f4989r = availsExpected;
    }

    private SpliceInsertCommand(Parcel in2) {
        this.f4977a = in2.readLong();
        this.f4978b = in2.readByte() == 1;
        this.f4979c = in2.readByte() == 1;
        this.f4980d = in2.readByte() == 1;
        this.f4981e = in2.readByte() == 1;
        this.f4982f = in2.readLong();
        this.f4983g = in2.readLong();
        int i11 = in2.readInt();
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(b.a(in2));
        }
        this.f4984i = Collections.unmodifiableList(arrayList);
        this.f4985k = in2.readByte() == 1;
        this.f4986o = in2.readLong();
        this.f4987p = in2.readInt();
        this.f4988q = in2.readInt();
        this.f4989r = in2.readInt();
    }
}
