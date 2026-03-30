package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.j0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements z0<E> {
    transient ImmutableSortedMultiset<E> descendingMultiset;

    private static final class SerializedForm<E> implements Serializable {
        final Comparator<? super E> comparator;
        final int[] counts;
        final E[] elements;

        SerializedForm(z0<E> z0Var) {
            this.comparator = z0Var.comparator();
            int size = z0Var.entrySet().size();
            this.elements = (E[]) new Object[size];
            this.counts = new int[size];
            int i11 = 0;
            for (j0.a<E> aVar : z0Var.entrySet()) {
                this.elements[i11] = aVar.getElement();
                this.counts[i11] = aVar.getCount();
                i11++;
            }
        }

        Object readResolve() {
            int length = this.elements.length;
            a aVar = new a(this.comparator);
            for (int i11 = 0; i11 < length; i11++) {
                aVar.j(this.elements[i11], this.counts[i11]);
            }
            return aVar.k();
        }
    }

    public static class a<E> extends ImmutableMultiset.b<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Comparator<? super E> f7503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        E[] f7504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int[] f7505f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7506g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7507h;

        public a(Comparator<? super E> comparator) {
            super(true);
            this.f7503d = (Comparator) com.google.common.base.l.r(comparator);
            this.f7504e = (E[]) new Object[4];
            this.f7505f = new int[4];
        }

        private void s(boolean z11) {
            int i11 = this.f7506g;
            if (i11 == 0) {
                return;
            }
            Object[] objArr = (E[]) Arrays.copyOf(this.f7504e, i11);
            Arrays.sort(objArr, this.f7503d);
            int i12 = 1;
            for (int i13 = 1; i13 < objArr.length; i13++) {
                if (this.f7503d.compare((Object) objArr[i12 - 1], (Object) objArr[i13]) < 0) {
                    objArr[i12] = objArr[i13];
                    i12++;
                }
            }
            Arrays.fill(objArr, i12, this.f7506g, (Object) null);
            if (z11) {
                int i14 = i12 * 4;
                int i15 = this.f7506g;
                if (i14 > i15 * 3) {
                    objArr = (E[]) Arrays.copyOf(objArr, com.google.common.math.c.f(i15, (i15 / 2) + 1));
                }
            }
            int[] iArr = new int[objArr.length];
            for (int i16 = 0; i16 < this.f7506g; i16++) {
                int iBinarySearch = Arrays.binarySearch(objArr, 0, i12, this.f7504e[i16], this.f7503d);
                int i17 = this.f7505f[i16];
                if (i17 >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + i17;
                } else {
                    iArr[iBinarySearch] = ~i17;
                }
            }
            this.f7504e = (E[]) objArr;
            this.f7505f = iArr;
            this.f7506g = i12;
        }

        private void t() {
            s(false);
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f7506g;
                if (i11 >= i13) {
                    Arrays.fill(this.f7504e, i12, i13, (Object) null);
                    Arrays.fill(this.f7505f, i12, this.f7506g, 0);
                    this.f7506g = i12;
                    return;
                }
                int[] iArr = this.f7505f;
                int i14 = iArr[i11];
                if (i14 > 0) {
                    E[] eArr = this.f7504e;
                    eArr[i12] = eArr[i11];
                    iArr[i12] = i14;
                    i12++;
                }
                i11++;
            }
        }

        private void u() {
            int i11 = this.f7506g;
            E[] eArr = this.f7504e;
            if (i11 == eArr.length) {
                s(true);
            } else if (this.f7507h) {
                this.f7504e = (E[]) Arrays.copyOf(eArr, eArr.length);
            }
            this.f7507h = false;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public a<E> a(E element) {
            return j(element, 1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public a<E> g(E... elements) {
            for (E e11 : elements) {
                a(e11);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<E> h(Iterable<? extends E> elements) {
            if (elements instanceof j0) {
                for (j0.a<E> aVar : ((j0) elements).entrySet()) {
                    j(aVar.getElement(), aVar.getCount());
                }
            } else {
                Iterator<? extends E> it = elements.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<E> i(Iterator<? extends E> elements) {
            while (elements.hasNext()) {
                a(elements.next());
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a<E> j(E element, int occurrences) {
            com.google.common.base.l.r(element);
            l.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return this;
            }
            u();
            E[] eArr = this.f7504e;
            int i11 = this.f7506g;
            eArr[i11] = element;
            this.f7505f[i11] = occurrences;
            this.f7506g = i11 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedMultiset<E> k() {
            t();
            int i11 = this.f7506g;
            if (i11 == 0) {
                return ImmutableSortedMultiset.emptyMultiset(this.f7503d);
            }
            RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.construct(this.f7503d, i11, this.f7504e);
            long[] jArr = new long[this.f7506g + 1];
            int i12 = 0;
            while (i12 < this.f7506g) {
                int i13 = i12 + 1;
                jArr[i13] = jArr[i12] + ((long) this.f7505f[i12]);
                i12 = i13;
            }
            this.f7507h = true;
            return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.f7506g);
        }
    }

    ImmutableSortedMultiset() {
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset copyOf(Comparable[] elements) {
        return copyOf(Ordering.natural(), Arrays.asList(elements));
    }

    public static <E> ImmutableSortedMultiset<E> copyOfSorted(z0<E> sortedMultiset) {
        return copyOfSortedEntries(sortedMultiset.comparator(), Lists.j(sortedMultiset.entrySet()));
    }

    private static <E> ImmutableSortedMultiset<E> copyOfSortedEntries(Comparator<? super E> comparator, Collection<j0.a<E>> entries) {
        if (entries.isEmpty()) {
            return emptyMultiset(comparator);
        }
        ImmutableList.a aVar = new ImmutableList.a(entries.size());
        long[] jArr = new long[entries.size() + 1];
        int i11 = 0;
        for (j0.a<E> aVar2 : entries) {
            aVar.a(aVar2.getElement());
            int i12 = i11 + 1;
            jArr[i12] = jArr[i11] + ((long) aVar2.getCount());
            i11 = i12;
        }
        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(aVar.k(), comparator), jArr, 0, entries.size());
    }

    static <E> ImmutableSortedMultiset<E> emptyMultiset(Comparator<? super E> comparator) {
        return Ordering.natural().equals(comparator) ? (ImmutableSortedMultiset<E>) RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET : new RegularImmutableSortedMultiset(comparator);
    }

    public static <E extends Comparable<?>> a<E> naturalOrder() {
        return new a<>(Ordering.natural());
    }

    public static <E> ImmutableSortedMultiset<E> of() {
        return (ImmutableSortedMultiset<E>) RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    }

    public static <E> a<E> orderedBy(Comparator<E> comparator) {
        return new a<>(comparator);
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> a<E> reverseOrder() {
        return new a<>(Ordering.natural().reverse());
    }

    @Override // com.google.common.collect.z0, com.google.common.collect.x0
    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    @Override // com.google.common.collect.ImmutableSortedMultisetFauxverideShim, com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public abstract /* synthetic */ int count(Object element);

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public abstract ImmutableSortedSet<E> elementSet();

    public abstract /* synthetic */ j0.a<E> firstEntry();

    public abstract ImmutableSortedMultiset<E> headMultiset(E upperBound, BoundType boundType);

    public abstract /* synthetic */ j0.a<E> lastEntry();

    @Override // com.google.common.collect.z0
    @Deprecated
    public final j0.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.z0
    @Deprecated
    public final j0.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableSortedMultiset<E> tailMultiset(E lowerBound, BoundType boundType);

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> elements) {
        return copyOf(Ordering.natural(), elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable element) {
        return new RegularImmutableSortedMultiset((RegularImmutableSortedSet) ImmutableSortedSet.of(element), new long[]{0, 1}, 0, 1);
    }

    public ImmutableSortedMultiset<E> descendingMultiset() {
        ImmutableSortedMultiset<E> immutableSortedMultisetEmptyMultiset = this.descendingMultiset;
        if (immutableSortedMultisetEmptyMultiset == null) {
            immutableSortedMultisetEmptyMultiset = isEmpty() ? emptyMultiset(Ordering.from(comparator()).reverse()) : new DescendingImmutableSortedMultiset<>(this);
            this.descendingMultiset = immutableSortedMultisetEmptyMultiset;
        }
        return immutableSortedMultisetEmptyMultiset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.z0
    public ImmutableSortedMultiset<E> subMultiset(E lowerBound, BoundType lowerBoundType, E upperBound, BoundType upperBoundType) {
        com.google.common.base.l.m(comparator().compare(lowerBound, upperBound) <= 0, "Expected lowerBound <= upperBound but %s > %s", lowerBound, upperBound);
        return tailMultiset((Object) lowerBound, lowerBoundType).headMultiset((Object) upperBound, upperBoundType);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> elements) {
        return copyOf(Ordering.natural(), elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable e12, Comparable e22) {
        return copyOf(Ordering.natural(), Arrays.asList(e12, e22));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> elements) {
        com.google.common.base.l.r(comparator);
        return new a(comparator).i(elements).k();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable e12, Comparable e22, Comparable e32) {
        return copyOf(Ordering.natural(), Arrays.asList(e12, e22, e32));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable e12, Comparable e22, Comparable e32, Comparable e42) {
        return copyOf(Ordering.natural(), Arrays.asList(e12, e22, e32, e42));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        if (elements instanceof ImmutableSortedMultiset) {
            ImmutableSortedMultiset<E> immutableSortedMultiset = (ImmutableSortedMultiset) elements;
            if (comparator.equals(immutableSortedMultiset.comparator())) {
                return immutableSortedMultiset.isPartialView() ? copyOfSortedEntries(comparator, immutableSortedMultiset.entrySet().asList()) : immutableSortedMultiset;
            }
        }
        return new a(comparator).h(elements).k();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable e12, Comparable e22, Comparable e32, Comparable e42, Comparable e52) {
        return copyOf(Ordering.natural(), Arrays.asList(e12, e22, e32, e42, e52));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable e12, Comparable e22, Comparable e32, Comparable e42, Comparable e52, Comparable e62, Comparable... remaining) {
        ArrayList arrayListL = Lists.l(remaining.length + 6);
        Collections.addAll(arrayListL, e12, e22, e32, e42, e52, e62);
        Collections.addAll(arrayListL, remaining);
        return copyOf(Ordering.natural(), arrayListL);
    }
}
