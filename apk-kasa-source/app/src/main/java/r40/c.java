package r40;

import java.math.BigDecimal;

/* JADX INFO: compiled from: NetworkSpeedDisplayThread.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f87647b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f87646a = new b[1];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87648c = 0;

    public c() {
        Thread thread = new Thread(this);
        this.f87647b = thread;
        thread.start();
    }

    public void a(int dataLength) {
        this.f87648c += dataLength;
    }

    public void b() {
        this.f87647b.interrupt();
        this.f87646a[0] = null;
    }

    public void c(b networkSpeedCallback) {
        this.f87646a[0] = networkSpeedCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i11 = 0;
        while (!this.f87647b.isInterrupted()) {
            try {
                Thread.sleep(1000L);
                float fFloatValue = BigDecimal.valueOf((this.f87648c - i11) / 1024.0f).setScale(1, 4).floatValue();
                i11 = this.f87648c;
                b bVar = this.f87646a[0];
                if (bVar != null) {
                    bVar.A(fFloatValue);
                }
            } catch (InterruptedException unused) {
            }
        }
    }
}
