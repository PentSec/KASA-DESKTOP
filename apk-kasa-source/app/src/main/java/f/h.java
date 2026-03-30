package f;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.content.GradientType;
import g.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f75515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f75516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.a f75517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LongSparseArray<LinearGradient> f75518d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LongSparseArray<RadialGradient> f75519e = new LongSparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f75520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f75521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f75522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<m> f75523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final GradientType f75524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g.a<k.c, k.c> f75525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g.a<Integer, Integer> f75526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g.a<PointF, PointF> f75527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final g.a<PointF, PointF> f75528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private g.a<ColorFilter, ColorFilter> f75529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private g.p f75530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.airbnb.lottie.g f75531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f75532r;

    public h(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, k.d dVar) {
        Path path = new Path();
        this.f75520f = path;
        this.f75521g = new e.a(1);
        this.f75522h = new RectF();
        this.f75523i = new ArrayList();
        this.f75517c = aVar;
        this.f75515a = dVar.f();
        this.f75516b = dVar.i();
        this.f75531q = gVar;
        this.f75524j = dVar.e();
        path.setFillType(dVar.c());
        this.f75532r = (int) (gVar.n().d() / 32.0f);
        g.a<k.c, k.c> aVarA = dVar.d().a();
        this.f75525k = aVarA;
        aVarA.a(this);
        aVar.i(aVarA);
        g.a<Integer, Integer> aVarA2 = dVar.g().a();
        this.f75526l = aVarA2;
        aVarA2.a(this);
        aVar.i(aVarA2);
        g.a<PointF, PointF> aVarA3 = dVar.h().a();
        this.f75527m = aVarA3;
        aVarA3.a(this);
        aVar.i(aVarA3);
        g.a<PointF, PointF> aVarA4 = dVar.b().a();
        this.f75528n = aVarA4;
        aVarA4.a(this);
        aVar.i(aVarA4);
    }

    private int[] c(int[] iArr) {
        g.p pVar = this.f75530p;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.h();
            int i11 = 0;
            if (iArr.length == numArr.length) {
                while (i11 < iArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i11 < numArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            }
        }
        return iArr;
    }

    private int h() {
        int iRound = Math.round(this.f75527m.f() * this.f75532r);
        int iRound2 = Math.round(this.f75528n.f() * this.f75532r);
        int iRound3 = Math.round(this.f75525k.f() * this.f75532r);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    private LinearGradient i() {
        long jH = h();
        LinearGradient linearGradient = this.f75518d.get(jH);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.f75527m.h();
        PointF pointFH2 = this.f75528n.h();
        k.c cVarH = this.f75525k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, c(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.f75518d.put(jH, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient j() {
        long jH = h();
        RadialGradient radialGradient = this.f75519e.get(jH);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.f75527m.h();
        PointF pointFH2 = this.f75528n.h();
        k.c cVarH = this.f75525k.h();
        int[] iArrC = c(cVarH.a());
        float[] fArrB = cVarH.b();
        float f11 = pointFH.x;
        float f12 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f11, pointFH2.y - f12);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f11, f12, fHypot, iArrC, fArrB, Shader.TileMode.CLAMP);
        this.f75519e.put(jH, radialGradient2);
        return radialGradient2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        if (t11 == com.airbnb.lottie.l.f2376d) {
            this.f75526l.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.C) {
            g.a<ColorFilter, ColorFilter> aVar = this.f75529o;
            if (aVar != null) {
                this.f75517c.C(aVar);
            }
            if (cVar == null) {
                this.f75529o = null;
                return;
            }
            g.p pVar = new g.p(cVar);
            this.f75529o = pVar;
            pVar.a(this);
            this.f75517c.i(this.f75529o);
            return;
        }
        if (t11 == com.airbnb.lottie.l.D) {
            g.p pVar2 = this.f75530p;
            if (pVar2 != null) {
                this.f75517c.C(pVar2);
            }
            if (cVar == null) {
                this.f75530p = null;
                return;
            }
            g.p pVar3 = new g.p(cVar);
            this.f75530p = pVar3;
            pVar3.a(this);
            this.f75517c.i(this.f75530p);
        }
    }

    @Override // f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        this.f75520f.reset();
        for (int i11 = 0; i11 < this.f75523i.size(); i11++) {
            this.f75520f.addPath(this.f75523i.get(i11).getPath(), matrix);
        }
        this.f75520f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        if (this.f75516b) {
            return;
        }
        com.airbnb.lottie.d.a("GradientFillContent#draw");
        this.f75520f.reset();
        for (int i12 = 0; i12 < this.f75523i.size(); i12++) {
            this.f75520f.addPath(this.f75523i.get(i12).getPath(), matrix);
        }
        this.f75520f.computeBounds(this.f75522h, false);
        Shader shaderI = this.f75524j == GradientType.LINEAR ? i() : j();
        shaderI.setLocalMatrix(matrix);
        this.f75521g.setShader(shaderI);
        g.a<ColorFilter, ColorFilter> aVar = this.f75529o;
        if (aVar != null) {
            this.f75521g.setColorFilter(aVar.h());
        }
        this.f75521g.setAlpha(n.i.c((int) ((((i11 / 255.0f) * this.f75526l.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f75520f, this.f75521g);
        com.airbnb.lottie.d.b("GradientFillContent#draw");
    }

    @Override // g.a.b
    public void e() {
        this.f75531q.invalidateSelf();
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            c cVar = list2.get(i11);
            if (cVar instanceof m) {
                this.f75523i.add((m) cVar);
            }
        }
    }

    @Override // i.e
    public void g(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        n.i.l(dVar, i11, list, dVar2, this);
    }

    @Override // f.c
    public String getName() {
        return this.f75515a;
    }
}
