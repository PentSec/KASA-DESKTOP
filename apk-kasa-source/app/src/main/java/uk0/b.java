package uk0;

/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: classes8.dex */
public interface b<T> {
    void onComplete();

    void onError(Throwable th2);

    void onNext(T t11);

    void onSubscribe(c cVar);
}
