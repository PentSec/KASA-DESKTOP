package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableInterval extends ze0.q<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.w f79124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f79126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f79127d;

    static final class IntervalObserver extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.disposables.b, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        long count;
        final ze0.v<? super Long> downstream;

        IntervalObserver(ze0.v<? super Long> vVar) {
            this.downstream = vVar;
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
            if (get() != DisposableHelper.DISPOSED) {
                ze0.v<? super Long> vVar = this.downstream;
                long j11 = this.count;
                this.count = 1 + j11;
                vVar.onNext(Long.valueOf(j11));
            }
        }

        public void setResource(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public ObservableInterval(long j11, long j12, TimeUnit timeUnit, ze0.w wVar) {
        this.f79125b = j11;
        this.f79126c = j12;
        this.f79127d = timeUnit;
        this.f79124a = wVar;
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
        IntervalObserver intervalObserver = new IntervalObserver(vVar);
        vVar.onSubscribe(intervalObserver);
        ze0.w wVar = this.f79124a;
        if (!(wVar instanceof io.reactivex.internal.schedulers.j)) {
            intervalObserver.setResource(wVar.e(intervalObserver, this.f79125b, this.f79126c, this.f79127d));
            return;
        }
        w.c cVarB = wVar.b();
        intervalObserver.setResource(cVarB);
        cVarB.d(intervalObserver, this.f79125b, this.f79126c, this.f79127d);
    }
}
