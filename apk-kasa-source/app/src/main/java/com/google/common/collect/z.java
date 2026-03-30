package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingSet.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z<E> extends r<E> implements Set<E> {
    protected z() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.r, com.google.common.collect.x
    public abstract Set<E> delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        return object == this || delegate().equals(object);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    protected boolean standardEquals(Object object) {
        return Sets.a(this, object);
    }

    protected int standardHashCode() {
        return Sets.b(this);
    }

    @Override // com.google.common.collect.r
    protected boolean standardRemoveAll(Collection<?> collection) {
        return Sets.h(this, (Collection) com.google.common.base.l.r(collection));
    }
}
