package ah0;

import java.util.Iterator;

/* JADX INFO: compiled from: LazyIteratorChain.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class n<E> implements Iterator<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f461a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f462b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator<? extends E> f463c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Iterator<? extends E> f464d = null;

    private void b() {
        int i11 = this.f461a;
        if (i11 == 0) {
            int i12 = i11 + 1;
            this.f461a = i12;
            Iterator<? extends E> itA = a(i12);
            this.f463c = itA;
            if (itA == null) {
                this.f463c = f.a();
                this.f462b = true;
            }
            this.f464d = this.f463c;
        }
        while (!this.f463c.hasNext() && !this.f462b) {
            int i13 = this.f461a + 1;
            this.f461a = i13;
            Iterator<? extends E> itA2 = a(i13);
            if (itA2 != null) {
                this.f463c = itA2;
            } else {
                this.f462b = true;
            }
        }
    }

    protected abstract Iterator<? extends E> a(int i11);

    @Override // java.util.Iterator
    public boolean hasNext() {
        b();
        Iterator<? extends E> it = this.f463c;
        this.f464d = it;
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public E next() {
        b();
        Iterator<? extends E> it = this.f463c;
        this.f464d = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (this.f463c == null) {
            b();
        }
        this.f464d.remove();
    }
}
