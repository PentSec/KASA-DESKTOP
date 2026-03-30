package q2;

import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.t;
import k2.w;
import k2.x;

/* JADX INFO: compiled from: IndexSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f86881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f86882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f86883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f86884d;

    public b(long durationUs, long dataStartPosition, long dataEndPosition) {
        this.f86884d = durationUs;
        this.f86881a = dataEndPosition;
        t tVar = new t();
        this.f86882b = tVar;
        t tVar2 = new t();
        this.f86883c = tVar2;
        tVar.a(0L);
        tVar2.a(dataStartPosition);
    }

    public boolean a(long timeUs) {
        t tVar = this.f86882b;
        return timeUs - tVar.b(tVar.c() - 1) < 100000;
    }

    public void b(long timeUs, long position) {
        if (a(timeUs)) {
            return;
        }
        this.f86882b.a(timeUs);
        this.f86883c.a(position);
    }

    void c(long durationUs) {
        this.f86884d = durationUs;
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        int iF = s0.f(this.f86882b, timeUs, true, true);
        x xVar = new x(this.f86882b.b(iF), this.f86883c.b(iF));
        if (xVar.f80559a == timeUs || iF == this.f86882b.c() - 1) {
            return new w.a(xVar);
        }
        int i11 = iF + 1;
        return new w.a(xVar, new x(this.f86882b.b(i11), this.f86883c.b(i11)));
    }

    @Override // k2.w
    public boolean e() {
        return true;
    }

    @Override // q2.g
    public long g() {
        return this.f86881a;
    }

    @Override // q2.g
    public long h(long position) {
        return this.f86882b.b(s0.f(this.f86883c, position, true, true));
    }

    @Override // k2.w
    public long i() {
        return this.f86884d;
    }
}
