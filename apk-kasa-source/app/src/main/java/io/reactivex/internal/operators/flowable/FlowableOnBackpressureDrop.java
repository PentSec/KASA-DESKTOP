package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableOnBackpressureDrop<T> extends a<T, T> implements df0.g<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.g<? super T> f78994c;

    static final class BackpressureDropSubscriber<T> extends AtomicLong implements ze0.k<T>, uk0.c {
        private static final long serialVersionUID = -6246093802440953054L;
        boolean done;
        final uk0.b<? super T> downstream;
        final df0.g<? super T> onDrop;
        uk0.c upstream;

        BackpressureDropSubscriber(uk0.b<? super T> bVar, df0.g<? super T> gVar) {
            this.downstream = bVar;
            this.onDrop = gVar;
        }

        @Override // uk0.c
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (this.done) {
                if0.a.r(th2);
            } else {
                this.done = true;
                this.downstream.onError(th2);
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t11);
                io.reactivex.internal.util.b.c(this, 1L);
                return;
            }
            try {
                this.onDrop.accept(t11);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }

        @Override // uk0.c
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                io.reactivex.internal.util.b.a(this, j11);
            }
        }
    }

    public FlowableOnBackpressureDrop(ze0.h<T> hVar) {
        super(hVar);
        this.f78994c = this;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79009b.H(new BackpressureDropSubscriber(bVar, this.f78994c));
    }

    @Override // df0.g
    public void accept(T t11) {
    }
}
