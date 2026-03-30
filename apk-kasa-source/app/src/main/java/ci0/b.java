package ci0;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f1983a;

    public b(BigInteger bigInteger, ASN1Encodable aSN1Encodable) {
        this(bigInteger, null, aSN1Encodable);
    }

    private ASN1Primitive h(int i11) {
        Enumeration enumerationR = this.f1983a.r();
        while (enumerationR.hasMoreElements()) {
            ASN1Encodable aSN1Encodable = (ASN1Encodable) enumerationR.nextElement();
            if (aSN1Encodable instanceof w) {
                w wVar = (w) aSN1Encodable;
                if (wVar.q() == i11) {
                    return wVar.p().c();
                }
            }
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f1983a;
    }

    public BigInteger g() {
        return new BigInteger(1, ((n) this.f1983a.q(1)).p());
    }

    public l0 i() {
        return (l0) h(1);
    }

    public b(BigInteger bigInteger, l0 l0Var, ASN1Encodable aSN1Encodable) {
        byte[] bArrB = org.bouncycastle.util.b.b(bigInteger);
        e eVar = new e();
        eVar.a(new j(1L));
        eVar.a(new v0(bArrB));
        if (aSN1Encodable != null) {
            eVar.a(new e1(true, 0, aSN1Encodable));
        }
        if (l0Var != null) {
            eVar.a(new e1(true, 1, l0Var));
        }
        this.f1983a = new z0(eVar);
    }

    public b(q qVar) {
        this.f1983a = qVar;
    }
}
