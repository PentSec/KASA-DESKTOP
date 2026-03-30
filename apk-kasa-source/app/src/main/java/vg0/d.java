package vg0;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vg0.e<net.minidev.json.d> f91482c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final vg0.e<net.minidev.json.d> f91483d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final vg0.e<net.minidev.json.b> f91484e = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final vg0.e<net.minidev.json.a> f91485f = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final vg0.e<Iterable<? extends Object>> f91486g = new n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vg0.e<Enum<?>> f91487h = new o();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vg0.e<Map<String, ? extends Object>> f91488i = new p();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final vg0.e<Object> f91489j = new vg0.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final vg0.e<Object> f91490k = new vg0.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final vg0.e<Object> f91491l = new vg0.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final vg0.e<Object> f91492m = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Class<?>, vg0.e<?>> f91493a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedList<s> f91494b = new LinkedList<>();

    /* JADX INFO: compiled from: JsonWriter.java */
    class a implements vg0.e<Double> {
        a() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Double d11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            if (d11.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(d11.toString());
            }
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class b implements vg0.e<Date> {
        b() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            appendable.append(StringUtil.DOUBLE_QUOTE);
            net.minidev.json.g.c(date.toString(), appendable, eVar);
            appendable.append(StringUtil.DOUBLE_QUOTE);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class c implements vg0.e<Float> {
        c() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Float f11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            if (f11.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(f11.toString());
            }
        }
    }

    /* JADX INFO: renamed from: vg0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonWriter.java */
    class C0771d implements vg0.e<int[]> {
        C0771d() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.c(appendable);
            boolean z11 = false;
            for (int i11 : iArr) {
                if (z11) {
                    eVar.m(appendable);
                } else {
                    z11 = true;
                }
                appendable.append(Integer.toString(i11));
            }
            eVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class e implements vg0.e<short[]> {
        e() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(short[] sArr, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.c(appendable);
            boolean z11 = false;
            for (short s11 : sArr) {
                if (z11) {
                    eVar.m(appendable);
                } else {
                    z11 = true;
                }
                appendable.append(Short.toString(s11));
            }
            eVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class f implements vg0.e<long[]> {
        f() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long[] jArr, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.c(appendable);
            boolean z11 = false;
            for (long j11 : jArr) {
                if (z11) {
                    eVar.m(appendable);
                } else {
                    z11 = true;
                }
                appendable.append(Long.toString(j11));
            }
            eVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class g implements vg0.e<float[]> {
        g() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(float[] fArr, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.c(appendable);
            boolean z11 = false;
            for (float f11 : fArr) {
                if (z11) {
                    eVar.m(appendable);
                } else {
                    z11 = true;
                }
                appendable.append(Float.toString(f11));
            }
            eVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class h implements vg0.e<double[]> {
        h() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(double[] dArr, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.c(appendable);
            boolean z11 = false;
            for (double d11 : dArr) {
                if (z11) {
                    eVar.m(appendable);
                } else {
                    z11 = true;
                }
                appendable.append(Double.toString(d11));
            }
            eVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class i implements vg0.e<boolean[]> {
        i() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(boolean[] zArr, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.c(appendable);
            boolean z11 = false;
            for (boolean z12 : zArr) {
                if (z11) {
                    eVar.m(appendable);
                } else {
                    z11 = true;
                }
                appendable.append(Boolean.toString(z12));
            }
            eVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class j implements vg0.e<net.minidev.json.d> {
        j() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.d> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            e11.writeJSONString(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class k implements vg0.e<net.minidev.json.d> {
        k() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.d> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            e11.writeJSONString(appendable, eVar);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class l implements vg0.e<net.minidev.json.b> {
        l() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.b> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            appendable.append(e11.toJSONString(eVar));
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class m implements vg0.e<net.minidev.json.a> {
        m() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.a> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            appendable.append(e11.toJSONString());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class n implements vg0.e<Iterable<? extends Object>> {
        n() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Iterable<? extends Object>> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.c(appendable);
            boolean z11 = true;
            for (Object obj : e11) {
                if (z11) {
                    eVar.e(appendable);
                    z11 = false;
                } else {
                    eVar.a(appendable);
                }
                if (obj == null) {
                    appendable.append("null");
                } else {
                    net.minidev.json.g.d(obj, appendable, eVar);
                }
                eVar.b(appendable);
            }
            eVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class o implements vg0.e<Enum<?>> {
        o() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Enum<?>> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.p(appendable, e11.name());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class p implements vg0.e<Map<String, ? extends Object>> {
        p() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Map<String, ? extends Object>> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.n(appendable);
            boolean z11 = true;
            for (Map.Entry entry : e11.entrySet()) {
                Object value = entry.getValue();
                if (value != null || !eVar.g()) {
                    if (z11) {
                        eVar.l(appendable);
                        z11 = false;
                    } else {
                        eVar.m(appendable);
                    }
                    d.g(entry.getKey().toString(), value, appendable, eVar);
                }
            }
            eVar.o(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class q implements vg0.e<Object> {
        q() {
        }

        @Override // vg0.e
        public void a(Object obj, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            appendable.append(obj.toString());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class r implements vg0.e<String> {
        r() {
        }

        @Override // vg0.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String str, Appendable appendable, net.minidev.json.e eVar) throws IOException {
            eVar.p(appendable, str);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Class<?> f91505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public vg0.e<?> f91506b;

        public s(Class<?> cls, vg0.e<?> eVar) {
            this.f91505a = cls;
            this.f91506b = eVar;
        }
    }

    public d() {
        c();
    }

    public static void g(String str, Object obj, Appendable appendable, net.minidev.json.e eVar) throws IOException {
        if (str == null) {
            appendable.append("null");
        } else if (eVar.h(str)) {
            appendable.append(StringUtil.DOUBLE_QUOTE);
            net.minidev.json.g.c(str, appendable, eVar);
            appendable.append(StringUtil.DOUBLE_QUOTE);
        } else {
            appendable.append(str);
        }
        eVar.k(appendable);
        if (obj instanceof String) {
            eVar.p(appendable, (String) obj);
        } else {
            net.minidev.json.g.d(obj, appendable, eVar);
        }
        eVar.j(appendable);
    }

    public vg0.e a(Class cls) {
        return this.f91493a.get(cls);
    }

    public vg0.e b(Class<?> cls) {
        for (s sVar : this.f91494b) {
            if (sVar.f91505a.isAssignableFrom(cls)) {
                return sVar.f91506b;
            }
        }
        return null;
    }

    public void c() {
        d(new r(), String.class);
        d(new a(), Double.class);
        d(new b(), Date.class);
        d(new c(), Float.class);
        vg0.e<?> eVar = f91492m;
        d(eVar, Integer.class, Long.class, Byte.class, Short.class, BigInteger.class, BigDecimal.class);
        d(eVar, Boolean.class);
        d(new C0771d(), int[].class);
        d(new e(), short[].class);
        d(new f(), long[].class);
        d(new g(), float[].class);
        d(new h(), double[].class);
        d(new i(), boolean[].class);
        e(net.minidev.json.d.class, f91483d);
        e(net.minidev.json.c.class, f91482c);
        e(net.minidev.json.b.class, f91484e);
        e(net.minidev.json.a.class, f91485f);
        e(Map.class, f91488i);
        e(Iterable.class, f91486g);
        e(Enum.class, f91487h);
        e(Number.class, eVar);
    }

    public <T> void d(vg0.e<T> eVar, Class<?>... clsArr) {
        for (Class<?> cls : clsArr) {
            this.f91493a.put(cls, eVar);
        }
    }

    public void e(Class<?> cls, vg0.e<?> eVar) {
        f(cls, eVar);
    }

    public void f(Class<?> cls, vg0.e<?> eVar) {
        this.f91494b.addLast(new s(cls, eVar));
    }
}
