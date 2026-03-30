package com.google.common.cache;

/* JADX INFO: compiled from: CacheStats.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f7290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f7293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f7294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f7295f;

    public e(long hitCount, long missCount, long loadSuccessCount, long loadExceptionCount, long totalLoadTime, long evictionCount) {
        com.google.common.base.l.d(hitCount >= 0);
        com.google.common.base.l.d(missCount >= 0);
        com.google.common.base.l.d(loadSuccessCount >= 0);
        com.google.common.base.l.d(loadExceptionCount >= 0);
        com.google.common.base.l.d(totalLoadTime >= 0);
        com.google.common.base.l.d(evictionCount >= 0);
        this.f7290a = hitCount;
        this.f7291b = missCount;
        this.f7292c = loadSuccessCount;
        this.f7293d = loadExceptionCount;
        this.f7294e = totalLoadTime;
        this.f7295f = evictionCount;
    }

    public long a() {
        return this.f7295f;
    }

    public long b() {
        return this.f7290a;
    }

    public long c() {
        return this.f7293d;
    }

    public long d() {
        return this.f7292c;
    }

    public long e() {
        return this.f7291b;
    }

    public boolean equals(Object object) {
        if (!(object instanceof e)) {
            return false;
        }
        e eVar = (e) object;
        return this.f7290a == eVar.f7290a && this.f7291b == eVar.f7291b && this.f7292c == eVar.f7292c && this.f7293d == eVar.f7293d && this.f7294e == eVar.f7294e && this.f7295f == eVar.f7295f;
    }

    public long f() {
        return this.f7294e;
    }

    public int hashCode() {
        return com.google.common.base.i.b(Long.valueOf(this.f7290a), Long.valueOf(this.f7291b), Long.valueOf(this.f7292c), Long.valueOf(this.f7293d), Long.valueOf(this.f7294e), Long.valueOf(this.f7295f));
    }

    public String toString() {
        return com.google.common.base.g.b(this).c("hitCount", this.f7290a).c("missCount", this.f7291b).c("loadSuccessCount", this.f7292c).c("loadExceptionCount", this.f7293d).c("totalLoadTime", this.f7294e).c("evictionCount", this.f7295f).toString();
    }
}
