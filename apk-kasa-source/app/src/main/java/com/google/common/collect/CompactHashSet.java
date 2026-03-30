package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f7391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int[] f7392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient int f7393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f7394d;
    transient Object[] elements;

    class a implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7397c = -1;

        a() {
            this.f7395a = CompactHashSet.this.f7393c;
            this.f7396b = CompactHashSet.this.firstEntryIndex();
        }

        private void a() {
            if (CompactHashSet.this.f7393c != this.f7395a) {
                throw new ConcurrentModificationException();
            }
        }

        void b() {
            this.f7395a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7396b >= 0;
        }

        @Override // java.util.Iterator
        public E next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i11 = this.f7396b;
            this.f7397c = i11;
            E e11 = (E) CompactHashSet.this.b(i11);
            this.f7396b = CompactHashSet.this.getSuccessor(this.f7396b);
            return e11;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            l.e(this.f7397c >= 0);
            b();
            CompactHashSet compactHashSet = CompactHashSet.this;
            compactHashSet.remove(compactHashSet.b(this.f7397c));
            this.f7396b = CompactHashSet.this.adjustAfterRemove(this.f7396b, this.f7397c);
            this.f7397c = -1;
        }
    }

    CompactHashSet() {
        init(3);
    }

    private Set<E> a(int tableSize) {
        return new LinkedHashSet(tableSize, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E b(int i11) {
        return (E) f()[i11];
    }

    private int c(int i11) {
        return g()[i11];
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int expectedSize) {
        return new CompactHashSet<>(expectedSize);
    }

    private int e() {
        return (1 << (this.f7393c & 31)) - 1;
    }

    private Object[] f() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] g() {
        int[] iArr = this.f7392b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object h() {
        Object obj = this.f7391a;
        Objects.requireNonNull(obj);
        return obj;
    }

    private void i(int newSize) {
        int iMin;
        int length = g().length;
        if (newSize <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        resizeEntries(iMin);
    }

    private int j(int oldMask, int newCapacity, int targetHash, int targetEntryIndex) {
        Object objA = n.a(newCapacity);
        int i11 = newCapacity - 1;
        if (targetEntryIndex != 0) {
            n.i(objA, targetHash & i11, targetEntryIndex + 1);
        }
        Object objH = h();
        int[] iArrG = g();
        for (int i12 = 0; i12 <= oldMask; i12++) {
            int iH = n.h(objH, i12);
            while (iH != 0) {
                int i13 = iH - 1;
                int i14 = iArrG[i13];
                int iB = n.b(i14, oldMask) | i12;
                int i15 = iB & i11;
                int iH2 = n.h(objA, i15);
                n.i(objA, i15, iH);
                iArrG[i13] = n.d(iB, iH2, i11);
                iH = n.c(i14, oldMask);
            }
        }
        this.f7391a = objA;
        m(i11);
        return i11;
    }

    private void k(int i11, E value) {
        f()[i11] = value;
    }

    private void l(int i11, int value) {
        g()[i11] = value;
    }

    private void m(int mask) {
        this.f7393c = n.d(this.f7393c, 32 - Integer.numberOfLeadingZeros(mask), 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i11 = stream.readInt();
        if (i11 < 0) {
            throw new InvalidObjectException("Invalid size: " + i11);
        }
        init(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            add(stream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            stream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E object) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(object);
        }
        int[] iArrG = g();
        Object[] objArrF = f();
        int i11 = this.f7394d;
        int i12 = i11 + 1;
        int iD = c0.d(object);
        int iE = e();
        int i13 = iD & iE;
        int iH = n.h(h(), i13);
        if (iH != 0) {
            int iB = n.b(iD, iE);
            int i14 = 0;
            while (true) {
                int i15 = iH - 1;
                int i16 = iArrG[i15];
                if (n.b(i16, iE) == iB && com.google.common.base.i.a(object, objArrF[i15])) {
                    return false;
                }
                int iC = n.c(i16, iE);
                i14++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i14 >= 9) {
                        return convertToHashFloodingResistantImplementation().add(object);
                    }
                    if (i12 > iE) {
                        iE = j(iE, n.e(iE), iD, i11);
                    } else {
                        iArrG[i15] = n.d(i16, i12, iE);
                    }
                }
            }
        } else if (i12 > iE) {
            iE = j(iE, n.e(iE), iD, i11);
        } else {
            n.i(h(), i13, i12);
        }
        i(i12);
        insertEntry(i11, object, iD, iE);
        this.f7394d = i12;
        incrementModCount();
        return true;
    }

    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    int allocArrays() {
        com.google.common.base.l.x(needsAllocArrays(), "Arrays already allocated");
        int i11 = this.f7393c;
        int iJ = n.j(i11);
        this.f7391a = n.a(iJ);
        m(iJ - 1);
        this.f7392b = new int[i11];
        this.elements = new Object[i11];
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.f7393c = Ints.e(size(), 3, 1073741823);
            setDelegateOrNull.clear();
            this.f7391a = null;
            this.f7394d = 0;
            return;
        }
        Arrays.fill(f(), 0, this.f7394d, (Object) null);
        n.g(h());
        Arrays.fill(g(), 0, this.f7394d, 0);
        this.f7394d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(object);
        }
        int iD = c0.d(object);
        int iE = e();
        int iH = n.h(h(), iD & iE);
        if (iH == 0) {
            return false;
        }
        int iB = n.b(iD, iE);
        do {
            int i11 = iH - 1;
            int iC = c(i11);
            if (n.b(iC, iE) == iB && com.google.common.base.i.a(object, b(i11))) {
                return true;
            }
            iH = n.c(iC, iE);
        } while (iH != 0);
        return false;
    }

    Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setA = a(e() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            setA.add(b(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f7391a = setA;
        this.f7392b = null;
        this.elements = null;
        incrementModCount();
        return setA;
    }

    Set<E> delegateOrNull() {
        Object obj = this.f7391a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    int getSuccessor(int entryIndex) {
        int i11 = entryIndex + 1;
        if (i11 < this.f7394d) {
            return i11;
        }
        return -1;
    }

    void incrementModCount() {
        this.f7393c += 32;
    }

    void init(int expectedSize) {
        com.google.common.base.l.e(expectedSize >= 0, "Expected size must be >= 0");
        this.f7393c = Ints.e(expectedSize, 1, 1073741823);
    }

    void insertEntry(int entryIndex, E object, int hash, int mask) {
        l(entryIndex, n.d(hash, 0, mask));
        k(entryIndex, object);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new a();
    }

    void moveLastEntry(int dstIndex, int mask) {
        Object objH = h();
        int[] iArrG = g();
        Object[] objArrF = f();
        int size = size() - 1;
        if (dstIndex >= size) {
            objArrF[dstIndex] = null;
            iArrG[dstIndex] = 0;
            return;
        }
        Object obj = objArrF[size];
        objArrF[dstIndex] = obj;
        objArrF[size] = null;
        iArrG[dstIndex] = iArrG[size];
        iArrG[size] = 0;
        int iD = c0.d(obj) & mask;
        int iH = n.h(objH, iD);
        int i11 = size + 1;
        if (iH == i11) {
            n.i(objH, iD, dstIndex + 1);
            return;
        }
        while (true) {
            int i12 = iH - 1;
            int i13 = iArrG[i12];
            int iC = n.c(i13, mask);
            if (iC == i11) {
                iArrG[i12] = n.d(i13, dstIndex + 1, mask);
                return;
            }
            iH = iC;
        }
    }

    boolean needsAllocArrays() {
        return this.f7391a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object object) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(object);
        }
        int iE = e();
        int iF = n.f(object, null, iE, h(), g(), f(), null);
        if (iF == -1) {
            return false;
        }
        moveLastEntry(iF, iE);
        this.f7394d--;
        incrementModCount();
        return true;
    }

    void resizeEntries(int newCapacity) {
        this.f7392b = Arrays.copyOf(g(), newCapacity);
        this.elements = Arrays.copyOf(f(), newCapacity);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.f7394d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(f(), this.f7394d);
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            Set<E> setA = a(size());
            setA.addAll(setDelegateOrNull);
            this.f7391a = setA;
            return;
        }
        int i11 = this.f7394d;
        if (i11 < g().length) {
            resizeEntries(i11);
        }
        int iJ = n.j(i11);
        int iE = e();
        if (iJ < iE) {
            j(iE, iJ, 0, 0);
        }
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    CompactHashSet(int expectedSize) {
        init(expectedSize);
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... elements) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(elements.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, elements);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        return (T[]) l0.h(f(), 0, this.f7394d, tArr);
    }
}
