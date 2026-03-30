package ji0;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.j f80091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.bouncycastle.asn1.j f80092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.bouncycastle.asn1.j f80093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final org.bouncycastle.asn1.j f80094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f80095e;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, f fVar) {
        if (bigInteger == null) {
            throw new IllegalArgumentException("'p' cannot be null");
        }
        if (bigInteger2 == null) {
            throw new IllegalArgumentException("'g' cannot be null");
        }
        if (bigInteger3 == null) {
            throw new IllegalArgumentException("'q' cannot be null");
        }
        this.f80091a = new org.bouncycastle.asn1.j(bigInteger);
        this.f80092b = new org.bouncycastle.asn1.j(bigInteger2);
        this.f80093c = new org.bouncycastle.asn1.j(bigInteger3);
        this.f80094d = bigInteger4 != null ? new org.bouncycastle.asn1.j(bigInteger4) : null;
        this.f80095e = fVar;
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

    private static ASN1Encodable j(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (ASN1Encodable) enumeration.nextElement();
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f80091a);
        eVar.a(this.f80092b);
        eVar.a(this.f80093c);
        org.bouncycastle.asn1.j jVar = this.f80094d;
        if (jVar != null) {
            eVar.a(jVar);
        }
        f fVar = this.f80095e;
        if (fVar != null) {
            eVar.a(fVar);
        }
        return new z0(eVar);
    }

    public BigInteger g() {
        return this.f80092b.p();
    }

    public BigInteger i() {
        org.bouncycastle.asn1.j jVar = this.f80094d;
        if (jVar == null) {
            return null;
        }
        return jVar.p();
    }

    public BigInteger k() {
        return this.f80091a.p();
    }

    public BigInteger l() {
        return this.f80093c.p();
    }

    public f m() {
        return this.f80095e;
    }

    private d(q qVar) {
        if (qVar.size() < 3 || qVar.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        Enumeration enumerationR = qVar.r();
        this.f80091a = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f80092b = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f80093c = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        ASN1Encodable aSN1EncodableJ = j(enumerationR);
        if (aSN1EncodableJ == null || !(aSN1EncodableJ instanceof org.bouncycastle.asn1.j)) {
            this.f80094d = null;
        } else {
            this.f80094d = org.bouncycastle.asn1.j.n(aSN1EncodableJ);
            aSN1EncodableJ = j(enumerationR);
        }
        if (aSN1EncodableJ != null) {
            this.f80095e = f.g(aSN1EncodableJ.c());
        } else {
            this.f80095e = null;
        }
    }
}
