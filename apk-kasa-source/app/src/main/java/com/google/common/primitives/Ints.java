package com.google.common.primitives;

import com.google.common.base.l;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class Ints extends e {

    private static class IntArrayAsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final int[] array;
        final int end;
        final int start;

        IntArrayAsList(int[] array) {
            this(array, 0, array.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object target) {
            return (target instanceof Integer) && Ints.h(this.array, ((Integer) target).intValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof IntArrayAsList)) {
                return super.equals(object);
            }
            IntArrayAsList intArrayAsList = (IntArrayAsList) object;
            int size = size();
            if (intArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != intArrayAsList.array[intArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iF = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iF = (iF * 31) + Ints.f(this.array[i11]);
            }
            return iF;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object target) {
            int iH;
            if (!(target instanceof Integer) || (iH = Ints.h(this.array, ((Integer) target).intValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iH - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object target) {
            int i11;
            if (!(target instanceof Integer) || (i11 = Ints.i(this.array, ((Integer) target).intValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return i11 - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int fromIndex, int toIndex) {
            l.v(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.emptyList();
            }
            int[] iArr = this.array;
            int i11 = this.start;
            return new IntArrayAsList(iArr, fromIndex + i11, i11 + toIndex);
        }

        int[] toIntArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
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

        IntArrayAsList(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int index) {
            l.p(index, size());
            return Integer.valueOf(this.array[this.start + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer set(int index, Integer element) {
            l.p(index, size());
            int[] iArr = this.array;
            int i11 = this.start;
            int i12 = iArr[i11 + index];
            iArr[i11 + index] = ((Integer) l.r(element)).intValue();
            return Integer.valueOf(i12);
        }
    }

    public static int c(long value) {
        int i11 = (int) value;
        l.h(((long) i11) == value, "Out of range: %s", value);
        return i11;
    }

    public static int d(int a11, int b11) {
        if (a11 < b11) {
            return -1;
        }
        return a11 > b11 ? 1 : 0;
    }

    public static int e(int value, int min, int max) {
        l.g(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return Math.min(Math.max(value, min), max);
    }

    public static int g(int[] array, int target) {
        return h(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(int[] array, int target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int[] array, int target, int start, int end) {
        for (int i11 = end - 1; i11 >= start; i11--) {
            if (array[i11] == target) {
                return i11;
            }
        }
        return -1;
    }

    public static int j(int... array) {
        l.d(array.length > 0);
        int i11 = array[0];
        for (int i12 = 1; i12 < array.length; i12++) {
            int i13 = array[i12];
            if (i13 < i11) {
                i11 = i13;
            }
        }
        return i11;
    }

    public static int k(long value) {
        if (value > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (value < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }

    public static int[] l(Collection<? extends Number> collection) {
        if (collection instanceof IntArrayAsList) {
            return ((IntArrayAsList) collection).toIntArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = ((Number) l.r(array[i11])).intValue();
        }
        return iArr;
    }

    public static int f(int value) {
        return value;
    }
}
