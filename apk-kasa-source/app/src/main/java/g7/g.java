package g7;

import android.os.Looper;
import android.os.Process;
import android.os.Trace;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: TaskRunnable.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final c f76408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private f f76409b;

    public g(@NonNull c cVar, @Nullable f fVar) {
        this.f76408a = cVar;
        this.f76409b = fVar;
    }

    private void a(long j11, long j12) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Task[");
        sb2.append(this.f76408a.getClass().getSimpleName());
        sb2.append("] runnable log:\n    waiting time: ");
        sb2.append(j12);
        sb2.append("ms\n    running time: ");
        sb2.append(jCurrentTimeMillis);
        sb2.append("ms\n    runs on main thread: ");
        sb2.append(Looper.getMainLooper() == Looper.myLooper());
        sb2.append("\n    needsAwait: ");
        sb2.append(this.f76408a.c());
        sb2.append("\n    ThreadId: ");
        sb2.append(Thread.currentThread().getId());
        sb2.append("\n    ThreadName: ");
        sb2.append(Thread.currentThread().getName());
        i7.a.b("TaskRunnable", sb2.toString());
    }

    @Override // java.lang.Runnable
    public void run() {
        Trace.beginSection("TaskRunnable: " + this.f76408a.getClass().getSimpleName());
        Process.setThreadPriority(this.f76408a.f());
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f76408a.n(true);
        this.f76408a.o();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        i7.a.b("TaskRunnable", "Task " + this.f76408a.getClass().getSimpleName() + " begin running");
        this.f76408a.k(true);
        try {
            this.f76408a.run();
        } catch (Exception e11) {
            i7.a.a("TaskRunnable", "Task " + this.f76408a.getClass().getSimpleName() + " run exception." + e11.getMessage(), e11);
            e11.printStackTrace();
        }
        if (this.f76408a.d() && this.f76408a.h()) {
            i7.a.b("TaskRunnable", this.f76408a.getClass().getSimpleName() + " needsCall and runOnMainThread  finish.");
        } else {
            a(jCurrentTimeMillis3, jCurrentTimeMillis2);
            this.f76408a.j(true);
            f fVar = this.f76409b;
            if (fVar != null) {
                fVar.j(this.f76408a);
                this.f76409b.g(this.f76408a);
            }
            i7.a.b("TaskRunnable", this.f76408a.getClass().getSimpleName() + "  finish.");
        }
        Trace.endSection();
    }
}
