package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.x0;

/* JADX INFO: compiled from: MaskingMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends c<Void> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k f5654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f5655k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final u1.c f5656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u1.b f5657m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f5658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private h f5659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5662r;

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    private static final class a extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Object f5663f = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private final Object f5664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private final Object f5665e;

        private a(u1 timeline, @Nullable Object replacedInternalWindowUid, @Nullable Object replacedInternalPeriodUid) {
            super(timeline);
            this.f5664d = replacedInternalWindowUid;
            this.f5665e = replacedInternalPeriodUid;
        }

        public static a u(x0 mediaItem) {
            return new a(new b(mediaItem), u1.c.f5983r, f5663f);
        }

        public static a v(u1 timeline, @Nullable Object firstWindowUid, @Nullable Object firstPeriodUid) {
            return new a(timeline, firstWindowUid, firstPeriodUid);
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public int b(Object uid) {
            Object obj;
            u1 u1Var = this.f5340c;
            if (f5663f.equals(uid) && (obj = this.f5665e) != null) {
                uid = obj;
            }
            return u1Var.b(uid);
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public u1.b g(int periodIndex, u1.b period, boolean setIds) {
            this.f5340c.g(periodIndex, period, setIds);
            if (s0.c(period.f5977b, this.f5665e) && setIds) {
                period.f5977b = f5663f;
            }
            return period;
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public Object m(int periodIndex) {
            Object objM = this.f5340c.m(periodIndex);
            return s0.c(objM, this.f5665e) ? f5663f : objM;
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public u1.c o(int windowIndex, u1.c window, long defaultPositionProjectionUs) {
            this.f5340c.o(windowIndex, window, defaultPositionProjectionUs);
            if (s0.c(window.f5987a, this.f5664d)) {
                window.f5987a = u1.c.f5983r;
            }
            return window;
        }

        public a t(u1 timeline) {
            return new a(timeline, this.f5664d, this.f5665e);
        }
    }

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    @VisibleForTesting
    public static final class b extends u1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x0 f5666c;

        public b(x0 mediaItem) {
            this.f5666c = mediaItem;
        }

        @Override // com.google.android.exoplayer2.u1
        public int b(Object uid) {
            return uid == a.f5663f ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.u1
        public u1.b g(int periodIndex, u1.b period, boolean setIds) {
            period.s(setIds ? 0 : null, setIds ? a.f5663f : null, 0, -9223372036854775807L, 0L, e3.a.f74899g, true);
            return period;
        }

        @Override // com.google.android.exoplayer2.u1
        public int i() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.u1
        public Object m(int periodIndex) {
            return a.f5663f;
        }

        @Override // com.google.android.exoplayer2.u1
        public u1.c o(int windowIndex, u1.c window, long defaultPositionProjectionUs) {
            window.g(u1.c.f5983r, this.f5666c, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            window.f5998l = true;
            return window;
        }

        @Override // com.google.android.exoplayer2.u1
        public int p() {
            return 1;
        }
    }

    public i(k mediaSource, boolean useLazyPreparation) {
        this.f5654j = mediaSource;
        this.f5655k = useLazyPreparation && mediaSource.o();
        this.f5656l = new u1.c();
        this.f5657m = new u1.b();
        u1 u1VarE = mediaSource.e();
        if (u1VarE == null) {
            this.f5658n = a.u(mediaSource.c());
        } else {
            this.f5658n = a.v(u1VarE, null, null);
            this.f5662r = true;
        }
    }

    private Object L(Object internalPeriodUid) {
        return (this.f5658n.f5665e == null || !this.f5658n.f5665e.equals(internalPeriodUid)) ? internalPeriodUid : a.f5663f;
    }

    private Object M(Object externalPeriodUid) {
        return (this.f5658n.f5665e == null || !externalPeriodUid.equals(a.f5663f)) ? externalPeriodUid : this.f5658n.f5665e;
    }

    private void Q(long preparePositionOverrideUs) {
        h hVar = this.f5659o;
        int iB = this.f5658n.b(hVar.f5346a.f74330a);
        if (iB == -1) {
            return;
        }
        long j11 = this.f5658n.f(iB, this.f5657m).f5979d;
        if (j11 != -9223372036854775807L && preparePositionOverrideUs >= j11) {
            preparePositionOverrideUs = Math.max(0L, j11 - 1);
        }
        hVar.w(preparePositionOverrideUs);
    }

    @Override // com.google.android.exoplayer2.source.k
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public h j(k.a id2, s3.b allocator, long startPositionUs) {
        h hVar = new h(id2, allocator, startPositionUs);
        hVar.y(this.f5654j);
        if (this.f5661q) {
            hVar.k(id2.c(M(id2.f74330a)));
        } else {
            this.f5659o = hVar;
            if (!this.f5660p) {
                this.f5660p = true;
                I(null, this.f5654j);
            }
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    @Nullable
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public k.a D(Void id2, k.a mediaPeriodId) {
        return mediaPeriodId.c(L(mediaPeriodId.f74330a));
    }

    public u1 O() {
        return this.f5658n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G(java.lang.Void r13, com.google.android.exoplayer2.source.k r14, com.google.android.exoplayer2.u1 r15) {
        /*
            r12 = this;
            boolean r13 = r12.f5661q
            if (r13 == 0) goto L19
            com.google.android.exoplayer2.source.i$a r13 = r12.f5658n
            com.google.android.exoplayer2.source.i$a r13 = r13.t(r15)
            r12.f5658n = r13
            com.google.android.exoplayer2.source.h r13 = r12.f5659o
            if (r13 == 0) goto Lae
            long r13 = r13.l()
            r12.Q(r13)
            goto Lae
        L19:
            boolean r13 = r15.q()
            if (r13 == 0) goto L36
            boolean r13 = r12.f5662r
            if (r13 == 0) goto L2a
            com.google.android.exoplayer2.source.i$a r13 = r12.f5658n
            com.google.android.exoplayer2.source.i$a r13 = r13.t(r15)
            goto L32
        L2a:
            java.lang.Object r13 = com.google.android.exoplayer2.u1.c.f5983r
            java.lang.Object r14 = com.google.android.exoplayer2.source.i.a.f5663f
            com.google.android.exoplayer2.source.i$a r13 = com.google.android.exoplayer2.source.i.a.v(r15, r13, r14)
        L32:
            r12.f5658n = r13
            goto Lae
        L36:
            com.google.android.exoplayer2.u1$c r13 = r12.f5656l
            r14 = 0
            r15.n(r14, r13)
            com.google.android.exoplayer2.u1$c r13 = r12.f5656l
            long r0 = r13.c()
            com.google.android.exoplayer2.u1$c r13 = r12.f5656l
            java.lang.Object r13 = r13.f5987a
            com.google.android.exoplayer2.source.h r2 = r12.f5659o
            if (r2 == 0) goto L74
            long r2 = r2.p()
            com.google.android.exoplayer2.source.i$a r4 = r12.f5658n
            com.google.android.exoplayer2.source.h r5 = r12.f5659o
            com.google.android.exoplayer2.source.k$a r5 = r5.f5346a
            java.lang.Object r5 = r5.f74330a
            com.google.android.exoplayer2.u1$b r6 = r12.f5657m
            r4.h(r5, r6)
            com.google.android.exoplayer2.u1$b r4 = r12.f5657m
            long r4 = r4.n()
            long r4 = r4 + r2
            com.google.android.exoplayer2.source.i$a r2 = r12.f5658n
            com.google.android.exoplayer2.u1$c r3 = r12.f5656l
            com.google.android.exoplayer2.u1$c r14 = r2.n(r14, r3)
            long r2 = r14.c()
            int r14 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r14 == 0) goto L74
            r10 = r4
            goto L75
        L74:
            r10 = r0
        L75:
            com.google.android.exoplayer2.u1$c r7 = r12.f5656l
            com.google.android.exoplayer2.u1$b r8 = r12.f5657m
            r9 = 0
            r6 = r15
            android.util.Pair r14 = r6.j(r7, r8, r9, r10)
            java.lang.Object r0 = r14.first
            java.lang.Object r14 = r14.second
            java.lang.Long r14 = (java.lang.Long) r14
            long r1 = r14.longValue()
            boolean r14 = r12.f5662r
            if (r14 == 0) goto L94
            com.google.android.exoplayer2.source.i$a r13 = r12.f5658n
            com.google.android.exoplayer2.source.i$a r13 = r13.t(r15)
            goto L98
        L94:
            com.google.android.exoplayer2.source.i$a r13 = com.google.android.exoplayer2.source.i.a.v(r15, r13, r0)
        L98:
            r12.f5658n = r13
            com.google.android.exoplayer2.source.h r13 = r12.f5659o
            if (r13 == 0) goto Lae
            r12.Q(r1)
            com.google.android.exoplayer2.source.k$a r13 = r13.f5346a
            java.lang.Object r14 = r13.f74330a
            java.lang.Object r14 = r12.M(r14)
            com.google.android.exoplayer2.source.k$a r13 = r13.c(r14)
            goto Laf
        Lae:
            r13 = 0
        Laf:
            r14 = 1
            r12.f5662r = r14
            r12.f5661q = r14
            com.google.android.exoplayer2.source.i$a r14 = r12.f5658n
            r12.y(r14)
            if (r13 == 0) goto Lc6
            com.google.android.exoplayer2.source.h r14 = r12.f5659o
            java.lang.Object r14 = com.google.android.exoplayer2.util.a.e(r14)
            com.google.android.exoplayer2.source.h r14 = (com.google.android.exoplayer2.source.h) r14
            r14.k(r13)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.i.G(java.lang.Void, com.google.android.exoplayer2.source.k, com.google.android.exoplayer2.u1):void");
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        return this.f5654j.c();
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(j mediaPeriod) {
        ((h) mediaPeriod).x();
        if (mediaPeriod == this.f5659o) {
            this.f5659o = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    public void x(@Nullable s3.r mediaTransferListener) {
        super.x(mediaTransferListener);
        if (this.f5655k) {
            return;
        }
        this.f5660p = true;
        I(null, this.f5654j);
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    public void z() {
        this.f5661q = false;
        this.f5660p = false;
        super.z();
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.k
    public void d() {
    }
}
