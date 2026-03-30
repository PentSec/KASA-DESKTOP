package sk0;

/* JADX INFO: loaded from: classes8.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f89198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f89199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f89200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f89201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f89202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    n f89203f;

    n() {
    }

    static n a(n nVar, p pVar, p pVar2) {
        if (nVar == null) {
            return null;
        }
        n nVarA = a(nVar.f89203f, pVar, pVar2);
        nVar.f89203f = nVarA;
        int i11 = nVar.f89198a.f89215c;
        int i12 = nVar.f89199b.f89215c;
        int i13 = pVar.f89215c;
        int i14 = pVar2 == null ? Integer.MAX_VALUE : pVar2.f89215c;
        if (i13 >= i12 || i14 <= i11) {
            return nVar;
        }
        if (i13 <= i11) {
            if (i14 >= i12) {
                return nVarA;
            }
            nVar.f89198a = pVar2;
            return nVar;
        }
        if (i14 >= i12) {
            nVar.f89199b = pVar;
            return nVar;
        }
        n nVar2 = new n();
        nVar2.f89198a = pVar2;
        nVar2.f89199b = nVar.f89199b;
        nVar2.f89200c = nVar.f89200c;
        nVar2.f89201d = nVar.f89201d;
        nVar2.f89202e = nVar.f89202e;
        nVar2.f89203f = nVar.f89203f;
        nVar.f89199b = pVar;
        nVar.f89203f = nVar2;
        return nVar;
    }
}
