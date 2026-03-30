package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    class a implements Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f7117a;

        /* JADX INFO: renamed from: com.google.common.base.Optional$a$a, reason: collision with other inner class name */
        class C0146a extends AbstractIterator<T> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Iterator<? extends Optional<? extends T>> f7118c;

            C0146a() {
                this.f7118c = (Iterator) l.r(a.this.f7117a.iterator());
            }

            @Override // com.google.common.base.AbstractIterator
            protected T a() {
                while (this.f7118c.hasNext()) {
                    Optional<? extends T> next = this.f7118c.next();
                    if (next.isPresent()) {
                        return next.get();
                    }
                }
                return b();
            }
        }

        a(final Iterable val$optionals) {
            this.f7117a = val$optionals;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C0146a();
        }
    }

    Optional() {
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T nullableReference) {
        return nullableReference == null ? absent() : new Present(nullableReference);
    }

    public static <T> Optional<T> of(T reference) {
        return new Present(l.r(reference));
    }

    public static <T> Iterable<T> presentInstances(final Iterable<? extends Optional<? extends T>> optionals) {
        l.r(optionals);
        return new a(optionals);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object object);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> secondChoice);

    public abstract T or(q<? extends T> supplier);

    public abstract T or(T defaultValue);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(e<? super T, V> function);
}
