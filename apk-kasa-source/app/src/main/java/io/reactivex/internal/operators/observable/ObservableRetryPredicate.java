package io.reactivex.internal.operators.observable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableRetryPredicate<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.n<? super Throwable> f79141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f79142c;

    static final class RepeatObserver<T> extends AtomicInteger implements ze0.v<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final ze0.v<? super T> downstream;
        final df0.n<? super Throwable> predicate;
        long remaining;
        final ze0.t<? extends T> source;
        final SequentialDisposable upstream;

        RepeatObserver(ze0.v<? super T> vVar, long j11, df0.n<? super Throwable> nVar, SequentialDisposable sequentialDisposable, ze0.t<? extends T> tVar) {
            this.downstream = vVar;
            this.upstream = sequentialDisposable;
            this.source = tVar;
            this.predicate = nVar;
            this.remaining = j11;
        }

        @Override // ze0.v
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            long j11 = this.remaining;
            if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                this.remaining = j11 - 1;
            }
            if (j11 == 0) {
                this.downstream.onError(th2);
                return;
            }
            try {
                if (this.predicate.test(th2)) {
                    subscribeNext();
                } else {
                    this.downstream.onError(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.upstream.replace(bVar);
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.upstream.isDisposed()) {
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    public ObservableRetryPredicate(ze0.q<T> qVar, long j11, df0.n<? super Throwable> nVar) {
        super(qVar);
        this.f79141b = nVar;
        this.f79142c = j11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        vVar.onSubscribe(sequentialDisposable);
        new RepeatObserver(vVar, this.f79142c, this.f79141b, sequentialDisposable, this.f79181a).subscribeNext();
    }
}
