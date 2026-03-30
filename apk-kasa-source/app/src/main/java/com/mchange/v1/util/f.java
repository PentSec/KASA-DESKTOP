package com.mchange.v1.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: WrapperIterator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements Iterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Object f9802e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Iterator f9803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f9804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f9805c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Object f9806d = f9802e;

    public f(Iterator it, boolean z11) {
        this.f9803a = it;
        this.f9804b = z11;
    }

    private void a() {
        if (this.f9806d == f9802e) {
            while (this.f9803a.hasNext() && this.f9806d == f9802e) {
                this.f9806d = b(this.f9803a.next());
            }
        }
    }

    protected abstract Object b(Object obj);

    @Override // java.util.Iterator
    public boolean hasNext() {
        a();
        return this.f9806d != f9802e;
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        Object obj = this.f9806d;
        Object obj2 = f9802e;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f9805c = obj;
        this.f9806d = obj2;
        c.a(obj != obj2);
        return this.f9805c;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f9804b) {
            throw new UnsupportedOperationException();
        }
        Object obj = this.f9806d;
        Object obj2 = f9802e;
        if (obj == obj2) {
            if (this.f9805c == obj2) {
                throw new NoSuchElementException();
            }
            this.f9803a.remove();
        } else {
            throw new UnsupportedOperationException(getClass().getName() + " cannot support remove after hasNext() has been called!");
        }
    }
}
