package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Iterables.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class a<T> extends q<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f7803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.m f7804c;

        a(final Iterable val$unfiltered, final com.google.common.base.m val$retainIfTrue) {
            this.f7803b = val$unfiltered;
            this.f7804c = val$retainIfTrue;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.k(this.f7803b.iterator(), this.f7804c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class b<T> extends q<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f7805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.e f7806c;

        b(final Iterable val$fromIterable, final com.google.common.base.e val$function) {
            this.f7805b = val$fromIterable;
            this.f7806c = val$function;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.x(this.f7805b.iterator(), this.f7806c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.java */
    class c<T> extends q<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f7807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f7808c;

        /* JADX INFO: compiled from: Iterables.java */
        class a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f7809a = true;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f7810b;

            a(final c this$0, final Iterator val$iterator) {
                this.f7810b = val$iterator;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7810b.hasNext();
            }

            @Override // java.util.Iterator
            public T next() {
                T t11 = (T) this.f7810b.next();
                this.f7809a = false;
                return t11;
            }

            @Override // java.util.Iterator
            public void remove() {
                l.e(!this.f7809a);
                this.f7810b.remove();
            }
        }

        c(final Iterable val$iterable, final int val$numberToSkip) {
            this.f7807b = val$iterable;
            this.f7808c = val$numberToSkip;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.f7807b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.f7808c), list.size()).iterator();
            }
            Iterator<T> it = iterable.iterator();
            Iterators.b(it, this.f7808c);
            return new a(this, it);
        }
    }

    public static <T> boolean a(Collection<T> addTo, Iterable<? extends T> elementsToAdd) {
        return elementsToAdd instanceof Collection ? addTo.addAll((Collection) elementsToAdd) : Iterators.a(addTo, ((Iterable) com.google.common.base.l.r(elementsToAdd)).iterator());
    }

    private static <E> Collection<E> b(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.k(iterable.iterator());
    }

    public static <T> Iterable<T> c(Iterable<? extends T> a11, Iterable<? extends T> b11) {
        return q.a(a11, b11);
    }

    public static <T> Iterable<T> d(final Iterable<T> unfiltered, final com.google.common.base.m<? super T> retainIfTrue) {
        com.google.common.base.l.r(unfiltered);
        com.google.common.base.l.r(retainIfTrue);
        return new a(unfiltered, retainIfTrue);
    }

    public static <T> T e(Iterable<? extends T> iterable, T t11) {
        return (T) Iterators.n(iterable.iterator(), t11);
    }

    public static <T> T f(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) Iterators.l(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) h(list);
    }

    public static <T> T g(Iterable<? extends T> iterable, T t11) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t11;
            }
            if (iterable instanceof List) {
                return (T) h(Lists.b(iterable));
            }
        }
        return (T) Iterators.m(iterable.iterator(), t11);
    }

    private static <T> T h(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> T i(Iterable<T> iterable) {
        return (T) Iterators.o(iterable.iterator());
    }

    public static boolean j(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    public static <T> Iterable<T> k(final Iterable<T> iterable, final int numberToSkip) {
        com.google.common.base.l.r(iterable);
        com.google.common.base.l.e(numberToSkip >= 0, "number to skip cannot be negative");
        return new c(iterable, numberToSkip);
    }

    static Object[] l(Iterable<?> iterable) {
        return b(iterable).toArray();
    }

    static <T> T[] m(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) b(iterable).toArray(tArr);
    }

    public static String n(Iterable<?> iterable) {
        return Iterators.w(iterable.iterator());
    }

    public static <F, T> Iterable<T> o(final Iterable<F> fromIterable, final com.google.common.base.e<? super F, ? extends T> function) {
        com.google.common.base.l.r(fromIterable);
        com.google.common.base.l.r(function);
        return new b(fromIterable, function);
    }
}
