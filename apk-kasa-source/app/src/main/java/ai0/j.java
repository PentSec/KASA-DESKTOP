package ai0;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class j extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f607b;

    public j(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f606a = bigInteger;
        this.f607b = bigInteger2;
    }

    public static j g(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(h()));
        eVar.a(new org.bouncycastle.asn1.j(i()));
        return new z0(eVar);
    }

    public BigInteger h() {
        return this.f606a;
    }

    public BigInteger i() {
        return this.f607b;
    }

    private j(q qVar) {
        if (qVar.size() == 2) {
            Enumeration enumerationR = qVar.r();
            this.f606a = org.bouncycastle.asn1.j.n(enumerationR.nextElement()).p();
            this.f607b = org.bouncycastle.asn1.j.n(enumerationR.nextElement()).p();
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
    }
}
