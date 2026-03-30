package ph0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f86584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    j f86585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    j f86586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    j f86587d;

    public d(int i11, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f86584a = i11;
        this.f86585b = new j(bigInteger);
        this.f86586c = new j(bigInteger2);
        this.f86587d = new j(bigInteger3);
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new j(this.f86584a));
        eVar.a(this.f86585b);
        eVar.a(this.f86586c);
        eVar.a(this.f86587d);
        return new z0(eVar);
    }

    public BigInteger g() {
        return this.f86587d.p();
    }

    public BigInteger h() {
        return this.f86585b.p();
    }

    public BigInteger i() {
        return this.f86586c.p();
    }
}
