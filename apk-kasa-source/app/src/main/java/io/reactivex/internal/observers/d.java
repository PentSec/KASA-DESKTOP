package io.reactivex.internal.observers;

/* JADX INFO: compiled from: BlockingFirstObserver.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> extends c<T> {
    @Override // ze0.v
    public void onError(Throwable th2) {
        if (this.f78887a == null) {
            this.f78888b = th2;
        }
        countDown();
    }

    @Override // ze0.v
    public void onNext(T t11) {
        if (this.f78887a == null) {
            this.f78887a = t11;
            this.f78889c.dispose();
            countDown();
        }
    }
}
