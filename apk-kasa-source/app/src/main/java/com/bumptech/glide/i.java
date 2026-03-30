package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import l0.a;
import l0.k;

/* JADX INFO: compiled from: RequestManager.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements ComponentCallbacks2, l0.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final com.bumptech.glide.request.g f2719q = com.bumptech.glide.request.g.x0(Bitmap.class).X();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final com.bumptech.glide.request.g f2720r = com.bumptech.glide.request.g.x0(GifDrawable.class).X();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final com.bumptech.glide.request.g f2721s = com.bumptech.glide.request.g.y0(com.bumptech.glide.load.engine.h.f2866c).i0(Priority.LOW).p0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.bumptech.glide.c f2722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f2723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final l0.e f2724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    private final l0.j f2725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    private final l0.i f2726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    private final k f2727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f2728g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l0.a f2729i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CopyOnWriteArrayList<com.bumptech.glide.request.f<Object>> f2730k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @GuardedBy("this")
    private com.bumptech.glide.request.g f2731o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2732p;

    /* JADX INFO: compiled from: RequestManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.f2724c.a(iVar);
        }
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private class c implements a.InterfaceC0592a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @GuardedBy("RequestManager.this")
        private final l0.j f2734a;

        c(@NonNull l0.j jVar) {
            this.f2734a = jVar;
        }

        @Override // l0.a.InterfaceC0592a
        public void a(boolean z11) {
            if (z11) {
                synchronized (i.this) {
                    this.f2734a.e();
                }
            }
        }
    }

    public i(@NonNull com.bumptech.glide.c cVar, @NonNull l0.e eVar, @NonNull l0.i iVar, @NonNull Context context) {
        this(cVar, eVar, iVar, new l0.j(), cVar.g(), context);
    }

    private void D(@NonNull o0.k<?> kVar) {
        boolean zC = C(kVar);
        com.bumptech.glide.request.d request = kVar.getRequest();
        if (zC || this.f2722a.p(kVar) || request == null) {
            return;
        }
        kVar.i(null);
        request.clear();
    }

    private synchronized void E(@NonNull com.bumptech.glide.request.g gVar) {
        this.f2731o = this.f2731o.d(gVar);
    }

    protected synchronized void A(@NonNull com.bumptech.glide.request.g gVar) {
        this.f2731o = gVar.g().e();
    }

    synchronized void B(@NonNull o0.k<?> kVar, @NonNull com.bumptech.glide.request.d dVar) {
        this.f2727f.f(kVar);
        this.f2725d.g(dVar);
    }

    synchronized boolean C(@NonNull o0.k<?> kVar) {
        com.bumptech.glide.request.d request = kVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f2725d.a(request)) {
            return false;
        }
        this.f2727f.j(kVar);
        kVar.i(null);
        return true;
    }

    @NonNull
    public synchronized i a(@NonNull com.bumptech.glide.request.g gVar) {
        E(gVar);
        return this;
    }

    @NonNull
    @CheckResult
    public <ResourceType> h<ResourceType> c(@NonNull Class<ResourceType> cls) {
        return new h<>(this.f2722a, this, cls, this.f2723b);
    }

    @NonNull
    @CheckResult
    public h<Bitmap> f() {
        return c(Bitmap.class).d(f2719q);
    }

    @NonNull
    @CheckResult
    public h<Drawable> j() {
        return c(Drawable.class);
    }

    public void l(@NonNull View view) {
        m(new b(view));
    }

    public void m(@Nullable o0.k<?> kVar) {
        if (kVar == null) {
            return;
        }
        D(kVar);
    }

    List<com.bumptech.glide.request.f<Object>> n() {
        return this.f2730k;
    }

    synchronized com.bumptech.glide.request.g o() {
        return this.f2731o;
    }

    @Override // l0.f
    public synchronized void onDestroy() {
        this.f2727f.onDestroy();
        Iterator<o0.k<?>> it = this.f2727f.c().iterator();
        while (it.hasNext()) {
            m(it.next());
        }
        this.f2727f.a();
        this.f2725d.b();
        this.f2724c.b(this);
        this.f2724c.b(this.f2729i);
        r0.j.w(this.f2728g);
        this.f2722a.s(this);
    }

    @Override // l0.f
    public synchronized void onStart() {
        z();
        this.f2727f.onStart();
    }

    @Override // l0.f
    public synchronized void onStop() {
        y();
        this.f2727f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        if (i11 == 60 && this.f2732p) {
            x();
        }
    }

    @NonNull
    <T> j<?, T> p(Class<T> cls) {
        return this.f2722a.i().e(cls);
    }

    @NonNull
    @CheckResult
    public h<Drawable> q(@Nullable Bitmap bitmap) {
        return j().L0(bitmap);
    }

    @NonNull
    @CheckResult
    public h<Drawable> r(@Nullable Drawable drawable) {
        return j().M0(drawable);
    }

    @NonNull
    @CheckResult
    public h<Drawable> s(@Nullable File file) {
        return j().O0(file);
    }

    @NonNull
    @CheckResult
    public h<Drawable> t(@Nullable @DrawableRes @RawRes Integer num) {
        return j().P0(num);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f2725d + ", treeNode=" + this.f2726e + "}";
    }

    @NonNull
    @CheckResult
    public h<Drawable> u(@Nullable Object obj) {
        return j().Q0(obj);
    }

    @NonNull
    @CheckResult
    public h<Drawable> v(@Nullable String str) {
        return j().R0(str);
    }

    public synchronized void w() {
        this.f2725d.c();
    }

    public synchronized void x() {
        w();
        Iterator<i> it = this.f2726e.a().iterator();
        while (it.hasNext()) {
            it.next().w();
        }
    }

    public synchronized void y() {
        this.f2725d.d();
    }

    public synchronized void z() {
        this.f2725d.f();
    }

    i(com.bumptech.glide.c cVar, l0.e eVar, l0.i iVar, l0.j jVar, l0.b bVar, Context context) {
        this.f2727f = new k();
        a aVar = new a();
        this.f2728g = aVar;
        this.f2722a = cVar;
        this.f2724c = eVar;
        this.f2726e = iVar;
        this.f2725d = jVar;
        this.f2723b = context;
        l0.a aVarA = bVar.a(context.getApplicationContext(), new c(jVar));
        this.f2729i = aVarA;
        if (r0.j.r()) {
            r0.j.v(aVar);
        } else {
            eVar.a(this);
        }
        eVar.a(aVarA);
        this.f2730k = new CopyOnWriteArrayList<>(cVar.i().c());
        A(cVar.i().d());
        cVar.o(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private static class b extends o0.d<View, Object> {
        b(@NonNull View view) {
            super(view);
        }

        @Override // o0.d
        protected void j(@Nullable Drawable drawable) {
        }

        @Override // o0.k
        public void k(@Nullable Drawable drawable) {
        }

        @Override // o0.k
        public void h(@NonNull Object obj, @Nullable p0.d<? super Object> dVar) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
