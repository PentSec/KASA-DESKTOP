package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f4993a;

    class a implements Parcelable.Creator<SpliceScheduleCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel in2) {
            return new SpliceScheduleCommand(in2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int size) {
            return new SpliceScheduleCommand[size];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4995b;

        /* synthetic */ b(int i11, long j11, a aVar) {
            this(i11, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel in2) {
            return new b(in2.readInt(), in2.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel dest) {
            dest.writeInt(this.f4994a);
            dest.writeLong(this.f4995b);
        }

        private b(int componentTag, long utcSpliceTime) {
            this.f4994a = componentTag;
            this.f4995b = utcSpliceTime;
        }
    }

    /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static SpliceScheduleCommand a(d0 sectionData) {
        int iD = sectionData.D();
        ArrayList arrayList = new ArrayList(iD);
        for (int i11 = 0; i11 < iD; i11++) {
            arrayList.add(c.e(sectionData));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        int size = this.f4993a.size();
        dest.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f4993a.get(i11).f(dest);
        }
    }

    private SpliceScheduleCommand(List<c> events) {
        this.f4993a = Collections.unmodifiableList(events);
    }

    private SpliceScheduleCommand(Parcel in2) {
        int i11 = in2.readInt();
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(c.d(in2));
        }
        this.f4993a = Collections.unmodifiableList(arrayList);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f4999d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f5000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b> f5001f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f5002g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f5003h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f5004i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f5005j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f5006k;

        private c(long spliceEventId, boolean spliceEventCancelIndicator, boolean outOfNetworkIndicator, boolean programSpliceFlag, List<b> componentSpliceList, long utcSpliceTime, boolean autoReturn, long breakDurationUs, int uniqueProgramId, int availNum, int availsExpected) {
            this.f4996a = spliceEventId;
            this.f4997b = spliceEventCancelIndicator;
            this.f4998c = outOfNetworkIndicator;
            this.f4999d = programSpliceFlag;
            this.f5001f = Collections.unmodifiableList(componentSpliceList);
            this.f5000e = utcSpliceTime;
            this.f5002g = autoReturn;
            this.f5003h = breakDurationUs;
            this.f5004i = uniqueProgramId;
            this.f5005j = availNum;
            this.f5006k = availsExpected;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel in2) {
            return new c(in2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(d0 sectionData) {
            ArrayList arrayList;
            boolean z11;
            long j11;
            boolean z12;
            long j12;
            int i11;
            int i12;
            int iD;
            boolean z13;
            boolean z14;
            long jF;
            long jF2 = sectionData.F();
            boolean z15 = (sectionData.D() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z15) {
                arrayList = arrayList2;
                z11 = false;
                j11 = -9223372036854775807L;
                z12 = false;
                j12 = -9223372036854775807L;
                i11 = 0;
                i12 = 0;
                iD = 0;
                z13 = false;
            } else {
                int iD2 = sectionData.D();
                boolean z16 = (iD2 & 128) != 0;
                boolean z17 = (iD2 & 64) != 0;
                boolean z18 = (iD2 & 32) != 0;
                long jF3 = z17 ? sectionData.F() : -9223372036854775807L;
                if (!z17) {
                    int iD3 = sectionData.D();
                    ArrayList arrayList3 = new ArrayList(iD3);
                    for (int i13 = 0; i13 < iD3; i13++) {
                        arrayList3.add(new b(sectionData.D(), sectionData.F(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z18) {
                    long jD = sectionData.D();
                    boolean z19 = (128 & jD) != 0;
                    jF = ((((jD & 1) << 32) | sectionData.F()) * 1000) / 90;
                    z14 = z19;
                } else {
                    z14 = false;
                    jF = -9223372036854775807L;
                }
                int iJ = sectionData.J();
                int iD4 = sectionData.D();
                z13 = z17;
                iD = sectionData.D();
                j12 = jF;
                arrayList = arrayList2;
                long j13 = jF3;
                i11 = iJ;
                i12 = iD4;
                j11 = j13;
                boolean z21 = z16;
                z12 = z14;
                z11 = z21;
            }
            return new c(jF2, z15, z11, z13, arrayList, j11, z12, j12, i11, i12, iD);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f4996a);
            parcel.writeByte(this.f4997b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4998c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4999d ? (byte) 1 : (byte) 0);
            int size = this.f5001f.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                this.f5001f.get(i11).d(parcel);
            }
            parcel.writeLong(this.f5000e);
            parcel.writeByte(this.f5002g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f5003h);
            parcel.writeInt(this.f5004i);
            parcel.writeInt(this.f5005j);
            parcel.writeInt(this.f5006k);
        }

        private c(Parcel in2) {
            this.f4996a = in2.readLong();
            this.f4997b = in2.readByte() == 1;
            this.f4998c = in2.readByte() == 1;
            this.f4999d = in2.readByte() == 1;
            int i11 = in2.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(b.c(in2));
            }
            this.f5001f = Collections.unmodifiableList(arrayList);
            this.f5000e = in2.readLong();
            this.f5002g = in2.readByte() == 1;
            this.f5003h = in2.readLong();
            this.f5004i = in2.readInt();
            this.f5005j = in2.readInt();
            this.f5006k = in2.readInt();
        }
    }
}
