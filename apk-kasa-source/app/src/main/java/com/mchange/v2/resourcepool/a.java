package com.mchange.v2.resourcepool;

import androidx.core.location.LocationRequestCompat;
import androidx.work.PeriodicWorkRequest;
import com.mchange.v2.resourcepool.c;
import com.mchange.v2.util.ResourceClosedException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: BasicResourcePool.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements com.mchange.v2.resourcepool.c {
    private static final i6.g T;
    static final boolean U;
    int A;
    int B;
    int C;
    Object S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c.a f10130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f10131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f10132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f10133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f10134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f10135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f10136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f10137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f10138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f10139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final long f10140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f10141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final long f10142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f10143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f10144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f10145p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final com.mchange.v2.resourcepool.b f10147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final z5.a f10148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final z5.c f10149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final com.mchange.v2.resourcepool.d f10150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Timer f10151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TimerTask f10152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    TimerTask f10153x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final long f10146q = System.currentTimeMillis();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    HashSet f10154y = new HashSet();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    HashSet f10155z = new HashSet();
    HashMap D = new HashMap();
    LinkedList E = new LinkedList();
    HashSet F = new HashSet();
    Map G = new WeakHashMap();
    Set H = new HashSet();
    boolean I = false;
    boolean J = false;
    long K = 0;
    long L = 0;
    long M = 0;
    Throwable N = null;
    Throwable O = null;
    Throwable P = null;
    Throwable Q = null;
    Throwable R = null;

    /* JADX INFO: renamed from: com.mchange.v2.resourcepool.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicResourcePool.java */
    class RunnableC0181a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10159d;

        RunnableC0181a(Object obj, int i11, int i12, int i13) {
            this.f10156a = obj;
            this.f10157b = i11;
            this.f10158c = i12;
            this.f10159d = i13;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f10150u.a(this.f10156a, this.f10157b, this.f10158c, this.f10159d);
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f10162b;

        b(Object obj, boolean z11) {
            this.f10161a = obj;
            this.f10162b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i6.g gVar = a.T;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    a.T.h(cVar, "Preparing to destroy resource: " + this.f10161a);
                }
                a.this.f10130a.e(this.f10161a, this.f10162b);
                if (a.T.f(cVar)) {
                    a.T.h(cVar, "Successfully destroyed resource: " + this.f10161a);
                }
            } catch (Exception e11) {
                i6.g gVar2 = a.T;
                i6.c cVar2 = i6.c.f77867l;
                if (gVar2.f(cVar2)) {
                    a.T.i(cVar2, "Failed to destroy resource: " + this.f10161a, e11);
                }
            }
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10164a;

        c(Object obj) {
            this.f10164a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zX = a.this.X(this.f10164a);
            synchronized (a.this) {
                l lVar = (l) a.this.D.get(this.f10164a);
                if (!zX || lVar == null) {
                    if (lVar != null) {
                        lVar.f10193c = -1L;
                    }
                    a.this.H0(this.f10164a);
                    a.this.r0();
                    if (lVar == null && a.T.f(i6.c.f77861f)) {
                        a.T.e("Resource " + this.f10164a + " was removed from the pool during its refurbishment for checkin.");
                    }
                } else {
                    a.this.E.add(0, this.f10164a);
                    lVar.f10192b = System.currentTimeMillis();
                    lVar.f10193c = -1L;
                }
                a aVar = a.this;
                aVar.U(this.f10164a, aVar.D.size(), a.this.E.size(), a.this.F.size());
                a.this.notifyAll();
            }
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10169d;

        d(Object obj, int i11, int i12, int i13) {
            this.f10166a = obj;
            this.f10167b = i11;
            this.f10168c = i12;
            this.f10169d = i13;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f10150u.b(this.f10166a, this.f10167b, this.f10168c, this.f10169d);
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10174d;

        e(Object obj, int i11, int i12, int i13) {
            this.f10171a = obj;
            this.f10172b = i11;
            this.f10173c = i12;
            this.f10174d = i13;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f10150u.c(this.f10171a, this.f10172b, this.f10173c, this.f10174d);
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f10177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f10180e;

        f(Object obj, boolean z11, int i11, int i12, int i13) {
            this.f10176a = obj;
            this.f10177b = z11;
            this.f10178c = i11;
            this.f10179d = i12;
            this.f10180e = i13;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f10150u.d(this.f10176a, this.f10177b, this.f10178c, this.f10179d, this.f10180e);
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class g extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection f10182a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Collection collection) {
            super(str);
            this.f10182a = collection;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Iterator it = this.f10182a.iterator();
            while (it.hasNext()) {
                try {
                    a.this.k0(it.next(), true);
                } catch (Exception e11) {
                    i6.g gVar = a.T;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        a.T.i(cVar, "BasicResourcePool -- A resource couldn't be cleaned up on close()", e11);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f10184a = false;

        public h() {
            a.this.x0();
        }

        private boolean a(int i11) {
            int i12 = a.this.f10135f;
            return i12 <= 0 || i11 < i12;
        }

        private boolean b(int i11) {
            return (this.f10184a || a.this.A0() || !a(i11)) ? false : true;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x004c A[Catch: all -> 0x00f9, InterruptedException -> 0x00fb, ResourceClosedException -> 0x0131, TryCatch #7 {InterruptedException -> 0x00fb, blocks: (B:3:0x0005, B:36:0x0069, B:28:0x0046, B:30:0x004c, B:32:0x0051, B:34:0x005b, B:35:0x0064, B:31:0x004f, B:38:0x006d, B:39:0x006e, B:41:0x0072, B:43:0x007e, B:47:0x00a2, B:48:0x00ac, B:50:0x00b2, B:52:0x00be, B:53:0x00db, B:54:0x00e1, B:55:0x00e5), top: B:86:0x0005, outer: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004f A[Catch: all -> 0x00f9, InterruptedException -> 0x00fb, ResourceClosedException -> 0x0131, TryCatch #7 {InterruptedException -> 0x00fb, blocks: (B:3:0x0005, B:36:0x0069, B:28:0x0046, B:30:0x004c, B:32:0x0051, B:34:0x005b, B:35:0x0064, B:31:0x004f, B:38:0x006d, B:39:0x006e, B:41:0x0072, B:43:0x007e, B:47:0x00a2, B:48:0x00ac, B:50:0x00b2, B:52:0x00be, B:53:0x00db, B:54:0x00e1, B:55:0x00e5), top: B:86:0x0005, outer: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x005b A[Catch: all -> 0x00f9, InterruptedException -> 0x00fb, ResourceClosedException -> 0x0131, TryCatch #7 {InterruptedException -> 0x00fb, blocks: (B:3:0x0005, B:36:0x0069, B:28:0x0046, B:30:0x004c, B:32:0x0051, B:34:0x005b, B:35:0x0064, B:31:0x004f, B:38:0x006d, B:39:0x006e, B:41:0x0072, B:43:0x007e, B:47:0x00a2, B:48:0x00ac, B:50:0x00b2, B:52:0x00be, B:53:0x00db, B:54:0x00e1, B:55:0x00e5), top: B:86:0x0005, outer: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0160  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.resourcepool.a.h.run():void");
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f10187b = true;

        i(Object obj) {
            this.f10186a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    a.this.f10130a.a(this.f10186a);
                } catch (Exception e11) {
                    i6.g gVar = a.T;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        a.T.i(cVar, "BasicResourcePool: An idle resource is broken and will be purged. [" + this.f10186a + ']', e11);
                    }
                    synchronized (a.this) {
                        if (a.this.D.keySet().contains(this.f10186a)) {
                            a.this.H0(this.f10186a);
                            a.this.r0();
                        }
                        a aVar = a.this;
                        aVar.M++;
                        aVar.M0(e11);
                    }
                }
                synchronized (a.this) {
                    a.this.H.remove(this.f10186a);
                    a.this.notifyAll();
                }
            } catch (Throwable th2) {
                synchronized (a.this) {
                    a.this.H.remove(this.f10186a);
                    a.this.notifyAll();
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class j extends TimerTask {
        j() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                i6.g gVar = a.T;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    a.T.h(cVar, "Refurbishing idle resources - " + new Date() + " [" + a.this + "]");
                }
                synchronized (a.this) {
                    a.this.c0();
                }
            } catch (ResourceClosedException e11) {
                i6.g gVar2 = a.T;
                i6.c cVar2 = i6.c.f77861f;
                if (gVar2.f(cVar2)) {
                    a.T.i(cVar2, "a resource pool async thread died.", e11);
                }
                a.this.T0();
            }
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class k extends TimerTask {
        k() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                i6.g gVar = a.T;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    a.T.h(cVar, "Checking for expired resources - " + new Date() + " [" + a.this + "]");
                }
                synchronized (a.this) {
                    a.this.g0();
                }
            } catch (ResourceClosedException e11) {
                i6.g gVar2 = a.T;
                i6.c cVar2 = i6.c.f77861f;
                if (gVar2.f(cVar2)) {
                    a.T.i(cVar2, "a resource pool async thread died.", e11);
                }
                a.this.T0();
            }
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f10191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f10192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f10193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Exception f10194d;

        l() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f10191a = jCurrentTimeMillis;
            this.f10192b = jCurrentTimeMillis;
            this.f10193c = -1L;
            this.f10194d = null;
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class m implements Runnable {
        public m() {
            a.this.y0();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.R0();
                a.this.G0();
            } finally {
                a.this.i0();
            }
        }
    }

    /* JADX INFO: compiled from: BasicResourcePool.java */
    class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10196a;

        /* JADX INFO: renamed from: com.mchange.v2.resourcepool.a$n$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BasicResourcePool.java */
        class C0182a extends TimerTask {
            C0182a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                a aVar = a.this;
                aVar.f10148s.a(new n(aVar, r0.f10196a - 1, false, null));
            }
        }

        /* synthetic */ n(a aVar, int i11, boolean z11, RunnableC0181a runnableC0181a) {
            this(i11, z11);
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x0120 A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #5 {all -> 0x0148, blocks: (B:50:0x0114, B:52:0x0120), top: B:76:0x0114 }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x017d  */
        /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 387
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.resourcepool.a.n.run():void");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        n(a aVar) {
            int i11 = aVar.f10135f;
            this(i11 < 0 ? -1 : i11, true);
        }

        private n(int i11, boolean z11) {
            this.f10196a = i11;
            if (z11) {
                a.this.x0();
                if (a.T.f(i6.c.f77863h)) {
                    a.T.b("Starting acquisition series. Incremented pending_acquires [" + a.this.A + "],  attempts_remaining: " + i11);
                    return;
                }
                return;
            }
            if (a.T.f(i6.c.f77863h)) {
                a.T.b("Continuing acquisition series. pending_acquires [" + a.this.A + "],  attempts_remaining: " + i11);
            }
        }
    }

    static {
        i6.g gVarE = i6.d.e(a.class);
        T = gVarE;
        String strE = com.mchange.v2.cfg.e.e().e("com.mchange.v2.resourcepool.experimental.useScatteredAcquireTask");
        if (strE == null || !strE.trim().toLowerCase().equals("false")) {
            U = true;
            return;
        }
        U = false;
        if (gVarE.f(i6.c.f77864i)) {
            gVarE.info(a.class.getName() + " using traditional, Thread-blocking AcquireTask. Yuk. Why? It's no longer supported.");
        }
    }

    public a(c.a aVar, int i11, int i12, int i13, int i14, int i15, int i16, long j11, long j12, long j13, long j14, long j15, long j16, boolean z11, boolean z12, boolean z13, z5.a aVar2, z5.c cVar, Timer timer, com.mchange.v2.resourcepool.b bVar) throws ResourcePoolException {
        c.a aVar3;
        boolean z14;
        long j17;
        int i17 = i11;
        int i18 = i12;
        if (i18 > i13) {
            try {
                i6.g gVar = T;
                i6.c cVar2 = i6.c.f77867l;
                if (gVar.f(cVar2)) {
                    gVar.h(cVar2, "Bad pool size config, min " + i18 + " > max " + i13 + ". Using " + i13 + " as min.");
                }
                i18 = i13;
            } catch (Exception e11) {
                throw com.mchange.v2.resourcepool.g.b(e11);
            }
        }
        if (i17 < i18) {
            i6.g gVar2 = T;
            i6.c cVar3 = i6.c.f77867l;
            if (gVar2.f(cVar3)) {
                gVar2.h(cVar3, "Bad pool size config, start " + i17 + " < min " + i18 + ". Using " + i18 + " as start.");
            }
            i17 = i18;
        }
        if (i17 > i13) {
            i6.g gVar3 = T;
            i6.c cVar4 = i6.c.f77867l;
            if (gVar3.f(cVar4)) {
                gVar3.h(cVar4, "Bad pool size config, start " + i17 + " > max " + i13 + ". Using " + i13 + " as start.");
            }
            aVar3 = aVar;
            i17 = i13;
        } else {
            aVar3 = aVar;
        }
        this.f10130a = aVar3;
        this.f10131b = i17;
        this.f10132c = i18;
        this.f10133d = i13;
        this.f10134e = i14;
        this.f10135f = i15;
        this.f10136g = i16;
        this.f10137h = j11;
        this.f10138i = j12;
        this.f10139j = j13;
        this.f10140k = j14;
        this.f10141l = j15;
        this.f10143n = z11;
        boolean z15 = z12 && j15 > 0;
        this.f10144o = z15;
        this.f10145p = z13;
        this.f10148s = aVar2;
        this.f10149t = cVar;
        this.f10151v = timer;
        this.f10147r = bVar;
        this.A = 0;
        this.B = 0;
        this.C = i17;
        if (cVar != null) {
            this.f10150u = new com.mchange.v2.resourcepool.d(this);
        } else {
            this.f10150u = null;
        }
        t0();
        if (E0()) {
            if (j16 <= 0) {
                this.f10142m = Z();
            } else {
                this.f10142m = j16;
            }
            k kVar = new k();
            this.f10152w = kVar;
            timer.schedule(kVar, D0(), this.f10142m);
        } else {
            this.f10142m = j16;
        }
        if (j11 > 0) {
            j jVar = new j();
            this.f10153x = jVar;
            z14 = z15;
            j17 = j12;
            timer.schedule(jVar, j11, j11);
        } else {
            z14 = z15;
            j17 = j12;
        }
        i6.g gVar4 = T;
        if (gVar4.f(i6.c.f77862g)) {
            gVar4.d(this + " config: [start -> " + i17 + "; min -> " + i18 + "; max -> " + i13 + "; inc -> " + i14 + "; num_acq_attempts -> " + i15 + "; acq_attempt_delay -> " + i16 + "; check_idle_resources_delay -> " + j11 + "; max_resource_age -> " + j17 + "; max_idle_time -> " + j13 + "; excess_max_idle_time -> " + j14 + "; destroy_unreturned_resc_time -> " + j15 + "; expiration_enforcement_delay -> " + this.f10142m + "; break_on_acquisition_failure -> " + z11 + "; debug_store_checkout_exceptions -> " + z14 + "; force_synchronous_checkins -> " + z13 + "]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean A0() {
        return this.I;
    }

    private boolean B0(Object obj) {
        return this.G.keySet().contains(obj);
    }

    private void C0(Object obj) {
        try {
            u(obj);
        } catch (ResourceClosedException e11) {
            if (T.f(i6.c.f77866k)) {
                T.i(i6.c.f77866k, "Apparent pool break.", e11);
            }
            T0();
        }
    }

    private long D0() {
        long j11 = this.f10138i;
        long jMin = LocationRequestCompat.PASSIVE_INTERVAL;
        if (j11 > 0) {
            jMin = Math.min(LocationRequestCompat.PASSIVE_INTERVAL, j11);
        }
        long j12 = this.f10139j;
        if (j12 > 0) {
            jMin = Math.min(jMin, j12);
        }
        long j13 = this.f10140k;
        if (j13 > 0) {
            jMin = Math.min(jMin, j13);
        }
        long j14 = this.f10141l;
        return j14 > 0 ? Math.min(jMin, j14) : jMin;
    }

    private boolean E0() {
        return this.f10138i > 0 || this.f10139j > 0 || this.f10140k > 0 || this.f10141l > 0;
    }

    private synchronized Object F0(long j11) throws ResourcePoolException, InterruptedException {
        try {
            try {
                s0();
                if (this.E.size() == 0) {
                    int size = this.D.size();
                    if (size < this.f10133d) {
                        int size2 = this.f10154y.size() + size + 1;
                        i6.g gVar = T;
                        i6.c cVar = i6.c.f77862g;
                        if (gVar.f(cVar)) {
                            gVar.h(cVar, "acquire test -- pool size: " + size + "; target_pool_size: " + this.C + "; desired target? " + size2);
                        }
                        int i11 = this.C;
                        if (size2 >= i11) {
                            this.C = Math.max(Math.min(this.f10133d, Math.max(size2, i11 + this.f10134e)), this.f10132c);
                            v();
                        }
                    } else {
                        i6.g gVar2 = T;
                        i6.c cVar2 = i6.c.f77862g;
                        if (gVar2.f(cVar2)) {
                            gVar2.h(cVar2, "acquire test -- pool is already maxed out. [managed: " + size + "; max: " + this.f10133d + "]");
                        }
                    }
                    a0(j11);
                }
                Object obj = this.E.get(0);
                if (!this.H.contains(obj)) {
                    if (!N0(obj)) {
                        this.E.remove(0);
                        return obj;
                    }
                    i6.g gVar3 = T;
                    i6.c cVar3 = i6.c.f77862g;
                    if (gVar3.f(cVar3)) {
                        gVar3.h(cVar3, "Resource we want to check out has expired already. Trying again.");
                    }
                    H0(obj);
                    r0();
                    return F0(j11);
                }
                i6.g gVar4 = T;
                i6.c cVar4 = i6.c.f77862g;
                if (gVar4.f(cVar4)) {
                    gVar4.h(cVar4, "Resource we want to check out is in idleCheck! (waiting until idle-check completes.) [" + this + "]");
                }
                Thread threadCurrentThread = Thread.currentThread();
                try {
                    this.f10155z.add(threadCurrentThread);
                    wait(j11);
                    s0();
                    this.f10155z.remove(threadCurrentThread);
                    return F0(j11);
                } catch (Throwable th2) {
                    this.f10155z.remove(threadCurrentThread);
                    throw th2;
                }
            } catch (InterruptedException e11) {
                if (this.J) {
                    i6.g gVar5 = T;
                    i6.c cVar5 = i6.c.f77862g;
                    if (gVar5.f(cVar5)) {
                        gVar5.i(cVar5, this + " -- an attempt to checkout a resource was interrupted, because the pool is now closed. [Thread: " + Thread.currentThread().getName() + ']', e11);
                    } else {
                        i6.c cVar6 = i6.c.f77864i;
                        if (gVar5.f(cVar6)) {
                            gVar5.h(cVar6, this + " -- an attempt to checkout a resource was interrupted, because the pool is now closed. [Thread: " + Thread.currentThread().getName() + ']');
                        }
                    }
                } else {
                    i6.g gVar6 = T;
                    i6.c cVar7 = i6.c.f77867l;
                    if (gVar6.f(cVar7)) {
                        gVar6.i(cVar7, this + " -- an attempt to checkout a resource was interrupted, and the pool is still live: some other thread must have interrupted the Thread attempting checkout!", e11);
                    }
                }
                throw e11;
            } catch (StackOverflowError e12) {
                throw new NoGoodResourcesException("After checking so many resources we blew the stack, no resources tested acceptable for checkout. See logger com.mchange.v2.resourcepool.BasicResourcePool output at FINER/DEBUG for information on individual failures.", e12);
            }
        } catch (ResourceClosedException e13) {
            i6.g gVar7 = T;
            i6.c cVar8 = i6.c.f77866k;
            if (gVar7.f(cVar8)) {
                gVar7.i(cVar8, this + " -- the pool was found to be closed or broken during an attempt to check out a resource.", e13);
            }
            T0();
            throw e13;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void G0() {
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(Object obj) {
        I0(obj, false);
    }

    private void I0(Object obj, boolean z11) {
        l lVar = (l) this.D.remove(obj);
        if (lVar != null) {
            z = lVar.f10193c > 0;
            if (z && !this.J) {
                i6.g gVar = T;
                i6.c cVar = i6.c.f77864i;
                if (gVar.f(cVar)) {
                    gVar.info("A checked-out resource is overdue, and will be destroyed: " + obj);
                    Exception exc = lVar.f10194d;
                    if (exc != null) {
                        gVar.i(cVar, "Logging the stack trace by which the overdue resource was checked-out.", exc);
                    }
                }
            }
        } else {
            i6.g gVar2 = T;
            if (gVar2.f(i6.c.f77861f)) {
                gVar2.e("Resource " + obj + " was removed twice. (Lotsa reasons a resource can be removed, sometimes simultaneously. It's okay)");
            }
        }
        this.E.remove(obj);
        l0(obj, z11, z);
        R(obj);
        W(obj, false, this.D.size(), this.E.size(), this.F.size());
        S0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void J0(Throwable th2) {
        this.R = th2;
    }

    private void K0(Throwable th2) {
        this.N = th2;
        this.Q = th2;
    }

    private void L0(Throwable th2) {
        this.O = th2;
        this.Q = th2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(Throwable th2) {
        this.P = th2;
        this.Q = th2;
    }

    private boolean N0(Object obj) {
        long j11;
        boolean z11;
        l lVar = (l) this.D.get(obj);
        if (lVar == null) {
            i6.g gVar = T;
            if (gVar.f(i6.c.f77861f)) {
                gVar.e("Resource " + obj + " was being tested for expiration, but has already been removed from the pool.");
            }
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = lVar.f10193c;
        if (j12 >= 0) {
            return jCurrentTimeMillis - j12 > this.f10141l;
        }
        long j13 = jCurrentTimeMillis - lVar.f10192b;
        if (this.f10140k > 0) {
            int size = this.D.size();
            j11 = jCurrentTimeMillis;
            z11 = size > this.f10132c && j13 > this.f10140k;
            if (z11) {
                i6.g gVar2 = T;
                i6.c cVar = i6.c.f77862g;
                if (gVar2.f(cVar)) {
                    gVar2.h(cVar, "EXPIRED excess idle resource: " + obj + " ---> idle_time: " + j13 + "; excess_max_idle_time: " + this.f10140k + "; pool_size: " + size + "; min_pool_size: " + this.f10132c + " [" + this + "]");
                }
            }
        } else {
            j11 = jCurrentTimeMillis;
            z11 = false;
        }
        if (!z11) {
            long j14 = this.f10139j;
            if (j14 > 0) {
                z11 = j13 > j14;
                if (z11) {
                    i6.g gVar3 = T;
                    i6.c cVar2 = i6.c.f77862g;
                    if (gVar3.f(cVar2)) {
                        gVar3.h(cVar2, "EXPIRED idle resource: " + obj + " ---> idle_time: " + j13 + "; max_idle_time: " + this.f10139j + " [" + this + "]");
                    }
                }
            }
        }
        if (z11) {
            return z11;
        }
        long j15 = this.f10138i;
        if (j15 <= 0) {
            return z11;
        }
        long j16 = j11 - lVar.f10191a;
        boolean z12 = j16 > j15;
        if (z12) {
            i6.g gVar4 = T;
            i6.c cVar3 = i6.c.f77862g;
            if (gVar4.f(cVar3)) {
                gVar4.h(cVar3, "EXPIRED old resource: " + obj + " ---> absolute_age: " + j16 + "; max_absolute_age: " + this.f10138i + " [" + this + "]");
            }
        }
        return z12;
    }

    private void O0(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.f10148s.a(new m());
        }
    }

    private synchronized void Q0() {
        S0();
    }

    private void R(Object obj) {
        this.G.put(obj, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0() {
        Object obj;
        synchronized (this) {
            if (this.E.size() > 0) {
                obj = this.E.get(0);
                this.D.remove(obj);
                this.E.remove(obj);
            } else {
                Set setKeySet = d0().keySet();
                if (setKeySet.isEmpty()) {
                    T0();
                    T.j("A pool from which a resource is requested to be removed appears to have no managed resources?!");
                } else {
                    u0(setKeySet.iterator().next());
                }
                obj = null;
            }
        }
        if (obj != null) {
            k0(obj, true);
        }
    }

    private void S(Object obj) throws Exception {
        this.D.put(obj, new l());
        this.E.add(0, obj);
        T(obj, this.D.size(), this.E.size(), this.F.size());
        notifyAll();
        S0();
        if (this.S == null) {
            this.S = obj;
        }
    }

    private void S0() {
        String str;
        i6.g gVar = T;
        if (gVar.f(i6.c.f77863h)) {
            if (this.S == null) {
                str = "";
            } else {
                str = " (e.g. " + this.S + ")";
            }
            gVar.b("trace " + this + " [managed: " + this.D.size() + ", unused: " + this.E.size() + ", excluded: " + this.F.size() + ']' + str);
        }
    }

    private void T(Object obj, int i11, int i12, int i13) {
        if (b0()) {
            this.f10149t.a(new RunnableC0181a(obj, i11, i12, i13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void T0() {
        i6.g gVar = T;
        i6.c cVar = i6.c.f77866k;
        if (gVar.f(cVar)) {
            gVar.i(cVar, this + " -- Unexpectedly broken!!!", new ResourcePoolException("Unexpected Break Stack Trace!"));
        }
        close(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(Object obj, int i11, int i12, int i13) {
        if (b0()) {
            this.f10149t.a(new d(obj, i11, i12, i13));
        }
    }

    private void V(Object obj, int i11, int i12, int i13) {
        if (b0()) {
            this.f10149t.a(new e(obj, i11, i12, i13));
        }
    }

    private void W(Object obj, boolean z11, int i11, int i12, int i13) {
        if (b0()) {
            this.f10149t.a(new f(obj, z11, i11, i12, i13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean X(Object obj) {
        try {
            this.f10130a.d(obj);
            return true;
        } catch (Exception e11) {
            i6.g gVar = T;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "A resource could not be refurbished on checkin. [" + obj + ']', e11);
            }
            synchronized (this) {
                this.K++;
                K0(e11);
                return false;
            }
        }
    }

    private boolean Y(Object obj) {
        try {
            this.f10130a.c(obj);
            return true;
        } catch (Exception e11) {
            i6.g gVar = T;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "A resource could not be refurbished for checkout. [" + obj + ']', e11);
            }
            synchronized (this) {
                this.L++;
                L0(e11);
                return false;
            }
        }
    }

    private long Z() {
        return Math.max(Math.min(D0() / 4, PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS), 1000L);
    }

    private void a0(long j11) throws ResourcePoolException, InterruptedException {
        if (this.I) {
            throw new ResourcePoolException("A ResourcePool cannot acquire a new resource -- the factory or source appears to be down.");
        }
        Thread threadCurrentThread = Thread.currentThread();
        try {
            this.f10154y.add(threadCurrentThread);
            long jCurrentTimeMillis = j11 > 0 ? System.currentTimeMillis() : -1L;
            i6.g gVar = T;
            if (gVar.f(i6.c.f77861f)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("awaitAvailable(): ");
                Object obj = this.S;
                if (obj == null) {
                    obj = "[unknown]";
                }
                sb2.append(obj);
                gVar.e(sb2.toString());
            }
            S0();
            while (this.E.size() == 0) {
                if (this.A == 0 && this.D.size() < this.f10133d) {
                    v();
                }
                wait(j11);
                if (j11 > 0 && System.currentTimeMillis() - jCurrentTimeMillis > j11) {
                    throw new TimeoutException("A client timed out while waiting to acquire a resource from " + this + " -- timeout at awaitAvailable()");
                }
                if (this.I) {
                    throw new CannotAcquireResourceException("A ResourcePool could not acquire a resource from its primary factory or source.", o());
                }
                s0();
            }
        } finally {
            this.f10154y.remove(threadCurrentThread);
            if (this.f10154y.size() == 0) {
                notifyAll();
            }
        }
    }

    private boolean b0() {
        return (this.f10149t == null || z0()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        for (Object obj : e0()) {
            if (this.H.add(obj)) {
                this.f10148s.a(new i(obj));
            }
        }
        S0();
    }

    private final HashMap d0() {
        return (HashMap) this.D.clone();
    }

    private final LinkedList e0() {
        return (LinkedList) this.E.clone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0() {
        i6.g gVar = T;
        i6.c cVar = i6.c.f77862g;
        if (gVar.f(cVar)) {
            gVar.h(cVar, "BEGIN check for expired resources.  [" + this + "]");
        }
        for (Object obj : this.f10141l > 0 ? d0().keySet() : e0()) {
            if (N0(obj)) {
                i6.g gVar2 = T;
                i6.c cVar2 = i6.c.f77862g;
                if (gVar2.f(cVar2)) {
                    gVar2.h(cVar2, "Removing expired resource: " + obj + " [" + this + "]");
                }
                this.C = Math.max(this.f10132c, this.C - 1);
                H0(obj);
                S0();
            }
        }
        i6.g gVar3 = T;
        i6.c cVar3 = i6.c.f77862g;
        if (gVar3.f(cVar3)) {
            gVar3.h(cVar3, "FINISHED check for expired resources.  [" + this + "]");
        }
        r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h0() {
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i0() {
        this.B--;
        i6.g gVar = T;
        if (gVar.f(i6.c.f77863h)) {
            gVar.b("decremented pending_removes: " + this.B);
        }
    }

    private void j0(Object obj) {
        k0(obj, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(Object obj, boolean z11) {
        l0(obj, z11, false);
    }

    private void l0(Object obj, boolean z11, boolean z12) {
        b bVar = new b(obj, z12);
        if (!z11 && !this.J) {
            try {
                this.f10148s.a(bVar);
                return;
            } catch (Exception e11) {
                i6.g gVar = T;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "AsynchronousRunner refused to accept task to destroy resource. It is probably shared, and has probably been closed underneath us. Reverting to synchronous destruction. This is not usually a problem.", e11);
                }
                k0(obj, true);
                return;
            }
        }
        i6.g gVar2 = T;
        i6.c cVar2 = i6.c.f77863h;
        if (gVar2.f(cVar2) && !this.J && Boolean.TRUE.equals(h6.d.a(this))) {
            gVar2.i(cVar2, this + ": Destroyiong a resource on an active pool, synchronousy while holding pool's lock! (not a bug, but a potential bottleneck... is there a good reason for this?)", new Exception("DEBUG STACK TRACE: resource destruction while holding lock."));
        }
        bVar.run();
    }

    private void m0(int i11) throws Exception {
        boolean z11;
        Object objB = this.f10130a.b();
        synchronized (this) {
            try {
                int size = this.D.size();
                if (this.J || size >= this.C) {
                    z11 = true;
                } else {
                    S(objB);
                    z11 = false;
                }
                if (i11 == 1) {
                    t();
                }
            } finally {
                if (i11 == 2) {
                    t();
                }
            }
        }
        if (z11) {
            try {
                this.f10130a.e(objB, false);
                i6.g gVar = T;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, "destroying overacquired resource: " + objB);
                }
            } catch (Exception e11) {
                i6.g gVar2 = T;
                i6.c cVar2 = i6.c.f77861f;
                if (gVar2.f(cVar2)) {
                    gVar2.i(cVar2, "An exception occurred while trying to destroy an overacquired resource: " + objB, e11);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() throws Exception {
        m0(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() throws Exception {
        m0(1);
    }

    private void p0(Object obj) {
        this.F.remove(obj);
        j0(obj);
    }

    private void q0(Object obj) throws ResourcePoolException {
        if (P0(obj) == 0) {
            throw new ResourcePoolException("Tried to check-in an already checked-in resource: " + obj);
        }
        synchronized (this) {
            if (this.J) {
                I0(obj, true);
                return;
            }
            c cVar = new c(obj);
            if (this.f10145p) {
                cVar.run();
            } else {
                this.f10148s.a(cVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0() {
        G0();
    }

    private void s0() throws ResourcePoolException {
        if (this.J) {
            throw new ResourcePoolException("Attempted to use a closed or broken resource pool");
        }
    }

    private void t() {
        this.A--;
        i6.g gVar = T;
        if (gVar.f(i6.c.f77863h)) {
            gVar.b("decremented pending_acquires: " + this.A);
        }
    }

    private void t0() {
        G0();
    }

    private void u(Object obj) {
        if (this.E.contains(obj)) {
            H0(obj);
        } else {
            u0(obj);
        }
    }

    private void u0(Object obj) {
        this.D.remove(obj);
        this.F.add(obj);
        if (this.E.contains(obj)) {
            throw new InternalError("We should only \"exclude\" checked-out resources!");
        }
        i6.g gVar = T;
        i6.c cVar = i6.c.f77863h;
        if (gVar.f(cVar)) {
            gVar.i(cVar, "Excluded resource " + obj, new Exception("DEBUG STACK TRACE: Excluded resource stack trace"));
        }
        W(obj, true, this.D.size(), this.E.size(), this.F.size());
    }

    private void v() {
        if (this.J) {
            return;
        }
        int size = this.D.size();
        int i11 = size - this.B;
        int i12 = this.C;
        int i13 = i11 - i12;
        if (i13 > 0) {
            O0(i13);
            return;
        }
        int i14 = i12 - (size + this.A);
        if (i14 > 0) {
            v0(i14);
        }
    }

    private void v0(int i11) {
        int i12 = 0;
        if (U) {
            while (i12 < i11) {
                this.f10148s.a(new n(this));
                i12++;
            }
        } else {
            while (i12 < i11) {
                this.f10148s.a(new h());
                i12++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void w0() throws InterruptedException {
        i6.g gVar = T;
        i6.c cVar = i6.c.f77867l;
        if (gVar.f(cVar)) {
            gVar.h(cVar, "Having failed to acquire a resource, " + this + " is interrupting all Threads waiting on a resource to check out. Will try again in response to new client requests.");
        }
        Thread threadCurrentThread = Thread.currentThread();
        try {
            this.I = true;
            notifyAll();
            while (this.f10154y.size() > 0) {
                this.f10155z.add(threadCurrentThread);
                wait();
            }
            this.I = false;
        } finally {
            this.f10155z.remove(threadCurrentThread);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void x0() {
        this.A++;
        i6.g gVar = T;
        if (gVar.f(i6.c.f77863h)) {
            gVar.b("incremented pending_acquires: " + this.A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void y0() {
        this.B++;
        i6.g gVar = T;
        if (gVar.f(i6.c.f77863h)) {
            gVar.b("incremented pending_removes: " + this.B);
        }
    }

    private synchronized boolean z0() {
        return this.J;
    }

    public synchronized int P0(Object obj) throws ResourcePoolException {
        try {
            if (this.E.contains(obj)) {
                return 0;
            }
            if (!this.D.keySet().contains(obj)) {
                if (!this.F.contains(obj)) {
                    return -1;
                }
            }
            return 1;
        } catch (ResourceClosedException e11) {
            i6.g gVar = T;
            i6.c cVar = i6.c.f77866k;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Apparent pool break.", e11);
            }
            T0();
            throw e11;
        }
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized int a() throws ResourcePoolException {
        return this.D.size();
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized void b() {
        try {
            Iterator it = d0().keySet().iterator();
            while (it.hasNext()) {
                C0(it.next());
            }
            r0();
        } catch (ResourceClosedException e11) {
            i6.g gVar = T;
            i6.c cVar = i6.c.f77866k;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Apparent pool break.", e11);
            }
            T0();
        }
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized int c() {
        return this.f10154y.size();
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized void close(boolean z11) {
        if (this.J) {
            i6.g gVar = T;
            if (gVar.f(i6.c.f77867l)) {
                gVar.a(this + " -- close() called multiple times.");
            }
        } else {
            this.J = true;
            Collection<?> collectionKeySet = z11 ? d0().keySet() : e0();
            TimerTask timerTask = this.f10152w;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TimerTask timerTask2 = this.f10153x;
            if (timerTask2 != null) {
                timerTask2.cancel();
            }
            Iterator<?> it = collectionKeySet.iterator();
            while (it.hasNext()) {
                R(it.next());
            }
            this.D.keySet().removeAll(collectionKeySet);
            this.E.removeAll(collectionKeySet);
            new g("Resource Destroyer in BasicResourcePool.close()", collectionKeySet).start();
            Iterator it2 = this.f10154y.iterator();
            while (it2.hasNext()) {
                ((Thread) it2.next()).interrupt();
            }
            Iterator it3 = this.f10155z.iterator();
            while (it3.hasNext()) {
                ((Thread) it3.next()).interrupt();
            }
            com.mchange.v2.resourcepool.b bVar = this.f10147r;
            if (bVar != null) {
                bVar.u(this);
            }
        }
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized int d() {
        return this.F.size();
    }

    @Override // com.mchange.v2.resourcepool.c
    public long e() {
        return this.f10142m;
    }

    @Override // com.mchange.v2.resourcepool.c
    public void f(Object obj) throws ResourcePoolException {
        boolean z11;
        try {
            synchronized (this) {
                if (this.D.keySet().contains(obj)) {
                    z11 = true;
                } else {
                    if (this.F.contains(obj)) {
                        p0(obj);
                    } else {
                        if (!B0(obj)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("ResourcePool");
                            sb2.append(this.J ? " [BROKEN!]" : "");
                            sb2.append(": Tried to check-in a foreign resource!");
                            throw new ResourcePoolException(sb2.toString());
                        }
                        i6.g gVar = T;
                        if (gVar.f(i6.c.f77862g)) {
                            gVar.d("Resource " + obj + " checked-in after having been checked-in already, or checked-in after  having being destroyed for being checked-out too long.");
                        }
                    }
                    z11 = false;
                }
            }
            if (z11) {
                q0(obj);
            }
            Q0();
        } catch (ResourceClosedException e11) {
            i6.g gVar2 = T;
            i6.c cVar = i6.c.f77866k;
            if (gVar2.f(cVar)) {
                gVar2.i(cVar, this + " - checkinResource( ... ) -- even broken pools should allow checkins without exception. probable resource pool bug.", e11);
            }
            T0();
            throw e11;
        }
    }

    public synchronized void f0() throws ResourcePoolException {
        close(true);
    }

    public void finalize() throws Throwable {
        if (this.J) {
            return;
        }
        f0();
    }

    @Override // com.mchange.v2.resourcepool.c
    public long g() {
        return System.currentTimeMillis() - this.f10146q;
    }

    @Override // com.mchange.v2.resourcepool.c
    public long getStartTime() {
        return this.f10146q;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized int h() {
        return this.E.size();
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized long i() {
        return this.M;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized int j() {
        return this.D.size() - this.E.size();
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized Throwable k() {
        return this.O;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized long l() {
        return this.K;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized void m(Object obj) {
        try {
            i6.g gVar = T;
            i6.c cVar = i6.c.f77862g;
            if (gVar.f(cVar)) {
                gVar.h(cVar, "Resource " + obj + " marked broken by pool (" + this + ").");
            }
            u(obj);
            r0();
        } catch (ResourceClosedException e11) {
            i6.g gVar2 = T;
            i6.c cVar2 = i6.c.f77866k;
            if (gVar2.f(cVar2)) {
                gVar2.i(cVar2, "Apparent pool break.", e11);
            }
            T0();
        }
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized Throwable n() {
        return this.Q;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized Throwable o() {
        return this.R;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized Throwable p() {
        return this.N;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized long q() {
        return this.L;
    }

    @Override // com.mchange.v2.resourcepool.c
    public synchronized Throwable r() {
        return this.P;
    }

    @Override // com.mchange.v2.resourcepool.c
    public Object s(long j11) throws ResourcePoolException, InterruptedException {
        try {
            Object objF0 = F0(j11);
            boolean zY = Y(objF0);
            synchronized (this) {
                if (zY) {
                    V(objF0, this.D.size(), this.E.size(), this.F.size());
                    S0();
                    l lVar = (l) this.D.get(objF0);
                    if (lVar == null) {
                        i6.g gVar = T;
                        if (gVar.f(i6.c.f77862g)) {
                            gVar.d("Resource " + objF0 + " was removed from the pool while it was being checked out  or refurbished for checkout. Will try to find a replacement resource.");
                        }
                    } else {
                        lVar.f10193c = System.currentTimeMillis();
                        if (this.f10144o) {
                            lVar.f10194d = new Exception("DEBUG STACK TRACE: Overdue resource check-out stack trace.");
                        }
                    }
                } else {
                    i6.g gVar2 = T;
                    i6.c cVar = i6.c.f77862g;
                    if (gVar2.f(cVar)) {
                        gVar2.h(cVar, "Resource [" + objF0 + "] could not be refurbished in preparation for checkout. Will try to find a better resource.");
                    }
                    H0(objF0);
                    r0();
                }
                objF0 = null;
            }
            return objF0 == null ? s(j11) : objF0;
        } catch (StackOverflowError e11) {
            throw new NoGoodResourcesException("After checking so many resources we blew the stack, no resources tested acceptable for checkout. See logger com.mchange.v2.resourcepool.BasicResourcePool output at FINER/DEBUG for information on individual failures.", e11);
        }
    }
}
