package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.k;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.t;
import com.bumptech.glide.load.resource.bitmap.v;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.a;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.util.Map;
import r0.j;

/* JADX INFO: compiled from: BaseRequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private boolean A;

    @Nullable
    private Resources.Theme B;
    private boolean H;
    private boolean I;
    private boolean L;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3166a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Drawable f3170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Drawable f3172g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3173i;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3178r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private Drawable f3180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f3181w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3167b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private com.bumptech.glide.load.engine.h f3168c = com.bumptech.glide.load.engine.h.f2868e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private Priority f3169d = Priority.NORMAL;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3174k = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3175o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3176p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private y.b f3177q = q0.c.c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f3179s = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private y.e f3182x = new y.e();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private Map<Class<?>, y.h<?>> f3183y = new CachedHashCodeArrayMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private Class<?> f3184z = Object.class;
    private boolean M = true;

    private boolean P(int i11) {
        return Q(this.f3166a, i11);
    }

    private static boolean Q(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    @NonNull
    private T d0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull y.h<Bitmap> hVar) {
        return (T) j0(downsampleStrategy, hVar, false);
    }

    @NonNull
    private T j0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull y.h<Bitmap> hVar, boolean z11) {
        T t11 = z11 ? (T) q0(downsampleStrategy, hVar) : (T) e0(downsampleStrategy, hVar);
        t11.M = true;
        return t11;
    }

    @Nullable
    public final Drawable A() {
        return this.f3172g;
    }

    public final int B() {
        return this.f3173i;
    }

    @NonNull
    public final Priority C() {
        return this.f3169d;
    }

    @NonNull
    public final Class<?> D() {
        return this.f3184z;
    }

    @NonNull
    public final y.b E() {
        return this.f3177q;
    }

    public final float F() {
        return this.f3167b;
    }

    @Nullable
    public final Resources.Theme G() {
        return this.B;
    }

    @NonNull
    public final Map<Class<?>, y.h<?>> H() {
        return this.f3183y;
    }

    public final boolean J() {
        return this.P;
    }

    public final boolean K() {
        return this.I;
    }

    protected final boolean L() {
        return this.H;
    }

    public final boolean M() {
        return this.f3174k;
    }

    public final boolean N() {
        return P(8);
    }

    boolean O() {
        return this.M;
    }

    public final boolean S() {
        return this.f3179s;
    }

    public final boolean T() {
        return this.f3178r;
    }

    public final boolean U() {
        return P(2048);
    }

    public final boolean V() {
        return j.u(this.f3176p, this.f3175o);
    }

    @NonNull
    public T X() {
        this.A = true;
        return (T) k0();
    }

    @NonNull
    @CheckResult
    public T Y() {
        return (T) e0(DownsampleStrategy.f2987e, new com.bumptech.glide.load.resource.bitmap.j());
    }

    @NonNull
    @CheckResult
    public T Z() {
        return (T) d0(DownsampleStrategy.f2986d, new k());
    }

    @NonNull
    @CheckResult
    public T b0() {
        return (T) e0(DownsampleStrategy.f2987e, new l());
    }

    @NonNull
    @CheckResult
    public T c0() {
        return (T) d0(DownsampleStrategy.f2985c, new v());
    }

    @NonNull
    @CheckResult
    public T d(@NonNull a<?> aVar) {
        if (this.H) {
            return (T) g().d(aVar);
        }
        if (Q(aVar.f3166a, 2)) {
            this.f3167b = aVar.f3167b;
        }
        if (Q(aVar.f3166a, 262144)) {
            this.I = aVar.I;
        }
        if (Q(aVar.f3166a, 1048576)) {
            this.P = aVar.P;
        }
        if (Q(aVar.f3166a, 4)) {
            this.f3168c = aVar.f3168c;
        }
        if (Q(aVar.f3166a, 8)) {
            this.f3169d = aVar.f3169d;
        }
        if (Q(aVar.f3166a, 16)) {
            this.f3170e = aVar.f3170e;
            this.f3171f = 0;
            this.f3166a &= -33;
        }
        if (Q(aVar.f3166a, 32)) {
            this.f3171f = aVar.f3171f;
            this.f3170e = null;
            this.f3166a &= -17;
        }
        if (Q(aVar.f3166a, 64)) {
            this.f3172g = aVar.f3172g;
            this.f3173i = 0;
            this.f3166a &= -129;
        }
        if (Q(aVar.f3166a, 128)) {
            this.f3173i = aVar.f3173i;
            this.f3172g = null;
            this.f3166a &= -65;
        }
        if (Q(aVar.f3166a, 256)) {
            this.f3174k = aVar.f3174k;
        }
        if (Q(aVar.f3166a, 512)) {
            this.f3176p = aVar.f3176p;
            this.f3175o = aVar.f3175o;
        }
        if (Q(aVar.f3166a, 1024)) {
            this.f3177q = aVar.f3177q;
        }
        if (Q(aVar.f3166a, 4096)) {
            this.f3184z = aVar.f3184z;
        }
        if (Q(aVar.f3166a, 8192)) {
            this.f3180v = aVar.f3180v;
            this.f3181w = 0;
            this.f3166a &= -16385;
        }
        if (Q(aVar.f3166a, 16384)) {
            this.f3181w = aVar.f3181w;
            this.f3180v = null;
            this.f3166a &= -8193;
        }
        if (Q(aVar.f3166a, 32768)) {
            this.B = aVar.B;
        }
        if (Q(aVar.f3166a, 65536)) {
            this.f3179s = aVar.f3179s;
        }
        if (Q(aVar.f3166a, 131072)) {
            this.f3178r = aVar.f3178r;
        }
        if (Q(aVar.f3166a, 2048)) {
            this.f3183y.putAll(aVar.f3183y);
            this.M = aVar.M;
        }
        if (Q(aVar.f3166a, 524288)) {
            this.L = aVar.L;
        }
        if (!this.f3179s) {
            this.f3183y.clear();
            int i11 = this.f3166a & (-2049);
            this.f3178r = false;
            this.f3166a = i11 & (-131073);
            this.M = true;
        }
        this.f3166a |= aVar.f3166a;
        this.f3182x.d(aVar.f3182x);
        return (T) l0();
    }

    @NonNull
    public T e() {
        if (this.A && !this.H) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.H = true;
        return (T) X();
    }

    @NonNull
    final T e0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull y.h<Bitmap> hVar) {
        if (this.H) {
            return (T) g().e0(downsampleStrategy, hVar);
        }
        m(downsampleStrategy);
        return (T) t0(hVar, false);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.f3167b, this.f3167b) == 0 && this.f3171f == aVar.f3171f && j.d(this.f3170e, aVar.f3170e) && this.f3173i == aVar.f3173i && j.d(this.f3172g, aVar.f3172g) && this.f3181w == aVar.f3181w && j.d(this.f3180v, aVar.f3180v) && this.f3174k == aVar.f3174k && this.f3175o == aVar.f3175o && this.f3176p == aVar.f3176p && this.f3178r == aVar.f3178r && this.f3179s == aVar.f3179s && this.I == aVar.I && this.L == aVar.L && this.f3168c.equals(aVar.f3168c) && this.f3169d == aVar.f3169d && this.f3182x.equals(aVar.f3182x) && this.f3183y.equals(aVar.f3183y) && this.f3184z.equals(aVar.f3184z) && j.d(this.f3177q, aVar.f3177q) && j.d(this.B, aVar.B);
    }

    @NonNull
    @CheckResult
    public T f() {
        return (T) q0(DownsampleStrategy.f2987e, new com.bumptech.glide.load.resource.bitmap.j());
    }

    @NonNull
    @CheckResult
    public T f0(int i11, int i12) {
        if (this.H) {
            return (T) g().f0(i11, i12);
        }
        this.f3176p = i11;
        this.f3175o = i12;
        this.f3166a |= 512;
        return (T) l0();
    }

    @Override // 
    @CheckResult
    public T g() {
        try {
            T t11 = (T) super.clone();
            y.e eVar = new y.e();
            t11.f3182x = eVar;
            eVar.d(this.f3182x);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t11.f3183y = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.f3183y);
            t11.A = false;
            t11.H = false;
            return t11;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    @NonNull
    @CheckResult
    public T g0(@DrawableRes int i11) {
        if (this.H) {
            return (T) g().g0(i11);
        }
        this.f3173i = i11;
        int i12 = this.f3166a | 128;
        this.f3172g = null;
        this.f3166a = i12 & (-65);
        return (T) l0();
    }

    @NonNull
    @CheckResult
    public T h(@NonNull Class<?> cls) {
        if (this.H) {
            return (T) g().h(cls);
        }
        this.f3184z = (Class) r0.i.d(cls);
        this.f3166a |= 4096;
        return (T) l0();
    }

    @NonNull
    @CheckResult
    public T h0(@Nullable Drawable drawable) {
        if (this.H) {
            return (T) g().h0(drawable);
        }
        this.f3172g = drawable;
        int i11 = this.f3166a | 64;
        this.f3173i = 0;
        this.f3166a = i11 & (-129);
        return (T) l0();
    }

    public int hashCode() {
        return j.p(this.B, j.p(this.f3177q, j.p(this.f3184z, j.p(this.f3183y, j.p(this.f3182x, j.p(this.f3169d, j.p(this.f3168c, j.q(this.L, j.q(this.I, j.q(this.f3179s, j.q(this.f3178r, j.o(this.f3176p, j.o(this.f3175o, j.q(this.f3174k, j.p(this.f3180v, j.o(this.f3181w, j.p(this.f3172g, j.o(this.f3173i, j.p(this.f3170e, j.o(this.f3171f, j.l(this.f3167b)))))))))))))))))))));
    }

    @NonNull
    @CheckResult
    public T i0(@NonNull Priority priority) {
        if (this.H) {
            return (T) g().i0(priority);
        }
        this.f3169d = (Priority) r0.i.d(priority);
        this.f3166a |= 8;
        return (T) l0();
    }

    @NonNull
    @CheckResult
    public T j(@NonNull com.bumptech.glide.load.engine.h hVar) {
        if (this.H) {
            return (T) g().j(hVar);
        }
        this.f3168c = (com.bumptech.glide.load.engine.h) r0.i.d(hVar);
        this.f3166a |= 4;
        return (T) l0();
    }

    @NonNull
    @CheckResult
    public T k() {
        return (T) m0(j0.g.f79704b, Boolean.TRUE);
    }

    @NonNull
    protected final T l0() {
        if (this.A) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) k0();
    }

    @NonNull
    @CheckResult
    public T m(@NonNull DownsampleStrategy downsampleStrategy) {
        return (T) m0(DownsampleStrategy.f2990h, r0.i.d(downsampleStrategy));
    }

    @NonNull
    @CheckResult
    public <Y> T m0(@NonNull y.d<Y> dVar, @NonNull Y y11) {
        if (this.H) {
            return (T) g().m0(dVar, y11);
        }
        r0.i.d(dVar);
        r0.i.d(y11);
        this.f3182x.e(dVar, y11);
        return (T) l0();
    }

    @NonNull
    @CheckResult
    public T n(@DrawableRes int i11) {
        if (this.H) {
            return (T) g().n(i11);
        }
        this.f3171f = i11;
        int i12 = this.f3166a | 32;
        this.f3170e = null;
        this.f3166a = i12 & (-17);
        return (T) l0();
    }

    @NonNull
    @CheckResult
    public T n0(@NonNull y.b bVar) {
        if (this.H) {
            return (T) g().n0(bVar);
        }
        this.f3177q = (y.b) r0.i.d(bVar);
        this.f3166a |= 1024;
        return (T) l0();
    }

    @NonNull
    public final com.bumptech.glide.load.engine.h o() {
        return this.f3168c;
    }

    @NonNull
    @CheckResult
    public T o0(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        if (this.H) {
            return (T) g().o0(f11);
        }
        if (f11 < 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f3167b = f11;
        this.f3166a |= 2;
        return (T) l0();
    }

    @NonNull
    @CheckResult
    public T p0(boolean z11) {
        if (this.H) {
            return (T) g().p0(true);
        }
        this.f3174k = !z11;
        this.f3166a |= 256;
        return (T) l0();
    }

    @NonNull
    @CheckResult
    final T q0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull y.h<Bitmap> hVar) {
        if (this.H) {
            return (T) g().q0(downsampleStrategy, hVar);
        }
        m(downsampleStrategy);
        return (T) s0(hVar);
    }

    public final int r() {
        return this.f3171f;
    }

    @NonNull
    <Y> T r0(@NonNull Class<Y> cls, @NonNull y.h<Y> hVar, boolean z11) {
        if (this.H) {
            return (T) g().r0(cls, hVar, z11);
        }
        r0.i.d(cls);
        r0.i.d(hVar);
        this.f3183y.put(cls, hVar);
        int i11 = this.f3166a | 2048;
        this.f3179s = true;
        int i12 = i11 | 65536;
        this.f3166a = i12;
        this.M = false;
        if (z11) {
            this.f3166a = i12 | 131072;
            this.f3178r = true;
        }
        return (T) l0();
    }

    @Nullable
    public final Drawable s() {
        return this.f3170e;
    }

    @NonNull
    @CheckResult
    public T s0(@NonNull y.h<Bitmap> hVar) {
        return (T) t0(hVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    T t0(@NonNull y.h<Bitmap> hVar, boolean z11) {
        if (this.H) {
            return (T) g().t0(hVar, z11);
        }
        t tVar = new t(hVar, z11);
        r0(Bitmap.class, hVar, z11);
        r0(Drawable.class, tVar, z11);
        r0(BitmapDrawable.class, tVar.c(), z11);
        r0(GifDrawable.class, new j0.e(hVar), z11);
        return (T) l0();
    }

    @Nullable
    public final Drawable u() {
        return this.f3180v;
    }

    @NonNull
    @CheckResult
    public T u0(@NonNull y.h<Bitmap>... hVarArr) {
        return hVarArr.length > 1 ? (T) t0(new y.c(hVarArr), true) : hVarArr.length == 1 ? (T) s0(hVarArr[0]) : (T) l0();
    }

    public final int v() {
        return this.f3181w;
    }

    @NonNull
    @CheckResult
    public T v0(boolean z11) {
        if (this.H) {
            return (T) g().v0(z11);
        }
        this.P = z11;
        this.f3166a |= 1048576;
        return (T) l0();
    }

    public final boolean w() {
        return this.L;
    }

    @NonNull
    public final y.e x() {
        return this.f3182x;
    }

    public final int y() {
        return this.f3175o;
    }

    public final int z() {
        return this.f3176p;
    }

    private T k0() {
        return this;
    }
}
