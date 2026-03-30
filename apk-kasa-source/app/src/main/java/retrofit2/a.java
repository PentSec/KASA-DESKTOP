package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.f;

/* JADX INFO: compiled from: BuiltInConverters.java */
/* JADX INFO: loaded from: classes8.dex */
final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f88067a = true;

    /* JADX INFO: renamed from: retrofit2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class C0705a implements retrofit2.f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0705a f88068a = new C0705a();

        C0705a() {
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) throws IOException {
            try {
                return a0.a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class d implements retrofit2.f<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f88071a = new d();

        d() {
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class e implements retrofit2.f<ResponseBody, pf0.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f88072a = new e();

        e() {
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public pf0.j convert(ResponseBody responseBody) {
            responseBody.close();
            return pf0.j.f86523a;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class f implements retrofit2.f<ResponseBody, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f88073a = new f();

        f() {
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    a() {
    }

    @Override // retrofit2.f.a
    public retrofit2.f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, w wVar) {
        if (RequestBody.class.isAssignableFrom(a0.h(type))) {
            return b.f88069a;
        }
        return null;
    }

    @Override // retrofit2.f.a
    public retrofit2.f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, w wVar) {
        if (type == ResponseBody.class) {
            return a0.l(annotationArr, cl0.w.class) ? c.f88070a : C0705a.f88068a;
        }
        if (type == Void.class) {
            return f.f88073a;
        }
        if (!this.f88067a || type != pf0.j.class) {
            return null;
        }
        try {
            return e.f88072a;
        } catch (NoClassDefFoundError unused) {
            this.f88067a = false;
            return null;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class b implements retrofit2.f<RequestBody, RequestBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f88069a = new b();

        b() {
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class c implements retrofit2.f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f88070a = new c();

        c() {
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }
}
