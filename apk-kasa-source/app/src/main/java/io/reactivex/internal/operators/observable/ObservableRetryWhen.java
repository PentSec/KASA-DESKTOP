package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableRetryWhen<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super ze0.q<Throwable>, ? extends ze0.t<?>> f79143b;

    static final class RepeatWhenObserver<T> extends AtomicInteger implements ze0.v<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 802743776666017014L;
        volatile boolean active;
        final ze0.v<? super T> downstream;
        final io.reactivex.subjects.c<Throwable> signaller;
        final ze0.t<T> source;
        final AtomicInteger wip = new AtomicInteger();
        final AtomicThrowable error = new AtomicThrowable();
        final RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();
        final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();

        final class InnerRepeatObserver extends AtomicReference<io.reactivex.disposables.b> implements ze0.v<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            InnerRepeatObserver() {
            }

            @Override // ze0.v
            public void onComplete() {
                RepeatWhenObserver.this.innerComplete();
            }

            @Override // ze0.v
            public void onError(Throwable th2) {
                RepeatWhenObserver.this.innerError(th2);
            }

            @Override // ze0.v
            public void onNext(Object obj) {
                RepeatWhenObserver.this.innerNext();
            }

            @Override // ze0.v
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        RepeatWhenObserver(ze0.v<? super T> vVar, io.reactivex.subjects.c<Throwable> cVar, ze0.t<T> tVar) {
            this.downstream = vVar;
            this.signaller = cVar;
            this.source = tVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.inner);
        }

        void innerComplete() {
            DisposableHelper.dispose(this.upstream);
            io.reactivex.internal.util.e.b(this.downstream, this, this.error);
        }

        void innerError(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            io.reactivex.internal.util.e.d(this.downstream, th2, this, this.error);
        }

        void innerNext() {
            subscribeNext();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // ze0.v
        public void onComplete() {
            DisposableHelper.dispose(this.inner);
            io.reactivex.internal.util.e.b(this.downstream, this, this.error);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            DisposableHelper.replace(this.upstream, null);
            this.active = false;
            this.signaller.onNext(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            io.reactivex.internal.util.e.f(this.downstream, t11, this, this.error);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.replace(this.upstream, bVar);
        }

        void subscribeNext() {
            if (this.wip.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.active) {
                        this.active = true;
                        this.source.subscribe(this);
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    public ObservableRetryWhen(ze0.t<T> tVar, df0.l<? super ze0.q<Throwable>, ? extends ze0.t<?>> lVar) {
        super(tVar);
        this.f79143b = lVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        io.reactivex.subjects.c<T> cVarV1 = PublishSubject.x1().v1();
        try {
            ze0.t tVar = (ze0.t) ff0.a.e(this.f79143b.apply(cVarV1), "The handler returned a null ObservableSource");
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(vVar, cVarV1, this.f79181a);
            vVar.onSubscribe(repeatWhenObserver);
            tVar.subscribe(repeatWhenObserver.inner);
            repeatWhenObserver.subscribeNext();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, vVar);
        }
    }
}
