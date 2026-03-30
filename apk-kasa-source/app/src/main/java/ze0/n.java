package ze0;

/* JADX INFO: compiled from: MaybeObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public interface n<T> {
    void onComplete();

    void onError(Throwable th2);

    void onSubscribe(io.reactivex.disposables.b bVar);

    void onSuccess(T t11);
}
