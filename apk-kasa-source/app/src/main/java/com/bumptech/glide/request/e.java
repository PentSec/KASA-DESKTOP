package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import o0.k;
import r0.j;

/* JADX INFO: compiled from: RequestFutureTarget.java */
/* JADX INFO: loaded from: classes.dex */
public class e<R> implements c<R>, f<R> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f3191p = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    private R f3196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    private d f3197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("this")
    private boolean f3198g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @GuardedBy("this")
    private boolean f3199i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("this")
    private boolean f3200k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    private GlideException f3201o;

    /* JADX INFO: compiled from: RequestFutureTarget.java */
    @VisibleForTesting
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j11) throws InterruptedException {
            obj.wait(j11);
        }
    }

    public e(int i11, int i12) {
        this(i11, i12, true, f3191p);
    }

    private synchronized R l(Long l11) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f3194c && !isDone()) {
            j.a();
        }
        if (this.f3198g) {
            throw new CancellationException();
        }
        if (this.f3200k) {
            throw new ExecutionException(this.f3201o);
        }
        if (this.f3199i) {
            return this.f3196e;
        }
        if (l11 == null) {
            this.f3195d.b(this, 0L);
        } else if (l11.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l11.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                this.f3195d.b(this, jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.f3200k) {
            throw new ExecutionException(this.f3201o);
        }
        if (this.f3198g) {
            throw new CancellationException();
        }
        if (!this.f3199i) {
            throw new TimeoutException();
        }
        return this.f3196e;
    }

    @Override // com.bumptech.glide.request.f
    public synchronized boolean a(R r11, Object obj, k<R> kVar, DataSource dataSource, boolean z11) {
        this.f3199i = true;
        this.f3196e = r11;
        this.f3195d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f3198g = true;
            this.f3195d.a(this);
            d dVar = null;
            if (z11) {
                d dVar2 = this.f3197f;
                this.f3197f = null;
                dVar = dVar2;
            }
            if (dVar != null) {
                dVar.clear();
            }
            return true;
        }
    }

    @Override // o0.k
    public void g(@NonNull o0.j jVar) {
        jVar.d(this.f3192a, this.f3193b);
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return l(null);
        } catch (TimeoutException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // o0.k
    @Nullable
    public synchronized d getRequest() {
        return this.f3197f;
    }

    @Override // o0.k
    public synchronized void h(@NonNull R r11, @Nullable p0.d<? super R> dVar) {
    }

    @Override // o0.k
    public synchronized void i(@Nullable d dVar) {
        this.f3197f = dVar;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f3198g;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f3198g     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.f3199i     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.f3200k     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            monitor-exit(r1)
            return r0
        L13:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.e.isDone():boolean");
    }

    @Override // com.bumptech.glide.request.f
    public synchronized boolean j(@Nullable GlideException glideException, Object obj, k<R> kVar, boolean z11) {
        this.f3200k = true;
        this.f3201o = glideException;
        this.f3195d.a(this);
        return false;
    }

    @Override // o0.k
    public synchronized void k(@Nullable Drawable drawable) {
    }

    e(int i11, int i12, boolean z11, a aVar) {
        this.f3192a = i11;
        this.f3193b = i12;
        this.f3194c = z11;
        this.f3195d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return l(Long.valueOf(timeUnit.toMillis(j11)));
    }

    @Override // l0.f
    public void onDestroy() {
    }

    @Override // l0.f
    public void onStart() {
    }

    @Override // l0.f
    public void onStop() {
    }

    @Override // o0.k
    public void b(@Nullable Drawable drawable) {
    }

    @Override // o0.k
    public void d(@NonNull o0.j jVar) {
    }

    @Override // o0.k
    public void e(@Nullable Drawable drawable) {
    }
}
