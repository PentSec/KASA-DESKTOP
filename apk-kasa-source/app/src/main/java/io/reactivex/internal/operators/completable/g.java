package io.reactivex.internal.operators.completable;

import df0.n;
import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: CompletableOnErrorComplete.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n<? super Throwable> f78944b;

    /* JADX INFO: compiled from: CompletableOnErrorComplete.java */
    final class a implements ze0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ze0.c f78945a;

        a(ze0.c cVar) {
            this.f78945a = cVar;
        }

        @Override // ze0.c
        public void onComplete() {
            this.f78945a.onComplete();
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            try {
                if (g.this.f78944b.test(th2)) {
                    this.f78945a.onComplete();
                } else {
                    this.f78945a.onError(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f78945a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f78945a.onSubscribe(bVar);
        }
    }

    public g(ze0.e eVar, n<? super Throwable> nVar) {
        this.f78943a = eVar;
        this.f78944b = nVar;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        this.f78943a.a(new a(cVar));
    }
}
