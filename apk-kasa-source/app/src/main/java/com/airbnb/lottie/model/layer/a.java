package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import g.a;
import g.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n.j;

/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements f.e, a.b, i.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f2482a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f2483b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f2484c = new e.a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f2485d = new e.a(1, PorterDuff.Mode.DST_IN);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f2486e = new e.a(1, PorterDuff.Mode.DST_OUT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f2487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f2488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f2489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f2490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f2491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f2492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f2493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Matrix f2494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final com.airbnb.lottie.g f2495n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Layer f2496o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private g.g f2497p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private g.c f2498q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private a f2499r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private a f2500s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List<a> f2501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List<g.a<?, ?>> f2502u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final o f2503v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f2504w;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseLayer.java */
    class C0057a implements a.b {
        C0057a() {
        }

        @Override // g.a.b
        public void e() {
            a aVar = a.this;
            aVar.H(aVar.f2498q.o() == 1.0f);
        }
    }

    /* JADX INFO: compiled from: BaseLayer.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2507b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            f2507b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2507b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2507b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2507b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            f2506a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2506a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2506a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2506a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2506a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2506a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2506a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    a(com.airbnb.lottie.g gVar, Layer layer) {
        e.a aVar = new e.a(1);
        this.f2487f = aVar;
        this.f2488g = new e.a(PorterDuff.Mode.CLEAR);
        this.f2489h = new RectF();
        this.f2490i = new RectF();
        this.f2491j = new RectF();
        this.f2492k = new RectF();
        this.f2494m = new Matrix();
        this.f2502u = new ArrayList();
        this.f2504w = true;
        this.f2495n = gVar;
        this.f2496o = layer;
        this.f2493l = layer.g() + "#draw";
        if (layer.f() == Layer.MatteType.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        o oVarB = layer.u().b();
        this.f2503v = oVarB;
        oVarB.b(this);
        if (layer.e() != null && !layer.e().isEmpty()) {
            g.g gVar2 = new g.g(layer.e());
            this.f2497p = gVar2;
            Iterator<g.a<k.g, Path>> it = gVar2.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (g.a<Integer, Integer> aVar2 : this.f2497p.c()) {
                i(aVar2);
                aVar2.a(this);
            }
        }
        I();
    }

    private void A() {
        this.f2495n.invalidateSelf();
    }

    private void B(float f11) {
        this.f2495n.n().m().a(this.f2496o.g(), f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(boolean z11) {
        if (z11 != this.f2504w) {
            this.f2504w = z11;
            A();
        }
    }

    private void I() {
        if (this.f2496o.c().isEmpty()) {
            H(true);
            return;
        }
        g.c cVar = new g.c(this.f2496o.c());
        this.f2498q = cVar;
        cVar.k();
        this.f2498q.a(new C0057a());
        H(this.f2498q.h().floatValue() == 1.0f);
        i(this.f2498q);
    }

    private void j(Canvas canvas, Matrix matrix, Mask mask, g.a<k.g, Path> aVar, g.a<Integer, Integer> aVar2) {
        this.f2482a.set(aVar.h());
        this.f2482a.transform(matrix);
        this.f2484c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f2482a, this.f2484c);
    }

    private void k(Canvas canvas, Matrix matrix, Mask mask, g.a<k.g, Path> aVar, g.a<Integer, Integer> aVar2) {
        j.m(canvas, this.f2489h, this.f2485d);
        this.f2482a.set(aVar.h());
        this.f2482a.transform(matrix);
        this.f2484c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f2482a, this.f2484c);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, Mask mask, g.a<k.g, Path> aVar, g.a<Integer, Integer> aVar2) {
        j.m(canvas, this.f2489h, this.f2484c);
        canvas.drawRect(this.f2489h, this.f2484c);
        this.f2482a.set(aVar.h());
        this.f2482a.transform(matrix);
        this.f2484c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f2482a, this.f2486e);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, Mask mask, g.a<k.g, Path> aVar, g.a<Integer, Integer> aVar2) {
        j.m(canvas, this.f2489h, this.f2485d);
        canvas.drawRect(this.f2489h, this.f2484c);
        this.f2486e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f2482a.set(aVar.h());
        this.f2482a.transform(matrix);
        canvas.drawPath(this.f2482a, this.f2486e);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, Mask mask, g.a<k.g, Path> aVar, g.a<Integer, Integer> aVar2) {
        j.m(canvas, this.f2489h, this.f2486e);
        canvas.drawRect(this.f2489h, this.f2484c);
        this.f2486e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f2482a.set(aVar.h());
        this.f2482a.transform(matrix);
        canvas.drawPath(this.f2482a, this.f2486e);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix) {
        com.airbnb.lottie.d.a("Layer#saveLayer");
        j.n(canvas, this.f2489h, this.f2485d, 19);
        if (Build.VERSION.SDK_INT < 28) {
            s(canvas);
        }
        com.airbnb.lottie.d.b("Layer#saveLayer");
        for (int i11 = 0; i11 < this.f2497p.b().size(); i11++) {
            Mask mask = this.f2497p.b().get(i11);
            g.a<k.g, Path> aVar = this.f2497p.a().get(i11);
            g.a<Integer, Integer> aVar2 = this.f2497p.c().get(i11);
            int i12 = b.f2507b[mask.a().ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    if (i11 == 0) {
                        this.f2484c.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.f2484c.setAlpha(255);
                        canvas.drawRect(this.f2489h, this.f2484c);
                    }
                    if (mask.d()) {
                        n(canvas, matrix, mask, aVar, aVar2);
                    } else {
                        p(canvas, matrix, mask, aVar, aVar2);
                    }
                } else if (i12 != 3) {
                    if (i12 == 4) {
                        if (mask.d()) {
                            l(canvas, matrix, mask, aVar, aVar2);
                        } else {
                            j(canvas, matrix, mask, aVar, aVar2);
                        }
                    }
                } else if (mask.d()) {
                    m(canvas, matrix, mask, aVar, aVar2);
                } else {
                    k(canvas, matrix, mask, aVar, aVar2);
                }
            } else if (q()) {
                this.f2484c.setAlpha(255);
                canvas.drawRect(this.f2489h, this.f2484c);
            }
        }
        com.airbnb.lottie.d.a("Layer#restoreLayer");
        canvas.restore();
        com.airbnb.lottie.d.b("Layer#restoreLayer");
    }

    private void p(Canvas canvas, Matrix matrix, Mask mask, g.a<k.g, Path> aVar, g.a<Integer, Integer> aVar2) {
        this.f2482a.set(aVar.h());
        this.f2482a.transform(matrix);
        canvas.drawPath(this.f2482a, this.f2486e);
    }

    private boolean q() {
        if (this.f2497p.a().isEmpty()) {
            return false;
        }
        for (int i11 = 0; i11 < this.f2497p.b().size(); i11++) {
            if (this.f2497p.b().get(i11).a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void r() {
        if (this.f2501t != null) {
            return;
        }
        if (this.f2500s == null) {
            this.f2501t = Collections.emptyList();
            return;
        }
        this.f2501t = new ArrayList();
        for (a aVar = this.f2500s; aVar != null; aVar = aVar.f2500s) {
            this.f2501t.add(aVar);
        }
    }

    private void s(Canvas canvas) {
        com.airbnb.lottie.d.a("Layer#clearLayer");
        RectF rectF = this.f2489h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f2488g);
        com.airbnb.lottie.d.b("Layer#clearLayer");
    }

    @Nullable
    static a u(Layer layer, com.airbnb.lottie.g gVar, com.airbnb.lottie.e eVar) {
        switch (b.f2506a[layer.d().ordinal()]) {
            case 1:
                return new e(gVar, layer);
            case 2:
                return new com.airbnb.lottie.model.layer.b(gVar, layer, eVar.n(layer.k()), eVar);
            case 3:
                return new f(gVar, layer);
            case 4:
                return new c(gVar, layer);
            case 5:
                return new d(gVar, layer);
            case 6:
                return new g(gVar, layer);
            default:
                n.f.c("Unknown layer type " + layer.d());
                return null;
        }
    }

    private void y(RectF rectF, Matrix matrix) {
        this.f2490i.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (w()) {
            int size = this.f2497p.b().size();
            for (int i11 = 0; i11 < size; i11++) {
                Mask mask = this.f2497p.b().get(i11);
                this.f2482a.set(this.f2497p.a().get(i11).h());
                this.f2482a.transform(matrix);
                int i12 = b.f2507b[mask.a().ordinal()];
                if (i12 == 1 || i12 == 2) {
                    return;
                }
                if ((i12 == 3 || i12 == 4) && mask.d()) {
                    return;
                }
                this.f2482a.computeBounds(this.f2492k, false);
                if (i11 == 0) {
                    this.f2490i.set(this.f2492k);
                } else {
                    RectF rectF2 = this.f2490i;
                    rectF2.set(Math.min(rectF2.left, this.f2492k.left), Math.min(this.f2490i.top, this.f2492k.top), Math.max(this.f2490i.right, this.f2492k.right), Math.max(this.f2490i.bottom, this.f2492k.bottom));
                }
            }
            if (rectF.intersect(this.f2490i)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void z(RectF rectF, Matrix matrix) {
        if (x() && this.f2496o.f() != Layer.MatteType.INVERT) {
            this.f2491j.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f2499r.b(this.f2491j, matrix, true);
            if (rectF.intersect(this.f2491j)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void C(g.a<?, ?> aVar) {
        this.f2502u.remove(aVar);
    }

    void E(@Nullable a aVar) {
        this.f2499r = aVar;
    }

    void F(@Nullable a aVar) {
        this.f2500s = aVar;
    }

    void G(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.f2503v.j(f11);
        if (this.f2497p != null) {
            for (int i11 = 0; i11 < this.f2497p.a().size(); i11++) {
                this.f2497p.a().get(i11).l(f11);
            }
        }
        if (this.f2496o.t() != 0.0f) {
            f11 /= this.f2496o.t();
        }
        g.c cVar = this.f2498q;
        if (cVar != null) {
            cVar.l(f11 / this.f2496o.t());
        }
        a aVar = this.f2499r;
        if (aVar != null) {
            this.f2499r.G(aVar.f2496o.t() * f11);
        }
        for (int i12 = 0; i12 < this.f2502u.size(); i12++) {
            this.f2502u.get(i12).l(f11);
        }
    }

    @Override // i.e
    @CallSuper
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        this.f2503v.c(t11, cVar);
    }

    @Override // f.e
    @CallSuper
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        this.f2489h.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f2494m.set(matrix);
        if (z11) {
            List<a> list = this.f2501t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2494m.preConcat(this.f2501t.get(size).f2503v.f());
                }
            } else {
                a aVar = this.f2500s;
                if (aVar != null) {
                    this.f2494m.preConcat(aVar.f2503v.f());
                }
            }
        }
        this.f2494m.preConcat(this.f2503v.f());
    }

    @Override // f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        com.airbnb.lottie.d.a(this.f2493l);
        if (!this.f2504w || this.f2496o.v()) {
            com.airbnb.lottie.d.b(this.f2493l);
            return;
        }
        r();
        com.airbnb.lottie.d.a("Layer#parentMatrix");
        this.f2483b.reset();
        this.f2483b.set(matrix);
        for (int size = this.f2501t.size() - 1; size >= 0; size--) {
            this.f2483b.preConcat(this.f2501t.get(size).f2503v.f());
        }
        com.airbnb.lottie.d.b("Layer#parentMatrix");
        int iIntValue = (int) ((((i11 / 255.0f) * (this.f2503v.h() == null ? 100 : this.f2503v.h().h().intValue())) / 100.0f) * 255.0f);
        if (!x() && !w()) {
            this.f2483b.preConcat(this.f2503v.f());
            com.airbnb.lottie.d.a("Layer#drawLayer");
            t(canvas, this.f2483b, iIntValue);
            com.airbnb.lottie.d.b("Layer#drawLayer");
            B(com.airbnb.lottie.d.b(this.f2493l));
            return;
        }
        com.airbnb.lottie.d.a("Layer#computeBounds");
        b(this.f2489h, this.f2483b, false);
        z(this.f2489h, matrix);
        this.f2483b.preConcat(this.f2503v.f());
        y(this.f2489h, this.f2483b);
        if (!this.f2489h.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
            this.f2489h.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        com.airbnb.lottie.d.b("Layer#computeBounds");
        if (!this.f2489h.isEmpty()) {
            com.airbnb.lottie.d.a("Layer#saveLayer");
            this.f2484c.setAlpha(255);
            j.m(canvas, this.f2489h, this.f2484c);
            com.airbnb.lottie.d.b("Layer#saveLayer");
            s(canvas);
            com.airbnb.lottie.d.a("Layer#drawLayer");
            t(canvas, this.f2483b, iIntValue);
            com.airbnb.lottie.d.b("Layer#drawLayer");
            if (w()) {
                o(canvas, this.f2483b);
            }
            if (x()) {
                com.airbnb.lottie.d.a("Layer#drawMatte");
                com.airbnb.lottie.d.a("Layer#saveLayer");
                j.n(canvas, this.f2489h, this.f2487f, 19);
                com.airbnb.lottie.d.b("Layer#saveLayer");
                s(canvas);
                this.f2499r.d(canvas, matrix, iIntValue);
                com.airbnb.lottie.d.a("Layer#restoreLayer");
                canvas.restore();
                com.airbnb.lottie.d.b("Layer#restoreLayer");
                com.airbnb.lottie.d.b("Layer#drawMatte");
            }
            com.airbnb.lottie.d.a("Layer#restoreLayer");
            canvas.restore();
            com.airbnb.lottie.d.b("Layer#restoreLayer");
        }
        B(com.airbnb.lottie.d.b(this.f2493l));
    }

    @Override // g.a.b
    public void e() {
        A();
    }

    @Override // i.e
    public void g(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        if (dVar.h(getName(), i11)) {
            if (!"__container".equals(getName())) {
                dVar2 = dVar2.a(getName());
                if (dVar.c(getName(), i11)) {
                    list.add(dVar2.j(this));
                }
            }
            if (dVar.i(getName(), i11)) {
                D(dVar, i11 + dVar.e(getName(), i11), list, dVar2);
            }
        }
    }

    @Override // f.c
    public String getName() {
        return this.f2496o.g();
    }

    public void i(@Nullable g.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f2502u.add(aVar);
    }

    abstract void t(Canvas canvas, Matrix matrix, int i11);

    Layer v() {
        return this.f2496o;
    }

    boolean w() {
        g.g gVar = this.f2497p;
        return (gVar == null || gVar.a().isEmpty()) ? false : true;
    }

    boolean x() {
        return this.f2499r != null;
    }

    @Override // f.c
    public void f(List<f.c> list, List<f.c> list2) {
    }

    void D(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
    }
}
