package ah0;

import java.util.ListIterator;

/* JADX INFO: compiled from: AbstractListIteratorDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public class d<E> implements ListIterator<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ListIterator<E> f443a;

    public d(ListIterator<E> listIterator) {
        if (listIterator == null) {
            throw new NullPointerException("ListIterator must not be null");
        }
        this.f443a = listIterator;
    }

    protected ListIterator<E> a() {
        return this.f443a;
    }

    @Override // java.util.ListIterator
    public void add(E e11) {
        this.f443a.add(e11);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f443a.hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f443a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public E next() {
        return this.f443a.next();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f443a.nextIndex();
    }

    @Override // java.util.ListIterator
    public E previous() {
        return this.f443a.previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f443a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        this.f443a.remove();
    }

    @Override // java.util.ListIterator
    public void set(E e11) {
        this.f443a.set(e11);
    }
}
