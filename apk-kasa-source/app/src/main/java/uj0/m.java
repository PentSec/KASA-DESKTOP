package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class m extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f90915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f90916b;

    public m(byte[] bArr, byte[] bArr2) {
        this.f90915a = org.bouncycastle.util.a.g(bArr);
        this.f90916b = org.bouncycastle.util.a.g(bArr2);
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(0L));
        eVar.a(new v0(this.f90915a));
        eVar.a(new v0(this.f90916b));
        return new z0(eVar);
    }
}
