package z5;

import com.mchange.v2.util.ResourceClosedException;
import i6.g;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: CarefulRunnableQueue.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements c, z5.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f93567f = i6.d.e(b.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f93568a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f93569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f93570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f93571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f93572e;

    /* JADX INFO: compiled from: CarefulRunnableQueue.java */
    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f93573a;

        a() {
            super("CarefulRunnableQueue.TaskThread");
            this.f93573a = false;
        }

        private synchronized boolean b() {
            return this.f93573a;
        }

        public synchronized void a() {
            this.f93573a = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!b()) {
                try {
                    try {
                        b.this.j();
                        try {
                            b.this.k().run();
                        } catch (Exception e11) {
                            if (b.f93567f.f(i6.c.f77867l)) {
                                b.f93567f.i(i6.c.f77867l, getClass().getName() + " -- Unexpected exception in task!", e11);
                            }
                        }
                    } catch (InterruptedException unused) {
                        if (b.this.f93570c) {
                            b.this.close(false);
                            if (b.f93567f.f(i6.c.f77864i)) {
                                b.f93567f.info(toString() + " interrupted. Shutting down after current tasks have completed.");
                            }
                        } else {
                            b.f93567f.info(toString() + " received interrupt. IGNORING.");
                        }
                    }
                } catch (Throwable th2) {
                    synchronized (b.this) {
                        b bVar = b.this;
                        bVar.f93572e = Collections.unmodifiableList(bVar.f93568a);
                        b.this.f93568a = null;
                        b.this.f93569b = null;
                        b.this.notifyAll();
                        throw th2;
                    }
                }
            }
            synchronized (b.this) {
                b bVar2 = b.this;
                bVar2.f93572e = Collections.unmodifiableList(bVar2.f93568a);
                b.this.f93568a = null;
                b.this.f93569b = null;
                b.this.notifyAll();
            }
        }
    }

    public b(boolean z11, boolean z12) {
        a aVar = new a();
        this.f93569b = aVar;
        this.f93571d = false;
        this.f93572e = null;
        this.f93570c = z12;
        aVar.setDaemon(z11);
        this.f93569b.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j() throws InterruptedException {
        while (this.f93568a.size() == 0) {
            if (this.f93571d) {
                this.f93569b.a();
                this.f93569b.interrupt();
            }
            wait();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Runnable k() {
        Runnable runnable;
        runnable = (Runnable) this.f93568a.get(0);
        this.f93568a.remove(0);
        return runnable;
    }

    @Override // z5.a
    public synchronized void a(Runnable runnable) {
        try {
            if (this.f93571d) {
                throw new ResourceClosedException("Attempted to post a task to a closing CarefulRunnableQueue.");
            }
            this.f93568a.add(runnable);
            notifyAll();
        } catch (NullPointerException e11) {
            g gVar = f93567f;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "NullPointerException while posting Runnable.", e11);
            }
            if (this.f93568a != null) {
                throw e11;
            }
            throw new ResourceClosedException("Attempted to post a task to a CarefulRunnableQueue which has been closed, or whose TaskThread has been interrupted.");
        }
    }

    @Override // z5.a
    public synchronized void close(boolean z11) {
        if (z11) {
            this.f93569b.a();
            this.f93569b.interrupt();
        } else {
            this.f93571d = true;
        }
    }

    @Override // z5.a
    public synchronized void close() {
        close(true);
    }
}
