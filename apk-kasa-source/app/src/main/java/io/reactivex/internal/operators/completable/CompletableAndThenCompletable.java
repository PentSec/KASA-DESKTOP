package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableAndThenCompletable extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.e f78910b;

    static final class SourceObserver extends AtomicReference<io.reactivex.disposables.b> implements ze0.c, io.reactivex.disposables.b {
        private static final long serialVersionUID = -4101678820158072998L;
        final ze0.c actualObserver;
        final ze0.e next;

        SourceObserver(ze0.c cVar, ze0.e eVar) {
            this.actualObserver = cVar;
            this.next = eVar;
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
            this.next.a(new a(this, this.actualObserver));
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            this.actualObserver.onError(th2);
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actualObserver.onSubscribe(this);
            }
        }
    }

    static final class a implements ze0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.b> f78911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ze0.c f78912b;

        a(AtomicReference<io.reactivex.disposables.b> atomicReference, ze0.c cVar) {
            this.f78911a = atomicReference;
            this.f78912b = cVar;
        }

        @Override // ze0.c
        public void onComplete() {
            this.f78912b.onComplete();
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            this.f78912b.onError(th2);
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.replace(this.f78911a, bVar);
        }
    }

    public CompletableAndThenCompletable(ze0.e eVar, ze0.e eVar2) {
        this.f78909a = eVar;
        this.f78910b = eVar2;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        this.f78909a.a(new SourceObserver(cVar, this.f78910b));
    }
}
