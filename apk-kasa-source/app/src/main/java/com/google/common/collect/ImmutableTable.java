package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Tables;
import com.google.common.collect.b1;
import com.tplinkra.common.listing.ColumnFilter;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableTable<R, C, V> extends i<R, C, V> implements Serializable {

    static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        private SerializedForm(Object[] rowKeys, Object[] columnKeys, Object[] cellValues, int[] cellRowIndices, int[] cellColumnIndices) {
            this.rowKeys = rowKeys;
            this.columnKeys = columnKeys;
            this.cellValues = cellValues;
            this.cellRowIndices = cellRowIndices;
            this.cellColumnIndices = cellColumnIndices;
        }

        static SerializedForm create(ImmutableTable<?, ?, ?> table, int[] cellRowIndices, int[] cellColumnIndices) {
            return new SerializedForm(table.rowKeySet().toArray(), table.columnKeySet().toArray(), table.values().toArray(), cellRowIndices, cellColumnIndices);
        }

        Object readResolve() {
            Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return ImmutableTable.of();
            }
            int i11 = 0;
            if (objArr.length == 1) {
                return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            ImmutableList.a aVar = new ImmutableList.a(objArr.length);
            while (true) {
                Object[] objArr2 = this.cellValues;
                if (i11 >= objArr2.length) {
                    return RegularImmutableTable.forOrderedComponents(aVar.k(), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
                }
                aVar.a(ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[i11]], this.columnKeys[this.cellColumnIndices[i11]], objArr2[i11]));
                i11++;
            }
        }
    }

    public static final class a<R, C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<b1.a<R, C, V>> f7509a = Lists.i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Comparator<? super R> f7510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Comparator<? super C> f7511c;

        public ImmutableTable<R, C, V> a() {
            return b();
        }

        public ImmutableTable<R, C, V> b() {
            int size = this.f7509a.size();
            return size != 0 ? size != 1 ? RegularImmutableTable.forCells(this.f7509a, this.f7510b, this.f7511c) : new SingletonImmutableTable((b1.a) e0.i(this.f7509a)) : ImmutableTable.of();
        }

        public a<R, C, V> c(b1.a<? extends R, ? extends C, ? extends V> cell) {
            if (cell instanceof Tables.ImmutableCell) {
                com.google.common.base.l.s(cell.getRowKey(), "row");
                com.google.common.base.l.s(cell.getColumnKey(), ColumnFilter.FILTER_TYPE);
                com.google.common.base.l.s(cell.getValue(), "value");
                this.f7509a.add(cell);
            } else {
                d(cell.getRowKey(), cell.getColumnKey(), cell.getValue());
            }
            return this;
        }

        public a<R, C, V> d(R rowKey, C columnKey, V value) {
            this.f7509a.add(ImmutableTable.cellOf(rowKey, columnKey, value));
            return this;
        }
    }

    ImmutableTable() {
    }

    public static <R, C, V> a<R, C, V> builder() {
        return new a<>();
    }

    static <R, C, V> b1.a<R, C, V> cellOf(R rowKey, C columnKey, V value) {
        return Tables.b(com.google.common.base.l.s(rowKey, "rowKey"), com.google.common.base.l.s(columnKey, "columnKey"), com.google.common.base.l.s(value, "value"));
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(b1<? extends R, ? extends C, ? extends V> table) {
        return table instanceof ImmutableTable ? (ImmutableTable) table : copyOf(table.cellSet());
    }

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return (ImmutableTable<R, C, V>) SparseImmutableTable.EMPTY;
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.i
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.b1
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    @Override // com.google.common.collect.i
    public boolean contains(Object rowKey, Object columnKey) {
        return get(rowKey, columnKey) != null;
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean containsColumn(Object columnKey) {
        return super.containsColumn(columnKey);
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean containsRow(Object rowKey) {
        return super.containsRow(rowKey);
    }

    @Override // com.google.common.collect.i
    public boolean containsValue(Object value) {
        return values().contains(value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public abstract ImmutableSet<b1.a<R, C, V>> createCellSet();

    abstract SerializedForm createSerializedForm();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public abstract ImmutableCollection<V> createValues();

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ Object get(Object rowKey, Object columnKey) {
        return super.get(rowKey, columnKey);
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.i
    @Deprecated
    public final V put(R rowKey, C columnKey, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i
    @Deprecated
    public final void putAll(b1<? extends R, ? extends C, ? extends V> table) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i
    @Deprecated
    public final V remove(Object rowKey, Object columnKey) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.b1
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // com.google.common.collect.b1
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.i
    final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    final Object writeReplace() {
        return createSerializedForm();
    }

    public static <R, C, V> ImmutableTable<R, C, V> of(R rowKey, C columnKey, V value) {
        return new SingletonImmutableTable(rowKey, columnKey, value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public final g1<b1.a<R, C, V>> cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public ImmutableSet<b1.a<R, C, V>> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    @Override // 
    /* JADX INFO: renamed from: column */
    public ImmutableMap<R, V> mo42column(C columnKey) {
        com.google.common.base.l.s(columnKey, "columnKey");
        return (ImmutableMap) com.google.common.base.g.a((ImmutableMap) columnMap().get(columnKey), ImmutableMap.of());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.b1
    public ImmutableMap<C, V> row(R rowKey) {
        com.google.common.base.l.s(rowKey, "rowKey");
        return (ImmutableMap) com.google.common.base.g.a((ImmutableMap) rowMap().get(rowKey), ImmutableMap.of());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.i
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends b1.a<? extends R, ? extends C, ? extends V>> cells) {
        a aVarBuilder = builder();
        Iterator<? extends b1.a<? extends R, ? extends C, ? extends V>> it = cells.iterator();
        while (it.hasNext()) {
            aVarBuilder.c(it.next());
        }
        return aVarBuilder.a();
    }
}
