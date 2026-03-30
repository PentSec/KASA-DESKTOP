package t2;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.a;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.util.Collections;
import t2.i0;

/* JADX INFO: compiled from: LatmReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class s implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f89797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c0 f89799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k2.y f89800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f89801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Format f89802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f89804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f89805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f89806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f89807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f89808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f89809m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f89810n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f89811o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f89812p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f89813q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f89814r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f89815s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f89816t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private String f89817u;

    public s(@Nullable String language) {
        this.f89797a = language;
        com.google.android.exoplayer2.util.d0 d0Var = new com.google.android.exoplayer2.util.d0(1024);
        this.f89798b = d0Var;
        this.f89799c = new com.google.android.exoplayer2.util.c0(d0Var.d());
    }

    private static long b(com.google.android.exoplayer2.util.c0 data) {
        return data.h((data.h(2) + 1) * 8);
    }

    private void g(com.google.android.exoplayer2.util.c0 data) throws ParserException {
        if (!data.g()) {
            this.f89808l = true;
            l(data);
        } else if (!this.f89808l) {
            return;
        }
        if (this.f89809m != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (this.f89810n != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        k(data, j(data));
        if (this.f89812p) {
            data.r((int) this.f89813q);
        }
    }

    private int h(com.google.android.exoplayer2.util.c0 data) throws ParserException {
        int iB = data.b();
        a.b bVarE = com.google.android.exoplayer2.audio.a.e(data, true);
        this.f89817u = bVarE.f4149c;
        this.f89814r = bVarE.f4147a;
        this.f89816t = bVarE.f4148b;
        return iB - data.b();
    }

    private void i(com.google.android.exoplayer2.util.c0 data) {
        int iH = data.h(3);
        this.f89811o = iH;
        if (iH == 0) {
            data.r(8);
            return;
        }
        if (iH == 1) {
            data.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            data.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            data.r(1);
        }
    }

    private int j(com.google.android.exoplayer2.util.c0 data) throws ParserException {
        int iH;
        if (this.f89811o != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        int i11 = 0;
        do {
            iH = data.h(8);
            i11 += iH;
        } while (iH == 255);
        return i11;
    }

    private void k(com.google.android.exoplayer2.util.c0 data, int muxLengthBytes) {
        int iE = data.e();
        if ((iE & 7) == 0) {
            this.f89798b.P(iE >> 3);
        } else {
            data.i(this.f89798b.d(), 0, muxLengthBytes * 8);
            this.f89798b.P(0);
        }
        this.f89800d.b(this.f89798b, muxLengthBytes);
        this.f89800d.a(this.f89807k, 1, muxLengthBytes, 0, null);
        this.f89807k += this.f89815s;
    }

    private void l(com.google.android.exoplayer2.util.c0 data) throws ParserException {
        boolean zG;
        int iH = data.h(1);
        int iH2 = iH == 1 ? data.h(1) : 0;
        this.f89809m = iH2;
        if (iH2 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (iH == 1) {
            b(data);
        }
        if (!data.g()) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        this.f89810n = data.h(6);
        int iH3 = data.h(4);
        int iH4 = data.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (iH == 0) {
            int iE = data.e();
            int iH5 = h(data);
            data.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            data.i(bArr, 0, iH5);
            Format formatE = new Format.b().S(this.f89801e).e0(MediaMimeType.AUDIO_AAC).I(this.f89817u).H(this.f89816t).f0(this.f89814r).T(Collections.singletonList(bArr)).V(this.f89797a).E();
            if (!formatE.equals(this.f89802f)) {
                this.f89802f = formatE;
                this.f89815s = 1024000000 / ((long) formatE.P);
                this.f89800d.d(formatE);
            }
        } else {
            data.r(((int) b(data)) - h(data));
        }
        i(data);
        boolean zG2 = data.g();
        this.f89812p = zG2;
        this.f89813q = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f89813q = b(data);
            } else {
                do {
                    zG = data.g();
                    this.f89813q = (this.f89813q << 8) + ((long) data.h(8));
                } while (zG);
            }
        }
        if (data.g()) {
            data.r(8);
        }
    }

    private void m(int newSize) {
        this.f89798b.L(newSize);
        this.f89799c.n(this.f89798b.d());
    }

    @Override // t2.m
    public void a() {
        this.f89803g = 0;
        this.f89808l = false;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) throws ParserException {
        com.google.android.exoplayer2.util.a.i(this.f89800d);
        while (data.a() > 0) {
            int i11 = this.f89803g;
            if (i11 != 0) {
                if (i11 == 1) {
                    int iD = data.D();
                    if ((iD & BR.visible) == 224) {
                        this.f89806j = iD;
                        this.f89803g = 2;
                    } else if (iD != 86) {
                        this.f89803g = 0;
                    }
                } else if (i11 == 2) {
                    int iD2 = ((this.f89806j & (-225)) << 8) | data.D();
                    this.f89805i = iD2;
                    if (iD2 > this.f89798b.d().length) {
                        m(this.f89805i);
                    }
                    this.f89804h = 0;
                    this.f89803g = 3;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(data.a(), this.f89805i - this.f89804h);
                    data.j(this.f89799c.f6584a, this.f89804h, iMin);
                    int i12 = this.f89804h + iMin;
                    this.f89804h = i12;
                    if (i12 == this.f89805i) {
                        this.f89799c.p(0);
                        g(this.f89799c);
                        this.f89803g = 0;
                    }
                }
            } else if (data.D() == 86) {
                this.f89803g = 1;
            }
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89800d = extractorOutput.m(idGenerator.c(), 1);
        this.f89801e = idGenerator.b();
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89807k = pesTimeUs;
    }

    @Override // t2.m
    public void d() {
    }
}
