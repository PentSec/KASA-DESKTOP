package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class SparseArrayCompat<E> implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage;
    private int[] mKeys;
    private int mSize;
    private Object[] mValues;

    public SparseArrayCompat() {
        this(10);
    }

    private void gc() {
        int i11 = this.mSize;
        int[] iArr = this.mKeys;
        Object[] objArr = this.mValues;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != DELETED) {
                if (i13 != i12) {
                    iArr[i12] = iArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        this.mGarbage = false;
        this.mSize = i12;
    }

    public void append(int i11, E e11) {
        int i12 = this.mSize;
        if (i12 != 0 && i11 <= this.mKeys[i12 - 1]) {
            put(i11, e11);
            return;
        }
        if (this.mGarbage && i12 >= this.mKeys.length) {
            gc();
        }
        int i13 = this.mSize;
        if (i13 >= this.mKeys.length) {
            int iIdealIntArraySize = ContainerHelpers.idealIntArraySize(i13 + 1);
            int[] iArr = new int[iIdealIntArraySize];
            Object[] objArr = new Object[iIdealIntArraySize];
            int[] iArr2 = this.mKeys;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.mValues;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.mKeys = iArr;
            this.mValues = objArr;
        }
        this.mKeys[i13] = i11;
        this.mValues[i13] = e11;
        this.mSize = i13 + 1;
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

    public boolean containsKey(int i11) {
        return indexOfKey(i11) >= 0;
    }

    public boolean containsValue(E e11) {
        return indexOfValue(e11) >= 0;
    }

    @Deprecated
    public void delete(int i11) {
        remove(i11);
    }

    @Nullable
    public E get(int i11) {
        return get(i11, null);
    }

    public int indexOfKey(int i11) {
        if (this.mGarbage) {
            gc();
        }
        return ContainerHelpers.binarySearch(this.mKeys, this.mSize, i11);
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

    public int keyAt(int i11) {
        if (this.mGarbage) {
            gc();
        }
        return this.mKeys[i11];
    }

    public void put(int i11, E e11) {
        int iBinarySearch = ContainerHelpers.binarySearch(this.mKeys, this.mSize, i11);
        if (iBinarySearch >= 0) {
            this.mValues[iBinarySearch] = e11;
            return;
        }
        int i12 = ~iBinarySearch;
        int i13 = this.mSize;
        if (i12 < i13) {
            Object[] objArr = this.mValues;
            if (objArr[i12] == DELETED) {
                this.mKeys[i12] = i11;
                objArr[i12] = e11;
                return;
            }
        }
        if (this.mGarbage && i13 >= this.mKeys.length) {
            gc();
            i12 = ~ContainerHelpers.binarySearch(this.mKeys, this.mSize, i11);
        }
        int i14 = this.mSize;
        if (i14 >= this.mKeys.length) {
            int iIdealIntArraySize = ContainerHelpers.idealIntArraySize(i14 + 1);
            int[] iArr = new int[iIdealIntArraySize];
            Object[] objArr2 = new Object[iIdealIntArraySize];
            int[] iArr2 = this.mKeys;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.mValues;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.mKeys = iArr;
            this.mValues = objArr2;
        }
        int i15 = this.mSize;
        if (i15 - i12 != 0) {
            int[] iArr3 = this.mKeys;
            int i16 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i16, i15 - i12);
            Object[] objArr4 = this.mValues;
            System.arraycopy(objArr4, i12, objArr4, i16, this.mSize - i12);
        }
        this.mKeys[i12] = i11;
        this.mValues[i12] = e11;
        this.mSize++;
    }

    public void putAll(@NonNull SparseArrayCompat<? extends E> sparseArrayCompat) {
        int size = sparseArrayCompat.size();
        for (int i11 = 0; i11 < size; i11++) {
            put(sparseArrayCompat.keyAt(i11), sparseArrayCompat.valueAt(i11));
        }
    }

    @Nullable
    public E putIfAbsent(int i11, E e11) {
        E e12 = get(i11);
        if (e12 == null) {
            put(i11, e11);
        }
        return e12;
    }

    public void remove(int i11) {
        int iBinarySearch = ContainerHelpers.binarySearch(this.mKeys, this.mSize, i11);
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

    public void removeAtRange(int i11, int i12) {
        int iMin = Math.min(this.mSize, i12 + i11);
        while (i11 < iMin) {
            removeAt(i11);
            i11++;
        }
    }

    @Nullable
    public E replace(int i11, E e11) {
        int iIndexOfKey = indexOfKey(i11);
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

    public SparseArrayCompat(int i11) {
        this.mGarbage = false;
        if (i11 == 0) {
            this.mKeys = ContainerHelpers.EMPTY_INTS;
            this.mValues = ContainerHelpers.EMPTY_OBJECTS;
        } else {
            int iIdealIntArraySize = ContainerHelpers.idealIntArraySize(i11);
            this.mKeys = new int[iIdealIntArraySize];
            this.mValues = new Object[iIdealIntArraySize];
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SparseArrayCompat<E> m7clone() {
        try {
            SparseArrayCompat<E> sparseArrayCompat = (SparseArrayCompat) super.clone();
            sparseArrayCompat.mKeys = (int[]) this.mKeys.clone();
            sparseArrayCompat.mValues = (Object[]) this.mValues.clone();
            return sparseArrayCompat;
        } catch (CloneNotSupportedException e11) {
            throw new AssertionError(e11);
        }
    }

    public E get(int i11, E e11) {
        E e12;
        int iBinarySearch = ContainerHelpers.binarySearch(this.mKeys, this.mSize, i11);
        return (iBinarySearch < 0 || (e12 = (E) this.mValues[iBinarySearch]) == DELETED) ? e11 : e12;
    }

    public boolean replace(int i11, E e11, E e12) {
        int iIndexOfKey = indexOfKey(i11);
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

    public boolean remove(int i11, Object obj) {
        int iIndexOfKey = indexOfKey(i11);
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
