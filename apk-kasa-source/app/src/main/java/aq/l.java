package aq;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tplink.iot.cloud.exception.IoTCloudException;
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

/* JADX INFO: compiled from: IoTCloudCallAdapterFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends c.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Gson f826c = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zk0.g f827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o10.b f828b;

    /* JADX INFO: compiled from: IoTCloudCallAdapterFactory.java */
    final class a<R> implements retrofit2.c<R, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.c<R, Object> f829a;

        a(retrofit2.c<R, Object> cVar) {
            this.f829a = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b0 A(x xVar) {
            return xVar.l(new df0.l() { // from class: aq.h
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f822a.z((Throwable) obj);
                }
            }).m(new b(1, l.this.f828b));
        }

        private Throwable B(Throwable th2) {
            v<?> vVarResponse;
            ResponseBody responseBodyD;
            if ((th2 instanceof HttpException) && (vVarResponse = ((HttpException) th2).response()) != null && (responseBodyD = vVarResponse.d()) != null) {
                try {
                    return (Throwable) l.f826c.j(responseBodyD.charStream(), IoTCloudException.class);
                } catch (JsonSyntaxException unused) {
                }
            }
            return th2;
        }

        private ze0.f m() {
            return new ze0.f() { // from class: aq.f
                @Override // ze0.f
                public final ze0.e a(ze0.a aVar) {
                    return this.f820a.s(aVar);
                }
            };
        }

        private ze0.l<Object, Object> n() {
            return new ze0.l() { // from class: aq.b
                @Override // ze0.l
                public final uk0.a a(ze0.h hVar) {
                    return this.f816a.u(hVar);
                }
            };
        }

        private ze0.p<Object, Object> o() {
            return new ze0.p() { // from class: aq.e
                @Override // ze0.p
                public final ze0.o a(ze0.m mVar) {
                    return this.f819a.w(mVar);
                }
            };
        }

        private u<Object, Object> p() {
            return new u() { // from class: aq.d
                @Override // ze0.u
                public final t a(ze0.q qVar) {
                    return this.f818a.y(qVar);
                }
            };
        }

        private c0<Object, Object> q() {
            return new c0() { // from class: aq.c
                @Override // ze0.c0
                public final b0 a(x xVar) {
                    return this.f817a.A(xVar);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e r(Throwable th2) throws Exception {
            return ze0.a.p(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e s(ze0.a aVar) {
            return aVar.x(new df0.l() { // from class: aq.j
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f824a.r((Throwable) obj);
                }
            }).A(new b(1, l.this.f828b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a t(Throwable th2) throws Exception {
            return ze0.h.m(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a u(ze0.h hVar) {
            return hVar.B(new df0.l() { // from class: aq.i
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f823a.t((Throwable) obj);
                }
            }).E(new b(1, l.this.f828b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.o v(Throwable th2) throws Exception {
            return ze0.m.f(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.o w(ze0.m mVar) {
            return mVar.i(new df0.l() { // from class: aq.k
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f825a.v((Throwable) obj);
                }
            }).j(new b(1, l.this.f828b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t x(Throwable th2) throws Exception {
            return ze0.q.L(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t y(ze0.q qVar) {
            return qVar.q0(new df0.l() { // from class: aq.g
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f821a.x((Throwable) obj);
                }
            }).D0(new c(1, l.this.f828b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b0 z(Throwable th2) throws Exception {
            return x.h(B(th2));
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f829a.a();
        }

        @Override // retrofit2.c
        public Object b(retrofit2.b<R> bVar) {
            Object objB = this.f829a.b(bVar);
            return objB instanceof ze0.q ? ((ze0.q) objB).k(p()) : objB instanceof ze0.h ? ((ze0.h) objB).c(n()) : objB instanceof x ? ((x) objB).e(q()) : objB instanceof ze0.m ? ((ze0.m) objB).d(o()) : objB instanceof ze0.a ? ((ze0.a) objB).f(m()) : objB;
        }
    }

    /* JADX INFO: compiled from: IoTCloudCallAdapterFactory.java */
    public static class b implements df0.l<ze0.h<? extends Throwable>, uk0.a<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o10.b f833c;

        protected b(int i11, o10.b bVar) {
            this.f832b = i11;
            this.f833c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a c(Throwable th2) throws Exception {
            int i11 = this.f831a + 1;
            this.f831a = i11;
            if (i11 > this.f832b || this.f833c == null || !(th2 instanceof IoTCloudException)) {
                return ze0.h.m(th2);
            }
            IoTCloudException ioTCloudException = (IoTCloudException) th2;
            String serverUrl = ioTCloudException.getServerUrl();
            return (serverUrl == null || ioTCloudException.getCode() != 20000) ? ze0.h.m(th2) : this.f833c.b(serverUrl).h1(BackpressureStrategy.LATEST);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public uk0.a<?> apply(ze0.h<? extends Throwable> hVar) {
            return hVar.p(new df0.l() { // from class: aq.m
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f837a.c((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: IoTCloudCallAdapterFactory.java */
    public static class c implements df0.l<ze0.q<? extends Throwable>, t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o10.b f836c;

        protected c(int i11, o10.b bVar) {
            this.f835b = i11;
            this.f836c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(Throwable th2) throws Exception {
            int i11 = this.f834a + 1;
            this.f834a = i11;
            if (i11 > this.f835b || this.f836c == null || !(th2 instanceof IoTCloudException)) {
                return ze0.q.L(th2);
            }
            IoTCloudException ioTCloudException = (IoTCloudException) th2;
            String serverUrl = ioTCloudException.getServerUrl();
            return (serverUrl == null || ioTCloudException.getCode() != 20000) ? ze0.q.L(th2) : this.f836c.b(serverUrl);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.q<?> apply(ze0.q<? extends Throwable> qVar) {
            return qVar.P(new df0.l() { // from class: aq.n
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f838a.c((Throwable) obj);
                }
            });
        }
    }

    public l(o10.b bVar) {
        this(zk0.g.d(), bVar);
    }

    @Override // retrofit2.c.a
    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, w wVar) {
        return new a(this.f827a.a(type, annotationArr, wVar));
    }

    public l(zk0.g gVar, o10.b bVar) {
        this.f827a = gVar;
        this.f828b = bVar;
    }
}
