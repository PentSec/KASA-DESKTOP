package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class LongSparseArray<E> implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage;
    private long[] mKeys;
    private int mSize;
    private Object[] mValues;

    public LongSparseArray() {
        this(10);
    }

    private void gc() {
        int i11 = this.mSize;
        long[] jArr = this.mKeys;
        Object[] objArr = this.mValues;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != DELETED) {
                if (i13 != i12) {
                    jArr[i12] = jArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        this.mGarbage = false;
        this.mSize = i12;
    }

    public void append(long j11, E e11) {
        int i11 = this.mSize;
        if (i11 != 0 && j11 <= this.mKeys[i11 - 1]) {
            put(j11, e11);
            return;
        }
        if (this.mGarbage && i11 >= this.mKeys.length) {
            gc();
        }
        int i12 = this.mSize;
        if (i12 >= this.mKeys.length) {
            int iIdealLongArraySize = ContainerHelpers.idealLongArraySize(i12 + 1);
            long[] jArr = new long[iIdealLongArraySize];
            Object[] objArr = new Object[iIdealLongArraySize];
            long[] jArr2 = this.mKeys;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.mValues;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.mKeys = jArr;
            this.mValues = objArr;
        }
        this.mKeys[i12] = j11;
        this.mValues[i12] = e11;
        this.mSize = i12 + 1;
    }

    public void clear() {
        int i11 = this.mSize;
        Object[] objArr = this.mValues;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.mSize = 0;
        this.mGarbage = false;
    }

    public boolean containsKey(long j11) {
        return indexOfKey(j11) >= 0;
    }

    public boolean containsValue(E e11) {
        return indexOfValue(e11) >= 0;
    }

    @Deprecated
    public void delete(long j11) {
        remove(j11);
    }

    @Nullable
    public E get(long j11) {
        return get(j11, null);
    }

    public int indexOfKey(long j11) {
        if (this.mGarbage) {
            gc();
        }
        return ContainerHelpers.binarySearch(this.mKeys, this.mSize, j11);
    }

    public int indexOfValue(E e11) {
        if (this.mGarbage) {
            gc();
        }
        for (int i11 = 0; i11 < this.mSize; i11++) {
            if (this.mValues[i11] == e11) {
                return i11;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public long keyAt(int i11) {
        if (this.mGarbage) {
            gc();
        }
        return this.mKeys[i11];
    }

    public void put(long j11, E e11) {
        int iBinarySearch = ContainerHelpers.binarySearch(this.mKeys, this.mSize, j11);
        if (iBinarySearch >= 0) {
            this.mValues[iBinarySearch] = e11;
            return;
        }
        int i11 = ~iBinarySearch;
        int i12 = this.mSize;
        if (i11 < i12) {
            Object[] objArr = this.mValues;
            if (objArr[i11] == DELETED) {
                this.mKeys[i11] = j11;
                objArr[i11] = e11;
                return;
            }
        }
        if (this.mGarbage && i12 >= this.mKeys.length) {
            gc();
            i11 = ~ContainerHelpers.binarySearch(this.mKeys, this.mSize, j11);
        }
        int i13 = this.mSize;
        if (i13 >= this.mKeys.length) {
            int iIdealLongArraySize = ContainerHelpers.idealLongArraySize(i13 + 1);
            long[] jArr = new long[iIdealLongArraySize];
            Object[] objArr2 = new Object[iIdealLongArraySize];
            long[] jArr2 = this.mKeys;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.mValues;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.mKeys = jArr;
            this.mValues = objArr2;
        }
        int i14 = this.mSize;
        if (i14 - i11 != 0) {
            long[] jArr3 = this.mKeys;
            int i15 = i11 + 1;
            System.arraycopy(jArr3, i11, jArr3, i15, i14 - i11);
            Object[] objArr4 = this.mValues;
            System.arraycopy(objArr4, i11, objArr4, i15, this.mSize - i11);
        }
        this.mKeys[i11] = j11;
        this.mValues[i11] = e11;
        this.mSize++;
    }

    public void putAll(@NonNull LongSparseArray<? extends E> longSparseArray) {
        int size = longSparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            put(longSparseArray.keyAt(i11), longSparseArray.valueAt(i11));
        }
    }

    @Nullable
    public E putIfAbsent(long j11, E e11) {
        E e12 = get(j11);
        if (e12 == null) {
            put(j11, e11);
        }
        return e12;
    }

    public void remove(long j11) {
        int iBinarySearch = ContainerHelpers.binarySearch(this.mKeys, this.mSize, j11);
        if (iBinarySearch >= 0) {
            Object[] objArr = this.mValues;
            Object obj = objArr[iBinarySearch];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                this.mGarbage = true;
            }
        }
    }

    public void removeAt(int i11) {
        Object[] objArr = this.mValues;
        Object obj = objArr[i11];
        Object obj2 = DELETED;
        if (obj != obj2) {
            objArr[i11] = obj2;
            this.mGarbage = true;
        }
    }

    @Nullable
    public E replace(long j11, E e11) {
        int iIndexOfKey = indexOfKey(j11);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.mValues;
        E e12 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e11;
        return e12;
    }

    public void setValueAt(int i11, E e11) {
        if (this.mGarbage) {
            gc();
        }
        this.mValues[i11] = e11;
    }

    public int size() {
        if (this.mGarbage) {
            gc();
        }
        return this.mSize;
    }

    public String toString() {
        if (size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.mSize * 28);
        sb2.append('{');
        for (int i11 = 0; i11 < this.mSize; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(keyAt(i11));
            sb2.append('=');
            E eValueAt = valueAt(i11);
            if (eValueAt != this) {
                sb2.append(eValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public E valueAt(int i11) {
        if (this.mGarbage) {
            gc();
        }
        return (E) this.mValues[i11];
    }

    public LongSparseArray(int i11) {
        this.mGarbage = false;
        if (i11 == 0) {
            this.mKeys = ContainerHelpers.EMPTY_LONGS;
            this.mValues = ContainerHelpers.EMPTY_OBJECTS;
        } else {
            int iIdealLongArraySize = ContainerHelpers.idealLongArraySize(i11);
            this.mKeys = new long[iIdealLongArraySize];
            this.mValues = new Object[iIdealLongArraySize];
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LongSparseArray<E> m5clone() {
        try {
            LongSparseArray<E> longSparseArray = (LongSparseArray) super.clone();
            longSparseArray.mKeys = (long[]) this.mKeys.clone();
            longSparseArray.mValues = (Object[]) this.mValues.clone();
            return longSparseArray;
        } catch (CloneNotSupportedException e11) {
            throw new AssertionError(e11);
        }
    }

    public E get(long j11, E e11) {
        E e12;
        int iBinarySearch = ContainerHelpers.binarySearch(this.mKeys, this.mSize, j11);
        return (iBinarySearch < 0 || (e12 = (E) this.mValues[iBinarySearch]) == DELETED) ? e11 : e12;
    }

    public boolean replace(long j11, E e11, E e12) {
        int iIndexOfKey = indexOfKey(j11);
        if (iIndexOfKey < 0) {
            return false;
        }
        Object obj = this.mValues[iIndexOfKey];
        if (obj != e11 && (e11 == null || !e11.equals(obj))) {
            return false;
        }
        this.mValues[iIndexOfKey] = e12;
        return true;
    }

    public boolean remove(long j11, Object obj) {
        int iIndexOfKey = indexOfKey(j11);
        if (iIndexOfKey < 0) {
            return false;
        }
        E eValueAt = valueAt(iIndexOfKey);
        if (obj != eValueAt && (obj == null || !obj.equals(eValueAt))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }
}
