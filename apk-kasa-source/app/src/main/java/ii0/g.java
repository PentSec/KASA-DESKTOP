package ii0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class g extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.c f78479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.j f78480b;

    private g(org.bouncycastle.asn1.q qVar) {
        this.f78479a = org.bouncycastle.asn1.c.q(false);
        this.f78480b = null;
        if (qVar.size() == 0) {
            this.f78479a = null;
            this.f78480b = null;
            return;
        }
        if (qVar.q(0) instanceof org.bouncycastle.asn1.c) {
            this.f78479a = org.bouncycastle.asn1.c.o(qVar.q(0));
        } else {
            this.f78479a = null;
            this.f78480b = org.bouncycastle.asn1.j.n(qVar.q(0));
        }
        if (qVar.size() > 1) {
            if (this.f78479a == null) {
                throw new IllegalArgumentException("wrong sequence in constructor");
            }
            this.f78480b = org.bouncycastle.asn1.j.n(qVar.q(1));
        }
    }

    public static g g(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj instanceof c0) {
            return g(c0.a((c0) obj));
        }
        if (obj != null) {
            return new g(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        org.bouncycastle.asn1.c cVar = this.f78479a;
        if (cVar != null) {
            eVar.a(cVar);
        }
        org.bouncycastle.asn1.j jVar = this.f78480b;
        if (jVar != null) {
            eVar.a(jVar);
        }
        return new z0(eVar);
    }

    public BigInteger h() {
        org.bouncycastle.asn1.j jVar = this.f78480b;
        if (jVar != null) {
            return jVar.q();
        }
        return null;
    }

    public boolean i() {
        org.bouncycastle.asn1.c cVar = this.f78479a;
        return cVar != null && cVar.r();
    }

    public String toString() {
        StringBuilder sb2;
        if (this.f78480b != null) {
            sb2 = new StringBuilder();
            sb2.append("BasicConstraints: isCa(");
            sb2.append(i());
            sb2.append("), pathLenConstraint = ");
            sb2.append(this.f78480b.q());
        } else {
            if (this.f78479a == null) {
                return "BasicConstraints: isCa(false)";
            }
            sb2 = new StringBuilder();
            sb2.append("BasicConstraints: isCa(");
            sb2.append(i());
            sb2.append(")");
        }
        return sb2.toString();
    }
}
