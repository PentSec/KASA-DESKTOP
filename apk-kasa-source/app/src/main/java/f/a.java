package f;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import g.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements a.b, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.g f75473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final com.airbnb.lottie.model.layer.a f75474f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f75476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Paint f75477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g.a<?, Float> f75478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g.a<?, Integer> f75479k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<g.a<?, Float>> f75480l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private final g.a<?, Float> f75481m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private g.a<ColorFilter, ColorFilter> f75482n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PathMeasure f75469a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f75470b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f75471c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f75472d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f75475g = new ArrayList();

    /* JADX INFO: compiled from: BaseStrokeContent.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<m> f75483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final s f75484b;

        private b(@Nullable s sVar) {
            this.f75483a = new ArrayList();
            this.f75484b = sVar;
        }
    }

    a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f11, j.d dVar, j.b bVar, List<j.b> list, j.b bVar2) {
        e.a aVar2 = new e.a(1);
        this.f75477i = aVar2;
        this.f75473e = gVar;
        this.f75474f = aVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f11);
        this.f75479k = dVar.a();
        this.f75478j = bVar.a();
        if (bVar2 == null) {
            this.f75481m = null;
        } else {
            this.f75481m = bVar2.a();
        }
        this.f75480l = new ArrayList(list.size());
        this.f75476h = new float[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f75480l.add(list.get(i11).a());
        }
        aVar.i(this.f75479k);
        aVar.i(this.f75478j);
        for (int i12 = 0; i12 < this.f75480l.size(); i12++) {
            aVar.i(this.f75480l.get(i12));
        }
        g.a<?, Float> aVar3 = this.f75481m;
        if (aVar3 != null) {
            aVar.i(aVar3);
        }
        this.f75479k.a(this);
        this.f75478j.a(this);
        for (int i13 = 0; i13 < list.size(); i13++) {
            this.f75480l.get(i13).a(this);
        }
        g.a<?, Float> aVar4 = this.f75481m;
        if (aVar4 != null) {
            aVar4.a(this);
        }
    }

    private void c(Matrix matrix) {
        com.airbnb.lottie.d.a("StrokeContent#applyDashPattern");
        if (this.f75480l.isEmpty()) {
            com.airbnb.lottie.d.b("StrokeContent#applyDashPattern");
            return;
        }
        float fG = n.j.g(matrix);
        for (int i11 = 0; i11 < this.f75480l.size(); i11++) {
            this.f75476h[i11] = this.f75480l.get(i11).h().floatValue();
            if (i11 % 2 == 0) {
                float[] fArr = this.f75476h;
                if (fArr[i11] < 1.0f) {
                    fArr[i11] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f75476h;
                if (fArr2[i11] < 0.1f) {
                    fArr2[i11] = 0.1f;
                }
            }
            float[] fArr3 = this.f75476h;
            fArr3[i11] = fArr3[i11] * fG;
        }
        g.a<?, Float> aVar = this.f75481m;
        this.f75477i.setPathEffect(new DashPathEffect(this.f75476h, aVar == null ? 0.0f : fG * aVar.h().floatValue()));
        com.airbnb.lottie.d.b("StrokeContent#applyDashPattern");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h(android.graphics.Canvas r13, f.a.b r14, android.graphics.Matrix r15) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.h(android.graphics.Canvas, f.a$b, android.graphics.Matrix):void");
    }

    @Override // i.e
    @CallSuper
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        if (t11 == com.airbnb.lottie.l.f2376d) {
            this.f75479k.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2387o) {
            this.f75478j.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.C) {
            g.a<ColorFilter, ColorFilter> aVar = this.f75482n;
            if (aVar != null) {
                this.f75474f.C(aVar);
            }
            if (cVar == null) {
                this.f75482n = null;
                return;
            }
            g.p pVar = new g.p(cVar);
            this.f75482n = pVar;
            pVar.a(this);
            this.f75474f.i(this.f75482n);
        }
    }

    @Override // f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        com.airbnb.lottie.d.a("StrokeContent#getBounds");
        this.f75470b.reset();
        for (int i11 = 0; i11 < this.f75475g.size(); i11++) {
            b bVar = this.f75475g.get(i11);
            for (int i12 = 0; i12 < bVar.f75483a.size(); i12++) {
                this.f75470b.addPath(((m) bVar.f75483a.get(i12)).getPath(), matrix);
            }
        }
        this.f75470b.computeBounds(this.f75472d, false);
        float fO = ((g.c) this.f75478j).o();
        RectF rectF2 = this.f75472d;
        float f11 = fO / 2.0f;
        rectF2.set(rectF2.left - f11, rectF2.top - f11, rectF2.right + f11, rectF2.bottom + f11);
        rectF.set(this.f75472d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.airbnb.lottie.d.b("StrokeContent#getBounds");
    }

    @Override // f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        com.airbnb.lottie.d.a("StrokeContent#draw");
        if (n.j.h(matrix)) {
            com.airbnb.lottie.d.b("StrokeContent#draw");
            return;
        }
        this.f75477i.setAlpha(n.i.c((int) ((((i11 / 255.0f) * ((g.e) this.f75479k).o()) / 100.0f) * 255.0f), 0, 255));
        this.f75477i.setStrokeWidth(((g.c) this.f75478j).o() * n.j.g(matrix));
        if (this.f75477i.getStrokeWidth() <= 0.0f) {
            com.airbnb.lottie.d.b("StrokeContent#draw");
            return;
        }
        c(matrix);
        g.a<ColorFilter, ColorFilter> aVar = this.f75482n;
        if (aVar != null) {
            this.f75477i.setColorFilter(aVar.h());
        }
        for (int i12 = 0; i12 < this.f75475g.size(); i12++) {
            b bVar = this.f75475g.get(i12);
            if (bVar.f75484b != null) {
                h(canvas, bVar, matrix);
            } else {
                com.airbnb.lottie.d.a("StrokeContent#buildPath");
                this.f75470b.reset();
                for (int size = bVar.f75483a.size() - 1; size >= 0; size--) {
                    this.f75470b.addPath(((m) bVar.f75483a.get(size)).getPath(), matrix);
                }
                com.airbnb.lottie.d.b("StrokeContent#buildPath");
                com.airbnb.lottie.d.a("StrokeContent#drawPath");
                canvas.drawPath(this.f75470b, this.f75477i);
                com.airbnb.lottie.d.b("StrokeContent#drawPath");
            }
        }
        com.airbnb.lottie.d.b("StrokeContent#draw");
    }

    @Override // g.a.b
    public void e() {
        this.f75473e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // f.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(java.util.List<f.c> r8, java.util.List<f.c> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            f.c r3 = (f.c) r3
            boolean r4 = r3 instanceof f.s
            if (r4 == 0) goto L1f
            f.s r3 = (f.s) r3
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r4 = r3.i()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.a(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            f.c r3 = (f.c) r3
            boolean r4 = r3 instanceof f.s
            if (r4 == 0) goto L55
            r4 = r3
            f.s r4 = (f.s) r4
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = r4.i()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r6 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List<f.a$b> r3 = r7.f75475g
            r3.add(r0)
        L4c:
            f.a$b r0 = new f.a$b
            r0.<init>(r4)
            r4.a(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof f.m
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            f.a$b r0 = new f.a$b
            r0.<init>(r2)
        L60:
            java.util.List r4 = f.a.b.a(r0)
            f.m r3 = (f.m) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List<f.a$b> r8 = r7.f75475g
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.f(java.util.List, java.util.List):void");
    }

    @Override // i.e
    public void g(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        n.i.l(dVar, i11, list, dVar2, this);
    }
}
