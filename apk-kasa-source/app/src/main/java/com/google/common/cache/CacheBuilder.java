package com.google.common.cache;

import com.google.common.base.Equivalence;
import com.google.common.base.Suppliers;
import com.google.common.base.g;
import com.google.common.base.q;
import com.google.common.base.s;
import com.google.common.cache.LocalCache;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class CacheBuilder<K, V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final q<? extends com.google.common.cache.b> f7168q = Suppliers.a(new a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final e f7169r = new e(0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final q<com.google.common.cache.b> f7170s = new q() { // from class: com.google.common.cache.d
        @Override // com.google.common.base.q
        public final Object get() {
            return CacheBuilder.x();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final s f7171t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Logger f7172u = Logger.getLogger(CacheBuilder.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    m<? super K, ? super V> f7178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LocalCache.Strength f7179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LocalCache.Strength f7180h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Equivalence<Object> f7184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Equivalence<Object> f7185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    l<? super K, ? super V> f7186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    s f7187o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f7173a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7174b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7175c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f7176d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f7177e = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f7181i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f7182j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f7183k = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    q<? extends com.google.common.cache.b> f7188p = f7168q;

    enum OneWeigher implements m<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.m
        public int weigh(Object key, Object value) {
            return 1;
        }
    }

    class b extends s {
        b() {
        }

        @Override // com.google.common.base.s
        public long a() {
            return 0L;
        }
    }

    private CacheBuilder() {
    }

    public static CacheBuilder<Object, Object> A() {
        return new CacheBuilder<>();
    }

    private void d() {
        com.google.common.base.l.x(this.f7183k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    private void e() {
        if (this.f7178f == null) {
            com.google.common.base.l.x(this.f7177e == -1, "maximumWeight requires weigher");
        } else if (this.f7173a) {
            com.google.common.base.l.x(this.f7177e != -1, "weigher requires maximumWeight");
        } else if (this.f7177e == -1) {
            f7172u.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.cache.b x() {
        return new com.google.common.cache.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> B(l<? super K1, ? super V1> listener) {
        com.google.common.base.l.w(this.f7186n == null);
        this.f7186n = (l) com.google.common.base.l.r(listener);
        return this;
    }

    CacheBuilder<K, V> C(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.f7179g;
        com.google.common.base.l.A(strength2 == null, "Key strength was already set to %s", strength2);
        this.f7179g = (LocalCache.Strength) com.google.common.base.l.r(strength);
        return this;
    }

    CacheBuilder<K, V> D(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.f7180h;
        com.google.common.base.l.A(strength2 == null, "Value strength was already set to %s", strength2);
        this.f7180h = (LocalCache.Strength) com.google.common.base.l.r(strength);
        return this;
    }

    public CacheBuilder<K, V> E(s ticker) {
        com.google.common.base.l.w(this.f7187o == null);
        this.f7187o = (s) com.google.common.base.l.r(ticker);
        return this;
    }

    CacheBuilder<K, V> F(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.f7185m;
        com.google.common.base.l.A(equivalence2 == null, "value equivalence was already set to %s", equivalence2);
        this.f7185m = (Equivalence) com.google.common.base.l.r(equivalence);
        return this;
    }

    public CacheBuilder<K, V> G() {
        return C(LocalCache.Strength.WEAK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> H(m<? super K1, ? super V1> weigher) {
        com.google.common.base.l.w(this.f7178f == null);
        if (this.f7173a) {
            long j11 = this.f7176d;
            com.google.common.base.l.z(j11 == -1, "weigher can not be combined with maximum size (%s provided)", j11);
        }
        this.f7178f = (m) com.google.common.base.l.r(weigher);
        return this;
    }

    public <K1 extends K, V1 extends V> c<K1, V1> b() {
        e();
        d();
        return new LocalCache.LocalManualCache(this);
    }

    public <K1 extends K, V1 extends V> g<K1, V1> c(CacheLoader<? super K1, V1> loader) {
        e();
        return new LocalCache.LocalLoadingCache(this, loader);
    }

    public CacheBuilder<K, V> f(int concurrencyLevel) {
        int i11 = this.f7175c;
        com.google.common.base.l.y(i11 == -1, "concurrency level was already set to %s", i11);
        com.google.common.base.l.d(concurrencyLevel > 0);
        this.f7175c = concurrencyLevel;
        return this;
    }

    public CacheBuilder<K, V> g(long duration, TimeUnit unit) {
        long j11 = this.f7182j;
        com.google.common.base.l.z(j11 == -1, "expireAfterAccess was already set to %s ns", j11);
        com.google.common.base.l.j(duration >= 0, "duration cannot be negative: %s %s", duration, unit);
        this.f7182j = unit.toNanos(duration);
        return this;
    }

    public CacheBuilder<K, V> h(long duration, TimeUnit unit) {
        long j11 = this.f7181i;
        com.google.common.base.l.z(j11 == -1, "expireAfterWrite was already set to %s ns", j11);
        com.google.common.base.l.j(duration >= 0, "duration cannot be negative: %s %s", duration, unit);
        this.f7181i = unit.toNanos(duration);
        return this;
    }

    int i() {
        int i11 = this.f7175c;
        if (i11 == -1) {
            return 4;
        }
        return i11;
    }

    long j() {
        long j11 = this.f7182j;
        if (j11 == -1) {
            return 0L;
        }
        return j11;
    }

    long k() {
        long j11 = this.f7181i;
        if (j11 == -1) {
            return 0L;
        }
        return j11;
    }

    int l() {
        int i11 = this.f7174b;
        if (i11 == -1) {
            return 16;
        }
        return i11;
    }

    Equivalence<Object> m() {
        return (Equivalence) com.google.common.base.g.a(this.f7184l, n().defaultEquivalence());
    }

    LocalCache.Strength n() {
        return (LocalCache.Strength) com.google.common.base.g.a(this.f7179g, LocalCache.Strength.STRONG);
    }

    long o() {
        if (this.f7181i == 0 || this.f7182j == 0) {
            return 0L;
        }
        return this.f7178f == null ? this.f7176d : this.f7177e;
    }

    long p() {
        long j11 = this.f7183k;
        if (j11 == -1) {
            return 0L;
        }
        return j11;
    }

    <K1 extends K, V1 extends V> l<K1, V1> q() {
        return (l) com.google.common.base.g.a(this.f7186n, NullListener.INSTANCE);
    }

    q<? extends com.google.common.cache.b> r() {
        return this.f7188p;
    }

    s s(boolean recordsTime) {
        s sVar = this.f7187o;
        return sVar != null ? sVar : recordsTime ? s.b() : f7171t;
    }

    Equivalence<Object> t() {
        return (Equivalence) com.google.common.base.g.a(this.f7185m, u().defaultEquivalence());
    }

    public String toString() {
        g.b bVarB = com.google.common.base.g.b(this);
        int i11 = this.f7174b;
        if (i11 != -1) {
            bVarB.b("initialCapacity", i11);
        }
        int i12 = this.f7175c;
        if (i12 != -1) {
            bVarB.b("concurrencyLevel", i12);
        }
        long j11 = this.f7176d;
        if (j11 != -1) {
            bVarB.c("maximumSize", j11);
        }
        long j12 = this.f7177e;
        if (j12 != -1) {
            bVarB.c("maximumWeight", j12);
        }
        if (this.f7181i != -1) {
            bVarB.d("expireAfterWrite", this.f7181i + "ns");
        }
        if (this.f7182j != -1) {
            bVarB.d("expireAfterAccess", this.f7182j + "ns");
        }
        LocalCache.Strength strength = this.f7179g;
        if (strength != null) {
            bVarB.d("keyStrength", com.google.common.base.a.e(strength.toString()));
        }
        LocalCache.Strength strength2 = this.f7180h;
        if (strength2 != null) {
            bVarB.d("valueStrength", com.google.common.base.a.e(strength2.toString()));
        }
        if (this.f7184l != null) {
            bVarB.j("keyEquivalence");
        }
        if (this.f7185m != null) {
            bVarB.j("valueEquivalence");
        }
        if (this.f7186n != null) {
            bVarB.j("removalListener");
        }
        return bVarB.toString();
    }

    LocalCache.Strength u() {
        return (LocalCache.Strength) com.google.common.base.g.a(this.f7180h, LocalCache.Strength.STRONG);
    }

    <K1 extends K, V1 extends V> m<K1, V1> v() {
        return (m) com.google.common.base.g.a(this.f7178f, OneWeigher.INSTANCE);
    }

    CacheBuilder<K, V> w(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.f7184l;
        com.google.common.base.l.A(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f7184l = (Equivalence) com.google.common.base.l.r(equivalence);
        return this;
    }

    public CacheBuilder<K, V> y(long maximumSize) {
        long j11 = this.f7176d;
        com.google.common.base.l.z(j11 == -1, "maximum size was already set to %s", j11);
        long j12 = this.f7177e;
        com.google.common.base.l.z(j12 == -1, "maximum weight was already set to %s", j12);
        com.google.common.base.l.x(this.f7178f == null, "maximum size can not be combined with weigher");
        com.google.common.base.l.e(maximumSize >= 0, "maximum size must not be negative");
        this.f7176d = maximumSize;
        return this;
    }

    public CacheBuilder<K, V> z(long maximumWeight) {
        long j11 = this.f7177e;
        com.google.common.base.l.z(j11 == -1, "maximum weight was already set to %s", j11);
        long j12 = this.f7176d;
        com.google.common.base.l.z(j12 == -1, "maximum size was already set to %s", j12);
        com.google.common.base.l.e(maximumWeight >= 0, "maximum weight must not be negative");
        this.f7177e = maximumWeight;
        return this;
    }

    class a implements com.google.common.cache.b {
        a() {
        }

        @Override // com.google.common.cache.b
        public e d() {
            return CacheBuilder.f7169r;
        }

        @Override // com.google.common.cache.b
        public void f() {
        }

        @Override // com.google.common.cache.b
        public void e(int count) {
        }

        @Override // com.google.common.cache.b
        public void g(long loadTime) {
        }

        @Override // com.google.common.cache.b
        public void h(int count) {
        }

        @Override // com.google.common.cache.b
        public void i(long loadTime) {
        }
    }

    enum NullListener implements l<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.l
        public void onRemoval(RemovalNotification<Object, Object> notification) {
        }
    }
}
