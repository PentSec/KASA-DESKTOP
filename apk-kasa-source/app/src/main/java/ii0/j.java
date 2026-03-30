package ii0;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class j extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.j f78490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.j f78491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    org.bouncycastle.asn1.j f78492c;

    public j(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f78490a = new org.bouncycastle.asn1.j(bigInteger);
        this.f78491b = new org.bouncycastle.asn1.j(bigInteger2);
        this.f78492c = new org.bouncycastle.asn1.j(bigInteger3);
    }

    public static j h(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78490a);
        eVar.a(this.f78491b);
        eVar.a(this.f78492c);
        return new z0(eVar);
    }

    public BigInteger g() {
        return this.f78492c.p();
    }

    public BigInteger i() {
        return this.f78490a.p();
    }

    public BigInteger j() {
        return this.f78491b.p();
    }

    private j(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() != 3) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        Enumeration enumerationR = qVar.r();
        this.f78490a = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f78491b = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f78492c = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
    }
}
