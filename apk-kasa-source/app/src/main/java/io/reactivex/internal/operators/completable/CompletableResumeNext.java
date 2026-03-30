package io.reactivex.internal.operators.completable;

import df0.l;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableResumeNext extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l<? super Throwable, ? extends ze0.e> f78925b;

    static final class ResumeNextObserver extends AtomicReference<io.reactivex.disposables.b> implements ze0.c, io.reactivex.disposables.b {
        private static final long serialVersionUID = 5018523762564524046L;
        final ze0.c downstream;
        final l<? super Throwable, ? extends ze0.e> errorMapper;
        boolean once;

        ResumeNextObserver(ze0.c cVar, l<? super Throwable, ? extends ze0.e> lVar) {
            this.downstream = cVar;
            this.errorMapper = lVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.c
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            if (this.once) {
                this.downstream.onError(th2);
                return;
            }
            this.once = true;
            try {
                ((ze0.e) ff0.a.e(this.errorMapper.apply(th2), "The errorMapper returned a null CompletableSource")).a(this);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }

    public CompletableResumeNext(ze0.e eVar, l<? super Throwable, ? extends ze0.e> lVar) {
        this.f78924a = eVar;
        this.f78925b = lVar;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        ResumeNextObserver resumeNextObserver = new ResumeNextObserver(cVar, this.f78925b);
        cVar.onSubscribe(resumeNextObserver);
        this.f78924a.a(resumeNextObserver);
    }
}
