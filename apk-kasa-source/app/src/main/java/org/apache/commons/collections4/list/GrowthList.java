package org.apache.commons.collections4.list;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GrowthList<E> extends AbstractSerializableListDecorator<E> {
    private static final long serialVersionUID = -3620001881672L;

    public GrowthList() {
        super(new ArrayList());
    }

    public static <E> GrowthList<E> growthList(List<E> list) {
        return new GrowthList<>(list);
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public void add(int i11, E e11) {
        int size = decorated().size();
        if (i11 > size) {
            decorated().addAll(Collections.nCopies(i11 - size, null));
        }
        decorated().add(i11, e11);
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public boolean addAll(int i11, Collection<? extends E> collection) {
        boolean z11;
        int size = decorated().size();
        if (i11 > size) {
            decorated().addAll(Collections.nCopies(i11 - size, null));
            z11 = true;
        } else {
            z11 = false;
        }
        return decorated().addAll(i11, collection) || z11;
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public E set(int i11, E e11) {
        int size = decorated().size();
        if (i11 >= size) {
            decorated().addAll(Collections.nCopies((i11 - size) + 1, null));
        }
        return decorated().set(i11, e11);
    }

    public GrowthList(int i11) {
        super(new ArrayList(i11));
    }

    protected GrowthList(List<E> list) {
        super(list);
    }
}
