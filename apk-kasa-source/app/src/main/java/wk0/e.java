package wk0;

/* JADX INFO: compiled from: HandlerFormatterCompiler.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f92209a;

    public e(m mVar) {
        this.f92209a = mVar;
    }

    public h a(String str) {
        g gVar = new g();
        while (!p.a(str)) {
            int i11 = Integer.MAX_VALUE;
            l lVar = null;
            for (l lVar2 : this.f92209a.a()) {
                int iIndexOf = str.indexOf(lVar2.b());
                if (iIndexOf != -1 && iIndexOf < i11) {
                    lVar = lVar2;
                    i11 = iIndexOf;
                }
            }
            if (lVar != null) {
                if (i11 > 0) {
                    gVar.b(new c(str.substring(0, i11)));
                }
                gVar.b(lVar);
                str = str.substring(i11 + lVar.b().length());
            } else {
                gVar.b(new c(str));
                str = null;
            }
        }
        return gVar;
    }
}
