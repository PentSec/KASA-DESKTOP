package r7;

import androidx.annotation.NonNull;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.c;
import retrofit2.w;
import ze0.b0;
import ze0.c0;
import ze0.t;
import ze0.u;
import ze0.x;

/* JADX INFO: compiled from: CloudCallAdapterFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zk0.g f87738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f87739b;

    /* JADX INFO: compiled from: CloudCallAdapterFactory.java */
    final class a<R> implements retrofit2.c<R, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.c<R, Object> f87740a;

        a(retrofit2.c<R, Object> cVar) {
            this.f87740a = cVar;
        }

        private ze0.f j() {
            return new ze0.f() { // from class: r7.c
                @Override // ze0.f
                public final ze0.e a(ze0.a aVar) {
                    return this.f87733a.o(aVar);
                }
            };
        }

        private ze0.l<Object, Object> k() {
            return new ze0.l() { // from class: r7.b
                @Override // ze0.l
                public final uk0.a a(ze0.h hVar) {
                    return this.f87732a.p(hVar);
                }
            };
        }

        private ze0.p<Object, Object> l() {
            return new ze0.p() { // from class: r7.d
                @Override // ze0.p
                public final ze0.o a(ze0.m mVar) {
                    return this.f87734a.q(mVar);
                }
            };
        }

        private u<Object, Object> m() {
            return new u() { // from class: r7.e
                @Override // ze0.u
                public final t a(ze0.q qVar) {
                    return this.f87735a.r(qVar);
                }
            };
        }

        private c0<Object, Object> n() {
            return new c0() { // from class: r7.a
                @Override // ze0.c0
                public final b0 a(x xVar) {
                    return this.f87731a.s(xVar);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e o(ze0.a aVar) {
            return aVar.A(h.this.new d(1)).m(w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a p(ze0.h hVar) {
            return hVar.o(v()).E(h.this.new d(1)).j(w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.o q(ze0.m mVar) {
            return mVar.g(v()).j(h.this.new d(1)).e(w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t r(ze0.q qVar) {
            return qVar.N(v()).D0(h.this.new e(1)).E(w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b0 s(x xVar) {
            return xVar.j(v()).n().m(h.this.new d(1)).g(w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean t(Object obj) throws Exception {
            if (h.this.f87739b != null) {
                h.this.f87739b.W();
            }
            if (!(obj instanceof CloudResult)) {
                return true;
            }
            CloudResult cloudResult = (CloudResult) obj;
            if (cloudResult.getErrorCode() == 0) {
                return true;
            }
            throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(Throwable th2) throws Exception {
            if (h.this.f87739b != null) {
                h.this.f87739b.m(th2);
            }
        }

        private df0.n<Object> v() {
            return new df0.n() { // from class: r7.g
                @Override // df0.n
                public final boolean test(Object obj) {
                    return this.f87737a.t(obj);
                }
            };
        }

        private df0.g<Throwable> w() {
            return new df0.g() { // from class: r7.f
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87736a.u((Throwable) obj);
                }
            };
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f87740a.a();
        }

        @Override // retrofit2.c
        public Object b(retrofit2.b<R> bVar) {
            Object objB = this.f87740a.b(bVar);
            return objB instanceof ze0.q ? ((ze0.q) objB).k(m()) : objB instanceof ze0.h ? ((ze0.h) objB).c(k()) : objB instanceof x ? ((x) objB).e(n()) : objB instanceof ze0.m ? ((ze0.m) objB).d(l()) : objB instanceof ze0.a ? ((ze0.a) objB).f(j()) : objB;
        }
    }

    /* JADX INFO: compiled from: CloudCallAdapterFactory.java */
    public interface b {
        void W();

        void m(Throwable th2);
    }

    /* JADX INFO: compiled from: CloudCallAdapterFactory.java */
    public interface c {
    }

    /* JADX INFO: compiled from: CloudCallAdapterFactory.java */
    final class d implements df0.l<ze0.h<? extends Throwable>, uk0.a<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f87742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f87743b;

        public d(int i11) {
            this.f87743b = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a c(Throwable th2) throws Exception {
            int i11 = this.f87742a + 1;
            this.f87742a = i11;
            if (i11 <= this.f87743b) {
                h.e(h.this);
            }
            return ze0.h.m(th2);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public uk0.a<?> apply(@NonNull ze0.h<? extends Throwable> hVar) {
            return hVar.p(new df0.l() { // from class: r7.i
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f87748a.c((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: CloudCallAdapterFactory.java */
    final class e implements df0.l<ze0.q<? extends Throwable>, t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f87745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f87746b;

        public e(int i11) {
            this.f87746b = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(Throwable th2) throws Exception {
            int i11 = this.f87745a + 1;
            this.f87745a = i11;
            if (i11 <= this.f87746b) {
                h.e(h.this);
            }
            return ze0.q.L(th2);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t<?> apply(@NonNull ze0.q<? extends Throwable> qVar) {
            return qVar.P(new df0.l() { // from class: r7.j
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f87749a.c((Throwable) obj);
                }
            });
        }
    }

    public h(b bVar, c cVar) {
        this(zk0.g.d(), bVar, cVar);
    }

    static /* synthetic */ c e(h hVar) {
        hVar.getClass();
        return null;
    }

    @Override // retrofit2.c.a
    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, w wVar) {
        return new a(this.f87738a.a(type, annotationArr, wVar));
    }

    public h(zk0.g gVar, b bVar, c cVar) {
        this.f87738a = gVar;
        this.f87739b = bVar;
    }
}
