package org.apache.commons.collections4.map;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import zg0.p;
import zg0.y;

/* JADX INFO: compiled from: EntrySetToMapIteratorAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public class g<K, V> implements p<K, V>, y<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Set<Map.Entry<K, V>> f84456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient Iterator<Map.Entry<K, V>> f84457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Map.Entry<K, V> f84458c;

    public g(Set<Map.Entry<K, V>> set) {
        this.f84456a = set;
        c();
    }

    protected synchronized Map.Entry<K, V> a() {
        Map.Entry<K, V> entry;
        entry = this.f84458c;
        if (entry == null) {
            throw new IllegalStateException();
        }
        return entry;
    }

    public K b() {
        return a().getKey();
    }

    public synchronized void c() {
        this.f84457b = this.f84456a.iterator();
    }

    @Override // zg0.p
    public V getValue() {
        return a().getValue();
    }

    @Override // zg0.p, java.util.Iterator
    public boolean hasNext() {
        return this.f84457b.hasNext();
    }

    @Override // zg0.p, java.util.Iterator
    public K next() {
        this.f84458c = this.f84457b.next();
        return b();
    }

    @Override // zg0.p, java.util.Iterator
    public void remove() {
        this.f84457b.remove();
        this.f84458c = null;
    }
}
