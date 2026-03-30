package f;

import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import g.a;
import java.util.List;

/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements m, a.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f75587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f75588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.g f75589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g.a<?, Path> f75590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f75591f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f75586a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f75592g = new b();

    public q(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, k.j jVar) {
        this.f75587b = jVar.b();
        this.f75588c = jVar.d();
        this.f75589d = gVar;
        g.a<k.g, Path> aVarA = jVar.c().a();
        this.f75590e = aVarA;
        aVar.i(aVarA);
        aVarA.a(this);
    }

    private void a() {
        this.f75591f = false;
        this.f75589d.invalidateSelf();
    }

    @Override // g.a.b
    public void e() {
        a();
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVar = list.get(i11);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f75592g.a(sVar);
                    sVar.a(this);
                }
            }
        }
    }

    @Override // f.m
    public Path getPath() {
        if (this.f75591f) {
            return this.f75586a;
        }
        this.f75586a.reset();
        if (this.f75588c) {
            this.f75591f = true;
            return this.f75586a;
        }
        this.f75586a.set(this.f75590e.h());
        this.f75586a.setFillType(Path.FillType.EVEN_ODD);
        this.f75592g.b(this.f75586a);
        this.f75591f = true;
        return this.f75586a;
    }
}
