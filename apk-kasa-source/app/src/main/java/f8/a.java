package f8;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: MultiValueHashMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<K, Set<V>> f75744a = new HashMap<>();

    public Set<V> a(K k11) {
        return this.f75744a.get(k11);
    }

    public void b(K k11, V v11) {
        if (this.f75744a.containsKey(k11)) {
            this.f75744a.get(k11).add(v11);
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(v11);
        this.f75744a.put(k11, linkedHashSet);
    }
}
