package ah0;

/* JADX INFO: compiled from: AbstractEmptyMapIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b<K, V> extends a<K> {
    public V getValue() {
        throw new IllegalStateException("Iterator contains no elements");
    }

    @Override // ah0.a
    public /* bridge */ /* synthetic */ boolean hasNext() {
        return super.hasNext();
    }

    @Override // ah0.a
    public /* bridge */ /* synthetic */ Object next() {
        return super.next();
    }

    @Override // ah0.a
    public /* bridge */ /* synthetic */ void remove() {
        super.remove();
    }
}
