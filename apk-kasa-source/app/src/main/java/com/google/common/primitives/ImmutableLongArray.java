package com.google.common.primitives;

import com.google.common.base.l;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class ImmutableLongArray implements Serializable {
    private static final ImmutableLongArray EMPTY = new ImmutableLongArray(new long[0]);
    private final long[] array;
    private final int end;
    private final transient int start;

    static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private final ImmutableLongArray parent;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object target) {
            return indexOf(target) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object object) {
            if (object instanceof AsList) {
                return this.parent.equals(((AsList) object).parent);
            }
            if (!(object instanceof List)) {
                return false;
            }
            List list = (List) object;
            if (size() != list.size()) {
                return false;
            }
            int i11 = this.parent.start;
            for (Object obj : list) {
                if (obj instanceof Long) {
                    int i12 = i11 + 1;
                    if (this.parent.array[i11] == ((Long) obj).longValue()) {
                        i11 = i12;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.parent.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object target) {
            if (target instanceof Long) {
                return this.parent.indexOf(((Long) target).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object target) {
            if (target instanceof Long) {
                return this.parent.lastIndexOf(((Long) target).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int fromIndex, int toIndex) {
            return this.parent.subArray(fromIndex, toIndex).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableLongArray parent) {
            this.parent = parent;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int index) {
            return Long.valueOf(this.parent.get(index));
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long[] f7899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7900b = 0;

        b(int initialCapacity) {
            this.f7899a = new long[initialCapacity];
        }

        private void e(int numberToAdd) {
            int i11 = this.f7900b + numberToAdd;
            long[] jArr = this.f7899a;
            if (i11 > jArr.length) {
                this.f7899a = Arrays.copyOf(jArr, f(jArr.length, i11));
            }
        }

        private static int f(int oldCapacity, int minCapacity) {
            if (minCapacity < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = oldCapacity + (oldCapacity >> 1) + 1;
            if (iHighestOneBit < minCapacity) {
                iHighestOneBit = Integer.highestOneBit(minCapacity - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public b a(long value) {
            e(1);
            long[] jArr = this.f7899a;
            int i11 = this.f7900b;
            jArr[i11] = value;
            this.f7900b = i11 + 1;
            return this;
        }

        public b b(Iterable<Long> values) {
            if (values instanceof Collection) {
                return c((Collection) values);
            }
            Iterator<Long> it = values.iterator();
            while (it.hasNext()) {
                a(it.next().longValue());
            }
            return this;
        }

        public b c(Collection<Long> values) {
            e(values.size());
            for (Long l11 : values) {
                long[] jArr = this.f7899a;
                int i11 = this.f7900b;
                this.f7900b = i11 + 1;
                jArr[i11] = l11.longValue();
            }
            return this;
        }

        public ImmutableLongArray d() {
            if (this.f7900b == 0) {
                return ImmutableLongArray.EMPTY;
            }
            return new ImmutableLongArray(this.f7899a, 0, this.f7900b);
        }
    }

    public static b builder(int initialCapacity) {
        l.f(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new b(initialCapacity);
    }

    public static ImmutableLongArray copyOf(long[] values) {
        return values.length == 0 ? EMPTY : new ImmutableLongArray(Arrays.copyOf(values, values.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static ImmutableLongArray of() {
        return EMPTY;
    }

    public List<Long> asList() {
        return new AsList();
    }

    public boolean contains(long target) {
        return indexOf(target) >= 0;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) object;
        if (length() != immutableLongArray.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length(); i11++) {
            if (get(i11) != immutableLongArray.get(i11)) {
                return false;
            }
        }
        return true;
    }

    public long get(int index) {
        l.p(index, length());
        return this.array[this.start + index];
    }

    public int hashCode() {
        int iE = 1;
        for (int i11 = this.start; i11 < this.end; i11++) {
            iE = (iE * 31) + Longs.e(this.array[i11]);
        }
        return iE;
    }

    public int indexOf(long target) {
        for (int i11 = this.start; i11 < this.end; i11++) {
            if (this.array[i11] == target) {
                return i11 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(long target) {
        int i11;
        int i12 = this.end;
        do {
            i12--;
            i11 = this.start;
            if (i12 < i11) {
                return -1;
            }
        } while (this.array[i12] != target);
        return i12 - i11;
    }

    public int length() {
        return this.end - this.start;
    }

    Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public ImmutableLongArray subArray(int startIndex, int endIndex) {
        l.v(startIndex, endIndex, length());
        if (startIndex == endIndex) {
            return EMPTY;
        }
        long[] jArr = this.array;
        int i11 = this.start;
        return new ImmutableLongArray(jArr, startIndex + i11, i11 + endIndex);
    }

    public long[] toArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
        sb2.append('[');
        sb2.append(this.array[this.start]);
        int i11 = this.start;
        while (true) {
            i11++;
            if (i11 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.array[i11]);
        }
    }

    public ImmutableLongArray trimmed() {
        return isPartialView() ? new ImmutableLongArray(toArray()) : this;
    }

    Object writeReplace() {
        return trimmed();
    }

    private ImmutableLongArray(long[] array) {
        this(array, 0, array.length);
    }

    public static ImmutableLongArray of(long e02) {
        return new ImmutableLongArray(new long[]{e02});
    }

    private ImmutableLongArray(long[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    public static b builder() {
        return new b(10);
    }

    public static ImmutableLongArray of(long e02, long e12) {
        return new ImmutableLongArray(new long[]{e02, e12});
    }

    public static ImmutableLongArray copyOf(Collection<Long> values) {
        return values.isEmpty() ? EMPTY : new ImmutableLongArray(Longs.i(values));
    }

    public static ImmutableLongArray of(long e02, long e12, long e22) {
        return new ImmutableLongArray(new long[]{e02, e12, e22});
    }

    public static ImmutableLongArray copyOf(Iterable<Long> values) {
        if (values instanceof Collection) {
            return copyOf((Collection<Long>) values);
        }
        return builder().b(values).d();
    }

    public static ImmutableLongArray of(long e02, long e12, long e22, long e32) {
        return new ImmutableLongArray(new long[]{e02, e12, e22, e32});
    }

    public static ImmutableLongArray of(long e02, long e12, long e22, long e32, long e42) {
        return new ImmutableLongArray(new long[]{e02, e12, e22, e32, e42});
    }

    public static ImmutableLongArray of(long e02, long e12, long e22, long e32, long e42, long e52) {
        return new ImmutableLongArray(new long[]{e02, e12, e22, e32, e42, e52});
    }

    public static ImmutableLongArray of(long first, long... rest) {
        l.e(rest.length <= 2147483646, "the total number of elements must fit in an int");
        long[] jArr = new long[rest.length + 1];
        jArr[0] = first;
        System.arraycopy(rest, 0, jArr, 1, rest.length);
        return new ImmutableLongArray(jArr);
    }
}
