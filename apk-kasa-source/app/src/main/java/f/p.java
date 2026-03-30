package f;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import g.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements e, m, j, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f75576a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f75577b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.g f75578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.a f75579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f75580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f75581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g.a<Float, Float> f75582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g.a<Float, Float> f75583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g.o f75584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f75585j;

    public p(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, k.f fVar) {
        this.f75578c = gVar;
        this.f75579d = aVar;
        this.f75580e = fVar.c();
        this.f75581f = fVar.f();
        g.a<Float, Float> aVarA = fVar.b().a();
        this.f75582g = aVarA;
        aVar.i(aVarA);
        aVarA.a(this);
        g.a<Float, Float> aVarA2 = fVar.d().a();
        this.f75583h = aVarA2;
        aVar.i(aVarA2);
        aVarA2.a(this);
        g.o oVarB = fVar.e().b();
        this.f75584i = oVarB;
        oVarB.a(aVar);
        oVarB.b(this);
    }

    @Override // i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        if (this.f75584i.c(t11, cVar)) {
            return;
        }
        if (t11 == com.airbnb.lottie.l.f2389q) {
            this.f75582g.m(cVar);
        } else if (t11 == com.airbnb.lottie.l.f2390r) {
            this.f75583h.m(cVar);
        }
    }

    @Override // f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        this.f75585j.b(rectF, matrix, z11);
    }

    @Override // f.j
    public void c(ListIterator<c> listIterator) {
        if (this.f75585j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f75585j = new d(this.f75578c, this.f75579d, "Repeater", this.f75581f, arrayList, null);
    }

    @Override // f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        float fFloatValue = this.f75582g.h().floatValue();
        float fFloatValue2 = this.f75583h.h().floatValue();
        float fFloatValue3 = this.f75584i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.f75584i.e().h().floatValue() / 100.0f;
        for (int i12 = ((int) fFloatValue) - 1; i12 >= 0; i12--) {
            this.f75576a.set(matrix);
            float f11 = i12;
            this.f75576a.preConcat(this.f75584i.g(f11 + fFloatValue2));
            this.f75585j.d(canvas, this.f75576a, (int) (i11 * n.i.j(fFloatValue3, fFloatValue4, f11 / fFloatValue)));
        }
    }

    @Override // g.a.b
    public void e() {
        this.f75578c.invalidateSelf();
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        this.f75585j.f(list, list2);
    }

    @Override // i.e
    public void g(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        n.i.l(dVar, i11, list, dVar2, this);
    }

    @Override // f.c
    public String getName() {
        return this.f75580e;
    }

    @Override // f.m
    public Path getPath() {
        Path path = this.f75585j.getPath();
        this.f75577b.reset();
        float fFloatValue = this.f75582g.h().floatValue();
        float fFloatValue2 = this.f75583h.h().floatValue();
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f75576a.set(this.f75584i.g(i11 + fFloatValue2));
            this.f75577b.addPath(path, this.f75576a);
        }
        return this.f75577b;
    }
}
