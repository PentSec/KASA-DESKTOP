package org.apache.commons.collections4.bidimap;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.apache.commons.collections4.map.f;
import zg0.c0;
import zg0.t;
import zg0.v;
import zg0.w;
import zg0.y;

/* JADX INFO: loaded from: classes8.dex */
public class DualTreeBidiMap<K, V> extends AbstractDualBidiMap<K, V> implements c0<K, V>, Serializable {
    private static final long serialVersionUID = 721969328361809L;
    private final Comparator<? super K> comparator;
    private final Comparator<? super V> valueComparator;

    protected static class a<K, V> implements w<K, V>, y<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractDualBidiMap<K, V> f84314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListIterator<Map.Entry<K, V>> f84315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Map.Entry<K, V> f84316c = null;

        protected a(AbstractDualBidiMap<K, V> abstractDualBidiMap) {
            this.f84314a = abstractDualBidiMap;
            this.f84315b = new ArrayList(abstractDualBidiMap.entrySet()).listIterator();
        }

        public K a() {
            Map.Entry<K, V> entry = this.f84316c;
            if (entry != null) {
                return entry.getKey();
            }
            throw new IllegalStateException("Iterator getKey() can only be called after next() and before remove()");
        }

        @Override // zg0.p
        public V getValue() {
            Map.Entry<K, V> entry = this.f84316c;
            if (entry != null) {
                return entry.getValue();
            }
            throw new IllegalStateException("Iterator getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        public boolean hasNext() {
            return this.f84315b.hasNext();
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            Map.Entry<K, V> next = this.f84315b.next();
            this.f84316c = next;
            return next.getKey();
        }

        @Override // zg0.p, java.util.Iterator
        public void remove() {
            this.f84315b.remove();
            this.f84314a.remove(this.f84316c.getKey());
            this.f84316c = null;
        }

        public String toString() {
            if (this.f84316c == null) {
                return "MapIterator[]";
            }
            return "MapIterator[" + a() + "=" + getValue() + "]";
        }
    }

    protected static class b<K, V> extends f<K, V> {
        protected b(DualTreeBidiMap<K, V> dualTreeBidiMap, SortedMap<K, V> sortedMap) {
            super(new DualTreeBidiMap(sortedMap, dualTreeBidiMap.reverseMap, dualTreeBidiMap.inverseBidiMap));
        }

        @Override // org.apache.commons.collections4.map.d, java.util.Map
        public void clear() {
            Iterator<K> it = keySet().iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }

        @Override // org.apache.commons.collections4.map.d, java.util.Map
        public boolean containsValue(Object obj) {
            return decorated().normalMap.containsValue(obj);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.apache.commons.collections4.map.f, org.apache.commons.collections4.map.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public DualTreeBidiMap<K, V> decorated() {
            return (DualTreeBidiMap) super.decorated();
        }

        @Override // org.apache.commons.collections4.map.f, java.util.SortedMap
        public SortedMap<K, V> headMap(K k11) {
            return new b(decorated(), super.headMap(k11));
        }

        @Override // org.apache.commons.collections4.map.f, zg0.v
        public K nextKey(K k11) {
            return decorated().nextKey(k11);
        }

        @Override // org.apache.commons.collections4.map.f, zg0.v
        public K previousKey(K k11) {
            return decorated().previousKey(k11);
        }

        @Override // org.apache.commons.collections4.map.f, java.util.SortedMap
        public SortedMap<K, V> subMap(K k11, K k12) {
            return new b(decorated(), super.subMap(k11, k12));
        }

        @Override // org.apache.commons.collections4.map.f, java.util.SortedMap
        public SortedMap<K, V> tailMap(K k11) {
            return new b(decorated(), super.tailMap(k11));
        }
    }

    public DualTreeBidiMap() {
        super(new TreeMap(), new TreeMap());
        this.comparator = null;
        this.valueComparator = null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.normalMap = new TreeMap(this.comparator);
        this.reverseMap = new TreeMap(this.valueComparator);
        putAll((Map) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.normalMap);
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return ((SortedMap) this.normalMap).comparator();
    }

    @Override // zg0.v, java.util.SortedMap
    public K firstKey() {
        return (K) ((SortedMap) this.normalMap).firstKey();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> headMap(K k11) {
        return new b(this, ((SortedMap) this.normalMap).headMap(k11));
    }

    public t<V, K> inverseOrderedBidiMap() {
        return inverseBidiMap();
    }

    public c0<V, K> inverseSortedBidiMap() {
        return inverseBidiMap();
    }

    @Override // zg0.v, java.util.SortedMap
    public K lastKey() {
        return (K) ((SortedMap) this.normalMap).lastKey();
    }

    @Override // zg0.v
    public K nextKey(K k11) {
        if (isEmpty()) {
            return null;
        }
        Map<K, V> map = this.normalMap;
        if (map instanceof v) {
            return (K) ((v) map).nextKey(k11);
        }
        Iterator<K> it = ((SortedMap) map).tailMap(k11).keySet().iterator();
        it.next();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @Override // zg0.v
    public K previousKey(K k11) {
        if (isEmpty()) {
            return null;
        }
        Map<K, V> map = this.normalMap;
        if (map instanceof v) {
            return (K) ((v) map).previousKey(k11);
        }
        SortedMap<K, V> sortedMapHeadMap = ((SortedMap) map).headMap(k11);
        if (sortedMapHeadMap.isEmpty()) {
            return null;
        }
        return sortedMapHeadMap.lastKey();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k11, K k12) {
        return new b(this, ((SortedMap) this.normalMap).subMap(k11, k12));
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k11) {
        return new b(this, ((SortedMap) this.normalMap).tailMap(k11));
    }

    public Comparator<? super V> valueComparator() {
        return ((SortedMap) this.reverseMap).comparator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.bidimap.AbstractDualBidiMap
    public DualTreeBidiMap<V, K> createBidiMap(Map<V, K> map, Map<K, V> map2, zg0.b<K, V> bVar) {
        return new DualTreeBidiMap<>(map, map2, bVar);
    }

    @Override // org.apache.commons.collections4.bidimap.AbstractDualBidiMap, zg0.j
    public w<K, V> mapIterator() {
        return new a(this);
    }

    @Override // org.apache.commons.collections4.bidimap.AbstractDualBidiMap
    public c0<V, K> inverseBidiMap() {
        return (c0) super.inverseBidiMap();
    }

    public DualTreeBidiMap(Map<? extends K, ? extends V> map) {
        super(new TreeMap(), new TreeMap());
        putAll(map);
        this.comparator = null;
        this.valueComparator = null;
    }

    public DualTreeBidiMap(Comparator<? super K> comparator, Comparator<? super V> comparator2) {
        super(new TreeMap(comparator), new TreeMap(comparator2));
        this.comparator = comparator;
        this.valueComparator = comparator2;
    }

    protected DualTreeBidiMap(Map<K, V> map, Map<V, K> map2, zg0.b<V, K> bVar) {
        super(map, map2, bVar);
        this.comparator = ((SortedMap) map).comparator();
        this.valueComparator = ((SortedMap) map2).comparator();
    }
}
