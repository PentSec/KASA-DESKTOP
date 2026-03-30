package io.reactivex.subjects;

import gf0.i;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ze0.q;
import ze0.v;

/* JADX INFO: loaded from: classes4.dex */
public final class UnicastSubject<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.internal.queue.a<T> f79535a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f79538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile boolean f79539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f79540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Throwable f79541g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f79544o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<Runnable> f79537c = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<v<? super T>> f79536b = new AtomicReference<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final AtomicBoolean f79542i = new AtomicBoolean();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final BasicIntQueueDisposable<T> f79543k = new UnicastQueueDisposable();

    final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        UnicastQueueDisposable() {
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
        public void clear() {
            UnicastSubject.this.f79535a.clear();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public void dispose() {
            if (UnicastSubject.this.f79539e) {
                return;
            }
            UnicastSubject.this.f79539e = true;
            UnicastSubject.this.x1();
            UnicastSubject.this.f79536b.lazySet(null);
            if (UnicastSubject.this.f79543k.getAndIncrement() == 0) {
                UnicastSubject.this.f79536b.lazySet(null);
                UnicastSubject unicastSubject = UnicastSubject.this;
                if (unicastSubject.f79544o) {
                    return;
                }
                unicastSubject.f79535a.clear();
            }
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public boolean isDisposed() {
            return UnicastSubject.this.f79539e;
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
        public boolean isEmpty() {
            return UnicastSubject.this.f79535a.isEmpty();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
        public T poll() throws Exception {
            return UnicastSubject.this.f79535a.poll();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.e
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.f79544o = true;
            return 2;
        }
    }

    UnicastSubject(int i11, boolean z11) {
        this.f79535a = new io.reactivex.internal.queue.a<>(ff0.a.f(i11, "capacityHint"));
        this.f79538d = z11;
    }

    public static <T> UnicastSubject<T> w1() {
        return new UnicastSubject<>(q.e(), true);
    }

    void A1(v<? super T> vVar) {
        io.reactivex.internal.queue.a<T> aVar = this.f79535a;
        boolean z11 = !this.f79538d;
        boolean z12 = true;
        int iAddAndGet = 1;
        while (!this.f79539e) {
            boolean z13 = this.f79540f;
            T tPoll = this.f79535a.poll();
            boolean z14 = tPoll == null;
            if (z13) {
                if (z11 && z12) {
                    if (C1(aVar, vVar)) {
                        return;
                    } else {
                        z12 = false;
                    }
                }
                if (z14) {
                    B1(vVar);
                    return;
                }
            }
            if (z14) {
                iAddAndGet = this.f79543k.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                vVar.onNext(tPoll);
            }
        }
        this.f79536b.lazySet(null);
        aVar.clear();
    }

    void B1(v<? super T> vVar) {
        this.f79536b.lazySet(null);
        Throwable th2 = this.f79541g;
        if (th2 != null) {
            vVar.onError(th2);
        } else {
            vVar.onComplete();
        }
    }

    boolean C1(i<T> iVar, v<? super T> vVar) {
        Throwable th2 = this.f79541g;
        if (th2 == null) {
            return false;
        }
        this.f79536b.lazySet(null);
        iVar.clear();
        vVar.onError(th2);
        return true;
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        if (this.f79542i.get() || !this.f79542i.compareAndSet(false, true)) {
            EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), vVar);
            return;
        }
        vVar.onSubscribe(this.f79543k);
        this.f79536b.lazySet(vVar);
        if (this.f79539e) {
            this.f79536b.lazySet(null);
        } else {
            y1();
        }
    }

    @Override // ze0.v
    public void onComplete() {
        if (this.f79540f || this.f79539e) {
            return;
        }
        this.f79540f = true;
        x1();
        y1();
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        ff0.a.e(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79540f || this.f79539e) {
            if0.a.r(th2);
            return;
        }
        this.f79541g = th2;
        this.f79540f = true;
        x1();
        y1();
    }

    @Override // ze0.v
    public void onNext(T t11) {
        ff0.a.e(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79540f || this.f79539e) {
            return;
        }
        this.f79535a.offer(t11);
        y1();
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f79540f || this.f79539e) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.subjects.c
    public boolean t1() {
        return this.f79540f && this.f79541g == null;
    }

    @Override // io.reactivex.subjects.c
    public boolean u1() {
        return this.f79540f && this.f79541g != null;
    }

    void x1() {
        Runnable runnable = this.f79537c.get();
        if (runnable == null || !androidx.lifecycle.c.a(this.f79537c, runnable, null)) {
            return;
        }
        runnable.run();
    }

    void y1() {
        if (this.f79543k.getAndIncrement() != 0) {
            return;
        }
        v<? super T> vVar = this.f79536b.get();
        int iAddAndGet = 1;
        while (vVar == null) {
            iAddAndGet = this.f79543k.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                vVar = this.f79536b.get();
            }
        }
        if (this.f79544o) {
            z1(vVar);
        } else {
            A1(vVar);
        }
    }

    void z1(v<? super T> vVar) {
        io.reactivex.internal.queue.a<T> aVar = this.f79535a;
        int iAddAndGet = 1;
        boolean z11 = !this.f79538d;
        while (!this.f79539e) {
            boolean z12 = this.f79540f;
            if (z11 && z12 && C1(aVar, vVar)) {
                return;
            }
            vVar.onNext(null);
            if (z12) {
                B1(vVar);
                return;
            } else {
                iAddAndGet = this.f79543k.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.f79536b.lazySet(null);
    }
}
