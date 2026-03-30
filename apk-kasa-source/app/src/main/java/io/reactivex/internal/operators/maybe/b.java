package io.reactivex.internal.operators.maybe;

import ze0.m;
import ze0.n;

/* JADX INFO: compiled from: MaybeError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Throwable f79072a;

    public b(Throwable th2) {
        this.f79072a = th2;
    }

    @Override // ze0.m
    protected void k(n<? super T> nVar) {
        nVar.onSubscribe(io.reactivex.disposables.c.a());
        nVar.onError(this.f79072a);
    }
}
