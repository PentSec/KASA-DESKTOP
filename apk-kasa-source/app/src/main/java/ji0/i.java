package ji0;

import hj0.d;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class i extends org.bouncycastle.asn1.l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private hj0.d f80125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f80126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.bouncycastle.asn1.m f80127c;

    public i(hj0.d dVar, byte[] bArr) {
        this.f80127c = null;
        this.f80125a = dVar;
        this.f80126b = org.bouncycastle.util.a.g(bArr);
        i();
    }

    private void i() {
        org.bouncycastle.asn1.m mVar;
        if (hj0.b.i(this.f80125a)) {
            mVar = p.N2;
        } else {
            if (!hj0.b.g(this.f80125a)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            mVar = p.O2;
        }
        this.f80127c = mVar;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        if (this.f80127c.equals(p.N2) || this.f80127c.equals(p.O2)) {
            eVar.a(new m(this.f80125a.o()).c());
            m mVar = new m(this.f80125a.p());
            eVar.a(mVar.c());
        }
        if (this.f80126b != null) {
            eVar.a(new l0(this.f80126b));
        }
        return new z0(eVar);
    }

    public hj0.d g() {
        return this.f80125a;
    }

    public byte[] h() {
        return org.bouncycastle.util.a.g(this.f80126b);
    }

    public i(n nVar, BigInteger bigInteger, BigInteger bigInteger2, q qVar) {
        int iIntValue;
        int iIntValue2;
        int i11;
        hj0.d eVar;
        this.f80127c = null;
        org.bouncycastle.asn1.m mVarG = nVar.g();
        this.f80127c = mVarG;
        if (mVarG.equals(p.N2)) {
            eVar = new d.f(((org.bouncycastle.asn1.j) nVar.i()).q(), new BigInteger(1, org.bouncycastle.asn1.n.n(qVar.q(0)).p()), new BigInteger(1, org.bouncycastle.asn1.n.n(qVar.q(1)).p()), bigInteger, bigInteger2);
        } else {
            if (!this.f80127c.equals(p.O2)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            q qVarN = q.n(nVar.i());
            int iIntValue3 = ((org.bouncycastle.asn1.j) qVarN.q(0)).q().intValue();
            org.bouncycastle.asn1.m mVar = (org.bouncycastle.asn1.m) qVarN.q(1);
            if (mVar.equals(p.Q2)) {
                iIntValue2 = org.bouncycastle.asn1.j.n(qVarN.q(2)).q().intValue();
                i11 = 0;
                iIntValue = 0;
            } else {
                if (!mVar.equals(p.R2)) {
                    throw new IllegalArgumentException("This type of EC basis is not implemented");
                }
                q qVarN2 = q.n(qVarN.q(2));
                int iIntValue4 = org.bouncycastle.asn1.j.n(qVarN2.q(0)).q().intValue();
                int iIntValue5 = org.bouncycastle.asn1.j.n(qVarN2.q(1)).q().intValue();
                iIntValue = org.bouncycastle.asn1.j.n(qVarN2.q(2)).q().intValue();
                iIntValue2 = iIntValue4;
                i11 = iIntValue5;
            }
            eVar = new d.e(iIntValue3, iIntValue2, i11, iIntValue, new BigInteger(1, org.bouncycastle.asn1.n.n(qVar.q(0)).p()), new BigInteger(1, org.bouncycastle.asn1.n.n(qVar.q(1)).p()), bigInteger, bigInteger2);
        }
        this.f80125a = eVar;
        if (qVar.size() == 3) {
            this.f80126b = org.bouncycastle.util.a.g(((l0) qVar.q(2)).p());
        }
    }
}
