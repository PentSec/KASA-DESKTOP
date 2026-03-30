package ai0;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.j f514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.j f515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    org.bouncycastle.asn1.j f516c;

    public e(BigInteger bigInteger, BigInteger bigInteger2, int i11) {
        this.f514a = new org.bouncycastle.asn1.j(bigInteger);
        this.f515b = new org.bouncycastle.asn1.j(bigInteger2);
        this.f516c = i11 != 0 ? new org.bouncycastle.asn1.j(i11) : null;
    }

    public static e h(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f514a);
        eVar.a(this.f515b);
        if (i() != null) {
            eVar.a(this.f516c);
        }
        return new z0(eVar);
    }

    public BigInteger g() {
        return this.f515b.p();
    }

    public BigInteger i() {
        org.bouncycastle.asn1.j jVar = this.f516c;
        if (jVar == null) {
            return null;
        }
        return jVar.p();
    }

    public BigInteger j() {
        return this.f514a.p();
    }

    private e(q qVar) {
        Enumeration enumerationR = qVar.r();
        this.f514a = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f515b = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f516c = enumerationR.hasMoreElements() ? (org.bouncycastle.asn1.j) enumerationR.nextElement() : null;
    }
}
