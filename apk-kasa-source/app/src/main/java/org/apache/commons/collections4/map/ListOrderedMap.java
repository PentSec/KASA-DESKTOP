package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections4.list.UnmodifiableList;
import zg0.v;
import zg0.w;
import zg0.y;

/* JADX INFO: loaded from: classes8.dex */
public class ListOrderedMap<K, V> extends org.apache.commons.collections4.map.d<K, V> implements v<K, V>, Serializable {
    private static final long serialVersionUID = 2728177751851003750L;
    private final List<K> insertOrder;

    static class a<K, V> extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListOrderedMap<K, V> f84408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<K> f84409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Map.Entry<K, V>> f84410c;

        public a(ListOrderedMap<K, V> listOrderedMap, List<K> list) {
            this.f84408a = listOrderedMap;
            this.f84409b = list;
        }

        private Set<Map.Entry<K, V>> a() {
            if (this.f84410c == null) {
                this.f84410c = this.f84408a.decorated().entrySet();
            }
            return this.f84410c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f84408a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return a().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return a().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return a().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f84408a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new c(this.f84408a, this.f84409b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !a().contains(obj)) {
                return false;
            }
            this.f84408a.remove(((Map.Entry) obj).getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84408a.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return a().toString();
        }
    }

    static class b<K> extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListOrderedMap<K, Object> f84411a;

        class a extends ah0.e<Map.Entry<K, Object>, K> {
            a(Iterator it) {
                super(it);
            }

            @Override // java.util.Iterator
            public K next() {
                return a().next().getKey();
            }
        }

        b(ListOrderedMap<K, ?> listOrderedMap) {
            this.f84411a = listOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f84411a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f84411a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this.f84411a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84411a.size();
        }
    }

    static class c<K, V> extends ah0.e<K, Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ListOrderedMap<K, V> f84413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private K f84414c;

        c(ListOrderedMap<K, V> listOrderedMap, List<K> list) {
            super(list.iterator());
            this.f84414c = null;
            this.f84413b = listOrderedMap;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            K next = a().next();
            this.f84414c = next;
            return new d(this.f84413b, next);
        }

        @Override // ah0.e, java.util.Iterator
        public void remove() {
            super.remove();
            this.f84413b.decorated().remove(this.f84414c);
        }
    }

    static class d<K, V> extends org.apache.commons.collections4.keyvalue.b<K, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ListOrderedMap<K, V> f84415c;

        d(ListOrderedMap<K, V> listOrderedMap, K k11) {
            super(k11, null);
            this.f84415c = listOrderedMap;
        }

        @Override // org.apache.commons.collections4.keyvalue.a, zg0.n
        public V getValue() {
            return this.f84415c.get(getKey());
        }

        @Override // org.apache.commons.collections4.keyvalue.b, org.apache.commons.collections4.keyvalue.a, java.util.Map.Entry
        public V setValue(V v11) {
            return this.f84415c.decorated().put(getKey(), v11);
        }
    }

    static class e<K, V> implements w<K, V>, y<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListOrderedMap<K, V> f84416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListIterator<K> f84417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private K f84418c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f84419d = false;

        e(ListOrderedMap<K, V> listOrderedMap) {
            this.f84416a = listOrderedMap;
            this.f84417b = ((ListOrderedMap) listOrderedMap).insertOrder.listIterator();
        }

        public K a() {
            if (this.f84419d) {
                return this.f84418c;
            }
            throw new IllegalStateException("getKey() can only be called after next() and before remove()");
        }

        @Override // zg0.p
        public V getValue() {
            if (this.f84419d) {
                return this.f84416a.get(this.f84418c);
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        public boolean hasNext() {
            return this.f84417b.hasNext();
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            K next = this.f84417b.next();
            this.f84418c = next;
            this.f84419d = true;
            return next;
        }

        @Override // zg0.p, java.util.Iterator
        public void remove() {
            if (!this.f84419d) {
                throw new IllegalStateException("remove() can only be called once after next()");
            }
            this.f84417b.remove();
            this.f84416a.map.remove(this.f84418c);
            this.f84419d = false;
        }

        public String toString() {
            if (!this.f84419d) {
                return "Iterator[]";
            }
            return "Iterator[" + a() + "=" + getValue() + "]";
        }
    }

    static class f<V> extends AbstractList<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListOrderedMap<Object, V> f84420a;

        class a extends ah0.e<Map.Entry<Object, V>, V> {
            a(Iterator it) {
                super(it);
            }

            @Override // java.util.Iterator
            public V next() {
                return a().next().getValue();
            }
        }

        f(ListOrderedMap<?, V> listOrderedMap) {
            this.f84420a = listOrderedMap;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f84420a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f84420a.containsValue(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public V get(int i11) {
            return this.f84420a.getValue(i11);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<V> iterator() {
            return new a(this.f84420a.entrySet().iterator());
        }

        @Override // java.util.AbstractList, java.util.List
        public V remove(int i11) {
            return this.f84420a.remove(i11);
        }

        @Override // java.util.AbstractList, java.util.List
        public V set(int i11, V v11) {
            return this.f84420a.setValue(i11, v11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84420a.size();
        }
    }

    public ListOrderedMap() {
        this(new HashMap());
    }

    public static <K, V> ListOrderedMap<K, V> listOrderedMap(Map<K, V> map) {
        return new ListOrderedMap<>(map);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.map = (Map) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.map);
    }

    public List<K> asList() {
        return keyList();
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public void clear() {
        decorated().clear();
        this.insertOrder.clear();
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return new a(this, this.insertOrder);
    }

    @Override // zg0.v, java.util.SortedMap
    public K firstKey() {
        if (size() != 0) {
            return this.insertOrder.get(0);
        }
        throw new NoSuchElementException("Map is empty");
    }

    public K get(int i11) {
        return this.insertOrder.get(i11);
    }

    public V getValue(int i11) {
        return get(this.insertOrder.get(i11));
    }

    public int indexOf(Object obj) {
        return this.insertOrder.indexOf(obj);
    }

    public List<K> keyList() {
        return UnmodifiableList.unmodifiableList(this.insertOrder);
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public Set<K> keySet() {
        return new b(this);
    }

    @Override // zg0.v, java.util.SortedMap
    public K lastKey() {
        if (size() != 0) {
            return this.insertOrder.get(size() - 1);
        }
        throw new NoSuchElementException("Map is empty");
    }

    @Override // zg0.v
    public K nextKey(Object obj) {
        int iIndexOf = this.insertOrder.indexOf(obj);
        if (iIndexOf < 0 || iIndexOf >= size() - 1) {
            return null;
        }
        return this.insertOrder.get(iIndexOf + 1);
    }

    @Override // zg0.v
    public K previousKey(Object obj) {
        int iIndexOf = this.insertOrder.indexOf(obj);
        if (iIndexOf > 0) {
            return this.insertOrder.get(iIndexOf - 1);
        }
        return null;
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public V put(K k11, V v11) {
        if (decorated().containsKey(k11)) {
            return decorated().put(k11, v11);
        }
        V vPut = decorated().put(k11, v11);
        this.insertOrder.add(k11);
        return vPut;
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public V remove(Object obj) {
        if (!decorated().containsKey(obj)) {
            return null;
        }
        V vRemove = decorated().remove(obj);
        this.insertOrder.remove(obj);
        return vRemove;
    }

    public V setValue(int i11, V v11) {
        return put(this.insertOrder.get(i11), v11);
    }

    @Override // org.apache.commons.collections4.map.d
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        boolean z11 = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (z11) {
                z11 = false;
            } else {
                sb2.append(", ");
            }
            if (key == this) {
                key = "(this Map)";
            }
            sb2.append(key);
            sb2.append('=');
            if (value == this) {
                value = "(this Map)";
            }
            sb2.append(value);
        }
        sb2.append('}');
        return sb2.toString();
    }

    public List<V> valueList() {
        return new f(this);
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public Collection<V> values() {
        return new f(this);
    }

    protected ListOrderedMap(Map<K, V> map) {
        super(map);
        ArrayList arrayList = new ArrayList();
        this.insertOrder = arrayList;
        arrayList.addAll(decorated().keySet());
    }

    @Override // org.apache.commons.collections4.map.b, zg0.j
    public w<K, V> mapIterator() {
        return new e(this);
    }

    public void putAll(int i11, Map<? extends K, ? extends V> map) {
        if (i11 >= 0 && i11 <= this.insertOrder.size()) {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                boolean zContainsKey = containsKey(entry.getKey());
                put(i11, entry.getKey(), entry.getValue());
                if (zContainsKey) {
                    i11 = indexOf(entry.getKey());
                }
                i11++;
            }
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + this.insertOrder.size());
    }

    public V remove(int i11) {
        return remove(get(i11));
    }

    public V put(int i11, K k11, V v11) {
        if (i11 >= 0 && i11 <= this.insertOrder.size()) {
            Map<K, V> mapDecorated = decorated();
            if (mapDecorated.containsKey(k11)) {
                V vRemove = mapDecorated.remove(k11);
                int iIndexOf = this.insertOrder.indexOf(k11);
                this.insertOrder.remove(iIndexOf);
                if (iIndexOf < i11) {
                    i11--;
                }
                this.insertOrder.add(i11, k11);
                mapDecorated.put(k11, v11);
                return vRemove;
            }
            this.insertOrder.add(i11, k11);
            mapDecorated.put(k11, v11);
            return null;
        }
        throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + this.insertOrder.size());
    }
}
