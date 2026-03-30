package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: CompletablePeek.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.g<? super io.reactivex.disposables.b> f78948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.g<? super Throwable> f78949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final df0.a f78950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final df0.a f78951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final df0.a f78952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final df0.a f78953g;

    /* JADX INFO: compiled from: CompletablePeek.java */
    final class a implements ze0.c, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.c f78954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f78955b;

        a(ze0.c cVar) {
            this.f78954a = cVar;
        }

        void a() {
            try {
                h.this.f78952f.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(th2);
            }
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            try {
                h.this.f78953g.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(th2);
            }
            this.f78955b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f78955b.isDisposed();
        }

        @Override // ze0.c
        public void onComplete() {
            if (this.f78955b == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                h.this.f78950d.run();
                h.this.f78951e.run();
                this.f78954a.onComplete();
                a();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f78954a.onError(th2);
            }
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            if (this.f78955b == DisposableHelper.DISPOSED) {
                if0.a.r(th2);
                return;
            }
            try {
                h.this.f78949c.accept(th2);
                h.this.f78951e.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f78954a.onError(th2);
            a();
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            try {
                h.this.f78948b.accept(bVar);
                if (DisposableHelper.validate(this.f78955b, bVar)) {
                    this.f78955b = bVar;
                    this.f78954a.onSubscribe(this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                bVar.dispose();
                this.f78955b = DisposableHelper.DISPOSED;
                EmptyDisposable.error(th2, this.f78954a);
            }
        }
    }

    public h(ze0.e eVar, df0.g<? super io.reactivex.disposables.b> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2, df0.a aVar3, df0.a aVar4) {
        this.f78947a = eVar;
        this.f78948b = gVar;
        this.f78949c = gVar2;
        this.f78950d = aVar;
        this.f78951e = aVar2;
        this.f78952f = aVar3;
        this.f78953g = aVar4;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        this.f78947a.a(new a(cVar));
    }
}
