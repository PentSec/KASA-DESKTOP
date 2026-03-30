package f;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import g.a;
import java.util.List;

/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f75498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.g f75499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.a<?, PointF> f75500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g.a<?, PointF> f75501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k.a f75502f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f75504h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f75497a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f75503g = new b();

    public f(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, k.a aVar2) {
        this.f75498b = aVar2.b();
        this.f75499c = gVar;
        g.a<PointF, PointF> aVarA = aVar2.d().a();
        this.f75500d = aVarA;
        g.a<PointF, PointF> aVarA2 = aVar2.c().a();
        this.f75501e = aVarA2;
        this.f75502f = aVar2;
        aVar.i(aVarA);
        aVar.i(aVarA2);
        aVarA.a(this);
        aVarA2.a(this);
    }

    private void c() {
        this.f75504h = false;
        this.f75499c.invalidateSelf();
    }

    @Override // i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        if (t11 == com.airbnb.lottie.l.f2379g) {
            this.f75500d.m(cVar);
        } else if (t11 == com.airbnb.lottie.l.f2382j) {
            this.f75501e.m(cVar);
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
                    this.f75503g.a(sVar);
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
        return this.f75498b;
    }

    @Override // f.m
    public Path getPath() {
        if (this.f75504h) {
            return this.f75497a;
        }
        this.f75497a.reset();
        if (this.f75502f.e()) {
            this.f75504h = true;
            return this.f75497a;
        }
        PointF pointFH = this.f75500d.h();
        float f11 = pointFH.x / 2.0f;
        float f12 = pointFH.y / 2.0f;
        float f13 = f11 * 0.55228f;
        float f14 = 0.55228f * f12;
        this.f75497a.reset();
        if (this.f75502f.f()) {
            float f15 = -f12;
            this.f75497a.moveTo(0.0f, f15);
            float f16 = 0.0f - f13;
            float f17 = -f11;
            float f18 = 0.0f - f14;
            this.f75497a.cubicTo(f16, f15, f17, f18, f17, 0.0f);
            float f19 = f14 + 0.0f;
            this.f75497a.cubicTo(f17, f19, f16, f12, 0.0f, f12);
            float f21 = f13 + 0.0f;
            this.f75497a.cubicTo(f21, f12, f11, f19, f11, 0.0f);
            this.f75497a.cubicTo(f11, f18, f21, f15, 0.0f, f15);
        } else {
            float f22 = -f12;
            this.f75497a.moveTo(0.0f, f22);
            float f23 = f13 + 0.0f;
            float f24 = 0.0f - f14;
            this.f75497a.cubicTo(f23, f22, f11, f24, f11, 0.0f);
            float f25 = f14 + 0.0f;
            this.f75497a.cubicTo(f11, f25, f23, f12, 0.0f, f12);
            float f26 = 0.0f - f13;
            float f27 = -f11;
            this.f75497a.cubicTo(f26, f12, f27, f25, f27, 0.0f);
            this.f75497a.cubicTo(f27, f24, f26, f22, 0.0f, f22);
        }
        PointF pointFH2 = this.f75501e.h();
        this.f75497a.offset(pointFH2.x, pointFH2.y);
        this.f75497a.close();
        this.f75503g.b(this.f75497a);
        this.f75504h = true;
        return this.f75497a;
    }
}
