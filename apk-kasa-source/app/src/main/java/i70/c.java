package i70;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: UIExecutor.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Executor f77889b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f77890a = new Handler(Looper.getMainLooper());

    public static Executor a() {
        if (f77889b == null) {
            synchronized (c.class) {
                if (f77889b == null) {
                    f77889b = new c();
                }
            }
        }
        return f77889b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f77890a.post(runnable);
    }
}
