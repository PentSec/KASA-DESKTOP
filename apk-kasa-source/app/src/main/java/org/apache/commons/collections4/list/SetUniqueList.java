package org.apache.commons.collections4.list;

import ah0.c;
import ah0.d;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import org.apache.commons.collections4.set.UnmodifiableSet;
import zg0.o;

/* JADX INFO: loaded from: classes8.dex */
public class SetUniqueList<E> extends AbstractSerializableListDecorator<E> {
    private static final long serialVersionUID = 7196982186153478694L;
    private final Set<E> set;

    static class a<E> extends c<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<E> f84361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private E f84362c;

        protected a(Iterator<E> it, Set<E> set) {
            super(it);
            this.f84362c = null;
            this.f84361b = set;
        }

        @Override // ah0.c, java.util.Iterator
        public E next() {
            E e11 = (E) super.next();
            this.f84362c = e11;
            return e11;
        }

        @Override // ah0.e, java.util.Iterator
        public void remove() {
            super.remove();
            this.f84361b.remove(this.f84362c);
            this.f84362c = null;
        }
    }

    static class b<E> extends d<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<E> f84363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private E f84364c;

        protected b(ListIterator<E> listIterator, Set<E> set) {
            super(listIterator);
            this.f84364c = null;
            this.f84363b = set;
        }

        @Override // ah0.d, java.util.ListIterator
        public void add(E e11) {
            if (this.f84363b.contains(e11)) {
                return;
            }
            super.add(e11);
            this.f84363b.add(e11);
        }

        @Override // ah0.d, java.util.ListIterator, java.util.Iterator
        public E next() {
            E e11 = (E) super.next();
            this.f84364c = e11;
            return e11;
        }

        @Override // ah0.d, java.util.ListIterator
        public E previous() {
            E e11 = (E) super.previous();
            this.f84364c = e11;
            return e11;
        }

        @Override // ah0.d, java.util.ListIterator, java.util.Iterator
        public void remove() {
            super.remove();
            this.f84363b.remove(this.f84364c);
            this.f84364c = null;
        }

        @Override // ah0.d, java.util.ListIterator
        public void set(E e11) {
            throw new UnsupportedOperationException("ListIterator does not support set");
        }
    }

    protected SetUniqueList(List<E> list, Set<E> set) {
        super(list);
        if (set == null) {
            throw new NullPointerException("Set must not be null");
        }
        this.set = set;
    }

    public static <E> SetUniqueList<E> setUniqueList(List<E> list) {
        if (list == null) {
            throw new NullPointerException("List must not be null");
        }
        if (list.isEmpty()) {
            return new SetUniqueList<>(list, new HashSet());
        }
        ArrayList arrayList = new ArrayList(list);
        list.clear();
        SetUniqueList<E> setUniqueList = new SetUniqueList<>(list, new HashSet());
        setUniqueList.addAll(arrayList);
        return setUniqueList;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean add(E e11) {
        int size = size();
        add(size(), e11);
        return size != size();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return addAll(size(), collection);
    }

    public Set<E> asSet() {
        return UnmodifiableSet.unmodifiableSet(this.set);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public void clear() {
        super.clear();
        this.set.clear();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.set.contains(obj);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.set.containsAll(collection);
    }

    protected Set<E> createSetBasedOnList(Set<E> set, List<E> list) {
        if (set.getClass().equals(HashSet.class)) {
            return new HashSet(list.size());
        }
        try {
            return (Set) set.getClass().getDeclaredConstructor(set.getClass()).newInstance(set);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return new HashSet();
        }
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, zg0.a
    public Iterator<E> iterator() {
        return new a(super.iterator(), this.set);
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public ListIterator<E> listIterator() {
        return new b(super.listIterator(), this.set);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = this.set.remove(obj);
        if (zRemove) {
            super.remove(obj);
        }
        return zRemove;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll = this.set.retainAll(collection);
        if (!zRetainAll) {
            return false;
        }
        if (this.set.size() == 0) {
            super.clear();
        } else {
            super.retainAll(this.set);
        }
        return zRetainAll;
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public E set(int i11, E e11) {
        int iIndexOf = indexOf(e11);
        E e12 = (E) super.set(i11, e11);
        if (iIndexOf != -1 && iIndexOf != i11) {
            super.remove(iIndexOf);
        }
        this.set.remove(e12);
        this.set.add(e11);
        return e12;
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public List<E> subList(int i11, int i12) {
        List<E> listSubList = super.subList(i11, i12);
        return o.d(new SetUniqueList(listSubList, createSetBasedOnList(this.set, listSubList)));
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public boolean addAll(int i11, Collection<? extends E> collection) {
        ArrayList arrayList = new ArrayList();
        for (E e11 : collection) {
            if (this.set.add(e11)) {
                arrayList.add(e11);
            }
        }
        return super.addAll(i11, arrayList);
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public ListIterator<E> listIterator(int i11) {
        return new b(super.listIterator(i11), this.set);
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public E remove(int i11) {
        E e11 = (E) super.remove(i11);
        this.set.remove(e11);
        return e11;
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public void add(int i11, E e11) {
        if (this.set.contains(e11)) {
            return;
        }
        this.set.add(e11);
        super.add(i11, e11);
    }
}
