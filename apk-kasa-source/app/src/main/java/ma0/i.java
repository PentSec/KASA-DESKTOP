package ma0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: UDTThreadFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class i implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f82682a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static i f82683b = null;

    public static synchronized i a() {
        if (f82683b == null) {
            f82683b = new i();
        }
        return f82683b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r11) {
        Thread thread = new Thread(r11);
        thread.setName("UDT-Thread-" + f82682a.incrementAndGet());
        return thread;
    }
}
