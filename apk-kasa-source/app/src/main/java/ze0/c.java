package ze0;

/* JADX INFO: compiled from: CompletableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public interface c {
    void onComplete();

    void onError(Throwable th2);

    void onSubscribe(io.reactivex.disposables.b bVar);
}
