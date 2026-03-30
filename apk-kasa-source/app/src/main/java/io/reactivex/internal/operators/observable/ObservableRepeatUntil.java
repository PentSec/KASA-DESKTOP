package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableRepeatUntil<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.e f79139b;

    static final class RepeatUntilObserver<T> extends AtomicInteger implements ze0.v<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final ze0.v<? super T> downstream;
        final ze0.t<? extends T> source;
        final df0.e stop;
        final SequentialDisposable upstream;

        RepeatUntilObserver(ze0.v<? super T> vVar, df0.e eVar, SequentialDisposable sequentialDisposable, ze0.t<? extends T> tVar) {
            this.downstream = vVar;
            this.upstream = sequentialDisposable;
            this.source = tVar;
            this.stop = eVar;
        }

        @Override // ze0.v
        public void onComplete() {
            try {
                if (this.stop.a()) {
                    this.downstream.onComplete();
                } else {
                    subscribeNext();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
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
            this.upstream.replace(bVar);
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }
    }

    public ObservableRepeatUntil(ze0.q<T> qVar, df0.e eVar) {
        super(qVar);
        this.f79139b = eVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        vVar.onSubscribe(sequentialDisposable);
        new RepeatUntilObserver(vVar, this.f79139b, sequentialDisposable, this.f79181a).subscribeNext();
    }
}
