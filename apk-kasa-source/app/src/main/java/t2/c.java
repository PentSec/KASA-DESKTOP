package t2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.b;
import com.google.android.exoplayer2.util.s0;
import t2.i0;

/* JADX INFO: compiled from: Ac3Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c0 f89522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f89524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f89525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k2.y f89526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f89529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f89530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Format f89531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f89532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f89533l;

    public c() {
        this(null);
    }

    private boolean b(com.google.android.exoplayer2.util.d0 source, byte[] target, int targetLength) {
        int iMin = Math.min(source.a(), targetLength - this.f89528g);
        source.j(target, this.f89528g, iMin);
        int i11 = this.f89528g + iMin;
        this.f89528g = i11;
        return i11 == targetLength;
    }

    private void g() {
        this.f89522a.p(0);
        b.C0073b c0073bE = com.google.android.exoplayer2.audio.b.e(this.f89522a);
        Format format = this.f89531j;
        if (format == null || c0073bE.f4159d != format.M || c0073bE.f4158c != format.P || !s0.c(c0073bE.f4156a, format.f4038q)) {
            Format formatE = new Format.b().S(this.f89525d).e0(c0073bE.f4156a).H(c0073bE.f4159d).f0(c0073bE.f4158c).V(this.f89524c).E();
            this.f89531j = formatE;
            this.f89526e.d(formatE);
        }
        this.f89532k = c0073bE.f4160e;
        this.f89530i = (((long) c0073bE.f4161f) * 1000000) / ((long) this.f89531j.P);
    }

    private boolean h(com.google.android.exoplayer2.util.d0 pesBuffer) {
        while (true) {
            if (pesBuffer.a() <= 0) {
                return false;
            }
            if (this.f89529h) {
                int iD = pesBuffer.D();
                if (iD == 119) {
                    this.f89529h = false;
                    return true;
                }
                this.f89529h = iD == 11;
            } else {
                this.f89529h = pesBuffer.D() == 11;
            }
        }
    }

    @Override // t2.m
    public void a() {
        this.f89527f = 0;
        this.f89528g = 0;
        this.f89529h = false;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        com.google.android.exoplayer2.util.a.i(this.f89526e);
        while (data.a() > 0) {
            int i11 = this.f89527f;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        int iMin = Math.min(data.a(), this.f89532k - this.f89528g);
                        this.f89526e.b(data, iMin);
                        int i12 = this.f89528g + iMin;
                        this.f89528g = i12;
                        int i13 = this.f89532k;
                        if (i12 == i13) {
                            this.f89526e.a(this.f89533l, 1, i13, 0, null);
                            this.f89533l += this.f89530i;
                            this.f89527f = 0;
                        }
                    }
                } else if (b(data, this.f89523b.d(), 128)) {
                    g();
                    this.f89523b.P(0);
                    this.f89526e.b(this.f89523b, 128);
                    this.f89527f = 2;
                }
            } else if (h(data)) {
                this.f89527f = 1;
                this.f89523b.d()[0] = 11;
                this.f89523b.d()[1] = 119;
                this.f89528g = 2;
            }
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89525d = idGenerator.b();
        this.f89526e = extractorOutput.m(idGenerator.c(), 1);
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89533l = pesTimeUs;
    }

    public c(@Nullable String language) {
        com.google.android.exoplayer2.util.c0 c0Var = new com.google.android.exoplayer2.util.c0(new byte[128]);
        this.f89522a = c0Var;
        this.f89523b = new com.google.android.exoplayer2.util.d0(c0Var.f6584a);
        this.f89527f = 0;
        this.f89524c = language;
    }

    @Override // t2.m
    public void d() {
    }
}
