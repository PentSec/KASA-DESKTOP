package ai0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.s;

/* JADX INFO: loaded from: classes8.dex */
public class l extends org.bouncycastle.asn1.l implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.j f616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private s f619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s f620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s f621f;

    public l(org.bouncycastle.asn1.j jVar, s sVar, d dVar, s sVar2, s sVar3, s sVar4) {
        this.f616a = jVar;
        this.f617b = sVar;
        this.f618c = dVar;
        this.f619d = sVar2;
        this.f620e = sVar3;
        this.f621f = sVar4;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f616a);
        eVar.a(this.f617b);
        eVar.a(this.f618c);
        if (this.f619d != null) {
            eVar.a(new e1(false, 0, this.f619d));
        }
        if (this.f620e != null) {
            eVar.a(new e1(false, 1, this.f620e));
        }
        eVar.a(this.f621f);
        return new d0(eVar);
    }
}
