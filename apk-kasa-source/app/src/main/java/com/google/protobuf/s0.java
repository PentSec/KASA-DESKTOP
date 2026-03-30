package com.google.protobuf;

import com.google.protobuf.v;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes2.dex */
class s0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<s0<K, V>.c> f9142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f9143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile s0<K, V>.e f9145e;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    static class a<FieldDescriptorType> extends s0<FieldDescriptorType, Object> {
        a(int i11) {
            super(i11, null);
        }

        @Override // com.google.protobuf.s0
        public void n() {
            if (!m()) {
                for (int i11 = 0; i11 < i(); i11++) {
                    Map.Entry<FieldDescriptorType, Object> entryH = h(i11);
                    if (((v.b) entryH.getKey()).Q()) {
                        entryH.setValue(Collections.unmodifiableList((List) entryH.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : k()) {
                    if (((v.b) entry.getKey()).Q()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.n();
        }

        @Override // com.google.protobuf.s0, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((v.b) obj, obj2);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f9146a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f9147b = new C0174b();

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.s0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class C0174b implements Iterable<Object> {
            C0174b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f9146a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f9147b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c implements Map.Entry<K, V>, Comparable<s0<K, V>.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f9148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f9149b;

        c(s0 s0Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(s0<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f9148a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f9148a, entry.getKey()) && b(this.f9149b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f9149b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f9148a;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f9149b;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            s0.this.f();
            V v12 = this.f9149b;
            this.f9149b = v11;
            return v12;
        }

        public String toString() {
            return this.f9148a + "=" + this.f9149b;
        }

        c(K k11, V v11) {
            this.f9148a = k11;
            this.f9149b = v11;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e extends AbstractSet<Map.Entry<K, V>> {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            s0.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            s0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = s0.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(s0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            s0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s0.this.size();
        }

        /* synthetic */ e(s0 s0Var, a aVar) {
            this();
        }
    }

    /* synthetic */ s0(int i11, a aVar) {
        this(i11);
    }

    private int e(K k11) {
        int size = this.f9142b.size() - 1;
        if (size >= 0) {
            int iCompareTo = k11.compareTo(this.f9142b.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            int iCompareTo2 = k11.compareTo(this.f9142b.get(i12).getKey());
            if (iCompareTo2 < 0) {
                size = i12 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.f9144d) {
            throw new UnsupportedOperationException();
        }
    }

    private void g() {
        f();
        if (!this.f9142b.isEmpty() || (this.f9142b instanceof ArrayList)) {
            return;
        }
        this.f9142b = new ArrayList(this.f9141a);
    }

    private SortedMap<K, V> l() {
        f();
        if (this.f9143c.isEmpty() && !(this.f9143c instanceof TreeMap)) {
            this.f9143c = new TreeMap();
        }
        return (SortedMap) this.f9143c;
    }

    static <FieldDescriptorType extends v.b<FieldDescriptorType>> s0<FieldDescriptorType, Object> o(int i11) {
        return new a(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V q(int i11) {
        f();
        V value = this.f9142b.remove(i11).getValue();
        if (!this.f9143c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = l().entrySet().iterator();
            this.f9142b.add(new c(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        f();
        if (!this.f9142b.isEmpty()) {
            this.f9142b.clear();
        }
        if (this.f9143c.isEmpty()) {
            return;
        }
        this.f9143c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f9143c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f9145e == null) {
            this.f9145e = new e(this, null);
        }
        return this.f9145e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return super.equals(obj);
        }
        s0 s0Var = (s0) obj;
        int size = size();
        if (size != s0Var.size()) {
            return false;
        }
        int i11 = i();
        if (i11 != s0Var.i()) {
            return entrySet().equals(s0Var.entrySet());
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!h(i12).equals(s0Var.h(i12))) {
                return false;
            }
        }
        if (i11 != size) {
            return this.f9143c.equals(s0Var.f9143c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? this.f9142b.get(iE).getValue() : this.f9143c.get(comparable);
    }

    public Map.Entry<K, V> h(int i11) {
        return this.f9142b.get(i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int i11 = i();
        int iHashCode = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode += this.f9142b.get(i12).hashCode();
        }
        return j() > 0 ? iHashCode + this.f9143c.hashCode() : iHashCode;
    }

    public int i() {
        return this.f9142b.size();
    }

    public int j() {
        return this.f9143c.size();
    }

    public Iterable<Map.Entry<K, V>> k() {
        return this.f9143c.isEmpty() ? b.b() : this.f9143c.entrySet();
    }

    public boolean m() {
        return this.f9144d;
    }

    public void n() {
        if (this.f9144d) {
            return;
        }
        this.f9143c = this.f9143c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f9143c);
        this.f9144d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public V put(K k11, V v11) {
        f();
        int iE = e(k11);
        if (iE >= 0) {
            return this.f9142b.get(iE).setValue(v11);
        }
        g();
        int i11 = -(iE + 1);
        if (i11 >= this.f9141a) {
            return l().put(k11, v11);
        }
        int size = this.f9142b.size();
        int i12 = this.f9141a;
        if (size == i12) {
            s0<K, V>.c cVarRemove = this.f9142b.remove(i12 - 1);
            l().put(cVarRemove.getKey(), cVarRemove.getValue());
        }
        this.f9142b.add(i11, new c(k11, v11));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return q(iE);
        }
        if (this.f9143c.isEmpty()) {
            return null;
        }
        return this.f9143c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f9142b.size() + this.f9143c.size();
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f9153c;

        private d() {
            this.f9151a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f9153c == null) {
                this.f9153c = s0.this.f9143c.entrySet().iterator();
            }
            return this.f9153c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f9152b = true;
            int i11 = this.f9151a + 1;
            this.f9151a = i11;
            return i11 < s0.this.f9142b.size() ? (Map.Entry) s0.this.f9142b.get(this.f9151a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9151a + 1 >= s0.this.f9142b.size()) {
                return !s0.this.f9143c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f9152b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f9152b = false;
            s0.this.f();
            if (this.f9151a >= s0.this.f9142b.size()) {
                a().remove();
                return;
            }
            s0 s0Var = s0.this;
            int i11 = this.f9151a;
            this.f9151a = i11 - 1;
            s0Var.q(i11);
        }

        /* synthetic */ d(s0 s0Var, a aVar) {
            this();
        }
    }

    private s0(int i11) {
        this.f9141a = i11;
        this.f9142b = Collections.emptyList();
        this.f9143c = Collections.emptyMap();
    }
}
