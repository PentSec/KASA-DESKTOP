package com.mchange.v2.resourcepool;

import com.mchange.v2.resourcepool.c;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;

/* JADX INFO: compiled from: BasicResourcePoolFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f10201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f10202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f10203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f10204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f10205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f10206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f10207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f10208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long f10209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f10210m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f10211n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f10212o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f10213p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    z5.a f10214q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f10215r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    z5.c f10216s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f10217t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Timer f10218u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f10219v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f10220w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Set f10221x;

    b() {
        this(null, null, null);
    }

    public static b q(z5.a aVar, Timer timer) {
        return r(aVar, timer, 3);
    }

    private static b r(z5.a aVar, Timer timer, int i11) {
        return new b(aVar, timer, i11, true);
    }

    private void s() {
        if (!this.f10215r) {
            this.f10214q = new z5.e(this.f10220w, true);
        }
        if (!this.f10217t) {
            this.f10216s = new z5.b(true, false);
        }
        if (!this.f10219v) {
            this.f10218u = new Timer(true);
        }
        this.f10221x = new HashSet();
    }

    private void t() {
        if (!this.f10215r) {
            this.f10214q.close();
            this.f10214q = null;
        }
        if (!this.f10217t) {
            this.f10216s.close();
            this.f10216s = null;
        }
        if (!this.f10219v) {
            this.f10218u.cancel();
            this.f10218u = null;
        }
        this.f10221x = null;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized c a(c.a aVar) throws Throwable {
        try {
            if (this.f10221x == null) {
                s();
            }
            try {
                a aVar2 = new a(aVar, this.f10199b, this.f10200c, this.f10201d, this.f10202e, this.f10203f, this.f10204g, this.f10205h, this.f10206i, this.f10207j, this.f10208k, this.f10209l, this.f10210m, this.f10211n, this.f10212o, this.f10213p, this.f10214q, this.f10216s, this.f10218u, this);
                try {
                    this.f10221x.add(aVar2);
                    return aVar2;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void b(int i11) throws ResourcePoolException {
        this.f10203f = i11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void c(int i11) throws ResourcePoolException {
        this.f10204g = i11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void d(boolean z11) throws ResourcePoolException {
        this.f10211n = z11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void e(boolean z11) throws ResourcePoolException {
        this.f10212o = z11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void f(long j11) throws ResourcePoolException {
        this.f10209l = j11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void g(long j11) throws ResourcePoolException {
        this.f10208k = j11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void h(long j11) throws ResourcePoolException {
        this.f10210m = j11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void i(boolean z11) throws ResourcePoolException {
        this.f10213p = z11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void j(long j11) {
        this.f10205h = j11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void k(int i11) throws ResourcePoolException {
        this.f10202e = i11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void l(int i11) throws ResourcePoolException {
        this.f10201d = i11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void m(int i11) throws ResourcePoolException {
        this.f10200c = i11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void n(long j11) throws ResourcePoolException {
        this.f10206i = j11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void o(long j11) throws ResourcePoolException {
        this.f10207j = j11;
    }

    @Override // com.mchange.v2.resourcepool.e
    public synchronized void p(int i11) throws ResourcePoolException {
        this.f10199b = i11;
    }

    synchronized void u(a aVar) {
        Set set = this.f10221x;
        if (set != null) {
            set.remove(aVar);
            if (this.f10221x.isEmpty()) {
                t();
            }
        }
    }

    b(z5.a aVar, z5.c cVar, Timer timer) {
        this(aVar, cVar, timer, 3);
    }

    b(z5.a aVar, Timer timer, int i11, boolean z11) {
        this(aVar, (z5.c) null, timer, i11);
        if (z11) {
            this.f10217t = true;
        }
    }

    b(z5.a aVar, z5.c cVar, Timer timer, int i11) {
        this.f10199b = -1;
        this.f10200c = 1;
        this.f10201d = 12;
        this.f10202e = 3;
        this.f10203f = -1;
        this.f10204g = 1000;
        this.f10205h = -1L;
        this.f10206i = -1L;
        this.f10207j = -1L;
        this.f10208k = -1L;
        this.f10209l = -1L;
        this.f10210m = -1L;
        this.f10211n = true;
        this.f10212o = false;
        this.f10213p = false;
        this.f10214q = aVar;
        this.f10215r = aVar != null;
        this.f10216s = cVar;
        this.f10217t = cVar != null;
        this.f10218u = timer;
        this.f10219v = timer != null;
        this.f10220w = i11;
    }
}
