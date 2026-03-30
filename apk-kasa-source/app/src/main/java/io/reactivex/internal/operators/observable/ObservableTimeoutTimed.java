package io.reactivex.internal.operators.observable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableTimeoutTimed<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f79159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ze0.w f79160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ze0.t<? extends T> f79161e;

    static final class TimeoutFallbackObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements ze0.v<T>, io.reactivex.disposables.b, b {
        private static final long serialVersionUID = 3764492702657003550L;
        final ze0.v<? super T> downstream;
        ze0.t<? extends T> fallback;
        final long timeout;
        final TimeUnit unit;
        final w.c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicLong index = new AtomicLong();
        final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();

        TimeoutFallbackObserver(ze0.v<? super T> vVar, long j11, TimeUnit timeUnit, w.c cVar, ze0.t<? extends T> tVar) {
            this.downstream = vVar;
            this.timeout = j11;
            this.unit = timeUnit;
            this.worker = cVar;
            this.fallback = tVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.index.getAndSet(LocationRequestCompat.PASSIVE_INTERVAL) != LocationRequestCompat.PASSIVE_INTERVAL) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.index.getAndSet(LocationRequestCompat.PASSIVE_INTERVAL) == LocationRequestCompat.PASSIVE_INTERVAL) {
                if0.a.r(th2);
                return;
            }
            this.task.dispose();
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        @Override // ze0.v
        public void onNext(T t11) {
            long j11 = this.index.get();
            if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                long j12 = 1 + j11;
                if (this.index.compareAndSet(j11, j12)) {
                    this.task.get().dispose();
                    this.downstream.onNext(t11);
                    startTimeout(j12);
                }
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.b
        public void onTimeout(long j11) {
            if (this.index.compareAndSet(j11, LocationRequestCompat.PASSIVE_INTERVAL)) {
                DisposableHelper.dispose(this.upstream);
                ze0.t<? extends T> tVar = this.fallback;
                this.fallback = null;
                tVar.subscribe(new a(this.downstream, this));
                this.worker.dispose();
            }
        }

        void startTimeout(long j11) {
            this.task.replace(this.worker.c(new c(j11, this), this.timeout, this.unit));
        }
    }

    static final class TimeoutObserver<T> extends AtomicLong implements ze0.v<T>, io.reactivex.disposables.b, b {
        private static final long serialVersionUID = 3764492702657003550L;
        final ze0.v<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final w.c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();

        TimeoutObserver(ze0.v<? super T> vVar, long j11, TimeUnit timeUnit, w.c cVar) {
            this.downstream = vVar;
            this.timeout = j11;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // ze0.v
        public void onComplete() {
            if (getAndSet(LocationRequestCompat.PASSIVE_INTERVAL) != LocationRequestCompat.PASSIVE_INTERVAL) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (getAndSet(LocationRequestCompat.PASSIVE_INTERVAL) == LocationRequestCompat.PASSIVE_INTERVAL) {
                if0.a.r(th2);
                return;
            }
            this.task.dispose();
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        @Override // ze0.v
        public void onNext(T t11) {
            long j11 = get();
            if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                long j12 = 1 + j11;
                if (compareAndSet(j11, j12)) {
                    this.task.get().dispose();
                    this.downstream.onNext(t11);
                    startTimeout(j12);
                }
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.b
        public void onTimeout(long j11) {
            if (compareAndSet(j11, LocationRequestCompat.PASSIVE_INTERVAL)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(new TimeoutException(ExceptionHelper.d(this.timeout, this.unit)));
                this.worker.dispose();
            }
        }

        void startTimeout(long j11) {
            this.task.replace(this.worker.c(new c(j11, this), this.timeout, this.unit));
        }
    }

    static final class a<T> implements ze0.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.b> f79163b;

        a(ze0.v<? super T> vVar, AtomicReference<io.reactivex.disposables.b> atomicReference) {
            this.f79162a = vVar;
            this.f79163b = atomicReference;
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79162a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79162a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79162a.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.replace(this.f79163b, bVar);
        }
    }

    interface b {
        void onTimeout(long j11);
    }

    static final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f79164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f79165b;

        c(long j11, b bVar) {
            this.f79165b = j11;
            this.f79164a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f79164a.onTimeout(this.f79165b);
        }
    }

    public ObservableTimeoutTimed(ze0.q<T> qVar, long j11, TimeUnit timeUnit, ze0.w wVar, ze0.t<? extends T> tVar) {
        super(qVar);
        this.f79158b = j11;
        this.f79159c = timeUnit;
        this.f79160d = wVar;
        this.f79161e = tVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        if (this.f79161e == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(vVar, this.f79158b, this.f79159c, this.f79160d.b());
            vVar.onSubscribe(timeoutObserver);
            timeoutObserver.startTimeout(0L);
            this.f79181a.subscribe(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(vVar, this.f79158b, this.f79159c, this.f79160d.b(), this.f79161e);
        vVar.onSubscribe(timeoutFallbackObserver);
        timeoutFallbackObserver.startTimeout(0L);
        this.f79181a.subscribe(timeoutFallbackObserver);
    }
}
