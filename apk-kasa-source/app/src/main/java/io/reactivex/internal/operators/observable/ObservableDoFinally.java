package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableDoFinally<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.a f79110b;

    static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements ze0.v<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final ze0.v<? super T> downstream;
        final df0.a onFinally;

        /* JADX INFO: renamed from: qd, reason: collision with root package name */
        gf0.d<T> f79111qd;
        boolean syncFused;
        io.reactivex.disposables.b upstream;

        DoFinallyObserver(ze0.v<? super T> vVar, df0.a aVar) {
            this.downstream = vVar;
            this.onFinally = aVar;
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
        public void clear() {
            this.f79111qd.clear();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
        public boolean isEmpty() {
            return this.f79111qd.isEmpty();
        }

        @Override // ze0.v
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            runFinally();
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof gf0.d) {
                    this.f79111qd = (gf0.d) bVar;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
        public T poll() throws Exception {
            T tPoll = this.f79111qd.poll();
            if (tPoll == null && this.syncFused) {
                runFinally();
            }
            return tPoll;
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.e
        public int requestFusion(int i11) {
            gf0.d<T> dVar = this.f79111qd;
            if (dVar == null || (i11 & 4) != 0) {
                return 0;
            }
            int iRequestFusion = dVar.requestFusion(i11);
            if (iRequestFusion != 0) {
                this.syncFused = iRequestFusion == 1;
            }
            return iRequestFusion;
        }

        void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    if0.a.r(th2);
                }
            }
        }
    }

    public ObservableDoFinally(ze0.t<T> tVar, df0.a aVar) {
        super(tVar);
        this.f79110b = aVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new DoFinallyObserver(vVar, this.f79110b));
    }
}
