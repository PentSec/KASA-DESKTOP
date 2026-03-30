package s2;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.IOException;
import k2.k;
import k2.w;
import k2.x;

/* JADX INFO: compiled from: DefaultOggSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f88532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f88533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f88534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f88535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f88536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f88537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f88538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f88539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f88540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f88541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f88542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f88543l;

    /* JADX INFO: compiled from: DefaultOggSeeker.java */
    private final class b implements w {
        private b() {
        }

        @Override // k2.w
        public w.a d(long timeUs) {
            return new w.a(new x(timeUs, s0.r((a.this.f88533b + ((a.this.f88535d.c(timeUs) * (a.this.f88534c - a.this.f88533b)) / a.this.f88537f)) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, a.this.f88533b, a.this.f88534c - 1)));
        }

        @Override // k2.w
        public boolean e() {
            return true;
        }

        @Override // k2.w
        public long i() {
            return a.this.f88535d.b(a.this.f88537f);
        }
    }

    public a(i streamReader, long payloadStartPosition, long payloadEndPosition, long firstPayloadPageSize, long firstPayloadPageGranulePosition, boolean firstPayloadPageIsLastPage) {
        com.google.android.exoplayer2.util.a.a(payloadStartPosition >= 0 && payloadEndPosition > payloadStartPosition);
        this.f88535d = streamReader;
        this.f88533b = payloadStartPosition;
        this.f88534c = payloadEndPosition;
        if (firstPayloadPageSize == payloadEndPosition - payloadStartPosition || firstPayloadPageIsLastPage) {
            this.f88537f = firstPayloadPageGranulePosition;
            this.f88536e = 4;
        } else {
            this.f88536e = 0;
        }
        this.f88532a = new f();
    }

    private long i(k2.i input) throws IOException {
        if (this.f88540i == this.f88541j) {
            return -1L;
        }
        long position = input.getPosition();
        if (!this.f88532a.d(input, this.f88541j)) {
            long j11 = this.f88540i;
            if (j11 != position) {
                return j11;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f88532a.a(input, false);
        input.i();
        long j12 = this.f88539h;
        f fVar = this.f88532a;
        long j13 = fVar.f88562c;
        long j14 = j12 - j13;
        int i11 = fVar.f88567h + fVar.f88568i;
        if (0 <= j14 && j14 < 72000) {
            return -1L;
        }
        if (j14 < 0) {
            this.f88541j = position;
            this.f88543l = j13;
        } else {
            this.f88540i = input.getPosition() + ((long) i11);
            this.f88542k = this.f88532a.f88562c;
        }
        long j15 = this.f88541j;
        long j16 = this.f88540i;
        if (j15 - j16 < 100000) {
            this.f88541j = j16;
            return j16;
        }
        long position2 = input.getPosition() - (((long) i11) * (j14 <= 0 ? 2L : 1L));
        long j17 = this.f88541j;
        long j18 = this.f88540i;
        return s0.r(position2 + ((j14 * (j17 - j18)) / (this.f88543l - this.f88542k)), j18, j17 - 1);
    }

    private void k(k2.i input) throws IOException {
        while (true) {
            this.f88532a.c(input);
            this.f88532a.a(input, false);
            f fVar = this.f88532a;
            if (fVar.f88562c > this.f88539h) {
                input.i();
                return;
            } else {
                input.l(fVar.f88567h + fVar.f88568i);
                this.f88540i = input.getPosition();
                this.f88542k = this.f88532a.f88562c;
            }
        }
    }

    @Override // s2.g
    public long a(k2.i input) throws IOException {
        int i11 = this.f88536e;
        if (i11 == 0) {
            long position = input.getPosition();
            this.f88538g = position;
            this.f88536e = 1;
            long j11 = this.f88534c - 65307;
            if (j11 > position) {
                return j11;
            }
        } else if (i11 != 1) {
            if (i11 == 2) {
                long jI = i(input);
                if (jI != -1) {
                    return jI;
                }
                this.f88536e = 3;
            } else if (i11 != 3) {
                if (i11 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(input);
            this.f88536e = 4;
            return -(this.f88542k + 2);
        }
        this.f88537f = j(input);
        this.f88536e = 4;
        return this.f88538g;
    }

    @Override // s2.g
    public void c(long targetGranule) {
        this.f88539h = s0.r(targetGranule, 0L, this.f88537f - 1);
        this.f88536e = 2;
        this.f88540i = this.f88533b;
        this.f88541j = this.f88534c;
        this.f88542k = 0L;
        this.f88543l = this.f88537f;
    }

    @Override // s2.g
    @Nullable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f88537f != 0) {
            return new b();
        }
        return null;
    }

    @VisibleForTesting
    long j(k2.i input) throws IOException {
        this.f88532a.b();
        if (!this.f88532a.c(input)) {
            throw new EOFException();
        }
        this.f88532a.a(input, false);
        f fVar = this.f88532a;
        input.l(fVar.f88567h + fVar.f88568i);
        long j11 = this.f88532a.f88562c;
        while (true) {
            f fVar2 = this.f88532a;
            if ((fVar2.f88561b & 4) == 4 || !fVar2.c(input) || input.getPosition() >= this.f88534c || !this.f88532a.a(input, true)) {
                break;
            }
            f fVar3 = this.f88532a;
            if (!k.e(input, fVar3.f88567h + fVar3.f88568i)) {
                break;
            }
            j11 = this.f88532a.f88562c;
        }
        return j11;
    }
}
