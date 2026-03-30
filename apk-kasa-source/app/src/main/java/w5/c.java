package w5;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: IdMap.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c extends AbstractMap implements Map {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map f91999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f92000b;

    /* JADX INFO: compiled from: IdMap.java */
    protected static class b extends com.mchange.v1.util.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry f92001a;

        b(Map.Entry entry) {
            this.f92001a = entry;
        }

        @Override // com.mchange.v1.util.a, java.util.Map.Entry
        public final Object getKey() {
            return ((w5.a) this.f92001a.getKey()).a();
        }

        @Override // com.mchange.v1.util.a, java.util.Map.Entry
        public final Object getValue() {
            return this.f92001a.getValue();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            return this.f92001a.setValue(obj);
        }
    }

    /* JADX INFO: renamed from: w5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IdMap.java */
    private final class C0780c extends AbstractSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set f92002a;

        /* JADX INFO: renamed from: w5.c$c$a */
        /* JADX INFO: compiled from: IdMap.java */
        class a extends com.mchange.v1.util.f {
            a(Iterator it, boolean z11) {
                super(it, z11);
            }

            @Override // com.mchange.v1.util.f
            protected Object b(Object obj) {
                return new b((Map.Entry) obj);
            }
        }

        private C0780c() {
            this.f92002a = c.this.f91999a.entrySet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c.this.f91999a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            return this.f92002a.contains(c.this.b((Map.Entry) obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(this.f92002a.iterator(), true);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            return this.f92002a.remove(c.this.b((Map.Entry) obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f92002a.size();
        }
    }

    protected c(Map map, e eVar) {
        this.f91999a = map;
        this.f92000b = eVar;
    }

    protected final Map.Entry a(Object obj, Object obj2) {
        return new com.mchange.v1.util.d(c(obj), obj2);
    }

    protected final Map.Entry b(Map.Entry entry) {
        return a(entry.getKey(), entry.getValue());
    }

    protected abstract w5.a c(Object obj);

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f91999a.containsKey(c(obj));
    }

    protected final Set d() {
        return this.f91999a.entrySet();
    }

    protected Object e(w5.a aVar) {
        return this.f91999a.remove(aVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return new C0780c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f91999a.get(c(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return this.f91999a.put(c(obj), obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        return this.f91999a.remove(c(obj));
    }
}
