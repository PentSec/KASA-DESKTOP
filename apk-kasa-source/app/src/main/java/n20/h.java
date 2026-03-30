package n20;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MotionDetectSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f83122d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<e> f83123e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f83124f = new c();

    public h a() {
        h hVar = new h();
        hVar.h(this.f83120b);
        hVar.g(this.f83119a);
        hVar.k(this.f83121c);
        hVar.i(this.f83122d);
        hVar.j(this.f83123e);
        c cVar = this.f83124f;
        if (cVar != null) {
            hVar.f(cVar);
        }
        return hVar;
    }

    public Boolean b() {
        return this.f83122d;
    }

    public List<e> c() {
        return Collections.unmodifiableList(this.f83123e);
    }

    public int d() {
        return this.f83121c;
    }

    public boolean e() {
        return this.f83120b;
    }

    public boolean equals(Object obj) {
        c cVar;
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.f83120b == this.f83120b && hVar.f83119a == this.f83119a && hVar.f83121c == this.f83121c && hVar.f83122d == this.f83122d && hVar.f83123e.equals(this.f83123e)) {
                c cVar2 = hVar.f83124f;
                if (cVar2 == null || (cVar = this.f83124f) == null) {
                    return true;
                }
                return cVar2.equals(cVar);
            }
        }
        return false;
    }

    public void f(c cVar) {
        this.f83124f = cVar.a();
    }

    public void g(boolean z11) {
        this.f83119a = z11;
    }

    public void h(boolean z11) {
        this.f83120b = z11;
    }

    public void i(Boolean bool) {
        this.f83122d = bool;
    }

    public void j(List<e> list) {
        this.f83123e.clear();
        this.f83123e.addAll(list);
    }

    public void k(int i11) {
        this.f83121c = i11;
    }
}
