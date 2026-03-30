package f;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import g.a;
import java.util.List;

/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements a.b, k, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f75568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f75569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.g f75570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g.a<?, PointF> f75571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g.a<?, PointF> f75572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g.a<?, Float> f75573h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f75575j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f75566a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f75567b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f75574i = new b();

    public o(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, k.e eVar) {
        this.f75568c = eVar.c();
        this.f75569d = eVar.f();
        this.f75570e = gVar;
        g.a<PointF, PointF> aVarA = eVar.d().a();
        this.f75571f = aVarA;
        g.a<PointF, PointF> aVarA2 = eVar.e().a();
        this.f75572g = aVarA2;
        g.a<Float, Float> aVarA3 = eVar.b().a();
        this.f75573h = aVarA3;
        aVar.i(aVarA);
        aVar.i(aVarA2);
        aVar.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    private void c() {
        this.f75575j = false;
        this.f75570e.invalidateSelf();
    }

    @Override // i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        if (t11 == com.airbnb.lottie.l.f2380h) {
            this.f75572g.m(cVar);
        } else if (t11 == com.airbnb.lottie.l.f2382j) {
            this.f75571f.m(cVar);
        } else if (t11 == com.airbnb.lottie.l.f2381i) {
            this.f75573h.m(cVar);
        }
    }

    @Override // g.a.b
    public void e() {
        c();
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVar = list.get(i11);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f75574i.a(sVar);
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
        return this.f75568c;
    }

    @Override // f.m
    public Path getPath() {
        if (this.f75575j) {
            return this.f75566a;
        }
        this.f75566a.reset();
        if (this.f75569d) {
            this.f75575j = true;
            return this.f75566a;
        }
        PointF pointFH = this.f75572g.h();
        float f11 = pointFH.x / 2.0f;
        float f12 = pointFH.y / 2.0f;
        g.a<?, Float> aVar = this.f75573h;
        float fO = aVar == null ? 0.0f : ((g.c) aVar).o();
        float fMin = Math.min(f11, f12);
        if (fO > fMin) {
            fO = fMin;
        }
        PointF pointFH2 = this.f75571f.h();
        this.f75566a.moveTo(pointFH2.x + f11, (pointFH2.y - f12) + fO);
        this.f75566a.lineTo(pointFH2.x + f11, (pointFH2.y + f12) - fO);
        if (fO > 0.0f) {
            RectF rectF = this.f75567b;
            float f13 = pointFH2.x;
            float f14 = fO * 2.0f;
            float f15 = pointFH2.y;
            rectF.set((f13 + f11) - f14, (f15 + f12) - f14, f13 + f11, f15 + f12);
            this.f75566a.arcTo(this.f75567b, 0.0f, 90.0f, false);
        }
        this.f75566a.lineTo((pointFH2.x - f11) + fO, pointFH2.y + f12);
        if (fO > 0.0f) {
            RectF rectF2 = this.f75567b;
            float f16 = pointFH2.x;
            float f17 = pointFH2.y;
            float f18 = fO * 2.0f;
            rectF2.set(f16 - f11, (f17 + f12) - f18, (f16 - f11) + f18, f17 + f12);
            this.f75566a.arcTo(this.f75567b, 90.0f, 90.0f, false);
        }
        this.f75566a.lineTo(pointFH2.x - f11, (pointFH2.y - f12) + fO);
        if (fO > 0.0f) {
            RectF rectF3 = this.f75567b;
            float f19 = pointFH2.x;
            float f21 = pointFH2.y;
            float f22 = fO * 2.0f;
            rectF3.set(f19 - f11, f21 - f12, (f19 - f11) + f22, (f21 - f12) + f22);
            this.f75566a.arcTo(this.f75567b, 180.0f, 90.0f, false);
        }
        this.f75566a.lineTo((pointFH2.x + f11) - fO, pointFH2.y - f12);
        if (fO > 0.0f) {
            RectF rectF4 = this.f75567b;
            float f23 = pointFH2.x;
            float f24 = fO * 2.0f;
            float f25 = pointFH2.y;
            rectF4.set((f23 + f11) - f24, f25 - f12, f23 + f11, (f25 - f12) + f24);
            this.f75566a.arcTo(this.f75567b, 270.0f, 90.0f, false);
        }
        this.f75566a.close();
        this.f75574i.b(this.f75566a);
        this.f75575j = true;
        return this.f75566a;
    }
}
