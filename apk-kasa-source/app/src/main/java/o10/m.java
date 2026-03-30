package o10;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tplink.libcloud.exception.NbuCloudException;
import io.reactivex.BackpressureStrategy;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.c;
import retrofit2.v;
import retrofit2.w;
import ze0.b0;
import ze0.c0;
import ze0.t;
import ze0.u;
import ze0.x;

/* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public final class m extends c.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Gson f83809c = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o10.b f83810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zk0.g f83811b;

    /* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
    static final class a<R> implements retrofit2.c<R, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.c<R, Object> f83812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o10.b f83813b;

        a(retrofit2.c<R, Object> cVar, o10.b bVar) {
            this.f83812a = cVar;
            this.f83813b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b0 A(x xVar) {
            return xVar.l(new df0.l() { // from class: o10.l
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f83808a.z((Throwable) obj);
                }
            }).m(new b(1, this.f83813b));
        }

        private Throwable B(Throwable th2) {
            if (th2 instanceof HttpException) {
                v<?> vVarResponse = ((HttpException) th2).response();
                ResponseBody responseBodyD = vVarResponse != null ? vVarResponse.d() : null;
                if (responseBodyD != null) {
                    try {
                        NbuCloudException nbuCloudException = (NbuCloudException) m.f83809c.j(responseBodyD.charStream(), NbuCloudException.class);
                        return nbuCloudException == null ? th2 : nbuCloudException;
                    } catch (JsonSyntaxException unused) {
                    }
                }
            }
            return th2;
        }

        private ze0.f m() {
            return new ze0.f() { // from class: o10.c
                @Override // ze0.f
                public final ze0.e a(ze0.a aVar) {
                    return this.f83799a.s(aVar);
                }
            };
        }

        private <T> ze0.l<T, T> n() {
            return new ze0.l() { // from class: o10.g
                @Override // ze0.l
                public final uk0.a a(ze0.h hVar) {
                    return this.f83803a.u(hVar);
                }
            };
        }

        private <T> ze0.p<T, T> o() {
            return new ze0.p() { // from class: o10.e
                @Override // ze0.p
                public final ze0.o a(ze0.m mVar) {
                    return this.f83801a.w(mVar);
                }
            };
        }

        private <T> u<T, T> p() {
            return new u() { // from class: o10.f
                @Override // ze0.u
                public final t a(ze0.q qVar) {
                    return this.f83802a.y(qVar);
                }
            };
        }

        private <T> c0<T, T> q() {
            return new c0() { // from class: o10.d
                @Override // ze0.c0
                public final b0 a(x xVar) {
                    return this.f83800a.A(xVar);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e r(Throwable th2) throws Exception {
            return ze0.a.p(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e s(ze0.a aVar) {
            return aVar.x(new df0.l() { // from class: o10.j
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f83806a.r((Throwable) obj);
                }
            }).A(new b(1, this.f83813b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a t(Throwable th2) throws Exception {
            return ze0.h.m(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a u(ze0.h hVar) {
            return hVar.B(new df0.l() { // from class: o10.k
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f83807a.t((Throwable) obj);
                }
            }).E(new b(1, this.f83813b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.o v(Throwable th2) throws Exception {
            return ze0.m.f(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.o w(ze0.m mVar) {
            return mVar.i(new df0.l() { // from class: o10.i
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f83805a.v((Throwable) obj);
                }
            }).j(new b(1, this.f83813b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t x(Throwable th2) throws Exception {
            return ze0.q.L(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t y(ze0.q qVar) {
            return qVar.q0(new df0.l() { // from class: o10.h
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f83804a.x((Throwable) obj);
                }
            }).D0(new c(1, this.f83813b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b0 z(Throwable th2) throws Exception {
            return x.h(B(th2));
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f83812a.a();
        }

        @Override // retrofit2.c
        public Object b(retrofit2.b<R> bVar) {
            Object objB = this.f83812a.b(bVar);
            return objB instanceof ze0.q ? ((ze0.q) objB).k(p()) : objB instanceof ze0.h ? ((ze0.h) objB).c(n()) : objB instanceof x ? ((x) objB).e(q()) : objB instanceof ze0.m ? ((ze0.m) objB).d(o()) : objB instanceof ze0.a ? ((ze0.a) objB).f(m()) : objB;
        }
    }

    /* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
    public static class b implements df0.l<ze0.h<? extends Throwable>, uk0.a<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f83814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f83815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o10.b f83816c;

        protected b(int i11, o10.b bVar) {
            this.f83815b = i11;
            this.f83816c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a c(Throwable th2) throws Exception {
            int i11 = this.f83814a + 1;
            this.f83814a = i11;
            if (i11 > this.f83815b || !(th2 instanceof NbuCloudException)) {
                return ze0.h.m(th2);
            }
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            String serverUrl = nbuCloudException.getServerUrl();
            return (serverUrl == null || nbuCloudException.getErrorCode() != 20000) ? ze0.h.m(th2) : this.f83816c.b(serverUrl).h1(BackpressureStrategy.LATEST);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public uk0.a<?> apply(ze0.h<? extends Throwable> hVar) {
            return hVar.p(new df0.l() { // from class: o10.n
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f83820a.c((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
    public static class c implements df0.l<ze0.q<? extends Throwable>, t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f83817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f83818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o10.b f83819c;

        protected c(int i11, o10.b bVar) {
            this.f83818b = i11;
            this.f83819c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(Throwable th2) throws Exception {
            int i11 = this.f83817a + 1;
            this.f83817a = i11;
            if (i11 > this.f83818b || !(th2 instanceof NbuCloudException)) {
                return ze0.q.L(th2);
            }
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            String serverUrl = nbuCloudException.getServerUrl();
            return (serverUrl == null || nbuCloudException.getErrorCode() != 20000) ? ze0.q.L(th2) : this.f83819c.b(serverUrl);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.q<?> apply(ze0.q<? extends Throwable> qVar) {
            return qVar.P(new df0.l() { // from class: o10.o
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f83821a.c((Throwable) obj);
                }
            });
        }
    }

    public m(o10.b bVar, zk0.g gVar) {
        this.f83810a = bVar;
        this.f83811b = gVar;
    }

    @Override // retrofit2.c.a
    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, w wVar) {
        return new a(this.f83811b.a(type, annotationArr, wVar), this.f83810a);
    }
}
