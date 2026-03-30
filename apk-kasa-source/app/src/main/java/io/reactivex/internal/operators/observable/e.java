package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import ze0.w;

/* JADX INFO: compiled from: ObservableDelay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f79226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ze0.w f79227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f79228e;

    /* JADX INFO: compiled from: ObservableDelay.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f79230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f79231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final w.c f79232d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f79233e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.b f79234f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelay.java */
        final class RunnableC0545a implements Runnable {
            RunnableC0545a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f79229a.onComplete();
                } finally {
                    a.this.f79232d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f79236a;

            b(Throwable th2) {
                this.f79236a = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f79229a.onError(this.f79236a);
                } finally {
                    a.this.f79232d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        final class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final T f79238a;

            c(T t11) {
                this.f79238a = t11;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f79229a.onNext(this.f79238a);
            }
        }

        a(ze0.v<? super T> vVar, long j11, TimeUnit timeUnit, w.c cVar, boolean z11) {
            this.f79229a = vVar;
            this.f79230b = j11;
            this.f79231c = timeUnit;
            this.f79232d = cVar;
            this.f79233e = z11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79234f.dispose();
            this.f79232d.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79232d.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79232d.c(new RunnableC0545a(), this.f79230b, this.f79231c);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79232d.c(new b(th2), this.f79233e ? this.f79230b : 0L, this.f79231c);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79232d.c(new c(t11), this.f79230b, this.f79231c);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79234f, bVar)) {
                this.f79234f = bVar;
                this.f79229a.onSubscribe(this);
            }
        }
    }

    public e(ze0.t<T> tVar, long j11, TimeUnit timeUnit, ze0.w wVar, boolean z11) {
        super(tVar);
        this.f79225b = j11;
        this.f79226c = timeUnit;
        this.f79227d = wVar;
        this.f79228e = z11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(this.f79228e ? vVar : new io.reactivex.observers.d(vVar), this.f79225b, this.f79226c, this.f79227d.b(), this.f79228e));
    }
}
