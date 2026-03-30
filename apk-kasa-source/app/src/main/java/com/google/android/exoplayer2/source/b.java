package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: ClippingMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements j, j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private j.a f5282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f5283c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f5284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f5285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f5286f;

    /* JADX INFO: compiled from: ClippingMediaPeriod.java */
    private final class a implements d3.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d3.s f5287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5288b;

        public a(d3.s childStream) {
            this.f5287a = childStream;
        }

        @Override // d3.s
        public int a(u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
            if (b.this.l()) {
                return -3;
            }
            if (this.f5288b) {
                buffer.setFlags(4);
                return -4;
            }
            int iA = this.f5287a.a(formatHolder, buffer, readFlags);
            if (iA == -5) {
                Format format = (Format) com.google.android.exoplayer2.util.a.e(formatHolder.f5972b);
                int i11 = format.W;
                if (i11 != 0 || format.X != 0) {
                    b bVar = b.this;
                    if (bVar.f5285e != 0) {
                        i11 = 0;
                    }
                    formatHolder.f5972b = format.a().M(i11).N(bVar.f5286f == Long.MIN_VALUE ? format.X : 0).E();
                }
                return -5;
            }
            b bVar2 = b.this;
            long j11 = bVar2.f5286f;
            if (j11 == Long.MIN_VALUE || ((iA != -4 || buffer.f4385d < j11) && !(iA == -3 && bVar2.d() == Long.MIN_VALUE && !buffer.f4384c))) {
                return iA;
            }
            buffer.clear();
            buffer.setFlags(4);
            this.f5288b = true;
            return -4;
        }

        @Override // d3.s
        public void b() throws IOException {
            this.f5287a.b();
        }

        @Override // d3.s
        public int c(long positionUs) {
            if (b.this.l()) {
                return -3;
            }
            return this.f5287a.c(positionUs);
        }

        public void d() {
            this.f5288b = false;
        }

        @Override // d3.s
        public boolean isReady() {
            return !b.this.l() && this.f5287a.isReady();
        }
    }

    public b(j mediaPeriod, boolean enableInitialDiscontinuity, long startUs, long endUs) {
        this.f5281a = mediaPeriod;
        this.f5284d = enableInitialDiscontinuity ? startUs : -9223372036854775807L;
        this.f5285e = startUs;
        this.f5286f = endUs;
    }

    private q1 k(long positionUs, q1 seekParameters) {
        long jR = s0.r(seekParameters.f5107a, 0L, positionUs - this.f5285e);
        long j11 = seekParameters.f5108b;
        long j12 = this.f5286f;
        long jR2 = s0.r(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - positionUs);
        return (jR == seekParameters.f5107a && jR2 == seekParameters.f5108b) ? seekParameters : new q1(jR, jR2);
    }

    private static boolean s(long startUs, com.google.android.exoplayer2.trackselection.b[] selections) {
        if (startUs != 0) {
            for (com.google.android.exoplayer2.trackselection.b bVar : selections) {
                if (bVar != null) {
                    Format formatL = bVar.l();
                    if (!com.google.android.exoplayer2.util.w.a(formatL.f4038q, formatL.f4034k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.f5281a.a();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean c(long positionUs) {
        return this.f5281a.c(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long d() {
        long jD = this.f5281a.d();
        if (jD != Long.MIN_VALUE) {
            long j11 = this.f5286f;
            if (j11 == Long.MIN_VALUE || jD < j11) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public void e(long positionUs) {
        this.f5281a.e(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long f() {
        long jF = this.f5281a.f();
        if (jF != Long.MIN_VALUE) {
            long j11 = this.f5286f;
            if (j11 == Long.MIN_VALUE || jF < j11) {
                return jF;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // com.google.android.exoplayer2.source.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long h(com.google.android.exoplayer2.trackselection.b[] r13, boolean[] r14, d3.s[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.b$a[] r2 = new com.google.android.exoplayer2.source.b.a[r2]
            r0.f5283c = r2
            int r2 = r1.length
            d3.s[] r9 = new d3.s[r2]
            r10 = 0
            r2 = r10
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L21
            com.google.android.exoplayer2.source.b$a[] r3 = r0.f5283c
            r4 = r1[r2]
            com.google.android.exoplayer2.source.b$a r4 = (com.google.android.exoplayer2.source.b.a) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            d3.s r11 = r4.f5287a
        L1c:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L21:
            com.google.android.exoplayer2.source.j r2 = r0.f5281a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.h(r3, r4, r5, r6, r7)
            boolean r4 = r12.l()
            if (r4 == 0) goto L43
            long r4 = r0.f5285e
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L43
            r6 = r13
            boolean r4 = s(r4, r13)
            if (r4 == 0) goto L43
            r4 = r2
            goto L48
        L43:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.f5284d = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L63
            long r4 = r0.f5285e
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L61
            long r4 = r0.f5286f
            r6 = -9223372036854775808
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 == 0) goto L63
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 > 0) goto L61
            goto L63
        L61:
            r4 = r10
            goto L64
        L63:
            r4 = 1
        L64:
            com.google.android.exoplayer2.util.a.g(r4)
        L67:
            int r4 = r1.length
            if (r10 >= r4) goto L8d
            r4 = r9[r10]
            if (r4 != 0) goto L73
            com.google.android.exoplayer2.source.b$a[] r4 = r0.f5283c
            r4[r10] = r11
            goto L84
        L73:
            com.google.android.exoplayer2.source.b$a[] r5 = r0.f5283c
            r6 = r5[r10]
            if (r6 == 0) goto L7d
            d3.s r6 = r6.f5287a
            if (r6 == r4) goto L84
        L7d:
            com.google.android.exoplayer2.source.b$a r6 = new com.google.android.exoplayer2.source.b$a
            r6.<init>(r4)
            r5[r10] = r6
        L84:
            com.google.android.exoplayer2.source.b$a[] r4 = r0.f5283c
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L67
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.b.h(com.google.android.exoplayer2.trackselection.b[], boolean[], d3.s[], boolean[], long):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // com.google.android.exoplayer2.source.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long i(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f5284d = r0
            com.google.android.exoplayer2.source.b$a[] r0 = r5.f5283c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.d()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.j r0 = r5.f5281a
            long r0 = r0.i(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.f5285e
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r6 = r5.f5286f
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L34
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.google.android.exoplayer2.util.a.g(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.b.i(long):long");
    }

    @Override // com.google.android.exoplayer2.source.j
    public long j() {
        if (l()) {
            long j11 = this.f5284d;
            this.f5284d = -9223372036854775807L;
            long j12 = j();
            return j12 != -9223372036854775807L ? j12 : j11;
        }
        long j13 = this.f5281a.j();
        if (j13 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z11 = true;
        com.google.android.exoplayer2.util.a.g(j13 >= this.f5285e);
        long j14 = this.f5286f;
        if (j14 != Long.MIN_VALUE && j13 > j14) {
            z11 = false;
        }
        com.google.android.exoplayer2.util.a.g(z11);
        return j13;
    }

    boolean l() {
        return this.f5284d != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.j
    public TrackGroupArray n() {
        return this.f5281a.n();
    }

    @Override // com.google.android.exoplayer2.source.j.a
    public void o(j mediaPeriod) {
        ((j.a) com.google.android.exoplayer2.util.a.e(this.f5282b)).o(this);
    }

    @Override // com.google.android.exoplayer2.source.w.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void m(j source) {
        ((j.a) com.google.android.exoplayer2.util.a.e(this.f5282b)).m(this);
    }

    @Override // com.google.android.exoplayer2.source.j
    public long q(long positionUs, q1 seekParameters) {
        long j11 = this.f5285e;
        if (positionUs == j11) {
            return j11;
        }
        return this.f5281a.q(positionUs, k(positionUs, seekParameters));
    }

    @Override // com.google.android.exoplayer2.source.j
    public void r(j.a callback, long positionUs) {
        this.f5282b = callback;
        this.f5281a.r(this, positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void t() throws IOException {
        this.f5281a.t();
    }

    @Override // com.google.android.exoplayer2.source.j
    public void u(long positionUs, boolean toKeyframe) {
        this.f5281a.u(positionUs, toKeyframe);
    }

    public void v(long startUs, long endUs) {
        this.f5285e = startUs;
        this.f5286f = endUs;
    }
}
