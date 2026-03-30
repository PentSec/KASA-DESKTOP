package pd0;

import android.util.Pair;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tplink.nbu.exception.NbuCloudException;
import io.reactivex.BackpressureStrategy;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import pd0.k;
import pd0.q;
import retrofit2.HttpException;
import retrofit2.c;
import retrofit2.w;
import ze0.b0;
import ze0.c0;
import ze0.x;

/* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k extends c.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Gson f86470c = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zk0.g f86471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q.a f86472b;

    /* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
    static final class a<R> implements retrofit2.c<R, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.c<R, Object> f86473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q.a f86474b;

        a(retrofit2.c<R, Object> cVar, q.a aVar) {
            this.f86473a = cVar;
            this.f86474b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b0 A(x xVar) {
            return xVar.l(new df0.l() { // from class: pd0.h
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f86467a.z((Throwable) obj);
                }
            }).m(new b(1, this.f86474b));
        }

        private Throwable B(Throwable th2) {
            if (th2 instanceof HttpException) {
                retrofit2.v<?> vVarResponse = ((HttpException) th2).response();
                ResponseBody responseBodyD = vVarResponse != null ? vVarResponse.d() : null;
                if (responseBodyD != null) {
                    try {
                        NbuCloudException nbuCloudException = (NbuCloudException) k.f86470c.j(responseBodyD.charStream(), NbuCloudException.class);
                        return nbuCloudException == null ? th2 : nbuCloudException;
                    } catch (JsonSyntaxException unused) {
                    }
                }
            }
            return th2;
        }

        private ze0.f m() {
            return new ze0.f() { // from class: pd0.e
                @Override // ze0.f
                public final ze0.e a(ze0.a aVar) {
                    return this.f86464a.s(aVar);
                }
            };
        }

        private <T> ze0.l<T, T> n() {
            return new ze0.l() { // from class: pd0.b
                @Override // ze0.l
                public final uk0.a a(ze0.h hVar) {
                    return this.f86461a.u(hVar);
                }
            };
        }

        private <T> ze0.p<T, T> o() {
            return new ze0.p() { // from class: pd0.c
                @Override // ze0.p
                public final ze0.o a(ze0.m mVar) {
                    return this.f86462a.w(mVar);
                }
            };
        }

        private <T> ze0.u<T, T> p() {
            return new ze0.u() { // from class: pd0.d
                @Override // ze0.u
                public final ze0.t a(ze0.q qVar) {
                    return this.f86463a.y(qVar);
                }
            };
        }

        private <T> c0<T, T> q() {
            return new c0() { // from class: pd0.a
                @Override // ze0.c0
                public final b0 a(x xVar) {
                    return this.f86460a.A(xVar);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e r(Throwable th2) throws Exception {
            return ze0.a.p(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.e s(ze0.a aVar) {
            return aVar.x(new df0.l() { // from class: pd0.j
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f86469a.r((Throwable) obj);
                }
            }).A(new b(1, this.f86474b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a t(Throwable th2) throws Exception {
            return ze0.h.m(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a u(ze0.h hVar) {
            return hVar.B(new df0.l() { // from class: pd0.f
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f86465a.t((Throwable) obj);
                }
            }).E(new b(1, this.f86474b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.o v(Throwable th2) throws Exception {
            return ze0.m.f(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.o w(ze0.m mVar) {
            return mVar.i(new df0.l() { // from class: pd0.g
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f86466a.v((Throwable) obj);
                }
            }).j(new b(1, this.f86474b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.t x(Throwable th2) throws Exception {
            return ze0.q.L(B(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.t y(ze0.q qVar) {
            return qVar.q0(new df0.l() { // from class: pd0.i
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f86468a.x((Throwable) obj);
                }
            }).D0(new c(1, this.f86474b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b0 z(Throwable th2) throws Exception {
            return x.h(B(th2));
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f86473a.a();
        }

        @Override // retrofit2.c
        public Object b(retrofit2.b<R> bVar) {
            Object objB = this.f86473a.b(bVar);
            return objB instanceof ze0.q ? ((ze0.q) objB).k(p()) : objB instanceof ze0.h ? ((ze0.h) objB).c(n()) : objB instanceof x ? ((x) objB).e(q()) : objB instanceof ze0.m ? ((ze0.m) objB).d(o()) : objB instanceof ze0.a ? ((ze0.a) objB).f(m()) : objB;
        }
    }

    /* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
    public static class b implements df0.l<ze0.h<? extends Throwable>, uk0.a<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f86475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f86476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q.a f86477c;

        protected b(int i11, q.a aVar) {
            this.f86476b = i11;
            this.f86477c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ze0.t d(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? ze0.q.h0(bool2) : ze0.q.L(th2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ uk0.a e(final Throwable th2) throws Exception {
            Object obj;
            Object obj2;
            int i11 = this.f86475a + 1;
            this.f86475a = i11;
            if (i11 > this.f86476b || this.f86477c == null || !(th2 instanceof NbuCloudException)) {
                return ze0.h.m(th2);
            }
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            Pair<Boolean, String> serverUrl = nbuCloudException.getServerUrl();
            if (nbuCloudException.getErrorCode() != 20000 || serverUrl == null || (obj = serverUrl.first) == null || (obj2 = serverUrl.second) == null) {
                return ze0.h.m(th2);
            }
            return this.f86477c.b(((Boolean) obj).booleanValue(), (String) obj2).P(new df0.l() { // from class: pd0.m
                @Override // df0.l
                public final Object apply(Object obj3) {
                    return k.b.d(th2, (Boolean) obj3);
                }
            }).h1(BackpressureStrategy.LATEST);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public uk0.a<?> apply(ze0.h<? extends Throwable> hVar) {
            return hVar.p(new df0.l() { // from class: pd0.l
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f86481a.e((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: NbuCloudCallAdapterFactory.java */
    public static class c implements df0.l<ze0.q<? extends Throwable>, ze0.t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f86478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f86479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q.a f86480c;

        protected c(int i11, q.a aVar) {
            this.f86479b = i11;
            this.f86480c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ze0.t d(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? ze0.q.h0(bool2) : ze0.q.L(th2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.t e(final Throwable th2) throws Exception {
            Object obj;
            Object obj2;
            int i11 = this.f86478a + 1;
            this.f86478a = i11;
            if (i11 > this.f86479b || this.f86480c == null || !(th2 instanceof NbuCloudException)) {
                return ze0.q.L(th2);
            }
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            Pair<Boolean, String> serverUrl = nbuCloudException.getServerUrl();
            if (nbuCloudException.getErrorCode() != 20000 || serverUrl == null || (obj = serverUrl.first) == null || (obj2 = serverUrl.second) == null) {
                return ze0.q.L(th2);
            }
            return this.f86480c.b(((Boolean) obj).booleanValue(), (String) obj2).P(new df0.l() { // from class: pd0.o
                @Override // df0.l
                public final Object apply(Object obj3) {
                    return k.c.d(th2, (Boolean) obj3);
                }
            });
        }

        @Override // df0.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ze0.q<?> apply(ze0.q<? extends Throwable> qVar) {
            return qVar.P(new df0.l() { // from class: pd0.n
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f86483a.e((Throwable) obj);
                }
            });
        }
    }

    public k(q.a aVar) {
        this(zk0.g.d(), aVar);
    }

    @Override // retrofit2.c.a
    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, w wVar) {
        return new a(this.f86471a.a(type, annotationArr, wVar), this.f86472b);
    }

    public k(zk0.g gVar, q.a aVar) {
        this.f86471a = gVar;
        this.f86472b = aVar;
    }
}
