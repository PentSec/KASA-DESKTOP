package com.tplink.hellotp.ui.tab.impl;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: ValueAnimatorCompat.java */
/* JADX INFO: loaded from: classes3.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f22927a;

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    class a implements g.InterfaceC0357b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f22928a;

        a(e eVar) {
            this.f22928a = eVar;
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.g.InterfaceC0357b
        public void a() {
            this.f22928a.a(b.this);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.ui.tab.impl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    class C0356b implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f22930a;

        C0356b(c cVar) {
            this.f22930a = cVar;
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.g.a
        public void a() {
            this.f22930a.c(b.this);
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.g.a
        public void onAnimationCancel() {
            this.f22930a.b(b.this);
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.g.a
        public void onAnimationEnd() {
            this.f22930a.a(b.this);
        }
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    interface c {
        void a(b bVar);

        void b(b bVar);

        void c(b bVar);
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    interface e {
        void a(b bVar);
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    interface f {
        b createAnimator();
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    static abstract class g {

        /* JADX INFO: compiled from: ValueAnimatorCompat.java */
        interface a {
            void a();

            void onAnimationCancel();

            void onAnimationEnd();
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.ui.tab.impl.b$g$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ValueAnimatorCompat.java */
        interface InterfaceC0357b {
            void a();
        }

        g() {
        }

        abstract void a();

        abstract float b();

        abstract int c();

        abstract long d();

        abstract boolean e();

        abstract void f(int i11);

        abstract void g(float f11, float f12);

        abstract void h(int i11, int i12);

        abstract void i(Interpolator interpolator);

        abstract void j(a aVar);

        abstract void k(InterfaceC0357b interfaceC0357b);

        abstract void l();
    }

    b(g gVar) {
        this.f22927a = gVar;
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.f22927a.j(new C0356b(cVar));
        } else {
            this.f22927a.j(null);
        }
    }

    public void b(e eVar) {
        if (eVar != null) {
            this.f22927a.k(new a(eVar));
        } else {
            this.f22927a.k(null);
        }
    }

    public void c() {
        this.f22927a.a();
    }

    public float d() {
        return this.f22927a.b();
    }

    public int e() {
        return this.f22927a.c();
    }

    public long f() {
        return this.f22927a.d();
    }

    public boolean g() {
        return this.f22927a.e();
    }

    public void h(int i11) {
        this.f22927a.f(i11);
    }

    public void i(float f11, float f12) {
        this.f22927a.g(f11, f12);
    }

    public void j(int i11, int i12) {
        this.f22927a.h(i11, i12);
    }

    public void k(Interpolator interpolator) {
        this.f22927a.i(interpolator);
    }

    public void l() {
        this.f22927a.l();
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    static class d implements c {
        d() {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.c
        public void b(b bVar) {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.c
        public void c(b bVar) {
        }
    }
}
