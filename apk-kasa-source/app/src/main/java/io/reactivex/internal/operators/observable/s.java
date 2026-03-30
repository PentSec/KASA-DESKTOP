package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;

/* JADX INFO: compiled from: ObservableFromIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T> extends ze0.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends T> f79340a;

    /* JADX INFO: compiled from: ObservableFromIterable.java */
    static final class a<T> extends io.reactivex.internal.observers.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator<? extends T> f79342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f79343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f79345e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f79346f;

        a(ze0.v<? super T> vVar, Iterator<? extends T> it) {
            this.f79341a = vVar;
            this.f79342b = it;
        }

        void a() {
            while (!isDisposed()) {
                try {
                    this.f79341a.onNext(ff0.a.e(this.f79342b.next(), "The iterator returned a null value"));
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.f79342b.hasNext()) {
                            if (isDisposed()) {
                                return;
                            }
                            this.f79341a.onComplete();
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.f79341a.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    this.f79341a.onError(th3);
                    return;
                }
            }
        }

        @Override // gf0.i
        public void clear() {
            this.f79345e = true;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79343c = true;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79343c;
        }

        @Override // gf0.i
        public boolean isEmpty() {
            return this.f79345e;
        }

        @Override // gf0.i
        public T poll() {
            if (this.f79345e) {
                return null;
            }
            if (!this.f79346f) {
                this.f79346f = true;
            } else if (!this.f79342b.hasNext()) {
                this.f79345e = true;
                return null;
            }
            return (T) ff0.a.e(this.f79342b.next(), "The iterator returned a null value");
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            if ((i11 & 1) == 0) {
                return 0;
            }
            this.f79344d = true;
            return 1;
        }
    }

    public s(Iterable<? extends T> iterable) {
        this.f79340a = iterable;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        try {
            Iterator<? extends T> it = this.f79340a.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(vVar);
                    return;
                }
                a aVar = new a(vVar, it);
                vVar.onSubscribe(aVar);
                if (aVar.f79344d) {
                    return;
                }
                aVar.a();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptyDisposable.error(th2, vVar);
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            EmptyDisposable.error(th3, vVar);
        }
    }
}
