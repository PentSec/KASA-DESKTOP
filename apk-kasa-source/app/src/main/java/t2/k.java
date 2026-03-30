package t2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import t2.i0;

/* JADX INFO: compiled from: DtsReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f89649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f89650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k2.y f89651d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f89655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Format f89656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f89657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f89658k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89648a = new com.google.android.exoplayer2.util.d0(new byte[18]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f89652e = 0;

    public k(@Nullable String language) {
        this.f89649b = language;
    }

    private boolean b(com.google.android.exoplayer2.util.d0 source, byte[] target, int targetLength) {
        int iMin = Math.min(source.a(), targetLength - this.f89653f);
        source.j(target, this.f89653f, iMin);
        int i11 = this.f89653f + iMin;
        this.f89653f = i11;
        return i11 == targetLength;
    }

    private void g() {
        byte[] bArrD = this.f89648a.d();
        if (this.f89656i == null) {
            Format formatG = com.google.android.exoplayer2.audio.h0.g(bArrD, this.f89650c, this.f89649b, null);
            this.f89656i = formatG;
            this.f89651d.d(formatG);
        }
        this.f89657j = com.google.android.exoplayer2.audio.h0.a(bArrD);
        this.f89655h = (int) ((((long) com.google.android.exoplayer2.audio.h0.f(bArrD)) * 1000000) / ((long) this.f89656i.P));
    }

    private boolean h(com.google.android.exoplayer2.util.d0 pesBuffer) {
        while (pesBuffer.a() > 0) {
            int i11 = this.f89654g << 8;
            this.f89654g = i11;
            int iD = i11 | pesBuffer.D();
            this.f89654g = iD;
            if (com.google.android.exoplayer2.audio.h0.d(iD)) {
                byte[] bArrD = this.f89648a.d();
                int i12 = this.f89654g;
                bArrD[0] = (byte) ((i12 >> 24) & 255);
                bArrD[1] = (byte) ((i12 >> 16) & 255);
                bArrD[2] = (byte) ((i12 >> 8) & 255);
                bArrD[3] = (byte) (i12 & 255);
                this.f89653f = 4;
                this.f89654g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // t2.m
    public void a() {
        this.f89652e = 0;
        this.f89653f = 0;
        this.f89654g = 0;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        com.google.android.exoplayer2.util.a.i(this.f89651d);
        while (data.a() > 0) {
            int i11 = this.f89652e;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(data.a(), this.f89657j - this.f89653f);
                    this.f89651d.b(data, iMin);
                    int i12 = this.f89653f + iMin;
                    this.f89653f = i12;
                    int i13 = this.f89657j;
                    if (i12 == i13) {
                        this.f89651d.a(this.f89658k, 1, i13, 0, null);
                        this.f89658k += this.f89655h;
                        this.f89652e = 0;
                    }
                } else if (b(data, this.f89648a.d(), 18)) {
                    g();
                    this.f89648a.P(0);
                    this.f89651d.b(this.f89648a, 18);
                    this.f89652e = 2;
                }
            } else if (h(data)) {
                this.f89652e = 1;
            }
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89650c = idGenerator.b();
        this.f89651d = extractorOutput.m(idGenerator.c(), 1);
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89658k = pesTimeUs;
    }

    @Override // t2.m
    public void d() {
    }
}
