package io.reactivex.internal.operators.observable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableRepeat<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79137b;

    static final class RepeatObserver<T> extends AtomicInteger implements ze0.v<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final ze0.v<? super T> downstream;
        long remaining;

        /* JADX INFO: renamed from: sd, reason: collision with root package name */
        final SequentialDisposable f79138sd;
        final ze0.t<? extends T> source;

        RepeatObserver(ze0.v<? super T> vVar, long j11, SequentialDisposable sequentialDisposable, ze0.t<? extends T> tVar) {
            this.downstream = vVar;
            this.f79138sd = sequentialDisposable;
            this.source = tVar;
            this.remaining = j11;
        }

        @Override // ze0.v
        public void onComplete() {
            long j11 = this.remaining;
            if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                this.remaining = j11 - 1;
            }
            if (j11 != 0) {
                subscribeNext();
            } else {
                this.downstream.onComplete();
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79138sd.replace(bVar);
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f79138sd.isDisposed()) {
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    public ObservableRepeat(ze0.q<T> qVar, long j11) {
        super(qVar);
        this.f79137b = j11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        vVar.onSubscribe(sequentialDisposable);
        long j11 = this.f79137b;
        long j12 = LocationRequestCompat.PASSIVE_INTERVAL;
        if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
            j12 = j11 - 1;
        }
        new RepeatObserver(vVar, j12, sequentialDisposable, this.f79181a).subscribeNext();
    }
}
