package ji0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class n extends org.bouncycastle.asn1.l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.m f80141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ASN1Primitive f80142b;

    public n(int i11, int i12) {
        this(i11, i12, 0, 0);
    }

    public static n h(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f80141a);
        eVar.a(this.f80142b);
        return new z0(eVar);
    }

    public org.bouncycastle.asn1.m g() {
        return this.f80141a;
    }

    public ASN1Primitive i() {
        return this.f80142b;
    }

    public n(int i11, int i12, int i13, int i14) {
        this.f80141a = p.O2;
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(i11));
        if (i13 == 0) {
            if (i14 != 0) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            eVar.a(p.Q2);
            eVar.a(new org.bouncycastle.asn1.j(i12));
        } else {
            if (i13 <= i12 || i14 <= i13) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            eVar.a(p.R2);
            org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
            eVar2.a(new org.bouncycastle.asn1.j(i12));
            eVar2.a(new org.bouncycastle.asn1.j(i13));
            eVar2.a(new org.bouncycastle.asn1.j(i14));
            eVar.a(new z0(eVar2));
        }
        this.f80142b = new z0(eVar);
    }

    public n(BigInteger bigInteger) {
        this.f80141a = p.N2;
        this.f80142b = new org.bouncycastle.asn1.j(bigInteger);
    }

    private n(q qVar) {
        this.f80141a = org.bouncycastle.asn1.m.s(qVar.q(0));
        this.f80142b = qVar.q(1).c();
    }
}
