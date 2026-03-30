package com.google.common.collect;

import com.google.common.collect.Sets;
import com.google.common.collect.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class Multisets {

    static class ImmutableEntry<E> extends b<E> implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;
        private final E element;

        ImmutableEntry(E element, int count) {
            this.element = element;
            this.count = count;
            l.b(count, "count");
        }

        @Override // com.google.common.collect.j0.a
        public final int getCount() {
            return this.count;
        }

        @Override // com.google.common.collect.j0.a
        public final E getElement() {
            return this.element;
        }

        public ImmutableEntry<E> nextInBucket() {
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    class a<E> extends d1<j0.a<E>, E> {
        a(Iterator backingIterator) {
            super(backingIterator);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(j0.a<E> entry) {
            return entry.getElement();
        }
    }

    static abstract class b<E> implements j0.a<E> {
        b() {
        }

        public boolean equals(Object object) {
            if (!(object instanceof j0.a)) {
                return false;
            }
            j0.a aVar = (j0.a) object;
            return getCount() == aVar.getCount() && com.google.common.base.i.a(getElement(), aVar.getElement());
        }

        public int hashCode() {
            E element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.j0.a
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    static abstract class c<E> extends Sets.b<E> {
        c() {
        }

        abstract j0<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            return a().contains(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c11) {
            return a().containsAll(c11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            return a().remove(o11, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().entrySet().size();
        }
    }

    static abstract class d<E> extends Sets.b<j0.a<E>> {
        d() {
        }

        abstract j0<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            if (!(o11 instanceof j0.a)) {
                return false;
            }
            j0.a aVar = (j0.a) o11;
            return aVar.getCount() > 0 && a().count(aVar.getElement()) == aVar.getCount();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof j0.a) {
                j0.a aVar = (j0.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return a().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    static final class e<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j0<E> f7647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<j0.a<E>> f7648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j0.a<E> f7649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7652f;

        e(j0<E> multiset, Iterator<j0.a<E>> entryIterator) {
            this.f7647a = multiset;
            this.f7648b = entryIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7650d > 0 || this.f7648b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f7650d == 0) {
                j0.a<E> next = this.f7648b.next();
                this.f7649c = next;
                int count = next.getCount();
                this.f7650d = count;
                this.f7651e = count;
            }
            this.f7650d--;
            this.f7652f = true;
            j0.a<E> aVar = this.f7649c;
            Objects.requireNonNull(aVar);
            return aVar.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            l.e(this.f7652f);
            if (this.f7651e == 1) {
                this.f7648b.remove();
            } else {
                j0<E> j0Var = this.f7647a;
                j0.a<E> aVar = this.f7649c;
                Objects.requireNonNull(aVar);
                j0Var.remove(aVar.getElement());
            }
            this.f7651e--;
            this.f7652f = false;
        }
    }

    private static <E> boolean a(j0<E> self, AbstractMapBasedMultiset<? extends E> elements) {
        if (elements.isEmpty()) {
            return false;
        }
        elements.addTo(self);
        return true;
    }

    private static <E> boolean b(j0<E> self, j0<? extends E> elements) {
        if (elements instanceof AbstractMapBasedMultiset) {
            return a(self, (AbstractMapBasedMultiset) elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        for (j0.a<? extends E> aVar : elements.entrySet()) {
            self.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    static <E> boolean c(j0<E> self, Collection<? extends E> elements) {
        com.google.common.base.l.r(self);
        com.google.common.base.l.r(elements);
        if (elements instanceof j0) {
            return b(self, d(elements));
        }
        if (elements.isEmpty()) {
            return false;
        }
        return Iterators.a(self, elements.iterator());
    }

    static <T> j0<T> d(Iterable<T> iterable) {
        return (j0) iterable;
    }

    static <E> Iterator<E> e(Iterator<j0.a<E>> entryIterator) {
        return new a(entryIterator);
    }

    static boolean f(j0<?> multiset, Object object) {
        if (object == multiset) {
            return true;
        }
        if (object instanceof j0) {
            j0 j0Var = (j0) object;
            if (multiset.size() == j0Var.size() && multiset.entrySet().size() == j0Var.entrySet().size()) {
                for (j0.a aVar : j0Var.entrySet()) {
                    if (multiset.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> j0.a<E> g(E e11, int n11) {
        return new ImmutableEntry(e11, n11);
    }

    static int h(Iterable<?> elements) {
        if (elements instanceof j0) {
            return ((j0) elements).elementSet().size();
        }
        return 11;
    }

    static <E> Iterator<E> i(j0<E> multiset) {
        return new e(multiset, multiset.entrySet().iterator());
    }

    static boolean j(j0<?> self, Collection<?> elementsToRemove) {
        if (elementsToRemove instanceof j0) {
            elementsToRemove = ((j0) elementsToRemove).elementSet();
        }
        return self.elementSet().removeAll(elementsToRemove);
    }

    static boolean k(j0<?> self, Collection<?> elementsToRetain) {
        com.google.common.base.l.r(elementsToRetain);
        if (elementsToRetain instanceof j0) {
            elementsToRetain = ((j0) elementsToRetain).elementSet();
        }
        return self.elementSet().retainAll(elementsToRetain);
    }

    static <E> int l(j0<E> self, E element, int count) {
        l.b(count, "count");
        int iCount = self.count(element);
        int i11 = count - iCount;
        if (i11 > 0) {
            self.add(element, i11);
        } else if (i11 < 0) {
            self.remove(element, -i11);
        }
        return iCount;
    }

    static <E> boolean m(j0<E> self, E element, int oldCount, int newCount) {
        l.b(oldCount, "oldCount");
        l.b(newCount, "newCount");
        if (self.count(element) != oldCount) {
            return false;
        }
        self.setCount(element, newCount);
        return true;
    }
}
