package ah0;

import zg0.g0;
import zg0.w;

/* JADX INFO: compiled from: UnmodifiableOrderedMapIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public final class u<K, V> implements w<K, V>, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<? extends K, ? extends V> f479a;

    /* JADX WARN: Multi-variable type inference failed */
    private u(w<K, ? extends V> wVar) {
        this.f479a = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> w<K, V> a(w<K, ? extends V> wVar) {
        if (wVar != 0) {
            return wVar instanceof g0 ? wVar : new u(wVar);
        }
        throw new NullPointerException("OrderedMapIterator must not be null");
    }

    @Override // zg0.p
    public V getValue() {
        return this.f479a.getValue();
    }

    @Override // zg0.p, java.util.Iterator
    public boolean hasNext() {
        return this.f479a.hasNext();
    }

    @Override // zg0.p, java.util.Iterator
    public K next() {
        return this.f479a.next();
    }

    @Override // zg0.p, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is not supported");
    }
}
