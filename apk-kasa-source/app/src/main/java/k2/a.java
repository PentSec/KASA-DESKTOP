package k2;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import k2.w;

/* JADX INFO: compiled from: BinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0574a f80446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f80447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    protected c f80448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f80449d;

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static class C0574a implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f80450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f80451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f80452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f80453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f80454e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f80455f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f80456g;

        public C0574a(d seekTimestampConverter, long durationUs, long floorTimePosition, long ceilingTimePosition, long floorBytePosition, long ceilingBytePosition, long approxBytesPerFrame) {
            this.f80450a = seekTimestampConverter;
            this.f80451b = durationUs;
            this.f80452c = floorTimePosition;
            this.f80453d = ceilingTimePosition;
            this.f80454e = floorBytePosition;
            this.f80455f = ceilingBytePosition;
            this.f80456g = approxBytesPerFrame;
        }

        @Override // k2.w
        public w.a d(long timeUs) {
            return new w.a(new x(timeUs, c.h(this.f80450a.a(timeUs), this.f80452c, this.f80453d, this.f80454e, this.f80455f, this.f80456g)));
        }

        @Override // k2.w
        public boolean e() {
            return true;
        }

        @Override // k2.w
        public long i() {
            return this.f80451b;
        }

        public long k(long timeUs) {
            return this.f80450a.a(timeUs);
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f80457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f80458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f80459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f80460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f80461e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f80462f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f80463g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f80464h;

        protected c(long seekTimeUs, long targetTimePosition, long floorTimePosition, long ceilingTimePosition, long floorBytePosition, long ceilingBytePosition, long approxBytesPerFrame) {
            this.f80457a = seekTimeUs;
            this.f80458b = targetTimePosition;
            this.f80460d = floorTimePosition;
            this.f80461e = ceilingTimePosition;
            this.f80462f = floorBytePosition;
            this.f80463g = ceilingBytePosition;
            this.f80459c = approxBytesPerFrame;
            this.f80464h = h(targetTimePosition, floorTimePosition, ceilingTimePosition, floorBytePosition, ceilingBytePosition, approxBytesPerFrame);
        }

        protected static long h(long targetTimePosition, long floorTimePosition, long ceilingTimePosition, long floorBytePosition, long ceilingBytePosition, long approxBytesPerFrame) {
            if (floorBytePosition + 1 >= ceilingBytePosition || floorTimePosition + 1 >= ceilingTimePosition) {
                return floorBytePosition;
            }
            long j11 = (long) ((targetTimePosition - floorTimePosition) * ((ceilingBytePosition - floorBytePosition) / (ceilingTimePosition - floorTimePosition)));
            return s0.r(((j11 + floorBytePosition) - approxBytesPerFrame) - (j11 / 20), floorBytePosition, ceilingBytePosition - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f80463g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f80462f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f80464h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f80457a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f80458b;
        }

        private void n() {
            this.f80464h = h(this.f80458b, this.f80460d, this.f80461e, this.f80462f, this.f80463g, this.f80459c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long ceilingTimePosition, long ceilingBytePosition) {
            this.f80461e = ceilingTimePosition;
            this.f80463g = ceilingBytePosition;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long floorTimePosition, long floorBytePosition) {
            this.f80460d = floorTimePosition;
            this.f80462f = floorBytePosition;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface d {
        long a(long timeUs);
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f80465d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f80466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f80467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f80468c;

        private e(int type, long timestampToUpdate, long bytePositionToUpdate) {
            this.f80466a = type;
            this.f80467b = timestampToUpdate;
            this.f80468c = bytePositionToUpdate;
        }

        public static e d(long newCeilingTimestamp, long newCeilingBytePosition) {
            return new e(-1, newCeilingTimestamp, newCeilingBytePosition);
        }

        public static e e(long resultBytePosition) {
            return new e(0, -9223372036854775807L, resultBytePosition);
        }

        public static e f(long newFloorTimestamp, long newCeilingBytePosition) {
            return new e(-2, newFloorTimestamp, newCeilingBytePosition);
        }
    }

    protected a(d seekTimestampConverter, f timestampSeeker, long durationUs, long floorTimePosition, long ceilingTimePosition, long floorBytePosition, long ceilingBytePosition, long approxBytesPerFrame, int minimumSearchRange) {
        this.f80447b = timestampSeeker;
        this.f80449d = minimumSearchRange;
        this.f80446a = new C0574a(seekTimestampConverter, durationUs, floorTimePosition, ceilingTimePosition, floorBytePosition, ceilingBytePosition, approxBytesPerFrame);
    }

    protected c a(long timeUs) {
        return new c(timeUs, this.f80446a.k(timeUs), this.f80446a.f80452c, this.f80446a.f80453d, this.f80446a.f80454e, this.f80446a.f80455f, this.f80446a.f80456g);
    }

    public final w b() {
        return this.f80446a;
    }

    public int c(i input, v seekPositionHolder) throws IOException {
        while (true) {
            c cVar = (c) com.google.android.exoplayer2.util.a.i(this.f80448c);
            long j11 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j11 <= this.f80449d) {
                e(false, j11);
                return g(input, j11, seekPositionHolder);
            }
            if (!i(input, jK)) {
                return g(input, jK, seekPositionHolder);
            }
            input.i();
            e eVarA = this.f80447b.a(input, cVar.m());
            int i11 = eVarA.f80466a;
            if (i11 == -3) {
                e(false, jK);
                return g(input, jK, seekPositionHolder);
            }
            if (i11 == -2) {
                cVar.p(eVarA.f80467b, eVarA.f80468c);
            } else {
                if (i11 != -1) {
                    if (i11 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(input, eVarA.f80468c);
                    e(true, eVarA.f80468c);
                    return g(input, eVarA.f80468c, seekPositionHolder);
                }
                cVar.o(eVarA.f80467b, eVarA.f80468c);
            }
        }
    }

    public final boolean d() {
        return this.f80448c != null;
    }

    protected final void e(boolean foundTargetFrame, long resultPosition) {
        this.f80448c = null;
        this.f80447b.b();
        f(foundTargetFrame, resultPosition);
    }

    protected final int g(i input, long position, v seekPositionHolder) {
        if (position == input.getPosition()) {
            return 0;
        }
        seekPositionHolder.f80553a = position;
        return 1;
    }

    public final void h(long timeUs) {
        c cVar = this.f80448c;
        if (cVar == null || cVar.l() != timeUs) {
            this.f80448c = a(timeUs);
        }
    }

    protected final boolean i(i input, long position) throws IOException {
        long position2 = position - input.getPosition();
        if (position2 < 0 || position2 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        input.l((int) position2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface f {
        e a(i input, long targetTimestamp) throws IOException;

        default void b() {
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class b implements d {
        @Override // k2.a.d
        public long a(long timeUs) {
            return timeUs;
        }
    }

    protected void f(boolean foundTargetFrame, long resultPosition) {
    }
}
