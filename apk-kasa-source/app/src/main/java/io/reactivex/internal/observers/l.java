package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.z;

/* JADX INFO: compiled from: ResumeSingleObserver.java */
/* JADX INFO: loaded from: classes.dex */
public final class l<T> implements z<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.b> f78905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final z<? super T> f78906b;

    public l(AtomicReference<io.reactivex.disposables.b> atomicReference, z<? super T> zVar) {
        this.f78905a = atomicReference;
        this.f78906b = zVar;
    }

    @Override // ze0.z
    public void onError(Throwable th2) {
        this.f78906b.onError(th2);
    }

    @Override // ze0.z
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this.f78905a, bVar);
    }

    @Override // ze0.z
    public void onSuccess(T t11) {
        this.f78906b.onSuccess(t11);
    }
}
