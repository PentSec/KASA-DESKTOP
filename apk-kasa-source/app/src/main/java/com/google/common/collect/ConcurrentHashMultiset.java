package com.google.common.collect;

import com.google.common.collect.j0;
import com.google.common.collect.u0;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ConcurrentHashMultiset<E> extends com.google.common.collect.d<E> implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient ConcurrentMap<E, AtomicInteger> countMap;

    class b extends AbstractIterator<j0.a<E>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Iterator<Map.Entry<E, AtomicInteger>> f7406c;

        b() {
            this.f7406c = ConcurrentHashMultiset.this.countMap.entrySet().iterator();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public j0.a<E> a() {
            while (this.f7406c.hasNext()) {
                Map.Entry<E, AtomicInteger> next = this.f7406c.next();
                int i11 = next.getValue().get();
                if (i11 != 0) {
                    return Multisets.g(next.getKey(), i11);
                }
            }
            return b();
        }
    }

    class c extends t<j0.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j0.a<E> f7408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator f7409b;

        c(final Iterator val$readOnlyIterator) {
            this.f7409b = val$readOnlyIterator;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Iterator<j0.a<E>> delegate() {
            return this.f7409b;
        }

        @Override // com.google.common.collect.t, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j0.a<E> next() {
            j0.a<E> aVar = (j0.a) super.next();
            this.f7408a = aVar;
            return aVar;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.l.x(this.f7408a != null, "no calls to next() since the last call to remove()");
            ConcurrentHashMultiset.this.setCount(this.f7408a.getElement(), 0);
            this.f7408a = null;
        }
    }

    private class d extends com.google.common.collect.d<E>.b {
        private d() {
            super();
        }

        private List<j0.a<E>> c() {
            ArrayList arrayListM = Lists.m(size());
            Iterators.a(arrayListM, iterator());
            return arrayListM;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.b, com.google.common.collect.Multisets.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConcurrentHashMultiset<E> a() {
            return ConcurrentHashMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return c().toArray();
        }

        /* synthetic */ d(ConcurrentHashMultiset concurrentHashMultiset, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) c().toArray(tArr);
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final u0.b<ConcurrentHashMultiset> f7412a = u0.a(ConcurrentHashMultiset.class, "countMap");
    }

    ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> countMap) {
        com.google.common.base.l.k(countMap.isEmpty(), "the backing map (%s) must be empty", countMap);
        this.countMap = countMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        e.f7412a.b(this, (ConcurrentMap) stream.readObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> snapshot() {
        ArrayList arrayListM = Lists.m(size());
        for (j0.a aVar : entrySet()) {
            Object element = aVar.getElement();
            for (int count = aVar.getCount(); count > 0; count--) {
                arrayListM.add(element);
            }
        }
        return arrayListM;
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.countMap);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int add(E element, int occurrences) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i11;
        AtomicInteger atomicInteger;
        com.google.common.base.l.r(element);
        if (occurrences == 0) {
            return count(element);
        }
        l.d(occurrences, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) Maps.v(this.countMap, element);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(element, new AtomicInteger(occurrences))) == null) {
                return 0;
            }
            do {
                i11 = atomicIntegerPutIfAbsent.get();
                if (i11 == 0) {
                    atomicInteger = new AtomicInteger(occurrences);
                    if (this.countMap.putIfAbsent(element, atomicInteger) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException("Overflow adding " + occurrences + " occurrences to a count of " + i11);
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i11, com.google.common.math.c.a(i11, occurrences)));
            return i11;
        } while (!this.countMap.replace(element, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.countMap.clear();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean contains(Object element) {
        return super.contains(element);
    }

    @Override // com.google.common.collect.j0
    public int count(Object element) {
        AtomicInteger atomicInteger = (AtomicInteger) Maps.v(this.countMap, element);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.common.collect.d
    Set<E> createElementSet() {
        return new a(this, this.countMap.keySet());
    }

    @Override // com.google.common.collect.d
    @Deprecated
    public Set<j0.a<E>> createEntrySet() {
        return new d(this, null);
    }

    @Override // com.google.common.collect.d
    int distinctElements() {
        return this.countMap.size();
    }

    @Override // com.google.common.collect.d
    Iterator<E> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d
    Iterator<j0.a<E>> entryIterator() {
        return new c(new b());
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int remove(Object element, int occurrences) {
        int i11;
        int iMax;
        if (occurrences == 0) {
            return count(element);
        }
        l.d(occurrences, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.v(this.countMap, element);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i11 = atomicInteger.get();
            if (i11 == 0) {
                return 0;
            }
            iMax = Math.max(0, i11 - occurrences);
        } while (!atomicInteger.compareAndSet(i11, iMax));
        if (iMax == 0) {
            this.countMap.remove(element, atomicInteger);
        }
        return i11;
    }

    public boolean removeExactly(Object element, int occurrences) {
        int i11;
        int i12;
        if (occurrences == 0) {
            return true;
        }
        l.d(occurrences, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.v(this.countMap, element);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i11 = atomicInteger.get();
            if (i11 < occurrences) {
                return false;
            }
            i12 = i11 - occurrences;
        } while (!atomicInteger.compareAndSet(i11, i12));
        if (i12 == 0) {
            this.countMap.remove(element, atomicInteger);
        }
        return true;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int setCount(E element, int count) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i11;
        AtomicInteger atomicInteger;
        com.google.common.base.l.r(element);
        l.b(count, "count");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) Maps.v(this.countMap, element);
            if (atomicIntegerPutIfAbsent == null && (count == 0 || (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(element, new AtomicInteger(count))) == null)) {
                return 0;
            }
            do {
                i11 = atomicIntegerPutIfAbsent.get();
                if (i11 == 0) {
                    if (count != 0) {
                        atomicInteger = new AtomicInteger(count);
                        if (this.countMap.putIfAbsent(element, atomicInteger) == null) {
                            break;
                        }
                    } else {
                        return 0;
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i11, count));
            if (count == 0) {
                this.countMap.remove(element, atomicIntegerPutIfAbsent);
            }
            return i11;
        } while (!this.countMap.replace(element, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public int size() {
        Iterator<AtomicInteger> it = this.countMap.values().iterator();
        long j11 = 0;
        while (it.hasNext()) {
            j11 += (long) it.next().get();
        }
        return Ints.k(j11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return snapshot().toArray();
    }

    class a extends z<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f7405a;

        a(final ConcurrentHashMultiset this$0, final Set val$delegate) {
            this.f7405a = val$delegate;
        }

        @Override // com.google.common.collect.r, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return object != null && m.c(this.f7405a, object);
        }

        @Override // com.google.common.collect.r, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return standardContainsAll(collection);
        }

        @Override // com.google.common.collect.r, java.util.Collection, java.util.Set
        public boolean remove(Object object) {
            return object != null && m.d(this.f7405a, object);
        }

        @Override // com.google.common.collect.r, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c11) {
            return standardRemoveAll(c11);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.z, com.google.common.collect.r, com.google.common.collect.x
        public Set<E> delegate() {
            return this.f7405a;
        }
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> elements) {
        ConcurrentHashMultiset<E> concurrentHashMultisetCreate = create();
        e0.a(concurrentHashMultisetCreate, elements);
        return concurrentHashMultisetCreate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) snapshot().toArray(tArr);
    }

    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> countMap) {
        return new ConcurrentHashMultiset<>(countMap);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public boolean setCount(E element, int expectedOldCount, int newCount) {
        com.google.common.base.l.r(element);
        l.b(expectedOldCount, "oldCount");
        l.b(newCount, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.v(this.countMap, element);
        if (atomicInteger == null) {
            if (expectedOldCount != 0) {
                return false;
            }
            return newCount == 0 || this.countMap.putIfAbsent(element, new AtomicInteger(newCount)) == null;
        }
        int i11 = atomicInteger.get();
        if (i11 == expectedOldCount) {
            if (i11 == 0) {
                if (newCount == 0) {
                    this.countMap.remove(element, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(newCount);
                return this.countMap.putIfAbsent(element, atomicInteger2) == null || this.countMap.replace(element, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i11, newCount)) {
                if (newCount == 0) {
                    this.countMap.remove(element, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }
}
