package ve0;

import android.util.Log;

/* JADX INFO: compiled from: BackgroundPoster.java */
/* JADX INFO: loaded from: classes7.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f91402a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f91403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f91404c;

    b(c cVar) {
        this.f91403b = cVar;
    }

    public void a(l lVar, Object obj) {
        g gVarA = g.a(lVar, obj);
        synchronized (this) {
            this.f91402a.a(gVarA);
            if (!this.f91404c) {
                this.f91404c = true;
                this.f91403b.c().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVarC;
        while (true) {
            try {
                gVarC = this.f91402a.c(1000);
            } catch (InterruptedException e11) {
                Log.w("Event", Thread.currentThread().getName() + " was interruppted", e11);
                return;
            } finally {
                this.f91404c = false;
            }
            if (gVarC == null) {
                synchronized (this) {
                    gVarC = this.f91402a.b();
                    if (gVarC == null) {
                        return;
                    }
                    this.f91404c = false;
                }
            }
            this.f91403b.e(gVarC);
        }
    }
}
