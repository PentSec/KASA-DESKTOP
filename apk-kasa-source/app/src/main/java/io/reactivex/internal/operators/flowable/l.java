package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableScalarXMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l {

    /* JADX INFO: compiled from: FlowableScalarXMap.java */
    static final class a<T, R> extends ze0.h<R> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f79051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final df0.l<? super T, ? extends uk0.a<? extends R>> f79052c;

        a(T t11, df0.l<? super T, ? extends uk0.a<? extends R>> lVar) {
            this.f79051b = t11;
            this.f79052c = lVar;
        }

        @Override // ze0.h
        public void I(uk0.b<? super R> bVar) {
            try {
                uk0.a aVar = (uk0.a) ff0.a.e(this.f79052c.apply(this.f79051b), "The mapper returned a null Publisher");
                if (!(aVar instanceof Callable)) {
                    aVar.subscribe(bVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) aVar).call();
                    if (objCall == null) {
                        EmptySubscription.complete(bVar);
                    } else {
                        bVar.onSubscribe(new ScalarSubscription(bVar, objCall));
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    EmptySubscription.error(th2, bVar);
                }
            } catch (Throwable th3) {
                EmptySubscription.error(th3, bVar);
            }
        }
    }

    public static <T, U> ze0.h<U> a(T t11, df0.l<? super T, ? extends uk0.a<? extends U>> lVar) {
        return if0.a.l(new a(t11, lVar));
    }

    public static <T, R> boolean b(uk0.a<T> aVar, uk0.b<? super R> bVar, df0.l<? super T, ? extends uk0.a<? extends R>> lVar) {
        if (!(aVar instanceof Callable)) {
            return false;
        }
        try {
            a.a aVar2 = (Object) ((Callable) aVar).call();
            if (aVar2 == null) {
                EmptySubscription.complete(bVar);
                return true;
            }
            try {
                uk0.a aVar3 = (uk0.a) ff0.a.e(lVar.apply(aVar2), "The mapper returned a null Publisher");
                if (aVar3 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) aVar3).call();
                        if (objCall == null) {
                            EmptySubscription.complete(bVar);
                            return true;
                        }
                        bVar.onSubscribe(new ScalarSubscription(bVar, objCall));
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        EmptySubscription.error(th2, bVar);
                        return true;
                    }
                } else {
                    aVar3.subscribe(bVar);
                }
                return true;
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                EmptySubscription.error(th3, bVar);
                return true;
            }
        } catch (Throwable th4) {
            io.reactivex.exceptions.a.b(th4);
            EmptySubscription.error(th4, bVar);
            return true;
        }
    }
}
