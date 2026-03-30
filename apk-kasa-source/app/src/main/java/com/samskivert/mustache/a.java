package com.samskivert.mustache;

import com.samskivert.mustache.d;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BasicCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final d.v f10265a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final d.v f10266b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final d.v f10267c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final d.v f10268d = new j();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final o f10269e = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final o f10270f = new l();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final o f10271g = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final o f10272h = new n();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final o f10273i = new C0187a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final o f10274j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final o f10275k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final o f10276l = new d();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final o f10277m = new e();

    /* JADX INFO: renamed from: com.samskivert.mustache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicCollector.java */
    class C0187a extends o {
        C0187a() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Short.valueOf(((short[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((short[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class b extends o {
        b() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Integer.valueOf(((int[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((int[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class c extends o {
        c() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Long.valueOf(((long[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((long[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class d extends o {
        d() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Float.valueOf(((float[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((float[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class e extends o {
        e() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Double.valueOf(((double[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((double[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class f implements Iterator<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o f10280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f10281d;

        f(o oVar, Object obj) {
            this.f10280c = oVar;
            this.f10281d = obj;
            this.f10278a = oVar.c(obj);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10279b < this.f10278a;
        }

        @Override // java.util.Iterator
        public Object next() {
            o oVar = this.f10280c;
            Object obj = this.f10281d;
            int i11 = this.f10279b;
            this.f10279b = i11 + 1;
            return oVar.b(obj, i11);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class g implements d.v {
        g() {
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            Object obj2 = ((d.g) obj).get(str);
            return obj2 == null ? com.samskivert.mustache.e.f10341e : obj2;
        }

        public String toString() {
            return "CUSTOM_FETCHER";
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class h implements d.v {
        h() {
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            Map map = (Map) obj;
            return map.containsKey(str) ? map.get(str) : "entrySet".equals(str) ? map.entrySet() : com.samskivert.mustache.e.f10341e;
        }

        public String toString() {
            return "MAP_FETCHER";
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class i implements d.v {
        i() {
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            try {
                return ((List) obj).get(Integer.parseInt(str));
            } catch (IndexOutOfBoundsException unused) {
                return com.samskivert.mustache.e.f10341e;
            } catch (NumberFormatException unused2) {
                return com.samskivert.mustache.e.f10341e;
            }
        }

        public String toString() {
            return "LIST_FETCHER";
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class j implements d.v {
        j() {
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            try {
                Iterator it = (Iterator) obj;
                int i11 = Integer.parseInt(str);
                for (int i12 = 0; i12 < i11; i12++) {
                    it.next();
                }
                return it.next();
            } catch (NumberFormatException unused) {
                return com.samskivert.mustache.e.f10341e;
            } catch (NoSuchElementException unused2) {
                return com.samskivert.mustache.e.f10341e;
            }
        }

        public String toString() {
            return "ITER_FETCHER";
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class k extends o {
        k() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return ((Object[]) obj)[i11];
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((Object[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class l extends o {
        l() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Boolean.valueOf(((boolean[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((boolean[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class m extends o {
        m() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Byte.valueOf(((byte[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((byte[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    class n extends o {
        n() {
        }

        @Override // com.samskivert.mustache.a.o
        protected Object b(Object obj, int i11) {
            return Character.valueOf(((char[]) obj)[i11]);
        }

        @Override // com.samskivert.mustache.a.o
        public int c(Object obj) {
            return ((char[]) obj).length;
        }
    }

    /* JADX INFO: compiled from: BasicCollector.java */
    protected static abstract class o implements d.v {
        protected o() {
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            try {
                return b(obj, Integer.parseInt(str));
            } catch (ArrayIndexOutOfBoundsException unused) {
                return com.samskivert.mustache.e.f10341e;
            } catch (NumberFormatException unused2) {
                return com.samskivert.mustache.e.f10341e;
            }
        }

        protected abstract Object b(Object obj, int i11);

        public abstract int c(Object obj);
    }

    protected static o d(Object obj) {
        if (obj instanceof Object[]) {
            return f10269e;
        }
        if (obj instanceof boolean[]) {
            return f10270f;
        }
        if (obj instanceof byte[]) {
            return f10271g;
        }
        if (obj instanceof char[]) {
            return f10272h;
        }
        if (obj instanceof short[]) {
            return f10273i;
        }
        if (obj instanceof int[]) {
            return f10274j;
        }
        if (obj instanceof long[]) {
            return f10275k;
        }
        if (obj instanceof float[]) {
            return f10276l;
        }
        if (obj instanceof double[]) {
            return f10277m;
        }
        return null;
    }

    @Override // com.samskivert.mustache.d.e
    public Iterator<?> a(Object obj) {
        if (obj instanceof Iterable) {
            return ((Iterable) obj).iterator();
        }
        if (obj instanceof Iterator) {
            return (Iterator) obj;
        }
        if (obj.getClass().isArray()) {
            return new f(d(obj), obj);
        }
        return null;
    }

    @Override // com.samskivert.mustache.d.e
    public d.v c(Object obj, String str) {
        if (obj instanceof d.g) {
            return f10265a;
        }
        if (obj instanceof Map) {
            return f10266b;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt < '0' || cCharAt > '9') {
            return null;
        }
        if (obj instanceof List) {
            return f10267c;
        }
        if (obj instanceof Iterator) {
            return f10268d;
        }
        if (obj.getClass().isArray()) {
            return d(obj);
        }
        return null;
    }
}
