package f;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import g.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements c, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f75598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f75599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.b> f75600c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ShapeTrimPath.Type f75601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g.a<?, Float> f75602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g.a<?, Float> f75603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g.a<?, Float> f75604g;

    public s(com.airbnb.lottie.model.layer.a aVar, ShapeTrimPath shapeTrimPath) {
        this.f75598a = shapeTrimPath.c();
        this.f75599b = shapeTrimPath.g();
        this.f75601d = shapeTrimPath.f();
        g.a<Float, Float> aVarA = shapeTrimPath.e().a();
        this.f75602e = aVarA;
        g.a<Float, Float> aVarA2 = shapeTrimPath.b().a();
        this.f75603f = aVarA2;
        g.a<Float, Float> aVarA3 = shapeTrimPath.d().a();
        this.f75604g = aVarA3;
        aVar.i(aVarA);
        aVar.i(aVarA2);
        aVar.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    void a(a.b bVar) {
        this.f75600c.add(bVar);
    }

    public g.a<?, Float> c() {
        return this.f75603f;
    }

    @Override // g.a.b
    public void e() {
        for (int i11 = 0; i11 < this.f75600c.size(); i11++) {
            this.f75600c.get(i11).e();
        }
    }

    public g.a<?, Float> g() {
        return this.f75604g;
    }

    public g.a<?, Float> h() {
        return this.f75602e;
    }

    ShapeTrimPath.Type i() {
        return this.f75601d;
    }

    public boolean j() {
        return this.f75599b;
    }

    @Override // f.c
    public void f(List<c> list, List<c> list2) {
    }
}
