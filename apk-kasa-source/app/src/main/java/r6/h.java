package r6;

import android.view.View;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: compiled from: PreHoneycombCompat.java */
/* JADX INFO: loaded from: classes3.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static s6.c<View, Float> f87680a = new f(AppEnvironment.ALPHA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static s6.c<View, Float> f87681b = new g("pivotX");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static s6.c<View, Float> f87682c = new C0700h("pivotY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static s6.c<View, Float> f87683d = new i("translationX");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static s6.c<View, Float> f87684e = new j("translationY");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static s6.c<View, Float> f87685f = new k("rotation");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static s6.c<View, Float> f87686g = new l("rotationX");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static s6.c<View, Float> f87687h = new m("rotationY");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static s6.c<View, Float> f87688i = new n("scaleX");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static s6.c<View, Float> f87689j = new a("scaleY");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static s6.c<View, Integer> f87690k = new b("scrollX");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static s6.c<View, Integer> f87691l = new c("scrollY");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static s6.c<View, Float> f87692m = new d("x");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static s6.c<View, Float> f87693n = new e("y");

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class a extends s6.a<View> {
        a(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).n());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).G(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class b extends s6.b<View> {
        b(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer a(View view) {
            return Integer.valueOf(u6.a.N(view).o());
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class c extends s6.b<View> {
        c(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer a(View view) {
            return Integer.valueOf(u6.a.N(view).r());
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class d extends s6.a<View> {
        d(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).v());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).K(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class e extends s6.a<View> {
        e(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).w());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).L(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class f extends s6.a<View> {
        f(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).e());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).z(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class g extends s6.a<View> {
        g(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).f());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).A(f11);
        }
    }

    /* JADX INFO: renamed from: r6.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class C0700h extends s6.a<View> {
        C0700h(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).g());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).B(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class i extends s6.a<View> {
        i(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).s());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).H(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class j extends s6.a<View> {
        j(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).u());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).J(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class k extends s6.a<View> {
        k(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).h());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).C(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class l extends s6.a<View> {
        l(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).j());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).D(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class m extends s6.a<View> {
        m(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).k());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).E(f11);
        }
    }

    /* JADX INFO: compiled from: PreHoneycombCompat.java */
    static class n extends s6.a<View> {
        n(String str) {
            super(str);
        }

        @Override // s6.c
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(u6.a.N(view).m());
        }

        @Override // s6.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(View view, float f11) {
            u6.a.N(view).F(f11);
        }
    }
}
