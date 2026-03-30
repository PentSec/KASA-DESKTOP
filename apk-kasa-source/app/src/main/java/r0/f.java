package r0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f87419a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f87420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f87421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f87422d;

    /* JADX INFO: compiled from: LruCache.java */
    static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Y f87423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f87424b;

        a(Y y11, int i11) {
            this.f87423a = y11;
            this.f87424b = i11;
        }
    }

    public f(long j11) {
        this.f87420b = j11;
        this.f87421c = j11;
    }

    private void f() {
        m(this.f87421c);
    }

    public void b() {
        m(0L);
    }

    @Nullable
    public synchronized Y g(@NonNull T t11) {
        a<Y> aVar;
        aVar = this.f87419a.get(t11);
        return aVar != null ? aVar.f87423a : null;
    }

    public synchronized long h() {
        return this.f87421c;
    }

    protected int i(@Nullable Y y11) {
        return 1;
    }

    @Nullable
    public synchronized Y k(@NonNull T t11, @Nullable Y y11) {
        int i11 = i(y11);
        long j11 = i11;
        if (j11 >= this.f87421c) {
            j(t11, y11);
            return null;
        }
        if (y11 != null) {
            this.f87422d += j11;
        }
        a<Y> aVarPut = this.f87419a.put(t11, y11 == null ? null : new a<>(y11, i11));
        if (aVarPut != null) {
            this.f87422d -= (long) aVarPut.f87424b;
            if (!aVarPut.f87423a.equals(y11)) {
                j(t11, aVarPut.f87423a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.f87423a : null;
    }

    @Nullable
    public synchronized Y l(@NonNull T t11) {
        a<Y> aVarRemove = this.f87419a.remove(t11);
        if (aVarRemove == null) {
            return null;
        }
        this.f87422d -= (long) aVarRemove.f87424b;
        return aVarRemove.f87423a;
    }

    protected synchronized void m(long j11) {
        while (this.f87422d > j11) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f87419a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f87422d -= (long) value.f87424b;
            T key = next.getKey();
            it.remove();
            j(key, value.f87423a);
        }
    }

    protected void j(@NonNull T t11, @Nullable Y y11) {
    }
}
