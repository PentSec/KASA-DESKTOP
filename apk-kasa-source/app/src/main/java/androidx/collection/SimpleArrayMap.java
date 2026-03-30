package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SimpleArrayMap<K, V> {
    private static final int BASE_SIZE = 4;
    private static final int CACHE_SIZE = 10;
    private static final boolean CONCURRENT_MODIFICATION_EXCEPTIONS = true;
    private static final boolean DEBUG = false;
    private static final String TAG = "ArrayMap";

    @Nullable
    static Object[] mBaseCache;
    static int mBaseCacheSize;

    @Nullable
    static Object[] mTwiceBaseCache;
    static int mTwiceBaseCacheSize;
    Object[] mArray;
    int[] mHashes;
    int mSize;

    public SimpleArrayMap() {
        this.mHashes = ContainerHelpers.EMPTY_INTS;
        this.mArray = ContainerHelpers.EMPTY_OBJECTS;
        this.mSize = 0;
    }

    private void allocArrays(int i11) {
        if (i11 == 8) {
            synchronized (SimpleArrayMap.class) {
                Object[] objArr = mTwiceBaseCache;
                if (objArr != null) {
                    this.mArray = objArr;
                    mTwiceBaseCache = (Object[]) objArr[0];
                    this.mHashes = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    mTwiceBaseCacheSize--;
                    return;
                }
            }
        } else if (i11 == 4) {
            synchronized (SimpleArrayMap.class) {
                Object[] objArr2 = mBaseCache;
                if (objArr2 != null) {
                    this.mArray = objArr2;
                    mBaseCache = (Object[]) objArr2[0];
                    this.mHashes = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    mBaseCacheSize--;
                    return;
                }
            }
        }
        this.mHashes = new int[i11];
        this.mArray = new Object[i11 << 1];
    }

    private static int binarySearchHashes(int[] iArr, int i11, int i12) {
        try {
            return ContainerHelpers.binarySearch(iArr, i11, i12);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void freeArrays(int[] iArr, Object[] objArr, int i11) {
        if (iArr.length == 8) {
            synchronized (SimpleArrayMap.class) {
                if (mTwiceBaseCacheSize < 10) {
                    objArr[0] = mTwiceBaseCache;
                    objArr[1] = iArr;
                    for (int i12 = (i11 << 1) - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    mTwiceBaseCache = objArr;
                    mTwiceBaseCacheSize++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (SimpleArrayMap.class) {
                if (mBaseCacheSize < 10) {
                    objArr[0] = mBaseCache;
                    objArr[1] = iArr;
                    for (int i13 = (i11 << 1) - 1; i13 >= 2; i13--) {
                        objArr[i13] = null;
                    }
                    mBaseCache = objArr;
                    mBaseCacheSize++;
                }
            }
        }
    }

    public void clear() {
        int i11 = this.mSize;
        if (i11 > 0) {
            int[] iArr = this.mHashes;
            Object[] objArr = this.mArray;
            this.mHashes = ContainerHelpers.EMPTY_INTS;
            this.mArray = ContainerHelpers.EMPTY_OBJECTS;
            this.mSize = 0;
            freeArrays(iArr, objArr, i11);
        }
        if (this.mSize > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return indexOfKey(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return indexOfValue(obj) >= 0;
    }

    public void ensureCapacity(int i11) {
        int i12 = this.mSize;
        int[] iArr = this.mHashes;
        if (iArr.length < i11) {
            Object[] objArr = this.mArray;
            allocArrays(i11);
            if (this.mSize > 0) {
                System.arraycopy(iArr, 0, this.mHashes, 0, i12);
                System.arraycopy(objArr, 0, this.mArray, 0, i12 << 1);
            }
            freeArrays(iArr, objArr, i12);
        }
        if (this.mSize != i12) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleArrayMap) {
            SimpleArrayMap simpleArrayMap = (SimpleArrayMap) obj;
            if (size() != simpleArrayMap.size()) {
                return false;
            }
            for (int i11 = 0; i11 < this.mSize; i11++) {
                try {
                    K kKeyAt = keyAt(i11);
                    V vValueAt = valueAt(i11);
                    Object obj2 = simpleArrayMap.get(kKeyAt);
                    if (vValueAt == null) {
                        if (obj2 != null || !simpleArrayMap.containsKey(kKeyAt)) {
                            return false;
                        }
                    } else if (!vValueAt.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i12 = 0; i12 < this.mSize; i12++) {
                try {
                    K kKeyAt2 = keyAt(i12);
                    V vValueAt2 = valueAt(i12);
                    Object obj3 = map.get(kKeyAt2);
                    if (vValueAt2 == null) {
                        if (obj3 != null || !map.containsKey(kKeyAt2)) {
                            return false;
                        }
                    } else if (!vValueAt2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    @Nullable
    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v11) {
        int iIndexOfKey = indexOfKey(obj);
        return iIndexOfKey >= 0 ? (V) this.mArray[(iIndexOfKey << 1) + 1] : v11;
    }

    public int hashCode() {
        int[] iArr = this.mHashes;
        Object[] objArr = this.mArray;
        int i11 = this.mSize;
        int i12 = 1;
        int i13 = 0;
        int iHashCode = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i13];
            i13++;
            i12 += 2;
        }
        return iHashCode;
    }

    int indexOf(Object obj, int i11) {
        int i12 = this.mSize;
        if (i12 == 0) {
            return -1;
        }
        int iBinarySearchHashes = binarySearchHashes(this.mHashes, i12, i11);
        if (iBinarySearchHashes < 0 || obj.equals(this.mArray[iBinarySearchHashes << 1])) {
            return iBinarySearchHashes;
        }
        int i13 = iBinarySearchHashes + 1;
        while (i13 < i12 && this.mHashes[i13] == i11) {
            if (obj.equals(this.mArray[i13 << 1])) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iBinarySearchHashes - 1; i14 >= 0 && this.mHashes[i14] == i11; i14--) {
            if (obj.equals(this.mArray[i14 << 1])) {
                return i14;
            }
        }
        return ~i13;
    }

    public int indexOfKey(@Nullable Object obj) {
        return obj == null ? indexOfNull() : indexOf(obj, obj.hashCode());
    }

    int indexOfNull() {
        int i11 = this.mSize;
        if (i11 == 0) {
            return -1;
        }
        int iBinarySearchHashes = binarySearchHashes(this.mHashes, i11, 0);
        if (iBinarySearchHashes < 0 || this.mArray[iBinarySearchHashes << 1] == null) {
            return iBinarySearchHashes;
        }
        int i12 = iBinarySearchHashes + 1;
        while (i12 < i11 && this.mHashes[i12] == 0) {
            if (this.mArray[i12 << 1] == null) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iBinarySearchHashes - 1; i13 >= 0 && this.mHashes[i13] == 0; i13--) {
            if (this.mArray[i13 << 1] == null) {
                return i13;
            }
        }
        return ~i12;
    }

    int indexOfValue(Object obj) {
        int i11 = this.mSize * 2;
        Object[] objArr = this.mArray;
        if (obj == null) {
            for (int i12 = 1; i12 < i11; i12 += 2) {
                if (objArr[i12] == null) {
                    return i12 >> 1;
                }
            }
            return -1;
        }
        for (int i13 = 1; i13 < i11; i13 += 2) {
            if (obj.equals(objArr[i13])) {
                return i13 >> 1;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.mSize <= 0;
    }

    public K keyAt(int i11) {
        return (K) this.mArray[i11 << 1];
    }

    @Nullable
    public V put(K k11, V v11) {
        int i11;
        int iIndexOf;
        int i12 = this.mSize;
        if (k11 == null) {
            iIndexOf = indexOfNull();
            i11 = 0;
        } else {
            int iHashCode = k11.hashCode();
            i11 = iHashCode;
            iIndexOf = indexOf(k11, iHashCode);
        }
        if (iIndexOf >= 0) {
            int i13 = (iIndexOf << 1) + 1;
            Object[] objArr = this.mArray;
            V v12 = (V) objArr[i13];
            objArr[i13] = v11;
            return v12;
        }
        int i14 = ~iIndexOf;
        int[] iArr = this.mHashes;
        if (i12 >= iArr.length) {
            int i15 = 8;
            if (i12 >= 8) {
                i15 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i15 = 4;
            }
            Object[] objArr2 = this.mArray;
            allocArrays(i15);
            if (i12 != this.mSize) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.mHashes;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.mArray, 0, objArr2.length);
            }
            freeArrays(iArr, objArr2, i12);
        }
        if (i14 < i12) {
            int[] iArr3 = this.mHashes;
            int i16 = i14 + 1;
            System.arraycopy(iArr3, i14, iArr3, i16, i12 - i14);
            Object[] objArr3 = this.mArray;
            System.arraycopy(objArr3, i14 << 1, objArr3, i16 << 1, (this.mSize - i14) << 1);
        }
        int i17 = this.mSize;
        if (i12 == i17) {
            int[] iArr4 = this.mHashes;
            if (i14 < iArr4.length) {
                iArr4[i14] = i11;
                Object[] objArr4 = this.mArray;
                int i18 = i14 << 1;
                objArr4[i18] = k11;
                objArr4[i18 + 1] = v11;
                this.mSize = i17 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public void putAll(@NonNull SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        int i11 = simpleArrayMap.mSize;
        ensureCapacity(this.mSize + i11);
        if (this.mSize != 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                put(simpleArrayMap.keyAt(i12), simpleArrayMap.valueAt(i12));
            }
        } else if (i11 > 0) {
            System.arraycopy(simpleArrayMap.mHashes, 0, this.mHashes, 0, i11);
            System.arraycopy(simpleArrayMap.mArray, 0, this.mArray, 0, i11 << 1);
            this.mSize = i11;
        }
    }

    @Nullable
    public V putIfAbsent(K k11, V v11) {
        V v12 = get(k11);
        return v12 == null ? put(k11, v11) : v12;
    }

    @Nullable
    public V remove(Object obj) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    public V removeAt(int i11) {
        Object[] objArr = this.mArray;
        int i12 = i11 << 1;
        V v11 = (V) objArr[i12 + 1];
        int i13 = this.mSize;
        int i14 = 0;
        if (i13 <= 1) {
            freeArrays(this.mHashes, objArr, i13);
            this.mHashes = ContainerHelpers.EMPTY_INTS;
            this.mArray = ContainerHelpers.EMPTY_OBJECTS;
        } else {
            int i15 = i13 - 1;
            int[] iArr = this.mHashes;
            if (iArr.length <= 8 || i13 >= iArr.length / 3) {
                if (i11 < i15) {
                    int i16 = i11 + 1;
                    int i17 = i15 - i11;
                    System.arraycopy(iArr, i16, iArr, i11, i17);
                    Object[] objArr2 = this.mArray;
                    System.arraycopy(objArr2, i16 << 1, objArr2, i12, i17 << 1);
                }
                Object[] objArr3 = this.mArray;
                int i18 = i15 << 1;
                objArr3[i18] = null;
                objArr3[i18 + 1] = null;
            } else {
                allocArrays(i13 > 8 ? i13 + (i13 >> 1) : 8);
                if (i13 != this.mSize) {
                    throw new ConcurrentModificationException();
                }
                if (i11 > 0) {
                    System.arraycopy(iArr, 0, this.mHashes, 0, i11);
                    System.arraycopy(objArr, 0, this.mArray, 0, i12);
                }
                if (i11 < i15) {
                    int i19 = i11 + 1;
                    int i21 = i15 - i11;
                    System.arraycopy(iArr, i19, this.mHashes, i11, i21);
                    System.arraycopy(objArr, i19 << 1, this.mArray, i12, i21 << 1);
                }
            }
            i14 = i15;
        }
        if (i13 != this.mSize) {
            throw new ConcurrentModificationException();
        }
        this.mSize = i14;
        return v11;
    }

    @Nullable
    public V replace(K k11, V v11) {
        int iIndexOfKey = indexOfKey(k11);
        if (iIndexOfKey >= 0) {
            return setValueAt(iIndexOfKey, v11);
        }
        return null;
    }

    public V setValueAt(int i11, V v11) {
        int i12 = (i11 << 1) + 1;
        Object[] objArr = this.mArray;
        V v12 = (V) objArr[i12];
        objArr[i12] = v11;
        return v12;
    }

    public int size() {
        return this.mSize;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.mSize * 28);
        sb2.append('{');
        for (int i11 = 0; i11 < this.mSize; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            K kKeyAt = keyAt(i11);
            if (kKeyAt != this) {
                sb2.append(kKeyAt);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vValueAt = valueAt(i11);
            if (vValueAt != this) {
                sb2.append(vValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public V valueAt(int i11) {
        return (V) this.mArray[(i11 << 1) + 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey < 0) {
            return false;
        }
        V vValueAt = valueAt(iIndexOfKey);
        if (obj2 != vValueAt && (obj2 == null || !obj2.equals(vValueAt))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public boolean replace(K k11, V v11, V v12) {
        int iIndexOfKey = indexOfKey(k11);
        if (iIndexOfKey < 0) {
            return false;
        }
        V vValueAt = valueAt(iIndexOfKey);
        if (vValueAt != v11 && (v11 == null || !v11.equals(vValueAt))) {
            return false;
        }
        setValueAt(iIndexOfKey, v12);
        return true;
    }

    public SimpleArrayMap(int i11) {
        if (i11 == 0) {
            this.mHashes = ContainerHelpers.EMPTY_INTS;
            this.mArray = ContainerHelpers.EMPTY_OBJECTS;
        } else {
            allocArrays(i11);
        }
        this.mSize = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleArrayMap(SimpleArrayMap<K, V> simpleArrayMap) {
        this();
        if (simpleArrayMap != 0) {
            putAll(simpleArrayMap);
        }
    }
}
