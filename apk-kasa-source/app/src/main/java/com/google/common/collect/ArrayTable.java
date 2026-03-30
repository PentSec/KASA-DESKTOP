package com.google.common.collect;

import com.google.common.collect.Maps;
import com.google.common.collect.Tables;
import com.google.common.collect.b1;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ArrayTable<R, C, V> extends i<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;
    private transient ArrayTable<R, C, V>.f columnMap;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;
    private transient ArrayTable<R, C, V>.h rowMap;

    class a extends com.google.common.collect.a<b1.a<R, C, V>> {
        a(int size) {
            super(size);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b1.a<R, C, V> a(final int index) {
            return ArrayTable.this.getCell(index);
        }
    }

    class b extends Tables.b<R, C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f7358c;

        b(final int val$index) {
            this.f7358c = val$index;
            this.f7356a = val$index / ArrayTable.this.columnList.size();
            this.f7357b = val$index % ArrayTable.this.columnList.size();
        }

        @Override // com.google.common.collect.b1.a
        public C getColumnKey() {
            return (C) ArrayTable.this.columnList.get(this.f7357b);
        }

        @Override // com.google.common.collect.b1.a
        public R getRowKey() {
            return (R) ArrayTable.this.rowList.get(this.f7356a);
        }

        @Override // com.google.common.collect.b1.a
        public V getValue() {
            return (V) ArrayTable.this.at(this.f7356a, this.f7357b);
        }
    }

    class c extends com.google.common.collect.a<V> {
        c(int size) {
            super(size);
        }

        @Override // com.google.common.collect.a
        protected V a(int i11) {
            return (V) ArrayTable.this.getValue(i11);
        }
    }

    private static abstract class d<K, V> extends Maps.k<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap<K, Integer> f7361a;

        class a extends com.google.common.collect.b<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7362a;

            a(final int val$index) {
                this.f7362a = val$index;
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            public K getKey() {
                return (K) d.this.c(this.f7362a);
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            public V getValue() {
                return (V) d.this.e(this.f7362a);
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            public V setValue(V v11) {
                return (V) d.this.f(this.f7362a, v11);
            }
        }

        class b extends com.google.common.collect.a<Map.Entry<K, V>> {
            b(int size) {
                super(size);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> a(final int index) {
                return d.this.b(index);
            }
        }

        /* synthetic */ d(ImmutableMap immutableMap, a aVar) {
            this(immutableMap);
        }

        @Override // com.google.common.collect.Maps.k
        Iterator<Map.Entry<K, V>> a() {
            return new b(size());
        }

        Map.Entry<K, V> b(final int index) {
            com.google.common.base.l.p(index, size());
            return new a(index);
        }

        K c(int index) {
            return this.f7361a.keySet().asList().get(index);
        }

        @Override // com.google.common.collect.Maps.k, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return this.f7361a.containsKey(key);
        }

        abstract String d();

        abstract V e(int index);

        abstract V f(int index, V newValue);

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object key) {
            Integer num = this.f7361a.get(key);
            if (num == null) {
                return null;
            }
            return e(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f7361a.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f7361a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K key, V value) {
            Integer num = this.f7361a.get(key);
            if (num != null) {
                return f(num.intValue(), value);
            }
            throw new IllegalArgumentException(d() + SSLClient.WHITE_SPACE + key + " not in " + this.f7361a.keySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f7361a.size();
        }

        private d(ImmutableMap<K, Integer> keyIndex) {
            this.f7361a = keyIndex;
        }
    }

    private class e extends d<R, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7365b;

        e(int columnIndex) {
            super(ArrayTable.this.rowKeyToIndex, null);
            this.f7365b = columnIndex;
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.d
        V e(int i11) {
            return (V) ArrayTable.this.at(i11, this.f7365b);
        }

        @Override // com.google.common.collect.ArrayTable.d
        V f(int i11, V v11) {
            return (V) ArrayTable.this.set(i11, this.f7365b, v11);
        }
    }

    private class f extends d<C, Map<R, V>> {
        /* synthetic */ f(ArrayTable arrayTable, a aVar) {
            this();
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Column";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map<R, V> e(int index) {
            return new e(index);
        }

        @Override // com.google.common.collect.ArrayTable.d, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<R, V> put(C key, Map<R, V> value) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map<R, V> f(int index, Map<R, V> newValue) {
            throw new UnsupportedOperationException();
        }

        private f() {
            super(ArrayTable.this.columnKeyToIndex, null);
        }
    }

    private class g extends d<C, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7368b;

        g(int rowIndex) {
            super(ArrayTable.this.columnKeyToIndex, null);
            this.f7368b = rowIndex;
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.d
        V e(int i11) {
            return (V) ArrayTable.this.at(this.f7368b, i11);
        }

        @Override // com.google.common.collect.ArrayTable.d
        V f(int i11, V v11) {
            return (V) ArrayTable.this.set(this.f7368b, i11, v11);
        }
    }

    private class h extends d<R, Map<C, V>> {
        /* synthetic */ h(ArrayTable arrayTable, a aVar) {
            this();
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Row";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map<C, V> e(int index) {
            return new g(index);
        }

        @Override // com.google.common.collect.ArrayTable.d, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<C, V> put(R key, Map<C, V> value) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map<C, V> f(int index, Map<C, V> newValue) {
            throw new UnsupportedOperationException();
        }

        private h() {
            super(ArrayTable.this.rowKeyToIndex, null);
        }
    }

    private ArrayTable(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        ImmutableList<R> immutableListCopyOf = ImmutableList.copyOf(iterable);
        this.rowList = immutableListCopyOf;
        ImmutableList<C> immutableListCopyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = immutableListCopyOf2;
        com.google.common.base.l.d(immutableListCopyOf.isEmpty() == immutableListCopyOf2.isEmpty());
        this.rowKeyToIndex = Maps.j(immutableListCopyOf);
        this.columnKeyToIndex = Maps.j(immutableListCopyOf2);
        this.array = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableListCopyOf.size(), immutableListCopyOf2.size()));
        eraseAll();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> rowKeys, Iterable<? extends C> columnKeys) {
        return new ArrayTable<>(rowKeys, columnKeys);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b1.a<R, C, V> getCell(final int index) {
        return new b(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V getValue(int index) {
        return at(index / this.columnList.size(), index % this.columnList.size());
    }

    public V at(int rowIndex, int columnIndex) {
        com.google.common.base.l.p(rowIndex, this.rowList.size());
        com.google.common.base.l.p(columnIndex, this.columnList.size());
        return this.array[rowIndex][columnIndex];
    }

    @Override // com.google.common.collect.i
    Iterator<b1.a<R, C, V>> cellIterator() {
        return new a(size());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public Set<b1.a<R, C, V>> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.i
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Map<R, V> column(C columnKey) {
        com.google.common.base.l.r(columnKey);
        Integer num = this.columnKeyToIndex.get(columnKey);
        return num == null ? Collections.emptyMap() : new e(num.intValue());
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // com.google.common.collect.b1
    public Map<C, Map<R, V>> columnMap() {
        ArrayTable<R, C, V>.f fVar = this.columnMap;
        if (fVar != null) {
            return fVar;
        }
        ArrayTable<R, C, V>.f fVar2 = new f(this, null);
        this.columnMap = fVar2;
        return fVar2;
    }

    @Override // com.google.common.collect.i
    public boolean contains(Object rowKey, Object columnKey) {
        return containsRow(rowKey) && containsColumn(columnKey);
    }

    @Override // com.google.common.collect.i
    public boolean containsColumn(Object columnKey) {
        return this.columnKeyToIndex.containsKey(columnKey);
    }

    @Override // com.google.common.collect.i
    public boolean containsRow(Object rowKey) {
        return this.rowKeyToIndex.containsKey(rowKey);
    }

    @Override // com.google.common.collect.i
    public boolean containsValue(Object value) {
        for (V[] vArr : this.array) {
            for (V v11 : vArr) {
                if (com.google.common.base.i.a(value, v11)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public V erase(Object rowKey, Object columnKey) {
        Integer num = this.rowKeyToIndex.get(rowKey);
        Integer num2 = this.columnKeyToIndex.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.array) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // com.google.common.collect.i
    public V get(Object rowKey, Object columnKey) {
        Integer num = this.rowKeyToIndex.get(rowKey);
        Integer num2 = this.columnKeyToIndex.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.i
    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Override // com.google.common.collect.i
    public V put(R rowKey, C columnKey, V value) {
        com.google.common.base.l.r(rowKey);
        com.google.common.base.l.r(columnKey);
        Integer num = this.rowKeyToIndex.get(rowKey);
        com.google.common.base.l.m(num != null, "Row %s not in %s", rowKey, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(columnKey);
        com.google.common.base.l.m(num2 != null, "Column %s not in %s", columnKey, this.columnList);
        return set(num.intValue(), num2.intValue(), value);
    }

    @Override // com.google.common.collect.i
    public void putAll(b1<? extends R, ? extends C, ? extends V> table) {
        super.putAll(table);
    }

    @Override // com.google.common.collect.i
    @Deprecated
    public V remove(Object rowKey, Object columnKey) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.b1
    public Map<C, V> row(R rowKey) {
        com.google.common.base.l.r(rowKey);
        Integer num = this.rowKeyToIndex.get(rowKey);
        return num == null ? Collections.emptyMap() : new g(num.intValue());
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // com.google.common.collect.b1
    public Map<R, Map<C, V>> rowMap() {
        ArrayTable<R, C, V>.h hVar = this.rowMap;
        if (hVar != null) {
            return hVar;
        }
        ArrayTable<R, C, V>.h hVar2 = new h(this, null);
        this.rowMap = hVar2;
        return hVar2;
    }

    public V set(int rowIndex, int columnIndex, V value) {
        com.google.common.base.l.p(rowIndex, this.rowList.size());
        com.google.common.base.l.p(columnIndex, this.columnList.size());
        V[] vArr = this.array[rowIndex];
        V v11 = vArr[columnIndex];
        vArr[columnIndex] = value;
        return v11;
    }

    @Override // com.google.common.collect.b1
    public int size() {
        return this.rowList.size() * this.columnList.size();
    }

    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.rowList.size(), this.columnList.size()));
        for (int i11 = 0; i11 < this.rowList.size(); i11++) {
            V[] vArr2 = this.array[i11];
            System.arraycopy(vArr2, 0, vArr[i11], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.i
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.i
    Iterator<V> valuesIterator() {
        return new c(size());
    }

    public static <R, C, V> ArrayTable<R, C, V> create(b1<R, C, ? extends V> table) {
        return table instanceof ArrayTable ? new ArrayTable<>((ArrayTable) table) : new ArrayTable<>(table);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ArrayTable(b1<R, C, ? extends V> table) {
        this(table.rowKeySet(), table.columnKeySet());
        putAll(table);
    }

    private ArrayTable(ArrayTable<R, C, V> arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableList.size(), immutableList2.size()));
        this.array = vArr;
        for (int i11 = 0; i11 < this.rowList.size(); i11++) {
            V[] vArr2 = arrayTable.array[i11];
            System.arraycopy(vArr2, 0, vArr[i11], 0, vArr2.length);
        }
    }
}
