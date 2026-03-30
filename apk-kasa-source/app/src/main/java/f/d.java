package f;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import g.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements e, m, a.b, i.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f75486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f75487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f75488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f75489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f75490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f75491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f75492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c> f75493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.g f75494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private List<m> f75495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private g.o f75496k;

    public d(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, k.i iVar) {
        this(gVar, aVar, iVar.c(), iVar.d(), c(gVar, aVar, iVar.b()), h(iVar.b()));
    }

    private static List<c> c(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, List<k.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVarA = list.get(i11).a(gVar, aVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    @Nullable
    static j.l h(List<k.b> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            k.b bVar = list.get(i11);
            if (bVar instanceof j.l) {
                return (j.l) bVar;
            }
        }
        return null;
    }

    private boolean k() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f75493h.size(); i12++) {
            if ((this.f75493h.get(i12) instanceof e) && (i11 = i11 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        g.o oVar = this.f75496k;
        if (oVar != null) {
            oVar.c(t11, cVar);
        }
    }

    @Override // f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        this.f75488c.set(matrix);
        g.o oVar = this.f75496k;
        if (oVar != null) {
            this.f75488c.preConcat(oVar.f());
        }
        this.f75490e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f75493h.size() - 1; size >= 0; size--) {
            c cVar = this.f75493h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).b(this.f75490e, this.f75488c, z11);
                rectF.union(this.f75490e);
            }
        }
    }

    @Override // f.e
    public void d(Canvas canvas, Matrix matrix, int i11) {
        if (this.f75492g) {
            return;
        }
        this.f75488c.set(matrix);
        g.o oVar = this.f75496k;
        if (oVar != null) {
            this.f75488c.preConcat(oVar.f());
            i11 = (int) (((((this.f75496k.h() == null ? 100 : this.f75496k.h().h().intValue()) / 100.0f) * i11) / 255.0f) * 255.0f);
        }
        boolean z11 = this.f75494i.G() && k() && i11 != 255;
        if (z11) {
            this.f75487b.set(0.0f, 0.0f, 0.0f, 0.0f);
            b(this.f75487b, this.f75488c, true);
            this.f75486a.setAlpha(i11);
            n.j.m(canvas, this.f75487b, this.f75486a);
        }
        if (z11) {
            i11 = 255;
        }
        for (int size = this.f75493h.size() - 1; size >= 0; size--) {
            c cVar = this.f75493h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).d(canvas, this.f75488c, i11);
            }
        }
        if (z11) {
            canvas.restore();
        }
    }

    @Override // g.a.b
    public void e() {
        this.f75494i.invalidateSelf();
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f75493h.size());
        arrayList.addAll(list);
        for (int size = this.f75493h.size() - 1; size >= 0; size--) {
            c cVar = this.f75493h.get(size);
            cVar.f(arrayList, this.f75493h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // i.e
    public void g(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        if (dVar.h(getName(), i11)) {
            if (!"__container".equals(getName())) {
                dVar2 = dVar2.a(getName());
                if (dVar.c(getName(), i11)) {
                    list.add(dVar2.j(this));
                }
            }
            if (dVar.i(getName(), i11)) {
                int iE = i11 + dVar.e(getName(), i11);
                for (int i12 = 0; i12 < this.f75493h.size(); i12++) {
                    c cVar = this.f75493h.get(i12);
                    if (cVar instanceof i.e) {
                        ((i.e) cVar).g(dVar, iE, list, dVar2);
                    }
                }
            }
        }
    }

    @Override // f.c
    public String getName() {
        return this.f75491f;
    }

    @Override // f.m
    public Path getPath() {
        this.f75488c.reset();
        g.o oVar = this.f75496k;
        if (oVar != null) {
            this.f75488c.set(oVar.f());
        }
        this.f75489d.reset();
        if (this.f75492g) {
            return this.f75489d;
        }
        for (int size = this.f75493h.size() - 1; size >= 0; size--) {
            c cVar = this.f75493h.get(size);
            if (cVar instanceof m) {
                this.f75489d.addPath(((m) cVar).getPath(), this.f75488c);
            }
        }
        return this.f75489d;
    }

    List<m> i() {
        if (this.f75495j == null) {
            this.f75495j = new ArrayList();
            for (int i11 = 0; i11 < this.f75493h.size(); i11++) {
                c cVar = this.f75493h.get(i11);
                if (cVar instanceof m) {
                    this.f75495j.add((m) cVar);
                }
            }
        }
        return this.f75495j;
    }

    Matrix j() {
        g.o oVar = this.f75496k;
        if (oVar != null) {
            return oVar.f();
        }
        this.f75488c.reset();
        return this.f75488c;
    }

    d(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, String str, boolean z11, List<c> list, @Nullable j.l lVar) {
        this.f75486a = new e.a();
        this.f75487b = new RectF();
        this.f75488c = new Matrix();
        this.f75489d = new Path();
        this.f75490e = new RectF();
        this.f75491f = str;
        this.f75494i = gVar;
        this.f75492g = z11;
        this.f75493h = list;
        if (lVar != null) {
            g.o oVarB = lVar.b();
            this.f75496k = oVarB;
            oVarB.a(aVar);
            this.f75496k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).c(list.listIterator(list.size()));
        }
    }
}
