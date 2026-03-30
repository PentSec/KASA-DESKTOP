package zg0;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: IterableUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i f93847a = new b();

    /* JADX INFO: Add missing generic type declarations: [O] */
    /* JADX INFO: compiled from: IterableUtils.java */
    static class a<O> extends i<O> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f93848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d0 f93849c;

        a(Iterable iterable, d0 d0Var) {
            this.f93848b = iterable;
            this.f93849c = d0Var;
        }

        @Override // zg0.i, java.lang.Iterable
        public Iterator<O> iterator() {
            return m.e(this.f93848b.iterator(), this.f93849c);
        }
    }

    /* JADX INFO: compiled from: IterableUtils.java */
    static class b extends i<Object> {
        b() {
        }

        @Override // zg0.i, java.lang.Iterable
        public Iterator<Object> iterator() {
            return m.a();
        }
    }

    static void a(Iterable<?> iterable) {
        if (iterable == null) {
            throw new NullPointerException("Iterable must not be null.");
        }
    }

    private static <E> Iterator<E> b(Iterable<E> iterable) {
        return iterable != null ? iterable.iterator() : m.a();
    }

    public static int c(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : m.b(b(iterable));
    }

    public static <E> String d(Iterable<E> iterable) {
        return m.c(b(iterable));
    }

    public static <I, O> Iterable<O> e(Iterable<I> iterable, d0<? super I, ? extends O> d0Var) {
        a(iterable);
        if (d0Var != null) {
            return new a(iterable, d0Var);
        }
        throw new NullPointerException("Transformer must not be null.");
    }
}
