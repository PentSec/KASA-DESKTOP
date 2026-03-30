package g7;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TaskDispatcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Context f76396k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f76397l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f76398a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private CountDownLatch f76403f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Future<?>> f76399b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Class<? extends c>> f76400c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<c> f76401d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile List<c> f76402e = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f76404g = new AtomicInteger();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c> f76405h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile List<Class<? extends c>> f76406i = new ArrayList(100);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HashMap<Class<? extends c>, ArrayList<c>> f76407j = new HashMap<>();

    private f() {
    }

    private void c(@NonNull c cVar) {
        List<Class<? extends c>> listA = cVar.a();
        if (listA == null || listA.isEmpty()) {
            return;
        }
        for (Class<? extends c> cls : listA) {
            ArrayList<c> arrayList = this.f76407j.get(cls);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f76407j.put(cls, arrayList);
            }
            arrayList.add(cVar);
            if (this.f76406i.contains(cls)) {
                cVar.i();
            }
        }
    }

    private void d() {
        this.f76398a = System.currentTimeMillis();
        for (c cVar : this.f76402e) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            new g(cVar, this).run();
            i7.a.b("TaskDispatcher", "Real main task[" + cVar.getClass().getSimpleName() + "] cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " millis.");
        }
        i7.a.b("TaskDispatcher", "All main task cost " + (System.currentTimeMillis() - this.f76398a) + "ms.");
    }

    public static void e(@NonNull Context context) {
        f76396k = context;
        f76397l = true;
    }

    private boolean f(@NonNull c cVar) {
        return cVar.c() && !cVar.h();
    }

    public static f h() {
        return new f();
    }

    private void i() {
        i7.a.b("TaskDispatcher", "needsAWait tasks size: " + this.f76404g.get());
        for (Class<? extends c> cls : this.f76407j.keySet()) {
            ArrayList<c> arrayList = this.f76407j.get(cls);
            if (arrayList != null) {
                i7.a.b("TaskDispatcher", "Task [" + cls.getSimpleName() + "] is depended by the following " + arrayList.size() + " tasks:");
                Iterator<c> it = arrayList.iterator();
                while (it.hasNext()) {
                    i7.a.b("TaskDispatcher", "    -- task " + it.next().getClass().getSimpleName());
                }
            }
        }
    }

    private void k() {
        for (c cVar : this.f76401d) {
            l(cVar);
            cVar.l(true);
        }
    }

    private void l(final c cVar) {
        if (!cVar.h()) {
            this.f76399b.add(cVar.g().submit(new g(cVar, this)));
        } else {
            this.f76402e.add(cVar);
            if (cVar.d()) {
                cVar.m(new d() { // from class: g7.e
                });
            }
        }
    }

    public f a(@Nullable c cVar) {
        if (cVar != null) {
            c(cVar);
            this.f76401d.add(cVar);
            this.f76400c.add((Class<? extends c>) cVar.getClass());
            if (f(cVar)) {
                this.f76405h.add(cVar);
                this.f76404g.getAndIncrement();
            }
        }
        return this;
    }

    @UiThread
    public void b() {
        try {
            if (this.f76404g.get() > 0) {
                if (this.f76403f == null) {
                    throw new RuntimeException("You have to call start() before call await()");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!this.f76403f.await(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)) {
                    i7.a.b("TaskDispatcher", "CountdownLatch timeout.");
                    return;
                }
                i7.a.b("TaskDispatcher", "CountdownLatch reached zero successfully. Await time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
            }
        } catch (InterruptedException e11) {
            i7.a.a("TaskDispatcher", "TaskDispatcher await interrupted.", e11);
        }
    }

    public void g(c cVar) {
        if (f(cVar)) {
            this.f76406i.add((Class<? extends c>) cVar.getClass());
            this.f76405h.remove(cVar);
            CountDownLatch countDownLatch = this.f76403f;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            this.f76404g.getAndDecrement();
        }
    }

    public void j(c cVar) {
        ArrayList<c> arrayList = this.f76407j.get(cVar.getClass());
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<c> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().i();
        }
    }

    @UiThread
    public void m() {
        this.f76398a = System.currentTimeMillis();
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("must be called from UiThread");
        }
        i7.a.b("TaskDispatcher", "Beginning -------- All tasks begin!!!!!!");
        if (this.f76401d.size() > 0) {
            i();
            this.f76401d = h7.b.c(this.f76401d, this.f76400c);
            this.f76403f = new CountDownLatch(this.f76404g.get());
            k();
            d();
            i7.a.b("TaskDispatcher", "sendAndExecuteAsyncTasks and executeTaskMain cost " + (System.currentTimeMillis() - this.f76398a) + "ms");
        }
    }
}
