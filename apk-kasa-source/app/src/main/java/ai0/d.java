package ai0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.o1;

/* JADX INFO: loaded from: classes8.dex */
public class d extends org.bouncycastle.asn1.l implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ASN1Encodable f512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f513c = true;

    public d(m mVar, ASN1Encodable aSN1Encodable) {
        this.f511a = mVar;
        this.f512b = aSN1Encodable;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f511a);
        ASN1Encodable aSN1Encodable = this.f512b;
        if (aSN1Encodable != null) {
            eVar.a(new h0(true, 0, aSN1Encodable));
        }
        return this.f513c ? new d0(eVar) : new o1(eVar);
    }
}
