package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.x0;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.h0;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MergingMediaSource extends c<Integer> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final x0 f5251u = new x0.c().h("MergingMediaSource").a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f5252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f5253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final k[] f5254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u1[] f5255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayList<k> f5256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d3.d f5257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map<Object, Long> f5258p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h0<Object, b> f5259q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5260r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long[][] f5261s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private IllegalMergeException f5262t;

    public static final class IllegalMergeException extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        public IllegalMergeException(int reason) {
            this.reason = reason;
        }
    }

    private static final class a extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f5263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long[] f5264e;

        public a(u1 timeline, Map<Object, Long> clippedDurationsUs) {
            super(timeline);
            int iP = timeline.p();
            this.f5264e = new long[timeline.p()];
            u1.c cVar = new u1.c();
            for (int i11 = 0; i11 < iP; i11++) {
                this.f5264e[i11] = timeline.n(i11, cVar).f6000n;
            }
            int i12 = timeline.i();
            this.f5263d = new long[i12];
            u1.b bVar = new u1.b();
            for (int i13 = 0; i13 < i12; i13++) {
                timeline.g(i13, bVar, true);
                long jLongValue = ((Long) com.google.android.exoplayer2.util.a.e(clippedDurationsUs.get(bVar.f5977b))).longValue();
                long[] jArr = this.f5263d;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f5979d : jLongValue;
                jArr[i13] = jLongValue;
                long j11 = bVar.f5979d;
                if (j11 != -9223372036854775807L) {
                    long[] jArr2 = this.f5264e;
                    int i14 = bVar.f5978c;
                    jArr2[i14] = jArr2[i14] - (j11 - jLongValue);
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public u1.b g(int periodIndex, u1.b period, boolean setIds) {
            super.g(periodIndex, period, setIds);
            period.f5979d = this.f5263d[periodIndex];
            return period;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.exoplayer2.u1.c o(int r5, com.google.android.exoplayer2.u1.c r6, long r7) {
            /*
                r4 = this;
                super.o(r5, r6, r7)
                long[] r7 = r4.f5264e
                r0 = r7[r5]
                r6.f6000n = r0
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r5 == 0) goto L1e
                long r2 = r6.f5999m
                int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r5 != 0) goto L19
                goto L1e
            L19:
                long r7 = java.lang.Math.min(r2, r0)
                goto L20
            L1e:
                long r7 = r6.f5999m
            L20:
                r6.f5999m = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.MergingMediaSource.a.o(int, com.google.android.exoplayer2.u1$c, long):com.google.android.exoplayer2.u1$c");
        }
    }

    public MergingMediaSource(k... mediaSources) {
        this(false, mediaSources);
    }

    private void K() {
        u1.b bVar = new u1.b();
        for (int i11 = 0; i11 < this.f5260r; i11++) {
            long j11 = -this.f5255m[0].f(i11, bVar).n();
            int i12 = 1;
            while (true) {
                u1[] u1VarArr = this.f5255m;
                if (i12 < u1VarArr.length) {
                    this.f5261s[i11][i12] = j11 - (-u1VarArr[i12].f(i11, bVar).n());
                    i12++;
                }
            }
        }
    }

    private void N() {
        u1[] u1VarArr;
        u1.b bVar = new u1.b();
        for (int i11 = 0; i11 < this.f5260r; i11++) {
            int i12 = 0;
            long j11 = Long.MIN_VALUE;
            while (true) {
                u1VarArr = this.f5255m;
                if (i12 >= u1VarArr.length) {
                    break;
                }
                long j12 = u1VarArr[i12].f(i11, bVar).j();
                if (j12 != -9223372036854775807L) {
                    long j13 = j12 + this.f5261s[i11][i12];
                    if (j11 == Long.MIN_VALUE || j13 < j11) {
                        j11 = j13;
                    }
                }
                i12++;
            }
            Object objM = u1VarArr[0].m(i11);
            this.f5258p.put(objM, Long.valueOf(j11));
            Iterator<b> it = this.f5259q.get(objM).iterator();
            while (it.hasNext()) {
                it.next().v(0L, j11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    @Nullable
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public k.a D(Integer id2, k.a mediaPeriodId) {
        if (id2.intValue() == 0) {
            return mediaPeriodId;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void G(Integer id2, k mediaSource, u1 timeline) {
        if (this.f5262t != null) {
            return;
        }
        if (this.f5260r == -1) {
            this.f5260r = timeline.i();
        } else if (timeline.i() != this.f5260r) {
            this.f5262t = new IllegalMergeException(0);
            return;
        }
        if (this.f5261s.length == 0) {
            this.f5261s = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f5260r, this.f5255m.length);
        }
        this.f5256n.remove(mediaSource);
        this.f5255m[id2.intValue()] = timeline;
        if (this.f5256n.isEmpty()) {
            if (this.f5252j) {
                K();
            }
            u1 aVar = this.f5255m[0];
            if (this.f5253k) {
                N();
                aVar = new a(aVar, this.f5258p);
            }
            y(aVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        k[] kVarArr = this.f5254l;
        return kVarArr.length > 0 ? kVarArr[0].c() : f5251u;
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.k
    public void d() throws IOException {
        IllegalMergeException illegalMergeException = this.f5262t;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.d();
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(j mediaPeriod) {
        if (this.f5253k) {
            b bVar = (b) mediaPeriod;
            Iterator<Map.Entry<Object, b>> it = this.f5259q.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, b> next = it.next();
                if (next.getValue().equals(bVar)) {
                    this.f5259q.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            mediaPeriod = bVar.f5281a;
        }
        m mVar = (m) mediaPeriod;
        int i11 = 0;
        while (true) {
            k[] kVarArr = this.f5254l;
            if (i11 >= kVarArr.length) {
                return;
            }
            kVarArr[i11].h(mVar.k(i11));
            i11++;
        }
    }

    @Override // com.google.android.exoplayer2.source.k
    public j j(k.a id2, s3.b allocator, long startPositionUs) {
        int length = this.f5254l.length;
        j[] jVarArr = new j[length];
        int iB = this.f5255m[0].b(id2.f74330a);
        for (int i11 = 0; i11 < length; i11++) {
            jVarArr[i11] = this.f5254l[i11].j(id2.c(this.f5255m[i11].m(iB)), allocator, startPositionUs - this.f5261s[iB][i11]);
        }
        m mVar = new m(this.f5257o, this.f5261s[iB], jVarArr);
        if (!this.f5253k) {
            return mVar;
        }
        b bVar = new b(mVar, true, 0L, ((Long) com.google.android.exoplayer2.util.a.e(this.f5258p.get(id2.f74330a))).longValue());
        this.f5259q.put(id2.f74330a, bVar);
        return bVar;
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void x(@Nullable s3.r mediaTransferListener) {
        super.x(mediaTransferListener);
        for (int i11 = 0; i11 < this.f5254l.length; i11++) {
            I(Integer.valueOf(i11), this.f5254l[i11]);
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void z() {
        super.z();
        Arrays.fill(this.f5255m, (Object) null);
        this.f5260r = -1;
        this.f5262t = null;
        this.f5256n.clear();
        Collections.addAll(this.f5256n, this.f5254l);
    }

    public MergingMediaSource(boolean adjustPeriodTimeOffsets, k... mediaSources) {
        this(adjustPeriodTimeOffsets, false, mediaSources);
    }

    public MergingMediaSource(boolean adjustPeriodTimeOffsets, boolean clipDurations, k... mediaSources) {
        this(adjustPeriodTimeOffsets, clipDurations, new d3.f(), mediaSources);
    }

    public MergingMediaSource(boolean adjustPeriodTimeOffsets, boolean clipDurations, d3.d compositeSequenceableLoaderFactory, k... mediaSources) {
        this.f5252j = adjustPeriodTimeOffsets;
        this.f5253k = clipDurations;
        this.f5254l = mediaSources;
        this.f5257o = compositeSequenceableLoaderFactory;
        this.f5256n = new ArrayList<>(Arrays.asList(mediaSources));
        this.f5260r = -1;
        this.f5255m = new u1[mediaSources.length];
        this.f5261s = new long[0][];
        this.f5258p = new HashMap();
        this.f5259q = MultimapBuilder.a().a().e();
    }
}
