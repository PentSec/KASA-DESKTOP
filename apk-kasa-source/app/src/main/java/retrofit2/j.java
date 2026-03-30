package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.a0;

/* JADX INFO: compiled from: HttpServiceMethod.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class j<ResponseT, ReturnT> extends x<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f88103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Call.Factory f88104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f<ResponseBody, ResponseT> f88105c;

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class a<ResponseT, ReturnT> extends j<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.c<ResponseT, ReturnT> f88106d;

        a(u uVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, retrofit2.c<ResponseT, ReturnT> cVar) {
            super(uVar, factory, fVar);
            this.f88106d = cVar;
        }

        @Override // retrofit2.j
        protected ReturnT c(retrofit2.b<ResponseT> bVar, Object[] objArr) {
            return this.f88106d.b(bVar);
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class b<ResponseT> extends j<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.c<ResponseT, retrofit2.b<ResponseT>> f88107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f88108e;

        b(u uVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, retrofit2.c<ResponseT, retrofit2.b<ResponseT>> cVar, boolean z11) {
            super(uVar, factory, fVar);
            this.f88107d = cVar;
            this.f88108e = z11;
        }

        @Override // retrofit2.j
        protected Object c(retrofit2.b<ResponseT> bVar, Object[] objArr) {
            retrofit2.b<ResponseT> bVarB = this.f88107d.b(bVar);
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) objArr[objArr.length - 1];
            try {
                return this.f88108e ? KotlinExtensions.b(bVarB, cVar) : KotlinExtensions.a(bVarB, cVar);
            } catch (Exception e11) {
                return KotlinExtensions.d(e11, cVar);
            }
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class c<ResponseT> extends j<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.c<ResponseT, retrofit2.b<ResponseT>> f88109d;

        c(u uVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, retrofit2.c<ResponseT, retrofit2.b<ResponseT>> cVar) {
            super(uVar, factory, fVar);
            this.f88109d = cVar;
        }

        @Override // retrofit2.j
        protected Object c(retrofit2.b<ResponseT> bVar, Object[] objArr) {
            retrofit2.b<ResponseT> bVarB = this.f88109d.b(bVar);
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.c(bVarB, cVar);
            } catch (Exception e11) {
                return KotlinExtensions.d(e11, cVar);
            }
        }
    }

    j(u uVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar) {
        this.f88103a = uVar;
        this.f88104b = factory;
        this.f88105c = fVar;
    }

    private static <ResponseT, ReturnT> retrofit2.c<ResponseT, ReturnT> d(w wVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (retrofit2.c<ResponseT, ReturnT>) wVar.a(type, annotationArr);
        } catch (RuntimeException e11) {
            throw a0.n(method, e11, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> f<ResponseBody, ResponseT> e(w wVar, Method method, Type type) {
        try {
            return wVar.h(type, method.getAnnotations());
        } catch (RuntimeException e11) {
            throw a0.n(method, e11, "Unable to create converter for %s", type);
        }
    }

    static <ResponseT, ReturnT> j<ResponseT, ReturnT> f(w wVar, Method method, u uVar) {
        Type genericReturnType;
        boolean z11;
        boolean z12 = uVar.f88204k;
        Annotation[] annotations = method.getAnnotations();
        if (z12) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeF = a0.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (a0.h(typeF) == v.class && (typeF instanceof ParameterizedType)) {
                typeF = a0.g(0, (ParameterizedType) typeF);
                z11 = true;
            } else {
                z11 = false;
            }
            genericReturnType = new a0.b(null, retrofit2.b.class, typeF);
            annotations = z.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z11 = false;
        }
        retrofit2.c cVarD = d(wVar, method, genericReturnType, annotations);
        Type typeA = cVarD.a();
        if (typeA == Response.class) {
            throw a0.m(method, "'" + a0.h(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeA == v.class) {
            throw a0.m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (uVar.f88196c.equals("HEAD") && !Void.class.equals(typeA)) {
            throw a0.m(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        f fVarE = e(wVar, method, typeA);
        Call.Factory factory = wVar.f88234b;
        return !z12 ? new a(uVar, factory, fVarE, cVarD) : z11 ? new c(uVar, factory, fVarE, cVarD) : new b(uVar, factory, fVarE, cVarD, false);
    }

    @Override // retrofit2.x
    final ReturnT a(Object[] objArr) {
        return c(new l(this.f88103a, objArr, this.f88104b, this.f88105c), objArr);
    }

    protected abstract ReturnT c(retrofit2.b<ResponseT> bVar, Object[] objArr);
}
