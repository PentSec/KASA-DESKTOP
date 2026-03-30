package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableFromAction.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final df0.a f78933a;

    public c(df0.a aVar) {
        this.f78933a = aVar;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        io.reactivex.disposables.b bVarB = io.reactivex.disposables.c.b();
        cVar.onSubscribe(bVarB);
        try {
            this.f78933a.run();
            if (bVarB.isDisposed()) {
                return;
            }
            cVar.onComplete();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if (bVarB.isDisposed()) {
                if0.a.r(th2);
            } else {
                cVar.onError(th2);
            }
        }
    }
}
