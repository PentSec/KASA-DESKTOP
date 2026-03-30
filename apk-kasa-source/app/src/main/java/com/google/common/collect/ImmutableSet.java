package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;
    private transient ImmutableList<E> asList;

    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        SerializedForm(Object[] elements) {
            this.elements = elements;
        }

        Object readResolve() {
            return ImmutableSet.copyOf(this.elements);
        }
    }

    public static class a<E> extends ImmutableCollection.a<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f7496d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7497e;

        public a() {
            super(4);
        }

        private void l(E element) {
            Objects.requireNonNull(this.f7496d);
            int length = this.f7496d.length - 1;
            int iHashCode = element.hashCode();
            int iC = c0.c(iHashCode);
            while (true) {
                int i11 = iC & length;
                Object[] objArr = this.f7496d;
                Object obj = objArr[i11];
                if (obj == null) {
                    objArr[i11] = element;
                    this.f7497e += iHashCode;
                    super.f(element);
                    return;
                } else if (obj.equals(element)) {
                    return;
                } else {
                    iC = i11 + 1;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> a(E element) {
            com.google.common.base.l.r(element);
            if (this.f7496d != null && ImmutableSet.chooseTableSize(this.f7451b) <= this.f7496d.length) {
                l(element);
                return this;
            }
            this.f7496d = null;
            super.f(element);
            return this;
        }

        public a<E> j(E... elements) {
            if (this.f7496d != null) {
                for (E e11 : elements) {
                    a(e11);
                }
            } else {
                super.b(elements);
            }
            return this;
        }

        public a<E> k(Iterator<? extends E> elements) {
            com.google.common.base.l.r(elements);
            while (elements.hasNext()) {
                a(elements.next());
            }
            return this;
        }

        public ImmutableSet<E> m() {
            ImmutableSet<E> immutableSetConstruct;
            int i11 = this.f7451b;
            if (i11 == 0) {
                return ImmutableSet.of();
            }
            if (i11 == 1) {
                Object obj = this.f7450a[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.of(obj);
            }
            if (this.f7496d == null || ImmutableSet.chooseTableSize(i11) != this.f7496d.length) {
                immutableSetConstruct = ImmutableSet.construct(this.f7451b, this.f7450a);
                this.f7451b = immutableSetConstruct.size();
            } else {
                Object[] objArrCopyOf = ImmutableSet.shouldTrim(this.f7451b, this.f7450a.length) ? Arrays.copyOf(this.f7450a, this.f7451b) : this.f7450a;
                immutableSetConstruct = new RegularImmutableSet<>(objArrCopyOf, this.f7497e, this.f7496d, r5.length - 1, this.f7451b);
            }
            this.f7452c = true;
            this.f7496d = null;
            return immutableSetConstruct;
        }

        a(int capacity) {
            super(capacity);
            this.f7496d = new Object[ImmutableSet.chooseTableSize(capacity)];
        }
    }

    ImmutableSet() {
    }

    public static <E> a<E> builder() {
        return new a<>();
    }

    public static <E> a<E> builderWithExpectedSize(int expectedSize) {
        l.b(expectedSize, "expectedSize");
        return new a<>(expectedSize);
    }

    static int chooseTableSize(int setSize) {
        int iMax = Math.max(setSize, 2);
        if (iMax >= CUTOFF) {
            com.google.common.base.l.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * DESIRED_LOAD_FACTOR < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ImmutableSet<E> construct(int n11, Object... elements) {
        if (n11 == 0) {
            return of();
        }
        if (n11 == 1) {
            Object obj = elements[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iChooseTableSize = chooseTableSize(n11);
        Object[] objArr = new Object[iChooseTableSize];
        int i11 = iChooseTableSize - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < n11; i14++) {
            Object objA = l0.a(elements[i14], i14);
            int iHashCode = objA.hashCode();
            int iC = c0.c(iHashCode);
            while (true) {
                int i15 = iC & i11;
                Object obj2 = objArr[i15];
                if (obj2 == null) {
                    elements[i13] = objA;
                    objArr[i15] = objA;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iC++;
            }
        }
        Arrays.fill(elements, i13, n11, (Object) null);
        if (i13 == 1) {
            Object obj3 = elements[0];
            Objects.requireNonNull(obj3);
            return new SingletonImmutableSet(obj3);
        }
        if (chooseTableSize(i13) < iChooseTableSize / 2) {
            return construct(i13, elements);
        }
        if (shouldTrim(i13, elements.length)) {
            elements = Arrays.copyOf(elements, i13);
        }
        return new RegularImmutableSet(elements, i12, objArr, i11, i13);
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> elements) {
        if ((elements instanceof ImmutableSet) && !(elements instanceof SortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) elements;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        }
        Object[] array = elements.toArray();
        return construct(array.length, array);
    }

    public static <E> ImmutableSet<E> of() {
        return RegularImmutableSet.EMPTY;
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int actualUnique, int expectedUnique) {
        return actualUnique < (expectedUnique >> 1) + (expectedUnique >> 2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListCreateAsList = createAsList();
        this.asList = immutableListCreateAsList;
        return immutableListCreateAsList;
    }

    ImmutableList<E> createAsList() {
        return ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if ((object instanceof ImmutableSet) && isHashCodeFast() && ((ImmutableSet) object).isHashCodeFast() && hashCode() != object.hashCode()) {
            return false;
        }
        return Sets.a(this, object);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.b(this);
    }

    boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract g1<E> iterator();

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }

    public static <E> ImmutableSet<E> of(E element) {
        return new SingletonImmutableSet(element);
    }

    public static <E> ImmutableSet<E> of(E e12, E e22) {
        return construct(2, e12, e22);
    }

    public static <E> ImmutableSet<E> of(E e12, E e22, E e32) {
        return construct(3, e12, e22, e32);
    }

    public static <E> ImmutableSet<E> of(E e12, E e22, E e32, E e42) {
        return construct(4, e12, e22, e32, e42);
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> elements) {
        if (elements instanceof Collection) {
            return copyOf((Collection) elements);
        }
        return copyOf(elements.iterator());
    }

    public static <E> ImmutableSet<E> of(E e12, E e22, E e32, E e42, E e52) {
        return construct(5, e12, e22, e32, e42, e52);
    }

    @SafeVarargs
    public static <E> ImmutableSet<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E... others) {
        com.google.common.base.l.e(others.length <= 2147483641, "the total number of elements must fit in an int");
        int length = others.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e12;
        objArr[1] = e22;
        objArr[2] = e32;
        objArr[3] = e42;
        objArr[4] = e52;
        objArr[5] = e62;
        System.arraycopy(others, 0, objArr, 6, others.length);
        return construct(length, objArr);
    }

    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> elements) {
        if (!elements.hasNext()) {
            return of();
        }
        E next = elements.next();
        if (!elements.hasNext()) {
            return of((Object) next);
        }
        return new a().a(next).k(elements).m();
    }

    public static <E> ImmutableSet<E> copyOf(E[] elements) {
        int length = elements.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return construct(elements.length, (Object[]) elements.clone());
        }
        return of((Object) elements[0]);
    }
}
