package t2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.util.Arrays;
import java.util.Collections;
import t2.i0;

/* JADX INFO: compiled from: AdtsReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements m {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f89612v = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f89613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c0 f89614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f89616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f89617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k2.y f89618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k2.y f89619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f89620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f89621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f89622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f89623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f89624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f89625m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f89626n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f89627o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f89628p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f89629q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f89630r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f89631s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private k2.y f89632t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f89633u;

    public i(boolean exposeId3) {
        this(exposeId3, null);
    }

    private void b() {
        com.google.android.exoplayer2.util.a.e(this.f89618f);
        s0.j(this.f89632t);
        s0.j(this.f89619g);
    }

    private void g(com.google.android.exoplayer2.util.d0 buffer) {
        if (buffer.a() == 0) {
            return;
        }
        this.f89614b.f6584a[0] = buffer.d()[buffer.e()];
        this.f89614b.p(2);
        int iH = this.f89614b.h(4);
        int i11 = this.f89626n;
        if (i11 != -1 && iH != i11) {
            q();
            return;
        }
        if (!this.f89624l) {
            this.f89624l = true;
            this.f89625m = this.f89627o;
            this.f89626n = iH;
        }
        t();
    }

    private boolean h(com.google.android.exoplayer2.util.d0 pesBuffer, int syncPositionCandidate) {
        pesBuffer.P(syncPositionCandidate + 1);
        if (!w(pesBuffer, this.f89614b.f6584a, 1)) {
            return false;
        }
        this.f89614b.p(4);
        int iH = this.f89614b.h(1);
        int i11 = this.f89625m;
        if (i11 != -1 && iH != i11) {
            return false;
        }
        if (this.f89626n != -1) {
            if (!w(pesBuffer, this.f89614b.f6584a, 1)) {
                return true;
            }
            this.f89614b.p(2);
            if (this.f89614b.h(4) != this.f89626n) {
                return false;
            }
            pesBuffer.P(syncPositionCandidate + 2);
        }
        if (!w(pesBuffer, this.f89614b.f6584a, 4)) {
            return true;
        }
        this.f89614b.p(14);
        int iH2 = this.f89614b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrD = pesBuffer.d();
        int iF = pesBuffer.f();
        int i12 = syncPositionCandidate + iH2;
        if (i12 >= iF) {
            return true;
        }
        byte b11 = bArrD[i12];
        if (b11 == -1) {
            int i13 = i12 + 1;
            if (i13 == iF) {
                return true;
            }
            return l((byte) -1, bArrD[i13]) && ((bArrD[i13] & 8) >> 3) == iH;
        }
        if (b11 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iF) {
            return true;
        }
        if (bArrD[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iF || bArrD[i15] == 51;
    }

    private boolean i(com.google.android.exoplayer2.util.d0 source, byte[] target, int targetLength) {
        int iMin = Math.min(source.a(), targetLength - this.f89621i);
        source.j(target, this.f89621i, iMin);
        int i11 = this.f89621i + iMin;
        this.f89621i = i11;
        return i11 == targetLength;
    }

    private void j(com.google.android.exoplayer2.util.d0 pesBuffer) {
        byte[] bArrD = pesBuffer.d();
        int iE = pesBuffer.e();
        int iF = pesBuffer.f();
        while (iE < iF) {
            int i11 = iE + 1;
            int i12 = bArrD[iE] & 255;
            if (this.f89622j == 512 && l((byte) -1, (byte) i12) && (this.f89624l || h(pesBuffer, i11 - 2))) {
                this.f89627o = (i12 & 8) >> 3;
                this.f89623k = (i12 & 1) == 0;
                if (this.f89624l) {
                    t();
                } else {
                    r();
                }
                pesBuffer.P(i11);
                return;
            }
            int i13 = this.f89622j;
            int i14 = i12 | i13;
            if (i14 == 329) {
                this.f89622j = 768;
            } else if (i14 == 511) {
                this.f89622j = 512;
            } else if (i14 == 836) {
                this.f89622j = 1024;
            } else if (i14 == 1075) {
                u();
                pesBuffer.P(i11);
                return;
            } else if (i13 != 256) {
                this.f89622j = 256;
                i11--;
            }
            iE = i11;
        }
        pesBuffer.P(iE);
    }

    private boolean l(byte firstByte, byte secondByte) {
        return m(((firstByte & 255) << 8) | (secondByte & 255));
    }

    public static boolean m(int candidateSyncWord) {
        return (candidateSyncWord & 65526) == 65520;
    }

    private void n() throws ParserException {
        this.f89614b.p(0);
        if (this.f89628p) {
            this.f89614b.r(10);
        } else {
            int iH = this.f89614b.h(2) + 1;
            if (iH != 2) {
                StringBuilder sb2 = new StringBuilder(61);
                sb2.append("Detected audio object type: ");
                sb2.append(iH);
                sb2.append(", but assuming AAC LC.");
                com.google.android.exoplayer2.util.s.h("AdtsReader", sb2.toString());
                iH = 2;
            }
            this.f89614b.r(5);
            byte[] bArrA = com.google.android.exoplayer2.audio.a.a(iH, this.f89626n, this.f89614b.h(3));
            a.b bVarF = com.google.android.exoplayer2.audio.a.f(bArrA);
            Format formatE = new Format.b().S(this.f89617e).e0(MediaMimeType.AUDIO_AAC).I(bVarF.f4149c).H(bVarF.f4148b).f0(bVarF.f4147a).T(Collections.singletonList(bArrA)).V(this.f89616d).E();
            this.f89629q = 1024000000 / ((long) formatE.P);
            this.f89618f.d(formatE);
            this.f89628p = true;
        }
        this.f89614b.r(4);
        int iH2 = (this.f89614b.h(13) - 2) - 5;
        if (this.f89623k) {
            iH2 -= 2;
        }
        v(this.f89618f, this.f89629q, 0, iH2);
    }

    private void o() {
        this.f89619g.b(this.f89615c, 10);
        this.f89615c.P(6);
        v(this.f89619g, 0L, 10, this.f89615c.C() + 10);
    }

    private void p(com.google.android.exoplayer2.util.d0 data) {
        int iMin = Math.min(data.a(), this.f89630r - this.f89621i);
        this.f89632t.b(data, iMin);
        int i11 = this.f89621i + iMin;
        this.f89621i = i11;
        int i12 = this.f89630r;
        if (i11 == i12) {
            this.f89632t.a(this.f89631s, 1, i12, 0, null);
            this.f89631s += this.f89633u;
            s();
        }
    }

    private void q() {
        this.f89624l = false;
        s();
    }

    private void r() {
        this.f89620h = 1;
        this.f89621i = 0;
    }

    private void s() {
        this.f89620h = 0;
        this.f89621i = 0;
        this.f89622j = 256;
    }

    private void t() {
        this.f89620h = 3;
        this.f89621i = 0;
    }

    private void u() {
        this.f89620h = 2;
        this.f89621i = f89612v.length;
        this.f89630r = 0;
        this.f89615c.P(0);
    }

    private void v(k2.y outputToUse, long currentSampleDuration, int priorReadBytes, int sampleSize) {
        this.f89620h = 4;
        this.f89621i = priorReadBytes;
        this.f89632t = outputToUse;
        this.f89633u = currentSampleDuration;
        this.f89630r = sampleSize;
    }

    private boolean w(com.google.android.exoplayer2.util.d0 source, byte[] target, int targetLength) {
        if (source.a() < targetLength) {
            return false;
        }
        source.j(target, 0, targetLength);
        return true;
    }

    @Override // t2.m
    public void a() {
        q();
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) throws ParserException {
        b();
        while (data.a() > 0) {
            int i11 = this.f89620h;
            if (i11 == 0) {
                j(data);
            } else if (i11 == 1) {
                g(data);
            } else if (i11 != 2) {
                if (i11 == 3) {
                    if (i(data, this.f89614b.f6584a, this.f89623k ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i11 != 4) {
                        throw new IllegalStateException();
                    }
                    p(data);
                }
            } else if (i(data, this.f89615c.d(), 10)) {
                o();
            }
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89617e = idGenerator.b();
        k2.y yVarM = extractorOutput.m(idGenerator.c(), 1);
        this.f89618f = yVarM;
        this.f89632t = yVarM;
        if (!this.f89613a) {
            this.f89619g = new k2.g();
            return;
        }
        idGenerator.a();
        k2.y yVarM2 = extractorOutput.m(idGenerator.c(), 5);
        this.f89619g = yVarM2;
        yVarM2.d(new Format.b().S(idGenerator.b()).e0("application/id3").E());
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89631s = pesTimeUs;
    }

    public long k() {
        return this.f89629q;
    }

    public i(boolean exposeId3, @Nullable String language) {
        this.f89614b = new com.google.android.exoplayer2.util.c0(new byte[7]);
        this.f89615c = new com.google.android.exoplayer2.util.d0(Arrays.copyOf(f89612v, 10));
        s();
        this.f89625m = -1;
        this.f89626n = -1;
        this.f89629q = -9223372036854775807L;
        this.f89613a = exposeId3;
        this.f89616d = language;
    }

    @Override // t2.m
    public void d() {
    }
}
