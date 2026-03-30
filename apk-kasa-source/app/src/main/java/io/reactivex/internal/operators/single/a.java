package io.reactivex.internal.operators.single;

import df0.g;
import io.reactivex.exceptions.CompositeException;
import ze0.b0;
import ze0.x;
import ze0.z;

/* JADX INFO: compiled from: SingleDoOnError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f79367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final g<? super Throwable> f79368b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.single.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SingleDoOnError.java */
    final class C0547a implements z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z<? super T> f79369a;

        C0547a(z<? super T> zVar) {
            this.f79369a = zVar;
        }

        @Override // ze0.z
        public void onError(Throwable th2) {
            try {
                a.this.f79368b.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f79369a.onError(th2);
        }

        @Override // ze0.z
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79369a.onSubscribe(bVar);
        }

        @Override // ze0.z
        public void onSuccess(T t11) {
            this.f79369a.onSuccess(t11);
        }
    }

    public a(b0<T> b0Var, g<? super Throwable> gVar) {
        this.f79367a = b0Var;
        this.f79368b = gVar;
    }

    @Override // ze0.x
    protected void n(z<? super T> zVar) {
        this.f79367a.a(new C0547a(zVar));
    }
}
