package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Converter<A, B> implements e<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Converter<B, A> f7112a;
    private final boolean handleNullAutomatically;

    private static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter<A, B> first;
        final Converter<B, C> second;

        ConverterComposition(Converter<A, B> first, Converter<B, C> second) {
            this.first = first;
            this.second = second;
        }

        @Override // com.google.common.base.Converter
        A correctedDoBackward(C c11) {
            return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(c11));
        }

        @Override // com.google.common.base.Converter
        C correctedDoForward(A a11) {
            return (C) this.second.correctedDoForward(this.first.correctedDoForward(a11));
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(C c11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected C doForward(A a11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.e
        public boolean equals(Object object) {
            if (!(object instanceof ConverterComposition)) {
                return false;
            }
            ConverterComposition converterComposition = (ConverterComposition) object;
            return this.first.equals(converterComposition.first) && this.second.equals(converterComposition.second);
        }

        public int hashCode() {
            return (this.first.hashCode() * 31) + this.second.hashCode();
        }

        public String toString() {
            return this.first + ".andThen(" + this.second + ")";
        }
    }

    private static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {
        private final e<? super B, ? extends A> backwardFunction;
        private final e<? super A, ? extends B> forwardFunction;

        /* synthetic */ FunctionBasedConverter(e eVar, e eVar2, a aVar) {
            this(eVar, eVar2);
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(B b11) {
            return this.backwardFunction.apply(b11);
        }

        @Override // com.google.common.base.Converter
        protected B doForward(A a11) {
            return this.forwardFunction.apply(a11);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.e
        public boolean equals(Object object) {
            if (!(object instanceof FunctionBasedConverter)) {
                return false;
            }
            FunctionBasedConverter functionBasedConverter = (FunctionBasedConverter) object;
            return this.forwardFunction.equals(functionBasedConverter.forwardFunction) && this.backwardFunction.equals(functionBasedConverter.backwardFunction);
        }

        public int hashCode() {
            return (this.forwardFunction.hashCode() * 31) + this.backwardFunction.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
        }

        private FunctionBasedConverter(e<? super A, ? extends B> forwardFunction, e<? super B, ? extends A> backwardFunction) {
            this.forwardFunction = (e) l.r(forwardFunction);
            this.backwardFunction = (e) l.r(backwardFunction);
        }
    }

    private static final class ReverseConverter<A, B> extends Converter<B, A> implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter<A, B> original;

        ReverseConverter(Converter<A, B> original) {
            this.original = original;
        }

        @Override // com.google.common.base.Converter
        B correctedDoBackward(A a11) {
            return this.original.correctedDoForward(a11);
        }

        @Override // com.google.common.base.Converter
        A correctedDoForward(B b11) {
            return this.original.correctedDoBackward(b11);
        }

        @Override // com.google.common.base.Converter
        protected B doBackward(A a11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected A doForward(B b11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.e
        public boolean equals(Object object) {
            if (object instanceof ReverseConverter) {
                return this.original.equals(((ReverseConverter) object).original);
            }
            return false;
        }

        public int hashCode() {
            return ~this.original.hashCode();
        }

        @Override // com.google.common.base.Converter
        public Converter<A, B> reverse() {
            return this.original;
        }

        public String toString() {
            return this.original + ".reverse()";
        }
    }

    class a implements Iterable<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f7113a;

        /* JADX INFO: renamed from: com.google.common.base.Converter$a$a, reason: collision with other inner class name */
        class C0145a implements Iterator<B> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<? extends A> f7115a;

            C0145a() {
                this.f7115a = a.this.f7113a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7115a.hasNext();
            }

            @Override // java.util.Iterator
            public B next() {
                return (B) Converter.this.convert(this.f7115a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f7115a.remove();
            }
        }

        a(final Iterable val$fromIterable) {
            this.f7113a = val$fromIterable;
        }

        @Override // java.lang.Iterable
        public Iterator<B> iterator() {
            return new C0145a();
        }
    }

    protected Converter() {
        this(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private A a(B b11) {
        return (A) doBackward(h.a(b11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private B b(A a11) {
        return (B) doForward(h.a(a11));
    }

    public static <A, B> Converter<A, B> from(e<? super A, ? extends B> forwardFunction, e<? super B, ? extends A> backwardFunction) {
        return new FunctionBasedConverter(forwardFunction, backwardFunction, null);
    }

    public static <T> Converter<T, T> identity() {
        return IdentityConverter.INSTANCE;
    }

    public final <C> Converter<A, C> andThen(Converter<B, C> secondConverter) {
        return doAndThen(secondConverter);
    }

    @Override // com.google.common.base.e
    @Deprecated
    public final B apply(A a11) {
        return convert(a11);
    }

    public final B convert(A a11) {
        return correctedDoForward(a11);
    }

    public Iterable<B> convertAll(Iterable<? extends A> fromIterable) {
        l.s(fromIterable, "fromIterable");
        return new a(fromIterable);
    }

    A correctedDoBackward(B b11) {
        if (!this.handleNullAutomatically) {
            return a(b11);
        }
        if (b11 == null) {
            return null;
        }
        return (A) l.r(doBackward(b11));
    }

    B correctedDoForward(A a11) {
        if (!this.handleNullAutomatically) {
            return b(a11);
        }
        if (a11 == null) {
            return null;
        }
        return (B) l.r(doForward(a11));
    }

    <C> Converter<A, C> doAndThen(Converter<B, C> secondConverter) {
        return new ConverterComposition(this, (Converter) l.r(secondConverter));
    }

    protected abstract A doBackward(B b11);

    protected abstract B doForward(A a11);

    @Override // com.google.common.base.e
    public boolean equals(Object object) {
        return super.equals(object);
    }

    public Converter<B, A> reverse() {
        Converter<B, A> converter = this.f7112a;
        if (converter != null) {
            return converter;
        }
        ReverseConverter reverseConverter = new ReverseConverter(this);
        this.f7112a = reverseConverter;
        return reverseConverter;
    }

    Converter(boolean handleNullAutomatically) {
        this.handleNullAutomatically = handleNullAutomatically;
    }

    private static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {
        static final IdentityConverter<?> INSTANCE = new IdentityConverter<>();
        private static final long serialVersionUID = 0;

        private IdentityConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Converter
        <S> Converter<T, S> doAndThen(Converter<T, S> otherConverter) {
            return (Converter) l.s(otherConverter, "otherConverter");
        }

        @Override // com.google.common.base.Converter
        public IdentityConverter<T> reverse() {
            return this;
        }

        public String toString() {
            return "Converter.identity()";
        }

        @Override // com.google.common.base.Converter
        protected T doBackward(T t11) {
            return t11;
        }

        @Override // com.google.common.base.Converter
        protected T doForward(T t11) {
            return t11;
        }
    }
}
