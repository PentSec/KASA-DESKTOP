package gi;

import android.util.Log;
import com.tplink.hellotp.util.r;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: TPPCMToG711Encoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f76634f = "a";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f76635g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile boolean f76636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedBlockingQueue<byte[]> f76637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread f76638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f76639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f76640e = new RunnableC0503a();

    /* JADX INFO: renamed from: gi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPPCMToG711Encoder.java */
    class RunnableC0503a implements Runnable {
        RunnableC0503a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: TPPCMToG711Encoder.java */
    public interface b {
        void a(byte[] bArr);
    }

    public a(b bVar) {
        this.f76639d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        while (this.f76636a && !Thread.currentThread().isInterrupted()) {
            try {
                synchronized (f76635g) {
                    if (!this.f76637b.isEmpty()) {
                        byte[] bArrTake = this.f76637b.take();
                        if (bArrTake.length > 0) {
                            this.f76639d.a(fi.a.c(bArrTake, bArrTake.length));
                        }
                    }
                }
            } catch (Exception e11) {
                r.b(f76634f, Log.getStackTraceString(e11));
                return;
            }
        }
    }

    public void c(byte[] bArr) {
        LinkedBlockingQueue<byte[]> linkedBlockingQueue;
        LinkedBlockingQueue<byte[]> linkedBlockingQueue2 = this.f76637b;
        if ((linkedBlockingQueue2 == null || linkedBlockingQueue2.size() <= 20) && this.f76636a && bArr != null && (linkedBlockingQueue = this.f76637b) != null) {
            try {
                linkedBlockingQueue.put(bArr);
            } catch (InterruptedException e11) {
                r.c(f76634f, "Failed to put data", e11);
            }
        }
    }

    public void d() {
        this.f76636a = true;
        this.f76637b = new LinkedBlockingQueue<>();
        Thread thread = new Thread(this.f76640e);
        this.f76638c = thread;
        thread.start();
    }

    public void e() {
        this.f76636a = false;
        this.f76638c.interrupt();
    }
}
