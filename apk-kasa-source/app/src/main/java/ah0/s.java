package ah0;

import java.util.ListIterator;
import zg0.g0;

/* JADX INFO: compiled from: UnmodifiableListIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public final class s<E> implements ListIterator<E>, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ListIterator<? extends E> f477a;

    private s(ListIterator<? extends E> listIterator) {
        this.f477a = listIterator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> ListIterator<E> a(ListIterator<? extends E> listIterator) {
        if (listIterator != 0) {
            return listIterator instanceof g0 ? listIterator : new s(listIterator);
        }
        throw new NullPointerException("ListIterator must not be null");
    }

    @Override // java.util.ListIterator
    public void add(E e11) {
        throw new UnsupportedOperationException("add() is not supported");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f477a.hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f477a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public E next() {
        return this.f477a.next();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f477a.nextIndex();
    }

    @Override // java.util.ListIterator
    public E previous() {
        return this.f477a.previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f477a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is not supported");
    }

    @Override // java.util.ListIterator
    public void set(E e11) {
        throw new UnsupportedOperationException("set() is not supported");
    }
}
