package ji0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.v0;

/* JADX INFO: loaded from: classes8.dex */
public class m extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static o f80139b = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected hj0.e f80140a;

    public m(hj0.e eVar) {
        this.f80140a = eVar;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return new v0(f80139b.c(this.f80140a.t(), f80139b.b(this.f80140a)));
    }
}
