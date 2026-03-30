package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableTakeLast<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f79152b;

    static final class TakeLastObserver<T> extends ArrayDeque<T> implements ze0.v<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 7240042530241604978L;
        volatile boolean cancelled;
        final int count;
        final ze0.v<? super T> downstream;
        io.reactivex.disposables.b upstream;

        TakeLastObserver(ze0.v<? super T> vVar, int i11) {
            this.downstream = vVar;
            this.count = i11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // ze0.v
        public void onComplete() {
            ze0.v<? super T> vVar = this.downstream;
            while (!this.cancelled) {
                T tPoll = poll();
                if (tPoll == null) {
                    if (this.cancelled) {
                        return;
                    }
                    vVar.onComplete();
                    return;
                }
                vVar.onNext(tPoll);
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.count == size()) {
                poll();
            }
            offer(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableTakeLast(ze0.t<T> tVar, int i11) {
        super(tVar);
        this.f79152b = i11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new TakeLastObserver(vVar, this.f79152b));
    }
}
