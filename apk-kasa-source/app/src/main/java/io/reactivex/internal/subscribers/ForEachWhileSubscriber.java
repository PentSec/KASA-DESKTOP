package io.reactivex.internal.subscribers;

import androidx.core.location.LocationRequestCompat;
import df0.g;
import df0.n;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.k;

/* JADX INFO: loaded from: classes2.dex */
public final class ForEachWhileSubscriber<T> extends AtomicReference<uk0.c> implements k<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final df0.a onComplete;
    final g<? super Throwable> onError;
    final n<? super T> onNext;

    public ForEachWhileSubscriber(n<? super T> nVar, g<? super Throwable> gVar, df0.a aVar) {
        this.onNext = nVar;
        this.onError = gVar;
        this.onComplete = aVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // uk0.b
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.onComplete.run();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if0.a.r(th2);
        }
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        if (this.done) {
            if0.a.r(th2);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            if0.a.r(new CompositeException(th2, th3));
        }
    }

    @Override // uk0.b
    public void onNext(T t11) {
        if (this.done) {
            return;
        }
        try {
            if (this.onNext.test(t11)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            dispose();
            onError(th2);
        }
    }

    @Override // ze0.k, uk0.b
    public void onSubscribe(uk0.c cVar) {
        SubscriptionHelper.setOnce(this, cVar, LocationRequestCompat.PASSIVE_INTERVAL);
    }
}
