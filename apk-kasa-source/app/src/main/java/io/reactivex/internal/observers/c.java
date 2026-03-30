package io.reactivex.internal.observers;

import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import ze0.v;

/* JADX INFO: compiled from: BlockingBaseObserver.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> extends CountDownLatch implements v<T>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f78887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f78888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.disposables.b f78889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f78890d;

    public c() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.c.a();
                await();
            } catch (InterruptedException e11) {
                dispose();
                throw ExceptionHelper.e(e11);
            }
        }
        Throwable th2 = this.f78888b;
        if (th2 == null) {
            return this.f78887a;
        }
        throw ExceptionHelper.e(th2);
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f78890d = true;
        io.reactivex.disposables.b bVar = this.f78889c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f78890d;
    }

    @Override // ze0.v
    public final void onComplete() {
        countDown();
    }

    @Override // ze0.v
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.f78889c = bVar;
        if (this.f78890d) {
            bVar.dispose();
        }
    }
}
