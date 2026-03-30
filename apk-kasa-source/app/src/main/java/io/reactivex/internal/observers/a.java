package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import ze0.v;

/* JADX INFO: compiled from: BasicFuseableObserver.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T, R> implements v<T>, gf0.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final v<? super R> f78882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected io.reactivex.disposables.b f78883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected gf0.d<T> f78884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f78885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f78886e;

    public a(v<? super R> vVar) {
        this.f78882a = vVar;
    }

    protected boolean b() {
        return true;
    }

    protected final void c(Throwable th2) {
        io.reactivex.exceptions.a.b(th2);
        this.f78883b.dispose();
        onError(th2);
    }

    @Override // gf0.i
    public void clear() {
        this.f78884c.clear();
    }

    protected final int d(int i11) {
        gf0.d<T> dVar = this.f78884c;
        if (dVar == null || (i11 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = dVar.requestFusion(i11);
        if (iRequestFusion != 0) {
            this.f78886e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.f78883b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f78883b.isDisposed();
    }

    @Override // gf0.i
    public boolean isEmpty() {
        return this.f78884c.isEmpty();
    }

    @Override // gf0.i
    public final boolean offer(R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // ze0.v
    public void onComplete() {
        if (this.f78885d) {
            return;
        }
        this.f78885d = true;
        this.f78882a.onComplete();
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        if (this.f78885d) {
            if0.a.r(th2);
        } else {
            this.f78885d = true;
            this.f78882a.onError(th2);
        }
    }

    @Override // ze0.v
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f78883b, bVar)) {
            this.f78883b = bVar;
            if (bVar instanceof gf0.d) {
                this.f78884c = (gf0.d) bVar;
            }
            if (b()) {
                this.f78882a.onSubscribe(this);
                a();
            }
        }
    }

    protected void a() {
    }
}
