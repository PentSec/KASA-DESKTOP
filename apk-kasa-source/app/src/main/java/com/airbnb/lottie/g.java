package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements Drawable.Callback, Animatable {
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f2313a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.airbnb.lottie.e f2314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.g f2315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<Object> f2319g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ArrayList<q> f2320i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f2321k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private ImageView.ScaleType f2322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private h.b f2323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private String f2324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private h.a f2325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2326s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private com.airbnb.lottie.model.layer.b f2327v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2328w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f2329x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2330y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f2331z;

    /* JADX INFO: compiled from: LottieDrawable.java */
    class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2332a;

        a(String str) {
            this.f2332a = str;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.X(this.f2332a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class b implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f2336c;

        b(String str, String str2, boolean z11) {
            this.f2334a = str;
            this.f2335b = str2;
            this.f2336c = z11;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.Y(this.f2334a, this.f2335b, this.f2336c);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class c implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2339b;

        c(int i11, int i12) {
            this.f2338a = i11;
            this.f2339b = i12;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.W(this.f2338a, this.f2339b);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class d implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f2341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f2342b;

        d(float f11, float f12) {
            this.f2341a = f11;
            this.f2342b = f12;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.Z(this.f2341a, this.f2342b);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class e implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2344a;

        e(int i11) {
            this.f2344a = i11;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.Q(this.f2344a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class f implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f2346a;

        f(float f11) {
            this.f2346a = f11;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.e0(this.f2346a);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieDrawable.java */
    class C0056g implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i.d f2348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f2349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.c f2350c;

        C0056g(i.d dVar, Object obj, o.c cVar) {
            this.f2348a = dVar;
            this.f2349b = obj;
            this.f2350c = cVar;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.d(this.f2348a, this.f2349b, this.f2350c);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class h implements ValueAnimator.AnimatorUpdateListener {
        h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (g.this.f2327v != null) {
                g.this.f2327v.G(g.this.f2315c.m());
            }
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class i implements q {
        i() {
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.I();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class j implements q {
        j() {
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.M();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class k implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2355a;

        k(int i11) {
            this.f2355a = i11;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.a0(this.f2355a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class l implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f2357a;

        l(float f11) {
            this.f2357a = f11;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.c0(this.f2357a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class m implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2359a;

        m(int i11) {
            this.f2359a = i11;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.T(this.f2359a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class n implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f2361a;

        n(float f11) {
            this.f2361a = f11;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.V(this.f2361a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class o implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2363a;

        o(String str) {
            this.f2363a = str;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.b0(this.f2363a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class p implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2365a;

        p(String str) {
            this.f2365a = str;
        }

        @Override // com.airbnb.lottie.g.q
        public void a(com.airbnb.lottie.e eVar) {
            g.this.U(this.f2365a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    private interface q {
        void a(com.airbnb.lottie.e eVar);
    }

    public g() {
        n.g gVar = new n.g();
        this.f2315c = gVar;
        this.f2316d = 1.0f;
        this.f2317e = true;
        this.f2318f = false;
        this.f2319g = new HashSet();
        this.f2320i = new ArrayList<>();
        h hVar = new h();
        this.f2321k = hVar;
        this.f2328w = 255;
        this.f2331z = true;
        this.A = false;
        gVar.addUpdateListener(hVar);
    }

    private void e() {
        this.f2327v = new com.airbnb.lottie.model.layer.b(this, m.s.a(this.f2314b), this.f2314b.j(), this.f2314b);
    }

    private void h(@NonNull Canvas canvas) {
        if (ImageView.ScaleType.FIT_XY == this.f2322o) {
            i(canvas);
        } else {
            j(canvas);
        }
    }

    private void i(Canvas canvas) {
        float f11;
        if (this.f2327v == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth = bounds.width() / this.f2314b.b().width();
        float fHeight = bounds.height() / this.f2314b.b().height();
        int iSave = -1;
        if (this.f2331z) {
            float fMin = Math.min(fWidth, fHeight);
            if (fMin < 1.0f) {
                f11 = 1.0f / fMin;
                fWidth /= f11;
                fHeight /= f11;
            } else {
                f11 = 1.0f;
            }
            if (f11 > 1.0f) {
                iSave = canvas.save();
                float fWidth2 = bounds.width() / 2.0f;
                float fHeight2 = bounds.height() / 2.0f;
                float f12 = fWidth2 * fMin;
                float f13 = fMin * fHeight2;
                canvas.translate(fWidth2 - f12, fHeight2 - f13);
                canvas.scale(f11, f11, f12, f13);
            }
        }
        this.f2313a.reset();
        this.f2313a.preScale(fWidth, fHeight);
        this.f2327v.d(canvas, this.f2313a, this.f2328w);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    private void j(Canvas canvas) {
        float f11;
        int iSave;
        if (this.f2327v == null) {
            return;
        }
        float f12 = this.f2316d;
        float fV = v(canvas);
        if (f12 > fV) {
            f11 = this.f2316d / fV;
        } else {
            fV = f12;
            f11 = 1.0f;
        }
        if (f11 > 1.0f) {
            iSave = canvas.save();
            float fWidth = this.f2314b.b().width() / 2.0f;
            float fHeight = this.f2314b.b().height() / 2.0f;
            float f13 = fWidth * fV;
            float f14 = fHeight * fV;
            canvas.translate((B() * fWidth) - f13, (B() * fHeight) - f14);
            canvas.scale(f11, f11, f13, f14);
        } else {
            iSave = -1;
        }
        this.f2313a.reset();
        this.f2313a.preScale(fV, fV);
        this.f2327v.d(canvas, this.f2313a, this.f2328w);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    private void n0() {
        if (this.f2314b == null) {
            return;
        }
        float fB = B();
        setBounds(0, 0, (int) (this.f2314b.b().width() * fB), (int) (this.f2314b.b().height() * fB));
    }

    @Nullable
    private Context o() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private h.a p() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f2325r == null) {
            this.f2325r = new h.a(getCallback(), null);
        }
        return this.f2325r;
    }

    private h.b s() {
        if (getCallback() == null) {
            return null;
        }
        h.b bVar = this.f2323p;
        if (bVar != null && !bVar.b(o())) {
            this.f2323p = null;
        }
        if (this.f2323p == null) {
            this.f2323p = new h.b(getCallback(), this.f2324q, null, this.f2314b.i());
        }
        return this.f2323p;
    }

    private float v(@NonNull Canvas canvas) {
        return Math.min(canvas.getWidth() / this.f2314b.b().width(), canvas.getHeight() / this.f2314b.b().height());
    }

    public int A() {
        return this.f2315c.getRepeatMode();
    }

    public float B() {
        return this.f2316d;
    }

    public float C() {
        return this.f2315c.u();
    }

    @Nullable
    public t D() {
        return null;
    }

    @Nullable
    public Typeface E(String str, String str2) {
        h.a aVarP = p();
        if (aVarP != null) {
            return aVarP.b(str, str2);
        }
        return null;
    }

    public boolean F() {
        n.g gVar = this.f2315c;
        if (gVar == null) {
            return false;
        }
        return gVar.isRunning();
    }

    public boolean G() {
        return this.f2330y;
    }

    public void H() {
        this.f2320i.clear();
        this.f2315c.w();
    }

    @MainThread
    public void I() {
        if (this.f2327v == null) {
            this.f2320i.add(new i());
            return;
        }
        if (this.f2317e || z() == 0) {
            this.f2315c.x();
        }
        if (this.f2317e) {
            return;
        }
        Q((int) (C() < 0.0f ? w() : u()));
        this.f2315c.k();
    }

    public void J() {
        this.f2315c.removeAllListeners();
    }

    public void K(Animator.AnimatorListener animatorListener) {
        this.f2315c.removeListener(animatorListener);
    }

    public List<i.d> L(i.d dVar) {
        if (this.f2327v == null) {
            n.f.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f2327v.g(dVar, 0, arrayList, new i.d(new String[0]));
        return arrayList;
    }

    @MainThread
    public void M() {
        if (this.f2327v == null) {
            this.f2320i.add(new j());
            return;
        }
        if (this.f2317e || z() == 0) {
            this.f2315c.B();
        }
        if (this.f2317e) {
            return;
        }
        Q((int) (C() < 0.0f ? w() : u()));
        this.f2315c.k();
    }

    public void N(boolean z11) {
        this.f2330y = z11;
    }

    public boolean O(com.airbnb.lottie.e eVar) {
        if (this.f2314b == eVar) {
            return false;
        }
        this.A = false;
        g();
        this.f2314b = eVar;
        e();
        this.f2315c.D(eVar);
        e0(this.f2315c.getAnimatedFraction());
        i0(this.f2316d);
        n0();
        Iterator it = new ArrayList(this.f2320i).iterator();
        while (it.hasNext()) {
            ((q) it.next()).a(eVar);
            it.remove();
        }
        this.f2320i.clear();
        eVar.u(this.f2329x);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable(null);
        imageView.setImageDrawable(this);
        return true;
    }

    public void P(com.airbnb.lottie.b bVar) {
        h.a aVar = this.f2325r;
        if (aVar != null) {
            aVar.c(bVar);
        }
    }

    public void Q(int i11) {
        if (this.f2314b == null) {
            this.f2320i.add(new e(i11));
        } else {
            this.f2315c.E(i11);
        }
    }

    public void R(com.airbnb.lottie.c cVar) {
        h.b bVar = this.f2323p;
        if (bVar != null) {
            bVar.d(cVar);
        }
    }

    public void S(@Nullable String str) {
        this.f2324q = str;
    }

    public void T(int i11) {
        if (this.f2314b == null) {
            this.f2320i.add(new m(i11));
        } else {
            this.f2315c.F(i11 + 0.99f);
        }
    }

    public void U(String str) {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar == null) {
            this.f2320i.add(new p(str));
            return;
        }
        i.g gVarK = eVar.k(str);
        if (gVarK != null) {
            T((int) (gVarK.f77668b + gVarK.f77669c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void V(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar == null) {
            this.f2320i.add(new n(f11));
        } else {
            T((int) n.i.j(eVar.o(), this.f2314b.f(), f11));
        }
    }

    public void W(int i11, int i12) {
        if (this.f2314b == null) {
            this.f2320i.add(new c(i11, i12));
        } else {
            this.f2315c.G(i11, i12 + 0.99f);
        }
    }

    public void X(String str) {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar == null) {
            this.f2320i.add(new a(str));
            return;
        }
        i.g gVarK = eVar.k(str);
        if (gVarK != null) {
            int i11 = (int) gVarK.f77668b;
            W(i11, ((int) gVarK.f77669c) + i11);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void Y(String str, String str2, boolean z11) {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar == null) {
            this.f2320i.add(new b(str, str2, z11));
            return;
        }
        i.g gVarK = eVar.k(str);
        if (gVarK == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
        int i11 = (int) gVarK.f77668b;
        i.g gVarK2 = this.f2314b.k(str2);
        if (str2 != null) {
            W(i11, (int) (gVarK2.f77668b + (z11 ? 1.0f : 0.0f)));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str2 + ".");
    }

    public void Z(@FloatRange(from = 0.0d, to = 1.0d) float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12) {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar == null) {
            this.f2320i.add(new d(f11, f12));
        } else {
            W((int) n.i.j(eVar.o(), this.f2314b.f(), f11), (int) n.i.j(this.f2314b.o(), this.f2314b.f(), f12));
        }
    }

    public void a0(int i11) {
        if (this.f2314b == null) {
            this.f2320i.add(new k(i11));
        } else {
            this.f2315c.H(i11);
        }
    }

    public void b0(String str) {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar == null) {
            this.f2320i.add(new o(str));
            return;
        }
        i.g gVarK = eVar.k(str);
        if (gVarK != null) {
            a0((int) gVarK.f77668b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void c(Animator.AnimatorListener animatorListener) {
        this.f2315c.addListener(animatorListener);
    }

    public void c0(float f11) {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar == null) {
            this.f2320i.add(new l(f11));
        } else {
            a0((int) n.i.j(eVar.o(), this.f2314b.f(), f11));
        }
    }

    public <T> void d(i.d dVar, T t11, o.c<T> cVar) {
        com.airbnb.lottie.model.layer.b bVar = this.f2327v;
        if (bVar == null) {
            this.f2320i.add(new C0056g(dVar, t11, cVar));
            return;
        }
        boolean zIsEmpty = true;
        if (dVar == i.d.f77661c) {
            bVar.a(t11, cVar);
        } else if (dVar.d() != null) {
            dVar.d().a(t11, cVar);
        } else {
            List<i.d> listL = L(dVar);
            for (int i11 = 0; i11 < listL.size(); i11++) {
                listL.get(i11).d().a(t11, cVar);
            }
            zIsEmpty = true ^ listL.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t11 == com.airbnb.lottie.l.A) {
                e0(y());
            }
        }
    }

    public void d0(boolean z11) {
        this.f2329x = z11;
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar != null) {
            eVar.u(z11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.A = false;
        com.airbnb.lottie.d.a("Drawable#draw");
        if (this.f2318f) {
            try {
                h(canvas);
            } catch (Throwable th2) {
                n.f.b("Lottie crashed in draw!", th2);
            }
        } else {
            h(canvas);
        }
        com.airbnb.lottie.d.b("Drawable#draw");
    }

    public void e0(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        if (this.f2314b == null) {
            this.f2320i.add(new f(f11));
            return;
        }
        com.airbnb.lottie.d.a("Drawable#setProgress");
        this.f2315c.E(n.i.j(this.f2314b.o(), this.f2314b.f(), f11));
        com.airbnb.lottie.d.b("Drawable#setProgress");
    }

    public void f() {
        this.f2320i.clear();
        this.f2315c.cancel();
    }

    public void f0(int i11) {
        this.f2315c.setRepeatCount(i11);
    }

    public void g() {
        if (this.f2315c.isRunning()) {
            this.f2315c.cancel();
        }
        this.f2314b = null;
        this.f2327v = null;
        this.f2323p = null;
        this.f2315c.j();
        invalidateSelf();
    }

    public void g0(int i11) {
        this.f2315c.setRepeatMode(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2328w;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f2314b == null) {
            return -1;
        }
        return (int) (r0.b().height() * B());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f2314b == null) {
            return -1;
        }
        return (int) (r0.b().width() * B());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h0(boolean z11) {
        this.f2318f = z11;
    }

    public void i0(float f11) {
        this.f2316d = f11;
        n0();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.A) {
            return;
        }
        this.A = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return F();
    }

    void j0(ImageView.ScaleType scaleType) {
        this.f2322o = scaleType;
    }

    public void k(boolean z11) {
        if (this.f2326s == z11) {
            return;
        }
        this.f2326s = z11;
        if (this.f2314b != null) {
            e();
        }
    }

    public void k0(float f11) {
        this.f2315c.J(f11);
    }

    public boolean l() {
        return this.f2326s;
    }

    void l0(Boolean bool) {
        this.f2317e = bool.booleanValue();
    }

    @MainThread
    public void m() {
        this.f2320i.clear();
        this.f2315c.k();
    }

    public com.airbnb.lottie.e n() {
        return this.f2314b;
    }

    public boolean o0() {
        return this.f2314b.c().size() > 0;
    }

    public int q() {
        return (int) this.f2315c.n();
    }

    @Nullable
    public Bitmap r(String str) {
        h.b bVarS = s();
        if (bVarS != null) {
            return bVarS.a(str);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i11) {
        this.f2328w = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        n.f.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        I();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        m();
    }

    @Nullable
    public String t() {
        return this.f2324q;
    }

    public float u() {
        return this.f2315c.r();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public float w() {
        return this.f2315c.s();
    }

    @Nullable
    public com.airbnb.lottie.p x() {
        com.airbnb.lottie.e eVar = this.f2314b;
        if (eVar != null) {
            return eVar.m();
        }
        return null;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float y() {
        return this.f2315c.m();
    }

    public int z() {
        return this.f2315c.getRepeatCount();
    }

    public void m0(t tVar) {
    }
}
