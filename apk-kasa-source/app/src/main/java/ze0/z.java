package ze0;

/* JADX INFO: compiled from: SingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public interface z<T> {
    void onError(Throwable th2);

    void onSubscribe(io.reactivex.disposables.b bVar);

    void onSuccess(T t11);
}
