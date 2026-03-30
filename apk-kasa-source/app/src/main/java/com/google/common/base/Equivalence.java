package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Equivalence<T> {

    static final class Equals extends Equivalence<Object> implements Serializable {
        static final Equals INSTANCE = new Equals();
        private static final long serialVersionUID = 1;

        Equals() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(Object a11, Object b11) {
            return a11.equals(b11);
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(Object o11) {
            return o11.hashCode();
        }
    }

    private static final class EquivalentToPredicate<T> implements m<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence<T> equivalence;
        private final T target;

        EquivalentToPredicate(Equivalence<T> equivalence, T target) {
            this.equivalence = (Equivalence) l.r(equivalence);
            this.target = target;
        }

        @Override // com.google.common.base.m
        public boolean apply(T input) {
            return this.equivalence.equivalent(input, this.target);
        }

        @Override // com.google.common.base.m
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EquivalentToPredicate)) {
                return false;
            }
            EquivalentToPredicate equivalentToPredicate = (EquivalentToPredicate) obj;
            return this.equivalence.equals(equivalentToPredicate.equivalence) && i.a(this.target, equivalentToPredicate.target);
        }

        public int hashCode() {
            return i.b(this.equivalence, this.target);
        }

        public String toString() {
            return this.equivalence + ".equivalentTo(" + this.target + ")";
        }
    }

    static final class Identity extends Equivalence<Object> implements Serializable {
        static final Identity INSTANCE = new Identity();
        private static final long serialVersionUID = 1;

        Identity() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(Object a11, Object b11) {
            return false;
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(Object o11) {
            return System.identityHashCode(o11);
        }
    }

    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence<? super T> equivalence;
        private final T reference;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) obj;
            if (this.equivalence.equals(wrapper.equivalence)) {
                return this.equivalence.equivalent(this.reference, wrapper.reference);
            }
            return false;
        }

        public T get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            return this.equivalence + ".wrap(" + this.reference + ")";
        }

        private Wrapper(Equivalence<? super T> equivalence, T reference) {
            this.equivalence = (Equivalence) l.r(equivalence);
            this.reference = reference;
        }
    }

    protected Equivalence() {
    }

    public static Equivalence<Object> equals() {
        return Equals.INSTANCE;
    }

    public static Equivalence<Object> identity() {
        return Identity.INSTANCE;
    }

    protected abstract boolean doEquivalent(T a11, T b11);

    protected abstract int doHash(T t11);

    public final boolean equivalent(T a11, T b11) {
        if (a11 == b11) {
            return true;
        }
        if (a11 == null || b11 == null) {
            return false;
        }
        return doEquivalent(a11, b11);
    }

    public final m<T> equivalentTo(T target) {
        return new EquivalentToPredicate(this, target);
    }

    public final int hash(T t11) {
        if (t11 == null) {
            return 0;
        }
        return doHash(t11);
    }

    public final <F> Equivalence<F> onResultOf(e<? super F, ? extends T> function) {
        return new FunctionalEquivalence(function, this);
    }

    public final <S extends T> Equivalence<Iterable<S>> pairwise() {
        return new PairwiseEquivalence(this);
    }

    public final <S extends T> Wrapper<S> wrap(S reference) {
        return new Wrapper<>(reference);
    }
}
