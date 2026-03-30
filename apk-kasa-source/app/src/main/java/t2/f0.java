package t2;

import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: TsDurationReader.java */
/* JADX INFO: loaded from: classes.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89563a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f89566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f89568f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f89564b = new o0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f89569g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f89570h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f89571i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89565c = new com.google.android.exoplayer2.util.d0();

    f0(int timestampSearchBytes) {
        this.f89563a = timestampSearchBytes;
    }

    private int a(k2.i input) {
        this.f89565c.M(s0.f6674f);
        this.f89566d = true;
        input.i();
        return 0;
    }

    private int f(k2.i input, k2.v seekPositionHolder, int pcrPid) throws IOException {
        int iMin = (int) Math.min(this.f89563a, input.getLength());
        long j11 = 0;
        if (input.getPosition() != j11) {
            seekPositionHolder.f80553a = j11;
            return 1;
        }
        this.f89565c.L(iMin);
        input.i();
        input.g(this.f89565c.d(), 0, iMin);
        this.f89569g = g(this.f89565c, pcrPid);
        this.f89567e = true;
        return 0;
    }

    private long g(com.google.android.exoplayer2.util.d0 packetBuffer, int pcrPid) {
        int iF = packetBuffer.f();
        for (int iE = packetBuffer.e(); iE < iF; iE++) {
            if (packetBuffer.d()[iE] == 71) {
                long jC = j0.c(packetBuffer, iE, pcrPid);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(k2.i input, k2.v seekPositionHolder, int pcrPid) throws IOException {
        long length = input.getLength();
        int iMin = (int) Math.min(this.f89563a, length);
        long j11 = length - ((long) iMin);
        if (input.getPosition() != j11) {
            seekPositionHolder.f80553a = j11;
            return 1;
        }
        this.f89565c.L(iMin);
        input.i();
        input.g(this.f89565c.d(), 0, iMin);
        this.f89570h = i(this.f89565c, pcrPid);
        this.f89568f = true;
        return 0;
    }

    private long i(com.google.android.exoplayer2.util.d0 packetBuffer, int pcrPid) {
        int iE = packetBuffer.e();
        int iF = packetBuffer.f();
        for (int i11 = iF - 188; i11 >= iE; i11--) {
            if (j0.b(packetBuffer.d(), iE, iF, i11)) {
                long jC = j0.c(packetBuffer, i11, pcrPid);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f89571i;
    }

    public o0 c() {
        return this.f89564b;
    }

    public boolean d() {
        return this.f89566d;
    }

    public int e(k2.i input, k2.v seekPositionHolder, int pcrPid) throws IOException {
        if (pcrPid <= 0) {
            return a(input);
        }
        if (!this.f89568f) {
            return h(input, seekPositionHolder, pcrPid);
        }
        if (this.f89570h == -9223372036854775807L) {
            return a(input);
        }
        if (!this.f89567e) {
            return f(input, seekPositionHolder, pcrPid);
        }
        long j11 = this.f89569g;
        if (j11 == -9223372036854775807L) {
            return a(input);
        }
        this.f89571i = this.f89564b.b(this.f89570h) - this.f89564b.b(j11);
        return a(input);
    }
}
