package p000do;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MainThreadExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
class e implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f74839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f74840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f74841c;

    e() {
        Looper mainLooper = Looper.getMainLooper();
        this.f74839a = mainLooper;
        this.f74840b = mainLooper.getThread();
        this.f74841c = new Handler(mainLooper);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (Thread.currentThread() == this.f74840b) {
            runnable.run();
        } else {
            this.f74841c.post(runnable);
        }
    }

    public String toString() {
        return "[main thread executor]";
    }
}
