package i70;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: DownloadExecutor.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Executor f77887b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f77888a = Executors.newFixedThreadPool(2);

    public static Executor a() {
        if (f77887b == null) {
            synchronized (b.class) {
                if (f77887b == null) {
                    f77887b = new b();
                }
            }
        }
        return f77887b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f77888a.execute(runnable);
    }
}
