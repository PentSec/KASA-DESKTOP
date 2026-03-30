package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import ze0.n;
import ze0.o;

/* JADX INFO: compiled from: MaybePeek.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.g<? super io.reactivex.disposables.b> f79083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.g<? super T> f79084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final df0.g<? super Throwable> f79085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final df0.a f79086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final df0.a f79087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final df0.a f79088g;

    /* JADX INFO: compiled from: MaybePeek.java */
    static final class a<T> implements n<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n<? super T> f79089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final f<T> f79090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79091c;

        a(n<? super T> nVar, f<T> fVar) {
            this.f79089a = nVar;
            this.f79090b = fVar;
        }

        void a() {
            try {
                this.f79090b.f79087f.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(th2);
            }
        }

        void b(Throwable th2) {
            try {
                this.f79090b.f79085d.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f79091c = DisposableHelper.DISPOSED;
            this.f79089a.onError(th2);
            a();
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            try {
                this.f79090b.f79088g.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(th2);
            }
            this.f79091c.dispose();
            this.f79091c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79091c.isDisposed();
        }

        @Override // ze0.n
        public void onComplete() {
            io.reactivex.disposables.b bVar = this.f79091c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                return;
            }
            try {
                this.f79090b.f79086e.run();
                this.f79091c = disposableHelper;
                this.f79089a.onComplete();
                a();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                b(th2);
            }
        }

        @Override // ze0.n
        public void onError(Throwable th2) {
            if (this.f79091c == DisposableHelper.DISPOSED) {
                if0.a.r(th2);
            } else {
                b(th2);
            }
        }

        @Override // ze0.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79091c, bVar)) {
                try {
                    this.f79090b.f79083b.accept(bVar);
                    this.f79091c = bVar;
                    this.f79089a.onSubscribe(this);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    bVar.dispose();
                    this.f79091c = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th2, this.f79089a);
                }
            }
        }

        @Override // ze0.n
        public void onSuccess(T t11) {
            io.reactivex.disposables.b bVar = this.f79091c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                return;
            }
            try {
                this.f79090b.f79084c.accept(t11);
                this.f79091c = disposableHelper;
                this.f79089a.onSuccess(t11);
                a();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                b(th2);
            }
        }
    }

    public f(o<T> oVar, df0.g<? super io.reactivex.disposables.b> gVar, df0.g<? super T> gVar2, df0.g<? super Throwable> gVar3, df0.a aVar, df0.a aVar2, df0.a aVar3) {
        super(oVar);
        this.f79083b = gVar;
        this.f79084c = gVar2;
        this.f79085d = gVar3;
        this.f79086e = aVar;
        this.f79087f = aVar2;
        this.f79088g = aVar3;
    }

    @Override // ze0.m
    protected void k(n<? super T> nVar) {
        this.f79071a.a(new a(nVar, this));
    }
}
