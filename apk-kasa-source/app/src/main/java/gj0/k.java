package gj0;

import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes8.dex */
public class k implements AlgorithmParameterSpec, fj0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f76676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f76677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f76679d;

    public k(m mVar) {
        this.f76676a = mVar;
        this.f76678c = ph0.a.f86564p.r();
        this.f76679d = null;
    }

    public static k e(ph0.e eVar) {
        return eVar.h() != null ? new k(eVar.j().r(), eVar.g().r(), eVar.h().r()) : new k(eVar.j().r(), eVar.g().r());
    }

    @Override // fj0.a
    public m a() {
        return this.f76676a;
    }

    @Override // fj0.a
    public String b() {
        return this.f76677b;
    }

    @Override // fj0.a
    public String c() {
        return this.f76679d;
    }

    @Override // fj0.a
    public String d() {
        return this.f76678c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!this.f76676a.equals(kVar.f76676a) || !this.f76678c.equals(kVar.f76678c)) {
            return false;
        }
        String str = this.f76679d;
        String str2 = kVar.f76679d;
        return str == str2 || (str != null && str.equals(str2));
    }

    public int hashCode() {
        int iHashCode = this.f76676a.hashCode() ^ this.f76678c.hashCode();
        String str = this.f76679d;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    public k(String str, String str2) {
        this(str, str2, null);
    }

    public k(String str, String str2, String str3) {
        ph0.d dVarA;
        try {
            dVarA = ph0.c.a(new org.bouncycastle.asn1.m(str));
        } catch (IllegalArgumentException unused) {
            org.bouncycastle.asn1.m mVarB = ph0.c.b(str);
            if (mVarB != null) {
                str = mVarB.r();
                dVarA = ph0.c.a(mVarB);
            } else {
                dVarA = null;
            }
        }
        if (dVarA == null) {
            throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
        }
        this.f76676a = new m(dVarA.h(), dVarA.i(), dVarA.g());
        this.f76677b = str;
        this.f76678c = str2;
        this.f76679d = str3;
    }
}
