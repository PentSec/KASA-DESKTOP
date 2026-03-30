package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.d;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.s;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import o0.j;
import o0.k;

/* JADX INFO: loaded from: classes.dex */
public final class SingleRequest<R> implements d, j, h {
    private static final boolean D = Log.isLoggable("Request", 2);

    @GuardedBy("requestLock")
    private int A;

    @GuardedBy("requestLock")
    private boolean B;

    @Nullable
    private RuntimeException C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f3139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0.c f3140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f3141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final f<R> f3142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RequestCoordinator f3143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f3144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.e f3145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final Object f3146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class<R> f3147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a<?> f3148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f3149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f3150l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Priority f3151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k<R> f3152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final List<f<R>> f3153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p0.e<? super R> f3154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f3155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @GuardedBy("requestLock")
    private s<R> f3156r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @GuardedBy("requestLock")
    private i.d f3157s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @GuardedBy("requestLock")
    private long f3158t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.i f3159u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @GuardedBy("requestLock")
    private Status f3160v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    @GuardedBy("requestLock")
    private Drawable f3161w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    @GuardedBy("requestLock")
    private Drawable f3162x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    @GuardedBy("requestLock")
    private Drawable f3163y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @GuardedBy("requestLock")
    private int f3164z;

    private enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, com.bumptech.glide.e eVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, a<?> aVar, int i11, int i12, Priority priority, k<R> kVar, @Nullable f<R> fVar, @Nullable List<f<R>> list, RequestCoordinator requestCoordinator, com.bumptech.glide.load.engine.i iVar, p0.e<? super R> eVar2, Executor executor) {
        this.f3139a = D ? String.valueOf(super.hashCode()) : null;
        this.f3140b = s0.c.a();
        this.f3141c = obj;
        this.f3144f = context;
        this.f3145g = eVar;
        this.f3146h = obj2;
        this.f3147i = cls;
        this.f3148j = aVar;
        this.f3149k = i11;
        this.f3150l = i12;
        this.f3151m = priority;
        this.f3152n = kVar;
        this.f3142d = fVar;
        this.f3153o = list;
        this.f3143e = requestCoordinator;
        this.f3159u = iVar;
        this.f3154p = eVar2;
        this.f3155q = executor;
        this.f3160v = Status.PENDING;
        if (this.C == null && eVar.g().a(d.c.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @GuardedBy("requestLock")
    private void i() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @GuardedBy("requestLock")
    private boolean j() {
        RequestCoordinator requestCoordinator = this.f3143e;
        return requestCoordinator == null || requestCoordinator.i(this);
    }

    @GuardedBy("requestLock")
    private boolean k() {
        RequestCoordinator requestCoordinator = this.f3143e;
        return requestCoordinator == null || requestCoordinator.c(this);
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f3143e;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    @GuardedBy("requestLock")
    private void m() {
        i();
        this.f3140b.c();
        this.f3152n.d(this);
        i.d dVar = this.f3157s;
        if (dVar != null) {
            dVar.a();
            this.f3157s = null;
        }
    }

    @GuardedBy("requestLock")
    private Drawable n() {
        if (this.f3161w == null) {
            Drawable drawableS = this.f3148j.s();
            this.f3161w = drawableS;
            if (drawableS == null && this.f3148j.r() > 0) {
                this.f3161w = r(this.f3148j.r());
            }
        }
        return this.f3161w;
    }

    @GuardedBy("requestLock")
    private Drawable o() {
        if (this.f3163y == null) {
            Drawable drawableU = this.f3148j.u();
            this.f3163y = drawableU;
            if (drawableU == null && this.f3148j.v() > 0) {
                this.f3163y = r(this.f3148j.v());
            }
        }
        return this.f3163y;
    }

    @GuardedBy("requestLock")
    private Drawable p() {
        if (this.f3162x == null) {
            Drawable drawableA = this.f3148j.A();
            this.f3162x = drawableA;
            if (drawableA == null && this.f3148j.B() > 0) {
                this.f3162x = r(this.f3148j.B());
            }
        }
        return this.f3162x;
    }

    @GuardedBy("requestLock")
    private boolean q() {
        RequestCoordinator requestCoordinator = this.f3143e;
        return requestCoordinator == null || !requestCoordinator.getRoot().a();
    }

    @GuardedBy("requestLock")
    private Drawable r(@DrawableRes int i11) {
        return h0.a.a(this.f3145g, i11, this.f3148j.G() != null ? this.f3148j.G() : this.f3144f.getTheme());
    }

    private void s(String str) {
        Log.v("Request", str + " this: " + this.f3139a);
    }

    private static int t(int i11, float f11) {
        return i11 == Integer.MIN_VALUE ? i11 : Math.round(f11 * i11);
    }

    @GuardedBy("requestLock")
    private void u() {
        RequestCoordinator requestCoordinator = this.f3143e;
        if (requestCoordinator != null) {
            requestCoordinator.g(this);
        }
    }

    @GuardedBy("requestLock")
    private void v() {
        RequestCoordinator requestCoordinator = this.f3143e;
        if (requestCoordinator != null) {
            requestCoordinator.b(this);
        }
    }

    public static <R> SingleRequest<R> w(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, a<?> aVar, int i11, int i12, Priority priority, k<R> kVar, f<R> fVar, @Nullable List<f<R>> list, RequestCoordinator requestCoordinator, com.bumptech.glide.load.engine.i iVar, p0.e<? super R> eVar2, Executor executor) {
        return new SingleRequest<>(context, eVar, obj, obj2, cls, aVar, i11, i12, priority, kVar, fVar, list, requestCoordinator, iVar, eVar2, executor);
    }

    private void x(GlideException glideException, int i11) {
        boolean zJ;
        this.f3140b.c();
        synchronized (this.f3141c) {
            glideException.setOrigin(this.C);
            int iH = this.f3145g.h();
            if (iH <= i11) {
                Log.w("Glide", "Load failed for " + this.f3146h + " with size [" + this.f3164z + "x" + this.A + "]", glideException);
                if (iH <= 4) {
                    glideException.logRootCauses("Glide");
                }
            }
            this.f3157s = null;
            this.f3160v = Status.FAILED;
            boolean z11 = true;
            this.B = true;
            try {
                List<f<R>> list = this.f3153o;
                if (list != null) {
                    Iterator<f<R>> it = list.iterator();
                    zJ = false;
                    while (it.hasNext()) {
                        zJ |= it.next().j(glideException, this.f3146h, this.f3152n, q());
                    }
                } else {
                    zJ = false;
                }
                f<R> fVar = this.f3142d;
                if (fVar == null || !fVar.j(glideException, this.f3146h, this.f3152n, q())) {
                    z11 = false;
                }
                if (!(zJ | z11)) {
                    z();
                }
                this.B = false;
                u();
            } catch (Throwable th2) {
                this.B = false;
                throw th2;
            }
        }
    }

    @GuardedBy("requestLock")
    private void y(s<R> sVar, R r11, DataSource dataSource, boolean z11) {
        boolean zA;
        boolean zQ = q();
        this.f3160v = Status.COMPLETE;
        this.f3156r = sVar;
        if (this.f3145g.h() <= 3) {
            Log.d("Glide", "Finished loading " + r11.getClass().getSimpleName() + " from " + dataSource + " for " + this.f3146h + " with size [" + this.f3164z + "x" + this.A + "] in " + r0.e.a(this.f3158t) + " ms");
        }
        boolean z12 = true;
        this.B = true;
        try {
            List<f<R>> list = this.f3153o;
            if (list != null) {
                Iterator<f<R>> it = list.iterator();
                zA = false;
                while (it.hasNext()) {
                    zA |= it.next().a(r11, this.f3146h, this.f3152n, dataSource, zQ);
                }
            } else {
                zA = false;
            }
            f<R> fVar = this.f3142d;
            if (fVar == null || !fVar.a(r11, this.f3146h, this.f3152n, dataSource, zQ)) {
                z12 = false;
            }
            if (!(z12 | zA)) {
                this.f3152n.h(r11, this.f3154p.a(dataSource, zQ));
            }
            this.B = false;
            v();
        } catch (Throwable th2) {
            this.B = false;
            throw th2;
        }
    }

    @GuardedBy("requestLock")
    private void z() {
        if (k()) {
            Drawable drawableO = this.f3146h == null ? o() : null;
            if (drawableO == null) {
                drawableO = n();
            }
            if (drawableO == null) {
                drawableO = p();
            }
            this.f3152n.k(drawableO);
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean a() {
        boolean z11;
        synchronized (this.f3141c) {
            z11 = this.f3160v == Status.COMPLETE;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.h
    public void b(GlideException glideException) {
        x(glideException, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.h
    public void c(s<?> sVar, DataSource dataSource, boolean z11) {
        this.f3140b.c();
        s<?> sVar2 = null;
        try {
            synchronized (this.f3141c) {
                try {
                    this.f3157s = null;
                    if (sVar == null) {
                        b(new GlideException("Expected to receive a Resource<R> with an object of " + this.f3147i + " inside, but instead got null."));
                        return;
                    }
                    Object obj = sVar.get();
                    try {
                        if (obj != null && this.f3147i.isAssignableFrom(obj.getClass())) {
                            if (l()) {
                                y(sVar, obj, dataSource, z11);
                                return;
                            }
                            this.f3156r = null;
                            this.f3160v = Status.COMPLETE;
                            this.f3159u.k(sVar);
                            return;
                        }
                        this.f3156r = null;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected to receive an object of ");
                        sb2.append(this.f3147i);
                        sb2.append(" but instead got ");
                        sb2.append(obj != null ? obj.getClass() : "");
                        sb2.append("{");
                        sb2.append(obj);
                        sb2.append("} inside Resource{");
                        sb2.append(sVar);
                        sb2.append("}.");
                        sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        b(new GlideException(sb2.toString()));
                        this.f3159u.k(sVar);
                    } catch (Throwable th2) {
                        sVar2 = sVar;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (sVar2 != null) {
                this.f3159u.k(sVar2);
            }
            throw th4;
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f3141c) {
            i();
            this.f3140b.c();
            Status status = this.f3160v;
            Status status2 = Status.CLEARED;
            if (status == status2) {
                return;
            }
            m();
            s<R> sVar = this.f3156r;
            if (sVar != null) {
                this.f3156r = null;
            } else {
                sVar = null;
            }
            if (j()) {
                this.f3152n.b(p());
            }
            this.f3160v = status2;
            if (sVar != null) {
                this.f3159u.k(sVar);
            }
        }
    }

    @Override // o0.j
    public void d(int i11, int i12) throws Throwable {
        Object obj;
        this.f3140b.c();
        Object obj2 = this.f3141c;
        synchronized (obj2) {
            try {
                try {
                    boolean z11 = D;
                    if (z11) {
                        s("Got onSizeReady in " + r0.e.a(this.f3158t));
                    }
                    if (this.f3160v == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        this.f3160v = status;
                        float F = this.f3148j.F();
                        this.f3164z = t(i11, F);
                        this.A = t(i12, F);
                        if (z11) {
                            s("finished setup for calling load in " + r0.e.a(this.f3158t));
                        }
                        obj = obj2;
                        try {
                            this.f3157s = this.f3159u.f(this.f3145g, this.f3146h, this.f3148j.E(), this.f3164z, this.A, this.f3148j.D(), this.f3147i, this.f3151m, this.f3148j.o(), this.f3148j.H(), this.f3148j.T(), this.f3148j.O(), this.f3148j.x(), this.f3148j.M(), this.f3148j.K(), this.f3148j.J(), this.f3148j.w(), this, this.f3155q);
                            if (this.f3160v != status) {
                                this.f3157s = null;
                            }
                            if (z11) {
                                s("finished onSizeReady in " + r0.e.a(this.f3158t));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean e() {
        boolean z11;
        synchronized (this.f3141c) {
            z11 = this.f3160v == Status.CLEARED;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean f(d dVar) {
        int i11;
        int i12;
        Object obj;
        Class<R> cls;
        a<?> aVar;
        Priority priority;
        int size;
        int i13;
        int i14;
        Object obj2;
        Class<R> cls2;
        a<?> aVar2;
        Priority priority2;
        int size2;
        if (!(dVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f3141c) {
            i11 = this.f3149k;
            i12 = this.f3150l;
            obj = this.f3146h;
            cls = this.f3147i;
            aVar = this.f3148j;
            priority = this.f3151m;
            List<f<R>> list = this.f3153o;
            size = list != null ? list.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) dVar;
        synchronized (singleRequest.f3141c) {
            i13 = singleRequest.f3149k;
            i14 = singleRequest.f3150l;
            obj2 = singleRequest.f3146h;
            cls2 = singleRequest.f3147i;
            aVar2 = singleRequest.f3148j;
            priority2 = singleRequest.f3151m;
            List<f<R>> list2 = singleRequest.f3153o;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i11 == i13 && i12 == i14 && r0.j.c(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2;
    }

    @Override // com.bumptech.glide.request.h
    public Object g() {
        this.f3140b.c();
        return this.f3141c;
    }

    @Override // com.bumptech.glide.request.d
    public void h() {
        synchronized (this.f3141c) {
            i();
            this.f3140b.c();
            this.f3158t = r0.e.b();
            if (this.f3146h == null) {
                if (r0.j.u(this.f3149k, this.f3150l)) {
                    this.f3164z = this.f3149k;
                    this.A = this.f3150l;
                }
                x(new GlideException("Received null model"), o() == null ? 5 : 3);
                return;
            }
            Status status = this.f3160v;
            Status status2 = Status.RUNNING;
            if (status == status2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (status == Status.COMPLETE) {
                c(this.f3156r, DataSource.MEMORY_CACHE, false);
                return;
            }
            Status status3 = Status.WAITING_FOR_SIZE;
            this.f3160v = status3;
            if (r0.j.u(this.f3149k, this.f3150l)) {
                d(this.f3149k, this.f3150l);
            } else {
                this.f3152n.g(this);
            }
            Status status4 = this.f3160v;
            if ((status4 == status2 || status4 == status3) && k()) {
                this.f3152n.e(p());
            }
            if (D) {
                s("finished run method in " + r0.e.a(this.f3158t));
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f3141c) {
            z11 = this.f3160v == Status.COMPLETE;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f3141c) {
            Status status = this.f3160v;
            z11 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f3141c) {
            if (isRunning()) {
                clear();
            }
        }
    }
}
