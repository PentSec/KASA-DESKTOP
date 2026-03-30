package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import ze0.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements v<T> {
    private static final long serialVersionUID = -266195175408988651L;
    protected io.reactivex.disposables.b upstream;

    public DeferredScalarObserver(v<? super R> vVar) {
        super(vVar);
    }

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override // ze0.v
    public void onComplete() {
        T t11 = this.value;
        if (t11 == null) {
            complete();
        } else {
            this.value = null;
            complete(t11);
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        this.value = null;
        error(th2);
    }

    @Override // ze0.v
    public abstract /* synthetic */ void onNext(T t11);

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
