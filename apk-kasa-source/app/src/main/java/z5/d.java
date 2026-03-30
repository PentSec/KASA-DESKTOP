package z5;

import com.mchange.v2.util.ResourceClosedException;
import i6.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: ThreadPerTaskAsynchronousRunner.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements z5.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final g f93575i = i6.d.e(d.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f93576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f93577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinkedList f93578c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f93579d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f93580e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f93581f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Thread f93582g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Timer f93583h;

    /* JADX INFO: compiled from: ThreadPerTaskAsynchronousRunner.java */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.this.f();
        }
    }

    /* JADX INFO: compiled from: ThreadPerTaskAsynchronousRunner.java */
    class b extends Thread {
        b() {
            super("Dispatch-Thread-for-" + d.this);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                while (true) {
                    try {
                        if (!d.this.f93578c.isEmpty()) {
                            int size = d.this.f93579d.size();
                            d dVar = d.this;
                            if (size != dVar.f93576a) {
                                c cVar = d.this.new c((Runnable) dVar.f93578c.remove(0));
                                cVar.start();
                                d.this.f93579d.add(cVar);
                            }
                        }
                        d.this.wait();
                    } catch (InterruptedException unused) {
                        if (d.this.f93581f) {
                            g gVar = d.f93575i;
                            i6.c cVar2 = i6.c.f77867l;
                            if (gVar.f(cVar2)) {
                                gVar.h(cVar2, getName() + " unexpectedly interrupted! Shutting down!");
                            }
                            d.this.close(false);
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ThreadPerTaskAsynchronousRunner.java */
    class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f93586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f93587b;

        /* JADX INFO: compiled from: ThreadPerTaskAsynchronousRunner.java */
        class a extends TimerTask {
            a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                c.this.interrupt();
            }
        }

        c(Runnable runnable) {
            super("Task-Thread-for-" + d.this);
            this.f93587b = false;
            this.f93586a = runnable;
        }

        Runnable a() {
            return this.f93586a;
        }

        synchronized boolean b() {
            return this.f93587b;
        }

        synchronized void c() {
            this.f93587b = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (d.this.h()) {
                    a aVar = new a();
                    d dVar = d.this;
                    dVar.f93583h.schedule(aVar, dVar.f93577b);
                }
                this.f93586a.run();
            } finally {
                d.this.e(this);
            }
        }
    }

    public d(int i11, long j11) {
        this.f93576a = i11;
        this.f93577b = j11;
        if (h()) {
            this.f93583h = new Timer(true);
            long j12 = j11 * 3;
            this.f93583h.schedule(new a(), j12, j12);
        }
        this.f93582g.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e(c cVar) {
        if (!cVar.b()) {
            this.f93579d.remove(cVar);
            cVar.c();
            notifyAll();
            if (!this.f93581f && this.f93578c.isEmpty() && this.f93579d.isEmpty()) {
                g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        if (this.f93580e == null) {
            if (this.f93579d.size() == this.f93576a) {
                this.f93580e = (ArrayList) this.f93579d.clone();
            }
        } else if (this.f93579d.size() < this.f93576a) {
            this.f93580e = null;
        } else if (this.f93580e.equals(this.f93579d)) {
            if (f93575i.f(i6.c.f77867l)) {
                StringBuffer stringBuffer = new StringBuffer(1024);
                stringBuffer.append("APPARENT DEADLOCK! (");
                stringBuffer.append(this);
                stringBuffer.append(") Deadlocked threads (unresponsive to interrupt()) are being set aside as hopeless and up to ");
                stringBuffer.append(this.f93576a);
                stringBuffer.append(" may now be spawned for new tasks. If tasks continue to deadlock, you may run out of memory. Deadlocked task list: ");
                int size = this.f93580e.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (i11 != 0) {
                        stringBuffer.append(", ");
                    }
                    stringBuffer.append(((c) this.f93580e.get(i11)).a());
                }
                f93575i.h(i6.c.f77867l, stringBuffer.toString());
            }
            int size2 = this.f93580e.size();
            for (int i12 = 0; i12 < size2; i12++) {
                e((c) this.f93580e.get(i12));
            }
            this.f93580e = null;
        } else {
            this.f93580e = (ArrayList) this.f93579d.clone();
        }
    }

    private void g() {
        Timer timer = this.f93583h;
        if (timer != null) {
            timer.cancel();
            this.f93583h = null;
        }
        this.f93582g.interrupt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        return this.f93577b > 0;
    }

    @Override // z5.a
    public synchronized void a(Runnable runnable) {
        if (!this.f93581f) {
            throw new ResourceClosedException("Attempted to use a ThreadPerTaskAsynchronousRunner in a closed or broken state.");
        }
        this.f93578c.add(runnable);
        notifyAll();
    }

    @Override // z5.a
    public void close() {
        close(true);
    }

    @Override // z5.a
    public synchronized void close(boolean z11) {
        if (this.f93581f) {
            this.f93581f = false;
            if (z11) {
                this.f93578c.clear();
                Iterator it = this.f93579d.iterator();
                while (it.hasNext()) {
                    ((Thread) it.next()).interrupt();
                }
                g();
            }
        }
    }
}
