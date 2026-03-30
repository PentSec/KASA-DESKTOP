package com.google.common.collect;

import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class Iterators {

    private enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            l.e(false);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends g1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f7513a;

        a(final Iterator val$iterator) {
            this.f7513a = val$iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7513a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return (T) this.f7513a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends AbstractIterator<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f7514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.m f7515d;

        b(final Iterator val$unfiltered, final com.google.common.base.m val$retainIfTrue) {
            this.f7514c = val$unfiltered;
            this.f7515d = val$retainIfTrue;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.AbstractIterator
        protected T a() {
            while (this.f7514c.hasNext()) {
                T t11 = (T) this.f7514c.next();
                if (this.f7515d.apply(t11)) {
                    return t11;
                }
            }
            return b();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    class c<F, T> extends d1<F, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.e f7516b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Iterator backingIterator, final com.google.common.base.e val$function) {
            super(backingIterator);
            this.f7516b = val$function;
        }

        @Override // com.google.common.collect.d1
        T a(F f11) {
            return (T) this.f7516b.apply(f11);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> extends g1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f7517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f7518b;

        d(final Object val$value) {
            this.f7518b = val$value;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f7517a;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f7517a) {
                throw new NoSuchElementException();
            }
            this.f7517a = true;
            return (T) this.f7518b;
        }
    }

    private static final class e<T> extends com.google.common.collect.a<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final h1<Object> f7519e = new e(new Object[0], 0, 0, 0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final T[] f7520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f7521d;

        e(T[] array, int offset, int length, int index) {
            super(length, index);
            this.f7520c = array;
            this.f7521d = offset;
        }

        @Override // com.google.common.collect.a
        protected T a(int index) {
            return this.f7520c[this.f7521d + index];
        }
    }

    private static class f<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<? extends T> f7522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<? extends T> f7523b = Iterators.h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<? extends Iterator<? extends T>> f7524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Deque<Iterator<? extends Iterator<? extends T>>> f7525d;

        f(Iterator<? extends Iterator<? extends T>> metaIterator) {
            this.f7524c = (Iterator) com.google.common.base.l.r(metaIterator);
        }

        private Iterator<? extends Iterator<? extends T>> a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.f7524c;
                if (it != null && it.hasNext()) {
                    return this.f7524c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.f7525d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f7524c = this.f7525d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) com.google.common.base.l.r(this.f7523b)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> itA = a();
                this.f7524c = itA;
                if (itA == null) {
                    return false;
                }
                Iterator<? extends T> next = itA.next();
                this.f7523b = next;
                if (next instanceof f) {
                    f fVar = (f) next;
                    this.f7523b = fVar.f7523b;
                    if (this.f7525d == null) {
                        this.f7525d = new ArrayDeque();
                    }
                    this.f7525d.addFirst(this.f7524c);
                    if (fVar.f7525d != null) {
                        while (!fVar.f7525d.isEmpty()) {
                            this.f7525d.addFirst(fVar.f7525d.removeLast());
                        }
                    }
                    this.f7524c = fVar.f7524c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends T> it = this.f7523b;
            this.f7522a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.f7522a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.f7522a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class g<T> extends g1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue<o0<T>> f7526a;

        public g(Iterable<? extends Iterator<? extends T>> iterators, final Comparator<? super T> itemComparator) {
            this.f7526a = new PriorityQueue(2, new Comparator() { // from class: com.google.common.collect.f0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Iterators.g.b(itemComparator, (o0) obj, (o0) obj2);
                }
            });
            for (Iterator<? extends T> it : iterators) {
                if (it.hasNext()) {
                    this.f7526a.add(Iterators.q(it));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ int b(Comparator comparator, o0 o0Var, o0 o0Var2) {
            return comparator.compare(o0Var.peek(), o0Var2.peek());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f7526a.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            o0<T> o0VarRemove = this.f7526a.remove();
            T next = o0VarRemove.next();
            if (o0VarRemove.hasNext()) {
                this.f7526a.add(o0VarRemove);
            }
            return next;
        }
    }

    private static class h<E> implements o0<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<? extends E> f7527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private E f7529c;

        public h(Iterator<? extends E> iterator) {
            this.f7527a = (Iterator) com.google.common.base.l.r(iterator);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7528b || this.f7527a.hasNext();
        }

        @Override // com.google.common.collect.o0, java.util.Iterator
        public E next() {
            if (!this.f7528b) {
                return this.f7527a.next();
            }
            E e11 = (E) k0.a(this.f7529c);
            this.f7528b = false;
            this.f7529c = null;
            return e11;
        }

        @Override // com.google.common.collect.o0
        public E peek() {
            if (!this.f7528b) {
                this.f7529c = this.f7527a.next();
                this.f7528b = true;
            }
            return (E) k0.a(this.f7529c);
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.l.x(!this.f7528b, "Can't remove after you've peeked at next");
            this.f7527a.remove();
        }
    }

    public static <T> boolean a(Collection<T> addTo, Iterator<? extends T> iterator) {
        com.google.common.base.l.r(addTo);
        com.google.common.base.l.r(iterator);
        boolean zAdd = false;
        while (iterator.hasNext()) {
            zAdd |= addTo.add(iterator.next());
        }
        return zAdd;
    }

    public static int b(Iterator<?> iterator, int numberToAdvance) {
        com.google.common.base.l.r(iterator);
        int i11 = 0;
        com.google.common.base.l.e(numberToAdvance >= 0, "numberToAdvance must be nonnegative");
        while (i11 < numberToAdvance && iterator.hasNext()) {
            iterator.next();
            i11++;
        }
        return i11;
    }

    static <T> ListIterator<T> c(Iterator<T> iterator) {
        return (ListIterator) iterator;
    }

    static void d(Iterator<?> iterator) {
        com.google.common.base.l.r(iterator);
        while (iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }
    }

    public static <T> Iterator<T> e(Iterator<? extends Iterator<? extends T>> inputs) {
        return new f(inputs);
    }

    public static boolean f(Iterator<?> iterator, Object element) {
        if (element == null) {
            while (iterator.hasNext()) {
                if (iterator.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (iterator.hasNext()) {
            if (element.equals(iterator.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Iterator<?> iterator1, Iterator<?> iterator2) {
        while (iterator1.hasNext()) {
            if (!iterator2.hasNext() || !com.google.common.base.i.a(iterator1.next(), iterator2.next())) {
                return false;
            }
        }
        return !iterator2.hasNext();
    }

    static <T> g1<T> h() {
        return i();
    }

    static <T> h1<T> i() {
        return (h1<T>) e.f7519e;
    }

    static <T> Iterator<T> j() {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static <T> g1<T> k(Iterator<T> unfiltered, com.google.common.base.m<? super T> retainIfTrue) {
        com.google.common.base.l.r(unfiltered);
        com.google.common.base.l.r(retainIfTrue);
        return new b(unfiltered, retainIfTrue);
    }

    public static <T> T l(Iterator<T> iterator) {
        T next;
        do {
            next = iterator.next();
        } while (iterator.hasNext());
        return next;
    }

    public static <T> T m(Iterator<? extends T> it, T t11) {
        return it.hasNext() ? (T) l(it) : t11;
    }

    public static <T> T n(Iterator<? extends T> iterator, T defaultValue) {
        return iterator.hasNext() ? iterator.next() : defaultValue;
    }

    public static <T> T o(Iterator<T> iterator) {
        T next = iterator.next();
        if (!iterator.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i11 = 0; i11 < 4 && iterator.hasNext(); i11++) {
            sb2.append(", ");
            sb2.append(iterator.next());
        }
        if (iterator.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static <T> g1<T> p(Iterable<? extends Iterator<? extends T>> iterators, Comparator<? super T> comparator) {
        com.google.common.base.l.s(iterators, "iterators");
        com.google.common.base.l.s(comparator, "comparator");
        return new g(iterators, comparator);
    }

    public static <T> o0<T> q(Iterator<? extends T> iterator) {
        return iterator instanceof h ? (h) iterator : new h(iterator);
    }

    static <T> T r(Iterator<T> iterator) {
        if (!iterator.hasNext()) {
            return null;
        }
        T next = iterator.next();
        iterator.remove();
        return next;
    }

    public static boolean s(Iterator<?> removeFrom, Collection<?> elementsToRemove) {
        com.google.common.base.l.r(elementsToRemove);
        boolean z11 = false;
        while (removeFrom.hasNext()) {
            if (elementsToRemove.contains(removeFrom.next())) {
                removeFrom.remove();
                z11 = true;
            }
        }
        return z11;
    }

    public static boolean t(Iterator<?> removeFrom, Collection<?> elementsToRetain) {
        com.google.common.base.l.r(elementsToRetain);
        boolean z11 = false;
        while (removeFrom.hasNext()) {
            if (!elementsToRetain.contains(removeFrom.next())) {
                removeFrom.remove();
                z11 = true;
            }
        }
        return z11;
    }

    public static <T> g1<T> u(T value) {
        return new d(value);
    }

    public static int v(Iterator<?> iterator) {
        long j11 = 0;
        while (iterator.hasNext()) {
            iterator.next();
            j11++;
        }
        return Ints.k(j11);
    }

    public static String w(Iterator<?> iterator) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        boolean z11 = true;
        while (iterator.hasNext()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append(iterator.next());
            z11 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    public static <F, T> Iterator<T> x(Iterator<F> fromIterator, com.google.common.base.e<? super F, ? extends T> function) {
        com.google.common.base.l.r(function);
        return new c(fromIterator, function);
    }

    public static <T> g1<T> y(Iterator<? extends T> iterator) {
        com.google.common.base.l.r(iterator);
        return iterator instanceof g1 ? (g1) iterator : new a(iterator);
    }
}
