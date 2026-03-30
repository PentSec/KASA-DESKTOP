package org.apache.commons.collections4.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.collections4.functors.NotNullPredicate;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedCollection<E> extends AbstractCollectionDecorator<E> {
    private static final long serialVersionUID = -5259182142076705162L;
    protected final x<? super E> predicate;

    public static class a<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x<? super E> f84347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<E> f84348b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<E> f84349c = new ArrayList();

        public a(x<? super E> xVar) {
            if (xVar == null) {
                throw new NullPointerException("Predicate must not be null");
            }
            this.f84347a = xVar;
        }
    }

    protected PredicatedCollection(Collection<E> collection, x<? super E> xVar) {
        super(collection);
        if (xVar == null) {
            throw new NullPointerException("Predicate must not be null.");
        }
        this.predicate = xVar;
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            validate(it.next());
        }
    }

    public static <E> a<E> builder(x<? super E> xVar) {
        return new a<>(xVar);
    }

    public static <E> a<E> notNullBuilder() {
        return new a<>(NotNullPredicate.notNullPredicate());
    }

    public static <T> PredicatedCollection<T> predicatedCollection(Collection<T> collection, x<? super T> xVar) {
        return new PredicatedCollection<>(collection, xVar);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean add(E e11) {
        validate(e11);
        return decorated().add(e11);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            validate(it.next());
        }
        return decorated().addAll(collection);
    }

    protected void validate(E e11) {
        if (this.predicate.evaluate(e11)) {
            return;
        }
        throw new IllegalArgumentException("Cannot add Object '" + e11 + "' - Predicate '" + this.predicate + "' rejected it");
    }
}
