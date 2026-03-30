package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.j0;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class EnumMultiset<E extends Enum<E>> extends d<E> implements Serializable {
    private static final long serialVersionUID = 0;
    private transient int[] counts;
    private transient int distinctElements;
    private transient E[] enumConstants;
    private transient long size;
    private transient Class<E> type;

    class a extends EnumMultiset<E>.c<E> {
        a() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.EnumMultiset.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(int i11) {
            return (E) EnumMultiset.this.enumConstants[i11];
        }
    }

    class b extends EnumMultiset<E>.c<j0.a<E>> {

        class a extends Multisets.b<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7427a;

            a(final int val$index) {
                this.f7427a = val$index;
            }

            @Override // com.google.common.collect.j0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public E getElement() {
                return (E) EnumMultiset.this.enumConstants[this.f7427a];
            }

            @Override // com.google.common.collect.j0.a
            public int getCount() {
                return EnumMultiset.this.counts[this.f7427a];
            }
        }

        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.EnumMultiset.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j0.a<E> a(final int index) {
            return new a(index);
        }
    }

    abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7429a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7430b = -1;

        c() {
        }

        abstract T a(int index);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f7429a < EnumMultiset.this.enumConstants.length) {
                int[] iArr = EnumMultiset.this.counts;
                int i11 = this.f7429a;
                if (iArr[i11] > 0) {
                    return true;
                }
                this.f7429a = i11 + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.f7429a);
            int i11 = this.f7429a;
            this.f7430b = i11;
            this.f7429a = i11 + 1;
            return tA;
        }

        @Override // java.util.Iterator
        public void remove() {
            l.e(this.f7430b >= 0);
            if (EnumMultiset.this.counts[this.f7430b] > 0) {
                EnumMultiset.access$210(EnumMultiset.this);
                EnumMultiset.access$322(EnumMultiset.this, r0.counts[this.f7430b]);
                EnumMultiset.this.counts[this.f7430b] = 0;
            }
            this.f7430b = -1;
        }
    }

    private EnumMultiset(Class<E> type) {
        this.type = type;
        com.google.common.base.l.d(type.isEnum());
        E[] enumConstants = type.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
    }

    static /* synthetic */ int access$210(EnumMultiset enumMultiset) {
        int i11 = enumMultiset.distinctElements;
        enumMultiset.distinctElements = i11 - 1;
        return i11;
    }

    static /* synthetic */ long access$322(EnumMultiset enumMultiset, long j11) {
        long j12 = enumMultiset.size - j11;
        enumMultiset.size = j12;
        return j12;
    }

    private void checkIsE(Object element) {
        com.google.common.base.l.r(element);
        if (isActuallyE(element)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.type + " but got " + element);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> type) {
        return new EnumMultiset<>(type);
    }

    private boolean isActuallyE(Object o11) {
        if (!(o11 instanceof Enum)) {
            return false;
        }
        Enum r52 = (Enum) o11;
        int iOrdinal = r52.ordinal();
        E[] eArr = this.enumConstants;
        return iOrdinal < eArr.length && eArr[iOrdinal] == r52;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Class<E> cls = (Class) stream.readObject();
        this.type = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
        u0.f(this, stream);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.type);
        u0.k(this, stream);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.counts, 0);
        this.size = 0L;
        this.distinctElements = 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean contains(Object element) {
        return super.contains(element);
    }

    @Override // com.google.common.collect.j0
    public int count(Object element) {
        if (element == null || !isActuallyE(element)) {
            return 0;
        }
        return this.counts[((Enum) element).ordinal()];
    }

    @Override // com.google.common.collect.d
    int distinctElements() {
        return this.distinctElements;
    }

    @Override // com.google.common.collect.d
    Iterator<E> elementIterator() {
        return new a();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set elementSet() {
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

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int remove(Object element, int occurrences) {
        if (element == null || !isActuallyE(element)) {
            return 0;
        }
        Enum r12 = (Enum) element;
        l.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        int iOrdinal = r12.ordinal();
        int[] iArr = this.counts;
        int i11 = iArr[iOrdinal];
        if (i11 == 0) {
            return 0;
        }
        if (i11 <= occurrences) {
            iArr[iOrdinal] = 0;
            this.distinctElements--;
            this.size -= (long) i11;
        } else {
            iArr[iOrdinal] = i11 - occurrences;
            this.size -= (long) occurrences;
        }
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public int size() {
        return Ints.k(this.size);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> elements) {
        Iterator<E> it = elements.iterator();
        com.google.common.base.l.e(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset<E> enumMultiset = new EnumMultiset<>(it.next().getDeclaringClass());
        e0.a(enumMultiset, elements);
        return enumMultiset;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int add(E element, int occurrences) {
        checkIsE(element);
        l.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        int iOrdinal = element.ordinal();
        int i11 = this.counts[iOrdinal];
        long j11 = occurrences;
        long j12 = ((long) i11) + j11;
        com.google.common.base.l.h(j12 <= 2147483647L, "too many occurrences: %s", j12);
        this.counts[iOrdinal] = (int) j12;
        if (i11 == 0) {
            this.distinctElements++;
        }
        this.size += j11;
        return i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean setCount(Object element, int oldCount, int newCount) {
        return super.setCount(element, oldCount, newCount);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public int setCount(E element, int count) {
        checkIsE(element);
        l.b(count, "count");
        int iOrdinal = element.ordinal();
        int[] iArr = this.counts;
        int i11 = iArr[iOrdinal];
        iArr[iOrdinal] = count;
        this.size += (long) (count - i11);
        if (i11 == 0 && count > 0) {
            this.distinctElements++;
        } else if (i11 > 0 && count == 0) {
            this.distinctElements--;
        }
        return i11;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> elements, Class<E> type) {
        EnumMultiset<E> enumMultisetCreate = create(type);
        e0.a(enumMultisetCreate, elements);
        return enumMultisetCreate;
    }
}
