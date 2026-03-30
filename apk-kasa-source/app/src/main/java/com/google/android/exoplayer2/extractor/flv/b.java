package com.google.android.exoplayer2.extractor.flv;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.extractor.flv.b;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import k2.h;
import k2.i;
import k2.j;
import k2.m;
import k2.v;
import k2.w;

/* JADX INFO: compiled from: FlvExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final m f4584q = new m() { // from class: n2.a
        @Override // k2.m
        public final h[] c() {
            return b.h();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f4590f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f4598n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f4599o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f4600p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f4585a = new d0(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f4586b = new d0(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f4587c = new d0(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f4588d = new d0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f4589e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4591g = 1;

    private void e() {
        if (this.f4598n) {
            return;
        }
        this.f4590f.g(new w.b(-9223372036854775807L));
        this.f4598n = true;
    }

    private long g() {
        if (this.f4592h) {
            return this.f4593i + this.f4597m;
        }
        if (this.f4589e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f4597m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h[] h() {
        return new h[]{new b()};
    }

    private d0 i(i input) throws IOException {
        if (this.f4596l > this.f4588d.b()) {
            d0 d0Var = this.f4588d;
            d0Var.N(new byte[Math.max(d0Var.b() * 2, this.f4596l)], 0);
        } else {
            this.f4588d.P(0);
        }
        this.f4588d.O(this.f4596l);
        input.readFully(this.f4588d.d(), 0, this.f4596l);
        return this.f4588d;
    }

    private boolean j(i input) throws IOException {
        if (!input.c(this.f4586b.d(), 0, 9, true)) {
            return false;
        }
        this.f4586b.P(0);
        this.f4586b.Q(4);
        int iD = this.f4586b.D();
        boolean z11 = (iD & 4) != 0;
        boolean z12 = (iD & 1) != 0;
        if (z11 && this.f4599o == null) {
            this.f4599o = new a(this.f4590f.m(8, 1));
        }
        if (z12 && this.f4600p == null) {
            this.f4600p = new d(this.f4590f.m(9, 2));
        }
        this.f4590f.l();
        this.f4594j = (this.f4586b.n() - 9) + 4;
        this.f4591g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean k(k2.i r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.g()
            int r2 = r9.f4595k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.extractor.flv.a r3 = r9.f4599o
            if (r3 == 0) goto L23
            r9.e()
            com.google.android.exoplayer2.extractor.flv.a r2 = r9.f4599o
            com.google.android.exoplayer2.util.d0 r10 = r9.i(r10)
            boolean r10 = r2.a(r10, r0)
        L21:
            r0 = r6
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            com.google.android.exoplayer2.extractor.flv.d r3 = r9.f4600p
            if (r3 == 0) goto L39
            r9.e()
            com.google.android.exoplayer2.extractor.flv.d r2 = r9.f4600p
            com.google.android.exoplayer2.util.d0 r10 = r9.i(r10)
            boolean r10 = r2.a(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.f4598n
            if (r2 != 0) goto L6e
            com.google.android.exoplayer2.extractor.flv.c r2 = r9.f4589e
            com.google.android.exoplayer2.util.d0 r10 = r9.i(r10)
            boolean r10 = r2.a(r10, r0)
            com.google.android.exoplayer2.extractor.flv.c r0 = r9.f4589e
            long r0 = r0.d()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            k2.j r2 = r9.f4590f
            k2.u r3 = new k2.u
            com.google.android.exoplayer2.extractor.flv.c r7 = r9.f4589e
            long[] r7 = r7.e()
            com.google.android.exoplayer2.extractor.flv.c r8 = r9.f4589e
            long[] r8 = r8.f()
            r3.<init>(r7, r8, r0)
            r2.g(r3)
            r9.f4598n = r6
            goto L21
        L6e:
            int r0 = r9.f4596l
            r10.l(r0)
            r10 = 0
            r0 = r10
        L75:
            boolean r1 = r9.f4592h
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.f4592h = r6
            com.google.android.exoplayer2.extractor.flv.c r10 = r9.f4589e
            long r1 = r10.d()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.f4597m
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.f4593i = r1
        L8f:
            r10 = 4
            r9.f4594j = r10
            r10 = 2
            r9.f4591g = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.flv.b.k(k2.i):boolean");
    }

    private boolean l(i input) throws IOException {
        if (!input.c(this.f4587c.d(), 0, 11, true)) {
            return false;
        }
        this.f4587c.P(0);
        this.f4595k = this.f4587c.D();
        this.f4596l = this.f4587c.G();
        this.f4597m = this.f4587c.G();
        this.f4597m = (((long) (this.f4587c.D() << 24)) | this.f4597m) * 1000;
        this.f4587c.Q(3);
        this.f4591g = 4;
        return true;
    }

    private void m(i input) throws IOException {
        input.l(this.f4594j);
        this.f4594j = 0;
        this.f4591g = 3;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        if (position == 0) {
            this.f4591g = 1;
            this.f4592h = false;
        } else {
            this.f4591g = 3;
        }
        this.f4594j = 0;
    }

    @Override // k2.h
    public void b(j output) {
        this.f4590f = output;
    }

    @Override // k2.h
    public boolean c(i input) throws IOException {
        input.g(this.f4585a.d(), 0, 3);
        this.f4585a.P(0);
        if (this.f4585a.G() != 4607062) {
            return false;
        }
        input.g(this.f4585a.d(), 0, 2);
        this.f4585a.P(0);
        if ((this.f4585a.J() & ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        input.g(this.f4585a.d(), 0, 4);
        this.f4585a.P(0);
        int iN = this.f4585a.n();
        input.i();
        input.k(iN);
        input.g(this.f4585a.d(), 0, 4);
        this.f4585a.P(0);
        return this.f4585a.n() == 0;
    }

    @Override // k2.h
    public int f(i input, v seekPosition) throws IOException {
        com.google.android.exoplayer2.util.a.i(this.f4590f);
        while (true) {
            int i11 = this.f4591g;
            if (i11 != 1) {
                if (i11 == 2) {
                    m(input);
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException();
                    }
                    if (k(input)) {
                        return 0;
                    }
                } else if (!l(input)) {
                    return -1;
                }
            } else if (!j(input)) {
                return -1;
            }
        }
    }

    @Override // k2.h
    public void release() {
    }
}
