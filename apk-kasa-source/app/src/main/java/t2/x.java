package t2;

import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import k2.a;

/* JADX INFO: compiled from: PsBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class x extends k2.a {

    /* JADX INFO: compiled from: PsBinarySearchSeeker.java */
    private static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o0 f89850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.d0 f89851b;

        private a.e c(com.google.android.exoplayer2.util.d0 packetBuffer, long targetScrTimeUs, long bufferStartOffset) {
            int iE = -1;
            int iE2 = -1;
            long j11 = -9223372036854775807L;
            while (packetBuffer.a() >= 4) {
                if (x.k(packetBuffer.d(), packetBuffer.e()) != 442) {
                    packetBuffer.Q(1);
                } else {
                    packetBuffer.Q(4);
                    long jL = y.l(packetBuffer);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f89850a.b(jL);
                        if (jB > targetScrTimeUs) {
                            return j11 == -9223372036854775807L ? a.e.d(jB, bufferStartOffset) : a.e.e(bufferStartOffset + ((long) iE2));
                        }
                        if (100000 + jB > targetScrTimeUs) {
                            return a.e.e(bufferStartOffset + ((long) packetBuffer.e()));
                        }
                        iE2 = packetBuffer.e();
                        j11 = jB;
                    }
                    d(packetBuffer);
                    iE = packetBuffer.e();
                }
            }
            return j11 != -9223372036854775807L ? a.e.f(j11, bufferStartOffset + ((long) iE)) : a.e.f80465d;
        }

        private static void d(com.google.android.exoplayer2.util.d0 packetBuffer) {
            int iK;
            int iF = packetBuffer.f();
            if (packetBuffer.a() < 10) {
                packetBuffer.P(iF);
                return;
            }
            packetBuffer.Q(9);
            int iD = packetBuffer.D() & 7;
            if (packetBuffer.a() < iD) {
                packetBuffer.P(iF);
                return;
            }
            packetBuffer.Q(iD);
            if (packetBuffer.a() < 4) {
                packetBuffer.P(iF);
                return;
            }
            if (x.k(packetBuffer.d(), packetBuffer.e()) == 443) {
                packetBuffer.Q(4);
                int iJ = packetBuffer.J();
                if (packetBuffer.a() < iJ) {
                    packetBuffer.P(iF);
                    return;
                }
                packetBuffer.Q(iJ);
            }
            while (packetBuffer.a() >= 4 && (iK = x.k(packetBuffer.d(), packetBuffer.e())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                packetBuffer.Q(4);
                if (packetBuffer.a() < 2) {
                    packetBuffer.P(iF);
                    return;
                }
                packetBuffer.P(Math.min(packetBuffer.f(), packetBuffer.e() + packetBuffer.J()));
            }
        }

        @Override // k2.a.f
        public a.e a(k2.i input, long targetTimestamp) throws IOException {
            long position = input.getPosition();
            int iMin = (int) Math.min(20000L, input.getLength() - position);
            this.f89851b.L(iMin);
            input.g(this.f89851b.d(), 0, iMin);
            return c(this.f89851b, targetTimestamp, position);
        }

        @Override // k2.a.f
        public void b() {
            this.f89851b.M(s0.f6674f);
        }

        private b(o0 scrTimestampAdjuster) {
            this.f89850a = scrTimestampAdjuster;
            this.f89851b = new com.google.android.exoplayer2.util.d0();
        }
    }

    public x(o0 scrTimestampAdjuster, long streamDurationUs, long inputLength) {
        super(new a.b(), new b(scrTimestampAdjuster), streamDurationUs, 0L, streamDurationUs + 1, 0L, inputLength, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] data, int position) {
        return (data[position + 3] & 255) | ((data[position] & 255) << 24) | ((data[position + 1] & 255) << 16) | ((data[position + 2] & 255) << 8);
    }
}
