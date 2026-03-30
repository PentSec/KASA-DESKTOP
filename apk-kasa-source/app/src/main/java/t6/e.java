package t6;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.app.FrameMetricsAggregator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import r6.a;
import r6.k;

/* JADX INFO: compiled from: ViewPropertyAnimatorPreHC.java */
/* JADX INFO: loaded from: classes3.dex */
class e extends t6.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u6.a f89945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference<View> f89946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f89947d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Interpolator f89951h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89948e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f89949f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f89950g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f89952i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a.InterfaceC0699a f89953j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f89954k = new b(this, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList<c> f89955l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Runnable f89956m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HashMap<r6.a, d> f89957n = new HashMap<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorPreHC.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.n();
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorPreHC.java */
    private class b implements a.InterfaceC0699a, k.g {
        private b() {
        }

        @Override // r6.a.InterfaceC0699a
        public void a(r6.a aVar) {
            if (e.this.f89953j != null) {
                e.this.f89953j.a(aVar);
            }
        }

        @Override // r6.a.InterfaceC0699a
        public void b(r6.a aVar) {
            if (e.this.f89953j != null) {
                e.this.f89953j.b(aVar);
            }
        }

        @Override // r6.a.InterfaceC0699a
        public void c(r6.a aVar) {
            if (e.this.f89953j != null) {
                e.this.f89953j.c(aVar);
            }
            e.this.f89957n.remove(aVar);
            if (e.this.f89957n.isEmpty()) {
                e.this.f89953j = null;
            }
        }

        @Override // r6.a.InterfaceC0699a
        public void d(r6.a aVar) {
            if (e.this.f89953j != null) {
                e.this.f89953j.d(aVar);
            }
        }

        @Override // r6.k.g
        public void e(k kVar) {
            View view;
            float fB = kVar.B();
            d dVar = (d) e.this.f89957n.get(kVar);
            if ((dVar.f89963a & FrameMetricsAggregator.EVERY_DURATION) != 0 && (view = (View) e.this.f89946c.get()) != null) {
                view.invalidate();
            }
            ArrayList<c> arrayList = dVar.f89964b;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    c cVar = arrayList.get(i11);
                    e.this.m(cVar.f89960a, cVar.f89961b + (cVar.f89962c * fB));
                }
            }
            View view2 = (View) e.this.f89946c.get();
            if (view2 != null) {
                view2.invalidate();
            }
        }

        /* synthetic */ b(e eVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorPreHC.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f89960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f89961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f89962c;

        c(int i11, float f11, float f12) {
            this.f89960a = i11;
            this.f89961b = f11;
            this.f89962c = f12;
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorPreHC.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f89963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<c> f89964b;

        d(int i11, ArrayList<c> arrayList) {
            this.f89963a = i11;
            this.f89964b = arrayList;
        }

        boolean a(int i11) {
            ArrayList<c> arrayList;
            if ((this.f89963a & i11) != 0 && (arrayList = this.f89964b) != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    if (this.f89964b.get(i12).f89960a == i11) {
                        this.f89964b.remove(i12);
                        this.f89963a = (~i11) & this.f89963a;
                        return true;
                    }
                }
            }
            return false;
        }
    }

    e(View view) {
        this.f89946c = new WeakReference<>(view);
        this.f89945b = u6.a.N(view);
    }

    private void j(int i11, float f11) {
        float fL = l(i11);
        k(i11, fL, f11 - fL);
    }

    private void k(int i11, float f11, float f12) {
        r6.a next;
        if (this.f89957n.size() > 0) {
            Iterator<r6.a> it = this.f89957n.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d dVar = this.f89957n.get(next);
                if (dVar.a(i11) && dVar.f89963a == 0) {
                    break;
                }
            }
            if (next != null) {
                next.cancel();
            }
        }
        this.f89955l.add(new c(i11, f11, f12));
        View view = this.f89946c.get();
        if (view != null) {
            view.removeCallbacks(this.f89956m);
            view.post(this.f89956m);
        }
    }

    private float l(int i11) {
        if (i11 == 1) {
            return this.f89945b.s();
        }
        if (i11 == 2) {
            return this.f89945b.u();
        }
        if (i11 == 4) {
            return this.f89945b.m();
        }
        if (i11 == 8) {
            return this.f89945b.n();
        }
        if (i11 == 16) {
            return this.f89945b.h();
        }
        if (i11 == 32) {
            return this.f89945b.j();
        }
        if (i11 == 64) {
            return this.f89945b.k();
        }
        if (i11 == 128) {
            return this.f89945b.v();
        }
        if (i11 == 256) {
            return this.f89945b.w();
        }
        if (i11 != 512) {
            return 0.0f;
        }
        return this.f89945b.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i11, float f11) {
        if (i11 == 1) {
            this.f89945b.H(f11);
            return;
        }
        if (i11 == 2) {
            this.f89945b.J(f11);
            return;
        }
        if (i11 == 4) {
            this.f89945b.F(f11);
            return;
        }
        if (i11 == 8) {
            this.f89945b.G(f11);
            return;
        }
        if (i11 == 16) {
            this.f89945b.C(f11);
            return;
        }
        if (i11 == 32) {
            this.f89945b.D(f11);
            return;
        }
        if (i11 == 64) {
            this.f89945b.E(f11);
            return;
        }
        if (i11 == 128) {
            this.f89945b.K(f11);
        } else if (i11 == 256) {
            this.f89945b.L(f11);
        } else {
            if (i11 != 512) {
                return;
            }
            this.f89945b.z(f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        k kVarF = k.F(1.0f);
        ArrayList arrayList = (ArrayList) this.f89955l.clone();
        this.f89955l.clear();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 |= ((c) arrayList.get(i12)).f89960a;
        }
        this.f89957n.put(kVarF, new d(i11, arrayList));
        kVarF.v(this.f89954k);
        kVarF.d(this.f89954k);
        if (this.f89950g) {
            kVarF.M(this.f89949f);
        }
        if (this.f89948e) {
            kVarF.H(this.f89947d);
        }
        if (this.f89952i) {
            kVarF.K(this.f89951h);
        }
        kVarF.O();
    }

    @Override // t6.b
    public t6.b b(long j11) {
        if (j11 >= 0) {
            this.f89948e = true;
            this.f89947d = j11;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j11);
    }

    @Override // t6.b
    public t6.b c(float f11) {
        j(2, f11);
        return this;
    }
}
