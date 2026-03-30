package ah0;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import zg0.z;

/* JADX INFO: compiled from: ListIteratorWrapper.java */
/* JADX INFO: loaded from: classes8.dex */
public class o<E> implements z<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends E> f465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<E> f466b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f467c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f468d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f469e;

    public o(Iterator<? extends E> it) {
        if (it == null) {
            throw new NullPointerException("Iterator must not be null");
        }
        this.f465a = it;
    }

    @Override // java.util.ListIterator
    public void add(E e11) throws UnsupportedOperationException {
        Iterator<? extends E> it = this.f465a;
        if (!(it instanceof ListIterator)) {
            throw new UnsupportedOperationException("ListIteratorWrapper does not support optional operations of ListIterator.");
        }
        ((ListIterator) it).add(e11);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        if (this.f467c == this.f468d || (this.f465a instanceof ListIterator)) {
            return this.f465a.hasNext();
        }
        return true;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        Iterator<? extends E> it = this.f465a;
        return it instanceof ListIterator ? ((ListIterator) it).hasPrevious() : this.f467c > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public E next() throws NoSuchElementException {
        Iterator<? extends E> it = this.f465a;
        if (it instanceof ListIterator) {
            return it.next();
        }
        int i11 = this.f467c;
        if (i11 < this.f468d) {
            int i12 = i11 + 1;
            this.f467c = i12;
            return this.f466b.get(i12 - 1);
        }
        E next = it.next();
        this.f466b.add(next);
        this.f467c++;
        this.f468d++;
        this.f469e = true;
        return next;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        Iterator<? extends E> it = this.f465a;
        return it instanceof ListIterator ? ((ListIterator) it).nextIndex() : this.f467c;
    }

    @Override // java.util.ListIterator
    public E previous() throws NoSuchElementException {
        Iterator<? extends E> it = this.f465a;
        if (it instanceof ListIterator) {
            return (E) ((ListIterator) it).previous();
        }
        int i11 = this.f467c;
        if (i11 == 0) {
            throw new NoSuchElementException();
        }
        this.f469e = this.f468d == i11;
        List<E> list = this.f466b;
        int i12 = i11 - 1;
        this.f467c = i12;
        return list.get(i12);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        Iterator<? extends E> it = this.f465a;
        return it instanceof ListIterator ? ((ListIterator) it).previousIndex() : this.f467c - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        Iterator<? extends E> it = this.f465a;
        if (it instanceof ListIterator) {
            it.remove();
            return;
        }
        int i11 = this.f467c;
        int i12 = this.f468d;
        int i13 = i11 == i12 ? i11 - 1 : i11;
        if (!this.f469e || i12 - i11 > 1) {
            throw new IllegalStateException(MessageFormat.format("Cannot remove element at index {0}.", Integer.valueOf(i13)));
        }
        it.remove();
        this.f466b.remove(i13);
        this.f467c = i13;
        this.f468d--;
        this.f469e = false;
    }

    @Override // java.util.ListIterator
    public void set(E e11) throws UnsupportedOperationException {
        Iterator<? extends E> it = this.f465a;
        if (!(it instanceof ListIterator)) {
            throw new UnsupportedOperationException("ListIteratorWrapper does not support optional operations of ListIterator.");
        }
        ((ListIterator) it).set(e11);
    }
}
