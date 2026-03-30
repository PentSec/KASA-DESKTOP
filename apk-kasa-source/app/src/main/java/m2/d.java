package m2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import k2.h;
import k2.i;
import k2.j;
import k2.m;
import k2.n;
import k2.o;
import k2.p;
import k2.q;
import k2.v;
import k2.w;
import k2.y;

/* JADX INFO: compiled from: FlacExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final m f82236o = new m() { // from class: m2.c
        @Override // k2.m
        public final h[] c() {
            return d.j();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f82237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f82238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f82239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n.a f82240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f82241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y f82242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private Metadata f82244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q f82245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f82246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f82247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f82248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f82249m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f82250n;

    public d() {
        this(0);
    }

    private long e(d0 data, boolean foundEndOfInput) {
        boolean zD;
        com.google.android.exoplayer2.util.a.e(this.f82245i);
        int iE = data.e();
        while (iE <= data.f() - 16) {
            data.P(iE);
            if (n.d(data, this.f82245i, this.f82247k, this.f82240d)) {
                data.P(iE);
                return this.f82240d.f80526a;
            }
            iE++;
        }
        if (!foundEndOfInput) {
            data.P(iE);
            return -1L;
        }
        while (iE <= data.f() - this.f82246j) {
            data.P(iE);
            try {
                zD = n.d(data, this.f82245i, this.f82247k, this.f82240d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (data.e() <= data.f() ? zD : false) {
                data.P(iE);
                return this.f82240d.f80526a;
            }
            iE++;
        }
        data.P(data.f());
        return -1L;
    }

    private void g(i input) throws IOException {
        this.f82247k = o.b(input);
        ((j) s0.j(this.f82241e)).g(h(input.getPosition(), input.getLength()));
        this.f82243g = 5;
    }

    private w h(long firstFramePosition, long streamLength) {
        com.google.android.exoplayer2.util.a.e(this.f82245i);
        q qVar = this.f82245i;
        if (qVar.f80540k != null) {
            return new p(qVar, firstFramePosition);
        }
        if (streamLength == -1 || qVar.f80539j <= 0) {
            return new w.b(qVar.g());
        }
        b bVar = new b(qVar, this.f82247k, firstFramePosition, streamLength);
        this.f82248l = bVar;
        return bVar.b();
    }

    private void i(i input) throws IOException {
        byte[] bArr = this.f82237a;
        input.g(bArr, 0, bArr.length);
        input.i();
        this.f82243g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h[] j() {
        return new h[]{new d()};
    }

    private void k() {
        ((y) s0.j(this.f82242f)).a((this.f82250n * 1000000) / ((long) ((q) s0.j(this.f82245i)).f80534e), 1, this.f82249m, 0, null);
    }

    private int l(i input, v seekPosition) throws IOException {
        boolean z11;
        com.google.android.exoplayer2.util.a.e(this.f82242f);
        com.google.android.exoplayer2.util.a.e(this.f82245i);
        b bVar = this.f82248l;
        if (bVar != null && bVar.d()) {
            return this.f82248l.c(input, seekPosition);
        }
        if (this.f82250n == -1) {
            this.f82250n = n.i(input, this.f82245i);
            return 0;
        }
        int iF = this.f82238b.f();
        if (iF < 32768) {
            int i11 = input.read(this.f82238b.d(), iF, 32768 - iF);
            z11 = i11 == -1;
            if (!z11) {
                this.f82238b.O(iF + i11);
            } else if (this.f82238b.a() == 0) {
                k();
                return -1;
            }
        } else {
            z11 = false;
        }
        int iE = this.f82238b.e();
        int i12 = this.f82249m;
        int i13 = this.f82246j;
        if (i12 < i13) {
            d0 d0Var = this.f82238b;
            d0Var.Q(Math.min(i13 - i12, d0Var.a()));
        }
        long jE = e(this.f82238b, z11);
        int iE2 = this.f82238b.e() - iE;
        this.f82238b.P(iE);
        this.f82242f.b(this.f82238b, iE2);
        this.f82249m += iE2;
        if (jE != -1) {
            k();
            this.f82249m = 0;
            this.f82250n = jE;
        }
        if (this.f82238b.a() < 16) {
            int iA = this.f82238b.a();
            System.arraycopy(this.f82238b.d(), this.f82238b.e(), this.f82238b.d(), 0, iA);
            this.f82238b.P(0);
            this.f82238b.O(iA);
        }
        return 0;
    }

    private void m(i input) throws IOException {
        this.f82244h = o.d(input, !this.f82239c);
        this.f82243g = 1;
    }

    private void n(i input) throws IOException {
        o.a aVar = new o.a(this.f82245i);
        boolean zE = false;
        while (!zE) {
            zE = o.e(input, aVar);
            this.f82245i = (q) s0.j(aVar.f80527a);
        }
        com.google.android.exoplayer2.util.a.e(this.f82245i);
        this.f82246j = Math.max(this.f82245i.f80532c, 6);
        ((y) s0.j(this.f82242f)).d(this.f82245i.h(this.f82237a, this.f82244h));
        this.f82243g = 4;
    }

    private void o(i input) throws IOException {
        o.j(input);
        this.f82243g = 3;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        if (position == 0) {
            this.f82243g = 0;
        } else {
            b bVar = this.f82248l;
            if (bVar != null) {
                bVar.h(timeUs);
            }
        }
        this.f82250n = timeUs != 0 ? -1L : 0L;
        this.f82249m = 0;
        this.f82238b.L(0);
    }

    @Override // k2.h
    public void b(j output) {
        this.f82241e = output;
        this.f82242f = output.m(0, 1);
        output.l();
    }

    @Override // k2.h
    public boolean c(i input) throws IOException {
        o.c(input, false);
        return o.a(input);
    }

    @Override // k2.h
    public int f(i input, v seekPosition) throws IOException {
        int i11 = this.f82243g;
        if (i11 == 0) {
            m(input);
            return 0;
        }
        if (i11 == 1) {
            i(input);
            return 0;
        }
        if (i11 == 2) {
            o(input);
            return 0;
        }
        if (i11 == 3) {
            n(input);
            return 0;
        }
        if (i11 == 4) {
            g(input);
            return 0;
        }
        if (i11 == 5) {
            return l(input, seekPosition);
        }
        throw new IllegalStateException();
    }

    public d(int flags) {
        this.f82237a = new byte[42];
        this.f82238b = new d0(new byte[32768], 0);
        this.f82239c = (flags & 1) != 0;
        this.f82240d = new n.a();
        this.f82243g = 0;
    }

    @Override // k2.h
    public void release() {
    }
}
