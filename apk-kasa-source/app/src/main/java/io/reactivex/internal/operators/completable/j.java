package io.reactivex.internal.operators.completable;

import io.reactivex.internal.observers.m;

/* JADX INFO: compiled from: CompletableToFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T> extends ze0.h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.e f78970b;

    public j(ze0.e eVar) {
        this.f78970b = eVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f78970b.a(new m(bVar));
    }
}
