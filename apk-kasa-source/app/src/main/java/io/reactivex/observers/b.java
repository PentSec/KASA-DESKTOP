package io.reactivex.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.v;

/* JADX INFO: compiled from: DisposableObserver.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> implements v<T>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.b> f79490a = new AtomicReference<>();

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this.f79490a);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f79490a.get() == DisposableHelper.DISPOSED;
    }

    @Override // ze0.v
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (io.reactivex.internal.util.d.c(this.f79490a, bVar, getClass())) {
            a();
        }
    }

    protected void a() {
    }
}
