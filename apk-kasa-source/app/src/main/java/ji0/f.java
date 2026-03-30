package ji0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class f extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l0 f80096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.j f80097b;

    private f(q qVar) {
        if (qVar.size() == 2) {
            this.f80096a = l0.t(qVar.q(0));
            this.f80097b = org.bouncycastle.asn1.j.n(qVar.q(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
    }

    public static f g(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f80096a);
        eVar.a(this.f80097b);
        return new z0(eVar);
    }

    public BigInteger h() {
        return this.f80097b.p();
    }

    public byte[] i() {
        return this.f80096a.p();
    }

    public f(byte[] bArr, int i11) {
        if (bArr == null) {
            throw new IllegalArgumentException("'seed' cannot be null");
        }
        this.f80096a = new l0(bArr);
        this.f80097b = new org.bouncycastle.asn1.j(i11);
    }
}
