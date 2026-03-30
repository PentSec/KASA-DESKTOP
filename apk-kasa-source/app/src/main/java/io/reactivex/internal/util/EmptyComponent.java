package io.reactivex.internal.util;

import ze0.k;
import ze0.n;
import ze0.v;
import ze0.z;

/* JADX INFO: loaded from: classes4.dex */
public enum EmptyComponent implements k<Object>, v<Object>, n<Object>, z<Object>, ze0.c, uk0.c, io.reactivex.disposables.b {
    INSTANCE;

    public static <T> v<T> asObserver() {
        return INSTANCE;
    }

    public static <T> uk0.b<T> asSubscriber() {
        return INSTANCE;
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return true;
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        if0.a.r(th2);
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        bVar.dispose();
    }

    @Override // ze0.k, uk0.b
    public void onSubscribe(uk0.c cVar) {
        cVar.cancel();
    }

    @Override // uk0.b
    public void onNext(Object obj) {
    }

    @Override // ze0.n
    public void onSuccess(Object obj) {
    }

    @Override // uk0.c
    public void request(long j11) {
    }

    @Override // uk0.c
    public void cancel() {
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
    }

    @Override // uk0.b
    public void onComplete() {
    }
}
