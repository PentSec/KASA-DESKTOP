package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import ze0.x;
import ze0.z;

/* JADX INFO: compiled from: SingleError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends Throwable> f79371a;

    public b(Callable<? extends Throwable> callable) {
        this.f79371a = callable;
    }

    @Override // ze0.x
    protected void n(z<? super T> zVar) {
        try {
            th = (Throwable) ff0.a.e(this.f79371a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        EmptyDisposable.error(th, zVar);
    }
}
