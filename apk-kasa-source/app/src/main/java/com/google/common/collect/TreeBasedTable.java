package com.google.common.collect;

import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {
    private static final long serialVersionUID = 0;
    private final Comparator<? super C> columnComparator;

    private static class Factory<C, V> implements com.google.common.base.q<TreeMap<C, V>>, Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<? super C> comparator;

        Factory(Comparator<? super C> comparator) {
            this.comparator = comparator;
        }

        @Override // com.google.common.base.q
        public TreeMap<C, V> get() {
            return new TreeMap<>(this.comparator);
        }
    }

    class a extends AbstractIterator<C> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        C f7734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Iterator f7735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Comparator f7736e;

        a(final TreeBasedTable this$0, final Iterator val$merged, final Comparator val$comparator) {
            this.f7735d = val$merged;
            this.f7736e = val$comparator;
        }

        @Override // com.google.common.collect.AbstractIterator
        protected C a() {
            while (this.f7735d.hasNext()) {
                C c11 = (C) this.f7735d.next();
                C c12 = this.f7734c;
                if (!(c12 != null && this.f7736e.compare(c11, c12) == 0)) {
                    this.f7734c = c11;
                    return c11;
                }
            }
            this.f7734c = null;
            return b();
        }
    }

    private class b extends StandardTable<R, C, V>.g implements SortedMap<C, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final C f7737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final C f7738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        transient SortedMap<C, V> f7739f;

        b(final TreeBasedTable this$0, R rowKey) {
            this(rowKey, null, null);
        }

        @Override // com.google.common.collect.StandardTable.g
        void c() {
            j();
            SortedMap<C, V> sortedMap = this.f7739f;
            if (sortedMap == null || !sortedMap.isEmpty()) {
                return;
            }
            TreeBasedTable.this.backingMap.remove(this.f7723a);
            this.f7739f = null;
            this.f7724b = null;
        }

        @Override // java.util.SortedMap
        public Comparator<? super C> comparator() {
            return TreeBasedTable.this.columnComparator();
        }

        @Override // com.google.common.collect.StandardTable.g, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return i(key) && super.containsKey(key);
        }

        int f(Object a11, Object b11) {
            return comparator().compare(a11, b11);
        }

        @Override // java.util.SortedMap
        public C firstKey() {
            d();
            Map<C, V> map = this.f7724b;
            if (map != null) {
                return (C) ((SortedMap) map).firstKey();
            }
            throw new NoSuchElementException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.StandardTable.g
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SortedMap<C, V> b() {
            j();
            SortedMap<C, V> sortedMapTailMap = this.f7739f;
            if (sortedMapTailMap == null) {
                return null;
            }
            C c11 = this.f7737d;
            if (c11 != null) {
                sortedMapTailMap = sortedMapTailMap.tailMap(c11);
            }
            C c12 = this.f7738e;
            return c12 != null ? sortedMapTailMap.headMap(c12) : sortedMapTailMap;
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedSet<C> keySet() {
            return new Maps.n(this);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> headMap(C toKey) {
            com.google.common.base.l.d(i(com.google.common.base.l.r(toKey)));
            return new b(this.f7723a, this.f7737d, toKey);
        }

        boolean i(Object o11) {
            C c11;
            C c12;
            return o11 != null && ((c11 = this.f7737d) == null || f(c11, o11) <= 0) && ((c12 = this.f7738e) == null || f(c12, o11) > 0);
        }

        void j() {
            SortedMap<C, V> sortedMap = this.f7739f;
            if (sortedMap == null || (sortedMap.isEmpty() && TreeBasedTable.this.backingMap.containsKey(this.f7723a))) {
                this.f7739f = (SortedMap) TreeBasedTable.this.backingMap.get(this.f7723a);
            }
        }

        @Override // java.util.SortedMap
        public C lastKey() {
            d();
            Map<C, V> map = this.f7724b;
            if (map != null) {
                return (C) ((SortedMap) map).lastKey();
            }
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.StandardTable.g, java.util.AbstractMap, java.util.Map
        public V put(C c11, V v11) {
            com.google.common.base.l.d(i(com.google.common.base.l.r(c11)));
            return (V) super.put(c11, v11);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> subMap(C fromKey, C toKey) {
            com.google.common.base.l.d(i(com.google.common.base.l.r(fromKey)) && i(com.google.common.base.l.r(toKey)));
            return new b(this.f7723a, fromKey, toKey);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> tailMap(C fromKey) {
            com.google.common.base.l.d(i(com.google.common.base.l.r(fromKey)));
            return new b(this.f7723a, fromKey, this.f7738e);
        }

        b(R rowKey, C lowerBound, C upperBound) {
            super(rowKey);
            this.f7737d = lowerBound;
            this.f7738e = upperBound;
            com.google.common.base.l.d(lowerBound == null || upperBound == null || f(lowerBound, upperBound) <= 0);
        }
    }

    TreeBasedTable(Comparator<? super R> rowComparator, Comparator<? super C> columnComparator) {
        super(new TreeMap(rowComparator), new Factory(columnComparator));
        this.columnComparator = columnComparator;
    }

    public static <R extends Comparable, C extends Comparable, V> TreeBasedTable<R, C, V> create() {
        return new TreeBasedTable<>(Ordering.natural(), Ordering.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Iterator lambda$createColumnKeyIterator$0(Map map) {
        return map.keySet().iterator();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.b1
    public /* bridge */ /* synthetic */ Set cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable
    public /* bridge */ /* synthetic */ Map column(Object columnKey) {
        return super.column(columnKey);
    }

    @Deprecated
    public Comparator<? super C> columnComparator() {
        return this.columnComparator;
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.b1
    public /* bridge */ /* synthetic */ Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.b1
    public /* bridge */ /* synthetic */ Map columnMap() {
        return super.columnMap();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean contains(Object rowKey, Object columnKey) {
        return super.contains(rowKey, columnKey);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean containsColumn(Object columnKey) {
        return super.containsColumn(columnKey);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean containsRow(Object rowKey) {
        return super.containsRow(rowKey);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean containsValue(Object value) {
        return super.containsValue(value);
    }

    @Override // com.google.common.collect.StandardTable
    Iterator<C> createColumnKeyIterator() {
        Comparator<? super C> comparatorColumnComparator = columnComparator();
        return new a(this, Iterators.p(e0.o(this.backingMap.values(), new com.google.common.base.e() { // from class: com.google.common.collect.f1
            @Override // com.google.common.base.e
            public final Object apply(Object obj) {
                return TreeBasedTable.lambda$createColumnKeyIterator$0((Map) obj);
            }
        }), comparatorColumnComparator), comparatorColumnComparator);
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ Object get(Object rowKey, Object columnKey) {
        return super.get(rowKey, columnKey);
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ Object put(Object rowKey, Object columnKey, Object value) {
        return super.put(rowKey, columnKey, value);
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ void putAll(b1 table) {
        super.putAll(table);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ Object remove(Object rowKey, Object columnKey) {
        return super.remove(rowKey, columnKey);
    }

    @Deprecated
    public Comparator<? super R> rowComparator() {
        Comparator<? super R> comparator = rowKeySet().comparator();
        Objects.requireNonNull(comparator);
        return comparator;
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.b1
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(Comparator<? super R> rowComparator, Comparator<? super C> columnComparator) {
        com.google.common.base.l.r(rowComparator);
        com.google.common.base.l.r(columnComparator);
        return new TreeBasedTable<>(rowComparator, columnComparator);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.b1
    public SortedMap<C, V> row(R rowKey) {
        return new b(this, rowKey);
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.b1
    public SortedSet<R> rowKeySet() {
        return super.rowKeySet();
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.b1
    public SortedMap<R, Map<C, V>> rowMap() {
        return super.rowMap();
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(TreeBasedTable<R, C, ? extends V> table) {
        TreeBasedTable<R, C, V> treeBasedTable = new TreeBasedTable<>(table.rowComparator(), table.columnComparator());
        treeBasedTable.putAll(table);
        return treeBasedTable;
    }
}
