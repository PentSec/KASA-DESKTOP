package com.google.common.collect;

import com.google.common.collect.RegularImmutableMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    static final RegularImmutableBiMap<Object, Object> EMPTY = new RegularImmutableBiMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient Object f7667a;
    final transient Object[] alternatingKeysAndValues;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f7668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f7669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient RegularImmutableBiMap<V, K> f7670d;

    /* JADX WARN: Multi-variable type inference failed */
    private RegularImmutableBiMap() {
        this.f7667a = null;
        this.alternatingKeysAndValues = new Object[0];
        this.f7668b = 0;
        this.f7669c = 0;
        this.f7670d = this;
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new RegularImmutableMap.EntrySet(this, this.alternatingKeysAndValues, this.f7668b, this.f7669c);
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<K> createKeySet() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, this.f7668b, this.f7669c));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v11 = (V) RegularImmutableMap.get(this.f7667a, this.alternatingKeysAndValues, this.f7669c, this.f7668b, obj);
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
        return this.f7669c;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.k
    public ImmutableBiMap<V, K> inverse() {
        return this.f7670d;
    }

    RegularImmutableBiMap(Object[] alternatingKeysAndValues, int size) {
        this.alternatingKeysAndValues = alternatingKeysAndValues;
        this.f7669c = size;
        this.f7668b = 0;
        int iChooseTableSize = size >= 2 ? ImmutableSet.chooseTableSize(size) : 0;
        this.f7667a = RegularImmutableMap.createHashTableOrThrow(alternatingKeysAndValues, size, iChooseTableSize, 0);
        this.f7670d = new RegularImmutableBiMap<>(RegularImmutableMap.createHashTableOrThrow(alternatingKeysAndValues, size, iChooseTableSize, 1), alternatingKeysAndValues, size, this);
    }

    private RegularImmutableBiMap(Object valueHashTable, Object[] alternatingKeysAndValues, int size, RegularImmutableBiMap<V, K> inverse) {
        this.f7667a = valueHashTable;
        this.alternatingKeysAndValues = alternatingKeysAndValues;
        this.f7668b = 1;
        this.f7669c = size;
        this.f7670d = inverse;
    }
}
