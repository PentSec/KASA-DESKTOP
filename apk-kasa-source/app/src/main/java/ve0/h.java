package ve0;

/* JADX INFO: compiled from: PendingPostQueue.java */
/* JADX INFO: loaded from: classes7.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f91451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f91452b;

    h() {
    }

    synchronized void a(g gVar) {
        try {
            if (gVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            g gVar2 = this.f91452b;
            if (gVar2 != null) {
                gVar2.f91450c = gVar;
                this.f91452b = gVar;
            } else {
                if (this.f91451a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f91452b = gVar;
                this.f91451a = gVar;
            }
            notifyAll();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    synchronized g b() {
        g gVar;
        gVar = this.f91451a;
        if (gVar != null) {
            g gVar2 = gVar.f91450c;
            this.f91451a = gVar2;
            if (gVar2 == null) {
                this.f91452b = null;
            }
        }
        return gVar;
    }

    synchronized g c(int i11) throws InterruptedException {
        if (this.f91451a == null) {
            wait(i11);
        }
        return b();
    }
}
