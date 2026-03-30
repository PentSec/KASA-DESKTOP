package fd0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: AbstractAppWidgetRepository.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final c f75995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Lock f75996b = new ReentrantLock();

    public b(c cVar) {
        this.f75995a = cVar;
    }

    private void c(Map<Integer, V> map, int i11, V v11) {
        try {
            this.f75996b.lock();
            map.put(Integer.valueOf(i11), v11);
        } finally {
            this.f75996b.unlock();
        }
    }

    private void e(Map<Integer, V> map, int i11) {
        try {
            this.f75996b.lock();
            map.remove(Integer.valueOf(i11));
        } finally {
            this.f75996b.unlock();
        }
    }

    @NonNull
    protected abstract Map<Integer, V> a();

    @Nullable
    public V b(int i11) {
        return a().get(Integer.valueOf(i11));
    }

    public void d(int i11) {
        e(a(), i11);
        this.f75995a.a(a());
    }

    public void f(int i11, V v11) {
        c(a(), i11, v11);
        this.f75995a.a(a());
    }
}
