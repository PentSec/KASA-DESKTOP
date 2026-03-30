package f;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeStroke;

/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.a f75593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f75594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f75595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g.a<Integer, Integer> f75596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private g.a<ColorFilter, ColorFilter> f75597s;

    public r(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, ShapeStroke shapeStroke) {
        super(gVar, aVar, shapeStroke.b().toPaintCap(), shapeStroke.e().toPaintJoin(), shapeStroke.g(), shapeStroke.i(), shapeStroke.j(), shapeStroke.f(), shapeStroke.d());
        this.f75593o = aVar;
        this.f75594p = shapeStroke.h();
        this.f75595q = shapeStroke.k();
        g.a<Integer, Integer> aVarA = shapeStroke.c().a();
        this.f75596r = aVarA;
        aVarA.a(this);
        aVar.i(aVarA);
    }

    @Override // f.a, i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        super.a(t11, cVar);
        if (t11 == com.airbnb.lottie.l.f2374b) {
            this.f75596r.m(cVar);
            return;
        }
        if (t11 == com.airbnb.lottie.l.C) {
            g.a<ColorFilter, ColorFilter> aVar = this.f75597s;
            if (aVar != null) {
                this.f75593o.C(aVar);
            }
            if (cVar == null) {
                this.f75597s = null;
                return;
            }
            g.p pVar = new g.p(cVar);
            this.f75597s = pVar;
            pVar.a(this);
            this.f75593o.i(this.f75596r);
        }
    }

    @Override // f.a, f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        if (this.f75595q) {
            return;
        }
        this.f75477i.setColor(((g.b) this.f75596r).o());
        g.a<ColorFilter, ColorFilter> aVar = this.f75597s;
        if (aVar != null) {
            this.f75477i.setColorFilter(aVar.h());
        }
        super.d(canvas, matrix, i11);
    }

    @Override // f.c
    public String getName() {
        return this.f75594p;
    }
}
