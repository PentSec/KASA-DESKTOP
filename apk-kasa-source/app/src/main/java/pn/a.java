package pn;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ActivityRequestCodeGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f86729a = new AtomicInteger(100);

    public static int a() {
        return f86729a.incrementAndGet();
    }
}
