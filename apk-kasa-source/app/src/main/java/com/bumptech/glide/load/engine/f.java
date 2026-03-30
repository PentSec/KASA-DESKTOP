package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.DecodeJob;
import d0.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class f<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n.a<?>> f2841a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<y.b> f2842b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.e f2843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f2844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class<?> f2847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DecodeJob.e f2848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y.e f2849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Class<?>, y.h<?>> f2850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class<Transcode> f2851k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2852l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2853m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y.b f2854n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Priority f2855o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h f2856p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2857q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2858r;

    f() {
    }

    void a() {
        this.f2843c = null;
        this.f2844d = null;
        this.f2854n = null;
        this.f2847g = null;
        this.f2851k = null;
        this.f2849i = null;
        this.f2855o = null;
        this.f2850j = null;
        this.f2856p = null;
        this.f2841a.clear();
        this.f2852l = false;
        this.f2842b.clear();
        this.f2853m = false;
    }

    a0.b b() {
        return this.f2843c.b();
    }

    List<y.b> c() {
        if (!this.f2853m) {
            this.f2853m = true;
            this.f2842b.clear();
            List<n.a<?>> listG = g();
            int size = listG.size();
            for (int i11 = 0; i11 < size; i11++) {
                n.a<?> aVar = listG.get(i11);
                if (!this.f2842b.contains(aVar.f74156a)) {
                    this.f2842b.add(aVar.f74156a);
                }
                for (int i12 = 0; i12 < aVar.f74157b.size(); i12++) {
                    if (!this.f2842b.contains(aVar.f74157b.get(i12))) {
                        this.f2842b.add(aVar.f74157b.get(i12));
                    }
                }
            }
        }
        return this.f2842b;
    }

    b0.a d() {
        return this.f2848h.a();
    }

    h e() {
        return this.f2856p;
    }

    int f() {
        return this.f2846f;
    }

    List<n.a<?>> g() {
        if (!this.f2852l) {
            this.f2852l = true;
            this.f2841a.clear();
            List listI = this.f2843c.i().i(this.f2844d);
            int size = listI.size();
            for (int i11 = 0; i11 < size; i11++) {
                n.a<?> aVarB = ((d0.n) listI.get(i11)).b(this.f2844d, this.f2845e, this.f2846f, this.f2849i);
                if (aVarB != null) {
                    this.f2841a.add(aVarB);
                }
            }
        }
        return this.f2841a;
    }

    <Data> q<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f2843c.i().h(cls, this.f2847g, this.f2851k);
    }

    Class<?> i() {
        return this.f2844d.getClass();
    }

    List<d0.n<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f2843c.i().i(file);
    }

    y.e k() {
        return this.f2849i;
    }

    Priority l() {
        return this.f2855o;
    }

    List<Class<?>> m() {
        return this.f2843c.i().j(this.f2844d.getClass(), this.f2847g, this.f2851k);
    }

    <Z> y.g<Z> n(s<Z> sVar) {
        return this.f2843c.i().k(sVar);
    }

    y.b o() {
        return this.f2854n;
    }

    <X> y.a<X> p(X x11) throws Registry.NoSourceEncoderAvailableException {
        return this.f2843c.i().m(x11);
    }

    Class<?> q() {
        return this.f2851k;
    }

    <Z> y.h<Z> r(Class<Z> cls) {
        y.h<Z> hVar = (y.h) this.f2850j.get(cls);
        if (hVar == null) {
            Iterator<Map.Entry<Class<?>, y.h<?>>> it = this.f2850j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, y.h<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    hVar = (y.h) next.getValue();
                    break;
                }
            }
        }
        if (hVar != null) {
            return hVar;
        }
        if (!this.f2850j.isEmpty() || !this.f2857q) {
            return f0.l.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int s() {
        return this.f2845e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void u(com.bumptech.glide.e eVar, Object obj, y.b bVar, int i11, int i12, h hVar, Class<?> cls, Class<R> cls2, Priority priority, y.e eVar2, Map<Class<?>, y.h<?>> map, boolean z11, boolean z12, DecodeJob.e eVar3) {
        this.f2843c = eVar;
        this.f2844d = obj;
        this.f2854n = bVar;
        this.f2845e = i11;
        this.f2846f = i12;
        this.f2856p = hVar;
        this.f2847g = cls;
        this.f2848h = eVar3;
        this.f2851k = cls2;
        this.f2855o = priority;
        this.f2849i = eVar2;
        this.f2850j = map;
        this.f2857q = z11;
        this.f2858r = z12;
    }

    boolean v(s<?> sVar) {
        return this.f2843c.i().n(sVar);
    }

    boolean w() {
        return this.f2858r;
    }

    boolean x(y.b bVar) {
        List<n.a<?>> listG = g();
        int size = listG.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (listG.get(i11).f74156a.equals(bVar)) {
                return true;
            }
        }
        return false;
    }
}
