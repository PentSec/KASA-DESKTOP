package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: MediaPeriodQueue.java */
/* JADX INFO: loaded from: classes.dex */
final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1.b f4366a = new u1.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u1.c f4367b = new u1.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final h2.h1 f4368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f4369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private z0 f4373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private z0 f4374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private z0 f4375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private Object f4377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4378m;

    public c1(@Nullable h2.h1 analyticsCollector, Handler analyticsCollectorHandler) {
        this.f4368c = analyticsCollector;
        this.f4369d = analyticsCollectorHandler;
    }

    private static k.a B(u1 timeline, Object periodUid, long positionUs, long windowSequenceNumber, u1.b period) {
        timeline.h(periodUid, period);
        int iE = period.e(positionUs);
        return iE == -1 ? new k.a(periodUid, windowSequenceNumber, period.d(positionUs)) : new k.a(periodUid, iE, period.k(iE), windowSequenceNumber);
    }

    private long C(u1 timeline, Object periodUid) {
        int iB;
        int i11 = timeline.h(periodUid, this.f4366a).f5978c;
        Object obj = this.f4377l;
        if (obj != null && (iB = timeline.b(obj)) != -1 && timeline.f(iB, this.f4366a).f5978c == i11) {
            return this.f4378m;
        }
        for (z0 z0VarJ = this.f4373h; z0VarJ != null; z0VarJ = z0VarJ.j()) {
            if (z0VarJ.f6974b.equals(periodUid)) {
                return z0VarJ.f6978f.f4076a.f74333d;
            }
        }
        for (z0 z0VarJ2 = this.f4373h; z0VarJ2 != null; z0VarJ2 = z0VarJ2.j()) {
            int iB2 = timeline.b(z0VarJ2.f6974b);
            if (iB2 != -1 && timeline.f(iB2, this.f4366a).f5978c == i11) {
                return z0VarJ2.f6978f.f4076a.f74333d;
            }
        }
        long j11 = this.f4370e;
        this.f4370e = 1 + j11;
        if (this.f4373h == null) {
            this.f4377l = periodUid;
            this.f4378m = j11;
        }
        return j11;
    }

    private boolean E(u1 timeline) {
        z0 z0VarJ = this.f4373h;
        if (z0VarJ == null) {
            return true;
        }
        int iB = timeline.b(z0VarJ.f6974b);
        while (true) {
            iB = timeline.d(iB, this.f4366a, this.f4367b, this.f4371f, this.f4372g);
            while (z0VarJ.j() != null && !z0VarJ.f6978f.f4082g) {
                z0VarJ = z0VarJ.j();
            }
            z0 z0VarJ2 = z0VarJ.j();
            if (iB == -1 || z0VarJ2 == null || timeline.b(z0VarJ2.f6974b) != iB) {
                break;
            }
            z0VarJ = z0VarJ2;
        }
        boolean z11 = z(z0VarJ);
        z0VarJ.f6978f = r(timeline, z0VarJ.f6978f);
        return !z11;
    }

    private boolean d(long previousDurationUs, long newDurationUs) {
        return previousDurationUs == -9223372036854775807L || previousDurationUs == newDurationUs;
    }

    private boolean e(a1 oldInfo, a1 newInfo) {
        return oldInfo.f4077b == newInfo.f4077b && oldInfo.f4076a.equals(newInfo.f4076a);
    }

    @Nullable
    private a1 h(g1 playbackInfo) {
        return k(playbackInfo.f4650a, playbackInfo.f4651b, playbackInfo.f4652c, playbackInfo.f4668s);
    }

    @Nullable
    private a1 i(u1 timeline, z0 mediaPeriodHolder, long rendererPositionUs) {
        long j11;
        a1 a1Var = mediaPeriodHolder.f6978f;
        long jL = (mediaPeriodHolder.l() + a1Var.f4080e) - rendererPositionUs;
        if (a1Var.f4082g) {
            long j12 = 0;
            int iD = timeline.d(timeline.b(a1Var.f4076a.f74330a), this.f4366a, this.f4367b, this.f4371f, this.f4372g);
            if (iD == -1) {
                return null;
            }
            int i11 = timeline.g(iD, this.f4366a, true).f5978c;
            Object obj = this.f4366a.f5977b;
            long j13 = a1Var.f4076a.f74333d;
            if (timeline.n(i11, this.f4367b).f6001o == iD) {
                Pair<Object, Long> pairK = timeline.k(this.f4367b, this.f4366a, i11, -9223372036854775807L, Math.max(0L, jL));
                if (pairK == null) {
                    return null;
                }
                obj = pairK.first;
                long jLongValue = ((Long) pairK.second).longValue();
                z0 z0VarJ = mediaPeriodHolder.j();
                if (z0VarJ == null || !z0VarJ.f6974b.equals(obj)) {
                    j13 = this.f4370e;
                    this.f4370e = 1 + j13;
                } else {
                    j13 = z0VarJ.f6978f.f4076a.f74333d;
                }
                j11 = jLongValue;
                j12 = -9223372036854775807L;
            } else {
                j11 = 0;
            }
            return k(timeline, B(timeline, obj, j11, j13, this.f4366a), j12, j11);
        }
        k.a aVar = a1Var.f4076a;
        timeline.h(aVar.f74330a, this.f4366a);
        if (!aVar.b()) {
            int iK = this.f4366a.k(aVar.f74334e);
            if (iK != this.f4366a.a(aVar.f74334e)) {
                return l(timeline, aVar.f74330a, aVar.f74334e, iK, a1Var.f4080e, aVar.f74333d);
            }
            return m(timeline, aVar.f74330a, n(timeline, aVar.f74330a, aVar.f74334e), a1Var.f4080e, aVar.f74333d);
        }
        int i12 = aVar.f74331b;
        int iA = this.f4366a.a(i12);
        if (iA == -1) {
            return null;
        }
        int iL = this.f4366a.l(i12, aVar.f74332c);
        if (iL < iA) {
            return l(timeline, aVar.f74330a, i12, iL, a1Var.f4078c, aVar.f74333d);
        }
        long jLongValue2 = a1Var.f4078c;
        if (jLongValue2 == -9223372036854775807L) {
            u1.c cVar = this.f4367b;
            u1.b bVar = this.f4366a;
            Pair<Object, Long> pairK2 = timeline.k(cVar, bVar, bVar.f5978c, -9223372036854775807L, Math.max(0L, jL));
            if (pairK2 == null) {
                return null;
            }
            jLongValue2 = ((Long) pairK2.second).longValue();
        }
        return m(timeline, aVar.f74330a, Math.max(n(timeline, aVar.f74330a, aVar.f74331b), jLongValue2), a1Var.f4078c, aVar.f74333d);
    }

    @Nullable
    private a1 k(u1 timeline, k.a id2, long requestedContentPositionUs, long startPositionUs) {
        timeline.h(id2.f74330a, this.f4366a);
        return id2.b() ? l(timeline, id2.f74330a, id2.f74331b, id2.f74332c, requestedContentPositionUs, id2.f74333d) : m(timeline, id2.f74330a, startPositionUs, requestedContentPositionUs, id2.f74333d);
    }

    private a1 l(u1 timeline, Object periodUid, int adGroupIndex, int adIndexInAdGroup, long contentPositionUs, long windowSequenceNumber) {
        k.a aVar = new k.a(periodUid, adGroupIndex, adIndexInAdGroup, windowSequenceNumber);
        long jB = timeline.h(aVar.f74330a, this.f4366a).b(aVar.f74331b, aVar.f74332c);
        long jG = adIndexInAdGroup == this.f4366a.k(adGroupIndex) ? this.f4366a.g() : 0L;
        return new a1(aVar, (jB == -9223372036854775807L || jG < jB) ? jG : Math.max(0L, jB - 1), contentPositionUs, -9223372036854775807L, jB, this.f4366a.q(aVar.f74331b), false, false, false);
    }

    private a1 m(u1 timeline, Object periodUid, long startPositionUs, long requestedContentPositionUs, long windowSequenceNumber) {
        long jMax = startPositionUs;
        timeline.h(periodUid, this.f4366a);
        int iD = this.f4366a.d(jMax);
        k.a aVar = new k.a(periodUid, windowSequenceNumber, iD);
        boolean zS = s(aVar);
        boolean zU = u(timeline, aVar);
        boolean zT = t(timeline, aVar, zS);
        boolean z11 = iD != -1 && this.f4366a.q(iD);
        long jF = iD != -1 ? this.f4366a.f(iD) : -9223372036854775807L;
        long j11 = (jF == -9223372036854775807L || jF == Long.MIN_VALUE) ? this.f4366a.f5979d : jF;
        if (j11 != -9223372036854775807L && jMax >= j11) {
            jMax = Math.max(0L, j11 - 1);
        }
        return new a1(aVar, jMax, requestedContentPositionUs, jF, j11, z11, zS, zU, zT);
    }

    private long n(u1 timeline, Object periodUid, int adGroupIndex) {
        timeline.h(periodUid, this.f4366a);
        long jF = this.f4366a.f(adGroupIndex);
        return jF == Long.MIN_VALUE ? this.f4366a.f5979d : jF + this.f4366a.h(adGroupIndex);
    }

    private boolean s(k.a id2) {
        return !id2.b() && id2.f74334e == -1;
    }

    private boolean t(u1 timeline, k.a id2, boolean isLastMediaPeriodInPeriod) {
        int iB = timeline.b(id2.f74330a);
        return !timeline.n(timeline.f(iB, this.f4366a).f5978c, this.f4367b).f5995i && timeline.r(iB, this.f4366a, this.f4367b, this.f4371f, this.f4372g) && isLastMediaPeriodInPeriod;
    }

    private boolean u(u1 timeline, k.a id2) {
        if (s(id2)) {
            return timeline.n(timeline.h(id2.f74330a, this.f4366a).f5978c, this.f4367b).f6002p == timeline.b(id2.f74330a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(ImmutableList.a aVar, k.a aVar2) {
        this.f4368c.N2(aVar.k(), aVar2);
    }

    private void x() {
        if (this.f4368c != null) {
            final ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (z0 z0VarJ = this.f4373h; z0VarJ != null; z0VarJ = z0VarJ.j()) {
                aVarBuilder.a(z0VarJ.f6978f.f4076a);
            }
            z0 z0Var = this.f4374i;
            final k.a aVar = z0Var == null ? null : z0Var.f6978f.f4076a;
            this.f4369d.post(new Runnable() { // from class: com.google.android.exoplayer2.b1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4361a.w(aVarBuilder, aVar);
                }
            });
        }
    }

    public k.a A(u1 timeline, Object periodUid, long positionUs) {
        return B(timeline, periodUid, positionUs, C(timeline, periodUid), this.f4366a);
    }

    public boolean D() {
        z0 z0Var = this.f4375j;
        return z0Var == null || (!z0Var.f6978f.f4084i && z0Var.q() && this.f4375j.f6978f.f4080e != -9223372036854775807L && this.f4376k < 100);
    }

    public boolean F(u1 timeline, long rendererPositionUs, long maxRendererReadPositionUs) {
        a1 a1VarR;
        z0 z0VarJ = this.f4373h;
        z0 z0Var = null;
        while (z0VarJ != null) {
            a1 a1Var = z0VarJ.f6978f;
            if (z0Var == null) {
                a1VarR = r(timeline, a1Var);
            } else {
                a1 a1VarI = i(timeline, z0Var, rendererPositionUs);
                if (a1VarI == null) {
                    return !z(z0Var);
                }
                if (!e(a1Var, a1VarI)) {
                    return !z(z0Var);
                }
                a1VarR = a1VarI;
            }
            z0VarJ.f6978f = a1VarR.a(a1Var.f4078c);
            if (!d(a1Var.f4080e, a1VarR.f4080e)) {
                z0VarJ.A();
                long j11 = a1VarR.f4080e;
                return (z(z0VarJ) || (z0VarJ == this.f4374i && !z0VarJ.f6978f.f4081f && ((maxRendererReadPositionUs > Long.MIN_VALUE ? 1 : (maxRendererReadPositionUs == Long.MIN_VALUE ? 0 : -1)) == 0 || (maxRendererReadPositionUs > ((j11 > (-9223372036854775807L) ? 1 : (j11 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : z0VarJ.z(j11)) ? 1 : (maxRendererReadPositionUs == ((j11 > (-9223372036854775807L) ? 1 : (j11 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : z0VarJ.z(j11)) ? 0 : -1)) >= 0))) ? false : true;
            }
            z0Var = z0VarJ;
            z0VarJ = z0VarJ.j();
        }
        return true;
    }

    public boolean G(u1 timeline, int repeatMode) {
        this.f4371f = repeatMode;
        return E(timeline);
    }

    public boolean H(u1 timeline, boolean shuffleModeEnabled) {
        this.f4372g = shuffleModeEnabled;
        return E(timeline);
    }

    @Nullable
    public z0 b() {
        z0 z0Var = this.f4373h;
        if (z0Var == null) {
            return null;
        }
        if (z0Var == this.f4374i) {
            this.f4374i = z0Var.j();
        }
        this.f4373h.t();
        int i11 = this.f4376k - 1;
        this.f4376k = i11;
        if (i11 == 0) {
            this.f4375j = null;
            z0 z0Var2 = this.f4373h;
            this.f4377l = z0Var2.f6974b;
            this.f4378m = z0Var2.f6978f.f4076a.f74333d;
        }
        this.f4373h = this.f4373h.j();
        x();
        return this.f4373h;
    }

    public z0 c() {
        z0 z0Var = this.f4374i;
        com.google.android.exoplayer2.util.a.g((z0Var == null || z0Var.j() == null) ? false : true);
        this.f4374i = this.f4374i.j();
        x();
        return this.f4374i;
    }

    public void f() {
        if (this.f4376k == 0) {
            return;
        }
        z0 z0VarJ = (z0) com.google.android.exoplayer2.util.a.i(this.f4373h);
        this.f4377l = z0VarJ.f6974b;
        this.f4378m = z0VarJ.f6978f.f4076a.f74333d;
        while (z0VarJ != null) {
            z0VarJ.t();
            z0VarJ = z0VarJ.j();
        }
        this.f4373h = null;
        this.f4375j = null;
        this.f4374i = null;
        this.f4376k = 0;
        x();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.z0 g(com.google.android.exoplayer2.n1[] r12, r3.h r13, s3.b r14, com.google.android.exoplayer2.f1 r15, com.google.android.exoplayer2.a1 r16, r3.i r17) {
        /*
            r11 = this;
            r0 = r11
            r8 = r16
            com.google.android.exoplayer2.z0 r1 = r0.f4375j
            if (r1 != 0) goto L1e
            com.google.android.exoplayer2.source.k$a r1 = r8.f4076a
            boolean r1 = r1.b()
            if (r1 == 0) goto L1b
            long r1 = r8.f4078c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L1b
            goto L2c
        L1b:
            r1 = 0
            goto L2c
        L1e:
            long r1 = r1.l()
            com.google.android.exoplayer2.z0 r3 = r0.f4375j
            com.google.android.exoplayer2.a1 r3 = r3.f6978f
            long r3 = r3.f4080e
            long r1 = r1 + r3
            long r3 = r8.f4077b
            long r1 = r1 - r3
        L2c:
            r3 = r1
            com.google.android.exoplayer2.z0 r10 = new com.google.android.exoplayer2.z0
            r1 = r10
            r2 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r1.<init>(r2, r3, r5, r6, r7, r8, r9)
            com.google.android.exoplayer2.z0 r1 = r0.f4375j
            if (r1 == 0) goto L43
            r1.w(r10)
            goto L47
        L43:
            r0.f4373h = r10
            r0.f4374i = r10
        L47:
            r1 = 0
            r0.f4377l = r1
            r0.f4375j = r10
            int r1 = r0.f4376k
            int r1 = r1 + 1
            r0.f4376k = r1
            r11.x()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.c1.g(com.google.android.exoplayer2.n1[], r3.h, s3.b, com.google.android.exoplayer2.f1, com.google.android.exoplayer2.a1, r3.i):com.google.android.exoplayer2.z0");
    }

    @Nullable
    public z0 j() {
        return this.f4375j;
    }

    @Nullable
    public a1 o(long rendererPositionUs, g1 playbackInfo) {
        z0 z0Var = this.f4375j;
        return z0Var == null ? h(playbackInfo) : i(playbackInfo.f4650a, z0Var, rendererPositionUs);
    }

    @Nullable
    public z0 p() {
        return this.f4373h;
    }

    @Nullable
    public z0 q() {
        return this.f4374i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.a1 r(com.google.android.exoplayer2.u1 r19, com.google.android.exoplayer2.a1 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.google.android.exoplayer2.source.k$a r3 = r2.f4076a
            boolean r12 = r0.s(r3)
            boolean r13 = r0.u(r1, r3)
            boolean r14 = r0.t(r1, r3, r12)
            com.google.android.exoplayer2.source.k$a r4 = r2.f4076a
            java.lang.Object r4 = r4.f74330a
            com.google.android.exoplayer2.u1$b r5 = r0.f4366a
            r1.h(r4, r5)
            boolean r1 = r3.b()
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L35
            int r1 = r3.f74334e
            if (r1 != r4) goto L2e
            goto L35
        L2e:
            com.google.android.exoplayer2.u1$b r7 = r0.f4366a
            long r7 = r7.f(r1)
            goto L36
        L35:
            r7 = r5
        L36:
            boolean r1 = r3.b()
            if (r1 == 0) goto L48
            com.google.android.exoplayer2.u1$b r1 = r0.f4366a
            int r5 = r3.f74331b
            int r6 = r3.f74332c
            long r5 = r1.b(r5, r6)
        L46:
            r9 = r5
            goto L5c
        L48:
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 == 0) goto L55
            r5 = -9223372036854775808
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 != 0) goto L53
            goto L55
        L53:
            r9 = r7
            goto L5c
        L55:
            com.google.android.exoplayer2.u1$b r1 = r0.f4366a
            long r5 = r1.j()
            goto L46
        L5c:
            boolean r1 = r3.b()
            if (r1 == 0) goto L6c
            com.google.android.exoplayer2.u1$b r1 = r0.f4366a
            int r4 = r3.f74331b
            boolean r1 = r1.q(r4)
        L6a:
            r11 = r1
            goto L7c
        L6c:
            int r1 = r3.f74334e
            if (r1 == r4) goto L7a
            com.google.android.exoplayer2.u1$b r4 = r0.f4366a
            boolean r1 = r4.q(r1)
            if (r1 == 0) goto L7a
            r1 = 1
            goto L6a
        L7a:
            r1 = 0
            goto L6a
        L7c:
            com.google.android.exoplayer2.a1 r15 = new com.google.android.exoplayer2.a1
            long r4 = r2.f4077b
            long r1 = r2.f4078c
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.c1.r(com.google.android.exoplayer2.u1, com.google.android.exoplayer2.a1):com.google.android.exoplayer2.a1");
    }

    public boolean v(com.google.android.exoplayer2.source.j mediaPeriod) {
        z0 z0Var = this.f4375j;
        return z0Var != null && z0Var.f6973a == mediaPeriod;
    }

    public void y(long rendererPositionUs) {
        z0 z0Var = this.f4375j;
        if (z0Var != null) {
            z0Var.s(rendererPositionUs);
        }
    }

    public boolean z(z0 mediaPeriodHolder) {
        boolean z11 = false;
        com.google.android.exoplayer2.util.a.g(mediaPeriodHolder != null);
        if (mediaPeriodHolder.equals(this.f4375j)) {
            return false;
        }
        this.f4375j = mediaPeriodHolder;
        while (mediaPeriodHolder.j() != null) {
            mediaPeriodHolder = mediaPeriodHolder.j();
            if (mediaPeriodHolder == this.f4374i) {
                this.f4374i = this.f4373h;
                z11 = true;
            }
            mediaPeriodHolder.t();
            this.f4376k--;
        }
        this.f4375j.w(null);
        x();
        return z11;
    }
}
