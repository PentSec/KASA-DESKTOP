package zh0;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    j f93860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    j f93861b;

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f93860a = new j(bigInteger);
        this.f93861b = new j(bigInteger2);
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        e eVar = new e();
        eVar.a(this.f93860a);
        eVar.a(this.f93861b);
        return new z0(eVar);
    }

    public BigInteger g() {
        return this.f93861b.p();
    }

    public BigInteger i() {
        return this.f93860a.p();
    }

    private a(q qVar) {
        Enumeration enumerationR = qVar.r();
        this.f93860a = (j) enumerationR.nextElement();
        this.f93861b = (j) enumerationR.nextElement();
    }
}
