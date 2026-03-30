package io.reactivex.internal.observers;

import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import ze0.n;
import ze0.z;

/* JADX INFO: compiled from: BlockingMultiObserver.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> extends CountDownLatch implements z<T>, ze0.c, n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f78891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f78892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.disposables.b f78893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f78894d;

    public e() {
        super(1);
    }

    public T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.c.a();
                await();
            } catch (InterruptedException e11) {
                b();
                throw ExceptionHelper.e(e11);
            }
        }
        Throwable th2 = this.f78892b;
        if (th2 == null) {
            return this.f78891a;
        }
        throw ExceptionHelper.e(th2);
    }

    void b() {
        this.f78894d = true;
        io.reactivex.disposables.b bVar = this.f78893c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // ze0.c
    public void onComplete() {
        countDown();
    }

    @Override // ze0.z
    public void onError(Throwable th2) {
        this.f78892b = th2;
        countDown();
    }

    @Override // ze0.z
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.f78893c = bVar;
        if (this.f78894d) {
            bVar.dispose();
        }
    }

    @Override // ze0.z
    public void onSuccess(T t11) {
        this.f78891a = t11;
        countDown();
    }
}
