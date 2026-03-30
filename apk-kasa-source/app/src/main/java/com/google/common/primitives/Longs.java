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
public final class Longs {

    private static class LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final long[] array;
        final int end;
        final int start;

        LongArrayAsList(long[] array) {
            this(array, 0, array.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object target) {
            return (target instanceof Long) && Longs.f(this.array, ((Long) target).longValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof LongArrayAsList)) {
                return super.equals(object);
            }
            LongArrayAsList longArrayAsList = (LongArrayAsList) object;
            int size = size();
            if (longArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != longArrayAsList.array[longArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iE = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iE = (iE * 31) + Longs.e(this.array[i11]);
            }
            return iE;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object target) {
            int iF;
            if (!(target instanceof Long) || (iF = Longs.f(this.array, ((Long) target).longValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iF - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object target) {
            int iG;
            if (!(target instanceof Long) || (iG = Longs.g(this.array, ((Long) target).longValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iG - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int fromIndex, int toIndex) {
            l.v(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.emptyList();
            }
            long[] jArr = this.array;
            int i11 = this.start;
            return new LongArrayAsList(jArr, fromIndex + i11, i11 + toIndex);
        }

        long[] toLongArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 10);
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

        LongArrayAsList(long[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int index) {
            l.p(index, size());
            return Long.valueOf(this.array[this.start + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Long set(int index, Long element) {
            l.p(index, size());
            long[] jArr = this.array;
            int i11 = this.start;
            long j11 = jArr[i11 + index];
            jArr[i11 + index] = ((Long) l.r(element)).longValue();
            return Long.valueOf(j11);
        }
    }

    public static int c(long a11, long b11) {
        if (a11 < b11) {
            return -1;
        }
        return a11 > b11 ? 1 : 0;
    }

    public static long d(byte b12, byte b22, byte b32, byte b42, byte b52, byte b62, byte b72, byte b82) {
        return ((((long) b22) & 255) << 48) | ((((long) b12) & 255) << 56) | ((((long) b32) & 255) << 40) | ((((long) b42) & 255) << 32) | ((((long) b52) & 255) << 24) | ((((long) b62) & 255) << 16) | ((((long) b72) & 255) << 8) | (((long) b82) & 255);
    }

    public static int e(long value) {
        return (int) (value ^ (value >>> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(long[] array, long target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(long[] array, long target, int start, int end) {
        for (int i11 = end - 1; i11 >= start; i11--) {
            if (array[i11] == target) {
                return i11;
            }
        }
        return -1;
    }

    public static long h(long... array) {
        l.d(array.length > 0);
        long j11 = array[0];
        for (int i11 = 1; i11 < array.length; i11++) {
            long j12 = array[i11];
            if (j12 > j11) {
                j11 = j12;
            }
        }
        return j11;
    }

    public static long[] i(Collection<? extends Number> collection) {
        if (collection instanceof LongArrayAsList) {
            return ((LongArrayAsList) collection).toLongArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        long[] jArr = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            jArr[i11] = ((Number) l.r(array[i11])).longValue();
        }
        return jArr;
    }
}
