package t2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.k0;
import t2.i0;

/* JADX INFO: compiled from: MpegAudioReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0.a f89819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f89820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k2.y f89821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f89822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f89825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f89826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f89827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f89828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f89829l;

    public t() {
        this(null);
    }

    private void b(com.google.android.exoplayer2.util.d0 source) {
        byte[] bArrD = source.d();
        int iF = source.f();
        for (int iE = source.e(); iE < iF; iE++) {
            byte b11 = bArrD[iE];
            boolean z11 = (b11 & 255) == 255;
            boolean z12 = this.f89826i && (b11 & 224) == 224;
            this.f89826i = z11;
            if (z12) {
                source.P(iE + 1);
                this.f89826i = false;
                this.f89818a.d()[1] = bArrD[iE];
                this.f89824g = 2;
                this.f89823f = 1;
                return;
            }
        }
        source.P(iF);
    }

    private void g(com.google.android.exoplayer2.util.d0 source) {
        int iMin = Math.min(source.a(), this.f89828k - this.f89824g);
        this.f89821d.b(source, iMin);
        int i11 = this.f89824g + iMin;
        this.f89824g = i11;
        int i12 = this.f89828k;
        if (i11 < i12) {
            return;
        }
        this.f89821d.a(this.f89829l, 1, i12, 0, null);
        this.f89829l += this.f89827j;
        this.f89824g = 0;
        this.f89823f = 0;
    }

    private void h(com.google.android.exoplayer2.util.d0 source) {
        int iMin = Math.min(source.a(), 4 - this.f89824g);
        source.j(this.f89818a.d(), this.f89824g, iMin);
        int i11 = this.f89824g + iMin;
        this.f89824g = i11;
        if (i11 < 4) {
            return;
        }
        this.f89818a.P(0);
        if (!this.f89819b.a(this.f89818a.n())) {
            this.f89824g = 0;
            this.f89823f = 1;
            return;
        }
        k0.a aVar = this.f89819b;
        this.f89828k = aVar.f4215c;
        if (!this.f89825h) {
            this.f89827j = (((long) aVar.f4219g) * 1000000) / ((long) aVar.f4216d);
            this.f89821d.d(new Format.b().S(this.f89822e).e0(this.f89819b.f4214b).W(4096).H(this.f89819b.f4217e).f0(this.f89819b.f4216d).V(this.f89820c).E());
            this.f89825h = true;
        }
        this.f89818a.P(0);
        this.f89821d.b(this.f89818a, 4);
        this.f89823f = 2;
    }

    @Override // t2.m
    public void a() {
        this.f89823f = 0;
        this.f89824g = 0;
        this.f89826i = false;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        com.google.android.exoplayer2.util.a.i(this.f89821d);
        while (data.a() > 0) {
            int i11 = this.f89823f;
            if (i11 == 0) {
                b(data);
            } else if (i11 == 1) {
                h(data);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException();
                }
                g(data);
            }
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89822e = idGenerator.b();
        this.f89821d = extractorOutput.m(idGenerator.c(), 1);
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89829l = pesTimeUs;
    }

    public t(@Nullable String language) {
        this.f89823f = 0;
        com.google.android.exoplayer2.util.d0 d0Var = new com.google.android.exoplayer2.util.d0(4);
        this.f89818a = d0Var;
        d0Var.d()[0] = -1;
        this.f89819b = new k0.a();
        this.f89820c = language;
    }

    @Override // t2.m
    public void d() {
    }
}
