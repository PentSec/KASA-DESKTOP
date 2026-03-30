package g7;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Task.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f76389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f76390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f76391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f76392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CountDownLatch f76393e;

    public c() {
        List<Class<? extends c>> listA = a();
        this.f76393e = new CountDownLatch(listA != null ? listA.size() : 0);
    }

    @Nullable
    public List<Class<? extends c>> a() {
        return null;
    }

    public boolean b() {
        return this.f76392d;
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public int f() {
        return 10;
    }

    @NonNull
    public ExecutorService g() {
        return a.b();
    }

    public boolean h() {
        return false;
    }

    public void i() {
        this.f76393e.countDown();
        i7.a.b("Task", "Task " + getClass().getSimpleName() + " is called satisfy. Rest depends: " + this.f76393e.getCount());
    }

    public void j(boolean z11) {
        this.f76391c = z11;
    }

    public void k(boolean z11) {
        this.f76390b = z11;
    }

    public void l(boolean z11) {
        this.f76392d = z11;
    }

    public void n(boolean z11) {
        this.f76389a = z11;
    }

    public void o() {
        try {
            this.f76393e.await();
            i7.a.b("Task", "Task " + getClass().getSimpleName() + " waitToSatisfy done.");
        } catch (InterruptedException e11) {
            i7.a.b("Task", "Task " + getClass().getSimpleName() + " waitToSatisfy interrupted.");
            e11.printStackTrace();
        }
    }

    public void m(@Nullable d dVar) {
    }
}
