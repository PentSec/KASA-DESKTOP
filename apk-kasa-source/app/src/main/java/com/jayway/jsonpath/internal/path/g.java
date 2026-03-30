package com.jayway.jsonpath.internal.path;

/* JADX INFO: compiled from: RootPathToken.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f9651e = this;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9652f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f9653g;

    /* JADX INFO: compiled from: RootPathToken.java */
    class a implements d5.e {
        a() {
        }

        @Override // d5.e
        public d5.e a(c cVar) {
            g.this.n(cVar);
            return this;
        }
    }

    g(char c11) {
        this.f9653g = Character.toString(c11);
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public void b(String str, x4.f fVar, Object obj, d5.c cVar) {
        if (!g()) {
            l().b(this.f9653g, fVar, obj, cVar);
            return;
        }
        if (!cVar.d()) {
            fVar = x4.f.f92465b;
        }
        cVar.b(this.f9653g, fVar, obj);
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public String c() {
        return this.f9653g;
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public boolean j() {
        return true;
    }

    public g n(c cVar) {
        this.f9651e = this.f9651e.a(cVar);
        this.f9652f++;
        return this;
    }

    public d5.e o() {
        return new a();
    }

    public boolean p() {
        return this.f9651e instanceof b;
    }
}
