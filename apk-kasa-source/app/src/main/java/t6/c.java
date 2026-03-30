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

/* JADX INFO: compiled from: ViewPropertyAnimatorHC.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends t6.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<View> f89925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f89926c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Interpolator f89930g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f89927d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f89928e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f89929f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f89931h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a.InterfaceC0699a f89932i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f89933j = new b(this, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<C0735c> f89934k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Runnable f89935l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap<r6.a, d> f89936m = new HashMap<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorHC.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.n();
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorHC.java */
    private class b implements a.InterfaceC0699a, k.g {
        private b() {
        }

        @Override // r6.a.InterfaceC0699a
        public void a(r6.a aVar) {
            if (c.this.f89932i != null) {
                c.this.f89932i.a(aVar);
            }
        }

        @Override // r6.a.InterfaceC0699a
        public void b(r6.a aVar) {
            if (c.this.f89932i != null) {
                c.this.f89932i.b(aVar);
            }
        }

        @Override // r6.a.InterfaceC0699a
        public void c(r6.a aVar) {
            if (c.this.f89932i != null) {
                c.this.f89932i.c(aVar);
            }
            c.this.f89936m.remove(aVar);
            if (c.this.f89936m.isEmpty()) {
                c.this.f89932i = null;
            }
        }

        @Override // r6.a.InterfaceC0699a
        public void d(r6.a aVar) {
            if (c.this.f89932i != null) {
                c.this.f89932i.d(aVar);
            }
        }

        @Override // r6.k.g
        public void e(k kVar) {
            View view;
            float fB = kVar.B();
            d dVar = (d) c.this.f89936m.get(kVar);
            if ((dVar.f89942a & FrameMetricsAggregator.EVERY_DURATION) != 0 && (view = (View) c.this.f89925b.get()) != null) {
                view.invalidate();
            }
            ArrayList<C0735c> arrayList = dVar.f89943b;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C0735c c0735c = arrayList.get(i11);
                    c.this.m(c0735c.f89939a, c0735c.f89940b + (c0735c.f89941c * fB));
                }
            }
            View view2 = (View) c.this.f89925b.get();
            if (view2 != null) {
                view2.invalidate();
            }
        }

        /* synthetic */ b(c cVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: t6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewPropertyAnimatorHC.java */
    private static class C0735c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f89939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f89940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f89941c;

        C0735c(int i11, float f11, float f12) {
            this.f89939a = i11;
            this.f89940b = f11;
            this.f89941c = f12;
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorHC.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f89942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0735c> f89943b;

        d(int i11, ArrayList<C0735c> arrayList) {
            this.f89942a = i11;
            this.f89943b = arrayList;
        }

        boolean a(int i11) {
            ArrayList<C0735c> arrayList;
            if ((this.f89942a & i11) != 0 && (arrayList = this.f89943b) != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    if (this.f89943b.get(i12).f89939a == i11) {
                        this.f89943b.remove(i12);
                        this.f89942a = (~i11) & this.f89942a;
                        return true;
                    }
                }
            }
            return false;
        }
    }

    c(View view) {
        this.f89925b = new WeakReference<>(view);
    }

    private void j(int i11, float f11) {
        float fL = l(i11);
        k(i11, fL, f11 - fL);
    }

    private void k(int i11, float f11, float f12) {
        r6.a next;
        if (this.f89936m.size() > 0) {
            Iterator<r6.a> it = this.f89936m.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d dVar = this.f89936m.get(next);
                if (dVar.a(i11) && dVar.f89942a == 0) {
                    break;
                }
            }
            if (next != null) {
                next.cancel();
            }
        }
        this.f89934k.add(new C0735c(i11, f11, f12));
        View view = this.f89925b.get();
        if (view != null) {
            view.removeCallbacks(this.f89935l);
            view.post(this.f89935l);
        }
    }

    private float l(int i11) {
        View view = this.f89925b.get();
        if (view == null) {
            return 0.0f;
        }
        if (i11 == 1) {
            return view.getTranslationX();
        }
        if (i11 == 2) {
            return view.getTranslationY();
        }
        if (i11 == 4) {
            return view.getScaleX();
        }
        if (i11 == 8) {
            return view.getScaleY();
        }
        if (i11 == 16) {
            return view.getRotation();
        }
        if (i11 == 32) {
            return view.getRotationX();
        }
        if (i11 == 64) {
            return view.getRotationY();
        }
        if (i11 == 128) {
            return view.getX();
        }
        if (i11 == 256) {
            return view.getY();
        }
        if (i11 != 512) {
            return 0.0f;
        }
        return view.getAlpha();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i11, float f11) {
        View view = this.f89925b.get();
        if (view != null) {
            if (i11 == 1) {
                view.setTranslationX(f11);
                return;
            }
            if (i11 == 2) {
                view.setTranslationY(f11);
                return;
            }
            if (i11 == 4) {
                view.setScaleX(f11);
                return;
            }
            if (i11 == 8) {
                view.setScaleY(f11);
                return;
            }
            if (i11 == 16) {
                view.setRotation(f11);
                return;
            }
            if (i11 == 32) {
                view.setRotationX(f11);
                return;
            }
            if (i11 == 64) {
                view.setRotationY(f11);
                return;
            }
            if (i11 == 128) {
                view.setX(f11);
            } else if (i11 == 256) {
                view.setY(f11);
            } else {
                if (i11 != 512) {
                    return;
                }
                view.setAlpha(f11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        k kVarF = k.F(1.0f);
        ArrayList arrayList = (ArrayList) this.f89934k.clone();
        this.f89934k.clear();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 |= ((C0735c) arrayList.get(i12)).f89939a;
        }
        this.f89936m.put(kVarF, new d(i11, arrayList));
        kVarF.v(this.f89933j);
        kVarF.d(this.f89933j);
        if (this.f89929f) {
            kVarF.M(this.f89928e);
        }
        if (this.f89927d) {
            kVarF.H(this.f89926c);
        }
        if (this.f89931h) {
            kVarF.K(this.f89930g);
        }
        kVarF.O();
    }

    @Override // t6.b
    public t6.b b(long j11) {
        if (j11 >= 0) {
            this.f89927d = true;
            this.f89926c = j11;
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
