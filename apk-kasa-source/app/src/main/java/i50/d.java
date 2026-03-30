package i50;

/* JADX INFO: compiled from: SuspendedThread.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f77842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f77843b;

    public d(Runnable target, String name) {
        super(target, name);
        this.f77842a = new Object();
        this.f77843b = false;
    }

    private void b() throws InterruptedException {
        synchronized (this.f77842a) {
            this.f77842a.wait();
        }
    }

    protected void a() throws InterruptedException {
        if (this.f77843b) {
            b();
        }
    }

    public void c() {
        this.f77843b = true;
    }

    public void d() {
        this.f77843b = false;
        synchronized (this.f77842a) {
            this.f77842a.notifyAll();
        }
    }
}
