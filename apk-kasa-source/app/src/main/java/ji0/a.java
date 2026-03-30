package ji0;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.j f80083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.j f80084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.bouncycastle.asn1.j f80085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.bouncycastle.asn1.j f80086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f80087e;

    private a(q qVar) {
        if (qVar.size() < 3 || qVar.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        Enumeration enumerationR = qVar.r();
        this.f80083a = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f80084b = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        this.f80085c = org.bouncycastle.asn1.j.n(enumerationR.nextElement());
        ASN1Encodable aSN1EncodableI = i(enumerationR);
        if (aSN1EncodableI != null && (aSN1EncodableI instanceof org.bouncycastle.asn1.j)) {
            this.f80086d = org.bouncycastle.asn1.j.n(aSN1EncodableI);
            aSN1EncodableI = i(enumerationR);
        }
        if (aSN1EncodableI != null) {
            this.f80087e = c.g(aSN1EncodableI.c());
        }
    }

    public static a h(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof q) {
            return new a((q) obj);
        }
        throw new IllegalArgumentException("Invalid DHDomainParameters: " + obj.getClass().getName());
    }

    private static ASN1Encodable i(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (ASN1Encodable) enumeration.nextElement();
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f80083a);
        eVar.a(this.f80084b);
        eVar.a(this.f80085c);
        org.bouncycastle.asn1.j jVar = this.f80086d;
        if (jVar != null) {
            eVar.a(jVar);
        }
        c cVar = this.f80087e;
        if (cVar != null) {
            eVar.a(cVar);
        }
        return new z0(eVar);
    }

    public org.bouncycastle.asn1.j g() {
        return this.f80084b;
    }

    public org.bouncycastle.asn1.j j() {
        return this.f80083a;
    }
}
