package q2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.k0;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import k2.w;
import k2.x;

/* JADX INFO: compiled from: XingSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f86914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f86916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f86917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f86918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final long[] f86919f;

    private i(long dataStartPosition, int xingFrameSize, long durationUs) {
        this(dataStartPosition, xingFrameSize, durationUs, -1L, null);
    }

    @Nullable
    public static i a(long inputLength, long position, k0.a mpegAudioHeader, d0 frame) {
        int iH;
        int i11 = mpegAudioHeader.f4219g;
        int i12 = mpegAudioHeader.f4216d;
        int iN = frame.n();
        if ((iN & 1) != 1 || (iH = frame.H()) == 0) {
            return null;
        }
        long jE0 = s0.E0(iH, ((long) i11) * 1000000, i12);
        if ((iN & 6) != 6) {
            return new i(position, mpegAudioHeader.f4215c, jE0);
        }
        long jF = frame.F();
        long[] jArr = new long[100];
        for (int i13 = 0; i13 < 100; i13++) {
            jArr[i13] = frame.D();
        }
        if (inputLength != -1) {
            long j11 = position + jF;
            if (inputLength != j11) {
                StringBuilder sb2 = new StringBuilder(67);
                sb2.append("XING data size mismatch: ");
                sb2.append(inputLength);
                sb2.append(", ");
                sb2.append(j11);
                s.h("XingSeeker", sb2.toString());
            }
        }
        return new i(position, mpegAudioHeader.f4215c, jE0, jF, jArr);
    }

    private long b(int tableIndex) {
        return (this.f86916c * ((long) tableIndex)) / 100;
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        if (!e()) {
            return new w.a(new x(0L, this.f86914a + ((long) this.f86915b)));
        }
        long jR = s0.r(timeUs, 0L, this.f86916c);
        double d11 = (jR * 100.0d) / this.f86916c;
        double d12 = 0.0d;
        if (d11 > 0.0d) {
            if (d11 >= 100.0d) {
                d12 = 256.0d;
            } else {
                int i11 = (int) d11;
                double d13 = ((long[]) com.google.android.exoplayer2.util.a.i(this.f86919f))[i11];
                d12 = d13 + ((d11 - ((double) i11)) * ((i11 == 99 ? 256.0d : r3[i11 + 1]) - d13));
            }
        }
        return new w.a(new x(jR, this.f86914a + s0.r(Math.round((d12 / 256.0d) * this.f86917d), this.f86915b, this.f86917d - 1)));
    }

    @Override // k2.w
    public boolean e() {
        return this.f86919f != null;
    }

    @Override // q2.g
    public long g() {
        return this.f86918e;
    }

    @Override // q2.g
    public long h(long position) {
        long j11 = position - this.f86914a;
        if (!e() || j11 <= this.f86915b) {
            return 0L;
        }
        long[] jArr = (long[]) com.google.android.exoplayer2.util.a.i(this.f86919f);
        double d11 = (j11 * 256.0d) / this.f86917d;
        int i11 = s0.i(jArr, (long) d11, true, true);
        long jB = b(i11);
        long j12 = jArr[i11];
        int i12 = i11 + 1;
        long jB2 = b(i12);
        return jB + Math.round((j12 == (i11 == 99 ? 256L : jArr[i12]) ? 0.0d : (d11 - j12) / (r0 - j12)) * (jB2 - jB));
    }

    @Override // k2.w
    public long i() {
        return this.f86916c;
    }

    private i(long dataStartPosition, int xingFrameSize, long durationUs, long dataSize, @Nullable long[] tableOfContents) {
        this.f86914a = dataStartPosition;
        this.f86915b = xingFrameSize;
        this.f86916c = durationUs;
        this.f86919f = tableOfContents;
        this.f86917d = dataSize;
        this.f86918e = dataSize != -1 ? dataStartPosition + dataSize : -1L;
    }
}
