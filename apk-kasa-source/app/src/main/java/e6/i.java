package e6;

/* JADX INFO: compiled from: SyncedCoalescer.java */
/* JADX INFO: loaded from: classes3.dex */
class i implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f74965a;

    public i(e eVar) {
        this.f74965a = eVar;
    }

    @Override // e6.e
    public synchronized Object a(Object obj) {
        return this.f74965a.a(obj);
    }
}
