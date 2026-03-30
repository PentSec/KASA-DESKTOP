package ed0;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: PendingIntentRequestCodeGenerator.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f75140a = new AtomicInteger(100);

    public static int a() {
        return f75140a.incrementAndGet();
    }
}
