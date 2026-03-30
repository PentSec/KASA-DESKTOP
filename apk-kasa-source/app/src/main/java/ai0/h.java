package ai0;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class h extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.j f591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ii0.a f592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private s f594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private org.bouncycastle.asn1.b f595e;

    public h(ii0.a aVar, ASN1Encodable aSN1Encodable) throws IOException {
        this(aVar, aSN1Encodable, null, null);
    }

    public static h h(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(q.n(obj));
        }
        return null;
    }

    private static int j(org.bouncycastle.asn1.j jVar) {
        BigInteger bigIntegerQ = jVar.q();
        if (bigIntegerQ.compareTo(org.bouncycastle.util.b.f85476a) < 0 || bigIntegerQ.compareTo(org.bouncycastle.util.b.f85477b) > 0) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        return bigIntegerQ.intValue();
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f591a);
        eVar.a(this.f592b);
        eVar.a(this.f593c);
        if (this.f594d != null) {
            eVar.a(new e1(false, 0, this.f594d));
        }
        if (this.f595e != null) {
            eVar.a(new e1(false, 1, this.f595e));
        }
        return new z0(eVar);
    }

    public s g() {
        return this.f594d;
    }

    public ii0.a i() {
        return this.f592b;
    }

    public boolean k() {
        return this.f595e != null;
    }

    public ASN1Encodable l() throws IOException {
        return ASN1Primitive.j(this.f593c.p());
    }

    public h(ii0.a aVar, ASN1Encodable aSN1Encodable, s sVar) throws IOException {
        this(aVar, aSN1Encodable, sVar, null);
    }

    public h(ii0.a aVar, ASN1Encodable aSN1Encodable, s sVar, byte[] bArr) throws IOException {
        this.f591a = new org.bouncycastle.asn1.j(bArr != null ? org.bouncycastle.util.b.f85477b : org.bouncycastle.util.b.f85476a);
        this.f592b = aVar;
        this.f593c = new v0(aSN1Encodable);
        this.f594d = sVar;
        this.f595e = bArr == null ? null : new l0(bArr);
    }

    private h(q qVar) {
        Enumeration enumerationR = qVar.r();
        org.bouncycastle.asn1.j jVarN = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f591a = jVarN;
        int iJ = j(jVarN);
        this.f592b = ii0.a.h(enumerationR.nextElement());
        this.f593c = n.n(enumerationR.nextElement());
        int i11 = -1;
        while (enumerationR.hasMoreElements()) {
            w wVar = (w) enumerationR.nextElement();
            int iQ = wVar.q();
            if (iQ <= i11) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (iQ == 0) {
                this.f594d = s.p(wVar, false);
            } else {
                if (iQ != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (iJ < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                this.f595e = l0.u(wVar, false);
            }
            i11 = iQ;
        }
    }
}
