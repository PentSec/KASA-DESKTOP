package retrofit2;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: ParameterHandler.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class n<T> {

    /* JADX INFO: compiled from: ParameterHandler.java */
    class a extends n<Iterable<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                n.this.a(tVar, it.next());
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    class b extends n<Object> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.n
        void a(t tVar, Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                n.this.a(tVar, Array.get(obj, i11));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class c<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, RequestBody> f88134c;

        c(Method method, int i11, retrofit2.f<T, RequestBody> fVar) {
            this.f88132a = method;
            this.f88133b = i11;
            this.f88134c = fVar;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) {
            if (t11 == null) {
                throw a0.o(this.f88132a, this.f88133b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                tVar.l(this.f88134c.convert(t11));
            } catch (IOException e11) {
                throw a0.p(this.f88132a, e11, this.f88133b, "Unable to convert " + t11 + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class d<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f88135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.f<T, String> f88136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f88137c;

        d(String str, retrofit2.f<T, String> fVar, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f88135a = str;
            this.f88136b = fVar;
            this.f88137c = z11;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) throws IOException {
            String strConvert;
            if (t11 == null || (strConvert = this.f88136b.convert(t11)) == null) {
                return;
            }
            tVar.a(this.f88135a, strConvert, this.f88137c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class e<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, String> f88140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f88141d;

        e(Method method, int i11, retrofit2.f<T, String> fVar, boolean z11) {
            this.f88138a = method;
            this.f88139b = i11;
            this.f88140c = fVar;
            this.f88141d = z11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw a0.o(this.f88138a, this.f88139b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw a0.o(this.f88138a, this.f88139b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw a0.o(this.f88138a, this.f88139b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f88140c.convert(value);
                if (strConvert == null) {
                    throw a0.o(this.f88138a, this.f88139b, "Field map value '" + value + "' converted to null by " + this.f88140c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                tVar.a(key, strConvert, this.f88141d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class f<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f88142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.f<T, String> f88143b;

        f(String str, retrofit2.f<T, String> fVar) {
            Objects.requireNonNull(str, "name == null");
            this.f88142a = str;
            this.f88143b = fVar;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) throws IOException {
            String strConvert;
            if (t11 == null || (strConvert = this.f88143b.convert(t11)) == null) {
                return;
            }
            tVar.b(this.f88142a, strConvert);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class g<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, String> f88146c;

        g(Method method, int i11, retrofit2.f<T, String> fVar) {
            this.f88144a = method;
            this.f88145b = i11;
            this.f88146c = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw a0.o(this.f88144a, this.f88145b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw a0.o(this.f88144a, this.f88145b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw a0.o(this.f88144a, this.f88145b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                tVar.b(key, this.f88146c.convert(value));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class h extends n<Headers> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88148b;

        h(Method method, int i11) {
            this.f88147a = method;
            this.f88148b = i11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, Headers headers) {
            if (headers == null) {
                throw a0.o(this.f88147a, this.f88148b, "Headers parameter must not be null.", new Object[0]);
            }
            tVar.c(headers);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class i<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Headers f88151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.f<T, RequestBody> f88152d;

        i(Method method, int i11, Headers headers, retrofit2.f<T, RequestBody> fVar) {
            this.f88149a = method;
            this.f88150b = i11;
            this.f88151c = headers;
            this.f88152d = fVar;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) {
            if (t11 == null) {
                return;
            }
            try {
                tVar.d(this.f88151c, this.f88152d.convert(t11));
            } catch (IOException e11) {
                throw a0.o(this.f88149a, this.f88150b, "Unable to convert " + t11 + " to RequestBody", e11);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class j<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, RequestBody> f88155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f88156d;

        j(Method method, int i11, retrofit2.f<T, RequestBody> fVar, String str) {
            this.f88153a = method;
            this.f88154b = i11;
            this.f88155c = fVar;
            this.f88156d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw a0.o(this.f88153a, this.f88154b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw a0.o(this.f88153a, this.f88154b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw a0.o(this.f88153a, this.f88154b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                tVar.d(Headers.of("Content-Disposition", "form-data; name=\"" + key + SSLClient.DOUBLE_QUOTATION, HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, this.f88156d), this.f88155c.convert(value));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class k<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f88159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.f<T, String> f88160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f88161e;

        k(Method method, int i11, String str, retrofit2.f<T, String> fVar, boolean z11) {
            this.f88157a = method;
            this.f88158b = i11;
            Objects.requireNonNull(str, "name == null");
            this.f88159c = str;
            this.f88160d = fVar;
            this.f88161e = z11;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) throws IOException {
            if (t11 != null) {
                tVar.f(this.f88159c, this.f88160d.convert(t11), this.f88161e);
                return;
            }
            throw a0.o(this.f88157a, this.f88158b, "Path parameter \"" + this.f88159c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class l<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f88162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.f<T, String> f88163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f88164c;

        l(String str, retrofit2.f<T, String> fVar, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f88162a = str;
            this.f88163b = fVar;
            this.f88164c = z11;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) throws IOException {
            String strConvert;
            if (t11 == null || (strConvert = this.f88163b.convert(t11)) == null) {
                return;
            }
            tVar.g(this.f88162a, strConvert, this.f88164c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class m<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, String> f88167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f88168d;

        m(Method method, int i11, retrofit2.f<T, String> fVar, boolean z11) {
            this.f88165a = method;
            this.f88166b = i11;
            this.f88167c = fVar;
            this.f88168d = z11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw a0.o(this.f88165a, this.f88166b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw a0.o(this.f88165a, this.f88166b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw a0.o(this.f88165a, this.f88166b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f88167c.convert(value);
                if (strConvert == null) {
                    throw a0.o(this.f88165a, this.f88166b, "Query map value '" + value + "' converted to null by " + this.f88167c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                tVar.g(key, strConvert, this.f88168d);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.n$n, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class C0707n<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.f<T, String> f88169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f88170b;

        C0707n(retrofit2.f<T, String> fVar, boolean z11) {
            this.f88169a = fVar;
            this.f88170b = z11;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) throws IOException {
            if (t11 == null) {
                return;
            }
            tVar.g(this.f88169a.convert(t11), null, this.f88170b);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class o extends n<MultipartBody.Part> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f88171a = new o();

        private o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, MultipartBody.Part part) {
            if (part != null) {
                tVar.e(part);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class p extends n<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f88172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f88173b;

        p(Method method, int i11) {
            this.f88172a = method;
            this.f88173b = i11;
        }

        @Override // retrofit2.n
        void a(t tVar, Object obj) {
            if (obj == null) {
                throw a0.o(this.f88172a, this.f88173b, "@Url parameter is null.", new Object[0]);
            }
            tVar.m(obj);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class q<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<T> f88174a;

        q(Class<T> cls) {
            this.f88174a = cls;
        }

        @Override // retrofit2.n
        void a(t tVar, T t11) {
            tVar.h(this.f88174a, t11);
        }
    }

    n() {
    }

    abstract void a(t tVar, T t11) throws IOException;

    final n<Object> b() {
        return new b();
    }

    final n<Iterable<T>> c() {
        return new a();
    }
}
