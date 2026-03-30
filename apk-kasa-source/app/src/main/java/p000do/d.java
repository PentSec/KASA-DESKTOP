package p000do;

import com.google.common.util.concurrent.f;
import com.google.common.util.concurrent.g;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.l;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FutureImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class d<T> extends f<T> implements p000do.b<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Executor f74834b = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l<T> f74835a;

    /* JADX INFO: compiled from: FutureImpl.java */
    class a implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f74836a;

        a(c cVar) {
            this.f74836a = cVar;
        }

        @Override // com.google.common.util.concurrent.g
        public void a(Throwable th2) {
            this.f74836a.a(th2);
        }

        @Override // com.google.common.util.concurrent.g
        public void onSuccess(T t11) {
            this.f74836a.onSuccess(t11);
        }
    }

    private d(l<T> lVar) {
        this.f74835a = lVar;
    }

    static <T> p000do.b<T> h(l<T> lVar) {
        return new d(lVar);
    }

    private c<T> i(f<? super T> fVar) {
        return new b(fVar);
    }

    private static <T> g<T> k(c<T> cVar) {
        return new a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.x
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l<T> delegate() {
        return this.f74835a;
    }

    @Override // p000do.b
    public void c(c<? super T> cVar) {
        g(cVar, f74834b);
    }

    @Override // p000do.b
    public void f(f<? super T> fVar) {
        c(i(fVar));
    }

    public void g(c<? super T> cVar, Executor executor) {
        h.a(this.f74835a, k(cVar), executor);
    }

    /* JADX INFO: compiled from: FutureImpl.java */
    class b implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f74837a;

        b(f fVar) {
            this.f74837a = fVar;
        }

        @Override // p000do.c
        public void onSuccess(T t11) {
            this.f74837a.onSuccess(t11);
        }

        @Override // p000do.c
        public void a(Throwable th2) {
        }
    }
}
