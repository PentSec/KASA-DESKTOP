package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gk0.a f90852c;

    public d(int i11, int i12, gk0.a aVar) {
        this.f90850a = i11;
        this.f90851b = i12;
        this.f90852c = new gk0.a(aVar);
    }

    public static d h(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(this.f90850a));
        eVar.a(new org.bouncycastle.asn1.j(this.f90851b));
        eVar.a(new v0(this.f90852c.c()));
        return new z0(eVar);
    }

    public gk0.a g() {
        return new gk0.a(this.f90852c);
    }

    public int i() {
        return this.f90850a;
    }

    public int j() {
        return this.f90851b;
    }

    private d(q qVar) {
        this.f90850a = ((org.bouncycastle.asn1.j) qVar.q(0)).q().intValue();
        this.f90851b = ((org.bouncycastle.asn1.j) qVar.q(1)).q().intValue();
        this.f90852c = new gk0.a(((org.bouncycastle.asn1.n) qVar.q(2)).p());
    }
}
