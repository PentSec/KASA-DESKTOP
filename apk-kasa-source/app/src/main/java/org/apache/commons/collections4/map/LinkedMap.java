package org.apache.commons.collections4.map;

import ah0.r;
import ah0.s;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.apache.commons.collections4.list.UnmodifiableList;
import org.apache.commons.collections4.map.c;

/* JADX INFO: loaded from: classes8.dex */
public class LinkedMap<K, V> extends c<K, V> implements Serializable, Cloneable {
    private static final long serialVersionUID = 9077234323521161066L;

    static class a<K> extends AbstractList<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedMap<K, ?> f84407a;

        a(LinkedMap<K, ?> linkedMap) {
            this.f84407a = linkedMap;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f84407a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean containsAll(Collection<?> collection) {
            return this.f84407a.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractList, java.util.List
        public K get(int i11) {
            return this.f84407a.get(i11);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            return this.f84407a.indexOf(obj);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<K> iterator() {
            return r.a(this.f84407a.keySet().iterator());
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            return this.f84407a.indexOf(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<K> listIterator() {
            return s.a(super.listIterator());
        }

        @Override // java.util.AbstractList, java.util.List
        public K remove(int i11) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84407a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<K> subList(int i11, int i12) {
            return UnmodifiableList.unmodifiableList(super.subList(i11, i12));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            return this.f84407a.keySet().toArray();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<K> listIterator(int i11) {
            return s.a(super.listIterator(i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public <T> T[] toArray(T[] tArr) {
            return (T[]) this.f84407a.keySet().toArray(tArr);
        }
    }

    public LinkedMap() {
        super(16, 0.75f, 12);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        doReadObject(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        doWriteObject(objectOutputStream);
    }

    public List<K> asList() {
        return new a(this);
    }

    public K get(int i11) {
        return getEntry(i11).getKey();
    }

    public V getValue(int i11) {
        return getEntry(i11).getValue();
    }

    public int indexOf(Object obj) {
        Object objConvertKey = convertKey(obj);
        c.C0647c<K, V> c0647c = this.header.f84451f;
        int i11 = 0;
        while (c0647c != this.header) {
            if (isEqualKey(objConvertKey, c0647c.f84441c)) {
                return i11;
            }
            c0647c = c0647c.f84451f;
            i11++;
        }
        return -1;
    }

    public V remove(int i11) {
        return remove(get(i11));
    }

    public LinkedMap(int i11) {
        super(i11);
    }

    public LinkedMap(int i11, float f11) {
        super(i11, f11);
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap
    public LinkedMap<K, V> clone() {
        return (LinkedMap) super.clone();
    }

    public LinkedMap(Map<? extends K, ? extends V> map) {
        super(map);
    }
}
