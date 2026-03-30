package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import ze0.b0;
import ze0.h;
import ze0.z;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleToFlowable<T> extends h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b0<? extends T> f79365b;

    static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements z<T> {
        private static final long serialVersionUID = 187782011903685568L;
        io.reactivex.disposables.b upstream;

        SingleToFlowableObserver(uk0.b<? super T> bVar) {
            super(bVar);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // ze0.z
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.z
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // ze0.z
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    public SingleToFlowable(b0<? extends T> b0Var) {
        this.f79365b = b0Var;
    }

    @Override // ze0.h
    public void I(uk0.b<? super T> bVar) {
        this.f79365b.a(new SingleToFlowableObserver(bVar));
    }
}
