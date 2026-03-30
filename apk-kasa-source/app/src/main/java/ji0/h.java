package ji0;

import org.bouncycastle.asn1.ASN1Primitive;

/* JADX INFO: loaded from: classes8.dex */
public class h extends org.bouncycastle.asn1.l implements org.bouncycastle.asn1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ASN1Primitive f80124a;

    public h(j jVar) {
        this.f80124a = null;
        this.f80124a = jVar.c();
    }

    public static h g(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (obj instanceof ASN1Primitive) {
            return new h((ASN1Primitive) obj);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
        try {
            return new h(ASN1Primitive.j((byte[]) obj));
        } catch (Exception e11) {
            throw new IllegalArgumentException("unable to parse encoded data: " + e11.getMessage());
        }
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f80124a;
    }

    public ASN1Primitive h() {
        return this.f80124a;
    }

    public boolean i() {
        return this.f80124a instanceof org.bouncycastle.asn1.k;
    }

    public boolean j() {
        return this.f80124a instanceof org.bouncycastle.asn1.m;
    }

    public h(org.bouncycastle.asn1.k kVar) {
        this.f80124a = kVar;
    }

    public h(org.bouncycastle.asn1.m mVar) {
        this.f80124a = mVar;
    }

    public h(ASN1Primitive aSN1Primitive) {
        this.f80124a = aSN1Primitive;
    }
}
