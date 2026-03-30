package io.reactivex.internal.operators.single;

import ze0.b0;
import ze0.x;
import ze0.z;

/* JADX INFO: compiled from: SingleFromUnsafeSource.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f79372a;

    public c(b0<T> b0Var) {
        this.f79372a = b0Var;
    }

    @Override // ze0.x
    protected void n(z<? super T> zVar) {
        this.f79372a.a(zVar);
    }
}
