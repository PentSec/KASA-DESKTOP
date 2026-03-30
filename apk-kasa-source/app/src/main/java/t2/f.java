package t2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.c;
import t2.i0;

/* JADX INFO: compiled from: Ac4Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c0 f89550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f89552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f89553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k2.y f89554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f89557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f89558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f89559j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Format f89560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f89561l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f89562m;

    public f() {
        this(null);
    }

    private boolean b(com.google.android.exoplayer2.util.d0 source, byte[] target, int targetLength) {
        int iMin = Math.min(source.a(), targetLength - this.f89556g);
        source.j(target, this.f89556g, iMin);
        int i11 = this.f89556g + iMin;
        this.f89556g = i11;
        return i11 == targetLength;
    }

    private void g() {
        this.f89550a.p(0);
        c.b bVarD = com.google.android.exoplayer2.audio.c.d(this.f89550a);
        Format format = this.f89560k;
        if (format == null || bVarD.f4165c != format.M || bVarD.f4164b != format.P || !"audio/ac4".equals(format.f4038q)) {
            Format formatE = new Format.b().S(this.f89553d).e0("audio/ac4").H(bVarD.f4165c).f0(bVarD.f4164b).V(this.f89552c).E();
            this.f89560k = formatE;
            this.f89554e.d(formatE);
        }
        this.f89561l = bVarD.f4166d;
        this.f89559j = (((long) bVarD.f4167e) * 1000000) / ((long) this.f89560k.P);
    }

    private boolean h(com.google.android.exoplayer2.util.d0 pesBuffer) {
        int iD;
        while (true) {
            if (pesBuffer.a() <= 0) {
                return false;
            }
            if (this.f89557h) {
                iD = pesBuffer.D();
                this.f89557h = iD == 172;
                if (iD == 64 || iD == 65) {
                    break;
                }
            } else {
                this.f89557h = pesBuffer.D() == 172;
            }
        }
        this.f89558i = iD == 65;
        return true;
    }

    @Override // t2.m
    public void a() {
        this.f89555f = 0;
        this.f89556g = 0;
        this.f89557h = false;
        this.f89558i = false;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        com.google.android.exoplayer2.util.a.i(this.f89554e);
        while (data.a() > 0) {
            int i11 = this.f89555f;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        int iMin = Math.min(data.a(), this.f89561l - this.f89556g);
                        this.f89554e.b(data, iMin);
                        int i12 = this.f89556g + iMin;
                        this.f89556g = i12;
                        int i13 = this.f89561l;
                        if (i12 == i13) {
                            this.f89554e.a(this.f89562m, 1, i13, 0, null);
                            this.f89562m += this.f89559j;
                            this.f89555f = 0;
                        }
                    }
                } else if (b(data, this.f89551b.d(), 16)) {
                    g();
                    this.f89551b.P(0);
                    this.f89554e.b(this.f89551b, 16);
                    this.f89555f = 2;
                }
            } else if (h(data)) {
                this.f89555f = 1;
                this.f89551b.d()[0] = -84;
                this.f89551b.d()[1] = (byte) (this.f89558i ? 65 : 64);
                this.f89556g = 2;
            }
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89553d = idGenerator.b();
        this.f89554e = extractorOutput.m(idGenerator.c(), 1);
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89562m = pesTimeUs;
    }

    public f(@Nullable String language) {
        com.google.android.exoplayer2.util.c0 c0Var = new com.google.android.exoplayer2.util.c0(new byte[16]);
        this.f89550a = c0Var;
        this.f89551b = new com.google.android.exoplayer2.util.d0(c0Var.f6584a);
        this.f89555f = 0;
        this.f89556g = 0;
        this.f89557h = false;
        this.f89558i = false;
        this.f89552c = language;
    }

    @Override // t2.m
    public void d() {
    }
}
