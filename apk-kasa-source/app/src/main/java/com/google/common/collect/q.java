package com.google.common.collect;

import com.google.common.base.Optional;
import java.util.Iterator;

/* JADX INFO: compiled from: FluentIterable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Optional<Iterable<E>> f7839a;

    /* JADX INFO: compiled from: FluentIterable.java */
    class a extends q<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f7840b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Iterable iterable, final Iterable val$iterable) {
            super(iterable);
            this.f7840b = val$iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.f7840b.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FluentIterable.java */
    class b<T> extends q<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable[] f7841b;

        /* JADX INFO: compiled from: FluentIterable.java */
        class a extends com.google.common.collect.a<Iterator<? extends T>> {
            a(int size) {
                super(size);
            }

            @Override // com.google.common.collect.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator<? extends T> a(int i11) {
                return b.this.f7841b[i11].iterator();
            }
        }

        b(final Iterable[] val$inputs) {
            this.f7841b = val$inputs;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.e(new a(this.f7841b.length));
        }
    }

    protected q() {
        this.f7839a = Optional.absent();
    }

    public static <T> q<T> a(Iterable<? extends T> a11, Iterable<? extends T> b11) {
        return b(a11, b11);
    }

    private static <T> q<T> b(final Iterable<? extends T>... inputs) {
        for (Iterable<? extends T> iterable : inputs) {
            com.google.common.base.l.r(iterable);
        }
        return new b(inputs);
    }

    public static <E> q<E> e(final Iterable<E> iterable) {
        return iterable instanceof q ? (q) iterable : new a(iterable, iterable);
    }

    private Iterable<E> f() {
        return this.f7839a.or(this);
    }

    public final q<E> c(com.google.common.base.m<? super E> predicate) {
        return e(e0.d(f(), predicate));
    }

    public final ImmutableSet<E> g() {
        return ImmutableSet.copyOf(f());
    }

    public String toString() {
        return e0.n(f());
    }

    q(Iterable<E> iterable) {
        this.f7839a = Optional.of(iterable);
    }
}
