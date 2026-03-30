package retrofit2;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import retrofit2.n;

/* JADX INFO: compiled from: RequestFactory.java */
/* JADX INFO: loaded from: classes8.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f88194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpUrl f88195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f88196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f88197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Headers f88198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MediaType f88199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f88200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f88201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f88202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n<?>[] f88203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f88204k;

    /* JADX INFO: compiled from: RequestFactory.java */
    static final class a {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final Pattern f88205x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final Pattern f88206y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w f88207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f88208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Annotation[] f88209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Annotation[][] f88210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Type[] f88211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f88212f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f88213g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f88214h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f88215i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f88216j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f88217k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f88218l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f88219m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f88220n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f88221o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f88222p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f88223q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        String f88224r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Headers f88225s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        MediaType f88226t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Set<String> f88227u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        n<?>[] f88228v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f88229w;

        a(w wVar, Method method) {
            this.f88207a = wVar;
            this.f88208b = method;
            this.f88209c = method.getAnnotations();
            this.f88211e = method.getGenericParameterTypes();
            this.f88210d = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        private Headers c(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw a0.m(this.f88208b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f88226t = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e11) {
                        throw a0.n(this.f88208b, e11, "Malformed content type: %s", strTrim);
                    }
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        private void d(String str, String str2, boolean z11) {
            String str3 = this.f88220n;
            if (str3 != null) {
                throw a0.m(this.f88208b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f88220n = str;
            this.f88221o = z11;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f88205x.matcher(strSubstring).find()) {
                    throw a0.m(this.f88208b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f88224r = str2;
            this.f88227u = h(str2);
        }

        private void e(Annotation annotation) {
            if (annotation instanceof cl0.b) {
                d("DELETE", ((cl0.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof cl0.f) {
                d(SSLClient.HTTP_GET, ((cl0.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof cl0.g) {
                d("HEAD", ((cl0.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof cl0.n) {
                d("PATCH", ((cl0.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof cl0.o) {
                d(SSLClient.HTTP_POST, ((cl0.o) annotation).value(), true);
                return;
            }
            if (annotation instanceof cl0.p) {
                d(SSLClient.HTTP_PUT, ((cl0.p) annotation).value(), true);
                return;
            }
            if (annotation instanceof cl0.m) {
                d("OPTIONS", ((cl0.m) annotation).value(), false);
                return;
            }
            if (annotation instanceof cl0.h) {
                cl0.h hVar = (cl0.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof cl0.k) {
                String[] strArrValue = ((cl0.k) annotation).value();
                if (strArrValue.length == 0) {
                    throw a0.m(this.f88208b, "@Headers annotation is empty.", new Object[0]);
                }
                this.f88225s = c(strArrValue);
                return;
            }
            if (annotation instanceof cl0.l) {
                if (this.f88222p) {
                    throw a0.m(this.f88208b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f88223q = true;
            } else if (annotation instanceof cl0.e) {
                if (this.f88223q) {
                    throw a0.m(this.f88208b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f88222p = true;
            }
        }

        private n<?> f(int i11, Type type, Annotation[] annotationArr, boolean z11) {
            n<?> nVar;
            if (annotationArr != null) {
                nVar = null;
                for (Annotation annotation : annotationArr) {
                    n<?> nVarG = g(i11, type, annotationArr, annotation);
                    if (nVarG != null) {
                        if (nVar != null) {
                            throw a0.o(this.f88208b, i11, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        nVar = nVarG;
                    }
                }
            } else {
                nVar = null;
            }
            if (nVar != null) {
                return nVar;
            }
            if (z11) {
                try {
                    if (a0.h(type) == kotlin.coroutines.c.class) {
                        this.f88229w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw a0.o(this.f88208b, i11, "No Retrofit annotation found.", new Object[0]);
        }

        private n<?> g(int i11, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof cl0.y) {
                j(i11, type);
                if (this.f88219m) {
                    throw a0.o(this.f88208b, i11, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f88215i) {
                    throw a0.o(this.f88208b, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f88216j) {
                    throw a0.o(this.f88208b, i11, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f88217k) {
                    throw a0.o(this.f88208b, i11, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f88218l) {
                    throw a0.o(this.f88208b, i11, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f88224r != null) {
                    throw a0.o(this.f88208b, i11, "@Url cannot be used with @%s URL", this.f88220n);
                }
                this.f88219m = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new n.p(this.f88208b, i11);
                }
                throw a0.o(this.f88208b, i11, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof cl0.s) {
                j(i11, type);
                if (this.f88216j) {
                    throw a0.o(this.f88208b, i11, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f88217k) {
                    throw a0.o(this.f88208b, i11, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f88218l) {
                    throw a0.o(this.f88208b, i11, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f88219m) {
                    throw a0.o(this.f88208b, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f88224r == null) {
                    throw a0.o(this.f88208b, i11, "@Path can only be used with relative url on @%s", this.f88220n);
                }
                this.f88215i = true;
                cl0.s sVar = (cl0.s) annotation;
                String strValue = sVar.value();
                i(i11, strValue);
                return new n.k(this.f88208b, i11, strValue, this.f88207a.i(type, annotationArr), sVar.encoded());
            }
            if (annotation instanceof cl0.t) {
                j(i11, type);
                cl0.t tVar = (cl0.t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsH = a0.h(type);
                this.f88216j = true;
                if (!Iterable.class.isAssignableFrom(clsH)) {
                    return clsH.isArray() ? new n.l(strValue2, this.f88207a.i(a(clsH.getComponentType()), annotationArr), zEncoded).b() : new n.l(strValue2, this.f88207a.i(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new n.l(strValue2, this.f88207a.i(a0.g(0, (ParameterizedType) type), annotationArr), zEncoded).c();
                }
                throw a0.o(this.f88208b, i11, clsH.getSimpleName() + " must include generic type (e.g., " + clsH.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof cl0.v) {
                j(i11, type);
                boolean zEncoded2 = ((cl0.v) annotation).encoded();
                Class<?> clsH2 = a0.h(type);
                this.f88217k = true;
                if (!Iterable.class.isAssignableFrom(clsH2)) {
                    return clsH2.isArray() ? new n.C0707n(this.f88207a.i(a(clsH2.getComponentType()), annotationArr), zEncoded2).b() : new n.C0707n(this.f88207a.i(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new n.C0707n(this.f88207a.i(a0.g(0, (ParameterizedType) type), annotationArr), zEncoded2).c();
                }
                throw a0.o(this.f88208b, i11, clsH2.getSimpleName() + " must include generic type (e.g., " + clsH2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof cl0.u) {
                j(i11, type);
                Class<?> clsH3 = a0.h(type);
                this.f88218l = true;
                if (!Map.class.isAssignableFrom(clsH3)) {
                    throw a0.o(this.f88208b, i11, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeI = a0.i(type, clsH3, Map.class);
                if (!(typeI instanceof ParameterizedType)) {
                    throw a0.o(this.f88208b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeI;
                Type typeG = a0.g(0, parameterizedType);
                if (String.class == typeG) {
                    return new n.m(this.f88208b, i11, this.f88207a.i(a0.g(1, parameterizedType), annotationArr), ((cl0.u) annotation).encoded());
                }
                throw a0.o(this.f88208b, i11, "@QueryMap keys must be of type String: " + typeG, new Object[0]);
            }
            if (annotation instanceof cl0.i) {
                j(i11, type);
                String strValue3 = ((cl0.i) annotation).value();
                Class<?> clsH4 = a0.h(type);
                if (!Iterable.class.isAssignableFrom(clsH4)) {
                    return clsH4.isArray() ? new n.f(strValue3, this.f88207a.i(a(clsH4.getComponentType()), annotationArr)).b() : new n.f(strValue3, this.f88207a.i(type, annotationArr));
                }
                if (type instanceof ParameterizedType) {
                    return new n.f(strValue3, this.f88207a.i(a0.g(0, (ParameterizedType) type), annotationArr)).c();
                }
                throw a0.o(this.f88208b, i11, clsH4.getSimpleName() + " must include generic type (e.g., " + clsH4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof cl0.j) {
                if (type == Headers.class) {
                    return new n.h(this.f88208b, i11);
                }
                j(i11, type);
                Class<?> clsH5 = a0.h(type);
                if (!Map.class.isAssignableFrom(clsH5)) {
                    throw a0.o(this.f88208b, i11, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeI2 = a0.i(type, clsH5, Map.class);
                if (!(typeI2 instanceof ParameterizedType)) {
                    throw a0.o(this.f88208b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeI2;
                Type typeG2 = a0.g(0, parameterizedType2);
                if (String.class == typeG2) {
                    return new n.g(this.f88208b, i11, this.f88207a.i(a0.g(1, parameterizedType2), annotationArr));
                }
                throw a0.o(this.f88208b, i11, "@HeaderMap keys must be of type String: " + typeG2, new Object[0]);
            }
            if (annotation instanceof cl0.c) {
                j(i11, type);
                if (!this.f88222p) {
                    throw a0.o(this.f88208b, i11, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                cl0.c cVar = (cl0.c) annotation;
                String strValue4 = cVar.value();
                boolean zEncoded3 = cVar.encoded();
                this.f88212f = true;
                Class<?> clsH6 = a0.h(type);
                if (!Iterable.class.isAssignableFrom(clsH6)) {
                    return clsH6.isArray() ? new n.d(strValue4, this.f88207a.i(a(clsH6.getComponentType()), annotationArr), zEncoded3).b() : new n.d(strValue4, this.f88207a.i(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new n.d(strValue4, this.f88207a.i(a0.g(0, (ParameterizedType) type), annotationArr), zEncoded3).c();
                }
                throw a0.o(this.f88208b, i11, clsH6.getSimpleName() + " must include generic type (e.g., " + clsH6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof cl0.d) {
                j(i11, type);
                if (!this.f88222p) {
                    throw a0.o(this.f88208b, i11, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsH7 = a0.h(type);
                if (!Map.class.isAssignableFrom(clsH7)) {
                    throw a0.o(this.f88208b, i11, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeI3 = a0.i(type, clsH7, Map.class);
                if (!(typeI3 instanceof ParameterizedType)) {
                    throw a0.o(this.f88208b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeI3;
                Type typeG3 = a0.g(0, parameterizedType3);
                if (String.class == typeG3) {
                    f fVarI = this.f88207a.i(a0.g(1, parameterizedType3), annotationArr);
                    this.f88212f = true;
                    return new n.e(this.f88208b, i11, fVarI, ((cl0.d) annotation).encoded());
                }
                throw a0.o(this.f88208b, i11, "@FieldMap keys must be of type String: " + typeG3, new Object[0]);
            }
            if (annotation instanceof cl0.q) {
                j(i11, type);
                if (!this.f88223q) {
                    throw a0.o(this.f88208b, i11, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                cl0.q qVar = (cl0.q) annotation;
                this.f88213g = true;
                String strValue5 = qVar.value();
                Class<?> clsH8 = a0.h(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsH8)) {
                        if (clsH8.isArray()) {
                            if (MultipartBody.Part.class.isAssignableFrom(clsH8.getComponentType())) {
                                return n.o.f88171a.b();
                            }
                            throw a0.o(this.f88208b, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (MultipartBody.Part.class.isAssignableFrom(clsH8)) {
                            return n.o.f88171a;
                        }
                        throw a0.o(this.f88208b, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (MultipartBody.Part.class.isAssignableFrom(a0.h(a0.g(0, (ParameterizedType) type)))) {
                            return n.o.f88171a.c();
                        }
                        throw a0.o(this.f88208b, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw a0.o(this.f88208b, i11, clsH8.getSimpleName() + " must include generic type (e.g., " + clsH8.getSimpleName() + "<String>)", new Object[0]);
                }
                Headers headersOf = Headers.of("Content-Disposition", "form-data; name=\"" + strValue5 + SSLClient.DOUBLE_QUOTATION, HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, qVar.encoding());
                if (!Iterable.class.isAssignableFrom(clsH8)) {
                    if (!clsH8.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsH8)) {
                            throw a0.o(this.f88208b, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new n.i(this.f88208b, i11, headersOf, this.f88207a.g(type, annotationArr, this.f88209c));
                    }
                    Class<?> clsA = a(clsH8.getComponentType());
                    if (MultipartBody.Part.class.isAssignableFrom(clsA)) {
                        throw a0.o(this.f88208b, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new n.i(this.f88208b, i11, headersOf, this.f88207a.g(clsA, annotationArr, this.f88209c)).b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeG4 = a0.g(0, (ParameterizedType) type);
                    if (MultipartBody.Part.class.isAssignableFrom(a0.h(typeG4))) {
                        throw a0.o(this.f88208b, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new n.i(this.f88208b, i11, headersOf, this.f88207a.g(typeG4, annotationArr, this.f88209c)).c();
                }
                throw a0.o(this.f88208b, i11, clsH8.getSimpleName() + " must include generic type (e.g., " + clsH8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof cl0.r) {
                j(i11, type);
                if (!this.f88223q) {
                    throw a0.o(this.f88208b, i11, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f88213g = true;
                Class<?> clsH9 = a0.h(type);
                if (!Map.class.isAssignableFrom(clsH9)) {
                    throw a0.o(this.f88208b, i11, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeI4 = a0.i(type, clsH9, Map.class);
                if (!(typeI4 instanceof ParameterizedType)) {
                    throw a0.o(this.f88208b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeI4;
                Type typeG5 = a0.g(0, parameterizedType4);
                if (String.class == typeG5) {
                    Type typeG6 = a0.g(1, parameterizedType4);
                    if (MultipartBody.Part.class.isAssignableFrom(a0.h(typeG6))) {
                        throw a0.o(this.f88208b, i11, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new n.j(this.f88208b, i11, this.f88207a.g(typeG6, annotationArr, this.f88209c), ((cl0.r) annotation).encoding());
                }
                throw a0.o(this.f88208b, i11, "@PartMap keys must be of type String: " + typeG5, new Object[0]);
            }
            if (annotation instanceof cl0.a) {
                j(i11, type);
                if (this.f88222p || this.f88223q) {
                    throw a0.o(this.f88208b, i11, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f88214h) {
                    throw a0.o(this.f88208b, i11, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    f fVarG = this.f88207a.g(type, annotationArr, this.f88209c);
                    this.f88214h = true;
                    return new n.c(this.f88208b, i11, fVarG);
                } catch (RuntimeException e11) {
                    throw a0.p(this.f88208b, e11, i11, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof cl0.x)) {
                return null;
            }
            j(i11, type);
            Class<?> clsH10 = a0.h(type);
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                n<?> nVar = this.f88228v[i12];
                if ((nVar instanceof n.q) && ((n.q) nVar).f88174a.equals(clsH10)) {
                    throw a0.o(this.f88208b, i11, "@Tag type " + clsH10.getName() + " is duplicate of parameter #" + (i12 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new n.q(clsH10);
        }

        static Set<String> h(String str) {
            Matcher matcher = f88205x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i11, String str) {
            if (!f88206y.matcher(str).matches()) {
                throw a0.o(this.f88208b, i11, "@Path parameter name must match %s. Found: %s", f88205x.pattern(), str);
            }
            if (!this.f88227u.contains(str)) {
                throw a0.o(this.f88208b, i11, "URL \"%s\" does not contain \"{%s}\".", this.f88224r, str);
            }
        }

        private void j(int i11, Type type) {
            if (a0.j(type)) {
                throw a0.o(this.f88208b, i11, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        u b() {
            for (Annotation annotation : this.f88209c) {
                e(annotation);
            }
            if (this.f88220n == null) {
                throw a0.m(this.f88208b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f88221o) {
                if (this.f88223q) {
                    throw a0.m(this.f88208b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f88222p) {
                    throw a0.m(this.f88208b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f88210d.length;
            this.f88228v = new n[length];
            int i11 = length - 1;
            int i12 = 0;
            while (true) {
                boolean z11 = true;
                if (i12 >= length) {
                    break;
                }
                n<?>[] nVarArr = this.f88228v;
                Type type = this.f88211e[i12];
                Annotation[] annotationArr = this.f88210d[i12];
                if (i12 != i11) {
                    z11 = false;
                }
                nVarArr[i12] = f(i12, type, annotationArr, z11);
                i12++;
            }
            if (this.f88224r == null && !this.f88219m) {
                throw a0.m(this.f88208b, "Missing either @%s URL or @Url parameter.", this.f88220n);
            }
            boolean z12 = this.f88222p;
            if (!z12 && !this.f88223q && !this.f88221o && this.f88214h) {
                throw a0.m(this.f88208b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z12 && !this.f88212f) {
                throw a0.m(this.f88208b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f88223q || this.f88213g) {
                return new u(this);
            }
            throw a0.m(this.f88208b, "Multipart method must contain at least one @Part.", new Object[0]);
        }
    }

    u(a aVar) {
        this.f88194a = aVar.f88208b;
        this.f88195b = aVar.f88207a.f88235c;
        this.f88196c = aVar.f88220n;
        this.f88197d = aVar.f88224r;
        this.f88198e = aVar.f88225s;
        this.f88199f = aVar.f88226t;
        this.f88200g = aVar.f88221o;
        this.f88201h = aVar.f88222p;
        this.f88202i = aVar.f88223q;
        this.f88203j = aVar.f88228v;
        this.f88204k = aVar.f88229w;
    }

    static u b(w wVar, Method method) {
        return new a(wVar, method).b();
    }

    Request a(Object[] objArr) throws IOException {
        n<?>[] nVarArr = this.f88203j;
        int length = objArr.length;
        if (length != nVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + nVarArr.length + ")");
        }
        t tVar = new t(this.f88196c, this.f88195b, this.f88197d, this.f88198e, this.f88199f, this.f88200g, this.f88201h, this.f88202i);
        if (this.f88204k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
            nVarArr[i11].a(tVar, objArr[i11]);
        }
        return tVar.k().tag(k.class, new k(this.f88194a, arrayList)).build();
    }
}
