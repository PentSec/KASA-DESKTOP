package f;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f75533o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f75534p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final LongSparseArray<LinearGradient> f75535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final LongSparseArray<RadialGradient> f75536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final RectF f75537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final GradientType f75538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f75539u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g.a<k.c, k.c> f75540v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final g.a<PointF, PointF> f75541w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final g.a<PointF, PointF> f75542x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private g.p f75543y;

    public i(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.a aVar2) {
        super(gVar, aVar, aVar2.b().toPaintCap(), aVar2.g().toPaintJoin(), aVar2.i(), aVar2.k(), aVar2.m(), aVar2.h(), aVar2.c());
        this.f75535q = new LongSparseArray<>();
        this.f75536r = new LongSparseArray<>();
        this.f75537s = new RectF();
        this.f75533o = aVar2.j();
        this.f75538t = aVar2.f();
        this.f75534p = aVar2.n();
        this.f75539u = (int) (gVar.n().d() / 32.0f);
        g.a<k.c, k.c> aVarA = aVar2.e().a();
        this.f75540v = aVarA;
        aVarA.a(this);
        aVar.i(aVarA);
        g.a<PointF, PointF> aVarA2 = aVar2.l().a();
        this.f75541w = aVarA2;
        aVarA2.a(this);
        aVar.i(aVarA2);
        g.a<PointF, PointF> aVarA3 = aVar2.d().a();
        this.f75542x = aVarA3;
        aVarA3.a(this);
        aVar.i(aVarA3);
    }

    private int[] i(int[] iArr) {
        g.p pVar = this.f75543y;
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

    private int j() {
        int iRound = Math.round(this.f75541w.f() * this.f75539u);
        int iRound2 = Math.round(this.f75542x.f() * this.f75539u);
        int iRound3 = Math.round(this.f75540v.f() * this.f75539u);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    private LinearGradient k() {
        long j11 = j();
        LinearGradient linearGradient = this.f75535q.get(j11);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.f75541w.h();
        PointF pointFH2 = this.f75542x.h();
        k.c cVarH = this.f75540v.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, i(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.f75535q.put(j11, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient l() {
        long j11 = j();
        RadialGradient radialGradient = this.f75536r.get(j11);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.f75541w.h();
        PointF pointFH2 = this.f75542x.h();
        k.c cVarH = this.f75540v.h();
        int[] iArrI = i(cVarH.a());
        float[] fArrB = cVarH.b();
        RadialGradient radialGradient2 = new RadialGradient(pointFH.x, pointFH.y, (float) Math.hypot(pointFH2.x - r7, pointFH2.y - r8), iArrI, fArrB, Shader.TileMode.CLAMP);
        this.f75536r.put(j11, radialGradient2);
        return radialGradient2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.a, i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        super.a(t11, cVar);
        if (t11 == com.airbnb.lottie.l.D) {
            g.p pVar = this.f75543y;
            if (pVar != null) {
                this.f75474f.C(pVar);
            }
            if (cVar == null) {
                this.f75543y = null;
                return;
            }
            g.p pVar2 = new g.p(cVar);
            this.f75543y = pVar2;
            pVar2.a(this);
            this.f75474f.i(this.f75543y);
        }
    }

    @Override // f.a, f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        if (this.f75534p) {
            return;
        }
        b(this.f75537s, matrix, false);
        Shader shaderK = this.f75538t == GradientType.LINEAR ? k() : l();
        shaderK.setLocalMatrix(matrix);
        this.f75477i.setShader(shaderK);
        super.d(canvas, matrix, i11);
    }

    @Override // f.c
    public String getName() {
        return this.f75533o;
    }
}
