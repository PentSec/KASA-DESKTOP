package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableIntervalRange extends ze0.q<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.w f79128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f79130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f79131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f79132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final TimeUnit f79133f;

    static final class IntervalRangeObserver extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.disposables.b, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        long count;
        final ze0.v<? super Long> downstream;
        final long end;

        IntervalRangeObserver(ze0.v<? super Long> vVar, long j11, long j12) {
            this.downstream = vVar;
            this.count = j11;
            this.end = j12;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (isDisposed()) {
                return;
            }
            long j11 = this.count;
            this.downstream.onNext(Long.valueOf(j11));
            if (j11 != this.end) {
                this.count = j11 + 1;
            } else {
                DisposableHelper.dispose(this);
                this.downstream.onComplete();
            }
        }

        public void setResource(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public ObservableIntervalRange(long j11, long j12, long j13, long j14, TimeUnit timeUnit, ze0.w wVar) {
        this.f79131d = j13;
        this.f79132e = j14;
        this.f79133f = timeUnit;
        this.f79128a = wVar;
        this.f79129b = j11;
        this.f79130c = j12;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // ze0.q
    public void Q0(ze0.v<? super Long> vVar) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(vVar, this.f79129b, this.f79130c);
        vVar.onSubscribe(intervalRangeObserver);
        ze0.w wVar = this.f79128a;
        if (!(wVar instanceof io.reactivex.internal.schedulers.j)) {
            intervalRangeObserver.setResource(wVar.e(intervalRangeObserver, this.f79131d, this.f79132e, this.f79133f));
            return;
        }
        w.c cVarB = wVar.b();
        intervalRangeObserver.setResource(cVarB);
        cVarB.d(intervalRangeObserver, this.f79131d, this.f79132e, this.f79133f);
    }
}
