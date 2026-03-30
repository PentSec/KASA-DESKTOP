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
public class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f1982a;

    public a(int i11, BigInteger bigInteger, ASN1Encodable aSN1Encodable) {
        this(i11, bigInteger, null, aSN1Encodable);
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(q.n(obj));
        }
        return null;
    }

    private ASN1Primitive i(int i11) {
        Enumeration enumerationR = this.f1982a.r();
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
        return this.f1982a;
    }

    public BigInteger h() {
        return new BigInteger(1, ((n) this.f1982a.q(1)).p());
    }

    public ASN1Primitive j() {
        return i(0);
    }

    public l0 k() {
        return (l0) i(1);
    }

    public a(int i11, BigInteger bigInteger, l0 l0Var, ASN1Encodable aSN1Encodable) {
        byte[] bArrA = org.bouncycastle.util.b.a((i11 + 7) / 8, bigInteger);
        e eVar = new e();
        eVar.a(new j(1L));
        eVar.a(new v0(bArrA));
        if (aSN1Encodable != null) {
            eVar.a(new e1(true, 0, aSN1Encodable));
        }
        if (l0Var != null) {
            eVar.a(new e1(true, 1, l0Var));
        }
        this.f1982a = new z0(eVar);
    }

    private a(q qVar) {
        this.f1982a = qVar;
    }
}
