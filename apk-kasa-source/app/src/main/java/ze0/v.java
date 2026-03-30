package ze0;

/* JADX INFO: compiled from: Observer.java */
/* JADX INFO: loaded from: classes7.dex */
public interface v<T> {
    void onComplete();

    void onError(Throwable th2);

    void onNext(T t11);

    void onSubscribe(io.reactivex.disposables.b bVar);
}
