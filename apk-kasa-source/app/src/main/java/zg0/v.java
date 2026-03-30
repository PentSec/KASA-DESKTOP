package zg0;

/* JADX INFO: compiled from: OrderedMap.java */
/* JADX INFO: loaded from: classes8.dex */
public interface v<K, V> extends k<K, V> {
    K firstKey();

    K lastKey();

    @Override // zg0.j
    w<K, V> mapIterator();

    K nextKey(K k11);

    K previousKey(K k11);
}
