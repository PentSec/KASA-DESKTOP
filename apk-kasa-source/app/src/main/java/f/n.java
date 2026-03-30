package f;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import g.a;
import java.util.List;

/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f75552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.g f75553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PolystarShape.Type f75554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f75555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g.a<?, Float> f75556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g.a<?, PointF> f75557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g.a<?, Float> f75558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final g.a<?, Float> f75559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g.a<?, Float> f75560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final g.a<?, Float> f75561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g.a<?, Float> f75562l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f75564n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f75551a = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f75563m = new b();

    /* JADX INFO: compiled from: PolystarContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75565a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f75565a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75565a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, PolystarShape polystarShape) {
        this.f75553c = gVar;
        this.f75552b = polystarShape.d();
        PolystarShape.Type typeJ = polystarShape.j();
        this.f75554d = typeJ;
        this.f75555e = polystarShape.k();
        g.a<Float, Float> aVarA = polystarShape.g().a();
        this.f75556f = aVarA;
        g.a<PointF, PointF> aVarA2 = polystarShape.h().a();
        this.f75557g = aVarA2;
        g.a<Float, Float> aVarA3 = polystarShape.i().a();
        this.f75558h = aVarA3;
        g.a<Float, Float> aVarA4 = polystarShape.e().a();
        this.f75560j = aVarA4;
        g.a<Float, Float> aVarA5 = polystarShape.f().a();
        this.f75562l = aVarA5;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (typeJ == type) {
            this.f75559i = polystarShape.b().a();
            this.f75561k = polystarShape.c().a();
        } else {
            this.f75559i = null;
            this.f75561k = null;
        }
        aVar.i(aVarA);
        aVar.i(aVarA2);
        aVar.i(aVarA3);
        aVar.i(aVarA4);
        aVar.i(aVarA5);
        if (typeJ == type) {
            aVar.i(this.f75559i);
            aVar.i(this.f75561k);
        }
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
        aVarA4.a(this);
        aVarA5.a(this);
        if (typeJ == type) {
            this.f75559i.a(this);
            this.f75561k.a(this);
        }
    }

    private void c() {
        int i11;
        double d11;
        double d12;
        double d13;
        int iFloor = (int) Math.floor(this.f75556f.h().floatValue());
        double radians = Math.toRadians((this.f75558h == null ? 0.0d : r2.h().floatValue()) - 90.0d);
        double d14 = iFloor;
        float fFloatValue = this.f75562l.h().floatValue() / 100.0f;
        float fFloatValue2 = this.f75560j.h().floatValue();
        double d15 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d15);
        float fSin = (float) (Math.sin(radians) * d15);
        this.f75551a.moveTo(fCos, fSin);
        double d16 = (float) (6.283185307179586d / d14);
        double d17 = radians + d16;
        double dCeil = Math.ceil(d14);
        int i12 = 0;
        while (i12 < dCeil) {
            float fCos2 = (float) (Math.cos(d17) * d15);
            double d18 = dCeil;
            float fSin2 = (float) (d15 * Math.sin(d17));
            if (fFloatValue != 0.0f) {
                d12 = d15;
                i11 = i12;
                d11 = d17;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                d13 = d16;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f11 = fFloatValue2 * fFloatValue * 0.25f;
                this.f75551a.cubicTo(fCos - (fCos3 * f11), fSin - (fSin3 * f11), fCos2 + (((float) Math.cos(dAtan22)) * f11), fSin2 + (f11 * ((float) Math.sin(dAtan22))), fCos2, fSin2);
            } else {
                i11 = i12;
                d11 = d17;
                d12 = d15;
                d13 = d16;
                this.f75551a.lineTo(fCos2, fSin2);
            }
            d17 = d11 + d13;
            i12 = i11 + 1;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d18;
            d15 = d12;
            d16 = d13;
        }
        PointF pointFH = this.f75557g.h();
        this.f75551a.offset(pointFH.x, pointFH.y);
        this.f75551a.close();
    }

    private void h() {
        int i11;
        float f11;
        float f12;
        double d11;
        float fSin;
        float f13;
        float f14;
        float f15;
        double d12;
        float f16;
        float f17;
        float f18;
        double d13;
        float fFloatValue = this.f75556f.h().floatValue();
        double radians = Math.toRadians((this.f75558h == null ? 0.0d : r2.h().floatValue()) - 90.0d);
        double d14 = fFloatValue;
        float f19 = (float) (6.283185307179586d / d14);
        float f21 = f19 / 2.0f;
        float f22 = fFloatValue - ((int) fFloatValue);
        int i12 = (f22 > 0.0f ? 1 : (f22 == 0.0f ? 0 : -1));
        if (i12 != 0) {
            radians += (double) ((1.0f - f22) * f21);
        }
        float fFloatValue2 = this.f75560j.h().floatValue();
        float fFloatValue3 = this.f75559i.h().floatValue();
        g.a<?, Float> aVar = this.f75561k;
        float fFloatValue4 = aVar != null ? aVar.h().floatValue() / 100.0f : 0.0f;
        g.a<?, Float> aVar2 = this.f75562l;
        float fFloatValue5 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        if (i12 != 0) {
            f13 = ((fFloatValue2 - fFloatValue3) * f22) + fFloatValue3;
            i11 = i12;
            double d15 = f13;
            float fCos = (float) (d15 * Math.cos(radians));
            fSin = (float) (d15 * Math.sin(radians));
            this.f75551a.moveTo(fCos, fSin);
            d11 = radians + ((double) ((f19 * f22) / 2.0f));
            f11 = fCos;
            f12 = f21;
        } else {
            i11 = i12;
            double d16 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d16);
            float fSin2 = (float) (d16 * Math.sin(radians));
            this.f75551a.moveTo(fCos2, fSin2);
            f11 = fCos2;
            f12 = f21;
            d11 = radians + ((double) f12);
            fSin = fSin2;
            f13 = 0.0f;
        }
        double dCeil = Math.ceil(d14) * 2.0d;
        int i13 = 0;
        float f23 = f12;
        float f24 = f11;
        boolean z11 = false;
        while (true) {
            double d17 = i13;
            if (d17 >= dCeil) {
                PointF pointFH = this.f75557g.h();
                this.f75551a.offset(pointFH.x, pointFH.y);
                this.f75551a.close();
                return;
            }
            float f25 = z11 ? fFloatValue2 : fFloatValue3;
            if (f13 == 0.0f || d17 != dCeil - 2.0d) {
                f14 = f19;
                f15 = f23;
            } else {
                f14 = f19;
                f15 = (f19 * f22) / 2.0f;
            }
            if (f13 == 0.0f || d17 != dCeil - 1.0d) {
                d12 = d17;
                f16 = f13;
                f13 = f25;
            } else {
                d12 = d17;
                f16 = f13;
            }
            double d18 = f13;
            double d19 = dCeil;
            float fCos3 = (float) (d18 * Math.cos(d11));
            float fSin3 = (float) (d18 * Math.sin(d11));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.f75551a.lineTo(fCos3, fSin3);
                d13 = d11;
                f17 = fFloatValue4;
                f18 = fFloatValue5;
            } else {
                f17 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f24) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f18 = fFloatValue5;
                d13 = d11;
                double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin5 = (float) Math.sin(dAtan22);
                float f26 = z11 ? f17 : f18;
                float f27 = z11 ? f18 : f17;
                float f28 = (z11 ? fFloatValue3 : fFloatValue2) * f26 * 0.47829f;
                float f29 = fCos4 * f28;
                float f31 = f28 * fSin4;
                float f32 = (z11 ? fFloatValue2 : fFloatValue3) * f27 * 0.47829f;
                float f33 = fCos5 * f32;
                float f34 = f32 * fSin5;
                if (i11 != 0) {
                    if (i13 == 0) {
                        f29 *= f22;
                        f31 *= f22;
                    } else if (d12 == d19 - 1.0d) {
                        f33 *= f22;
                        f34 *= f22;
                    }
                }
                this.f75551a.cubicTo(f24 - f29, fSin - f31, fCos3 + f33, fSin3 + f34, fCos3, fSin3);
            }
            d11 = d13 + ((double) f15);
            z11 = !z11;
            i13++;
            f24 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f18;
            fFloatValue4 = f17;
            f13 = f16;
            f19 = f14;
            dCeil = d19;
        }
    }

    private void i() {
        this.f75564n = false;
        this.f75553c.invalidateSelf();
    }

    @Override // i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        g.a<?, Float> aVar;
        g.a<?, Float> aVar2;
        if (t11 == com.airbnb.lottie.l.f2391s) {
            this.f75556f.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2392t) {
            this.f75558h.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2382j) {
            this.f75557g.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2393u && (aVar2 = this.f75559i) != null) {
            aVar2.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2394v) {
            this.f75560j.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2395w && (aVar = this.f75561k) != null) {
            aVar.m(cVar);
        } else if (t11 == com.airbnb.lottie.l.f2396x) {
            this.f75562l.m(cVar);
        }
    }

    @Override // g.a.b
    public void e() {
        i();
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVar = list.get(i11);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f75563m.a(sVar);
                    sVar.a(this);
                }
            }
        }
    }

    @Override // i.e
    public void g(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        n.i.l(dVar, i11, list, dVar2, this);
    }

    @Override // f.c
    public String getName() {
        return this.f75552b;
    }

    @Override // f.m
    public Path getPath() {
        if (this.f75564n) {
            return this.f75551a;
        }
        this.f75551a.reset();
        if (this.f75555e) {
            this.f75564n = true;
            return this.f75551a;
        }
        int i11 = a.f75565a[this.f75554d.ordinal()];
        if (i11 == 1) {
            h();
        } else if (i11 == 2) {
            c();
        }
        this.f75551a.close();
        this.f75563m.b(this.f75551a);
        this.f75564n = true;
        return this.f75551a;
    }
}
