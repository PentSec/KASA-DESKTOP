package ji0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class j extends org.bouncycastle.asn1.l implements p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigInteger f80128g = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f80129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private hj0.d f80130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l f80131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f80132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BigInteger f80133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f80134f;

    public j(hj0.d dVar, hj0.h hVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this(dVar, new l(hVar), bigInteger, bigInteger2, bArr);
    }

    public static j j(Object obj) {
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
        eVar.a(new org.bouncycastle.asn1.j(f80128g));
        eVar.a(this.f80129a);
        eVar.a(new i(this.f80130b, this.f80134f));
        eVar.a(this.f80131c);
        eVar.a(new org.bouncycastle.asn1.j(this.f80132d));
        BigInteger bigInteger = this.f80133e;
        if (bigInteger != null) {
            eVar.a(new org.bouncycastle.asn1.j(bigInteger));
        }
        return new z0(eVar);
    }

    public hj0.d g() {
        return this.f80130b;
    }

    public hj0.h h() {
        return this.f80131c.g();
    }

    public BigInteger i() {
        return this.f80133e;
    }

    public BigInteger k() {
        return this.f80132d;
    }

    public byte[] l() {
        return org.bouncycastle.util.a.g(this.f80134f);
    }

    public j(hj0.d dVar, l lVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(dVar, lVar, bigInteger, bigInteger2, (byte[]) null);
    }

    public j(hj0.d dVar, l lVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        n nVar;
        this.f80130b = dVar;
        this.f80131c = lVar;
        this.f80132d = bigInteger;
        this.f80133e = bigInteger2;
        this.f80134f = org.bouncycastle.util.a.g(bArr);
        if (hj0.b.i(dVar)) {
            nVar = new n(dVar.s().b());
        } else {
            if (!hj0.b.g(dVar)) {
                throw new IllegalArgumentException("'curve' is of an unsupported type");
            }
            int[] iArrA = ((oj0.f) dVar.s()).c().a();
            if (iArrA.length == 3) {
                nVar = new n(iArrA[2], iArrA[1]);
            } else {
                if (iArrA.length != 5) {
                    throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
                }
                nVar = new n(iArrA[4], iArrA[1], iArrA[2], iArrA[3]);
            }
        }
        this.f80129a = nVar;
    }

    private j(q qVar) {
        if (!(qVar.q(0) instanceof org.bouncycastle.asn1.j) || !((org.bouncycastle.asn1.j) qVar.q(0)).q().equals(f80128g)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        this.f80132d = ((org.bouncycastle.asn1.j) qVar.q(4)).q();
        if (qVar.size() == 6) {
            this.f80133e = ((org.bouncycastle.asn1.j) qVar.q(5)).q();
        }
        i iVar = new i(n.h(qVar.q(1)), this.f80132d, this.f80133e, q.n(qVar.q(2)));
        this.f80130b = iVar.g();
        ASN1Encodable aSN1EncodableQ = qVar.q(3);
        if (aSN1EncodableQ instanceof l) {
            this.f80131c = (l) aSN1EncodableQ;
        } else {
            this.f80131c = new l(this.f80130b, (org.bouncycastle.asn1.n) aSN1EncodableQ);
        }
        this.f80134f = iVar.h();
    }
}
