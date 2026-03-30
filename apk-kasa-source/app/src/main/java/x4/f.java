package x4;

import java.util.Collection;

/* JADX INFO: compiled from: PathRef.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements Comparable<f> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f92465b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f92466a;

    /* JADX INFO: compiled from: PathRef.java */
    static class a extends f {
        a(Object obj) {
            super(obj, null);
        }

        @Override // x4.f, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(f fVar) {
            return super.compareTo(fVar);
        }

        @Override // x4.f
        public Object g() {
            return null;
        }
    }

    /* JADX INFO: compiled from: PathRef.java */
    private static class b extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f92467c;

        /* synthetic */ b(Object obj, int i11, a aVar) {
            this(obj, i11);
        }

        @Override // x4.f, java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(f fVar) {
            return fVar instanceof b ? Integer.valueOf(((b) fVar).f92467c).compareTo(Integer.valueOf(this.f92467c)) : super.compareTo(fVar);
        }

        @Override // x4.f
        public Object g() {
            return Integer.valueOf(this.f92467c);
        }

        private b(Object obj, int i11) {
            super(obj, null);
            this.f92467c = i11;
        }
    }

    /* JADX INFO: compiled from: PathRef.java */
    private static class c extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Collection<String> f92468c;

        /* synthetic */ c(Object obj, Collection collection, a aVar) {
            this(obj, collection);
        }

        @Override // x4.f, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(f fVar) {
            return super.compareTo(fVar);
        }

        @Override // x4.f
        public Object g() {
            return g.d("&&", this.f92468c);
        }

        private c(Object obj, Collection<String> collection) {
            super(obj, null);
            this.f92468c = collection;
        }
    }

    /* JADX INFO: compiled from: PathRef.java */
    private static class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f92469c;

        /* synthetic */ d(Object obj, String str, a aVar) {
            this(obj, str);
        }

        @Override // x4.f, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(f fVar) {
            return super.compareTo(fVar);
        }

        @Override // x4.f
        public Object g() {
            return this.f92469c;
        }

        private d(Object obj, String str) {
            super(obj, null);
            this.f92469c = str;
        }
    }

    /* JADX INFO: compiled from: PathRef.java */
    private static class e extends f {
        /* synthetic */ e(Object obj, a aVar) {
            this(obj);
        }

        @Override // x4.f, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(f fVar) {
            return super.compareTo(fVar);
        }

        @Override // x4.f
        Object g() {
            return "$";
        }

        private e(Object obj) {
            super(obj, null);
        }
    }

    /* synthetic */ f(Object obj, a aVar) {
        this(obj);
    }

    public static f b(Object obj, int i11) {
        return new b(obj, i11, null);
    }

    public static f c(Object obj, String str) {
        return new d(obj, str, null);
    }

    public static f d(Object obj, Collection<String> collection) {
        return new c(obj, collection, null);
    }

    public static f f(Object obj) {
        return new e(obj, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public int compareTo(f fVar) {
        return g().toString().compareTo(fVar.g().toString()) * (-1);
    }

    abstract Object g();

    private f(Object obj) {
        this.f92466a = obj;
    }
}
