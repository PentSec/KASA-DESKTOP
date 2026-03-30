package zg0;

import java.util.Iterator;

/* JADX INFO: compiled from: MapIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public interface p<K, V> extends Iterator<K> {
    V getValue();

    @Override // java.util.Iterator
    boolean hasNext();

    @Override // java.util.Iterator
    K next();

    @Override // java.util.Iterator
    void remove();
}
