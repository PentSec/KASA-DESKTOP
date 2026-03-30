package q2;

import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.util.s0;
import k2.w;
import k2.x;

/* JADX INFO: compiled from: MlltSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f86885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f86886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f86887c;

    private c(long[] referencePositions, long[] referenceTimesMs, long durationUs) {
        this.f86885a = referencePositions;
        this.f86886b = referenceTimesMs;
        this.f86887c = durationUs == -9223372036854775807L ? com.google.android.exoplayer2.i.d(referenceTimesMs[referenceTimesMs.length - 1]) : durationUs;
    }

    public static c a(long firstFramePosition, MlltFrame mlltFrame, long durationUs) {
        int length = mlltFrame.f4950e.length;
        int i11 = length + 1;
        long[] jArr = new long[i11];
        long[] jArr2 = new long[i11];
        jArr[0] = firstFramePosition;
        long j11 = 0;
        jArr2[0] = 0;
        for (int i12 = 1; i12 <= length; i12++) {
            int i13 = i12 - 1;
            firstFramePosition += (long) (mlltFrame.f4948c + mlltFrame.f4950e[i13]);
            j11 += (long) (mlltFrame.f4949d + mlltFrame.f4951f[i13]);
            jArr[i12] = firstFramePosition;
            jArr2[i12] = j11;
        }
        return new c(jArr, jArr2, durationUs);
    }

    private static Pair<Long, Long> b(long x11, long[] xReferences, long[] yReferences) {
        int i11 = s0.i(xReferences, x11, true, true);
        long j11 = xReferences[i11];
        long j12 = yReferences[i11];
        int i12 = i11 + 1;
        if (i12 == xReferences.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        return Pair.create(Long.valueOf(x11), Long.valueOf(((long) ((xReferences[i12] == j11 ? 0.0d : (x11 - j11) / (r6 - j11)) * (yReferences[i12] - j12))) + j12));
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        Pair<Long, Long> pairB = b(com.google.android.exoplayer2.i.e(s0.r(timeUs, 0L, this.f86887c)), this.f86886b, this.f86885a);
        return new w.a(new x(com.google.android.exoplayer2.i.d(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue()));
    }

    @Override // k2.w
    public boolean e() {
        return true;
    }

    @Override // q2.g
    public long g() {
        return -1L;
    }

    @Override // q2.g
    public long h(long position) {
        return com.google.android.exoplayer2.i.d(((Long) b(position, this.f86885a, this.f86886b).second).longValue());
    }

    @Override // k2.w
    public long i() {
        return this.f86887c;
    }
}
