package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableDoOnEach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.g<? super T> f79278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.g<? super Throwable> f79279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final df0.a f79280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final df0.a f79281e;

    /* JADX INFO: compiled from: ObservableDoOnEach.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.g<? super T> f79283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final df0.g<? super Throwable> f79284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final df0.a f79285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final df0.a f79286e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.b f79287f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f79288g;

        a(ze0.v<? super T> vVar, df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2) {
            this.f79282a = vVar;
            this.f79283b = gVar;
            this.f79284c = gVar2;
            this.f79285d = aVar;
            this.f79286e = aVar2;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79287f.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79287f.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79288g) {
                return;
            }
            try {
                this.f79285d.run();
                this.f79288g = true;
                this.f79282a.onComplete();
                try {
                    this.f79286e.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    if0.a.r(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                onError(th3);
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79288g) {
                if0.a.r(th2);
                return;
            }
            this.f79288g = true;
            try {
                this.f79284c.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f79282a.onError(th2);
            try {
                this.f79286e.run();
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                if0.a.r(th4);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79288g) {
                return;
            }
            try {
                this.f79283b.accept(t11);
                this.f79282a.onNext(t11);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79287f.dispose();
                onError(th2);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79287f, bVar)) {
                this.f79287f = bVar;
                this.f79282a.onSubscribe(this);
            }
        }
    }

    public i(ze0.t<T> tVar, df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2) {
        super(tVar);
        this.f79278b = gVar;
        this.f79279c = gVar2;
        this.f79280d = aVar;
        this.f79281e = aVar2;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79278b, this.f79279c, this.f79280d, this.f79281e));
    }
}
