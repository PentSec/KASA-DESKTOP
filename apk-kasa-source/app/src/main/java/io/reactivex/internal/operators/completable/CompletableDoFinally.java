package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableDoFinally extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.a f78920b;

    static final class DoFinallyObserver extends AtomicInteger implements ze0.c, io.reactivex.disposables.b {
        private static final long serialVersionUID = 4109457741734051389L;
        final ze0.c downstream;
        final df0.a onFinally;
        io.reactivex.disposables.b upstream;

        DoFinallyObserver(ze0.c cVar, df0.a aVar) {
            this.downstream = cVar;
            this.onFinally = aVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // ze0.c
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            runFinally();
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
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

    public CompletableDoFinally(ze0.e eVar, df0.a aVar) {
        this.f78919a = eVar;
        this.f78920b = aVar;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        this.f78919a.a(new DoFinallyObserver(cVar, this.f78920b));
    }
}
