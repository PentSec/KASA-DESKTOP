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
public final class ImmutableIntArray implements Serializable {
    private static final ImmutableIntArray EMPTY = new ImmutableIntArray(new int[0]);
    private final int[] array;
    private final int end;
    private final transient int start;

    static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        private final ImmutableIntArray parent;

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
                if (obj instanceof Integer) {
                    int i12 = i11 + 1;
                    if (this.parent.array[i11] == ((Integer) obj).intValue()) {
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
            if (target instanceof Integer) {
                return this.parent.indexOf(((Integer) target).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object target) {
            if (target instanceof Integer) {
                return this.parent.lastIndexOf(((Integer) target).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int fromIndex, int toIndex) {
            return this.parent.subArray(fromIndex, toIndex).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableIntArray parent) {
            this.parent = parent;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int index) {
            return Integer.valueOf(this.parent.get(index));
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f7897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7898b = 0;

        b(int initialCapacity) {
            this.f7897a = new int[initialCapacity];
        }

        private void e(int numberToAdd) {
            int i11 = this.f7898b + numberToAdd;
            int[] iArr = this.f7897a;
            if (i11 > iArr.length) {
                this.f7897a = Arrays.copyOf(iArr, f(iArr.length, i11));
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

        public b a(int value) {
            e(1);
            int[] iArr = this.f7897a;
            int i11 = this.f7898b;
            iArr[i11] = value;
            this.f7898b = i11 + 1;
            return this;
        }

        public b b(Iterable<Integer> values) {
            if (values instanceof Collection) {
                return c((Collection) values);
            }
            Iterator<Integer> it = values.iterator();
            while (it.hasNext()) {
                a(it.next().intValue());
            }
            return this;
        }

        public b c(Collection<Integer> values) {
            e(values.size());
            for (Integer num : values) {
                int[] iArr = this.f7897a;
                int i11 = this.f7898b;
                this.f7898b = i11 + 1;
                iArr[i11] = num.intValue();
            }
            return this;
        }

        public ImmutableIntArray d() {
            if (this.f7898b == 0) {
                return ImmutableIntArray.EMPTY;
            }
            return new ImmutableIntArray(this.f7897a, 0, this.f7898b);
        }
    }

    public static b builder(int initialCapacity) {
        l.f(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new b(initialCapacity);
    }

    public static ImmutableIntArray copyOf(int[] values) {
        return values.length == 0 ? EMPTY : new ImmutableIntArray(Arrays.copyOf(values, values.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static ImmutableIntArray of() {
        return EMPTY;
    }

    public List<Integer> asList() {
        return new AsList();
    }

    public boolean contains(int target) {
        return indexOf(target) >= 0;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) object;
        if (length() != immutableIntArray.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length(); i11++) {
            if (get(i11) != immutableIntArray.get(i11)) {
                return false;
            }
        }
        return true;
    }

    public int get(int index) {
        l.p(index, length());
        return this.array[this.start + index];
    }

    public int hashCode() {
        int iF = 1;
        for (int i11 = this.start; i11 < this.end; i11++) {
            iF = (iF * 31) + Ints.f(this.array[i11]);
        }
        return iF;
    }

    public int indexOf(int target) {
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

    public int lastIndexOf(int target) {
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

    public ImmutableIntArray subArray(int startIndex, int endIndex) {
        l.v(startIndex, endIndex, length());
        if (startIndex == endIndex) {
            return EMPTY;
        }
        int[] iArr = this.array;
        int i11 = this.start;
        return new ImmutableIntArray(iArr, startIndex + i11, i11 + endIndex);
    }

    public int[] toArray() {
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

    public ImmutableIntArray trimmed() {
        return isPartialView() ? new ImmutableIntArray(toArray()) : this;
    }

    Object writeReplace() {
        return trimmed();
    }

    private ImmutableIntArray(int[] array) {
        this(array, 0, array.length);
    }

    public static ImmutableIntArray copyOf(Collection<Integer> values) {
        return values.isEmpty() ? EMPTY : new ImmutableIntArray(Ints.l(values));
    }

    public static ImmutableIntArray of(int e02) {
        return new ImmutableIntArray(new int[]{e02});
    }

    private ImmutableIntArray(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    public static b builder() {
        return new b(10);
    }

    public static ImmutableIntArray copyOf(Iterable<Integer> values) {
        if (values instanceof Collection) {
            return copyOf((Collection<Integer>) values);
        }
        return builder().b(values).d();
    }

    public static ImmutableIntArray of(int e02, int e12) {
        return new ImmutableIntArray(new int[]{e02, e12});
    }

    public static ImmutableIntArray of(int e02, int e12, int e22) {
        return new ImmutableIntArray(new int[]{e02, e12, e22});
    }

    public static ImmutableIntArray of(int e02, int e12, int e22, int e32) {
        return new ImmutableIntArray(new int[]{e02, e12, e22, e32});
    }

    public static ImmutableIntArray of(int e02, int e12, int e22, int e32, int e42) {
        return new ImmutableIntArray(new int[]{e02, e12, e22, e32, e42});
    }

    public static ImmutableIntArray of(int e02, int e12, int e22, int e32, int e42, int e52) {
        return new ImmutableIntArray(new int[]{e02, e12, e22, e32, e42, e52});
    }

    public static ImmutableIntArray of(int first, int... rest) {
        l.e(rest.length <= 2147483646, "the total number of elements must fit in an int");
        int[] iArr = new int[rest.length + 1];
        iArr[0] = first;
        System.arraycopy(rest, 0, iArr, 1, rest.length);
        return new ImmutableIntArray(iArr);
    }
}
