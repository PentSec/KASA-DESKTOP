package h50;

import android.os.SystemClock;

/* JADX INFO: compiled from: AVSyncRealClock.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f77040a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f77041b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77042c = false;

    @Override // h50.a
    public void a() {
        if (this.f77042c) {
            this.f77042c = false;
            this.f77041b = SystemClock.elapsedRealtimeNanos();
        }
    }

    @Override // h50.a
    public long b() {
        return this.f77040a / 1000;
    }

    @Override // h50.a
    public void c(long ptsUs) {
        if (ptsUs > 0) {
            this.f77040a = ptsUs * 1000;
            this.f77041b = SystemClock.elapsedRealtimeNanos();
        }
    }

    @Override // h50.a
    public boolean d() {
        return this.f77040a == -1;
    }

    @Override // h50.a
    public long g() {
        if (d()) {
            return -1L;
        }
        return this.f77042c ? this.f77040a / 1000 : ((SystemClock.elapsedRealtimeNanos() - this.f77041b) + this.f77040a) / 1000;
    }

    @Override // h50.a
    public void pause() {
        if (this.f77042c) {
            return;
        }
        this.f77042c = true;
        this.f77040a += SystemClock.elapsedRealtimeNanos() - this.f77041b;
    }

    @Override // h50.a
    public void reset() {
        this.f77040a = -1L;
        this.f77041b = -1L;
        this.f77042c = false;
    }
}
