package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import d0.n;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class w implements e, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<?> f2969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f2970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f2972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f2973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile n.a<?> f2974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f2975g;

    /* JADX INFO: compiled from: SourceGenerator.java */
    class a implements d.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n.a f2976a;

        a(n.a aVar) {
            this.f2976a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void b(@Nullable Object obj) {
            if (w.this.g(this.f2976a)) {
                w.this.h(this.f2976a, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(@NonNull Exception exc) {
            if (w.this.g(this.f2976a)) {
                w.this.i(this.f2976a, exc);
            }
        }
    }

    w(f<?> fVar, e.a aVar) {
        this.f2969a = fVar;
        this.f2970b = aVar;
    }

    private void e(Object obj) {
        long jB = r0.e.b();
        try {
            y.a<X> aVarP = this.f2969a.p(obj);
            d dVar = new d(aVarP, obj, this.f2969a.k());
            this.f2975g = new c(this.f2974f.f74156a, this.f2969a.o());
            this.f2969a.d().a(this.f2975g, dVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f2975g + ", data: " + obj + ", encoder: " + aVarP + ", duration: " + r0.e.a(jB));
            }
            this.f2974f.f74158c.a();
            this.f2972d = new b(Collections.singletonList(this.f2974f.f74156a), this.f2969a, this);
        } catch (Throwable th2) {
            this.f2974f.f74158c.a();
            throw th2;
        }
    }

    private boolean f() {
        return this.f2971c < this.f2969a.g().size();
    }

    private void j(n.a<?> aVar) {
        this.f2974f.f74158c.e(this.f2969a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean a() {
        Object obj = this.f2973e;
        if (obj != null) {
            this.f2973e = null;
            e(obj);
        }
        b bVar = this.f2972d;
        if (bVar != null && bVar.a()) {
            return true;
        }
        this.f2972d = null;
        this.f2974f = null;
        boolean z11 = false;
        while (!z11 && f()) {
            List<n.a<?>> listG = this.f2969a.g();
            int i11 = this.f2971c;
            this.f2971c = i11 + 1;
            this.f2974f = listG.get(i11);
            if (this.f2974f != null && (this.f2969a.e().c(this.f2974f.f74158c.d()) || this.f2969a.t(this.f2974f.f74158c.getDataClass()))) {
                j(this.f2974f);
                z11 = true;
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void b(y.b bVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        this.f2970b.b(bVar, exc, dVar, this.f2974f.f74158c.d());
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(y.b bVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, y.b bVar2) {
        this.f2970b.c(bVar, obj, dVar, this.f2974f.f74158c.d(), bVar);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        n.a<?> aVar = this.f2974f;
        if (aVar != null) {
            aVar.f74158c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    boolean g(n.a<?> aVar) {
        n.a<?> aVar2 = this.f2974f;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(n.a<?> aVar, Object obj) {
        h hVarE = this.f2969a.e();
        if (obj != null && hVarE.c(aVar.f74158c.d())) {
            this.f2973e = obj;
            this.f2970b.d();
        } else {
            e.a aVar2 = this.f2970b;
            y.b bVar = aVar.f74156a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.f74158c;
            aVar2.c(bVar, obj, dVar, dVar.d(), this.f2975g);
        }
    }

    void i(n.a<?> aVar, @NonNull Exception exc) {
        e.a aVar2 = this.f2970b;
        c cVar = this.f2975g;
        com.bumptech.glide.load.data.d<?> dVar = aVar.f74158c;
        aVar2.b(cVar, exc, dVar, dVar.d());
    }
}
