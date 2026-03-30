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
public final class ImmutableDoubleArray implements Serializable {
    private static final ImmutableDoubleArray EMPTY = new ImmutableDoubleArray(new double[0]);
    private final double[] array;
    private final int end;
    private final transient int start;

    static class AsList extends AbstractList<Double> implements RandomAccess, Serializable {
        private final ImmutableDoubleArray parent;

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
                if (obj instanceof Double) {
                    int i12 = i11 + 1;
                    if (ImmutableDoubleArray.areEqual(this.parent.array[i11], ((Double) obj).doubleValue())) {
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
            if (target instanceof Double) {
                return this.parent.indexOf(((Double) target).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object target) {
            if (target instanceof Double) {
                return this.parent.lastIndexOf(((Double) target).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int fromIndex, int toIndex) {
            return this.parent.subArray(fromIndex, toIndex).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableDoubleArray parent) {
            this.parent = parent;
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int index) {
            return Double.valueOf(this.parent.get(index));
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double[] f7895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7896b = 0;

        b(int initialCapacity) {
            this.f7895a = new double[initialCapacity];
        }

        private void e(int numberToAdd) {
            int i11 = this.f7896b + numberToAdd;
            double[] dArr = this.f7895a;
            if (i11 > dArr.length) {
                this.f7895a = Arrays.copyOf(dArr, f(dArr.length, i11));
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

        public b a(double value) {
            e(1);
            double[] dArr = this.f7895a;
            int i11 = this.f7896b;
            dArr[i11] = value;
            this.f7896b = i11 + 1;
            return this;
        }

        public b b(Iterable<Double> values) {
            if (values instanceof Collection) {
                return c((Collection) values);
            }
            Iterator<Double> it = values.iterator();
            while (it.hasNext()) {
                a(it.next().doubleValue());
            }
            return this;
        }

        public b c(Collection<Double> values) {
            e(values.size());
            for (Double d11 : values) {
                double[] dArr = this.f7895a;
                int i11 = this.f7896b;
                this.f7896b = i11 + 1;
                dArr[i11] = d11.doubleValue();
            }
            return this;
        }

        public ImmutableDoubleArray d() {
            if (this.f7896b == 0) {
                return ImmutableDoubleArray.EMPTY;
            }
            return new ImmutableDoubleArray(this.f7895a, 0, this.f7896b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean areEqual(double a11, double b11) {
        return Double.doubleToLongBits(a11) == Double.doubleToLongBits(b11);
    }

    public static b builder(int initialCapacity) {
        l.f(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new b(initialCapacity);
    }

    public static ImmutableDoubleArray copyOf(double[] values) {
        return values.length == 0 ? EMPTY : new ImmutableDoubleArray(Arrays.copyOf(values, values.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static ImmutableDoubleArray of() {
        return EMPTY;
    }

    public List<Double> asList() {
        return new AsList();
    }

    public boolean contains(double target) {
        return indexOf(target) >= 0;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ImmutableDoubleArray)) {
            return false;
        }
        ImmutableDoubleArray immutableDoubleArray = (ImmutableDoubleArray) object;
        if (length() != immutableDoubleArray.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length(); i11++) {
            if (!areEqual(get(i11), immutableDoubleArray.get(i11))) {
                return false;
            }
        }
        return true;
    }

    public double get(int index) {
        l.p(index, length());
        return this.array[this.start + index];
    }

    public int hashCode() {
        int iD = 1;
        for (int i11 = this.start; i11 < this.end; i11++) {
            iD = (iD * 31) + Doubles.d(this.array[i11]);
        }
        return iD;
    }

    public int indexOf(double target) {
        for (int i11 = this.start; i11 < this.end; i11++) {
            if (areEqual(this.array[i11], target)) {
                return i11 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(double target) {
        int i11 = this.end;
        do {
            i11--;
            if (i11 < this.start) {
                return -1;
            }
        } while (!areEqual(this.array[i11], target));
        return i11 - this.start;
    }

    public int length() {
        return this.end - this.start;
    }

    Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public ImmutableDoubleArray subArray(int startIndex, int endIndex) {
        l.v(startIndex, endIndex, length());
        if (startIndex == endIndex) {
            return EMPTY;
        }
        double[] dArr = this.array;
        int i11 = this.start;
        return new ImmutableDoubleArray(dArr, startIndex + i11, i11 + endIndex);
    }

    public double[] toArray() {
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

    public ImmutableDoubleArray trimmed() {
        return isPartialView() ? new ImmutableDoubleArray(toArray()) : this;
    }

    Object writeReplace() {
        return trimmed();
    }

    private ImmutableDoubleArray(double[] array) {
        this(array, 0, array.length);
    }

    public static ImmutableDoubleArray of(double e02) {
        return new ImmutableDoubleArray(new double[]{e02});
    }

    private ImmutableDoubleArray(double[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    public static b builder() {
        return new b(10);
    }

    public static ImmutableDoubleArray of(double e02, double e12) {
        return new ImmutableDoubleArray(new double[]{e02, e12});
    }

    public static ImmutableDoubleArray copyOf(Collection<Double> values) {
        return values.isEmpty() ? EMPTY : new ImmutableDoubleArray(Doubles.h(values));
    }

    public static ImmutableDoubleArray of(double e02, double e12, double e22) {
        return new ImmutableDoubleArray(new double[]{e02, e12, e22});
    }

    public static ImmutableDoubleArray copyOf(Iterable<Double> values) {
        if (values instanceof Collection) {
            return copyOf((Collection<Double>) values);
        }
        return builder().b(values).d();
    }

    public static ImmutableDoubleArray of(double e02, double e12, double e22, double e32) {
        return new ImmutableDoubleArray(new double[]{e02, e12, e22, e32});
    }

    public static ImmutableDoubleArray of(double e02, double e12, double e22, double e32, double e42) {
        return new ImmutableDoubleArray(new double[]{e02, e12, e22, e32, e42});
    }

    public static ImmutableDoubleArray of(double e02, double e12, double e22, double e32, double e42, double e52) {
        return new ImmutableDoubleArray(new double[]{e02, e12, e22, e32, e42, e52});
    }

    public static ImmutableDoubleArray of(double first, double... rest) {
        l.e(rest.length <= 2147483646, "the total number of elements must fit in an int");
        double[] dArr = new double[rest.length + 1];
        dArr[0] = first;
        System.arraycopy(rest, 0, dArr, 1, rest.length);
        return new ImmutableDoubleArray(dArr);
    }
}
