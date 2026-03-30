package g;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import g.a;
import java.util.Collections;

/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f76247a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f76248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f76249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f76250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f76251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private a<PointF, PointF> f76252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private a<?, PointF> f76253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private a<o.d, o.d> f76254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private a<Float, Float> f76255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private a<Integer, Integer> f76256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private c f76257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private c f76258l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private a<?, Float> f76259m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private a<?, Float> f76260n;

    public o(j.l lVar) {
        this.f76252f = lVar.c() == null ? null : lVar.c().a();
        this.f76253g = lVar.f() == null ? null : lVar.f().a();
        this.f76254h = lVar.h() == null ? null : lVar.h().a();
        this.f76255i = lVar.g() == null ? null : lVar.g().a();
        c cVar = lVar.i() == null ? null : (c) lVar.i().a();
        this.f76257k = cVar;
        if (cVar != null) {
            this.f76248b = new Matrix();
            this.f76249c = new Matrix();
            this.f76250d = new Matrix();
            this.f76251e = new float[9];
        } else {
            this.f76248b = null;
            this.f76249c = null;
            this.f76250d = null;
            this.f76251e = null;
        }
        this.f76258l = lVar.j() == null ? null : (c) lVar.j().a();
        if (lVar.e() != null) {
            this.f76256j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.f76259m = lVar.k().a();
        } else {
            this.f76259m = null;
        }
        if (lVar.d() != null) {
            this.f76260n = lVar.d().a();
        } else {
            this.f76260n = null;
        }
    }

    private void d() {
        for (int i11 = 0; i11 < 9; i11++) {
            this.f76251e[i11] = 0.0f;
        }
    }

    public void a(com.airbnb.lottie.model.layer.a aVar) {
        aVar.i(this.f76256j);
        aVar.i(this.f76259m);
        aVar.i(this.f76260n);
        aVar.i(this.f76252f);
        aVar.i(this.f76253g);
        aVar.i(this.f76254h);
        aVar.i(this.f76255i);
        aVar.i(this.f76257k);
        aVar.i(this.f76258l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f76256j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f76259m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f76260n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f76252f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f76253g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<o.d, o.d> aVar6 = this.f76254h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f76255i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        c cVar = this.f76257k;
        if (cVar != null) {
            cVar.a(bVar);
        }
        c cVar2 = this.f76258l;
        if (cVar2 != null) {
            cVar2.a(bVar);
        }
    }

    public <T> boolean c(T t11, @Nullable o.c<T> cVar) {
        c cVar2;
        c cVar3;
        a<?, Float> aVar;
        a<?, Float> aVar2;
        if (t11 == com.airbnb.lottie.l.f2377e) {
            a<PointF, PointF> aVar3 = this.f76252f;
            if (aVar3 == null) {
                this.f76252f = new p(cVar, new PointF());
                return true;
            }
            aVar3.m(cVar);
            return true;
        }
        if (t11 == com.airbnb.lottie.l.f2378f) {
            a<?, PointF> aVar4 = this.f76253g;
            if (aVar4 == null) {
                this.f76253g = new p(cVar, new PointF());
                return true;
            }
            aVar4.m(cVar);
            return true;
        }
        if (t11 == com.airbnb.lottie.l.f2383k) {
            a<o.d, o.d> aVar5 = this.f76254h;
            if (aVar5 == null) {
                this.f76254h = new p(cVar, new o.d());
                return true;
            }
            aVar5.m(cVar);
            return true;
        }
        if (t11 == com.airbnb.lottie.l.f2384l) {
            a<Float, Float> aVar6 = this.f76255i;
            if (aVar6 == null) {
                this.f76255i = new p(cVar, Float.valueOf(0.0f));
                return true;
            }
            aVar6.m(cVar);
            return true;
        }
        if (t11 == com.airbnb.lottie.l.f2375c) {
            a<Integer, Integer> aVar7 = this.f76256j;
            if (aVar7 == null) {
                this.f76256j = new p(cVar, 100);
                return true;
            }
            aVar7.m(cVar);
            return true;
        }
        if (t11 == com.airbnb.lottie.l.f2397y && (aVar2 = this.f76259m) != null) {
            if (aVar2 == null) {
                this.f76259m = new p(cVar, 100);
                return true;
            }
            aVar2.m(cVar);
            return true;
        }
        if (t11 == com.airbnb.lottie.l.f2398z && (aVar = this.f76260n) != null) {
            if (aVar == null) {
                this.f76260n = new p(cVar, 100);
                return true;
            }
            aVar.m(cVar);
            return true;
        }
        if (t11 == com.airbnb.lottie.l.f2385m && (cVar3 = this.f76257k) != null) {
            if (cVar3 == null) {
                this.f76257k = new c(Collections.singletonList(new o.a(Float.valueOf(0.0f))));
            }
            this.f76257k.m(cVar);
            return true;
        }
        if (t11 != com.airbnb.lottie.l.f2386n || (cVar2 = this.f76258l) == null) {
            return false;
        }
        if (cVar2 == null) {
            this.f76258l = new c(Collections.singletonList(new o.a(Float.valueOf(0.0f))));
        }
        this.f76258l.m(cVar);
        return true;
    }

    @Nullable
    public a<?, Float> e() {
        return this.f76260n;
    }

    public Matrix f() {
        this.f76247a.reset();
        a<?, PointF> aVar = this.f76253g;
        if (aVar != null) {
            PointF pointFH = aVar.h();
            float f11 = pointFH.x;
            if (f11 != 0.0f || pointFH.y != 0.0f) {
                this.f76247a.preTranslate(f11, pointFH.y);
            }
        }
        a<Float, Float> aVar2 = this.f76255i;
        if (aVar2 != null) {
            float fFloatValue = aVar2 instanceof p ? aVar2.h().floatValue() : ((c) aVar2).o();
            if (fFloatValue != 0.0f) {
                this.f76247a.preRotate(fFloatValue);
            }
        }
        if (this.f76257k != null) {
            float fCos = this.f76258l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r0.o()) + 90.0f));
            float fSin = this.f76258l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r4.o()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.f76257k.o()));
            d();
            float[] fArr = this.f76251e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f12 = -fSin;
            fArr[3] = f12;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f76248b.setValues(fArr);
            d();
            float[] fArr2 = this.f76251e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f76249c.setValues(fArr2);
            d();
            float[] fArr3 = this.f76251e;
            fArr3[0] = fCos;
            fArr3[1] = f12;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f76250d.setValues(fArr3);
            this.f76249c.preConcat(this.f76248b);
            this.f76250d.preConcat(this.f76249c);
            this.f76247a.preConcat(this.f76250d);
        }
        a<o.d, o.d> aVar3 = this.f76254h;
        if (aVar3 != null) {
            o.d dVarH = aVar3.h();
            if (dVarH.b() != 1.0f || dVarH.c() != 1.0f) {
                this.f76247a.preScale(dVarH.b(), dVarH.c());
            }
        }
        a<PointF, PointF> aVar4 = this.f76252f;
        if (aVar4 != null) {
            PointF pointFH2 = aVar4.h();
            float f13 = pointFH2.x;
            if (f13 != 0.0f || pointFH2.y != 0.0f) {
                this.f76247a.preTranslate(-f13, -pointFH2.y);
            }
        }
        return this.f76247a;
    }

    public Matrix g(float f11) {
        a<?, PointF> aVar = this.f76253g;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<o.d, o.d> aVar2 = this.f76254h;
        o.d dVarH = aVar2 == null ? null : aVar2.h();
        this.f76247a.reset();
        if (pointFH != null) {
            this.f76247a.preTranslate(pointFH.x * f11, pointFH.y * f11);
        }
        if (dVarH != null) {
            double d11 = f11;
            this.f76247a.preScale((float) Math.pow(dVarH.b(), d11), (float) Math.pow(dVarH.c(), d11));
        }
        a<Float, Float> aVar3 = this.f76255i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f76252f;
            PointF pointFH2 = aVar4 != null ? aVar4.h() : null;
            this.f76247a.preRotate(fFloatValue * f11, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.f76247a;
    }

    @Nullable
    public a<?, Integer> h() {
        return this.f76256j;
    }

    @Nullable
    public a<?, Float> i() {
        return this.f76259m;
    }

    public void j(float f11) {
        a<Integer, Integer> aVar = this.f76256j;
        if (aVar != null) {
            aVar.l(f11);
        }
        a<?, Float> aVar2 = this.f76259m;
        if (aVar2 != null) {
            aVar2.l(f11);
        }
        a<?, Float> aVar3 = this.f76260n;
        if (aVar3 != null) {
            aVar3.l(f11);
        }
        a<PointF, PointF> aVar4 = this.f76252f;
        if (aVar4 != null) {
            aVar4.l(f11);
        }
        a<?, PointF> aVar5 = this.f76253g;
        if (aVar5 != null) {
            aVar5.l(f11);
        }
        a<o.d, o.d> aVar6 = this.f76254h;
        if (aVar6 != null) {
            aVar6.l(f11);
        }
        a<Float, Float> aVar7 = this.f76255i;
        if (aVar7 != null) {
            aVar7.l(f11);
        }
        c cVar = this.f76257k;
        if (cVar != null) {
            cVar.l(f11);
        }
        c cVar2 = this.f76258l;
        if (cVar2 != null) {
            cVar2.l(f11);
        }
    }
}
