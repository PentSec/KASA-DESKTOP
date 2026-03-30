package k2;

import com.google.android.exoplayer2.util.s0;
import k2.w;

/* JADX INFO: compiled from: ConstantBitrateSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f80497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f80498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f80499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f80500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f80501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f80502f;

    public d(long inputLength, long firstFrameBytePosition, int bitrate, int frameSize) {
        this.f80497a = inputLength;
        this.f80498b = firstFrameBytePosition;
        this.f80499c = frameSize == -1 ? 1 : frameSize;
        this.f80501e = bitrate;
        if (inputLength == -1) {
            this.f80500d = -1L;
            this.f80502f = -9223372036854775807L;
        } else {
            this.f80500d = inputLength - firstFrameBytePosition;
            this.f80502f = c(inputLength, firstFrameBytePosition, bitrate);
        }
    }

    private long a(long timeUs) {
        long j11 = (timeUs * ((long) this.f80501e)) / 8000000;
        int i11 = this.f80499c;
        return this.f80498b + s0.r((j11 / ((long) i11)) * ((long) i11), 0L, this.f80500d - ((long) i11));
    }

    private static long c(long position, long firstFrameBytePosition, int bitrate) {
        return ((Math.max(0L, position - firstFrameBytePosition) * 8) * 1000000) / ((long) bitrate);
    }

    public long b(long position) {
        return c(position, this.f80498b, this.f80501e);
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        if (this.f80500d == -1) {
            return new w.a(new x(0L, this.f80498b));
        }
        long jA = a(timeUs);
        long jB = b(jA);
        x xVar = new x(jB, jA);
        if (jB < timeUs) {
            int i11 = this.f80499c;
            if (((long) i11) + jA < this.f80497a) {
                long j11 = jA + ((long) i11);
                return new w.a(xVar, new x(b(j11), j11));
            }
        }
        return new w.a(xVar);
    }

    @Override // k2.w
    public boolean e() {
        return this.f80500d != -1;
    }

    @Override // k2.w
    public long i() {
        return this.f80502f;
    }
}
