package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableFromArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q<T> extends ze0.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T[] f79333a;

    /* JADX INFO: compiled from: ObservableFromArray.java */
    static final class a<T> extends io.reactivex.internal.observers.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T[] f79335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f79336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f79338e;

        a(ze0.v<? super T> vVar, T[] tArr) {
            this.f79334a = vVar;
            this.f79335b = tArr;
        }

        void a() {
            T[] tArr = this.f79335b;
            int length = tArr.length;
            for (int i11 = 0; i11 < length && !isDisposed(); i11++) {
                T t11 = tArr[i11];
                if (t11 == null) {
                    this.f79334a.onError(new NullPointerException("The element at index " + i11 + " is null"));
                    return;
                }
                this.f79334a.onNext(t11);
            }
            if (isDisposed()) {
                return;
            }
            this.f79334a.onComplete();
        }

        @Override // gf0.i
        public void clear() {
            this.f79336c = this.f79335b.length;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79338e = true;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79338e;
        }

        @Override // gf0.i
        public boolean isEmpty() {
            return this.f79336c == this.f79335b.length;
        }

        @Override // gf0.i
        public T poll() {
            int i11 = this.f79336c;
            T[] tArr = this.f79335b;
            if (i11 == tArr.length) {
                return null;
            }
            this.f79336c = i11 + 1;
            return (T) ff0.a.e(tArr[i11], "The array element is null");
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            if ((i11 & 1) == 0) {
                return 0;
            }
            this.f79337d = true;
            return 1;
        }
    }

    public q(T[] tArr) {
        this.f79333a = tArr;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        a aVar = new a(vVar, this.f79333a);
        vVar.onSubscribe(aVar);
        if (aVar.f79337d) {
            return;
        }
        aVar.a();
    }
}
