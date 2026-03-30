package f;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import g.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f75505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f75506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.a f75507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f75508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f75509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<m> f75510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g.a<Integer, Integer> f75511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g.a<Integer, Integer> f75512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private g.a<ColorFilter, ColorFilter> f75513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.airbnb.lottie.g f75514j;

    public g(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, k.h hVar) {
        Path path = new Path();
        this.f75505a = path;
        this.f75506b = new e.a(1);
        this.f75510f = new ArrayList();
        this.f75507c = aVar;
        this.f75508d = hVar.d();
        this.f75509e = hVar.f();
        this.f75514j = gVar;
        if (hVar.b() == null || hVar.e() == null) {
            this.f75511g = null;
            this.f75512h = null;
            return;
        }
        path.setFillType(hVar.c());
        g.a<Integer, Integer> aVarA = hVar.b().a();
        this.f75511g = aVarA;
        aVarA.a(this);
        aVar.i(aVarA);
        g.a<Integer, Integer> aVarA2 = hVar.e().a();
        this.f75512h = aVarA2;
        aVarA2.a(this);
        aVar.i(aVarA2);
    }

    @Override // i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        if (t11 == com.airbnb.lottie.l.f2373a) {
            this.f75511g.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2376d) {
            this.f75512h.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.C) {
            g.a<ColorFilter, ColorFilter> aVar = this.f75513i;
            if (aVar != null) {
                this.f75507c.C(aVar);
            }
            if (cVar == null) {
                this.f75513i = null;
                return;
            }
            g.p pVar = new g.p(cVar);
            this.f75513i = pVar;
            pVar.a(this);
            this.f75507c.i(this.f75513i);
        }
    }

    @Override // f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        this.f75505a.reset();
        for (int i11 = 0; i11 < this.f75510f.size(); i11++) {
            this.f75505a.addPath(this.f75510f.get(i11).getPath(), matrix);
        }
        this.f75505a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        if (this.f75509e) {
            return;
        }
        com.airbnb.lottie.d.a("FillContent#draw");
        this.f75506b.setColor(((g.b) this.f75511g).o());
        this.f75506b.setAlpha(n.i.c((int) ((((i11 / 255.0f) * this.f75512h.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        g.a<ColorFilter, ColorFilter> aVar = this.f75513i;
        if (aVar != null) {
            this.f75506b.setColorFilter(aVar.h());
        }
        this.f75505a.reset();
        for (int i12 = 0; i12 < this.f75510f.size(); i12++) {
            this.f75505a.addPath(this.f75510f.get(i12).getPath(), matrix);
        }
        canvas.drawPath(this.f75505a, this.f75506b);
        com.airbnb.lottie.d.b("FillContent#draw");
    }

    @Override // g.a.b
    public void e() {
        this.f75514j.invalidateSelf();
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            c cVar = list2.get(i11);
            if (cVar instanceof m) {
                this.f75510f.add((m) cVar);
            }
        }
    }

    @Override // i.e
    public void g(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        n.i.l(dVar, i11, list, dVar2, this);
    }

    @Override // f.c
    public String getName() {
        return this.f75508d;
    }
}
