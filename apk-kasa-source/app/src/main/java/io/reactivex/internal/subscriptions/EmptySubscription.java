package io.reactivex.internal.subscriptions;

import gf0.f;
import uk0.b;

/* JADX INFO: loaded from: classes2.dex */
public enum EmptySubscription implements f<Object> {
    INSTANCE;

    public static void complete(b<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th2, b<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onError(th2);
    }

    @Override // gf0.i
    public boolean isEmpty() {
        return true;
    }

    @Override // gf0.i
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // gf0.i
    public Object poll() {
        return null;
    }

    @Override // uk0.c
    public void request(long j11) {
        SubscriptionHelper.validate(j11);
    }

    @Override // gf0.e
    public int requestFusion(int i11) {
        return i11 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // uk0.c
    public void cancel() {
    }

    @Override // gf0.i
    public void clear() {
    }
}
