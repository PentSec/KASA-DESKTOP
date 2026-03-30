package zg0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MultiValuedMap.java */
/* JADX INFO: loaded from: classes8.dex */
public interface s<K, V> {
    Map<K, Collection<V>> asMap();

    void clear();

    boolean containsKey(Object obj);

    boolean containsMapping(Object obj, Object obj2);

    boolean containsValue(Object obj);

    Collection<Map.Entry<K, V>> entries();

    Collection<V> get(K k11);

    boolean isEmpty();

    Set<K> keySet();

    r<K> keys();

    p<K, V> mapIterator();

    boolean put(K k11, V v11);

    boolean putAll(K k11, Iterable<? extends V> iterable);

    boolean putAll(Map<? extends K, ? extends V> map);

    boolean putAll(s<? extends K, ? extends V> sVar);

    Collection<V> remove(Object obj);

    boolean removeMapping(Object obj, Object obj2);

    int size();

    Collection<V> values();
}
