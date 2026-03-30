package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.engine.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import s0.a;

/* JADX INFO: loaded from: classes.dex */
class DecodeJob<R> implements e.a, Runnable, Comparable<DecodeJob<?>>, a.f {
    private long A;
    private boolean B;
    private Object H;
    private Thread I;
    private y.b L;
    private y.b M;
    private Object P;
    private DataSource Q;
    private com.bumptech.glide.load.data.d<?> W;
    private volatile com.bumptech.glide.load.engine.e X;
    private volatile boolean Y;
    private volatile boolean Z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f2783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Pools.Pool<DecodeJob<?>> f2784e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.e f2787i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y.b f2788k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Priority f2789o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private l f2790p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f2791p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h f2794s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private y.e f2795v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b<R> f2796w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f2797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Stage f2798y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RunReason f2799z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.f<R> f2780a = new com.bumptech.glide.load.engine.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f2781b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0.c f2782c = s0.c.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d<?> f2785f = new d<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f2786g = new f();

    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f2804c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f2804c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2804c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f2803b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2803b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2803b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2803b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2803b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f2802a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2802a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2802a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b<R> {
        void b(GlideException glideException);

        void c(s<R> sVar, DataSource dataSource, boolean z11);

        void d(DecodeJob<?> decodeJob);
    }

    private final class c<Z> implements g.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSource f2805a;

        c(DataSource dataSource) {
            this.f2805a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.g.a
        @NonNull
        public s<Z> a(@NonNull s<Z> sVar) {
            return DecodeJob.this.B(this.f2805a, sVar);
        }
    }

    private static class d<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y.b f2807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y.g<Z> f2808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r<Z> f2809c;

        d() {
        }

        void a() {
            this.f2807a = null;
            this.f2808b = null;
            this.f2809c = null;
        }

        void b(e eVar, y.e eVar2) {
            s0.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f2807a, new com.bumptech.glide.load.engine.d(this.f2808b, this.f2809c, eVar2));
            } finally {
                this.f2809c.g();
                s0.b.d();
            }
        }

        boolean c() {
            return this.f2809c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(y.b bVar, y.g<X> gVar, r<X> rVar) {
            this.f2807a = bVar;
            this.f2808b = gVar;
            this.f2809c = rVar;
        }
    }

    interface e {
        b0.a a();
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2812c;

        f() {
        }

        private boolean a(boolean z11) {
            return (this.f2812c || z11 || this.f2811b) && this.f2810a;
        }

        synchronized boolean b() {
            this.f2811b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f2812c = true;
            return a(false);
        }

        synchronized boolean d(boolean z11) {
            this.f2810a = true;
            return a(z11);
        }

        synchronized void e() {
            this.f2811b = false;
            this.f2810a = false;
            this.f2812c = false;
        }
    }

    DecodeJob(e eVar, Pools.Pool<DecodeJob<?>> pool) {
        this.f2783d = eVar;
        this.f2784e = pool;
    }

    private void D() {
        this.f2786g.e();
        this.f2785f.a();
        this.f2780a.a();
        this.Y = false;
        this.f2787i = null;
        this.f2788k = null;
        this.f2795v = null;
        this.f2789o = null;
        this.f2790p = null;
        this.f2796w = null;
        this.f2798y = null;
        this.X = null;
        this.I = null;
        this.L = null;
        this.P = null;
        this.Q = null;
        this.W = null;
        this.A = 0L;
        this.Z = false;
        this.H = null;
        this.f2781b.clear();
        this.f2784e.release(this);
    }

    private void E() {
        this.I = Thread.currentThread();
        this.A = r0.e.b();
        boolean zA = false;
        while (!this.Z && this.X != null && !(zA = this.X.a())) {
            this.f2798y = n(this.f2798y);
            this.X = l();
            if (this.f2798y == Stage.SOURCE) {
                d();
                return;
            }
        }
        if ((this.f2798y == Stage.FINISHED || this.Z) && !zA) {
            w();
        }
    }

    private <Data, ResourceType> s<R> F(Data data, DataSource dataSource, q<Data, ResourceType, R> qVar) throws GlideException {
        y.e eVarP = p(dataSource);
        com.bumptech.glide.load.data.e<Data> eVarL = this.f2787i.i().l(data);
        try {
            return qVar.a(eVarL, eVarP, this.f2792q, this.f2793r, new c(dataSource));
        } finally {
            eVarL.a();
        }
    }

    private void G() {
        int i11 = a.f2802a[this.f2799z.ordinal()];
        if (i11 == 1) {
            this.f2798y = n(Stage.INITIALIZE);
            this.X = l();
            E();
        } else if (i11 == 2) {
            E();
        } else {
            if (i11 == 3) {
                k();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f2799z);
        }
    }

    private void H() {
        Throwable th2;
        this.f2782c.c();
        if (!this.Y) {
            this.Y = true;
            return;
        }
        if (this.f2781b.isEmpty()) {
            th2 = null;
        } else {
            List<Throwable> list = this.f2781b;
            th2 = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th2);
    }

    private int getPriority() {
        return this.f2789o.ordinal();
    }

    private <Data> s<R> h(com.bumptech.glide.load.data.d<?> dVar, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            dVar.a();
            return null;
        }
        try {
            long jB = r0.e.b();
            s<R> sVarI = i(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                r("Decoded result " + sVarI, jB);
            }
            return sVarI;
        } finally {
            dVar.a();
        }
    }

    private <Data> s<R> i(Data data, DataSource dataSource) throws GlideException {
        return F(data, dataSource, this.f2780a.h(data.getClass()));
    }

    private void k() {
        s<R> sVarH;
        if (Log.isLoggable("DecodeJob", 2)) {
            t("Retrieved data", this.A, "data: " + this.P + ", cache key: " + this.L + ", fetcher: " + this.W);
        }
        try {
            sVarH = h(this.W, this.P, this.Q);
        } catch (GlideException e11) {
            e11.setLoggingDetails(this.M, this.Q);
            this.f2781b.add(e11);
            sVarH = null;
        }
        if (sVarH != null) {
            v(sVarH, this.Q, this.f2791p0);
        } else {
            E();
        }
    }

    private com.bumptech.glide.load.engine.e l() {
        int i11 = a.f2803b[this.f2798y.ordinal()];
        if (i11 == 1) {
            return new t(this.f2780a, this);
        }
        if (i11 == 2) {
            return new com.bumptech.glide.load.engine.b(this.f2780a, this);
        }
        if (i11 == 3) {
            return new w(this.f2780a, this);
        }
        if (i11 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f2798y);
    }

    private Stage n(Stage stage) {
        int i11 = a.f2803b[stage.ordinal()];
        if (i11 == 1) {
            return this.f2794s.a() ? Stage.DATA_CACHE : n(Stage.DATA_CACHE);
        }
        if (i11 == 2) {
            return this.B ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i11 == 3 || i11 == 4) {
            return Stage.FINISHED;
        }
        if (i11 == 5) {
            return this.f2794s.b() ? Stage.RESOURCE_CACHE : n(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    @NonNull
    private y.e p(DataSource dataSource) {
        y.e eVar = this.f2795v;
        if (Build.VERSION.SDK_INT < 26) {
            return eVar;
        }
        boolean z11 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f2780a.w();
        y.d<Boolean> dVar = com.bumptech.glide.load.resource.bitmap.r.f3043j;
        Boolean bool = (Boolean) eVar.c(dVar);
        if (bool != null && (!bool.booleanValue() || z11)) {
            return eVar;
        }
        y.e eVar2 = new y.e();
        eVar2.d(this.f2795v);
        eVar2.e(dVar, Boolean.valueOf(z11));
        return eVar2;
    }

    private void r(String str, long j11) {
        t(str, j11, null);
    }

    private void t(String str, long j11, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(r0.e.a(j11));
        sb2.append(", load key: ");
        sb2.append(this.f2790p);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void u(s<R> sVar, DataSource dataSource, boolean z11) {
        H();
        this.f2796w.c(sVar, dataSource, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(s<R> sVar, DataSource dataSource, boolean z11) {
        r rVar;
        if (sVar instanceof o) {
            ((o) sVar).initialize();
        }
        if (this.f2785f.c()) {
            sVar = r.d(sVar);
            rVar = sVar;
        } else {
            rVar = 0;
        }
        u(sVar, dataSource, z11);
        this.f2798y = Stage.ENCODE;
        try {
            if (this.f2785f.c()) {
                this.f2785f.b(this.f2783d, this.f2795v);
            }
            x();
        } finally {
            if (rVar != 0) {
                rVar.g();
            }
        }
    }

    private void w() {
        H();
        this.f2796w.b(new GlideException("Failed to load resource", new ArrayList(this.f2781b)));
        z();
    }

    private void x() {
        if (this.f2786g.b()) {
            D();
        }
    }

    private void z() {
        if (this.f2786g.c()) {
            D();
        }
    }

    @NonNull
    <Z> s<Z> B(DataSource dataSource, @NonNull s<Z> sVar) {
        s<Z> sVarA;
        y.h<Z> hVar;
        EncodeStrategy encodeStrategyA;
        y.b cVar;
        Class<?> cls = sVar.get().getClass();
        y.g<Z> gVarN = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            y.h<Z> hVarR = this.f2780a.r(cls);
            hVar = hVarR;
            sVarA = hVarR.a(this.f2787i, sVar, this.f2792q, this.f2793r);
        } else {
            sVarA = sVar;
            hVar = null;
        }
        if (!sVar.equals(sVarA)) {
            sVar.recycle();
        }
        if (this.f2780a.v(sVarA)) {
            gVarN = this.f2780a.n(sVarA);
            encodeStrategyA = gVarN.a(this.f2795v);
        } else {
            encodeStrategyA = EncodeStrategy.NONE;
        }
        y.g gVar = gVarN;
        if (!this.f2794s.d(!this.f2780a.x(this.L), dataSource, encodeStrategyA)) {
            return sVarA;
        }
        if (gVar == null) {
            throw new Registry.NoResultEncoderAvailableException(sVarA.get().getClass());
        }
        int i11 = a.f2804c[encodeStrategyA.ordinal()];
        if (i11 == 1) {
            cVar = new com.bumptech.glide.load.engine.c(this.L, this.f2788k);
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyA);
            }
            cVar = new u(this.f2780a.b(), this.L, this.f2788k, this.f2792q, this.f2793r, hVar, cls, this.f2795v);
        }
        r rVarD = r.d(sVarA);
        this.f2785f.d(cVar, gVar, rVarD);
        return rVarD;
    }

    void C(boolean z11) {
        if (this.f2786g.d(z11)) {
            D();
        }
    }

    boolean I() {
        Stage stageN = n(Stage.INITIALIZE);
        return stageN == Stage.RESOURCE_CACHE || stageN == Stage.DATA_CACHE;
    }

    public void a() {
        this.Z = true;
        com.bumptech.glide.load.engine.e eVar = this.X;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void b(y.b bVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        dVar.a();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(bVar, dataSource, dVar.getDataClass());
        this.f2781b.add(glideException);
        if (Thread.currentThread() == this.I) {
            E();
        } else {
            this.f2799z = RunReason.SWITCH_TO_SOURCE_SERVICE;
            this.f2796w.d(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(y.b bVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, y.b bVar2) {
        this.L = bVar;
        this.P = obj;
        this.W = dVar;
        this.Q = dataSource;
        this.M = bVar2;
        this.f2791p0 = bVar != this.f2780a.c().get(0);
        if (Thread.currentThread() != this.I) {
            this.f2799z = RunReason.DECODE_DATA;
            this.f2796w.d(this);
        } else {
            s0.b.a("DecodeJob.decodeFromRetrievedData");
            try {
                k();
            } finally {
                s0.b.d();
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void d() {
        this.f2799z = RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.f2796w.d(this);
    }

    @Override // s0.a.f
    @NonNull
    public s0.c f() {
        return this.f2782c;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull DecodeJob<?> decodeJob) {
        int priority = getPriority() - decodeJob.getPriority();
        return priority == 0 ? this.f2797x - decodeJob.f2797x : priority;
    }

    DecodeJob<R> q(com.bumptech.glide.e eVar, Object obj, l lVar, y.b bVar, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, y.h<?>> map, boolean z11, boolean z12, boolean z13, y.e eVar2, b<R> bVar2, int i13) {
        this.f2780a.u(eVar, obj, bVar, i11, i12, hVar, cls, cls2, priority, eVar2, map, z11, z12, this.f2783d);
        this.f2787i = eVar;
        this.f2788k = bVar;
        this.f2789o = priority;
        this.f2790p = lVar;
        this.f2792q = i11;
        this.f2793r = i12;
        this.f2794s = hVar;
        this.B = z13;
        this.f2795v = eVar2;
        this.f2796w = bVar2;
        this.f2797x = i13;
        this.f2799z = RunReason.INITIALIZE;
        this.H = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        s0.b.b("DecodeJob#run(model=%s)", this.H);
        com.bumptech.glide.load.data.d<?> dVar = this.W;
        try {
            try {
                try {
                    if (this.Z) {
                        w();
                        if (dVar != null) {
                            dVar.a();
                        }
                        s0.b.d();
                        return;
                    }
                    G();
                    if (dVar != null) {
                        dVar.a();
                    }
                    s0.b.d();
                } catch (Throwable th2) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.Z + ", stage: " + this.f2798y, th2);
                    }
                    if (this.f2798y != Stage.ENCODE) {
                        this.f2781b.add(th2);
                        w();
                    }
                    if (!this.Z) {
                        throw th2;
                    }
                    throw th2;
                }
            } catch (CallbackException e11) {
                throw e11;
            }
        } catch (Throwable th3) {
            if (dVar != null) {
                dVar.a();
            }
            s0.b.d();
            throw th3;
        }
    }
}
