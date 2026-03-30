package t4;

/* JADX INFO: compiled from: DisposableViewStateObserver.java */
/* JADX INFO: loaded from: classes2.dex */
class b<VS> extends io.reactivex.observers.b<VS> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.reactivex.subjects.a<VS> f89896b;

    public b(io.reactivex.subjects.a<VS> aVar) {
        this.f89896b = aVar;
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        throw new IllegalStateException("ViewState observable must not reach error state - onError()", th2);
    }

    @Override // ze0.v
    public void onNext(VS vs2) {
        this.f89896b.onNext(vs2);
    }

    @Override // ze0.v
    public void onComplete() {
    }
}
