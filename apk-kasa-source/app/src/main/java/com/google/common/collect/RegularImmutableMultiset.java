package com.google.common.collect;

import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.j0;
import com.google.common.primitives.Ints;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    static final RegularImmutableMultiset<Object> EMPTY = new RegularImmutableMultiset<>(m0.b());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f7683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableSet<E> f7684b;
    final transient m0<E> contents;

    private final class ElementSet extends IndexedImmutableSet<E> {
        private ElementSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return RegularImmutableMultiset.this.contains(object);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        E get(int index) {
            return RegularImmutableMultiset.this.contents.i(index);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.contents.C();
        }
    }

    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        SerializedForm(j0<? extends Object> multiset) {
            int size = multiset.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i11 = 0;
            for (j0.a<? extends Object> aVar : multiset.entrySet()) {
                this.elements[i11] = aVar.getElement();
                this.counts[i11] = aVar.getCount();
                i11++;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object readResolve() {
            ImmutableMultiset.b bVar = new ImmutableMultiset.b(this.elements.length);
            int i11 = 0;
            while (true) {
                Object[] objArr = this.elements;
                if (i11 >= objArr.length) {
                    return bVar.k();
                }
                bVar.j(objArr[i11], this.counts[i11]);
                i11++;
            }
        }
    }

    RegularImmutableMultiset(m0<E> contents) {
        this.contents = contents;
        long jK = 0;
        for (int i11 = 0; i11 < contents.C(); i11++) {
            jK += (long) contents.k(i11);
        }
        this.f7683a = Ints.k(jK);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public int count(Object element) {
        return this.contents.f(element);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    j0.a<E> getEntry(int index) {
        return this.contents.g(index);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public int size() {
        return this.f7683a;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(this);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.f7684b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet();
        this.f7684b = elementSet;
        return elementSet;
    }
}
