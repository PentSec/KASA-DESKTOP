package t3;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: compiled from: LeastRecentlyUsedCacheEvictor.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements com.google.android.exoplayer2.upstream.cache.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f89890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeSet<c> f89891b = new TreeSet<>(new Comparator() { // from class: t3.g
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return h.h((c) obj, (c) obj2);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f89892c;

    public h(long maxBytes) {
        this.f89890a = maxBytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(c lhs, c rhs) {
        long j11 = lhs.f89884f;
        long j12 = rhs.f89884f;
        return j11 - j12 == 0 ? lhs.compareTo(rhs) : j11 < j12 ? -1 : 1;
    }

    private void i(Cache cache, long requiredSpace) {
        while (this.f89892c + requiredSpace > this.f89890a && !this.f89891b.isEmpty()) {
            cache.e(this.f89891b.first());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, c span) {
        this.f89891b.remove(span);
        this.f89892c -= span.f89881c;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void b(Cache cache, c oldSpan, c newSpan) {
        a(cache, oldSpan);
        f(cache, newSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public boolean c() {
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public void d(Cache cache, String key, long position, long length) {
        if (length != -1) {
            i(cache, length);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void f(Cache cache, c span) {
        this.f89891b.add(span);
        this.f89892c += span.f89881c;
        i(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public void e() {
    }
}
