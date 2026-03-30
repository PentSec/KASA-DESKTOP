package s2;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import k2.v;
import k2.w;
import k2.y;

/* JADX INFO: compiled from: StreamReader.java */
/* JADX INFO: loaded from: classes.dex */
abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y f88574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k2.j f88575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f88576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f88577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f88578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f88579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f88580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f88581i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f88583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f88584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f88585m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f88573a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f88582j = new b();

    /* JADX INFO: compiled from: StreamReader.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Format f88586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f88587b;

        b() {
        }
    }

    private void a() {
        com.google.android.exoplayer2.util.a.i(this.f88574b);
        s0.j(this.f88575c);
    }

    private boolean i(k2.i input) throws IOException {
        while (this.f88573a.d(input)) {
            this.f88583k = input.getPosition() - this.f88578f;
            if (!h(this.f88573a.c(), this.f88578f, this.f88582j)) {
                return true;
            }
            this.f88578f = input.getPosition();
        }
        this.f88580h = 3;
        return false;
    }

    private int j(k2.i input) throws IOException {
        if (!i(input)) {
            return -1;
        }
        Format format = this.f88582j.f88586a;
        this.f88581i = format.P;
        if (!this.f88585m) {
            this.f88574b.d(format);
            this.f88585m = true;
        }
        g gVar = this.f88582j.f88587b;
        if (gVar != null) {
            this.f88576d = gVar;
        } else if (input.getLength() == -1) {
            this.f88576d = new c();
        } else {
            f fVarB = this.f88573a.b();
            this.f88576d = new s2.a(this, this.f88578f, input.getLength(), fVarB.f88567h + fVarB.f88568i, fVarB.f88562c, (fVarB.f88561b & 4) != 0);
        }
        this.f88580h = 2;
        this.f88573a.f();
        return 0;
    }

    private int k(k2.i input, v seekPosition) throws IOException {
        long jA = this.f88576d.a(input);
        if (jA >= 0) {
            seekPosition.f80553a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.f88584l) {
            this.f88575c.g((w) com.google.android.exoplayer2.util.a.i(this.f88576d.b()));
            this.f88584l = true;
        }
        if (this.f88583k <= 0 && !this.f88573a.d(input)) {
            this.f88580h = 3;
            return -1;
        }
        this.f88583k = 0L;
        d0 d0VarC = this.f88573a.c();
        long jF = f(d0VarC);
        if (jF >= 0) {
            long j11 = this.f88579g;
            if (j11 + jF >= this.f88577e) {
                long jB = b(j11);
                this.f88574b.b(d0VarC, d0VarC.f());
                this.f88574b.a(jB, 1, d0VarC.f(), 0, null);
                this.f88577e = -1L;
            }
        }
        this.f88579g += jF;
        return 0;
    }

    protected long b(long granule) {
        return (granule * 1000000) / ((long) this.f88581i);
    }

    protected long c(long timeUs) {
        return (((long) this.f88581i) * timeUs) / 1000000;
    }

    void d(k2.j output, y trackOutput) {
        this.f88575c = output;
        this.f88574b = trackOutput;
        l(true);
    }

    protected void e(long currentGranule) {
        this.f88579g = currentGranule;
    }

    protected abstract long f(d0 packet);

    final int g(k2.i input, v seekPosition) throws IOException {
        a();
        int i11 = this.f88580h;
        if (i11 == 0) {
            return j(input);
        }
        if (i11 == 1) {
            input.l((int) this.f88578f);
            this.f88580h = 2;
            return 0;
        }
        if (i11 == 2) {
            s0.j(this.f88576d);
            return k(input, seekPosition);
        }
        if (i11 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean h(d0 packet, long position, b setupData) throws IOException;

    protected void l(boolean headerData) {
        if (headerData) {
            this.f88582j = new b();
            this.f88578f = 0L;
            this.f88580h = 0;
        } else {
            this.f88580h = 1;
        }
        this.f88577e = -1L;
        this.f88579g = 0L;
    }

    final void m(long position, long timeUs) {
        this.f88573a.e();
        if (position == 0) {
            l(!this.f88584l);
        } else if (this.f88580h != 0) {
            this.f88577e = c(timeUs);
            ((g) s0.j(this.f88576d)).c(this.f88577e);
            this.f88580h = 2;
        }
    }

    /* JADX INFO: compiled from: StreamReader.java */
    private static final class c implements g {
        private c() {
        }

        @Override // s2.g
        public long a(k2.i input) {
            return -1L;
        }

        @Override // s2.g
        public w b() {
            return new w.b(-9223372036854775807L);
        }

        @Override // s2.g
        public void c(long targetGranule) {
        }
    }
}
