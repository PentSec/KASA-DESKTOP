package org.apache.commons.collections4.multimap;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import zg0.o;

/* JADX INFO: compiled from: AbstractListValuedMap.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a<K, V> extends org.apache.commons.collections4.multimap.b<K, V> {

    /* JADX INFO: compiled from: AbstractListValuedMap.java */
    private class b extends org.apache.commons.collections4.multimap.b<K, V>.i implements List<V> {
        public b(K k11) {
            super(k11);
        }

        @Override // java.util.List
        public void add(int i11, V v11) {
            List<V> listA = a();
            if (listA == null) {
                listA = a.this.createCollection();
                a.this.getMap().put(this.f84487a, listA);
            }
            listA.add(i11, v11);
        }

        @Override // java.util.List
        public boolean addAll(int i11, Collection<? extends V> collection) {
            List<V> listA = a();
            if (listA != null) {
                return listA.addAll(i11, collection);
            }
            List<V> listCreateCollection = a.this.createCollection();
            boolean zAddAll = listCreateCollection.addAll(i11, collection);
            if (zAddAll) {
                a.this.getMap().put(this.f84487a, listCreateCollection);
            }
            return zAddAll;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.apache.commons.collections4.multimap.b.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<V> a() {
            return a.this.getMap().get(this.f84487a);
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            List<V> listA = a();
            if (listA == null) {
                return Collections.emptyList().equals(obj);
            }
            if (obj instanceof List) {
                return o.c(listA, (List) obj);
            }
            return false;
        }

        @Override // java.util.List
        public V get(int i11) {
            return (V) o.a(a()).get(i11);
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            return o.b(a());
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return o.a(a()).indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return o.a(a()).lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            return new C0648a(this.f84487a);
        }

        @Override // java.util.List
        public V remove(int i11) {
            List listA = o.a(a());
            V v11 = (V) listA.remove(i11);
            if (listA.isEmpty()) {
                a.this.remove((Object) this.f84487a);
            }
            return v11;
        }

        @Override // java.util.List
        public V set(int i11, V v11) {
            return (V) o.a(a()).set(i11, v11);
        }

        @Override // java.util.List
        public List<V> subList(int i11, int i12) {
            return o.a(a()).subList(i11, i12);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i11) {
            return new C0648a(this.f84487a, i11);
        }
    }

    protected a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.multimap.b
    public abstract List<V> createCollection();

    @Override // org.apache.commons.collections4.multimap.b
    protected Map<K, List<V>> getMap() {
        return super.getMap();
    }

    protected a(Map<K, ? extends List<V>> map) {
        super(map);
    }

    @Override // org.apache.commons.collections4.multimap.b, zg0.s
    public List<V> get(K k11) {
        return wrappedCollection((Object) k11);
    }

    @Override // org.apache.commons.collections4.multimap.b, zg0.s
    public List<V> remove(Object obj) {
        return o.a(getMap().remove(obj));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.commons.collections4.multimap.b
    public List<V> wrappedCollection(K k11) {
        return new b(k11);
    }

    /* JADX INFO: renamed from: org.apache.commons.collections4.multimap.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractListValuedMap.java */
    private class C0648a implements ListIterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f84459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f84460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ListIterator<V> f84461c;

        public C0648a(K k11) {
            this.f84459a = k11;
            List<V> listA = o.a(a.this.getMap().get(k11));
            this.f84460b = listA;
            this.f84461c = listA.listIterator();
        }

        @Override // java.util.ListIterator
        public void add(V v11) {
            if (a.this.getMap().get(this.f84459a) == null) {
                List<V> listCreateCollection = a.this.createCollection();
                a.this.getMap().put(this.f84459a, listCreateCollection);
                this.f84460b = listCreateCollection;
                this.f84461c = listCreateCollection.listIterator();
            }
            this.f84461c.add(v11);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f84461c.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f84461c.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public V next() {
            return this.f84461c.next();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f84461c.nextIndex();
        }

        @Override // java.util.ListIterator
        public V previous() {
            return this.f84461c.previous();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f84461c.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f84461c.remove();
            if (this.f84460b.isEmpty()) {
                a.this.getMap().remove(this.f84459a);
            }
        }

        @Override // java.util.ListIterator
        public void set(V v11) {
            this.f84461c.set(v11);
        }

        public C0648a(K k11, int i11) {
            this.f84459a = k11;
            List<V> listA = o.a(a.this.getMap().get(k11));
            this.f84460b = listA;
            this.f84461c = listA.listIterator(i11);
        }
    }
}
