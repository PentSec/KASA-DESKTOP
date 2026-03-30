package t2;

import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import k2.a;

/* JADX INFO: compiled from: TsBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class e0 extends k2.a {

    /* JADX INFO: compiled from: TsBinarySearchSeeker.java */
    private static final class a implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o0 f89546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.d0 f89547b = new com.google.android.exoplayer2.util.d0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f89548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f89549d;

        public a(int pcrPid, o0 pcrTimestampAdjuster, int timestampSearchBytes) {
            this.f89548c = pcrPid;
            this.f89546a = pcrTimestampAdjuster;
            this.f89549d = timestampSearchBytes;
        }

        private a.e c(com.google.android.exoplayer2.util.d0 packetBuffer, long targetPcrTimeUs, long bufferStartOffset) {
            int iA;
            int iA2;
            int iF = packetBuffer.f();
            long j11 = -1;
            long j12 = -1;
            long j13 = -9223372036854775807L;
            while (packetBuffer.a() >= 188 && (iA2 = (iA = j0.a(packetBuffer.d(), packetBuffer.e(), iF)) + BR.sortMode) <= iF) {
                long jC = j0.c(packetBuffer, iA, this.f89548c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f89546a.b(jC);
                    if (jB > targetPcrTimeUs) {
                        return j13 == -9223372036854775807L ? a.e.d(jB, bufferStartOffset) : a.e.e(bufferStartOffset + j12);
                    }
                    if (100000 + jB > targetPcrTimeUs) {
                        return a.e.e(bufferStartOffset + ((long) iA));
                    }
                    j12 = iA;
                    j13 = jB;
                }
                packetBuffer.P(iA2);
                j11 = iA2;
            }
            return j13 != -9223372036854775807L ? a.e.f(j13, bufferStartOffset + j11) : a.e.f80465d;
        }

        @Override // k2.a.f
        public a.e a(k2.i input, long targetTimestamp) throws IOException {
            long position = input.getPosition();
            int iMin = (int) Math.min(this.f89549d, input.getLength() - position);
            this.f89547b.L(iMin);
            input.g(this.f89547b.d(), 0, iMin);
            return c(this.f89547b, targetTimestamp, position);
        }

        @Override // k2.a.f
        public void b() {
            this.f89547b.M(s0.f6674f);
        }
    }

    public e0(o0 pcrTimestampAdjuster, long streamDurationUs, long inputLength, int pcrPid, int timestampSearchBytes) {
        super(new a.b(), new a(pcrPid, pcrTimestampAdjuster, timestampSearchBytes), streamDurationUs, 0L, streamDurationUs + 1, 0L, inputLength, 188L, 940);
    }
}
