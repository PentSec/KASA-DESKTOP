package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableScanSeed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.c<R, ? super T, R> f79205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<R> f79206c;

    /* JADX INFO: compiled from: ObservableScanSeed.java */
    static final class a<T, R> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super R> f79207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.c<R, ? super T, R> f79208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        R f79209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.b f79210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f79211e;

        a(ze0.v<? super R> vVar, df0.c<R, ? super T, R> cVar, R r11) {
            this.f79207a = vVar;
            this.f79208b = cVar;
            this.f79209c = r11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79210d.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79210d.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79211e) {
                return;
            }
            this.f79211e = true;
            this.f79207a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79211e) {
                if0.a.r(th2);
            } else {
                this.f79211e = true;
                this.f79207a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79211e) {
                return;
            }
            try {
                R r11 = (R) ff0.a.e(this.f79208b.apply(this.f79209c, t11), "The accumulator returned a null value");
                this.f79209c = r11;
                this.f79207a.onNext(r11);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79210d.dispose();
                onError(th2);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79210d, bVar)) {
                this.f79210d = bVar;
                this.f79207a.onSubscribe(this);
                this.f79207a.onNext(this.f79209c);
            }
        }
    }

    public c0(ze0.t<T> tVar, Callable<R> callable, df0.c<R, ? super T, R> cVar) {
        super(tVar);
        this.f79205b = cVar;
        this.f79206c = callable;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super R> vVar) {
        try {
            this.f79181a.subscribe(new a(vVar, this.f79205b, ff0.a.e(this.f79206c.call(), "The seed supplied is null")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, vVar);
        }
    }
}
