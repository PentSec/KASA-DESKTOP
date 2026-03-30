package ah0;

import zg0.g0;

/* JADX INFO: compiled from: UnmodifiableMapIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public final class t<K, V> implements zg0.p<K, V>, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zg0.p<? extends K, ? extends V> f478a;

    private t(zg0.p<? extends K, ? extends V> pVar) {
        this.f478a = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> zg0.p<K, V> a(zg0.p<? extends K, ? extends V> pVar) {
        if (pVar != 0) {
            return pVar instanceof g0 ? pVar : new t(pVar);
        }
        throw new NullPointerException("MapIterator must not be null");
    }

    @Override // zg0.p
    public V getValue() {
        return this.f478a.getValue();
    }

    @Override // zg0.p, java.util.Iterator
    public boolean hasNext() {
        return this.f478a.hasNext();
    }

    @Override // zg0.p, java.util.Iterator
    public K next() {
        return this.f478a.next();
    }

    @Override // zg0.p, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is not supported");
    }
}
