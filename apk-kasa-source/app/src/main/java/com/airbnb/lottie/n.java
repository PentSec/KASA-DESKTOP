package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: classes.dex */
public class n<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f2525e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<i<T>> f2526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<i<Throwable>> f2527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f2528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private volatile m<T> f2529d;

    /* JADX INFO: compiled from: LottieTask.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (n.this.f2529d == null) {
                return;
            }
            m mVar = n.this.f2529d;
            if (mVar.b() != null) {
                n.this.i(mVar.b());
            } else {
                n.this.g(mVar.a());
            }
        }
    }

    /* JADX INFO: compiled from: LottieTask.java */
    private class b extends FutureTask<m<T>> {
        b(Callable<m<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                n.this.l(get());
            } catch (InterruptedException | ExecutionException e11) {
                n.this.l(new m(e11));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public n(Callable<m<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.f2527b);
        if (arrayList.isEmpty()) {
            n.f.d("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((i) it.next()).onResult(th2);
        }
    }

    private void h() {
        this.f2528c.post(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i(T t11) {
        Iterator it = new ArrayList(this.f2526a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onResult(t11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(@Nullable m<T> mVar) {
        if (this.f2529d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f2529d = mVar;
        h();
    }

    public synchronized n<T> e(i<Throwable> iVar) {
        if (this.f2529d != null && this.f2529d.a() != null) {
            iVar.onResult(this.f2529d.a());
        }
        this.f2527b.add(iVar);
        return this;
    }

    public synchronized n<T> f(i<T> iVar) {
        if (this.f2529d != null && this.f2529d.b() != null) {
            iVar.onResult(this.f2529d.b());
        }
        this.f2526a.add(iVar);
        return this;
    }

    public synchronized n<T> j(i<Throwable> iVar) {
        this.f2527b.remove(iVar);
        return this;
    }

    public synchronized n<T> k(i<T> iVar) {
        this.f2526a.remove(iVar);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    n(Callable<m<T>> callable, boolean z11) {
        this.f2526a = new LinkedHashSet(1);
        this.f2527b = new LinkedHashSet(1);
        this.f2528c = new Handler(Looper.getMainLooper());
        this.f2529d = null;
        if (!z11) {
            f2525e.execute(new b(callable));
            return;
        }
        try {
            l(callable.call());
        } catch (Throwable th2) {
            l(new m<>(th2));
        }
    }
}
