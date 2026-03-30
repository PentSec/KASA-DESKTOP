package t2;

import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: PsDurationReader.java */
/* JADX INFO: loaded from: classes.dex */
final class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f89855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89856e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f89852a = new o0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f89857f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f89858g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f89859h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89853b = new com.google.android.exoplayer2.util.d0();

    y() {
    }

    private static boolean a(byte[] scrBytes) {
        return (scrBytes[0] & 196) == 68 && (scrBytes[2] & 4) == 4 && (scrBytes[4] & 4) == 4 && (scrBytes[5] & 1) == 1 && (scrBytes[8] & 3) == 3;
    }

    private int b(k2.i input) {
        this.f89853b.M(s0.f6674f);
        this.f89854c = true;
        input.i();
        return 0;
    }

    private int f(byte[] data, int position) {
        return (data[position + 3] & 255) | ((data[position] & 255) << 24) | ((data[position + 1] & 255) << 16) | ((data[position + 2] & 255) << 8);
    }

    private int h(k2.i input, k2.v seekPositionHolder) throws IOException {
        int iMin = (int) Math.min(20000L, input.getLength());
        long j11 = 0;
        if (input.getPosition() != j11) {
            seekPositionHolder.f80553a = j11;
            return 1;
        }
        this.f89853b.L(iMin);
        input.i();
        input.g(this.f89853b.d(), 0, iMin);
        this.f89857f = i(this.f89853b);
        this.f89855d = true;
        return 0;
    }

    private long i(com.google.android.exoplayer2.util.d0 packetBuffer) {
        int iF = packetBuffer.f();
        for (int iE = packetBuffer.e(); iE < iF - 3; iE++) {
            if (f(packetBuffer.d(), iE) == 442) {
                packetBuffer.P(iE + 4);
                long jL = l(packetBuffer);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(k2.i input, k2.v seekPositionHolder) throws IOException {
        long length = input.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j11 = length - ((long) iMin);
        if (input.getPosition() != j11) {
            seekPositionHolder.f80553a = j11;
            return 1;
        }
        this.f89853b.L(iMin);
        input.i();
        input.g(this.f89853b.d(), 0, iMin);
        this.f89858g = k(this.f89853b);
        this.f89856e = true;
        return 0;
    }

    private long k(com.google.android.exoplayer2.util.d0 packetBuffer) {
        int iE = packetBuffer.e();
        for (int iF = packetBuffer.f() - 4; iF >= iE; iF--) {
            if (f(packetBuffer.d(), iF) == 442) {
                packetBuffer.P(iF + 4);
                long jL = l(packetBuffer);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(com.google.android.exoplayer2.util.d0 packetBuffer) {
        int iE = packetBuffer.e();
        if (packetBuffer.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        packetBuffer.j(bArr, 0, 9);
        packetBuffer.P(iE);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] scrBytes) {
        byte b11 = scrBytes[0];
        long j11 = (((((long) b11) & 56) >> 3) << 30) | ((((long) b11) & 3) << 28) | ((((long) scrBytes[1]) & 255) << 20);
        byte b12 = scrBytes[2];
        return j11 | (((((long) b12) & 248) >> 3) << 15) | ((((long) b12) & 3) << 13) | ((((long) scrBytes[3]) & 255) << 5) | ((((long) scrBytes[4]) & 248) >> 3);
    }

    public long c() {
        return this.f89859h;
    }

    public o0 d() {
        return this.f89852a;
    }

    public boolean e() {
        return this.f89854c;
    }

    public int g(k2.i input, k2.v seekPositionHolder) throws IOException {
        if (!this.f89856e) {
            return j(input, seekPositionHolder);
        }
        if (this.f89858g == -9223372036854775807L) {
            return b(input);
        }
        if (!this.f89855d) {
            return h(input, seekPositionHolder);
        }
        long j11 = this.f89857f;
        if (j11 == -9223372036854775807L) {
            return b(input);
        }
        this.f89859h = this.f89852a.b(this.f89858g) - this.f89852a.b(j11);
        return b(input);
    }
}
