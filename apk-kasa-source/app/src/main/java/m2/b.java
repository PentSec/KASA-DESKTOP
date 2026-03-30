package m2;

import java.io.IOException;
import java.util.Objects;
import k2.a;
import k2.i;
import k2.n;
import k2.q;

/* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends k2.a {

    /* JADX INFO: renamed from: m2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
    private static final class C0604b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f82233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f82234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n.a f82235c;

        private long c(i input) throws IOException {
            while (input.j() < input.getLength() - 6 && !n.h(input, this.f82233a, this.f82234b, this.f82235c)) {
                input.k(1);
            }
            if (input.j() < input.getLength() - 6) {
                return this.f82235c.f80526a;
            }
            input.k((int) (input.getLength() - input.j()));
            return this.f82233a.f80539j;
        }

        @Override // k2.a.f
        public a.e a(i input, long targetSampleNumber) throws IOException {
            long position = input.getPosition();
            long jC = c(input);
            long j11 = input.j();
            input.k(Math.max(6, this.f82233a.f80532c));
            long jC2 = c(input);
            return (jC > targetSampleNumber || jC2 <= targetSampleNumber) ? jC2 <= targetSampleNumber ? a.e.f(jC2, input.j()) : a.e.d(jC, position) : a.e.e(j11);
        }

        private C0604b(q flacStreamMetadata, int frameStartMarker) {
            this.f82233a = flacStreamMetadata;
            this.f82234b = frameStartMarker;
            this.f82235c = new n.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final q flacStreamMetadata, int frameStartMarker, long firstFramePosition, long inputLength) {
        super(new a.d() { // from class: m2.a
            @Override // k2.a.d
            public final long a(long j11) {
                return flacStreamMetadata.j(j11);
            }
        }, new C0604b(flacStreamMetadata, frameStartMarker), flacStreamMetadata.g(), 0L, flacStreamMetadata.f80539j, firstFramePosition, inputLength, flacStreamMetadata.e(), Math.max(6, flacStreamMetadata.f80532c));
        Objects.requireNonNull(flacStreamMetadata);
    }
}
