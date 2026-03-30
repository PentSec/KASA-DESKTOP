package org.apache.commons.collections4.bag;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.SortedMap;
import java.util.TreeMap;
import org.apache.commons.collections4.bag.a;
import zg0.b0;

/* JADX INFO: loaded from: classes8.dex */
public class TreeBag<E> extends a<E> implements b0<E>, Serializable {
    private static final long serialVersionUID = -7740146511091606676L;

    public TreeBag() {
        super(new TreeMap());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        super.doReadObject(new TreeMap((Comparator) objectInputStream.readObject()), objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(comparator());
        super.doWriteObject(objectOutputStream);
    }

    @Override // org.apache.commons.collections4.bag.a, java.util.Collection
    public boolean add(E e11) {
        if (comparator() != null || (e11 instanceof Comparable)) {
            return super.add(e11);
        }
        e11.getClass();
        throw new IllegalArgumentException("Objects of type " + e11.getClass() + " cannot be added to a naturally ordered TreeBag as it does not implement Comparable");
    }

    @Override // zg0.b0
    public Comparator<? super E> comparator() {
        return getMap().comparator();
    }

    @Override // zg0.b0
    public E first() {
        return getMap().firstKey();
    }

    @Override // zg0.b0
    public E last() {
        return getMap().lastKey();
    }

    public TreeBag(Comparator<? super E> comparator) {
        super(new TreeMap(comparator));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.bag.a
    public SortedMap<E, a.b> getMap() {
        return (SortedMap) super.getMap();
    }

    public TreeBag(Collection<? extends E> collection) {
        this();
        addAll(collection);
    }
}
