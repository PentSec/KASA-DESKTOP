package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.a;
import retrofit2.c;
import retrofit2.f;

/* JADX INFO: compiled from: Retrofit.java */
/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Method, x<?>> f88233a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Call.Factory f88234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final HttpUrl f88235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<f.a> f88236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<c.a> f88237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Executor f88238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f88239g;

    /* JADX INFO: compiled from: Retrofit.java */
    class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f88240a = s.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object[] f88241b = new Object[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f88242c;

        a(Class cls) {
            this.f88242c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f88241b;
            }
            return this.f88240a.h(method) ? this.f88240a.g(method, this.f88242c, obj, objArr) : w.this.c(method).a(objArr);
        }
    }

    w(Call.Factory factory, HttpUrl httpUrl, List<f.a> list, List<c.a> list2, Executor executor, boolean z11) {
        this.f88234b = factory;
        this.f88235c = httpUrl;
        this.f88236d = list;
        this.f88237e = list2;
        this.f88238f = executor;
        this.f88239g = z11;
    }

    private void j(Class<?> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<?> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls2.getName());
                if (cls2 != cls) {
                    sb2.append(" which is an interface of ");
                    sb2.append(cls.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f88239g) {
            s sVarF = s.f();
            for (Method method : cls.getDeclaredMethods()) {
                if (!sVarF.h(method) && !Modifier.isStatic(method.getModifiers())) {
                    c(method);
                }
            }
        }
    }

    public c<?, ?> a(Type type, Annotation[] annotationArr) {
        return d(null, type, annotationArr);
    }

    public <T> T b(Class<T> cls) {
        j(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    x<?> c(Method method) {
        x<?> xVarB;
        x<?> xVar = this.f88233a.get(method);
        if (xVar != null) {
            return xVar;
        }
        synchronized (this.f88233a) {
            xVarB = this.f88233a.get(method);
            if (xVarB == null) {
                xVarB = x.b(this, method);
                this.f88233a.put(method, xVarB);
            }
        }
        return xVarB;
    }

    public c<?, ?> d(c.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f88237e.indexOf(aVar) + 1;
        int size = this.f88237e.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            c<?, ?> cVarA = this.f88237e.get(i11).a(type, annotationArr, this);
            if (cVarA != null) {
                return cVarA;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f88237e.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f88237e.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f88237e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> e(f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f88236d.indexOf(aVar) + 1;
        int size = this.f88236d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            f<T, RequestBody> fVar = (f<T, RequestBody>) this.f88236d.get(i11).c(type, annotationArr, annotationArr2, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f88236d.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f88236d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f88236d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<ResponseBody, T> f(f.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f88236d.indexOf(aVar) + 1;
        int size = this.f88236d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            f<ResponseBody, T> fVar = (f<ResponseBody, T>) this.f88236d.get(i11).d(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f88236d.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f88236d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f88236d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return e(null, type, annotationArr, annotationArr2);
    }

    public <T> f<ResponseBody, T> h(Type type, Annotation[] annotationArr) {
        return f(null, type, annotationArr);
    }

    public <T> f<T, String> i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f88236d.size();
        for (int i11 = 0; i11 < size; i11++) {
            f<T, String> fVar = (f<T, String>) this.f88236d.get(i11).e(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        return a.d.f88071a;
    }

    /* JADX INFO: compiled from: Retrofit.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f88244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Call.Factory f88245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HttpUrl f88246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<f.a> f88247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<c.a> f88248e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f88249f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f88250g;

        b(s sVar) {
            this.f88247d = new ArrayList();
            this.f88248e = new ArrayList();
            this.f88244a = sVar;
        }

        public b a(c.a aVar) {
            List<c.a> list = this.f88248e;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b b(f.a aVar) {
            List<f.a> list = this.f88247d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return d(HttpUrl.get(str));
        }

        public b d(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            if ("".equals(httpUrl.pathSegments().get(r0.size() - 1))) {
                this.f88246c = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        public w e() {
            if (this.f88246c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            Call.Factory okHttpClient = this.f88245b;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            Call.Factory factory = okHttpClient;
            Executor executorB = this.f88249f;
            if (executorB == null) {
                executorB = this.f88244a.b();
            }
            Executor executor = executorB;
            ArrayList arrayList = new ArrayList(this.f88248e);
            arrayList.addAll(this.f88244a.a(executor));
            ArrayList arrayList2 = new ArrayList(this.f88247d.size() + 1 + this.f88244a.d());
            arrayList2.add(new retrofit2.a());
            arrayList2.addAll(this.f88247d);
            arrayList2.addAll(this.f88244a.c());
            return new w(factory, this.f88246c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.f88250g);
        }

        public b f(Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.f88245b = factory;
            return this;
        }

        public b g(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return f(okHttpClient);
        }

        public b() {
            this(s.f());
        }
    }
}
