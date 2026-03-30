package ai0;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class i extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BigInteger f600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BigInteger f601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f602g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BigInteger f603i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BigInteger f604k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private q f605o;

    public i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f605o = null;
        this.f596a = BigInteger.valueOf(0L);
        this.f597b = bigInteger;
        this.f598c = bigInteger2;
        this.f599d = bigInteger3;
        this.f600e = bigInteger4;
        this.f601f = bigInteger5;
        this.f602g = bigInteger6;
        this.f603i = bigInteger7;
        this.f604k = bigInteger8;
    }

    public static i j(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(this.f596a));
        eVar.a(new org.bouncycastle.asn1.j(k()));
        eVar.a(new org.bouncycastle.asn1.j(o()));
        eVar.a(new org.bouncycastle.asn1.j(n()));
        eVar.a(new org.bouncycastle.asn1.j(l()));
        eVar.a(new org.bouncycastle.asn1.j(m()));
        eVar.a(new org.bouncycastle.asn1.j(h()));
        eVar.a(new org.bouncycastle.asn1.j(i()));
        eVar.a(new org.bouncycastle.asn1.j(g()));
        q qVar = this.f605o;
        if (qVar != null) {
            eVar.a(qVar);
        }
        return new z0(eVar);
    }

    public BigInteger g() {
        return this.f604k;
    }

    public BigInteger h() {
        return this.f602g;
    }

    public BigInteger i() {
        return this.f603i;
    }

    public BigInteger k() {
        return this.f597b;
    }

    public BigInteger l() {
        return this.f600e;
    }

    public BigInteger m() {
        return this.f601f;
    }

    public BigInteger n() {
        return this.f599d;
    }

    public BigInteger o() {
        return this.f598c;
    }

    private i(q qVar) {
        this.f605o = null;
        Enumeration enumerationR = qVar.r();
        BigInteger bigIntegerQ = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        if (bigIntegerQ.intValue() != 0 && bigIntegerQ.intValue() != 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        this.f596a = bigIntegerQ;
        this.f597b = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        this.f598c = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        this.f599d = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        this.f600e = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        this.f601f = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        this.f602g = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        this.f603i = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        this.f604k = ((org.bouncycastle.asn1.j) enumerationR.nextElement()).q();
        if (enumerationR.hasMoreElements()) {
            this.f605o = (q) enumerationR.nextElement();
        }
    }
}
