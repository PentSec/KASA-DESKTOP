package org.apache.commons.collections4.list;

import java.util.List;
import zg0.h;

/* JADX INFO: loaded from: classes8.dex */
public class LazyList<E> extends AbstractSerializableListDecorator<E> {
    private static final long serialVersionUID = -1708388017160694542L;
    private final h<? extends E> factory;

    protected LazyList(List<E> list, h<? extends E> hVar) {
        super(list);
        if (hVar == null) {
            throw new IllegalArgumentException("Factory must not be null");
        }
        this.factory = hVar;
    }

    public static <E> LazyList<E> lazyList(List<E> list, h<? extends E> hVar) {
        return new LazyList<>(list, hVar);
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public E get(int i11) {
        int size = decorated().size();
        if (i11 < size) {
            E e11 = decorated().get(i11);
            if (e11 != null) {
                return e11;
            }
            E eCreate = this.factory.create();
            decorated().set(i11, eCreate);
            return eCreate;
        }
        while (size < i11) {
            decorated().add(null);
            size++;
        }
        E eCreate2 = this.factory.create();
        decorated().add(eCreate2);
        return eCreate2;
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public List<E> subList(int i11, int i12) {
        return new LazyList(decorated().subList(i11, i12), this.factory);
    }
}
