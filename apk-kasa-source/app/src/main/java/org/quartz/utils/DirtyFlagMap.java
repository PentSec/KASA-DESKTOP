package org.quartz.utils;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class DirtyFlagMap<K, V> implements Map<K, V>, Cloneable, Serializable {
    private static final long serialVersionUID = 1433884852607126222L;
    private boolean dirty;
    private Map<K, V> map;

    private class a<T> implements Collection<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Collection<T> f85876a;

        public a(Collection<T> collection) {
            this.f85876a = collection;
        }

        protected Collection<T> a() {
            return this.f85876a;
        }

        @Override // java.util.Collection
        public boolean add(T t11) {
            return this.f85876a.add(t11);
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends T> collection) {
            return this.f85876a.addAll(collection);
        }

        @Override // java.util.Collection
        public void clear() {
            if (!this.f85876a.isEmpty()) {
                DirtyFlagMap.this.dirty = true;
            }
            this.f85876a.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return this.f85876a.contains(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return this.f85876a.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.f85876a.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return new b(this.f85876a.iterator());
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            boolean zRemove = this.f85876a.remove(obj);
            if (zRemove) {
                DirtyFlagMap.this.dirty = true;
            }
            return zRemove;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            boolean zRemoveAll = this.f85876a.removeAll(collection);
            if (zRemoveAll) {
                DirtyFlagMap.this.dirty = true;
            }
            return zRemoveAll;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            boolean zRetainAll = this.f85876a.retainAll(collection);
            if (zRetainAll) {
                DirtyFlagMap.this.dirty = true;
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            return this.f85876a.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return this.f85876a.toArray();
        }

        @Override // java.util.Collection
        public <U> U[] toArray(U[] uArr) {
            return (U[]) this.f85876a.toArray(uArr);
        }
    }

    private class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<T> f85878a;

        public b(Iterator<T> it) {
            this.f85878a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f85878a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f85878a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            DirtyFlagMap.this.dirty = true;
            this.f85878a.remove();
        }
    }

    private class c implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, V> f85880a;

        public c(Map.Entry<K, V> entry) {
            this.f85880a = entry;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            return this.f85880a.equals(obj);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f85880a.getKey();
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f85880a.getValue();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            DirtyFlagMap.this.dirty = true;
            return this.f85880a.setValue(v11);
        }
    }

    private class d extends DirtyFlagMap<K, V>.b<Map.Entry<K, V>> {
        public d(Iterator<Map.Entry<K, V>> it) {
            super(it);
        }

        @Override // org.quartz.utils.DirtyFlagMap.b, java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DirtyFlagMap<K, V>.c next() {
            return new c((Map.Entry) super.next());
        }
    }

    private class e extends DirtyFlagMap<K, V>.f<Map.Entry<K, V>> {
        public e(Set<Map.Entry<K, V>> set) {
            super(set);
        }

        @Override // org.quartz.utils.DirtyFlagMap.a, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(b().iterator());
        }

        @Override // org.quartz.utils.DirtyFlagMap.a, java.util.Collection
        public Object[] toArray() {
            return toArray(new Object[super.size()]);
        }

        @Override // org.quartz.utils.DirtyFlagMap.a, java.util.Collection
        public <U> U[] toArray(U[] uArr) {
            if (!uArr.getClass().getComponentType().isAssignableFrom(Map.Entry.class)) {
                throw new IllegalArgumentException("Array must be of type assignable from Map.Entry");
            }
            int size = super.size();
            if (uArr.length < size) {
                uArr = (U[]) ((Object[]) Array.newInstance(uArr.getClass().getComponentType(), size));
            }
            Iterator<Map.Entry<K, V>> it = iterator();
            for (int i11 = 0; i11 < size; i11++) {
                uArr[i11] = it.next();
            }
            if (uArr.length > size) {
                uArr[size] = null;
            }
            return uArr;
        }
    }

    private class f<T> extends DirtyFlagMap<K, V>.a<T> implements Set<T> {
        public f(Set<T> set) {
            super(set);
        }

        protected Set<T> b() {
            return (Set) a();
        }
    }

    public DirtyFlagMap() {
        this.dirty = false;
        this.map = new HashMap();
    }

    @Override // java.util.Map
    public void clear() {
        if (!this.map.isEmpty()) {
            this.dirty = true;
        }
        this.map.clear();
    }

    public void clearDirtyFlag() {
        this.dirty = false;
    }

    public Object clone() {
        try {
            DirtyFlagMap dirtyFlagMap = (DirtyFlagMap) super.clone();
            Map<K, V> map = this.map;
            if (map instanceof HashMap) {
                dirtyFlagMap.map = (Map) ((HashMap) map).clone();
            }
            return dirtyFlagMap;
        } catch (CloneNotSupportedException unused) {
            throw new IncompatibleClassChangeError("Not Cloneable.");
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return new e(this.map.entrySet());
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof DirtyFlagMap)) {
            return false;
        }
        return this.map.equals(((DirtyFlagMap) obj).getWrappedMap());
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.map.get(obj);
    }

    public Map<K, V> getWrappedMap() {
        return this.map;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    public boolean isDirty() {
        return this.dirty;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return new f(this.map.keySet());
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        this.dirty = true;
        return this.map.put(k11, v11);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        if (!map.isEmpty()) {
            this.dirty = true;
        }
        this.map.putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        V vRemove = this.map.remove(obj);
        if (vRemove != null) {
            this.dirty = true;
        }
        return vRemove;
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return new a(this.map.values());
    }

    public DirtyFlagMap(int i11) {
        this.dirty = false;
        this.map = new HashMap(i11);
    }

    public DirtyFlagMap(int i11, float f11) {
        this.dirty = false;
        this.map = new HashMap(i11, f11);
    }
}
