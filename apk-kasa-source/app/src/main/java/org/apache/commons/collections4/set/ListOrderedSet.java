package org.apache.commons.collections4.set;

import ah0.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import org.apache.commons.collections4.functors.UniquePredicate;
import org.apache.commons.collections4.list.UnmodifiableList;
import zg0.e;
import zg0.u;

/* JADX INFO: loaded from: classes8.dex */
public class ListOrderedSet<E> extends AbstractSerializableSetDecorator<E> {
    private static final long serialVersionUID = -228664372470420141L;
    private final List<E> setOrder;

    static class b<E> extends c<E> implements u<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Collection<E> f84517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private E f84518c;

        @Override // ah0.c, java.util.Iterator
        public E next() {
            E next = a().next();
            this.f84518c = next;
            return next;
        }

        @Override // ah0.e, java.util.Iterator
        public void remove() {
            this.f84517b.remove(this.f84518c);
            a().remove();
            this.f84518c = null;
        }

        private b(ListIterator<E> listIterator, Collection<E> collection) {
            super(listIterator);
            this.f84517b = collection;
        }
    }

    public ListOrderedSet() {
        super(new HashSet());
        this.setOrder = new ArrayList();
    }

    public static <E> ListOrderedSet<E> listOrderedSet(Set<E> set, List<E> list) {
        if (set == null) {
            throw new NullPointerException("Set must not be null");
        }
        if (list == null) {
            throw new NullPointerException("List must not be null");
        }
        if (set.size() > 0 || list.size() > 0) {
            throw new IllegalArgumentException("Set and List must be empty");
        }
        return new ListOrderedSet<>(set, list);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean add(E e11) {
        if (!decorated().add(e11)) {
            return false;
        }
        this.setOrder.add(e11);
        return true;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public List<E> asList() {
        return UnmodifiableList.unmodifiableList(this.setOrder);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public void clear() {
        decorated().clear();
        this.setOrder.clear();
    }

    public E get(int i11) {
        return this.setOrder.get(i11);
    }

    public int indexOf(Object obj) {
        return this.setOrder.indexOf(obj);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = decorated().remove(obj);
        if (zRemove) {
            this.setOrder.remove(obj);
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
        boolean zRetainAll = decorated().retainAll(collection);
        if (!zRetainAll) {
            return false;
        }
        if (decorated().size() == 0) {
            this.setOrder.clear();
        } else {
            Iterator<E> it = this.setOrder.iterator();
            while (it.hasNext()) {
                if (!decorated().contains(it.next())) {
                    it.remove();
                }
            }
        }
        return zRetainAll;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public Object[] toArray() {
        return this.setOrder.toArray();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public String toString() {
        return this.setOrder.toString();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, zg0.a
    public u<E> iterator() {
        return new b(this.setOrder.listIterator(), decorated());
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.setOrder.toArray(tArr);
    }

    protected ListOrderedSet(Set<E> set) {
        super(set);
        this.setOrder = new ArrayList(set);
    }

    public void add(int i11, E e11) {
        if (contains(e11)) {
            return;
        }
        decorated().add(e11);
        this.setOrder.add(i11, e11);
    }

    public boolean addAll(int i11, Collection<? extends E> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (E e11 : collection) {
            if (!contains(e11)) {
                decorated().add(e11);
                arrayList.add(e11);
                z11 = true;
            }
        }
        if (z11) {
            this.setOrder.addAll(i11, arrayList);
        }
        return z11;
    }

    public E remove(int i11) {
        E eRemove = this.setOrder.remove(i11);
        remove(eRemove);
        return eRemove;
    }

    protected ListOrderedSet(Set<E> set, List<E> list) {
        super(set);
        if (list != null) {
            this.setOrder = list;
            return;
        }
        throw new NullPointerException("List must not be null");
    }

    public static <E> ListOrderedSet<E> listOrderedSet(Set<E> set) {
        return new ListOrderedSet<>(set);
    }

    public static <E> ListOrderedSet<E> listOrderedSet(List<E> list) {
        if (list != null) {
            e.e(list, UniquePredicate.uniquePredicate());
            return new ListOrderedSet<>(new HashSet(list), list);
        }
        throw new NullPointerException("List must not be null");
    }
}
