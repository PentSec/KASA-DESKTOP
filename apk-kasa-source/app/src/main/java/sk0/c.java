package sk0;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f89113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f89114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f89115c;

    protected c(String str) {
        this.f89113a = str;
    }

    final int a() {
        int i11 = 0;
        for (c cVar = this; cVar != null; cVar = cVar.f89115c) {
            i11++;
        }
        return i11;
    }

    final int b(g gVar, byte[] bArr, int i11, int i12, int i13) {
        int i14 = 0;
        for (c cVar = this; cVar != null; cVar = cVar.f89115c) {
            gVar.N(cVar.f89113a);
            i14 += cVar.g(gVar, bArr, i11, i12, i13).f89117b + 6;
        }
        return i14;
    }

    final void c(g gVar, byte[] bArr, int i11, int i12, int i13, d dVar) {
        for (c cVar = this; cVar != null; cVar = cVar.f89115c) {
            d dVarG = cVar.g(gVar, bArr, i11, i12, i13);
            dVar.i(gVar.N(cVar.f89113a)).g(dVarG.f89117b);
            dVar.f(dVarG.f89116a, 0, dVarG.f89117b);
        }
    }

    protected p[] d() {
        return null;
    }

    public boolean e() {
        return false;
    }

    protected c f(e eVar, int i11, int i12, char[] cArr, int i13, p[] pVarArr) {
        c cVar = new c(this.f89113a);
        byte[] bArr = new byte[i12];
        cVar.f89114b = bArr;
        System.arraycopy(eVar.f89118a, i11, bArr, 0, i12);
        return cVar;
    }

    protected d g(g gVar, byte[] bArr, int i11, int i12, int i13) {
        d dVar = new d();
        byte[] bArr2 = this.f89114b;
        dVar.f89116a = bArr2;
        dVar.f89117b = bArr2.length;
        return dVar;
    }
}
