package ji0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.v0;

/* JADX INFO: loaded from: classes8.dex */
public class l extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.n f80136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private hj0.d f80137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private hj0.h f80138c;

    public l(hj0.d dVar, org.bouncycastle.asn1.n nVar) {
        this(dVar, nVar.p());
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f80136a;
    }

    public synchronized hj0.h g() {
        if (this.f80138c == null) {
            this.f80138c = this.f80137b.k(this.f80136a.p()).A();
        }
        return this.f80138c;
    }

    public l(hj0.d dVar, byte[] bArr) {
        this.f80137b = dVar;
        this.f80136a = new v0(org.bouncycastle.util.a.g(bArr));
    }

    public l(hj0.h hVar) {
        this(hVar, false);
    }

    public l(hj0.h hVar, boolean z11) {
        this.f80138c = hVar.A();
        this.f80136a = new v0(hVar.l(z11));
    }
}
