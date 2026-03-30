package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: CompletableError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Throwable f78932a;

    public b(Throwable th2) {
        this.f78932a = th2;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        EmptyDisposable.error(this.f78932a, cVar);
    }
}
