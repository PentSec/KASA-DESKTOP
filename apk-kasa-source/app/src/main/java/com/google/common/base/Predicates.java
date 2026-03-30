package com.google.common.base;

import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class Predicates {

    private static class CompositionPredicate<A, B> implements m<A>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final e<A, ? extends B> f7120f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final m<B> f7121p;

        @Override // com.google.common.base.m
        public boolean apply(A a11) {
            return this.f7121p.apply(this.f7120f.apply(a11));
        }

        @Override // com.google.common.base.m
        public boolean equals(Object obj) {
            if (!(obj instanceof CompositionPredicate)) {
                return false;
            }
            CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
            return this.f7120f.equals(compositionPredicate.f7120f) && this.f7121p.equals(compositionPredicate.f7121p);
        }

        public int hashCode() {
            return this.f7120f.hashCode() ^ this.f7121p.hashCode();
        }

        public String toString() {
            return this.f7121p + "(" + this.f7120f + ")";
        }

        private CompositionPredicate(m<B> p11, e<A, ? extends B> f11) {
            this.f7121p = (m) l.r(p11);
            this.f7120f = (e) l.r(f11);
        }
    }

    private static class InPredicate<T> implements m<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Collection<?> target;

        @Override // com.google.common.base.m
        public boolean apply(T t11) {
            try {
                return this.target.contains(t11);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.google.common.base.m
        public boolean equals(Object obj) {
            if (obj instanceof InPredicate) {
                return this.target.equals(((InPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.target + ")";
        }

        private InPredicate(Collection<?> target) {
            this.target = (Collection) l.r(target);
        }
    }

    private static class IsEqualToPredicate implements m<Object>, Serializable {
        private static final long serialVersionUID = 0;
        private final Object target;

        @Override // com.google.common.base.m
        public boolean apply(Object o11) {
            return this.target.equals(o11);
        }

        @Override // com.google.common.base.m
        public boolean equals(Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.target.equals(((IsEqualToPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.target + ")";
        }

        private IsEqualToPredicate(Object target) {
            this.target = target;
        }

        <T> m<T> withNarrowedType() {
            return this;
        }
    }

    private static class NotPredicate<T> implements m<T>, Serializable {
        private static final long serialVersionUID = 0;
        final m<T> predicate;

        NotPredicate(m<T> predicate) {
            this.predicate = (m) l.r(predicate);
        }

        @Override // com.google.common.base.m
        public boolean apply(T t11) {
            return !this.predicate.apply(t11);
        }

        @Override // com.google.common.base.m
        public boolean equals(Object obj) {
            if (obj instanceof NotPredicate) {
                return this.predicate.equals(((NotPredicate) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.predicate + ")";
        }
    }

    public static <T> m<T> a() {
        return ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static <A, B> m<A> b(m<B> predicate, e<A, ? extends B> function) {
        return new CompositionPredicate(predicate, function);
    }

    public static <T> m<T> c(T target) {
        return target == null ? e() : new IsEqualToPredicate(target).withNarrowedType();
    }

    public static <T> m<T> d(Collection<? extends T> target) {
        return new InPredicate(target);
    }

    public static <T> m<T> e() {
        return ObjectPredicate.IS_NULL.withNarrowedType();
    }

    public static <T> m<T> f(m<T> predicate) {
        return new NotPredicate(predicate);
    }

    enum ObjectPredicate implements m<Object> {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.m
            public boolean apply(Object o11) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.m
            public boolean apply(Object o11) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.m
            public boolean apply(Object o11) {
                return o11 == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.m
            public boolean apply(Object o11) {
                return o11 != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        @Override // com.google.common.base.m
        public abstract /* synthetic */ boolean apply(Object input);

        <T> m<T> withNarrowedType() {
            return this;
        }
    }
}
