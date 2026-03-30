package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.u0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: MergingMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class m implements j, j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j[] f5673a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d3.d f5675c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private j.a f5677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private TrackGroupArray f5678f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private w f5680i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<j> f5676d = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap<d3.s, Integer> f5674b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j[] f5679g = new j[0];

    /* JADX INFO: compiled from: MergingMediaPeriod.java */
    private static final class a implements j, j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f5681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j.a f5683c;

        public a(j mediaPeriod, long timeOffsetUs) {
            this.f5681a = mediaPeriod;
            this.f5682b = timeOffsetUs;
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
        public boolean a() {
            return this.f5681a.a();
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
        public boolean c(long positionUs) {
            return this.f5681a.c(positionUs - this.f5682b);
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
        public long d() {
            long jD = this.f5681a.d();
            if (jD == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f5682b + jD;
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
        public void e(long positionUs) {
            this.f5681a.e(positionUs - this.f5682b);
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
        public long f() {
            long jF = this.f5681a.f();
            if (jF == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f5682b + jF;
        }

        @Override // com.google.android.exoplayer2.source.j
        public long h(com.google.android.exoplayer2.trackselection.b[] selections, boolean[] mayRetainStreamFlags, d3.s[] streams, boolean[] streamResetFlags, long positionUs) {
            d3.s[] sVarArr = new d3.s[streams.length];
            int i11 = 0;
            while (true) {
                d3.s sVarD = null;
                if (i11 >= streams.length) {
                    break;
                }
                b bVar = (b) streams[i11];
                if (bVar != null) {
                    sVarD = bVar.d();
                }
                sVarArr[i11] = sVarD;
                i11++;
            }
            long jH = this.f5681a.h(selections, mayRetainStreamFlags, sVarArr, streamResetFlags, positionUs - this.f5682b);
            for (int i12 = 0; i12 < streams.length; i12++) {
                d3.s sVar = sVarArr[i12];
                if (sVar == null) {
                    streams[i12] = null;
                } else {
                    d3.s sVar2 = streams[i12];
                    if (sVar2 == null || ((b) sVar2).d() != sVar) {
                        streams[i12] = new b(sVar, this.f5682b);
                    }
                }
            }
            return jH + this.f5682b;
        }

        @Override // com.google.android.exoplayer2.source.j
        public long i(long positionUs) {
            return this.f5681a.i(positionUs - this.f5682b) + this.f5682b;
        }

        @Override // com.google.android.exoplayer2.source.j
        public long j() {
            long j11 = this.f5681a.j();
            if (j11 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f5682b + j11;
        }

        @Override // com.google.android.exoplayer2.source.w.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void m(j source) {
            ((j.a) com.google.android.exoplayer2.util.a.e(this.f5683c)).m(this);
        }

        @Override // com.google.android.exoplayer2.source.j
        public TrackGroupArray n() {
            return this.f5681a.n();
        }

        @Override // com.google.android.exoplayer2.source.j.a
        public void o(j mediaPeriod) {
            ((j.a) com.google.android.exoplayer2.util.a.e(this.f5683c)).o(this);
        }

        @Override // com.google.android.exoplayer2.source.j
        public long q(long positionUs, q1 seekParameters) {
            return this.f5681a.q(positionUs - this.f5682b, seekParameters) + this.f5682b;
        }

        @Override // com.google.android.exoplayer2.source.j
        public void r(j.a callback, long positionUs) {
            this.f5683c = callback;
            this.f5681a.r(this, positionUs - this.f5682b);
        }

        @Override // com.google.android.exoplayer2.source.j
        public void t() throws IOException {
            this.f5681a.t();
        }

        @Override // com.google.android.exoplayer2.source.j
        public void u(long positionUs, boolean toKeyframe) {
            this.f5681a.u(positionUs - this.f5682b, toKeyframe);
        }
    }

    /* JADX INFO: compiled from: MergingMediaPeriod.java */
    private static final class b implements d3.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d3.s f5684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5685b;

        public b(d3.s sampleStream, long timeOffsetUs) {
            this.f5684a = sampleStream;
            this.f5685b = timeOffsetUs;
        }

        @Override // d3.s
        public int a(u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
            int iA = this.f5684a.a(formatHolder, buffer, readFlags);
            if (iA == -4) {
                buffer.f4385d = Math.max(0L, buffer.f4385d + this.f5685b);
            }
            return iA;
        }

        @Override // d3.s
        public void b() throws IOException {
            this.f5684a.b();
        }

        @Override // d3.s
        public int c(long positionUs) {
            return this.f5684a.c(positionUs - this.f5685b);
        }

        public d3.s d() {
            return this.f5684a;
        }

        @Override // d3.s
        public boolean isReady() {
            return this.f5684a.isReady();
        }
    }

    public m(d3.d compositeSequenceableLoaderFactory, long[] periodTimeOffsetsUs, j... periods) {
        this.f5675c = compositeSequenceableLoaderFactory;
        this.f5673a = periods;
        this.f5680i = compositeSequenceableLoaderFactory.a(new w[0]);
        for (int i11 = 0; i11 < periods.length; i11++) {
            long j11 = periodTimeOffsetsUs[i11];
            if (j11 != 0) {
                this.f5673a[i11] = new a(periods[i11], j11);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.f5680i.a();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean c(long positionUs) {
        if (this.f5676d.isEmpty()) {
            return this.f5680i.c(positionUs);
        }
        int size = this.f5676d.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f5676d.get(i11).c(positionUs);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long d() {
        return this.f5680i.d();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public void e(long positionUs) {
        this.f5680i.e(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long f() {
        return this.f5680i.f();
    }

    @Override // com.google.android.exoplayer2.source.j
    public long h(com.google.android.exoplayer2.trackselection.b[] selections, boolean[] mayRetainStreamFlags, d3.s[] streams, boolean[] streamResetFlags, long positionUs) {
        int[] iArr = new int[selections.length];
        int[] iArr2 = new int[selections.length];
        for (int i11 = 0; i11 < selections.length; i11++) {
            d3.s sVar = streams[i11];
            Integer num = sVar == null ? null : this.f5674b.get(sVar);
            iArr[i11] = num == null ? -1 : num.intValue();
            iArr2[i11] = -1;
            com.google.android.exoplayer2.trackselection.b bVar = selections[i11];
            if (bVar != null) {
                TrackGroup trackGroupH = bVar.h();
                int i12 = 0;
                while (true) {
                    j[] jVarArr = this.f5673a;
                    if (i12 >= jVarArr.length) {
                        break;
                    }
                    if (jVarArr[i12].n().b(trackGroupH) != -1) {
                        iArr2[i11] = i12;
                        break;
                    }
                    i12++;
                }
            }
        }
        this.f5674b.clear();
        int length = selections.length;
        d3.s[] sVarArr = new d3.s[length];
        d3.s[] sVarArr2 = new d3.s[selections.length];
        com.google.android.exoplayer2.trackselection.b[] bVarArr = new com.google.android.exoplayer2.trackselection.b[selections.length];
        ArrayList arrayList = new ArrayList(this.f5673a.length);
        long j11 = positionUs;
        int i13 = 0;
        while (i13 < this.f5673a.length) {
            for (int i14 = 0; i14 < selections.length; i14++) {
                sVarArr2[i14] = iArr[i14] == i13 ? streams[i14] : null;
                bVarArr[i14] = iArr2[i14] == i13 ? selections[i14] : null;
            }
            int i15 = i13;
            ArrayList arrayList2 = arrayList;
            com.google.android.exoplayer2.trackselection.b[] bVarArr2 = bVarArr;
            long jH = this.f5673a[i13].h(bVarArr, mayRetainStreamFlags, sVarArr2, streamResetFlags, j11);
            if (i15 == 0) {
                j11 = jH;
            } else if (jH != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z11 = false;
            for (int i16 = 0; i16 < selections.length; i16++) {
                if (iArr2[i16] == i15) {
                    d3.s sVar2 = (d3.s) com.google.android.exoplayer2.util.a.e(sVarArr2[i16]);
                    sVarArr[i16] = sVarArr2[i16];
                    this.f5674b.put(sVar2, Integer.valueOf(i15));
                    z11 = true;
                } else if (iArr[i16] == i15) {
                    com.google.android.exoplayer2.util.a.g(sVarArr2[i16] == null);
                }
            }
            if (z11) {
                arrayList2.add(this.f5673a[i15]);
            }
            i13 = i15 + 1;
            arrayList = arrayList2;
            bVarArr = bVarArr2;
        }
        System.arraycopy(sVarArr, 0, streams, 0, length);
        j[] jVarArr2 = (j[]) arrayList.toArray(new j[0]);
        this.f5679g = jVarArr2;
        this.f5680i = this.f5675c.a(jVarArr2);
        return j11;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long i(long positionUs) {
        long jI = this.f5679g[0].i(positionUs);
        int i11 = 1;
        while (true) {
            j[] jVarArr = this.f5679g;
            if (i11 >= jVarArr.length) {
                return jI;
            }
            if (jVarArr[i11].i(jI) != jI) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i11++;
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public long j() {
        long j11 = -9223372036854775807L;
        for (j jVar : this.f5679g) {
            long j12 = jVar.j();
            if (j12 == -9223372036854775807L) {
                if (j11 != -9223372036854775807L && jVar.i(j11) != j11) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j11 == -9223372036854775807L) {
                for (j jVar2 : this.f5679g) {
                    if (jVar2 == jVar) {
                        break;
                    }
                    if (jVar2.i(j12) != j12) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j11 = j12;
            } else if (j12 != j11) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j11;
    }

    public j k(int index) {
        j jVar = this.f5673a[index];
        return jVar instanceof a ? ((a) jVar).f5681a : jVar;
    }

    @Override // com.google.android.exoplayer2.source.w.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void m(j ignored) {
        ((j.a) com.google.android.exoplayer2.util.a.e(this.f5677e)).m(this);
    }

    @Override // com.google.android.exoplayer2.source.j
    public TrackGroupArray n() {
        return (TrackGroupArray) com.google.android.exoplayer2.util.a.e(this.f5678f);
    }

    @Override // com.google.android.exoplayer2.source.j.a
    public void o(j preparedPeriod) {
        this.f5676d.remove(preparedPeriod);
        if (this.f5676d.isEmpty()) {
            int i11 = 0;
            for (j jVar : this.f5673a) {
                i11 += jVar.n().f5269a;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i11];
            int i12 = 0;
            for (j jVar2 : this.f5673a) {
                TrackGroupArray trackGroupArrayN = jVar2.n();
                int i13 = trackGroupArrayN.f5269a;
                int i14 = 0;
                while (i14 < i13) {
                    trackGroupArr[i12] = trackGroupArrayN.a(i14);
                    i14++;
                    i12++;
                }
            }
            this.f5678f = new TrackGroupArray(trackGroupArr);
            ((j.a) com.google.android.exoplayer2.util.a.e(this.f5677e)).o(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public long q(long positionUs, q1 seekParameters) {
        j[] jVarArr = this.f5679g;
        return (jVarArr.length > 0 ? jVarArr[0] : this.f5673a[0]).q(positionUs, seekParameters);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void r(j.a callback, long positionUs) {
        this.f5677e = callback;
        Collections.addAll(this.f5676d, this.f5673a);
        for (j jVar : this.f5673a) {
            jVar.r(this, positionUs);
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void t() throws IOException {
        for (j jVar : this.f5673a) {
            jVar.t();
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void u(long positionUs, boolean toKeyframe) {
        for (j jVar : this.f5679g) {
            jVar.u(positionUs, toKeyframe);
        }
    }
}
