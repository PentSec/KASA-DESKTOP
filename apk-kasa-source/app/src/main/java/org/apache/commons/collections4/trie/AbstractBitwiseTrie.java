package org.apache.commons.collections4.trie;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Map;
import java.util.SortedMap;
import zg0.f0;
import zg0.p;
import zg0.w;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractBitwiseTrie<K, V> extends AbstractMap<K, V> implements f0<K, V>, Serializable {
    private static final long serialVersionUID = 5826987063535505652L;
    private final KeyAnalyzer<? super K> keyAnalyzer;

    protected AbstractBitwiseTrie(KeyAnalyzer<? super K> keyAnalyzer) {
        if (keyAnalyzer == null) {
            throw new NullPointerException("keyAnalyzer");
        }
        this.keyAnalyzer = keyAnalyzer;
    }

    static boolean compare(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    final int bitIndex(K k11, K k12) {
        return this.keyAnalyzer.bitIndex(k11, 0, lengthInBits(k11), k12, 0, lengthInBits(k12));
    }

    final int bitsPerElement() {
        return this.keyAnalyzer.bitsPerElement();
    }

    final boolean compareKeys(K k11, K k12) {
        return k11 == null ? k12 == null : k12 != null && this.keyAnalyzer.compare(k11, k12) == 0;
    }

    protected KeyAnalyzer<? super K> getKeyAnalyzer() {
        return this.keyAnalyzer;
    }

    final boolean isBitSet(K k11, int i11, int i12) {
        if (k11 == null) {
            return false;
        }
        return this.keyAnalyzer.isBitSet(k11, i11, i12);
    }

    final int lengthInBits(K k11) {
        if (k11 == null) {
            return 0;
        }
        return this.keyAnalyzer.lengthInBits(k11);
    }

    @Override // zg0.v, zg0.j
    public /* bridge */ /* synthetic */ p mapIterator() {
        return super.mapIterator();
    }

    @Override // zg0.v, zg0.j
    public abstract /* synthetic */ w<K, V> mapIterator();

    @Override // zg0.v
    public abstract /* synthetic */ K nextKey(K k11);

    @Override // zg0.f0
    public abstract /* synthetic */ SortedMap<K, V> prefixMap(K k11);

    @Override // zg0.v
    public abstract /* synthetic */ K previousKey(K k11);

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Trie[");
        sb2.append(size());
        sb2.append("]={\n");
        for (Map.Entry<K, V> entry : entrySet()) {
            sb2.append("  ");
            sb2.append(entry);
            sb2.append("\n");
        }
        sb2.append("}\n");
        return sb2.toString();
    }

    static abstract class BasicEntry<K, V> implements Map.Entry<K, V>, Serializable {
        private static final long serialVersionUID = -944364551314110330L;
        protected K key;
        protected V value;

        public BasicEntry(K k11) {
            this.key = k11;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return AbstractBitwiseTrie.compare(this.key, entry.getKey()) && AbstractBitwiseTrie.compare(this.value, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
        }

        public V setKeyValue(K k11, V v11) {
            this.key = k11;
            return setValue(v11);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.value;
            this.value = v11;
            return v12;
        }

        public String toString() {
            return this.key + "=" + this.value;
        }

        public BasicEntry(K k11, V v11) {
            this.key = k11;
            this.value = v11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    final K castKey(Object obj) {
        return obj;
    }
}
