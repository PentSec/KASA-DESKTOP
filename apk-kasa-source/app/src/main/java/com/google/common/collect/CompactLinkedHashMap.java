package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private final boolean accessOrder;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int f7399i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int f7400k;
    transient long[] links;

    CompactLinkedHashMap() {
        this(3);
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int expectedSize) {
        return new CompactLinkedHashMap<>(expectedSize);
    }

    private int q(int entry) {
        return ((int) (r(entry) >>> 32)) - 1;
    }

    private long r(int i11) {
        return s()[i11];
    }

    private long[] s() {
        long[] jArr = this.links;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private void t(int i11, long value) {
        s()[i11] = value;
    }

    private void u(int entry, int pred) {
        t(entry, (r(entry) & 4294967295L) | (((long) (pred + 1)) << 32));
    }

    private void v(int pred, int succ) {
        if (pred == -2) {
            this.f7399i = succ;
        } else {
            w(pred, succ);
        }
        if (succ == -2) {
            this.f7400k = pred;
        } else {
            u(succ, pred);
        }
    }

    private void w(int entry, int succ) {
        t(entry, (r(entry) & (-4294967296L)) | (((long) (succ + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.CompactHashMap
    void accessEntry(int index) {
        if (this.accessOrder) {
            v(q(index), getSuccessor(index));
            v(this.f7400k, index);
            v(index, -2);
            incrementModCount();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // com.google.common.collect.CompactHashMap
    int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.links = new long[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.f7399i = -2;
        this.f7400k = -2;
        long[] jArr = this.links;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return mapConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashMap
    Map<K, V> createHashFloodingResistantDelegate(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f, this.accessOrder);
    }

    @Override // com.google.common.collect.CompactHashMap
    int firstEntryIndex() {
        return this.f7399i;
    }

    @Override // com.google.common.collect.CompactHashMap
    int getSuccessor(int entry) {
        return ((int) r(entry)) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    void init(int expectedSize) {
        super.init(expectedSize);
        this.f7399i = -2;
        this.f7400k = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    void insertEntry(int entryIndex, K key, V value, int hash, int mask) {
        super.insertEntry(entryIndex, key, value, hash, mask);
        v(this.f7400k, entryIndex);
        v(entryIndex, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    void moveLastEntry(int dstIndex, int mask) {
        int size = size() - 1;
        super.moveLastEntry(dstIndex, mask);
        v(q(dstIndex), getSuccessor(dstIndex));
        if (dstIndex < size) {
            v(q(size), dstIndex);
            v(dstIndex, getSuccessor(size));
        }
        t(size, 0L);
    }

    @Override // com.google.common.collect.CompactHashMap
    void resizeEntries(int newCapacity) {
        super.resizeEntries(newCapacity);
        this.links = Arrays.copyOf(s(), newCapacity);
    }

    CompactLinkedHashMap(int expectedSize) {
        this(expectedSize, false);
    }

    CompactLinkedHashMap(int expectedSize, boolean accessOrder) {
        super(expectedSize);
        this.accessOrder = accessOrder;
    }
}
