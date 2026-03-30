package zg0;

import java.util.Iterator;

/* JADX INFO: compiled from: FluentIterable.java */
/* JADX INFO: loaded from: classes8.dex */
public class i<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<E> f93846a;

    i() {
        this.f93846a = this;
    }

    public static <T> i<T> a(Iterable<T> iterable) {
        l.a(iterable);
        return iterable instanceof i ? (i) iterable : new i<>(iterable);
    }

    public <O> i<O> b(d0<? super E, ? extends O> d0Var) {
        return a(l.e(this.f93846a, d0Var));
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f93846a.iterator();
    }

    public String toString() {
        return l.d(this.f93846a);
    }

    private i(Iterable<E> iterable) {
        this.f93846a = iterable;
    }
}
