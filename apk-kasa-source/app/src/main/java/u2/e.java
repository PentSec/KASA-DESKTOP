package u2;

import com.google.android.exoplayer2.util.s0;
import k2.w;
import k2.x;

/* JADX INFO: compiled from: WavSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f90446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f90448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f90449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f90450e;

    public e(c wavHeader, int framesPerBlock, long dataStartPosition, long dataEndPosition) {
        this.f90446a = wavHeader;
        this.f90447b = framesPerBlock;
        this.f90448c = dataStartPosition;
        long j11 = (dataEndPosition - dataStartPosition) / ((long) wavHeader.f90441e);
        this.f90449d = j11;
        this.f90450e = a(j11);
    }

    private long a(long blockIndex) {
        return s0.E0(blockIndex * ((long) this.f90447b), 1000000L, this.f90446a.f90439c);
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        long jR = s0.r((((long) this.f90446a.f90439c) * timeUs) / (((long) this.f90447b) * 1000000), 0L, this.f90449d - 1);
        long j11 = this.f90448c + (((long) this.f90446a.f90441e) * jR);
        long jA = a(jR);
        x xVar = new x(jA, j11);
        if (jA >= timeUs || jR == this.f90449d - 1) {
            return new w.a(xVar);
        }
        long j12 = jR + 1;
        return new w.a(xVar, new x(a(j12), this.f90448c + (((long) this.f90446a.f90441e) * j12)));
    }

    @Override // k2.w
    public boolean e() {
        return true;
    }

    @Override // k2.w
    public long i() {
        return this.f90450e;
    }
}
