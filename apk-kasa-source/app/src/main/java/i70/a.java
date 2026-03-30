package i70;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: CommonExecutor.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Executor f77885b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f77886a = Executors.newCachedThreadPool();

    public static Executor a() {
        if (f77885b == null) {
            synchronized (a.class) {
                if (f77885b == null) {
                    f77885b = new a();
                }
            }
        }
        return f77885b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f77886a.execute(runnable);
    }
}
