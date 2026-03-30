package uj0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class o extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f90923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f90924b;

    private o(q qVar) {
        if (!org.bouncycastle.asn1.j.n(qVar.q(0)).q().equals(BigInteger.valueOf(0L))) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f90923a = org.bouncycastle.util.a.g(org.bouncycastle.asn1.n.n(qVar.q(1)).p());
        this.f90924b = org.bouncycastle.util.a.g(org.bouncycastle.asn1.n.n(qVar.q(2)).p());
    }

    public static o g(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(0L));
        eVar.a(new v0(this.f90923a));
        eVar.a(new v0(this.f90924b));
        return new z0(eVar);
    }

    public byte[] h() {
        return org.bouncycastle.util.a.g(this.f90923a);
    }

    public byte[] i() {
        return org.bouncycastle.util.a.g(this.f90924b);
    }

    public o(byte[] bArr, byte[] bArr2) {
        this.f90923a = org.bouncycastle.util.a.g(bArr);
        this.f90924b = org.bouncycastle.util.a.g(bArr2);
    }
}
