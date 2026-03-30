package k;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<i.a> f80375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f80376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f80377c;

    public g(PointF pointF, boolean z11, List<i.a> list) {
        this.f80376b = pointF;
        this.f80377c = z11;
        this.f80375a = new ArrayList(list);
    }

    private void e(float f11, float f12) {
        if (this.f80376b == null) {
            this.f80376b = new PointF();
        }
        this.f80376b.set(f11, f12);
    }

    public List<i.a> a() {
        return this.f80375a;
    }

    public PointF b() {
        return this.f80376b;
    }

    public void c(g gVar, g gVar2, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        if (this.f80376b == null) {
            this.f80376b = new PointF();
        }
        this.f80377c = gVar.d() || gVar2.d();
        if (gVar.a().size() != gVar2.a().size()) {
            n.f.c("Curves must have the same number of control points. Shape 1: " + gVar.a().size() + "\tShape 2: " + gVar2.a().size());
        }
        int iMin = Math.min(gVar.a().size(), gVar2.a().size());
        if (this.f80375a.size() < iMin) {
            for (int size = this.f80375a.size(); size < iMin; size++) {
                this.f80375a.add(new i.a());
            }
        } else if (this.f80375a.size() > iMin) {
            for (int size2 = this.f80375a.size() - 1; size2 >= iMin; size2--) {
                List<i.a> list = this.f80375a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = gVar.b();
        PointF pointFB2 = gVar2.b();
        e(n.i.j(pointFB.x, pointFB2.x, f11), n.i.j(pointFB.y, pointFB2.y, f11));
        for (int size3 = this.f80375a.size() - 1; size3 >= 0; size3--) {
            i.a aVar = gVar.a().get(size3);
            i.a aVar2 = gVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.f80375a.get(size3).d(n.i.j(pointFA.x, pointFA2.x, f11), n.i.j(pointFA.y, pointFA2.y, f11));
            this.f80375a.get(size3).e(n.i.j(pointFB3.x, pointFB4.x, f11), n.i.j(pointFB3.y, pointFB4.y, f11));
            this.f80375a.get(size3).f(n.i.j(pointFC.x, pointFC2.x, f11), n.i.j(pointFC.y, pointFC2.y, f11));
        }
    }

    public boolean d() {
        return this.f80377c;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f80375a.size() + "closed=" + this.f80377c + '}';
    }

    public g() {
        this.f80375a = new ArrayList();
    }
}
