package sk0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f89224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected q f89225b;

    public q(int i11) {
        this(i11, null);
    }

    public abstract a A(int i11, u uVar, String str, boolean z11);

    public abstract void B(p pVar, p pVar2, p pVar3, String str);

    public abstract a C(int i11, u uVar, String str, boolean z11);

    public abstract void D(int i11, String str);

    public abstract void E(int i11, int i12);

    public abstract a a(String str, boolean z11);

    public abstract a b();

    public abstract void c(c cVar);

    public abstract void d();

    public abstract void e();

    public abstract void f(int i11, String str, String str2, String str3);

    public abstract void g(int i11, int i12, Object[] objArr, int i13, Object[] objArr2);

    public abstract void h(int i11, int i12);

    public abstract void i(int i11);

    public abstract a j(int i11, u uVar, String str, boolean z11);

    public abstract void k(int i11, int i12);

    public abstract void l(String str, String str2, m mVar, Object... objArr);

    public abstract void m(int i11, p pVar);

    public abstract void n(p pVar);

    public abstract void o(Object obj);

    public abstract void p(int i11, p pVar);

    public abstract void q(String str, String str2, String str3, p pVar, p pVar2, int i11);

    public abstract a r(int i11, u uVar, p[] pVarArr, p[] pVarArr2, int[] iArr, String str, boolean z11);

    public abstract void s(p pVar, int[] iArr, p[] pVarArr);

    public abstract void t(int i11, int i12);

    public void u(int i11, String str, String str2, String str3) {
        if (this.f89224a >= 327680) {
            v(i11, str, str2, str3, i11 == 185);
            return;
        }
        q qVar = this.f89225b;
        if (qVar != null) {
            qVar.u(i11, str, str2, str3);
        }
    }

    public abstract void v(int i11, String str, String str2, String str3, boolean z11);

    public abstract void w(String str, int i11);

    public abstract void x(String str, int i11);

    public abstract a y(int i11, String str, boolean z11);

    public abstract void z(int i11, int i12, p pVar, p... pVarArr);

    public q(int i11, q qVar) {
        if (i11 != 262144 && i11 != 327680) {
            throw new IllegalArgumentException();
        }
        this.f89224a = i11;
        this.f89225b = qVar;
    }
}
