package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.j0;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class TreeMultiset<E> extends h<E> implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient e<E> header;
    private final transient GeneralRange<E> range;
    private final transient f<e<E>> rootReference;

    private enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int nodeAggregate(e<?> node) {
                return ((e) node).f7752b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long treeAggregate(e<?> root) {
                if (root == null) {
                    return 0L;
                }
                return ((e) root).f7754d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int nodeAggregate(e<?> node) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long treeAggregate(e<?> root) {
                if (root == null) {
                    return 0L;
                }
                return ((e) root).f7753c;
            }
        };

        abstract int nodeAggregate(e<?> node);

        abstract long treeAggregate(e<?> root);

        /* synthetic */ Aggregate(a aVar) {
            this();
        }
    }

    class a extends Multisets.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f7742a;

        a(final e val$baseEntry) {
            this.f7742a = val$baseEntry;
        }

        @Override // com.google.common.collect.j0.a
        public int getCount() {
            int iW = this.f7742a.w();
            return iW == 0 ? TreeMultiset.this.count(getElement()) : iW;
        }

        @Override // com.google.common.collect.j0.a
        public E getElement() {
            return (E) this.f7742a.x();
        }
    }

    class b implements Iterator<j0.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<E> f7744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j0.a<E> f7745b;

        b() {
            this.f7744a = TreeMultiset.this.firstNode();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j0.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            TreeMultiset treeMultiset = TreeMultiset.this;
            e<E> eVar = this.f7744a;
            Objects.requireNonNull(eVar);
            j0.a<E> aVarWrapEntry = treeMultiset.wrapEntry(eVar);
            this.f7745b = aVarWrapEntry;
            if (this.f7744a.L() == TreeMultiset.this.header) {
                this.f7744a = null;
            } else {
                this.f7744a = this.f7744a.L();
            }
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f7744a == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooHigh(this.f7744a.x())) {
                return true;
            }
            this.f7744a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.l.x(this.f7745b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f7745b.getElement(), 0);
            this.f7745b = null;
        }
    }

    class c implements Iterator<j0.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<E> f7747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j0.a<E> f7748b = null;

        c() {
            this.f7747a = TreeMultiset.this.lastNode();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j0.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.f7747a);
            j0.a<E> aVarWrapEntry = TreeMultiset.this.wrapEntry(this.f7747a);
            this.f7748b = aVarWrapEntry;
            if (this.f7747a.z() == TreeMultiset.this.header) {
                this.f7747a = null;
            } else {
                this.f7747a = this.f7747a.z();
            }
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f7747a == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooLow(this.f7747a.x())) {
                return true;
            }
            this.f7747a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.l.x(this.f7748b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f7748b.getElement(), 0);
            this.f7748b = null;
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7750a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f7750a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7750a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static final class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f7760a;

        private f() {
        }

        public void a(T expected, T newValue) {
            if (this.f7760a != expected) {
                throw new ConcurrentModificationException();
            }
            this.f7760a = newValue;
        }

        void b() {
            this.f7760a = null;
        }

        public T c() {
            return this.f7760a;
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    TreeMultiset(f<e<E>> rootReference, GeneralRange<E> range, e<E> endLink) {
        super(range.comparator());
        this.rootReference = rootReference;
        this.range = range;
        this.header = endLink;
    }

    private long aggregateAboveRange(Aggregate aggr, e<E> node) {
        long jTreeAggregate;
        long jAggregateAboveRange;
        if (node == null) {
            return 0L;
        }
        int iCompare = comparator().compare(k0.a(this.range.getUpperEndpoint()), node.x());
        if (iCompare > 0) {
            return aggregateAboveRange(aggr, ((e) node).f7757g);
        }
        if (iCompare == 0) {
            int i11 = d.f7750a[this.range.getUpperBoundType().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return aggr.treeAggregate(((e) node).f7757g);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggr.nodeAggregate(node);
            jAggregateAboveRange = aggr.treeAggregate(((e) node).f7757g);
        } else {
            jTreeAggregate = aggr.treeAggregate(((e) node).f7757g) + ((long) aggr.nodeAggregate(node));
            jAggregateAboveRange = aggregateAboveRange(aggr, ((e) node).f7756f);
        }
        return jTreeAggregate + jAggregateAboveRange;
    }

    private long aggregateBelowRange(Aggregate aggr, e<E> node) {
        long jTreeAggregate;
        long jAggregateBelowRange;
        if (node == null) {
            return 0L;
        }
        int iCompare = comparator().compare(k0.a(this.range.getLowerEndpoint()), node.x());
        if (iCompare < 0) {
            return aggregateBelowRange(aggr, ((e) node).f7756f);
        }
        if (iCompare == 0) {
            int i11 = d.f7750a[this.range.getLowerBoundType().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return aggr.treeAggregate(((e) node).f7756f);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggr.nodeAggregate(node);
            jAggregateBelowRange = aggr.treeAggregate(((e) node).f7756f);
        } else {
            jTreeAggregate = aggr.treeAggregate(((e) node).f7756f) + ((long) aggr.nodeAggregate(node));
            jAggregateBelowRange = aggregateBelowRange(aggr, ((e) node).f7757g);
        }
        return jTreeAggregate + jAggregateBelowRange;
    }

    private long aggregateForEntries(Aggregate aggr) {
        e<E> eVarC = this.rootReference.c();
        long jTreeAggregate = aggr.treeAggregate(eVarC);
        if (this.range.hasLowerBound()) {
            jTreeAggregate -= aggregateBelowRange(aggr, eVarC);
        }
        return this.range.hasUpperBound() ? jTreeAggregate - aggregateAboveRange(aggr, eVarC) : jTreeAggregate;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(Ordering.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e<E> firstNode() {
        e<E> eVarL;
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            Object objA = k0.a(this.range.getLowerEndpoint());
            eVarL = eVarC.s(comparator(), objA);
            if (eVarL == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(objA, eVarL.x()) == 0) {
                eVarL = eVarL.L();
            }
        } else {
            eVarL = this.header.L();
        }
        if (eVarL == this.header || !this.range.contains(eVarL.x())) {
            return null;
        }
        return eVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e<E> lastNode() {
        e<E> eVarZ;
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            Object objA = k0.a(this.range.getUpperEndpoint());
            eVarZ = eVarC.v(comparator(), objA);
            if (eVarZ == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(objA, eVarZ.x()) == 0) {
                eVarZ = eVarZ.z();
            }
        } else {
            eVarZ = this.header.z();
        }
        if (eVarZ == this.header || !this.range.contains(eVarZ.x())) {
            return null;
        }
        return eVarZ;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Comparator comparator = (Comparator) stream.readObject();
        u0.a(h.class, "comparator").b(this, comparator);
        u0.a(TreeMultiset.class, "range").b(this, GeneralRange.all(comparator));
        u0.a(TreeMultiset.class, "rootReference").b(this, new f(null));
        e eVar = new e();
        u0.a(TreeMultiset.class, "header").b(this, eVar);
        successor(eVar, eVar);
        u0.f(this, stream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(e<T> a11, e<T> b11) {
        ((e) a11).f7759i = b11;
        ((e) b11).f7758h = a11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j0.a<E> wrapEntry(final e<E> baseEntry) {
        return new a(baseEntry);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(elementSet().comparator());
        u0.k(this, stream);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int add(E element, int occurrences) {
        l.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        com.google.common.base.l.d(this.range.contains(element));
        e<E> eVarC = this.rootReference.c();
        if (eVarC != null) {
            int[] iArr = new int[1];
            this.rootReference.a(eVarC, eVarC.o(comparator(), element, occurrences, iArr));
            return iArr[0];
        }
        comparator().compare(element, element);
        e<E> eVar = new e<>(element, occurrences);
        e<E> eVar2 = this.header;
        successor(eVar2, eVar, eVar2);
        this.rootReference.a(eVarC, eVar);
        return 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            Iterators.d(entryIterator());
            return;
        }
        e<E> eVarL = this.header.L();
        while (true) {
            e<E> eVar = this.header;
            if (eVarL == eVar) {
                successor(eVar, eVar);
                this.rootReference.b();
                return;
            }
            e<E> eVarL2 = eVarL.L();
            ((e) eVarL).f7752b = 0;
            ((e) eVarL).f7756f = null;
            ((e) eVarL).f7757g = null;
            ((e) eVarL).f7758h = null;
            ((e) eVarL).f7759i = null;
            eVarL = eVarL2;
        }
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0, com.google.common.collect.x0
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean contains(Object element) {
        return super.contains(element);
    }

    @Override // com.google.common.collect.j0
    public int count(Object element) {
        try {
            e<E> eVarC = this.rootReference.c();
            if (this.range.contains(element) && eVarC != null) {
                return eVarC.t(comparator(), element);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.h
    Iterator<j0.a<E>> descendingEntryIterator() {
        return new c();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ z0 descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.d
    int distinctElements() {
        return Ints.k(aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.d
    Iterator<E> elementIterator() {
        return Multisets.e(entryIterator());
    }

    @Override // com.google.common.collect.h, com.google.common.collect.d, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d
    Iterator<j0.a<E>> entryIterator() {
        return new b();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ j0.a firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.z0
    public z0<E> headMultiset(E upperBound, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), upperBound, boundType)), this.header);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ j0.a lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ j0.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ j0.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int remove(Object element, int occurrences) {
        l.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        e<E> eVarC = this.rootReference.c();
        int[] iArr = new int[1];
        try {
            if (this.range.contains(element) && eVarC != null) {
                this.rootReference.a(eVarC, eVarC.E(comparator(), element, occurrences, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int setCount(E element, int count) {
        l.b(count, "count");
        if (!this.range.contains(element)) {
            com.google.common.base.l.d(count == 0);
            return 0;
        }
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            if (count > 0) {
                add(element, count);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.a(eVarC, eVarC.K(comparator(), element, count, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public int size() {
        return Ints.k(aggregateForEntries(Aggregate.SIZE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ z0 subMultiset(Object fromElement, BoundType fromBoundType, Object toElement, BoundType toBoundType) {
        return super.subMultiset(fromElement, fromBoundType, toElement, toBoundType);
    }

    @Override // com.google.common.collect.z0
    public z0<E> tailMultiset(E lowerBound, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), lowerBound, boundType)), this.header);
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(Ordering.natural()) : new TreeMultiset<>(comparator);
    }

    static int distinctElements(e<?> node) {
        if (node == null) {
            return 0;
        }
        return ((e) node).f7753c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(e<T> a11, e<T> b11, e<T> c11) {
        successor(a11, b11);
        successor(b11, c11);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> elements) {
        TreeMultiset<E> treeMultisetCreate = create();
        e0.a(treeMultisetCreate, elements);
        return treeMultisetCreate;
    }

    TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        e<E> eVar = new e<>();
        this.header = eVar;
        successor(eVar, eVar);
        this.rootReference = new f<>(null);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public boolean setCount(E element, int oldCount, int newCount) {
        l.b(newCount, "newCount");
        l.b(oldCount, "oldCount");
        com.google.common.base.l.d(this.range.contains(element));
        e<E> eVarC = this.rootReference.c();
        if (eVarC != null) {
            int[] iArr = new int[1];
            this.rootReference.a(eVarC, eVarC.J(comparator(), element, oldCount, newCount, iArr));
            return iArr[0] == oldCount;
        }
        if (oldCount != 0) {
            return false;
        }
        if (newCount > 0) {
            add(element, newCount);
        }
        return true;
    }

    private static final class e<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final E f7751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f7754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7755e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private e<E> f7756f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e<E> f7757g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private e<E> f7758h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private e<E> f7759i;

        e(E elem, int elemCount) {
            com.google.common.base.l.d(elemCount > 0);
            this.f7751a = elem;
            this.f7752b = elemCount;
            this.f7754d = elemCount;
            this.f7753c = 1;
            this.f7755e = 1;
            this.f7756f = null;
            this.f7757g = null;
        }

        private e<E> A() {
            int iR = r();
            if (iR == -2) {
                Objects.requireNonNull(this.f7757g);
                if (this.f7757g.r() > 0) {
                    this.f7757g = this.f7757g.I();
                }
                return H();
            }
            if (iR != 2) {
                C();
                return this;
            }
            Objects.requireNonNull(this.f7756f);
            if (this.f7756f.r() < 0) {
                this.f7756f = this.f7756f.H();
            }
            return I();
        }

        private void B() {
            D();
            C();
        }

        private void C() {
            this.f7755e = Math.max(y(this.f7756f), y(this.f7757g)) + 1;
        }

        private void D() {
            this.f7753c = TreeMultiset.distinctElements(this.f7756f) + 1 + TreeMultiset.distinctElements(this.f7757g);
            this.f7754d = ((long) this.f7752b) + M(this.f7756f) + M(this.f7757g);
        }

        private e<E> F(e<E> node) {
            e<E> eVar = this.f7757g;
            if (eVar == null) {
                return this.f7756f;
            }
            this.f7757g = eVar.F(node);
            this.f7753c--;
            this.f7754d -= (long) node.f7752b;
            return A();
        }

        private e<E> G(e<E> node) {
            e<E> eVar = this.f7756f;
            if (eVar == null) {
                return this.f7757g;
            }
            this.f7756f = eVar.G(node);
            this.f7753c--;
            this.f7754d -= (long) node.f7752b;
            return A();
        }

        private e<E> H() {
            com.google.common.base.l.w(this.f7757g != null);
            e<E> eVar = this.f7757g;
            this.f7757g = eVar.f7756f;
            eVar.f7756f = this;
            eVar.f7754d = this.f7754d;
            eVar.f7753c = this.f7753c;
            B();
            eVar.C();
            return eVar;
        }

        private e<E> I() {
            com.google.common.base.l.w(this.f7756f != null);
            e<E> eVar = this.f7756f;
            this.f7756f = eVar.f7757g;
            eVar.f7757g = this;
            eVar.f7754d = this.f7754d;
            eVar.f7753c = this.f7753c;
            B();
            eVar.C();
            return eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e<E> L() {
            e<E> eVar = this.f7759i;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        private static long M(e<?> node) {
            if (node == null) {
                return 0L;
            }
            return ((e) node).f7754d;
        }

        private e<E> p(E e11, int count) {
            this.f7756f = new e<>(e11, count);
            TreeMultiset.successor(z(), this.f7756f, this);
            this.f7755e = Math.max(2, this.f7755e);
            this.f7753c++;
            this.f7754d += (long) count;
            return this;
        }

        private e<E> q(E e11, int count) {
            e<E> eVar = new e<>(e11, count);
            this.f7757g = eVar;
            TreeMultiset.successor(this, eVar, L());
            this.f7755e = Math.max(2, this.f7755e);
            this.f7753c++;
            this.f7754d += (long) count;
            return this;
        }

        private int r() {
            return y(this.f7756f) - y(this.f7757g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public e<E> s(Comparator<? super E> comparator, E e11) {
            int iCompare = comparator.compare(e11, x());
            if (iCompare < 0) {
                e<E> eVar = this.f7756f;
                return eVar == null ? this : (e) com.google.common.base.g.a(eVar.s(comparator, e11), this);
            }
            if (iCompare == 0) {
                return this;
            }
            e<E> eVar2 = this.f7757g;
            if (eVar2 == null) {
                return null;
            }
            return eVar2.s(comparator, e11);
        }

        private e<E> u() {
            int i11 = this.f7752b;
            this.f7752b = 0;
            TreeMultiset.successor(z(), L());
            e<E> eVar = this.f7756f;
            if (eVar == null) {
                return this.f7757g;
            }
            e<E> eVar2 = this.f7757g;
            if (eVar2 == null) {
                return eVar;
            }
            if (eVar.f7755e >= eVar2.f7755e) {
                e<E> eVarZ = z();
                eVarZ.f7756f = this.f7756f.F(eVarZ);
                eVarZ.f7757g = this.f7757g;
                eVarZ.f7753c = this.f7753c - 1;
                eVarZ.f7754d = this.f7754d - ((long) i11);
                return eVarZ.A();
            }
            e<E> eVarL = L();
            eVarL.f7757g = this.f7757g.G(eVarL);
            eVarL.f7756f = this.f7756f;
            eVarL.f7753c = this.f7753c - 1;
            eVarL.f7754d = this.f7754d - ((long) i11);
            return eVarL.A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public e<E> v(Comparator<? super E> comparator, E e11) {
            int iCompare = comparator.compare(e11, x());
            if (iCompare > 0) {
                e<E> eVar = this.f7757g;
                return eVar == null ? this : (e) com.google.common.base.g.a(eVar.v(comparator, e11), this);
            }
            if (iCompare == 0) {
                return this;
            }
            e<E> eVar2 = this.f7756f;
            if (eVar2 == null) {
                return null;
            }
            return eVar2.v(comparator, e11);
        }

        private static int y(e<?> node) {
            if (node == null) {
                return 0;
            }
            return ((e) node).f7755e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e<E> z() {
            e<E> eVar = this.f7758h;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        e<E> E(Comparator<? super E> comparator, E e11, int count, int[] result) {
            int iCompare = comparator.compare(e11, x());
            if (iCompare < 0) {
                e<E> eVar = this.f7756f;
                if (eVar == null) {
                    result[0] = 0;
                    return this;
                }
                this.f7756f = eVar.E(comparator, e11, count, result);
                int i11 = result[0];
                if (i11 > 0) {
                    if (count >= i11) {
                        this.f7753c--;
                        this.f7754d -= (long) i11;
                    } else {
                        this.f7754d -= (long) count;
                    }
                }
                return i11 == 0 ? this : A();
            }
            if (iCompare <= 0) {
                int i12 = this.f7752b;
                result[0] = i12;
                if (count >= i12) {
                    return u();
                }
                this.f7752b = i12 - count;
                this.f7754d -= (long) count;
                return this;
            }
            e<E> eVar2 = this.f7757g;
            if (eVar2 == null) {
                result[0] = 0;
                return this;
            }
            this.f7757g = eVar2.E(comparator, e11, count, result);
            int i13 = result[0];
            if (i13 > 0) {
                if (count >= i13) {
                    this.f7753c--;
                    this.f7754d -= (long) i13;
                } else {
                    this.f7754d -= (long) count;
                }
            }
            return A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        e<E> J(Comparator<? super E> comparator, E e11, int expectedCount, int newCount, int[] result) {
            int iCompare = comparator.compare(e11, x());
            if (iCompare < 0) {
                e<E> eVar = this.f7756f;
                if (eVar == null) {
                    result[0] = 0;
                    return (expectedCount != 0 || newCount <= 0) ? this : p(e11, newCount);
                }
                this.f7756f = eVar.J(comparator, e11, expectedCount, newCount, result);
                int i11 = result[0];
                if (i11 == expectedCount) {
                    if (newCount == 0 && i11 != 0) {
                        this.f7753c--;
                    } else if (newCount > 0 && i11 == 0) {
                        this.f7753c++;
                    }
                    this.f7754d += (long) (newCount - i11);
                }
                return A();
            }
            if (iCompare <= 0) {
                int i12 = this.f7752b;
                result[0] = i12;
                if (expectedCount == i12) {
                    if (newCount == 0) {
                        return u();
                    }
                    this.f7754d += (long) (newCount - i12);
                    this.f7752b = newCount;
                }
                return this;
            }
            e<E> eVar2 = this.f7757g;
            if (eVar2 == null) {
                result[0] = 0;
                return (expectedCount != 0 || newCount <= 0) ? this : q(e11, newCount);
            }
            this.f7757g = eVar2.J(comparator, e11, expectedCount, newCount, result);
            int i13 = result[0];
            if (i13 == expectedCount) {
                if (newCount == 0 && i13 != 0) {
                    this.f7753c--;
                } else if (newCount > 0 && i13 == 0) {
                    this.f7753c++;
                }
                this.f7754d += (long) (newCount - i13);
            }
            return A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        e<E> K(Comparator<? super E> comparator, E e11, int count, int[] result) {
            int iCompare = comparator.compare(e11, x());
            if (iCompare < 0) {
                e<E> eVar = this.f7756f;
                if (eVar == null) {
                    result[0] = 0;
                    return count > 0 ? p(e11, count) : this;
                }
                this.f7756f = eVar.K(comparator, e11, count, result);
                if (count == 0 && result[0] != 0) {
                    this.f7753c--;
                } else if (count > 0 && result[0] == 0) {
                    this.f7753c++;
                }
                this.f7754d += (long) (count - result[0]);
                return A();
            }
            if (iCompare <= 0) {
                int i11 = this.f7752b;
                result[0] = i11;
                if (count == 0) {
                    return u();
                }
                this.f7754d += (long) (count - i11);
                this.f7752b = count;
                return this;
            }
            e<E> eVar2 = this.f7757g;
            if (eVar2 == null) {
                result[0] = 0;
                return count > 0 ? q(e11, count) : this;
            }
            this.f7757g = eVar2.K(comparator, e11, count, result);
            if (count == 0 && result[0] != 0) {
                this.f7753c--;
            } else if (count > 0 && result[0] == 0) {
                this.f7753c++;
            }
            this.f7754d += (long) (count - result[0]);
            return A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        e<E> o(Comparator<? super E> comparator, E e11, int count, int[] result) {
            int iCompare = comparator.compare(e11, x());
            if (iCompare < 0) {
                e<E> eVar = this.f7756f;
                if (eVar == null) {
                    result[0] = 0;
                    return p(e11, count);
                }
                int i11 = eVar.f7755e;
                e<E> eVarO = eVar.o(comparator, e11, count, result);
                this.f7756f = eVarO;
                if (result[0] == 0) {
                    this.f7753c++;
                }
                this.f7754d += (long) count;
                return eVarO.f7755e == i11 ? this : A();
            }
            if (iCompare <= 0) {
                int i12 = this.f7752b;
                result[0] = i12;
                long j11 = count;
                com.google.common.base.l.d(((long) i12) + j11 <= 2147483647L);
                this.f7752b += count;
                this.f7754d += j11;
                return this;
            }
            e<E> eVar2 = this.f7757g;
            if (eVar2 == null) {
                result[0] = 0;
                return q(e11, count);
            }
            int i13 = eVar2.f7755e;
            e<E> eVarO2 = eVar2.o(comparator, e11, count, result);
            this.f7757g = eVarO2;
            if (result[0] == 0) {
                this.f7753c++;
            }
            this.f7754d += (long) count;
            return eVarO2.f7755e == i13 ? this : A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        int t(Comparator<? super E> comparator, E e11) {
            int iCompare = comparator.compare(e11, x());
            if (iCompare < 0) {
                e<E> eVar = this.f7756f;
                if (eVar == null) {
                    return 0;
                }
                return eVar.t(comparator, e11);
            }
            if (iCompare <= 0) {
                return this.f7752b;
            }
            e<E> eVar2 = this.f7757g;
            if (eVar2 == null) {
                return 0;
            }
            return eVar2.t(comparator, e11);
        }

        public String toString() {
            return Multisets.g(x(), w()).toString();
        }

        int w() {
            return this.f7752b;
        }

        E x() {
            return (E) k0.a(this.f7751a);
        }

        e() {
            this.f7751a = null;
            this.f7752b = 1;
        }
    }
}
