package r2;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;

/* JADX INFO: compiled from: TrackFragment.java */
/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f87580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f87581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f87582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f87583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87585f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f87592m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public p f87594o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f87596q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f87597r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f87598s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f87586g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f87587h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f87588i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f87589j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f87590k = new long[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean[] f87591l = new boolean[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean[] f87593n = new boolean[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d0 f87595p = new d0();

    public void a(d0 source) {
        source.j(this.f87595p.d(), 0, this.f87595p.f());
        this.f87595p.P(0);
        this.f87596q = false;
    }

    public void b(k2.i input) throws IOException {
        input.readFully(this.f87595p.d(), 0, this.f87595p.f());
        this.f87595p.P(0);
        this.f87596q = false;
    }

    public long c(int index) {
        return this.f87590k[index] + ((long) this.f87589j[index]);
    }

    public void d(int length) {
        this.f87595p.L(length);
        this.f87592m = true;
        this.f87596q = true;
    }

    public void e(int trunCount, int sampleCount) {
        this.f87584e = trunCount;
        this.f87585f = sampleCount;
        if (this.f87587h.length < trunCount) {
            this.f87586g = new long[trunCount];
            this.f87587h = new int[trunCount];
        }
        if (this.f87588i.length < sampleCount) {
            int i11 = (sampleCount * BR.listener) / 100;
            this.f87588i = new int[i11];
            this.f87589j = new int[i11];
            this.f87590k = new long[i11];
            this.f87591l = new boolean[i11];
            this.f87593n = new boolean[i11];
        }
    }

    public void f() {
        this.f87584e = 0;
        this.f87597r = 0L;
        this.f87598s = false;
        this.f87592m = false;
        this.f87596q = false;
        this.f87594o = null;
    }

    public boolean g(int index) {
        return this.f87592m && this.f87593n[index];
    }
}
