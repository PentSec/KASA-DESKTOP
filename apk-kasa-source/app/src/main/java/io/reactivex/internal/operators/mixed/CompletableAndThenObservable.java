package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.c;
import ze0.e;
import ze0.q;
import ze0.t;
import ze0.v;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableAndThenObservable<R> extends q<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f79097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final t<? extends R> f79098b;

    static final class AndThenObservableObserver<R> extends AtomicReference<b> implements v<R>, c, b {
        private static final long serialVersionUID = -8948264376121066672L;
        final v<? super R> downstream;
        t<? extends R> other;

        AndThenObservableObserver(v<? super R> vVar, t<? extends R> tVar) {
            this.other = tVar;
            this.downstream = vVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.v
        public void onComplete() {
            t<? extends R> tVar = this.other;
            if (tVar == null) {
                this.downstream.onComplete();
            } else {
                this.other = null;
                tVar.subscribe(this);
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.v
        public void onNext(R r11) {
            this.downstream.onNext(r11);
        }

        @Override // ze0.v
        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }

    public CompletableAndThenObservable(e eVar, t<? extends R> tVar) {
        this.f79097a = eVar;
        this.f79098b = tVar;
    }

    @Override // ze0.q
    protected void Q0(v<? super R> vVar) {
        AndThenObservableObserver andThenObservableObserver = new AndThenObservableObserver(vVar, this.f79098b);
        vVar.onSubscribe(andThenObservableObserver);
        this.f79097a.a(andThenObservableObserver);
    }
}
