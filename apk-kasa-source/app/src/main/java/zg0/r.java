package zg0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MultiSet.java */
/* JADX INFO: loaded from: classes8.dex */
public interface r<E> extends Collection<E> {

    /* JADX INFO: compiled from: MultiSet.java */
    public interface a<E> {
        int getCount();

        E getElement();
    }

    int add(E e11, int i11);

    Set<a<E>> entrySet();

    boolean equals(Object obj);

    int getCount(Object obj);

    int hashCode();

    Iterator<E> iterator();

    int remove(Object obj, int i11);

    int setCount(E e11, int i11);

    int size();

    Set<E> uniqueSet();
}
