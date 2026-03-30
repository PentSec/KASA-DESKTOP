package yl;

import yl.d;

/* JADX INFO: compiled from: BuilderPageDelegateImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vl.a f93401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f93402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f93403c;

    c(vl.a aVar, d.a aVar2, boolean z11) {
        this.f93401a = aVar;
        this.f93402b = aVar2;
        this.f93403c = z11;
    }

    @Override // yl.b
    public void K() {
        d.a aVar = this.f93402b;
        if (aVar != null) {
            aVar.j();
        }
    }

    @Override // yl.b
    public void L() {
        d.a aVar = this.f93402b;
        if (aVar != null) {
            aVar.T1();
        }
    }

    @Override // yl.b
    public boolean e() {
        return this.f93403c;
    }

    @Override // yl.b
    public vl.a getBuilder() {
        return this.f93401a;
    }
}
