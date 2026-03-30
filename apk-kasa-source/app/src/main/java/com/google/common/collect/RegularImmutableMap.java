package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    static final ImmutableMap<Object, Object> EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient Object f7672a;
    final transient Object[] alternatingKeysAndValues;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f7673b;

    static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient ImmutableMap<K, V> f7674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient Object[] f7675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient int f7676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient int f7677d;

        EntrySet(ImmutableMap<K, V> map, Object[] alternatingKeysAndValues, int keyOffset, int size) {
            this.f7674a = map;
            this.f7675b = alternatingKeysAndValues;
            this.f7676c = keyOffset;
            this.f7677d = size;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f7674a.get(key));
        }

        @Override // com.google.common.collect.ImmutableCollection
        int copyIntoArray(Object[] dst, int offset) {
            return asList().copyIntoArray(dst, offset);
        }

        @Override // com.google.common.collect.ImmutableSet
        ImmutableList<Map.Entry<K, V>> createAsList() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // com.google.common.collect.ImmutableCollection
                public boolean isPartialView() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.f7677d;
                }

                @Override // java.util.List
                public Map.Entry<K, V> get(int index) {
                    com.google.common.base.l.p(index, EntrySet.this.f7677d);
                    int i11 = index * 2;
                    Object obj = EntrySet.this.f7675b[EntrySet.this.f7676c + i11];
                    Objects.requireNonNull(obj);
                    Object obj2 = EntrySet.this.f7675b[i11 + (EntrySet.this.f7676c ^ 1)];
                    Objects.requireNonNull(obj2);
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }
            };
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f7677d;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public g1<Map.Entry<K, V>> iterator() {
            return asList().iterator();
        }
    }

    static final class KeySet<K> extends ImmutableSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient ImmutableMap<K, ?> f7678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient ImmutableList<K> f7679b;

        KeySet(ImmutableMap<K, ?> map, ImmutableList<K> list) {
            this.f7678a = map;
            this.f7679b = list;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public ImmutableList<K> asList() {
            return this.f7679b;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return this.f7678a.get(object) != null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int copyIntoArray(Object[] dst, int offset) {
            return asList().copyIntoArray(dst, offset);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f7678a.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public g1<K> iterator() {
            return asList().iterator();
        }
    }

    static final class KeysOrValuesAsList extends ImmutableList<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient Object[] f7680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient int f7681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient int f7682c;

        KeysOrValuesAsList(Object[] alternatingKeysAndValues, int offset, int size) {
            this.f7680a = alternatingKeysAndValues;
            this.f7681b = offset;
            this.f7682c = size;
        }

        @Override // java.util.List
        public Object get(int index) {
            com.google.common.base.l.p(index, this.f7682c);
            Object obj = this.f7680a[(index * 2) + this.f7681b];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f7682c;
        }
    }

    private RegularImmutableMap(Object hashTable, Object[] alternatingKeysAndValues, int size) {
        this.f7672a = hashTable;
        this.alternatingKeysAndValues = alternatingKeysAndValues;
        this.f7673b = size;
    }

    private static Object a(Object[] alternatingKeysAndValues, int n11, int tableSize, int keyOffset) {
        ImmutableMap.b.a aVar = null;
        if (n11 == 1) {
            Object obj = alternatingKeysAndValues[keyOffset];
            Objects.requireNonNull(obj);
            Object obj2 = alternatingKeysAndValues[keyOffset ^ 1];
            Objects.requireNonNull(obj2);
            l.a(obj, obj2);
            return null;
        }
        int i11 = tableSize - 1;
        int i12 = -1;
        if (tableSize <= 128) {
            byte[] bArr = new byte[tableSize];
            Arrays.fill(bArr, (byte) -1);
            int i13 = 0;
            for (int i14 = 0; i14 < n11; i14++) {
                int i15 = (i14 * 2) + keyOffset;
                int i16 = (i13 * 2) + keyOffset;
                Object obj3 = alternatingKeysAndValues[i15];
                Objects.requireNonNull(obj3);
                Object obj4 = alternatingKeysAndValues[i15 ^ 1];
                Objects.requireNonNull(obj4);
                l.a(obj3, obj4);
                int iC = c0.c(obj3.hashCode());
                while (true) {
                    int i17 = iC & i11;
                    int i18 = bArr[i17] & 255;
                    if (i18 == 255) {
                        bArr[i17] = (byte) i16;
                        if (i13 < i14) {
                            alternatingKeysAndValues[i16] = obj3;
                            alternatingKeysAndValues[i16 ^ 1] = obj4;
                        }
                        i13++;
                    } else {
                        if (obj3.equals(alternatingKeysAndValues[i18])) {
                            int i19 = i18 ^ 1;
                            Object obj5 = alternatingKeysAndValues[i19];
                            Objects.requireNonNull(obj5);
                            aVar = new ImmutableMap.b.a(obj3, obj4, obj5);
                            alternatingKeysAndValues[i19] = obj4;
                            break;
                        }
                        iC = i17 + 1;
                    }
                }
            }
            return i13 == n11 ? bArr : new Object[]{bArr, Integer.valueOf(i13), aVar};
        }
        if (tableSize <= 32768) {
            short[] sArr = new short[tableSize];
            Arrays.fill(sArr, (short) -1);
            int i21 = 0;
            for (int i22 = 0; i22 < n11; i22++) {
                int i23 = (i22 * 2) + keyOffset;
                int i24 = (i21 * 2) + keyOffset;
                Object obj6 = alternatingKeysAndValues[i23];
                Objects.requireNonNull(obj6);
                Object obj7 = alternatingKeysAndValues[i23 ^ 1];
                Objects.requireNonNull(obj7);
                l.a(obj6, obj7);
                int iC2 = c0.c(obj6.hashCode());
                while (true) {
                    int i25 = iC2 & i11;
                    int i26 = sArr[i25] & 65535;
                    if (i26 == 65535) {
                        sArr[i25] = (short) i24;
                        if (i21 < i22) {
                            alternatingKeysAndValues[i24] = obj6;
                            alternatingKeysAndValues[i24 ^ 1] = obj7;
                        }
                        i21++;
                    } else {
                        if (obj6.equals(alternatingKeysAndValues[i26])) {
                            int i27 = i26 ^ 1;
                            Object obj8 = alternatingKeysAndValues[i27];
                            Objects.requireNonNull(obj8);
                            aVar = new ImmutableMap.b.a(obj6, obj7, obj8);
                            alternatingKeysAndValues[i27] = obj7;
                            break;
                        }
                        iC2 = i25 + 1;
                    }
                }
            }
            return i21 == n11 ? sArr : new Object[]{sArr, Integer.valueOf(i21), aVar};
        }
        int[] iArr = new int[tableSize];
        Arrays.fill(iArr, -1);
        int i28 = 0;
        int i29 = 0;
        while (i28 < n11) {
            int i31 = (i28 * 2) + keyOffset;
            int i32 = (i29 * 2) + keyOffset;
            Object obj9 = alternatingKeysAndValues[i31];
            Objects.requireNonNull(obj9);
            Object obj10 = alternatingKeysAndValues[i31 ^ 1];
            Objects.requireNonNull(obj10);
            l.a(obj9, obj10);
            int iC3 = c0.c(obj9.hashCode());
            while (true) {
                int i33 = iC3 & i11;
                int i34 = iArr[i33];
                if (i34 == i12) {
                    iArr[i33] = i32;
                    if (i29 < i28) {
                        alternatingKeysAndValues[i32] = obj9;
                        alternatingKeysAndValues[i32 ^ 1] = obj10;
                    }
                    i29++;
                } else {
                    if (obj9.equals(alternatingKeysAndValues[i34])) {
                        int i35 = i34 ^ 1;
                        Object obj11 = alternatingKeysAndValues[i35];
                        Objects.requireNonNull(obj11);
                        aVar = new ImmutableMap.b.a(obj9, obj10, obj11);
                        alternatingKeysAndValues[i35] = obj10;
                        break;
                    }
                    iC3 = i33 + 1;
                    i12 = -1;
                }
            }
            i28++;
            i12 = -1;
        }
        return i29 == n11 ? iArr : new Object[]{iArr, Integer.valueOf(i29), aVar};
    }

    static <K, V> RegularImmutableMap<K, V> create(int n11, Object[] alternatingKeysAndValues) {
        return create(n11, alternatingKeysAndValues, null);
    }

    static Object createHashTableOrThrow(Object[] alternatingKeysAndValues, int n11, int tableSize, int keyOffset) {
        Object objA = a(alternatingKeysAndValues, n11, tableSize, keyOffset);
        if (objA instanceof Object[]) {
            throw ((ImmutableMap.b.a) ((Object[]) objA)[2]).a();
        }
        return objA;
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.f7673b);
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<K> createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.f7673b));
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableCollection<V> createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.f7673b);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v11 = (V) get(this.f7672a, this.alternatingKeysAndValues, this.f7673b, 0, obj);
        if (v11 == null) {
            return null;
        }
        return v11;
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f7673b;
    }

    static <K, V> RegularImmutableMap<K, V> create(int n11, Object[] alternatingKeysAndValues, ImmutableMap.b<K, V> builder) {
        if (n11 == 0) {
            return (RegularImmutableMap) EMPTY;
        }
        if (n11 == 1) {
            Object obj = alternatingKeysAndValues[0];
            Objects.requireNonNull(obj);
            Object obj2 = alternatingKeysAndValues[1];
            Objects.requireNonNull(obj2);
            l.a(obj, obj2);
            return new RegularImmutableMap<>(null, alternatingKeysAndValues, 1);
        }
        com.google.common.base.l.t(n11, alternatingKeysAndValues.length >> 1);
        Object objA = a(alternatingKeysAndValues, n11, ImmutableSet.chooseTableSize(n11), 0);
        if (objA instanceof Object[]) {
            Object[] objArr = (Object[]) objA;
            ImmutableMap.b.a aVar = (ImmutableMap.b.a) objArr[2];
            if (builder == null) {
                throw aVar.a();
            }
            builder.f7462e = aVar;
            Object obj3 = objArr[0];
            int iIntValue = ((Integer) objArr[1]).intValue();
            alternatingKeysAndValues = Arrays.copyOf(alternatingKeysAndValues, iIntValue * 2);
            objA = obj3;
            n11 = iIntValue;
        }
        return new RegularImmutableMap<>(objA, alternatingKeysAndValues, n11);
    }

    static Object get(Object hashTableObject, Object[] alternatingKeysAndValues, int size, int keyOffset, Object key) {
        if (key == null) {
            return null;
        }
        if (size == 1) {
            Object obj = alternatingKeysAndValues[keyOffset];
            Objects.requireNonNull(obj);
            if (!obj.equals(key)) {
                return null;
            }
            Object obj2 = alternatingKeysAndValues[keyOffset ^ 1];
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if (hashTableObject == null) {
            return null;
        }
        if (hashTableObject instanceof byte[]) {
            byte[] bArr = (byte[]) hashTableObject;
            int length = bArr.length - 1;
            int iC = c0.c(key.hashCode());
            while (true) {
                int i11 = iC & length;
                int i12 = bArr[i11] & 255;
                if (i12 == 255) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i12])) {
                    return alternatingKeysAndValues[i12 ^ 1];
                }
                iC = i11 + 1;
            }
        } else if (hashTableObject instanceof short[]) {
            short[] sArr = (short[]) hashTableObject;
            int length2 = sArr.length - 1;
            int iC2 = c0.c(key.hashCode());
            while (true) {
                int i13 = iC2 & length2;
                int i14 = sArr[i13] & 65535;
                if (i14 == 65535) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i14])) {
                    return alternatingKeysAndValues[i14 ^ 1];
                }
                iC2 = i13 + 1;
            }
        } else {
            int[] iArr = (int[]) hashTableObject;
            int length3 = iArr.length - 1;
            int iC3 = c0.c(key.hashCode());
            while (true) {
                int i15 = iC3 & length3;
                int i16 = iArr[i15];
                if (i16 == -1) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i16])) {
                    return alternatingKeysAndValues[i16 ^ 1];
                }
                iC3 = i15 + 1;
            }
        }
    }
}
