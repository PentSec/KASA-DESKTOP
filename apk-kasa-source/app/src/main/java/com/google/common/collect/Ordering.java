package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ordering<T> implements Comparator<T> {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    static class IncomparableValueException extends ClassCastException {
        private static final long serialVersionUID = 0;
        final Object value;

        IncomparableValueException(Object value) {
            super("Cannot compare value: " + value);
            this.value = value;
        }
    }

    static class a extends Ordering<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f7657a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ConcurrentMap<Object, Integer> f7658b = p0.j(new MapMaker()).i();

        a() {
        }

        private Integer a(Object obj) {
            Integer num = this.f7658b.get(obj);
            if (num != null) {
                return num;
            }
            Integer numValueOf = Integer.valueOf(this.f7657a.getAndIncrement());
            Integer numPutIfAbsent = this.f7658b.putIfAbsent(obj, numValueOf);
            return numPutIfAbsent != null ? numPutIfAbsent : numValueOf;
        }

        int b(Object object) {
            return System.identityHashCode(object);
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public int compare(Object left, Object right) {
            if (left == right) {
                return 0;
            }
            if (left == null) {
                return -1;
            }
            if (right == null) {
                return 1;
            }
            int iB = b(left);
            int iB2 = b(right);
            if (iB != iB2) {
                return iB < iB2 ? -1 : 1;
            }
            int iCompareTo = a(left).compareTo(a(right));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Ordering<Object> f7659a = new a();
    }

    protected Ordering() {
    }

    public static Ordering<Object> allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static Ordering<Object> arbitrary() {
        return b.f7659a;
    }

    public static <T> Ordering<T> explicit(List<T> valuesInOrder) {
        return new ExplicitOrdering(valuesInOrder);
    }

    public static <T> Ordering<T> from(Comparator<T> comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new ComparatorOrdering(comparator);
    }

    public static <C extends Comparable> Ordering<C> natural() {
        return NaturalOrdering.INSTANCE;
    }

    public static Ordering<Object> usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<? extends T> sortedList, T key) {
        return Collections.binarySearch(sortedList, key, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(T left, T right);

    public <U extends T> Ordering<U> compound(Comparator<? super U> secondaryComparator) {
        return new CompoundOrdering(this, (Comparator) com.google.common.base.l.r(secondaryComparator));
    }

    public <E extends T> List<E> greatestOf(Iterable<E> iterable, int k11) {
        return reverse().leastOf(iterable, k11);
    }

    public <E extends T> ImmutableList<E> immutableSortedCopy(Iterable<E> elements) {
        return ImmutableList.sortedCopyOf(this, elements);
    }

    public boolean isOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E extends T> List<E> leastOf(Iterable<E> iterable, int k11) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) k11) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > k11) {
                    array = Arrays.copyOf(array, k11);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), k11);
    }

    public <S extends T> Ordering<Iterable<S>> lexicographical() {
        return new LexicographicalOrdering(this);
    }

    public <E extends T> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E extends T> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <S extends T> Ordering<S> nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    public <S extends T> Ordering<S> nullsLast() {
        return new NullsLastOrdering(this);
    }

    <T2 extends T> Ordering<Map.Entry<T2, ?>> onKeys() {
        return (Ordering<Map.Entry<T2, ?>>) onResultOf(Maps.k());
    }

    public <F> Ordering<F> onResultOf(com.google.common.base.e<F, ? extends T> function) {
        return new ByFunctionOrdering(function, this);
    }

    public <S extends T> Ordering<S> reverse() {
        return new ReverseOrdering(this);
    }

    public <E extends T> List<E> sortedCopy(Iterable<E> elements) {
        Object[] objArrL = e0.l(elements);
        Arrays.sort(objArrL, this);
        return Lists.j(Arrays.asList(objArrL));
    }

    public static <T> Ordering<T> compound(Iterable<? extends Comparator<? super T>> comparators) {
        return new CompoundOrdering(comparators);
    }

    public static <T> Ordering<T> explicit(T leastValue, T... remainingValuesInOrder) {
        return explicit(Lists.a(leastValue, remainingValuesInOrder));
    }

    public <E extends T> List<E> greatestOf(Iterator<E> iterator, int k11) {
        return reverse().leastOf(iterator, k11);
    }

    @Deprecated
    public static <T> Ordering<T> from(Ordering<T> ordering) {
        return (Ordering) com.google.common.base.l.r(ordering);
    }

    public <E extends T> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E extends T> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E max(E a11, E b11) {
        return compare(a11, b11) >= 0 ? a11 : b11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E min(E a11, E b11) {
        return compare(a11, b11) <= 0 ? a11 : b11;
    }

    public <E extends T> E max(E e11, E e12, E e13, E... eArr) {
        E e14 = (E) max(max(e11, e12), e13);
        for (E e15 : eArr) {
            e14 = (E) max(e14, e15);
        }
        return e14;
    }

    public <E extends T> E min(E e11, E e12, E e13, E... eArr) {
        E e14 = (E) min(min(e11, e12), e13);
        for (E e15 : eArr) {
            e14 = (E) min(e14, e15);
        }
        return e14;
    }

    public <E extends T> List<E> leastOf(Iterator<E> iterator, int k11) {
        com.google.common.base.l.r(iterator);
        l.b(k11, "k");
        if (k11 == 0 || !iterator.hasNext()) {
            return Collections.emptyList();
        }
        if (k11 >= 1073741823) {
            ArrayList arrayListK = Lists.k(iterator);
            Collections.sort(arrayListK, this);
            if (arrayListK.size() > k11) {
                arrayListK.subList(k11, arrayListK.size()).clear();
            }
            arrayListK.trimToSize();
            return Collections.unmodifiableList(arrayListK);
        }
        c1 c1VarA = c1.a(k11, this);
        c1VarA.c(iterator);
        return c1VarA.f();
    }
}
