package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import ze0.b0;
import ze0.w;
import ze0.x;
import ze0.z;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleSubscribeOn<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<? extends T> f79363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w f79364b;

    static final class SubscribeOnObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements z<T>, io.reactivex.disposables.b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final z<? super T> downstream;
        final b0<? extends T> source;
        final SequentialDisposable task = new SequentialDisposable();

        SubscribeOnObserver(z<? super T> zVar, b0<? extends T> b0Var) {
            this.downstream = zVar;
            this.source = b0Var;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.z
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.z
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // ze0.z
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.a(this);
        }
    }

    public SingleSubscribeOn(b0<? extends T> b0Var, w wVar) {
        this.f79363a = b0Var;
        this.f79364b = wVar;
    }

    @Override // ze0.x
    protected void n(z<? super T> zVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(zVar, this.f79363a);
        zVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.f79364b.c(subscribeOnObserver));
    }
}
