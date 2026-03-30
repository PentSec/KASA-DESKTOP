package go;

import androidx.collection.LruCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LruCacheStorage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u0014"}, d2 = {"Lgo/b;", "Leo/a;", "", "key", "item", "Lpf0/j;", "c", "get", "", "getAll", "a", "b", "Landroidx/collection/LruCache;", "Landroidx/collection/LruCache;", "cache", "<init>", "(Landroidx/collection/LruCache;)V", "", "maxSize", "(I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements eo.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LruCache<String, String> cache;

    public b(LruCache<String, String> cache) {
        j.h(cache, "cache");
        this.cache = cache;
    }

    @Override // eo.a, fo.a
    public void a(String key) {
        j.h(key, "key");
        this.cache.remove(key);
    }

    @Override // eo.a
    public void b() {
        this.cache.evictAll();
    }

    @Override // fo.a
    /* JADX INFO: renamed from: c */
    public void d(String key, String item) {
        j.h(key, "key");
        j.h(item, "item");
        this.cache.put(key, item);
    }

    @Override // eo.a, fo.a
    public List<String> getAll() {
        Collection<String> collectionValues = this.cache.snapshot().values();
        ArrayList arrayList = new ArrayList(s.s(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList;
    }

    public b(int i11) {
        this((LruCache<String, String>) new LruCache(i11));
    }

    @Override // fo.a
    public String get(String key) {
        j.h(key, "key");
        return this.cache.get(key);
    }
}
