package io.reactivex.internal.operators.completable;

import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableMergeDelayErrorArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e[] f78938a;

    /* JADX INFO: compiled from: CompletableMergeDelayErrorArray.java */
    static final class a implements ze0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.c f78939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.a f78940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicThrowable f78941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f78942d;

        a(ze0.c cVar, io.reactivex.disposables.a aVar, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
            this.f78939a = cVar;
            this.f78940b = aVar;
            this.f78941c = atomicThrowable;
            this.f78942d = atomicInteger;
        }

        void a() {
            if (this.f78942d.decrementAndGet() == 0) {
                Throwable thTerminate = this.f78941c.terminate();
                if (thTerminate == null) {
                    this.f78939a.onComplete();
                } else {
                    this.f78939a.onError(thTerminate);
                }
            }
        }

        @Override // ze0.c
        public void onComplete() {
            a();
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            if (this.f78941c.addThrowable(th2)) {
                a();
            } else {
                if0.a.r(th2);
            }
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f78940b.c(bVar);
        }
    }

    public f(ze0.e[] eVarArr) {
        this.f78938a = eVarArr;
    }

    @Override // ze0.a
    public void F(ze0.c cVar) {
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        AtomicInteger atomicInteger = new AtomicInteger(this.f78938a.length + 1);
        AtomicThrowable atomicThrowable = new AtomicThrowable();
        cVar.onSubscribe(aVar);
        for (ze0.e eVar : this.f78938a) {
            if (aVar.isDisposed()) {
                return;
            }
            if (eVar == null) {
                atomicThrowable.addThrowable(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                eVar.a(new a(cVar, aVar, atomicThrowable, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate == null) {
                cVar.onComplete();
            } else {
                cVar.onError(thTerminate);
            }
        }
    }
}
