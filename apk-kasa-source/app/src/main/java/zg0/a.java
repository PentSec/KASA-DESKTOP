package zg0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Bag.java */
/* JADX INFO: loaded from: classes8.dex */
public interface a<E> extends Collection<E> {
    boolean add(E e11, int i11);

    int getCount(Object obj);

    Iterator<E> iterator();

    boolean remove(Object obj, int i11);

    boolean removeAll(Collection<?> collection);

    boolean retainAll(Collection<?> collection);

    @Override // java.util.Collection
    int size();

    Set<E> uniqueSet();
}
