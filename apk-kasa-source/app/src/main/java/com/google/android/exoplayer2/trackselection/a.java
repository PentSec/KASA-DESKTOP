package com.google.android.exoplayer2.trackselection;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.b;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.e0;
import com.google.common.collect.h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import r3.e;

/* JADX INFO: compiled from: AdaptiveTrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends r3.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s3.d f5937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f5938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f5939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f5940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f5941l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f5942m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ImmutableList<C0083a> f5943n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f5944o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f5945p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5946q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5947r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f5948s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private f3.d f5949t;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static final class C0083a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5951b;

        public C0083a(long totalBandwidth, long allocatedBandwidth) {
            this.f5950a = totalBandwidth;
            this.f5951b = allocatedBandwidth;
        }

        public boolean equals(@Nullable Object o11) {
            if (this == o11) {
                return true;
            }
            if (!(o11 instanceof C0083a)) {
                return false;
            }
            C0083a c0083a = (C0083a) o11;
            return this.f5950a == c0083a.f5950a && this.f5951b == c0083a.f5951b;
        }

        public int hashCode() {
            return (((int) this.f5950a) * 31) + ((int) this.f5951b);
        }
    }

    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static class b implements b.InterfaceC0084b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f5955d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f5956e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.c f5957f;

        public b() {
            this(10000, 25000, 25000, 0.7f, 0.75f, com.google.android.exoplayer2.util.c.f6583a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.trackselection.b.InterfaceC0084b
        public final com.google.android.exoplayer2.trackselection.b[] a(b.a[] definitions, s3.d bandwidthMeter, k.a mediaPeriodId, u1 timeline) {
            ImmutableList immutableListB = a.B(definitions);
            com.google.android.exoplayer2.trackselection.b[] bVarArr = new com.google.android.exoplayer2.trackselection.b[definitions.length];
            for (int i11 = 0; i11 < definitions.length; i11++) {
                b.a aVar = definitions[i11];
                if (aVar != null) {
                    int[] iArr = aVar.f5959b;
                    if (iArr.length != 0) {
                        bVarArr[i11] = iArr.length == 1 ? new e(aVar.f5958a, iArr[0], aVar.f5960c) : b(aVar.f5958a, iArr, aVar.f5960c, bandwidthMeter, (ImmutableList) immutableListB.get(i11));
                    }
                }
            }
            return bVarArr;
        }

        protected a b(TrackGroup group, int[] tracks, int type, s3.d bandwidthMeter, ImmutableList<C0083a> adaptationCheckpoints) {
            return new a(group, tracks, type, bandwidthMeter, this.f5952a, this.f5953b, this.f5954c, this.f5955d, this.f5956e, adaptationCheckpoints, this.f5957f);
        }

        public b(int minDurationForQualityIncreaseMs, int maxDurationForQualityDecreaseMs, int minDurationToRetainAfterDiscardMs, float bandwidthFraction, float bufferedFractionToLiveEdgeForQualityIncrease, com.google.android.exoplayer2.util.c clock) {
            this.f5952a = minDurationForQualityIncreaseMs;
            this.f5953b = maxDurationForQualityDecreaseMs;
            this.f5954c = minDurationToRetainAfterDiscardMs;
            this.f5955d = bandwidthFraction;
            this.f5956e = bufferedFractionToLiveEdgeForQualityIncrease;
            this.f5957f = clock;
        }
    }

    protected a(TrackGroup group, int[] tracks, int type, s3.d bandwidthMeter, long minDurationForQualityIncreaseMs, long maxDurationForQualityDecreaseMs, long minDurationToRetainAfterDiscardMs, float bandwidthFraction, float bufferedFractionToLiveEdgeForQualityIncrease, List<C0083a> adaptationCheckpoints, com.google.android.exoplayer2.util.c clock) {
        super(group, tracks, type);
        if (minDurationToRetainAfterDiscardMs < minDurationForQualityIncreaseMs) {
            s.h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            minDurationToRetainAfterDiscardMs = minDurationForQualityIncreaseMs;
        }
        this.f5937h = bandwidthMeter;
        this.f5938i = minDurationForQualityIncreaseMs * 1000;
        this.f5939j = maxDurationForQualityDecreaseMs * 1000;
        this.f5940k = minDurationToRetainAfterDiscardMs * 1000;
        this.f5941l = bandwidthFraction;
        this.f5942m = bufferedFractionToLiveEdgeForQualityIncrease;
        this.f5943n = ImmutableList.copyOf((Collection) adaptationCheckpoints);
        this.f5944o = clock;
        this.f5945p = 1.0f;
        this.f5947r = 0;
        this.f5948s = -9223372036854775807L;
    }

    private int A(long nowMs, long chunkDurationUs) {
        long jC = C(chunkDurationUs);
        int i11 = 0;
        for (int i12 = 0; i12 < this.f87613b; i12++) {
            if (nowMs == Long.MIN_VALUE || !e(i12, nowMs)) {
                Format formatO = o(i12);
                if (z(formatO, formatO.f4033i, jC)) {
                    return i12;
                }
                i11 = i12;
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableList<ImmutableList<C0083a>> B(b.a[] definitions) {
        ArrayList arrayList = new ArrayList();
        for (b.a aVar : definitions) {
            if (aVar == null || aVar.f5959b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.a aVarBuilder = ImmutableList.builder();
                aVarBuilder.a(new C0083a(0L, 0L));
                arrayList.add(aVarBuilder);
            }
        }
        long[][] jArrG = G(definitions);
        int[] iArr = new int[jArrG.length];
        long[] jArr = new long[jArrG.length];
        for (int i11 = 0; i11 < jArrG.length; i11++) {
            long[] jArr2 = jArrG[i11];
            jArr[i11] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        y(arrayList, jArr);
        ImmutableList<Integer> immutableListH = H(jArrG);
        for (int i12 = 0; i12 < immutableListH.size(); i12++) {
            int iIntValue = immutableListH.get(i12).intValue();
            int i13 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i13;
            jArr[iIntValue] = jArrG[iIntValue][i13];
            y(arrayList, jArr);
        }
        for (int i14 = 0; i14 < definitions.length; i14++) {
            if (arrayList.get(i14) != null) {
                jArr[i14] = jArr[i14] * 2;
            }
        }
        y(arrayList, jArr);
        ImmutableList.a aVarBuilder2 = ImmutableList.builder();
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            ImmutableList.a aVar2 = (ImmutableList.a) arrayList.get(i15);
            aVarBuilder2.a(aVar2 == null ? ImmutableList.of() : aVar2.k());
        }
        return aVarBuilder2.k();
    }

    private long C(long chunkDurationUs) {
        long jI = I(chunkDurationUs);
        if (this.f5943n.isEmpty()) {
            return jI;
        }
        int i11 = 1;
        while (i11 < this.f5943n.size() - 1 && this.f5943n.get(i11).f5950a < jI) {
            i11++;
        }
        C0083a c0083a = this.f5943n.get(i11 - 1);
        C0083a c0083a2 = this.f5943n.get(i11);
        long j11 = c0083a.f5950a;
        float f11 = (jI - j11) / (c0083a2.f5950a - j11);
        return c0083a.f5951b + ((long) (f11 * (c0083a2.f5951b - r2)));
    }

    private long D(List<? extends f3.d> queue) {
        if (queue.isEmpty()) {
            return -9223372036854775807L;
        }
        f3.d dVar = (f3.d) e0.f(queue);
        long j11 = dVar.f75638g;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j12 = dVar.f75639h;
        if (j12 != -9223372036854775807L) {
            return j12 - j11;
        }
        return -9223372036854775807L;
    }

    private long F(f3.e[] mediaChunkIterators, List<? extends f3.d> queue) {
        int i11 = this.f5946q;
        if (i11 < mediaChunkIterators.length && mediaChunkIterators[i11].next()) {
            f3.e eVar = mediaChunkIterators[this.f5946q];
            return eVar.a() - eVar.b();
        }
        for (f3.e eVar2 : mediaChunkIterators) {
            if (eVar2.next()) {
                return eVar2.a() - eVar2.b();
            }
        }
        return D(queue);
    }

    private static long[][] G(b.a[] definitions) {
        long[][] jArr = new long[definitions.length][];
        for (int i11 = 0; i11 < definitions.length; i11++) {
            b.a aVar = definitions[i11];
            if (aVar == null) {
                jArr[i11] = new long[0];
            } else {
                jArr[i11] = new long[aVar.f5959b.length];
                int i12 = 0;
                while (true) {
                    if (i12 >= aVar.f5959b.length) {
                        break;
                    }
                    jArr[i11][i12] = aVar.f5958a.a(r5[i12]).f4033i;
                    i12++;
                }
                Arrays.sort(jArr[i11]);
            }
        }
        return jArr;
    }

    private static ImmutableList<Integer> H(long[][] trackBitrates) {
        h0 h0VarE = MultimapBuilder.c().a().e();
        for (int i11 = 0; i11 < trackBitrates.length; i11++) {
            long[] jArr = trackBitrates[i11];
            if (jArr.length > 1) {
                int length = jArr.length;
                double[] dArr = new double[length];
                int i12 = 0;
                while (true) {
                    long[] jArr2 = trackBitrates[i11];
                    double dLog = 0.0d;
                    if (i12 >= jArr2.length) {
                        break;
                    }
                    long j11 = jArr2[i12];
                    if (j11 != -1) {
                        dLog = Math.log(j11);
                    }
                    dArr[i12] = dLog;
                    i12++;
                }
                int i13 = length - 1;
                double d11 = dArr[i13] - dArr[0];
                int i14 = 0;
                while (i14 < i13) {
                    double d12 = dArr[i14];
                    i14++;
                    h0VarE.put(Double.valueOf(d11 == 0.0d ? 1.0d : (((d12 + dArr[i14]) * 0.5d) - dArr[0]) / d11), Integer.valueOf(i11));
                }
            }
        }
        return ImmutableList.copyOf(h0VarE.values());
    }

    private long I(long chunkDurationUs) {
        long jB = (long) (this.f5937h.b() * this.f5941l);
        long jF = this.f5937h.f();
        if (jF == -9223372036854775807L || chunkDurationUs == -9223372036854775807L) {
            return (long) (jB / this.f5945p);
        }
        float f11 = chunkDurationUs;
        return (long) ((jB * Math.max((f11 / this.f5945p) - jF, 0.0f)) / f11);
    }

    private long J(long availableDurationUs) {
        return (availableDurationUs > (-9223372036854775807L) ? 1 : (availableDurationUs == (-9223372036854775807L) ? 0 : -1)) != 0 && (availableDurationUs > this.f5938i ? 1 : (availableDurationUs == this.f5938i ? 0 : -1)) <= 0 ? (long) (availableDurationUs * this.f5942m) : this.f5938i;
    }

    private static void y(List<ImmutableList.a<C0083a>> checkPointBuilders, long[] checkpointBitrates) {
        long j11 = 0;
        for (long j12 : checkpointBitrates) {
            j11 += j12;
        }
        for (int i11 = 0; i11 < checkPointBuilders.size(); i11++) {
            ImmutableList.a<C0083a> aVar = checkPointBuilders.get(i11);
            if (aVar != null) {
                aVar.a(new C0083a(j11, checkpointBitrates[i11]));
            }
        }
    }

    protected long E() {
        return this.f5940k;
    }

    protected boolean K(long nowMs, List<? extends f3.d> queue) {
        long j11 = this.f5948s;
        return j11 == -9223372036854775807L || nowMs - j11 >= 1000 || !(queue.isEmpty() || ((f3.d) e0.f(queue)).equals(this.f5949t));
    }

    @Override // r3.b, com.google.android.exoplayer2.trackselection.b
    @CallSuper
    public void b() {
        this.f5949t = null;
    }

    @Override // r3.b, com.google.android.exoplayer2.trackselection.b
    @CallSuper
    public void c() {
        this.f5948s = -9223372036854775807L;
        this.f5949t = null;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public int d() {
        return this.f5946q;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public void i(long playbackPositionUs, long bufferedDurationUs, long availableDurationUs, List<? extends f3.d> queue, f3.e[] mediaChunkIterators) {
        long jElapsedRealtime = this.f5944o.elapsedRealtime();
        long jF = F(mediaChunkIterators, queue);
        int i11 = this.f5947r;
        if (i11 == 0) {
            this.f5947r = 1;
            this.f5946q = A(jElapsedRealtime, jF);
            return;
        }
        int i12 = this.f5946q;
        int iS = queue.isEmpty() ? -1 : s(((f3.d) e0.f(queue)).f75635d);
        if (iS != -1) {
            i11 = ((f3.d) e0.f(queue)).f75636e;
            i12 = iS;
        }
        int iA = A(jElapsedRealtime, jF);
        if (!e(i12, jElapsedRealtime)) {
            Format formatO = o(i12);
            Format formatO2 = o(iA);
            if ((formatO2.f4033i > formatO.f4033i && bufferedDurationUs < J(availableDurationUs)) || (formatO2.f4033i < formatO.f4033i && bufferedDurationUs >= this.f5939j)) {
                iA = i12;
            }
        }
        if (iA != i12) {
            i11 = 3;
        }
        this.f5947r = i11;
        this.f5946q = iA;
    }

    @Override // r3.b, com.google.android.exoplayer2.trackselection.b
    public int j(long playbackPositionUs, List<? extends f3.d> queue) {
        int i11;
        int i12;
        long jElapsedRealtime = this.f5944o.elapsedRealtime();
        if (!K(jElapsedRealtime, queue)) {
            return queue.size();
        }
        this.f5948s = jElapsedRealtime;
        this.f5949t = queue.isEmpty() ? null : (f3.d) e0.f(queue);
        if (queue.isEmpty()) {
            return 0;
        }
        int size = queue.size();
        long jY = s0.Y(queue.get(size - 1).f75638g - playbackPositionUs, this.f5945p);
        long jE = E();
        if (jY < jE) {
            return size;
        }
        Format formatO = o(A(jElapsedRealtime, D(queue)));
        for (int i13 = 0; i13 < size; i13++) {
            f3.d dVar = queue.get(i13);
            Format format = dVar.f75635d;
            if (s0.Y(dVar.f75638g - playbackPositionUs, this.f5945p) >= jE && format.f4033i < formatO.f4033i && (i11 = format.f4044y) != -1 && i11 < 720 && (i12 = format.f4043x) != -1 && i12 < 1280 && i11 < formatO.f4044y) {
                return i13;
            }
        }
        return size;
    }

    @Override // r3.b, com.google.android.exoplayer2.trackselection.b
    public void p(float playbackSpeed) {
        this.f5945p = playbackSpeed;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    @Nullable
    public Object q() {
        return null;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public int t() {
        return this.f5947r;
    }

    protected boolean z(Format format, int trackBitrate, long effectiveBitrate) {
        return ((long) trackBitrate) <= effectiveBitrate;
    }
}
