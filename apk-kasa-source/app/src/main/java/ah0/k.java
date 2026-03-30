package ah0;

import java.util.Iterator;
import java.util.Map;
import zg0.y;

/* JADX INFO: compiled from: EntrySetMapIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public class k<K, V> implements zg0.p<K, V>, y<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, V> f452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Iterator<Map.Entry<K, V>> f453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map.Entry<K, V> f454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f455d = false;

    public k(Map<K, V> map) {
        this.f452a = map;
        this.f453b = map.entrySet().iterator();
    }

    public K a() {
        Map.Entry<K, V> entry = this.f454c;
        if (entry != null) {
            return entry.getKey();
        }
        throw new IllegalStateException("Iterator getKey() can only be called after next() and before remove()");
    }

    @Override // zg0.p
    public V getValue() {
        Map.Entry<K, V> entry = this.f454c;
        if (entry != null) {
            return entry.getValue();
        }
        throw new IllegalStateException("Iterator getValue() can only be called after next() and before remove()");
    }

    @Override // zg0.p, java.util.Iterator
    public boolean hasNext() {
        return this.f453b.hasNext();
    }

    @Override // zg0.p, java.util.Iterator
    public K next() {
        Map.Entry<K, V> next = this.f453b.next();
        this.f454c = next;
        this.f455d = true;
        return next.getKey();
    }

    @Override // zg0.p, java.util.Iterator
    public void remove() {
        if (!this.f455d) {
            throw new IllegalStateException("Iterator remove() can only be called once after next()");
        }
        this.f453b.remove();
        this.f454c = null;
        this.f455d = false;
    }

    public String toString() {
        if (this.f454c == null) {
            return "MapIterator[]";
        }
        return "MapIterator[" + a() + "=" + getValue() + "]";
    }
}
