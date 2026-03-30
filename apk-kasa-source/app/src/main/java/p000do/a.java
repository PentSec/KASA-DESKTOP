package p000do;

import com.google.common.util.concurrent.l;
import com.google.common.util.concurrent.n;
import com.google.common.util.concurrent.o;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: Async.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static n f74833a = o.b(Executors.newFixedThreadPool(1));

    public static <T> b<T> a(l<T> lVar) {
        return d.h(lVar);
    }

    public static void b(ExecutorService executorService) {
        f74833a = o.b(executorService);
    }

    public static <T> b<T> c(Callable<T> callable) {
        return d(callable, f74833a);
    }

    public static <T> b<T> d(Callable<T> callable, ExecutorService executorService) {
        return d.h(o.b(executorService).submit((Callable) callable));
    }
}
