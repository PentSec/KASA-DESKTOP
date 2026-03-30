package t4;

/* JADX INFO: compiled from: DisposableIntentObserver.java */
/* JADX INFO: loaded from: classes2.dex */
class a<I> extends io.reactivex.observers.b<I> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.reactivex.subjects.c<I> f89895b;

    public a(io.reactivex.subjects.c<I> cVar) {
        this.f89895b = cVar;
    }

    @Override // ze0.v
    public void onComplete() {
        this.f89895b.onComplete();
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        throw new IllegalStateException("View intents must not throw errors", th2);
    }

    @Override // ze0.v
    public void onNext(I i11) {
        this.f89895b.onNext(i11);
    }
}
