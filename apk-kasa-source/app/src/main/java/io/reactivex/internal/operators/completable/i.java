package io.reactivex.internal.operators.completable;

import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import ze0.w;

/* JADX INFO: compiled from: CompletableTimeout.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f78958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f78959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final w f78960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ze0.e f78961e;

    /* JADX INFO: compiled from: CompletableTimeout.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f78962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.a f78963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ze0.c f78964c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.completable.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableTimeout.java */
        final class C0543a implements ze0.c {
            C0543a() {
            }

            @Override // ze0.c
            public void onComplete() {
                a.this.f78963b.dispose();
                a.this.f78964c.onComplete();
            }

            @Override // ze0.c
            public void onError(Throwable th2) {
                a.this.f78963b.dispose();
                a.this.f78964c.onError(th2);
            }

            @Override // ze0.c
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                a.this.f78963b.c(bVar);
            }
        }

        a(AtomicBoolean atomicBoolean, io.reactivex.disposables.a aVar, ze0.c cVar) {
            this.f78962a = atomicBoolean;
            this.f78963b = aVar;
            this.f78964c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f78962a.compareAndSet(false, true)) {
                this.f78963b.e();
                ze0.e eVar = i.this.f78961e;
                if (eVar != null) {
                    eVar.a(new C0543a());
                    return;
                }
                ze0.c cVar = this.f78964c;
                i iVar = i.this;
                cVar.onError(new TimeoutException(ExceptionHelper.d(iVar.f78958b, iVar.f78959c)));
            }
        }
    }

    /* JADX INFO: compiled from: CompletableTimeout.java */
    static final class b implements ze0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.disposables.a f78967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f78968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ze0.c f78969c;

        b(io.reactivex.disposables.a aVar, AtomicBoolean atomicBoolean, ze0.c cVar) {
            this.f78967a = aVar;
            this.f78968b = atomicBoolean;
            this.f78969c = cVar;
        }

        @Override // ze0.c
        public void onComplete() {
            if (this.f78968b.compareAndSet(false, true)) {
                this.f78967a.dispose();
                this.f78969c.onComplete();
            }
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            if (!this.f78968b.compareAndSet(false, true)) {
                if0.a.r(th2);
            } else {
                this.f78967a.dispose();
                this.f78969c.onError(th2);
            }
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f78967a.c(bVar);
        }
    }

    public i(ze0.e eVar, long j11, TimeUnit timeUnit, w wVar, ze0.e eVar2) {
        this.f78957a = eVar;
        this.f78958b = j11;
        this.f78959c = timeUnit;
        this.f78960d = wVar;
        this.f78961e = eVar2;
    }

    @Override // ze0.a
    public void F(ze0.c cVar) {
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        cVar.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        aVar.c(this.f78960d.d(new a(atomicBoolean, aVar, cVar), this.f78958b, this.f78959c));
        this.f78957a.a(new b(aVar, atomicBoolean, cVar));
    }
}
