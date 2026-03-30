package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: CompletableEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ze0.a f78931a = new a();

    private a() {
    }

    @Override // ze0.a
    public void F(ze0.c cVar) {
        EmptyDisposable.complete(cVar);
    }
}
