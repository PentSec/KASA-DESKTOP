package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableScalarXMap {

    public static final class ScalarDisposable<T> extends AtomicInteger implements gf0.d<T>, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        final ze0.v<? super T> observer;
        final T value;

        public ScalarDisposable(ze0.v<? super T> vVar, T t11) {
            this.observer = vVar;
            this.value = t11;
        }

        @Override // gf0.i
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            set(3);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // gf0.i
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // gf0.i
        public boolean offer(T t11) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // gf0.i
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            if ((i11 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }

        public boolean offer(T t11, T t12) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    static final class a<T, R> extends ze0.q<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f79144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.l<? super T, ? extends ze0.t<? extends R>> f79145b;

        a(T t11, df0.l<? super T, ? extends ze0.t<? extends R>> lVar) {
            this.f79144a = t11;
            this.f79145b = lVar;
        }

        @Override // ze0.q
        public void Q0(ze0.v<? super R> vVar) {
            try {
                ze0.t tVar = (ze0.t) ff0.a.e(this.f79145b.apply(this.f79144a), "The mapper returned a null ObservableSource");
                if (!(tVar instanceof Callable)) {
                    tVar.subscribe(vVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) tVar).call();
                    if (objCall == null) {
                        EmptyDisposable.complete(vVar);
                        return;
                    }
                    ScalarDisposable scalarDisposable = new ScalarDisposable(vVar, objCall);
                    vVar.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    EmptyDisposable.error(th2, vVar);
                }
            } catch (Throwable th3) {
                EmptyDisposable.error(th3, vVar);
            }
        }
    }

    public static <T, U> ze0.q<U> a(T t11, df0.l<? super T, ? extends ze0.t<? extends U>> lVar) {
        return if0.a.n(new a(t11, lVar));
    }

    public static <T, R> boolean b(ze0.t<T> tVar, ze0.v<? super R> vVar, df0.l<? super T, ? extends ze0.t<? extends R>> lVar) {
        if (!(tVar instanceof Callable)) {
            return false;
        }
        try {
            a.a aVar = (Object) ((Callable) tVar).call();
            if (aVar == null) {
                EmptyDisposable.complete(vVar);
                return true;
            }
            try {
                ze0.t tVar2 = (ze0.t) ff0.a.e(lVar.apply(aVar), "The mapper returned a null ObservableSource");
                if (tVar2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) tVar2).call();
                        if (objCall == null) {
                            EmptyDisposable.complete(vVar);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(vVar, objCall);
                        vVar.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        EmptyDisposable.error(th2, vVar);
                        return true;
                    }
                } else {
                    tVar2.subscribe(vVar);
                }
                return true;
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                EmptyDisposable.error(th3, vVar);
                return true;
            }
        } catch (Throwable th4) {
            io.reactivex.exceptions.a.b(th4);
            EmptyDisposable.error(th4, vVar);
            return true;
        }
    }
}
