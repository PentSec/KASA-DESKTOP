package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements k<K, V> {

    private static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        SerializedForm(ImmutableBiMap<K, V> bimap) {
            super(bimap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public a<K, V> makeBuilder(int size) {
            return new a<>(size);
        }
    }

    public static final class a<K, V> extends ImmutableMap.b<K, V> {
        public a() {
        }

        @Override // com.google.common.collect.ImmutableMap.b
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap<K, V> a() {
            return d();
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @Deprecated
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap<K, V> c() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // com.google.common.collect.ImmutableMap.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap<K, V> d() {
            int i11 = this.f7460c;
            if (i11 == 0) {
                return ImmutableBiMap.of();
            }
            if (this.f7458a != null) {
                if (this.f7461d) {
                    this.f7459b = Arrays.copyOf(this.f7459b, i11 * 2);
                }
                ImmutableMap.b.k(this.f7459b, this.f7460c, this.f7458a);
            }
            this.f7461d = true;
            return new RegularImmutableBiMap(this.f7459b, this.f7460c);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<K, V> g(K key, V value) {
            super.g(key, value);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<K, V> h(Map.Entry<? extends K, ? extends V> entry) {
            super.h(entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            super.i(entries);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a<K, V> j(Map<? extends K, ? extends V> map) {
            super.j(map);
            return this;
        }

        a(int size) {
            super(size);
        }
    }

    ImmutableBiMap() {
    }

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> a<K, V> builderWithExpectedSize(int expectedSize) {
        l.b(expectedSize, "expectedSize");
        return new a<>(expectedSize);
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if (map instanceof ImmutableBiMap) {
            ImmutableBiMap<K, V> immutableBiMap = (ImmutableBiMap) map;
            if (!immutableBiMap.isPartialView()) {
                return immutableBiMap;
            }
        }
        return copyOf((Iterable) map.entrySet());
    }

    public static <K, V> ImmutableBiMap<K, V> of() {
        return RegularImmutableBiMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entries) {
        return copyOf((Iterable) Arrays.asList(entries));
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Deprecated
    public final V forcePut(K key, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k
    public abstract ImmutableBiMap<V, K> inverse();

    @Override // com.google.common.collect.ImmutableMap
    Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12) {
        l.a(k12, v12);
        return new RegularImmutableBiMap(new Object[]{k12, v12}, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22) {
        l.a(k12, v12);
        l.a(k22, v22);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22}, 2);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return new a(entries instanceof Collection ? ((Collection) entries).size() : 4).i(entries).a();
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32}, 3);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42}, 4);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52}, 5);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62}, 6);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72}, 7);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        l.a(k82, v82);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82}, 8);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        l.a(k82, v82);
        l.a(k92, v92);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92}, 9);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92, K k102, V v102) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        l.a(k82, v82);
        l.a(k92, v92);
        l.a(k102, v102);
        return new RegularImmutableBiMap(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92, k102, v102}, 10);
    }
}
